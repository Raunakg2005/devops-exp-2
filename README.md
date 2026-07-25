# devops-exp-2 — Jenkins CI sample project

Sample application used in **DevOps Lab Experiment 2: Implementing Continuous
Integration using Jenkins**. Jenkins checks this repository out of GitHub,
builds it with Maven, and runs the automated JUnit tests on every change.

## Contents

| Path | Purpose |
|------|---------|
| `HelloWorld.java` | Plain Java program compiled/run from the command line (Task 6). |
| `src/main/java/com/devopslab/App.java` | Maven-built application (Task 7). |
| `src/test/java/com/devopslab/AppTest.java` | JUnit tests Jenkins runs automatically. |
| `pom.xml` | Maven build definition. |
| `Jenkinsfile` | Declarative pipeline (build → test → archive). |

## Build & run locally

```bash
# Plain Java
javac HelloWorld.java && java HelloWorld

# Maven
mvn clean package     # compiles, tests, and produces target/devops-exp-2.jar
java -jar target/devops-exp-2.jar
```
