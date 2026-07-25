package com.devopslab;

/**
 * Sample application built by Jenkins in DevOps Lab Experiment 2.
 * Kept deliberately small so the focus stays on the CI pipeline,
 * not the code. The {@link #add(int, int)} method is exercised by
 * the JUnit test that Jenkins runs automatically on every build.
 */
public class App {

    /** Returns a friendly greeting used by the CLI entry point. */
    public String greet(String name) {
        return "Hello, " + name + "! Built by Jenkins CI.";
    }

    /** Simple pure function so the automated test has something to assert. */
    public int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        String who = args.length > 0 ? args[0] : "DevOps";
        App app = new App();
        System.out.println(app.greet(who));
        System.out.println("2 + 3 = " + app.add(2, 3));
    }
}
