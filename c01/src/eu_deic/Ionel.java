package eu_deic;

class Certificate {
    private String studentName;
    private String courseName;
    private String issueDate;

    public Certificate(String studentName, String courseName, String issueDate) {
        this.studentName = studentName;
        this.courseName = courseName;
        this.issueDate = issueDate;
    }

    // Getters
    public String getStudentName() {
        return studentName;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getIssueDate() {
        return issueDate;
    }

    // Setters
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setIssueDate(String issueDate) {
        this.issueDate = issueDate;
    }

    // Optional: Display method
    public void printCertificate() {
        System.out.println("---- Certificate of Completion ----");
        System.out.println("Student: " + studentName);
        System.out.println("Course: " + courseName);
        System.out.println("Issued on: " + issueDate);
        System.out.println("-----------------------------------");
    }
} // end class Certificate
class ProgMainOopCert {
    public static void main(String[] args) {
        // Create certificate object
        Certificate cert1 = new Certificate(
                "Alice Johnson",
                "Java Programming",
                "2026-02-17"
        );
        Certificate cert2 = cert1;

        cert1.printCertificate();
        cert2.printCertificate();

        cert2.setStudentName("X");

        cert1.printCertificate();
        cert2.printCertificate();
    } //end main
} // end class ProgMain
