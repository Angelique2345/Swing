import javax.swing.JOptionPane;

public class SalaryReductionApp {
    public static void main(String[] args) {
        // 1. Prompt for Name, Age, and Address
        String name = JOptionPane.showInputDialog("Enter your full name:");
        String age = JOptionPane.showInputDialog("Enter your age:");
        String address = JOptionPane.showInputDialog("Enter your address:");

        // 2. Prompt for Salary
        String salaryInput = JOptionPane.showInputDialog("Enter your current salary:");

        // Convert the input string to a double for calculation
        double salary = Double.parseDouble(salaryInput);

        // Calculate 5% reduction
        double reductionAmount = salary * 0.05;
        double newSalary = salary - reductionAmount;

        // Prepare the final message
        String message = String.format(
                "User Details:\nName: %s\nAge: %s\nAddress: %s\n\n" +
                        "Salary Analysis:\nOriginal Salary: $%.2f\nReduction (5%%): $%.2f\nNew Salary: $%.2f",
                name, age, address, salary, reductionAmount, newSalary
        );

        // Display results
        JOptionPane.showMessageDialog(null, message, "Summary Results", JOptionPane.INFORMATION_MESSAGE);
    }
}
