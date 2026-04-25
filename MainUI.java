package ui;

import javax.swing.*;
import service.CodeAnalyzer;
import util.ReportGenerator;
import model.Issue;

import java.awt.*;
import java.util.List;

public class MainUI {
    public static void main(String[] args)
    {
        JFrame frame = new JFrame("Smart Code Reviewer");
        frame.setSize(500,500);
        frame.setLayout(null);

        JTextArea inputArea = new JTextArea();
        inputArea.setBounds(50,50,400,150);

        JTextArea outputArea = new JTextArea();
        outputArea.setBounds(50,300,400,120);
        outputArea.setEditable(false);

        JButton analyzeBtn = new JButton("Analyze code");
        analyzeBtn.setBounds(150, 220, 200,30);

        frame.getContentPane().setBackground(Color.WHITE);
        inputArea.setBorder(BorderFactory.createTitledBorder("Enter code"));
        outputArea.setBorder(BorderFactory.createTitledBorder("Analysis Result"));

        frame.add(inputArea);
        frame.add(analyzeBtn);
        frame.add(outputArea);

        CodeAnalyzer analyzer = new CodeAnalyzer();
        analyzeBtn.addActionListener(e->{
            String code = inputArea.getText();

            List<Issue> issues = analyzer.analyze(code);

            String report = ReportGenerator.generateReport(issues);

            outputArea.setText(report);
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}


/*
This class provides the graphical user interface using Java Swing.

A JFrame is used as the main window, which contains:
- A JTextArea for input (where user pastes code)
- A JTextArea for output (to display analysis result)
- A JButton to trigger analysis

When the button is clicked, the ActionListener is executed:
- It reads the input code from the text area
- Passes it to CodeAnalyzer for processing
- Receives the list of issues
- Converts them into a report using ReportGenerator
- Displays the result in the output area

The layout is kept simple using absolute positioning.

This class connects the user interface with backend logic,
making the application interactive and user-friendly.
*/