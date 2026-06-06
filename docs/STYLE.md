# Fuck Tick Style Guide

Fuck Tick is an experimental Canvas/Folia fork focused on decentralized regional
ticking and aggressive worker utilization. The technical codename and internal
prefix is `ftick`; new project-owned Java code should use
`kz.bejiihiu.fucktick`.

This fork should stay close to upstream Canvas where that protects patch
workflow, while making scheduler experiments reviewable, measurable, and easy to
remove or revise.

## General Style

- Keep changes minimal and focused.
- Do not rewrite unrelated code.
- Preserve upstream structure whenever possible.
- Prefer readable code over clever code.
- Avoid unnecessary abstractions.
- Avoid huge methods.
- Avoid hidden side effects.
- Do not mix unrelated changes in one commit.
- Keep scheduler experiments behind clear boundaries and, when practical,
  configuration toggles.
- Favor names that describe ownership, thread context, and lifecycle.
- Use `ftick` for project-owned config keys, metrics, thread names, logger
  names, and other short identifiers.

## JavaDoc

Important new classes, interfaces, public methods, scheduler components, queue
components, and dangerous experimental code must have JavaDoc.

JavaDoc should explain:

- what the code does
- why it exists
- who owns the data
- which thread may call it
- which thread may apply results
- what must never be done

Example:

```java
/**
 * Represents a unit of deferred work that may be computed by any worker thread.
 *
 * <p>The job may read immutable snapshots or precomputed state, but it must not
 * directly mutate region-owned world state. Results must be returned to the
 * owning region and applied only during that region's local tick.
 */
```

For non-public helpers, add JavaDoc when the concurrency model or ownership rule
is not obvious from the surrounding code.

## Logging

Add useful logs for experimental behavior. Logs should help debug:

- scheduler selection
- region clock initialization
- job queue size
- job execution failures
- dangerous job submission
- late job results
- idle worker threads
- worker job stealing
- patch workflow problems

Logs must not spam every tick by default.

Use `debug` or `trace` for frequent events. Use `warn` or `error` only for real
problems that need operator or developer attention.

Do not log secrets, tokens, credentials, private file paths, or unnecessary IP
addresses.

## Comments

Add comments where logic is dangerous, non-obvious, concurrent, or experimental.

Comments should explain the reason, not repeat the code.

Good:

```java
// Results are returned to the owning region instead of being applied here.
// Applying them from this worker would violate region ownership.
```

Bad:

```java
// Increment i by one.
```

Prefer comments near the rule they protect. If a rule applies across a whole
component, document it in JavaDoc and keep local comments short.

## Fork Code Markers

When modifying existing Canvas, Folia, Paper, or Minecraft classes, wrap
Fuck Tick-specific additions with markers:

```java
// Fuck tick | start code
// Short description of why this block exists.
...code
// Fuck tick | end code
```

The description should explain the fork-specific reason. Do not use these
markers in brand-new `kz.bejiihiu.fucktick` classes unless the code is embedded
inside an upstream-owned file.

## Concurrency

- Do not directly mutate another region's state.
- Prefer an owner-applies-result architecture.
- Use immutable snapshots where possible.
- Treat shared queues as dangerous.
- Avoid blocking worker threads.
- Avoid unbounded queue growth where possible.
- Measure first, then optimize.
- Add metrics around every experimental concurrent system.
- Clearly document handoff points between worker threads and region owners.
- Make ownership transfer explicit in method names, JavaDoc, or both.
- Avoid relying on timing assumptions that are not enforced by code.

When a worker computes a result for a region, the worker may prepare data but
must not apply changes to region-owned world state. Return the result to the
owning region and apply it during that region's local tick or another explicitly
owned execution point.

## Metrics

Scheduler and queue experiments should expose enough metrics to explain their
behavior under load. Prefer metrics for:

- queue depth
- enqueue rate
- completion rate
- late result count
- failed job count
- worker idle time
- worker steal attempts and successes
- time spent applying owner-side results

Metrics should be cheap when enabled and removable if the experiment is
abandoned.

## Configuration

Dangerous or high-impact experimental behavior should have a clear configuration
toggle when possible.

Config names should describe the behavior, not the implementation detail. Keep
defaults conservative unless there is a measured reason to do otherwise.

## Documentation Discipline

Every dangerous system should have:

- a `docs/` entry
- JavaDoc
- debug logs
- metrics if possible
- a clear config toggle if possible

Before implementing a new subsystem, component scheduler, queue mechanism,
metric, config setting, or dangerous behavior, create or update the relevant
document in `docs/`.

## Patch Discipline

- Rebuild only the patch families touched by a change.
- Check `git status` and `git diff` before committing rebuilt patches.
- Do not commit generated workspaces unless they are intentionally tracked by
  the project.
- Do not leave dry source-only edits in applied Canvas, Folia, Paper, or
  Minecraft workspaces; rebuild the corresponding patch files.
- If a patch does not apply cleanly, inspect the failed hunk manually.
- Do not hide patch conflicts by accepting one side without understanding the
  upstream change.
