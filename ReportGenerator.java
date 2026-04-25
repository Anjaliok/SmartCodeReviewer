package util;

import model.Issue;
import java.util.*;

public class ReportGenerator {
    public static String generateReport(List<Issue> issues)
    {
        if (issues.isEmpty()){
            return "No issues found. code looks good!";
        }
        StringBuilder report = new StringBuilder("Analysis Report:\n\n");
         for (Issue issue : issues){
             report.append(issue.toString()).append("\n");
         }
        return report.toString();
    }
}

/*
This class is responsible for converting the list of detected issues
into a structured and readable report.

The generateReport() method takes a list of Issue objects as input.

If no issues are found, it returns a message indicating that the code is clean.

Otherwise, it builds a formatted string using StringBuilder,
which includes all issues line by line.

This separation of report generation from analysis helps maintain modular design,
making the system easier to extend and maintain.
*/
