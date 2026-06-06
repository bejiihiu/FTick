package kz.bejiihiu.fucktick.server.architecture;

/**
 * Required components from the first-stage Fuck Tick system vision.
 *
 * <p>Global components in this enum are allowed only as infrastructure. They
 * must not own regional world logic or apply another region's results.
 */
public enum FtickComponent {
    REGION_LOCAL_TIME(DecentralizedRole.REGION_LOCAL_OWNER, false),
    REGION_INBOX(DecentralizedRole.REGION_LOCAL_OWNER, false),
    REGION_OUTBOX(DecentralizedRole.REGION_LOCAL_OWNER, false),
    SCHEDULER_DISPATCHER(DecentralizedRole.INFRASTRUCTURE_DELIVERY, true),
    WORKER_POOL(DecentralizedRole.WORKER_EXECUTOR, true),
    QUEUED_JOBS(DecentralizedRole.INFRASTRUCTURE_DELIVERY, true),
    MSG_BOX(DecentralizedRole.INFRASTRUCTURE_DELIVERY, true),
    JOB_RESULT_DELIVERY(DecentralizedRole.RESULT_DELIVERY, true),
    METRICS_COLLECTOR(DecentralizedRole.OBSERVER, true),
    DEBUG_PROFILER(DecentralizedRole.OBSERVER, true);

    private final DecentralizedRole role;
    private final boolean globalInfrastructure;

    FtickComponent(final DecentralizedRole role, final boolean globalInfrastructure) {
        this.role = role;
        this.globalInfrastructure = globalInfrastructure;
    }

    public DecentralizedRole role() {
        return this.role;
    }

    public boolean isGlobalInfrastructure() {
        return this.globalInfrastructure;
    }
}
