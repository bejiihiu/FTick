package kz.bejiihiu.fucktick.server.architecture;

import java.util.Objects;

/**
 * Result of checking one architectural decision against one invariant.
 */
public record InvariantViolation(
    DecentralizationInvariant invariant,
    String decisionName,
    String message
) {
    public InvariantViolation {
        Objects.requireNonNull(invariant, "invariant");
        Objects.requireNonNull(decisionName, "decisionName");
        Objects.requireNonNull(message, "message");
    }
}
