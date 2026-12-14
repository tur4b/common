---
description: Compile the project and run the checks its build already configures. Report every executed and skipped check.
disable-model-invocation: true
---

Verify the current changes with the build that is already in the repository.

1. Detect Maven or Gradle from `pom.xml`, `build.gradle`, or `build.gradle.kts`. Prefer the committed wrapper (`mvnw`, `mvnw.cmd`, `gradlew`, `gradlew.bat`).
2. Read the build file and note the Java version, Spring Boot version, and plugins that are actually configured. Do not invent a formatter, static analyzer, or test task that the build does not define.
3. When the project configures them, run, in an order the build supports:
   - Compile or the equivalent check that compiles main sources
   - The existing test task
   - The existing formatting check
   - The existing static analysis task
   - The existing package or build task
4. Skip a check the project does not configure, and say that it was skipped because it is not configured.
5. Do not change dependencies, plugins, or compiler settings to make verification pass.
6. Report each command, whether it ran, and the observed result. Do not claim success for a command that did not finish successfully.
7. If the build cannot start, report the reason and stop.
