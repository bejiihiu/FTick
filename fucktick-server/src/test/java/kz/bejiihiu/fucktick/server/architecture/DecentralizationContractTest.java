package kz.bejiihiu.fucktick.server.architecture;

import static kz.bejiihiu.fucktick.server.architecture.ArchitectureCapability.DIRECT_CROSS_REGION_MUTATION;
import static kz.bejiihiu.fucktick.server.architecture.ArchitectureCapability.EARLY_TICK_ABOVE_TPS_CAP;
import static kz.bejiihiu.fucktick.server.architecture.ArchitectureCapability.GLOBAL_TICK_COMMANDER;
import static kz.bejiihiu.fucktick.server.architecture.ArchitectureCapability.JOB_RESULT_APPLIED_WITHOUT_OWNER;
import static kz.bejiihiu.fucktick.server.architecture.ArchitectureCapability.MSG_BOX_SIGNAL_DELIVERY;
import static kz.bejiihiu.fucktick.server.architecture.ArchitectureCapability.OBSERVATIONAL_METRICS;
import static kz.bejiihiu.fucktick.server.architecture.ArchitectureCapability.QUEUED_JOB_DELIVERY;
import static kz.bejiihiu.fucktick.server.architecture.ArchitectureCapability.REGION_APPLIES_OWN_RESULTS;
import static kz.bejiihiu.fucktick.server.architecture.ArchitectureCapability.WORKER_SELF_SELECTS_WORK;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

final class DecentralizationContractTest {
    @Test
    void acceptsInfrastructureThatDoesNotOwnRegionDecisions() {
        final ArchitectureDecision msgBox = ArchitectureDecision.of(
            "non-blocking msg_box",
            MSG_BOX_SIGNAL_DELIVERY,
            QUEUED_JOB_DELIVERY,
            WORKER_SELF_SELECTS_WORK
        );

        assertTrue(DecentralizationContract.allows(msgBox));
    }

    @Test
    void acceptsOwnerAppliesResultModel() {
        final ArchitectureDecision ownerApply = ArchitectureDecision.of(
            "owner applies job result",
            REGION_APPLIES_OWN_RESULTS,
            WORKER_SELF_SELECTS_WORK,
            OBSERVATIONAL_METRICS
        );

        assertTrue(DecentralizationContract.validate(ownerApply).isEmpty());
    }

    @Test
    void rejectsGlobalTickCommander() {
        final ArchitectureDecision decision = ArchitectureDecision.of("global tick wave", GLOBAL_TICK_COMMANDER);

        assertFalse(DecentralizationContract.allows(decision));
        assertEquals(1, DecentralizationContract.validate(decision).size());
    }

    @Test
    void rejectsDirectCrossRegionMutation() {
        final ArchitectureDecision decision = ArchitectureDecision.of("foreign region write", DIRECT_CROSS_REGION_MUTATION);

        assertThrows(DecentralizationViolationException.class, () -> DecentralizationContract.requireValid(decision));
    }

    @Test
    void rejectsOwnerlessJobApplication() {
        final ArchitectureDecision decision = ArchitectureDecision.of("ownerless apply queue", JOB_RESULT_APPLIED_WITHOUT_OWNER);

        assertTrue(DecentralizationContract.validate(decision).stream()
            .anyMatch(violation -> violation.invariant() == DecentralizationInvariant.OWNER_APPLIES_JOB_RESULTS));
    }

    @Test
    void rejectsEarlyTicksAboveCap() {
        final ArchitectureDecision decision = ArchitectureDecision.of("free worker early tick", EARLY_TICK_ABOVE_TPS_CAP);

        assertTrue(DecentralizationContract.validate(decision).stream()
            .anyMatch(violation -> violation.invariant() == DecentralizationInvariant.TPS_CAP_IS_HARD));
    }

    @Test
    void rejectsNullDecisionsAtTheBoundary() {
        assertThrows(NullPointerException.class, () -> DecentralizationContract.validate(null));
    }

    @Test
    void visionContainsEveryInitialComponent() {
        assertTrue(FtickSystemVision.requiredComponents().contains(FtickComponent.MSG_BOX));
        assertTrue(FtickSystemVision.requiredComponents().contains(FtickComponent.QUEUED_JOBS));
        assertEquals(50_000_000L, FtickSystemVision.TICK_INTERVAL_NANOS);
        assertEquals(20.0D, FtickSystemVision.MAX_TICKS_PER_SECOND);
    }
}
