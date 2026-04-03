package org.example;

import org.example.runner.MyTestRunner;
import org.example.tests.SampleTests;

public class Main {
    public static void main(String[] args) throws Exception {
        MyTestRunner.run(SampleTests.class);
    }
}
