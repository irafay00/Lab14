package lab7;

import java.util.Scanner;

class Marksheet {
    // Attributes
    private String studentName;
    private int totalMarks;
    private int obtainedMarks;

    // Constructor
    public Marksheet(String studentName, int totalMarks, int obtainedMarks) {
        this.studentName = studentName;
        this.totalMarks = totalMarks;
        this.obtainedMarks = obtainedMarks;
    }

    // Method to calculate percentage
    public double calculatePercentage() {
        return (obtainedMarks * 100.0) / totalMarks;
    }

    // Method to calculate grade
    public String calculateGrade() {
        double percentage = calculatePercentage();

        if (percentage >= 90) return "A+";
        else if (percentage >= 80) return "A";
        else if (percentage >= 70) return "B";
        else if (percentage >= 60) return "C";
        else if (percentage >= 50) return "D";
        else return "F";
    }

    // Method to calculate GPA
    public double calculateGPA() {
        String grade = calculateGrade();

        switch (grade) {
            case "A+": return 4.0;
            case "A":  return 3.7;
            case "B":  return 3.0;
            case "C":  return 2.0;
            case "D":  return 1.0;
            default:   return 0.0;
        }
    }

    // Method to display the marksheet
    public void displayMarksheet() {
        System.out.println("\n============================");
        System.out.println("        MARKSHEET");
        System.out.println("============================");
        System.out.println("Student Name : " + studentName);
        System.out.println("Total Marks  : " + totalMarks);
        System.out.println("Obtained Marks: " + obtainedMarks);
        System.out.printf("Percentage   : %.2f%%\n", calculatePercentage());
        System.out.println("Grade        : " + calculateGrade());
        System.out.println("GPA          : " + calculateGPA());
        System.out.println("============================");
    }


// Driver Class
    public static void main(String[] args) {
    	Scanner sc=new Scanner(System.in);
    	
    	System.out.print("Enter Student Name: ");
    	String name=sc.nextLine();
    	
    	System.out.print("Enter Total Marks: ");
        int total = sc.nextInt();

        System.out.print("Enter Obtained Marks: ");
        int obtained = sc.nextInt();

        Marksheet ms=new Marksheet(name, total, obtained);
        
        ms.displayMarksheet();
        
        sc.close();
        
        
        
        
    }
}

