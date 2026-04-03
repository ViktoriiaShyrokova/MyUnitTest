package org.example.runner;

import org.example.annotations.MyAfterEach;
import org.example.annotations.MyBeforeEach;
import org.example.annotations.MyDisabled;
import org.example.annotations.MyTest;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class MyTestRunner {
    public static void run(Class<?> testClass) throws Exception {
        // MyTestRunner.run(SampleTests.class)
        System.out.println("=== Running: " + testClass.getSimpleName() + " ===\n");

        // Step 1: Create instance by Singleton
        Object instance = testClass.getDeclaredConstructor().newInstance();

        // Step 2: Get all methods of instance
        Method[] allMethods = testClass.getDeclaredMethods();

        // Step 3: Find methods - setUp() and tearDown()
        Method beforeEach = null;
        Method afterEach = null;

        for (Method method : allMethods) {
            if (method.isAnnotationPresent(MyBeforeEach.class)) {
                beforeEach = method;
            }
            if (method.isAnnotationPresent(MyAfterEach.class)) {
                afterEach = method;
            }
        }

        // Step 4: Create list of test-method
        List<Method> testMethods = new ArrayList<>();

        for (Method method : allMethods) {
            if (method.isAnnotationPresent(MyTest.class))
                testMethods.add(method);
        }

        // Step 5: Create counter of test
        int passed = 0;
        int skipped = 0;
        int failed = 0;

        // Step 6: Loop of test methods and run them
        for (Method testMethod : testMethods) {
            // Check for MyDisabled
            if (testMethod.isAnnotationPresent(MyDisabled.class)) {
                MyDisabled disabled = testMethod.getAnnotation(MyDisabled.class);
                String reason = disabled.reason();

                // Output message
                if (reason.isEmpty())
                    System.out.println("[SKIPPED] " + testMethod.getName());
                else
                    System.out.println("[SKIPPED] " + testMethod.getName() + ": " + reason);

                skipped++;
                continue;
            }

            if (beforeEach != null) {
                beforeEach.invoke(instance);
            }

            //
            try {
                testMethod.invoke(instance);
                System.out.println("[PASSED] + " + testMethod.getName());
                passed++;
            } catch (InvocationTargetException e) {
                System.out.println("[FAILED] " + testMethod.getName() + ": " + e.getCause().getMessage());
                failed++;
            }

            if (afterEach != null) {
                afterEach.invoke(instance);
            }

            System.out.println();
        }

        int total = passed + skipped + failed;

        System.out.printf("Total: %d | Passed: %d | Failed: %d | Skipped: %d%n",
                total, passed, failed, skipped);
    }
}











