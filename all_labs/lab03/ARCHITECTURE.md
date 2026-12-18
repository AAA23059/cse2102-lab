# Lab 03 Architecture: Pizza Store as a Maven Project

The code is the same as [lab02](../lab02/ARCHITECTURE.md). This lab is about building and testing it the standard Maven way.

## Diagram

```mermaid
flowchart LR
    subgraph proj["lab03/week2  (Maven project)"]
        POM["pom.xml<br/>JUnit 4.13.2, Java 17"]
        subgraph main["src/main/java/week2/c"]
            PS[PizzaStore]
            PF[PizzaFactory]
            PZ["Pizza and subclasses"]
            PT[PizzaType]
        end
        subgraph test["src/test/java/week2/u"]
            T1[PizzaFactoryTest]
            T2[TranslatePizzaTypeTest]
        end
    end
    PS --> PF --> PZ
    PF --> PT
    T1 --> PF
    T2 --> PT
    POM -. "mvn clean test" .-> main
    POM -. "mvn clean test" .-> test
```

## How it fits together

Maven's standard directory layout means `mvn clean test` finds the sources in `src/main/java` and the tests in `src/test/java` and runs JUnit with no manual classpath. A Java file's `package` line has to match its folder (`week2/c` gives `package week2.c;`), or the tests can't import the classes.

## Pattern discussion

- **Simple Factory and inheritance**, as in lab02.
- **Convention over configuration.** The `pom.xml` is only a few lines because Maven assumes the layout. The same project that took several manual `javac` and `java -cp` commands in lab 1 builds and tests with one command.
- **Separation of production and test code.** Tests live in a parallel source tree and are not packaged with the application.

**Lesson learned:** an IDE "update package declaration" prompt rewrote every package line to include the whole folder path, which broke compilation. Package names should always match the path below `src/main/java` or `src/test/java`.
