# devops-exp-2 — Jenkins CI/CD sample project

Sample application used in the DevOps Lab Jenkins experiments. Jenkins checks
this repository out of GitHub, builds it with Maven, runs the automated JUnit
tests, and deploys the built artifact.

- **Experiment 2 — Continuous Integration:** install/configure Jenkins, freestyle
  job, e-mail notification, job chaining, role-based users, Git (SCM) integration
  and a Maven build with automated tests.
- **Experiment 3 — CI/CD Pipeline:** a full **Build → Test → Deploy** pipeline
  driven from the `Jenkinsfile`.

## Contents

| Path | Purpose |
|------|---------|
| `HelloWorld.java` | Plain Java program compiled/run from the command line (Exp 2, Task 6). |
| `src/main/java/com/devopslab/App.java` | Maven-built application. |
| `src/test/java/com/devopslab/AppTest.java` | JUnit tests Jenkins runs automatically. |
| `pom.xml` | Maven build definition (jar + Surefire tests). |
| `Jenkinsfile` | Declarative CI/CD pipeline: Checkout → Build → Test → Deploy. |
| `Jenkinsfile.scripted` | Same pipeline written in the scripted (Groovy) style. |
| `scripts/deploy.bat` | Deploy stage: publishes the jar to a versioned release folder and smoke-tests it. |

## Pipeline stages (Experiment 3)

1. **Checkout** – clones the repository from GitHub (`checkout scm`).
2. **Build** – `mvn -B -DskipTests clean package` compiles and packages the jar.
3. **Test** – `mvn -B test` runs the JUnit tests; results are published with `junit`.
4. **Deploy** – `scripts/deploy.bat` copies `target/devops-exp-2.jar` to
   `deploy/releases/devops-exp-2-build-<n>.jar`, updates `deploy/devops-exp-2-current.jar`,
   and runs the jar as a smoke test so a broken artifact fails the build.

## Build & run locally

```bash
# Plain Java
javac HelloWorld.java && java HelloWorld

# Maven (compile, test, package)
mvn clean package
java -jar target/devops-exp-2.jar

# Simulate the Deploy stage locally
scripts\deploy.bat local
```
