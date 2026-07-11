import javax.swing.*;
import java.awt.*;

public class LoanEligibilityGUI extends JFrame {

    private JTextField txtName;
    private JTextField txtId;
    private JTextField txtAge;
    private JTextField txtSalary;
    private JTextField txtDebt;
    private JTextField txtLoanAmount;
    private JTextField txtInterest;
    private JTextField txtYears;

    private JComboBox<String> cmbLoanType;

    private JCheckBox chkEmployed;
    private JCheckBox chkExistingLoan;

    private JTextArea txtResult;


    public LoanEligibilityGUI() {

        setTitle("Loan Eligibility Checker");

        setSize(700, 700);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));


        // TITLE

        JLabel title = new JLabel(
                "LOAN ELIGIBILITY CHECKER",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 24));

        add(title, BorderLayout.NORTH);


        // CREATE INPUT FIELDS

        txtName = new JTextField();

        txtId = new JTextField();

        txtAge = new JTextField();

        txtSalary = new JTextField();

        txtDebt = new JTextField();

        txtLoanAmount = new JTextField();

        txtInterest = new JTextField();

        txtYears = new JTextField();


        // LOAN TYPES

        cmbLoanType = new JComboBox<>(new String[]{

                "Personal",

                "Home",

                "Vehicle",

                "Education"

        });


        // CHECK BOXES

        chkEmployed = new JCheckBox("Yes");

        chkExistingLoan = new JCheckBox("Yes");


        // FORM PANEL

        JPanel formPanel = new JPanel();

        formPanel.setLayout(new GridLayout(11, 2, 10, 10));


        formPanel.add(new JLabel("Applicant Name:"));

        formPanel.add(txtName);


        formPanel.add(new JLabel("Applicant ID:"));

        formPanel.add(txtId);


        formPanel.add(new JLabel("Loan Type:"));

        formPanel.add(cmbLoanType);


        formPanel.add(new JLabel("Age:"));

        formPanel.add(txtAge);


        formPanel.add(new JLabel("Salary:"));

        formPanel.add(txtSalary);


        formPanel.add(new JLabel("Employed:"));

        formPanel.add(chkEmployed);


        formPanel.add(new JLabel("Existing Loan:"));

        formPanel.add(chkExistingLoan);


        formPanel.add(new JLabel("Existing Debt:"));

        formPanel.add(txtDebt);


        formPanel.add(new JLabel("Loan Amount:"));

        formPanel.add(txtLoanAmount);


        formPanel.add(new JLabel("Interest Rate (%):"));

        formPanel.add(txtInterest);


        formPanel.add(new JLabel("Loan Tenure (Years):"));

        formPanel.add(txtYears);


        add(formPanel, BorderLayout.CENTER);


        // BUTTONS

        JButton checkButton = new JButton("Check Eligibility");

        JButton resetButton = new JButton("Reset");

        JButton exitButton = new JButton("Exit");


        JPanel buttonPanel = new JPanel();

        buttonPanel.add(checkButton);

        buttonPanel.add(resetButton);

        buttonPanel.add(exitButton);


        // RESULT AREA

        txtResult = new JTextArea(14, 50);

        txtResult.setEditable(false);

        txtResult.setFont(new Font("Monospaced", Font.PLAIN, 14));


        JScrollPane scrollPane = new JScrollPane(txtResult);


        JPanel bottomPanel = new JPanel(new BorderLayout());

        bottomPanel.add(buttonPanel, BorderLayout.NORTH);

        bottomPanel.add(scrollPane, BorderLayout.CENTER);


        add(bottomPanel, BorderLayout.SOUTH);


        // BUTTON ACTIONS

        checkButton.addActionListener(e -> checkEligibility());

        resetButton.addActionListener(e -> resetForm());

        exitButton.addActionListener(e -> System.exit(0));
    }


    private void checkEligibility() {

        try {

            String applicantName = txtName.getText();

            String applicantID = txtId.getText();

            String loanType =
                    (String) cmbLoanType.getSelectedItem();


            int age =
                    Integer.parseInt(txtAge.getText());


            double salary =
                    Double.parseDouble(txtSalary.getText());


            boolean employed =
                    chkEmployed.isSelected();


            boolean existingLoan =
                    chkExistingLoan.isSelected();


            double existingDebt = 0;


            if (existingLoan) {

                existingDebt =
                        Double.parseDouble(txtDebt.getText());

            }


            double loanAmount =
                    Double.parseDouble(txtLoanAmount.getText());


            double interestRate =
                    Double.parseDouble(txtInterest.getText());


            int years =
                    Integer.parseInt(txtYears.getText());


            // CALCULATE INTEREST

            double interest =

                    (loanAmount * interestRate * years) / 100;


            double totalRepayment =

                    loanAmount + interest;


            // ELIGIBILITY LOGIC FROM YOUR CONSOLE PROGRAM

            String status;


            if (age < 18) {

                status =
                        "LOAN REJECTED\n" +
                                "Reason: Age requirements not satisfied";


            } else if (salary < 35000) {

                status =
                        "LOAN REJECTED\n" +
                                "Reason: Salary is below minimum required";


            } else if (!employed) {

                status =
                        "LOAN REJECTED\n" +
                                "Reason: Applicant is currently unemployed";


            } else if (loanAmount > salary * 10) {

                status =
                        "LOAN REJECTED\n" +
                                "Reason: Loan amount exceeds eligible limit";


            } else if (existingDebt > 100000) {

                status =
                        "LOAN REJECTED\n" +
                                "Reason: Existing debt exceeds eligible limit";


            } else {

                status = "LOAN APPROVED";

            }


            // DISPLAY LOAN SUMMARY

            txtResult.setText(

                    "========================================\n" +

                            "        LOAN APPLICATION SUMMARY\n" +

                            "========================================\n\n" +

                            "Applicant ID       : " + applicantID + "\n" +

                            "Applicant Name     : " + applicantName + "\n" +

                            "Loan Type          : " + loanType + "\n" +

                            "Age                : " + age + "\n" +

                            "Salary             : ₹" + salary + "\n" +

                            "Employment Status  : " + employed + "\n" +

                            "Existing Debt      : ₹" + existingDebt + "\n" +

                            "Loan Amount        : ₹" + loanAmount + "\n" +

                            "Interest Rate      : " + interestRate + "%\n" +

                            "Loan Tenure        : " + years + " Years\n" +

                            "Interest Amount    : ₹" + interest + "\n" +

                            "Total Repayment    : ₹" + totalRepayment + "\n\n" +

                            "----------------------------------------\n" +

                            status +

                            "\n========================================"
            );


        } catch (NumberFormatException exception) {

            JOptionPane.showMessageDialog(

                    this,

                    "Please enter valid numbers in all required fields.",

                    "Input Error",

                    JOptionPane.ERROR_MESSAGE

            );

        }

    }


    private void resetForm() {

        txtName.setText("");

        txtId.setText("");

        txtAge.setText("");

        txtSalary.setText("");

        txtDebt.setText("");

        txtLoanAmount.setText("");

        txtInterest.setText("");

        txtYears.setText("");

        chkEmployed.setSelected(false);

        chkExistingLoan.setSelected(false);

        cmbLoanType.setSelectedIndex(0);

        txtResult.setText("");

    }


    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            LoanEligibilityGUI application =
                    new LoanEligibilityGUI();

            application.setVisible(true);

        });

    }

}