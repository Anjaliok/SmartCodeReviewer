package service;

import model.Issue;
import java.util.*;
public class CodeAnalyzer {
    public List<Issue> analyze(String code){
        List<Issue> issues = new ArrayList<>();

        //Basic rule: check for missing semicolon
        if (!code.contains(";")){
            issues.add(new Issue("Error", "Possible missing semicolon..."));
        }

        //Check for loops
        if (code.contains("for") || code.contains("while")){
            issues.add(new Issue("Info", "Loop detected in code..."));
        }

        //Check short variable names
        String[] words = code.split("\\W+");
        for (String word : words){
            if (word.length() == 1 && Character.isLetter(word.charAt(0))){
                issues.add(new Issue("Warning", "Variable name '"+ word +"' is too short." ));
            }
        }

        //Nested loop detection
        int loopCount = 0;
        if (code.contains("for")){
            loopCount++;
        }
        if (code.contains("while")){
            loopCount++;
        }

        if(loopCount > 1){
            issues.add(new Issue("Warning", "Possible nested loops (high complexity)"));
        }

        //Check long method
        if (code.length() > 300){
            issues.add(new Issue("Warning" , "Code is too long, consider breaking into methods"));
        }

        //Detect System.out overuse
        int printCount = code.split("System.out").length-1;
        if (printCount > 3){
            issues.add(new Issue("Info", "Too many print statements"));
        }

        //Detect if no comments
        if (code.contains("//")){
            issues.add(new Issue("Suggestion", "Consider adding comments for readability"));
        }

        return issues;
    }
}


/*
This class contains the core logic of the Smart Code Reviewer.

The analyze() method takes source code as input in the form of a string
and returns a list of detected issues.

We use rule-based analysis, where different conditions are checked using
string operations like contains() and split().

For example:
- Checking for missing semicolons
- Detecting loops using keywords like 'for' and 'while'
- Identifying poor variable names by analyzing words
- Estimating complexity by counting loops

Each detected problem is added to a list as an Issue object.

This class demonstrates logical thinking and pattern detection,
and acts as the brain of the application by analyzing code without executing it.
*/