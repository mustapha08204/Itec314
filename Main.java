
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        // You can call any of these methods:
        printFirstName();
        printLastName();
        printFullName();
    }

    // Method to get and print first name
    public static void printFirstName() {
        String firstName = JOptionPane.showInputDialog("Enter your first name:");
        System.out.println("Your first name is: " + firstName);
    }

    // Method to get and print last name
    public static void printLastName() {
        String lastName = JOptionPane.showInputDialog("Enter your last name:");
        System.out.println("Your last name is: " + lastName);
    }

    // Method to get both first and last name
    public static void printFullName() {
        String fullName = JOptionPane.showInputDialog("Enter your first name:");
        int blank = fullName.indexOf(" ");
        JOptionPane.showMessageDialog(null, "Your full name is: " + fullName.substring(0, blank));

    }
}
