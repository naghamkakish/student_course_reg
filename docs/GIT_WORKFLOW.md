# Git Workflow for Part 4

## 1. One-time setup (one member)

1. Create an empty repository on GitHub (or GitLab), for example `student-course-registration`.
2. Add every teammate as a collaborator (Settings > Collaborators).
3. Push the starting files to `main`:

```
git init -b main
git add README.md .gitignore pom.xml docs/
git commit -m "Add project skeleton, README and class diagram"
git remote add origin <repo-url>
git push -u origin main
```

4. Optional but recommended: protect `main` (Settings > Branches) and require a pull request with one approval.

Everyone else:

```
git clone <repo-url>
cd student-course-registration
```

## 2. Branches and who builds what

Change the names to match your team. Each member works on their own branch and only commits their own files.

| Branch | Owner | Files | Suggested commits |
|---|---|---|---|
| `feature/models` | Nagham | `ResultCode.java`, `Student.java`, `Course.java` | Add ResultCode enum with messages / Add Student model / Add Course model with seat checks |
| `feature/registration-service` | Mahmoud | `RegistrationSystem.java` | Add student and course storage with validation / Implement registerStudent checks / Add getAvailableCourses and getStudentCourses |
| `feature/cli` | Emad | `Main.java` | Add menu loop / Add handlers for adding and displaying / Add registration and student course views |

If you have 4 or 5 members, give the extra members: Part 5 tests (`feature/tests`), the README and documentation (`docs/final-report`), and code-quality fixes (`chore/code-quality`).

Do not commit a finished file in one go and stop. Build each file in a few small steps, and commit after each step with a message that says what changed.

## 3. Daily commands (on your own branch)

```
git switch main
git pull
git switch -c feature/models
# edit files
git status
git add src/main/java/registration/Student.java
git commit -m "Add Student model"
git push -u origin feature/models
```

## 4. Pull request and review

1. On GitHub, click "Compare & pull request" for your branch.
2. Write what the change does and which requirement it covers (for example FR4).
3. A teammate reviews the files, leaves at least one comment, and approves.
4. Merge into `main` (Squash is fine, but "Create a merge commit" shows the branch history better).
5. Everyone updates: `git switch main && git pull`.

**Merge order:** `feature/models` first, then `feature/registration-service`, then `feature/cli`, because each depends on the one before. Branch from the latest `main` after the previous merge, or merge `main` into your branch with `git merge main`.

## 5. Handling conflicts

```
git switch feature/cli
git merge main
# fix the conflict markers in the file, then
git add <file>
git commit
```

## 6. Evidence for Part 6

```
git log --oneline --graph --all
git shortlog -sn
```

Also show the merged pull requests on GitHub (Pull requests > Closed), and the Contributors graph (Insights).
