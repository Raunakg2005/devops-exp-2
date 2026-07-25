// Task 6, Step 1: a plain Java program compiled and run from the
// command line (no Maven), then built by a Jenkins freestyle job.
public class HelloWorld {
    public static void main(String[] args) {
        String name = args.length > 0 ? args[0] : "DevOps";
        System.out.println("Hello, " + name + "! This Java program is built by Jenkins.");
        System.out.println("Experiment 2 - Continuous Integration using Jenkins.");
    }
}
