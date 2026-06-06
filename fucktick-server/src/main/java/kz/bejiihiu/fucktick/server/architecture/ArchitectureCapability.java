package kz.bejiihiu.fucktick.server.architecture;

/**
 * Behavioral capability claimed by a proposed scheduler, queue, worker, metrics
 * component, or bridge.
 *
 * <p>Capabilities are deliberately small so invariant checks can reject hidden
 * centralization before a component reaches world-state code.
 */
public enum ArchitectureCapability {
    REGION_OWNS_LOCAL_TIME,
    REGION_OWNS_INBOX_OUTBOX,
    REGION_APPLIES_OWN_RESULTS,
    WORKER_SELF_SELECTS_WORK,
    WORKER_WAITS_WHILE_WORK_EXISTS,
    GLOBAL_TICK_COMMANDER,
    GLOBAL_PHASE_BARRIER,
    SINGLE_DECISION_OWNER,
    DIRECT_CROSS_REGION_MUTATION,
    SINGLE_COMPUTE_OWNER,
    QUEUED_JOB_DELIVERY,
    JOB_RESULT_APPLIED_WITHOUT_OWNER,
    MSG_BOX_SIGNAL_DELIVERY,
    MSG_BOX_OWNS_REGION_DECISIONS,
    BLOCKING_MSG_BOX_WAIT,
    EARLY_TICK_ABOVE_TPS_CAP,
    OBSERVATIONAL_METRICS,
    METRICS_CHANGE_SCHEDULING,
    PROFILER_CHANGES_SCHEDULING
}
