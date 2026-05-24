import java.sql.*;
import java.util.Scanner;

public class ExpenseApp {
    public static void main(String[] args) {

        try {
            Class.forName("org.postgresql.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/expensedb",
                    "postgres",
                    "987654321"   // <---1
                    // Enter ur password
            );

            Scanner sc = new Scanner(System.in);
            Statement st = con.createStatement();

            while(true) {
                System.out.println("\n===== Expense Tracker =====");
                System.out.println("1. Add Expense");
                System.out.println("2. View Expenses");
                System.out.println("3. Update Expense");
                System.out.println("4. Delete Expense");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();

                if(choice == 1) {
                    System.out.print("Enter amount: ");
                    double amount = sc.nextDouble();

                    System.out.print("Enter category: ");
                    String category = sc.next();

                    System.out.print("Enter description: ");
                    String desc = sc.next();

                    st.executeUpdate(
                            "INSERT INTO expenses(amount, category, description) VALUES ("
                                    + amount + ", '" + category + "', '" + desc + "')"
                    );

                    System.out.println(" Expense Added");

                }
                else if(choice == 2) {
                    ResultSet rs = st.executeQuery("SELECT * FROM expenses");

                    while(rs.next()) {
                        System.out.println(
                                rs.getInt("id") + " | " +
                                        rs.getDouble("amount") + " | " +
                                        rs.getString("category") + " | " +
                                        rs.getDate("expense_date") + " | " +
                                        rs.getString("description")
                        );
                    }

                }
                else if(choice == 3) {
                    System.out.print("Enter ID to update: ");
                    int id = sc.nextInt();

                    System.out.print("Enter new amount: ");
                    double amount = sc.nextDouble();

                    st.executeUpdate(
                            "UPDATE expenses SET amount = " + amount + " WHERE id = " + id
                    );

                    System.out.println(" Expense Updated");

                }
                else if(choice == 4) {
                    System.out.print("Enter ID to delete: ");
                    int id = sc.nextInt();

                    st.executeUpdate(
                            "DELETE FROM expenses WHERE id = " + id
                    );

                    System.out.println(" Expense Deleted");

                }
                else if(choice == 5) {
                    System.out.println("Exiting...");
                    break;
                }
                else {
                    System.out.println("Invalid choice");
                }
            }

            con.close();

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}