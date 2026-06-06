package kz.bejiihiu.fucktick.server.architecture;

import static kz.bejiihiu.fucktick.server.architecture.ArchitectureCapability.BLOCKING_MSG_BOX_WAIT;
import static kz.bejiihiu.fucktick.server.architecture.ArchitectureCapability.DIRECT_CROSS_REGION_MUTATION;
import static kz.bejiihiu.fucktick.server.architecture.ArchitectureCapability.EARLY_TICK_ABOVE_TPS_CAP;
import static kz.bejiihiu.fucktick.server.architecture.ArchitectureCapability.GLOBAL_PHASE_BARRIER;
import static kz.bejiihiu.fucktick.server.architecture.ArchitectureCapability.GLOBAL_TICK_COMMANDER;
import static kz.bejiihiu.fucktick.server.architecture.ArchitectureCapability.JOB_RESULT_APPLIED_WITHOUT_OWNER;
import static kz.bejiihiu.fucktick.server.architecture.ArchitectureCapability.METRICS_CHANGE_SCHEDULING;
import static kz.bejiihiu.fucktick.server.architecture.ArchitectureCapability.MSG_BOX_OWNS_REGION_DECISIONS;
import static kz.bejiihiu.fucktick.server.architecture.ArchitectureCapability.PROFILER_CHANGES_SCHEDULING;
import static kz.bejiihiu.fucktick.server.architecture.ArchitectureCapability.SINGLE_COMPUTE_OWNER;
import static kz.bejiihiu.fucktick.server.architecture.ArchitectureCapability.SINGLE_DECISION_OWNER;
import static kz.bejiihiu.fucktick.server.architecture.ArchitectureCapability.WORKER_WAITS_WHILE_WORK_EXISTS;

/**
 * Checkable first-stage invariants from the decentralization plan.
 *
 * <p>These checks are intentionally conservative. A future component that looks
 * centralized must prove its ownership model before it is allowed near runtime
 * world-state mutation.
 */
public enum DecentralizationInvariant {
    NO_GLOBAL_TICK_COMMANDER("No component may become the single commander for all region ticks."),
    REGION_OWNS_LOCAL_TIME("Each region owns its phase, next tick time, drift, inbox, and outbox."),
    NO_DIRECT_CROSS_REGION_MUTATION("A component may not write directly into another region's state."),
    WORKERS_SELF_SELECT_WORK("Workers must look for available region work or queued jobs instead of waiting behind a global owner."),
    OWNER_APPLIES_JOB_RESULTS("Dangerous job results must return to the owner region for application."),
    MSG_BOX_IS_SIGNAL_INFRASTRUCTURE("msg_box may carry non-blocking signals, not own decisions or block workers."),
    TPS_CAP_IS_HARD("Free worker capacity must not run regional ticks above 20 TPS."),
    METRICS_OBSERVE_ONLY("Metrics and profilers must not change scheduling behavior.");

    private final String description;

    DecentralizationInvariant(final String description) {
        this.description = description;
    }

    public String description() {
        return this.description;
    }

    public boolean isViolatedBy(final ArchitectureDecision decision) {
        return switch (this) {
            case NO_GLOBAL_TICK_COMMANDER -> decision.has(GLOBAL_TICK_COMMANDER)
                || decision.has(GLOBAL_PHASE_BARRIER)
                || decision.has(SINGLE_DECISION_OWNER);
            case REGION_OWNS_LOCAL_TIME -> decision.has(GLOBAL_PHASE_BARRIER)
                || decision.has(EARLY_TICK_ABOVE_TPS_CAP);
            case NO_DIRECT_CROSS_REGION_MUTATION -> decision.has(DIRECT_CROSS_REGION_MUTATION);
            case WORKERS_SELF_SELECT_WORK -> decision.has(WORKER_WAITS_WHILE_WORK_EXISTS)
                || decision.has(SINGLE_COMPUTE_OWNER);
            case OWNER_APPLIES_JOB_RESULTS -> decision.has(JOB_RESULT_APPLIED_WITHOUT_OWNER);
            case MSG_BOX_IS_SIGNAL_INFRASTRUCTURE -> decision.has(MSG_BOX_OWNS_REGION_DECISIONS)
                || decision.has(BLOCKING_MSG_BOX_WAIT);
            case TPS_CAP_IS_HARD -> decision.has(EARLY_TICK_ABOVE_TPS_CAP);
            case METRICS_OBSERVE_ONLY -> decision.has(METRICS_CHANGE_SCHEDULING)
                || decision.has(PROFILER_CHANGES_SCHEDULING);
        };
    }

    public String violationMessage(final ArchitectureDecision decision) {
        return decision.name() + " violates " + this.name() + ": " + this.description;
    }
}
