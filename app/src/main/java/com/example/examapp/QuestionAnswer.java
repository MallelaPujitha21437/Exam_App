package com.example.examapp;

import java.util.HashMap;
import java.util.Map;

public class QuestionAnswer {

    public static class QASet {
        public String question;
        public String[] choices;
        public String correctAnswer;

        public QASet(String question, String[] choices, String correctAnswer) {
            this.question = question;
            this.choices = choices;
            this.correctAnswer = correctAnswer;
        }
    }

    public static Map<String, QASet[]> topics = new HashMap<>();

    static {
        topics.put("Java", new QASet[]{
                new QASet("Which keyword is used to inherit a class in Java?",
                        new String[]{"implements", "extends", "inherits", "instanceof"},
                        "extends"),
                new QASet("What is the size of an int in Java?",
                        new String[]{"2 bytes", "4 bytes", "8 bytes", "Depends on system"},
                        "4 bytes"),
                new QASet("Which method is the entry point of a Java program?",
                        new String[]{"start()", "main()", "run()", "init()"},
                        "main()"),
                new QASet("Which of these is not a Java access modifier?",
                        new String[]{"public", "private", "protected", "package"},
                        "package"),
                new QASet("Which feature allows Java to run the same code on different platforms?",
                        new String[]{"Multithreading", "Encapsulation", "Platform Independence", "Polymorphism"},
                        "Platform Independence")
        });

        topics.put("C", new QASet[]{
                new QASet("Which symbol is used to denote a preprocessor directive in C?",
                        new String[]{"@", "#", "$", "&"},
                        "#"),
                new QASet("Which of the following is used to read a character in C?",
                        new String[]{"scanf()", "getc()", "getchar()", "fread()"},
                        "getchar()"),
                new QASet("What is the result of 5 / 2 in C?",
                        new String[]{"2", "2.5", "3", "Compilation Error"},
                        "2"),
                new QASet("Which of these is a loop control statement in C?",
                        new String[]{"goto", "return", "break", "continue"},
                        "continue"),
                new QASet("Which header file is required for printf()?",
                        new String[]{"stdlib.h", "stdio.h", "conio.h", "math.h"},
                        "stdio.h")
        });

        topics.put("DBMS", new QASet[]{
                new QASet("What does SQL stand for?",
                        new String[]{"Structured Query Language", "Strong Question List", "Sequential Query Logic", "None of these"},
                        "Structured Query Language"),
                new QASet("Which of these is a valid SQL command?",
                        new String[]{"SELECT", "GET", "FETCH", "CHOOSE"},
                        "SELECT"),
                new QASet("What type of key uniquely identifies each row in a table?",
                        new String[]{"Primary Key", "Foreign Key", "Candidate Key", "Composite Key"},
                        "Primary Key"),
                new QASet("Which of the following normal forms removes partial dependency?",
                        new String[]{"1NF", "2NF", "3NF", "BCNF"},
                        "2NF"),
                new QASet("Which SQL clause is used to filter rows?",
                        new String[]{"WHERE", "HAVING", "ORDER BY", "GROUP BY"},
                        "WHERE")
        });

        topics.put("CN", new QASet[]{
                new QASet("Which device connects multiple networks together?",
                        new String[]{"Switch", "Router", "Hub", "Repeater"},
                        "Router"),
                new QASet("What does HTTP stand for?",
                        new String[]{"Hyper Transfer Text Protocol", "Hyper Text Transfer Protocol", "High Text Transfer Protocol", "None"},
                        "Hyper Text Transfer Protocol"),
                new QASet("Which layer of OSI model deals with end-to-end communication?",
                        new String[]{"Network", "Transport", "Session", "Application"},
                        "Transport"),
                new QASet("Which protocol is used to send emails?",
                        new String[]{"SMTP", "FTP", "SNMP", "HTTP"},
                        "SMTP"),
                new QASet("Which of the following uses 32-bit addressing?",
                        new String[]{"IPv4", "IPv6", "MAC", "DNS"},
                        "IPv4")
        });

        topics.put("DSA", new QASet[]{
                new QASet("Which data structure uses FIFO order?",
                        new String[]{"Stack", "Queue", "Array", "Linked List"},
                        "Queue"),
                new QASet("Which sorting algorithm has the best average-case time complexity?",
                        new String[]{"Bubble Sort", "Quick Sort", "Selection Sort", "Insertion Sort"},
                        "Quick Sort"),
                new QASet("What is the time complexity of binary search?",
                        new String[]{"O(n)", "O(log n)", "O(n log n)", "O(1)"},
                        "O(log n)"),
                new QASet("Which data structure is used for recursion?",
                        new String[]{"Queue", "Stack", "Tree", "Graph"},
                        "Stack"),
                new QASet("Which traversal method accesses nodes in the order: left, root, right?",
                        new String[]{"Preorder", "Inorder", "Postorder", "Level Order"},
                        "Inorder")
        });
    }


    public static QASet[] getQuestionsByTopic(String topic) {
        return topics.get(topic);
    }
}
