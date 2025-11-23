import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;


class Customer {
    private int id;
    private String name;
    private String serviceType;

    public Customer(int id, String name, String serviceType) {
        this.id = id;
        this.name = name;
        this.serviceType = serviceType;
    }

    public String toString() {
        return "Customer ID: " + id + ", Name: " + name + ", Service: " + serviceType;
    }
}

public class Main {
    public static void main(String[] args) {
        Queue<Customer> queue = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- BANK CUSTOMER QUEUE SYSTEM ---");
            System.out.println("1. Add Customer to Queue");
            System.out.println("2. Serve Next Customer");
            System.out.println("3. Display Queue");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Customer ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); 
                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Service Type (Deposit/Withdraw/Loan etc): ");
                    String serviceType = sc.nextLine();

                    Customer c = new Customer(id, name, serviceType);
                    queue.add(c);
                    System.out.println("Customer added to the queue.");
                    break;

                case 2:
                    if (queue.isEmpty()) {
                        System.out.println("No customers in queue.");
                    } else {
                        Customer served = queue.poll();
                        System.out.println("Serving: " + served);
                    }
                    break;

                case 3:
                    if (queue.isEmpty()) {
                        System.out.println("Queue is empty.");
                    } else {
                        System.out.println("\nCurrent Queue:");
                        for (Customer customer : queue) {
                            System.out.println(customer);
                        }
                    }
                    break;

                case 4:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}
