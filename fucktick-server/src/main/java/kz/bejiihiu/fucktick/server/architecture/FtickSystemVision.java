package kz.bejiihiu.fucktick.server.architecture;

import java.time.Duration;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/**
 * First-stage system identity and non-negotiable runtime constants.
 *
 * <p>This class does not schedule regions. It keeps the project-owned names and
 * the 20 TPS cap in one place so later scheduler code can refer to an explicit
 * Fuck Tick contract instead of duplicating literals.
 */
public final class FtickSystemVision {
    public static final String REPO_NAME = "FuckTick";
    public static final String DISPLAY_NAME = "Fuck Tick";
    public static final String TECHNICAL_CODENAME = "ftick";
    public static final String PROJECT_PACKAGE = "kz.bejiihiu.fucktick";
    public static final double MAX_TICKS_PER_SECOND = 20.0D;
    public static final long TICK_INTERVAL_NANOS = Duration.ofMillis(50L).toNanos();

    private static final Set<FtickComponent> REQUIRED_COMPONENTS =
        Collections.unmodifiableSet(EnumSet.allOf(FtickComponent.class));

    private FtickSystemVision() {
    }

    /**
     * Returns every component named by the initial system vision.
     *
     * <p>The returned set is immutable. Callers must not treat it as scheduler
     * state; it is only an architectural checklist.
     */
    public static Set<FtickComponent> requiredComponents() {
        return REQUIRED_COMPONENTS;
    }
}
