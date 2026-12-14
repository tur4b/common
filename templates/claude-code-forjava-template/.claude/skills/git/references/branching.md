# Branching

## Detect the convention

Before creating a branch:

1. Run `git status` and stop if the worktree has unrelated changes you would overwrite.
2. Read existing local and remote branch names (`git branch -a`) and any contributing guide in the repository.
3. Detect the default branch. Do not assume `main` or `master`.
4. Use the existing prefix and separator. If feature branches are `feature/ABC-123-short-title`, follow that pattern.
5. If the repository has no branch-naming convention, use one of these prefixes and say that you chose it because no convention was present:
   - `feature/<short-description>` for new behavior
   - `bugfix/<short-description>` for a defect
   - `hotfix/<short-description>` only when the project already uses hotfix branches or the developer asks for a hotfix

Do not create a branch with an unrelated naming scheme when the repository already has one.

## Which branch to start from

- Start from the updated default branch unless the developer names another base.
- Fetch when a remote exists and the developer expects the branch to include remote work. Do not discard local commits to make the fetch clean.
- If the local default branch is behind its remote, say so and update it only with a fast-forward. Do not rebase or reset the default branch.

## Create the branch

1. Confirm the worktree does not contain unrelated uncommitted work.
2. Check out the base branch.
3. Create the task branch from that base.
4. Do the work on the task branch.

Do not commit directly on the default branch.

## Keep the branch current

- Prefer merging the base branch into the task branch when the project integrates that way.
- Use rebase only when the developer explicitly asks and the branch has not been shared, or the team convention is rebase and the developer asked to update the branch.
- `.claude/settings.json` denies `git rebase`. A rebase requires the developer to run it or to approve a permissions change. Do not try to bypass the deny rule.

## Hotfix branches

Create a hotfix branch only when the project already has that flow or the developer asks for a production fix from a release branch. Base it on the branch the project uses for hotfixes, which may be a release branch rather than the default branch.
