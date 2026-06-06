# Fuck Tick

Fuck Tick is an experimental Canvas/Folia fork focused on decentralized regional
ticking and aggressive worker utilization.

Fuck Tick is based on Canvas and Folia. It is not intended to present itself as
upstream Canvas; fork-specific code, metrics, configuration, and documentation
should use the Fuck Tick/ftick naming.

## Building

Requirements:

- Java 25
- Git

Useful Gradle commands discovered in this checkout:

```bash
./gradlew applyAllPatches
./gradlew rebuildFoliaPatches
./gradlew rebuildFoliaApiPatches
./gradlew rebuildPaperApiPatches
./gradlew rebuildFoliaSingleFilePatches
./gradlew check
```

Run `./gradlew tasks --all` to confirm the current task list after upstream
updates.

## License

This project follows the upstream license terms inherited from Canvas/Folia and
the included source projects. See [LICENSE](LICENSE).
