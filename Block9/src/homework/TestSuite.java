package homework;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TestSuite {
    public String suiteName;
    public List<TestCase> testCases;

    public TestSuite (String name){
        suiteName = name;
        testCases = new ArrayList<>();
    }

    public TestCase findByTitle(String titleToSearch){

        if ( testCases.stream().filter(x -> x.getTestCaseTitle().contains(titleToSearch)).findFirst().isPresent()){
           return testCases.stream().filter(x -> x.getTestCaseTitle().contains(titleToSearch)).findFirst().get();
        }
        throw new IllegalArgumentException("Title not found");
    }

     public void addTestCase(TestCase testCase){
         testCases.add(testCase);

     }
    public void addTestCases(List<TestCase> testCases){
        this.testCases.addAll(testCases);

    }


}
