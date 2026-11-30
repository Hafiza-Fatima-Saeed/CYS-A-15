import java.util.ArrayList;
import java.util.List;

public class Client {
    private String id;
    private Person PersonDetails;
    private List<Account> AcList;
    private static int count = 1; 

    public Client(Person p) {
        this.id = "C" + count++; 
        this.PersonDetails = p;
        this.AcList = new ArrayList<>();
    }

   
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public Person getPersonDetails() { return PersonDetails; }
    public void setPersonDetails(Person personDetails) { PersonDetails = personDetails; }

    public List<Account> getAcList() { return AcList; }
    public void setAcList(List<Account> acList) { AcList = acList; }

    public float totalAmount() {
        float total = 0;
        for (Account acc : AcList) {
            total += acc.getAmount();
        }
        return total;
    }

    public void addAccount(Account a) {
        AcList.add(a);
    }

    @Override
    public String toString() {
        String details = "Client ID: " + id + "\n" + PersonDetails.toString() + "\nAccounts:\n";
        for (Account acc : AcList) {
            details += "  - " + acc.toString() + "\n";
        }
        return details;
    }

    public void withdraw(float amount, String accNo) {
        Account target = null;
        for (Account a : AcList) {
            if (a.getNumber().equals(accNo)) {
                target = a;
                break;
            }
        }
        if (target != null) {
            target.withdraw(amount);
        } else {
            System.out.println("Account " + accNo + " not found for this client.");
        }
    }

    public void deposit(float amount, String accNo) {
        Account target = null;
        for (Account a : AcList) {
            if (a.getNumber().equals(accNo)) {
                target = a;
                break;
            }
        }
        if (target != null) {
            target.deposit(amount);
        } else {
            System.out.println("Account " + accNo + " not found for this client.");
        }
    }
}