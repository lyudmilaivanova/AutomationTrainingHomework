package homework;

import java.util.ArrayList;
import java.util.List;

public class Program {
    public static void main(String[] args) {



        //Създайте клас TestSuite с List<TestCase>: add(), size() и findByTitle(title),
        // който връща null, ако няма такъв тест кейс.

        List<TestCase> testCaseList = new ArrayList<>();
        testCaseList.add(new TestCase("RandomTestOne"));
        testCaseList.add(new TestCase("RandomTestTwo"));
        testCaseList.add(new TestCase("RandomTestThree"));

        System.out.println("Size is: " + testCaseList.size());
        TestSuite testIt = new TestSuite("FirstTestSuite");
        testIt.addTestCases(testCaseList);
        System.out.println(testIt.findByTitle("RandomTest").getTestCaseTitle());





    }
}
