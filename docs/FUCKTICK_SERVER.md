# Fuck Tick Server Overlay

## Purpose

`fucktick-server` is the project-owned server overlay for Fuck Tick. It supplies
the fork-owned runtime contracts, source files, and future patch families above
the existing Paper, Folia, and Canvas stack.

The generated `canvas-server/build.gradle.kts` remains the server build script
because it is produced by patching Folia's server build. That generated script
keeps the Canvas fork as the compile-active fork for the current upstream patch
chain, registers a `fucktick` fork so Fuck Tick patch tasks are available, and
adds `fucktick-server/src/main/java` to the final server source set.

The final server jar is built from:

- Paper server sources and patches;
- Folia server sources and patches;
- Canvas server patches and sources;
- Fuck Tick sources from `fucktick-server`.

## Patch Directories

The Fuck Tick layer owns these patch directories:

- `fucktick-server/paper-patches`
- `fucktick-server/folia-patches`
- `fucktick-server/minecraft-patches`

Gradle creates the empty patch directory structure during configuration. Do not
commit placeholder files inside those directories; Weaver treats files there as
patches.

New direct changes to upstream-owned Paper, Folia, Canvas, or Minecraft code
must be represented through these patch directories once they belong to the
Fuck Tick layer. Project-owned Java code belongs under
`fucktick-server/src/main/java/kz/bejiihiu/fucktick`.

The generated server build exposes the corresponding task families, including
`applyFucktickMinecraft*`, `applyFucktickPaperServer*`, and
`applyFucktickFoliaServer*`. Keep the compile-active fork on Canvas until a
Fuck Tick source patch is intentionally added and verified to preserve the
existing Canvas patch chain.

## Build Path

Apply patches first:

```powershell
.\gradlew.bat applyAllPatches --console=plain
```

Then build the server jar through the generated server project:

```powershell
.\gradlew.bat fucktickServerJar --console=plain
```

The `fucktickServerJar` task depends on `:canvas-server:jar`. After patches are
applied, that jar includes Paper, Folia, Canvas, and Fuck Tick sources in one
server artifact and carries the Fuck Tick brand manifest.

## First-Stage Runtime Contract

The initial `fucktick-server` source set implements the first two plan goals as
checkable architecture contracts:

- `FtickSystemVision` stores identity, required components, and the hard
  20.00 TPS interval.
- `DecentralizationContract` validates that proposed components do not create a
  global tick commander, direct cross-region mutation, ownerless result apply,
  blocking `msg_box`, or metrics-driven scheduling changes.

These classes do not replace the Folia scheduler yet. They define the guardrail
that later scheduler, worker, queue, inbox/outbox, and job-result code must pass.
