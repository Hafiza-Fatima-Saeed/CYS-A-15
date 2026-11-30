import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Bank myBank = new Bank("My Java Bank");
        
        System.out.println("Welcome to " + myBank.getName() + " System!");

        boolean running = true;

        while (running) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Add a new Client (Person)");
            System.out.println("2. Remove a Client");
            System.out.println("3. Add an Account to a Client");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. View All Clients & Accounts");
            System.out.println("7. View Bank Total Money");
            System.out.println("8. Exit");
            System.out.print("Enter your choice (1-8): ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter CNIC: ");
                    String cnic = scanner.nextLine();
                    System.out.print("Enter Phone No: ");
                    String phone = scanner.nextLine();
                    
                    Person newPerson = new Person(name, cnic, phone);
                    Client newClient = myBank.addClient(newPerson);
                    System.out.println("Success! Added Client with ID: " + newClient.getId());
                    break;

                case 2:
                    System.out.print("Enter Client ID to remove (e.g., C1): ");
                    String clientId = scanner.nextLine();
                    boolean removed = myBank.removeClient(clientId);
                    
                    if (removed) {
                        System.out.println("Success! Client " + clientId + " and all their accounts were removed.");
                    } else {
                        System.out.println("Error: Client ID not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Client ID to add account for (e.g., C1): ");
                    String cId = scanner.nextLine();
                    Client targetClient = null;
                    for (Client c : myBank.getCList()) {
                        if (c.getId().equalsIgnoreCase(cId)) {
                            targetClient = c;
                            break;
                        }
                    }

                    if (targetClient != null) {
                        System.out.print("Enter initial deposit amount: ");
                        float initialAmount = scanner.nextFloat();
                        scanner.nextLine();
                        
                        Account newAcc = myBank.addAccount("IGNORED", initialAmount, targetClient);
                        System.out.println("Success! Account " + newAcc.getNumber() + " created for Client " + targetClient.getId());
                    } else {
                        System.out.println("Error: Client not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    String depAccNum = scanner.nextLine();
                    Account depAcc = myBank.searchAccount(depAccNum);
                    
                    if (depAcc != null) {
                        System.out.print("Enter amount to deposit: ");
                        float depAmount = scanner.nextFloat();
                        depAcc.deposit(depAmount);
                    } else {
                        System.out.println("Error: Account not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    String withAccNum = scanner.nextLine();
                    Account withAcc = myBank.searchAccount(withAccNum);
                    
                    if (withAcc != null) {
                        System.out.print("Enter amount to withdraw: ");
                        float withAmount = scanner.nextFloat();
                        withAcc.withdraw(withAmount);
                    } else {
                        System.out.println("Error: Account not found.");
                    }
                    break;

                case 6:
                    System.out.println("\n--- BANK DIRECTORY ---");
                    if (myBank.getCList().isEmpty()) {
                        System.out.println("No clients in the bank.");
                    } else {
                        for (Client c : myBank.getCList()) {
                            System.out.println(c.toString());
                            System.out.println("-----------------------");
                        }
                    }
                    break;

                case 7:
                    System.out.println("Total money stored in " + myBank.getName() + ": " + myBank.totalAmount());
                    break;

                case 8:
                    System.out.println("Exiting system. Have a great day!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 8.");
            }
        }
        
        scanner.close();
    }
}