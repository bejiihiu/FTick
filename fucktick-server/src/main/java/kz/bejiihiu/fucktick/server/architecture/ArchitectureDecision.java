package kz.bejiihiu.fucktick.server.architecture;

import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;

/**
 * A proposed architectural behavior that can be checked against the first-stage
 * decentralization invariants.
 *
 * <p>The decision is immutable from the caller's point of view. It should be
 * used at component boundaries and tests to make ownership assumptions explicit.
 */
public final class ArchitectureDecision {
    private final String name;
    private final EnumSet<ArchitectureCapability> capabilities;

    private ArchitectureDecision(final String name, final EnumSet<ArchitectureCapability> capabilities) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Decision name must not be blank");
        }
        this.name = name;
        this.capabilities = capabilities.clone();
    }

    public static ArchitectureDecision of(final String name, final ArchitectureCapability... capabilities) {
        Objects.requireNonNull(capabilities, "capabilities");
        final EnumSet<ArchitectureCapability> capabilitySet = EnumSet.noneOf(ArchitectureCapability.class);
        Arrays.stream(capabilities).forEach(capability -> capabilitySet.add(Objects.requireNonNull(capability, "capability")));
        return new ArchitectureDecision(name, capabilitySet);
    }

    public String name() {
        return this.name;
    }

    public boolean has(final ArchitectureCapability capability) {
        return this.capabilities.contains(capability);
    }

    public Set<ArchitectureCapability> capabilities() {
        return Collections.unmodifiableSet(this.capabilities);
    }
}
