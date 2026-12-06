---
description: Run the project's existing tests, or update them when the task or the developer requires tests.
disable-model-invocation: true
argument-hint: "[test class or pattern]"
---

Work with the tests this repository already has.

1. Discover the build tool. Prefer `mvnw` or `mvnw.cmd` when present, otherwise Maven from `pom.xml`. Prefer `gradlew` or `gradlew.bat` when present, otherwise Gradle from `build.gradle` or `build.gradle.kts`.
2. Identify the test framework from the build file and existing test sources. Do not add a test framework.
3. If the developer named a test, class, or pattern, run that selection with the build tool's existing test task.
4. Otherwise run the test task that covers the code under change. Use the full test suite when the change is broad or the build has no finer filter.
5. Report the command, the result, and any failure output. Do not claim tests passed unless the command finished successfully.
6. If tests cannot run, say why.
7. Update or add tests only when the project already has a test suite and the change requires it, or when the developer explicitly asks for tests. Follow the existing test style. Do not create a test suite for a project that has none unless the developer asks.
