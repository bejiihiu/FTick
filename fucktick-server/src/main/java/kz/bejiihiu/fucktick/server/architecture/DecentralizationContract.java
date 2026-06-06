package kz.bejiihiu.fucktick.server.architecture;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * Validator for the first-stage Fuck Tick decentralization contract.
 *
 * <p>The contract is safe to call from tests, debug assertions, and setup code.
 * It does not mutate scheduler state and must remain observational.
 */
public final class DecentralizationContract {
    private DecentralizationContract() {
    }

    public static boolean allows(final ArchitectureDecision decision) {
        return validate(decision).isEmpty();
    }

    public static List<InvariantViolation> validate(final ArchitectureDecision decision) {
        Objects.requireNonNull(decision, "decision");
        return Arrays.stream(DecentralizationInvariant.values())
            .filter(invariant -> invariant.isViolatedBy(decision))
            .map(invariant -> new InvariantViolation(invariant, decision.name(), invariant.violationMessage(decision)))
            .toList();
    }

    public static void requireValid(final ArchitectureDecision decision) {
        final List<InvariantViolation> violations = validate(decision);
        if (!violations.isEmpty()) {
            throw new DecentralizationViolationException(violations);
        }
    }
}
