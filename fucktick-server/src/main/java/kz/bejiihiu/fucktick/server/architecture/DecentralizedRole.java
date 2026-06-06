package kz.bejiihiu.fucktick.server.architecture;

/**
 * Describes the ownership role a component may have in the Fuck Tick runtime.
 *
 * <p>The role is intentionally architectural rather than scheduler-specific. It
 * lets the fork state whether a component owns regional data, executes work,
 * delivers work, or only observes the runtime.
 */
public enum DecentralizedRole {
    REGION_LOCAL_OWNER,
    WORKER_EXECUTOR,
    INFRASTRUCTURE_DELIVERY,
    RESULT_DELIVERY,
    OBSERVER
}
