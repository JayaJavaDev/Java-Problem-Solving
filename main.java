public class main {
    public static void main(String[] args) {

        int marks = 80;
        marks += 5;

        // 3. Determine Grade using if-else
        String grade;

        if (marks >= 90 && marks <= 100) {
            grade = "A";
        }
        else if (marks >= 70 && marks <= 89) {
            grade = "B";
        }
        else if (marks >= 50 && marks <= 69) {
            grade = "C";
        }
        else {
            grade = "F";
        }



        // 4. Determine Pass/Fail using ternary operator

        String result = (marks >= 50) ? "Pass" : "Fail";


        // 5.  switch statement
        String remark;

        switch (grade) {
            case "A":
                remark = "Excellent!";
                break;

            case "B":
                remark = "Good";
                break;

            case "C":
                remark = "Average";
                break;

            case "F":
                remark = "Needs Improvement";
                break;

            default:
                remark = "Invalid Grade";
        }

        

        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
        System.out.println("Result: " + result);
        System.out.println("Remark: " + remark);
    }
}
