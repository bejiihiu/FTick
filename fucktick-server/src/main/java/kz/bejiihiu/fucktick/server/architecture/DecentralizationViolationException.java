package kz.bejiihiu.fucktick.server.architecture;

import java.util.List;

/**
 * Thrown when a proposed component violates the first-stage decentralization
 * contract.
 */
public final class DecentralizationViolationException extends RuntimeException {
    private final List<InvariantViolation> violations;

    DecentralizationViolationException(final List<InvariantViolation> violations) {
        super(violations.toString());
        this.violations = List.copyOf(violations);
    }

    public List<InvariantViolation> violations() {
        return this.violations;
    }
}
