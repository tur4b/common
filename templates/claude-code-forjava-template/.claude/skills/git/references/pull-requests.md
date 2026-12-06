# Pull Requests

Create a pull request only when the developer explicitly asks. Preparing the description is allowed when the developer asks to prepare a pull request.

## Sequence

1. Keep the changes on a task branch. See [branching.md](branching.md).
2. Review the diff with the `code-review` skill. Do not open a pull request that still has an unresolved critical or high finding unless the developer accepts that risk.
3. Run the verification the project configures. Record what ran and what was skipped.
4. Commit when the developer asks, using [commits.md](commits.md).
5. Push the task branch only when the developer asks. Do not push the default branch. Do not force-push.
6. Detect the target branch. Use the branch the developer names, or the repository default branch. Do not assume the target is `main`.
7. Write the title and body from [../templates/pull-request.md](../templates/pull-request.md).
8. Create the pull request only after the developer asks.

## Description

The body uses What, Why, How, and Test. Include Performance, Security, Dependencies, Limitations, Future Improvements, or Screenshots only when that section has something to say. Remove an empty optional section instead of leaving a placeholder.

The Test section lists commands that were executed and their results. If a check was not run, say why. Do not write that tests passed when they were not run.

## Safety

- Do not push directly to a protected branch.
- Do not merge the pull request unless the developer explicitly asks.
- Do not change repository settings, branch protection, or permissions on the hosting platform.
- If the platform cannot be reached, give the developer the title and body and say that the pull request was not created.
