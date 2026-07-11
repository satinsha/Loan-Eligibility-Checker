
import java.util.Scanner;

public class Main {
public static void main(String[]args){

    Scanner scanner =
            new  Scanner(System.in);

    System.out.print("Enter applicant name");
    String applicantName=scanner.nextLine();
    System.out.print("Enter applicant ID");
    String applicantID=scanner.next();
    System.out.print("Enter Loan Type(Personal/home/vehicle/education);");
    String loanType=scanner.next();
    System.out.print("Enter Age");
    int age =scanner.nextInt();

    System.out.print("Enter salary");
    int salary =scanner.nextInt();
    System.out.print("Is the applicant employed?(true/false):");
    boolean employed =
    scanner.nextBoolean();



    System.out.print("Do you have any existing loan? (yes/no): ");
    String loanStatus = scanner.next();

    int existingDebt = 0;
    if (loanStatus.equalsIgnoreCase("yes")) {
        System.out.print("Enter existing debt amount: ");
        existingDebt = scanner.nextInt();
    }
    System.out.print("Enter Loanamount");
    int loanAmount =scanner.nextInt();

    System.out.print("Enter Interest Rate(without %): ");
    double interestRate = scanner.nextDouble();

    System.out.print("Enter Loan Tenure (Years): ");
    int years = scanner.nextInt();

    double interest = (loanAmount * interestRate * years) / 100;

    double totalRepayment = loanAmount + interest;

    System.out.println("Interest Amount : ₹" + interest);
    System.out.println("Total Repayment : ₹" + totalRepayment);


    System.out.println("ApplicantName:" + applicantName);
    System.out.println("ApplicantID:" + applicantID);
    System.out.println("Loan Type:" + loanType);
    System.out.println("Age:" + age);
    System.out.println("Salary:"+ salary);
    System.out.println("Existing Debt:"+existingDebt);
    System.out.println("Employment status :"+employed);
    System.out.println("LoanAmount:"+loanAmount);



    if (age < 18) {
        System.out.println(" Loan Rejected ");
    System.out.println("Reason: Age Requirements not satisfied");


    } else if (salary < 35000) {
        System.out.println("Loan Rejected");
         System.out.println("Reason:Salary is below minimum required");

    } else if (employed == false) {
        System.out.println("Loan Rejected");
        System .out.println("Reason:Applicant is currently unemployed");
    } else if (loanAmount > salary * 10 ) {
        System.out.println("Loan Rejected");
                System.out.println ("Reason: Loan amount exceeds the eligible limit.");
    } else if  (existingDebt > 100000) {
        System.out.println("Loan Rejected");
        System.out.println("Reason: Loan amount exceeds the eligible limit.");
    } else {
        System.out.println("Loan approved");


    }System.out.println("========================================");
    System.out.println("      LOAN APPLICATION SUMMARY");
    System.out.println("========================================");

    System.out.println("Applicant ID      : " + applicantID);
    System.out.println("Applicant Name    : " + applicantName);
    System.out.println("Loan Type         : " + loanType);
    System.out.println("Age               : " + age);
    System.out.println("Salary            : ₹" + salary);
    System.out.println("Employment Status : " + employed);
    System.out.println("Existing Debt     : ₹" + existingDebt);
    System.out.println("Loan Amount       : ₹" + loanAmount);
    System.out.println("Interest Rate     : " + interestRate + "%");
    System.out.println("Loan Tenure       : " + years + " Years");
    System.out.println("Interest Amount   : ₹" + interest);
    System.out.println("Total Repayment   : ₹" + totalRepayment);

    System.out.println("========================================");
    System.out.println("End of Loan Application Summary");
    System.out.println("========================================");





    {

    }




























}
}

