import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Bank {
    private String name;
    private List<Client> CList;
    private List<Account> AcList;

    public Bank(String name) {
        this.name = name;
        this.CList = new ArrayList<>();
        this.AcList = new ArrayList<>();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Client> getCList() { return CList; }
    public void setCList(List<Client> CList) { this.CList = CList; }

    public List<Account> getAcList() { return AcList; }
    public void setAcList(List<Account> AcList) { this.AcList = AcList; }

    public Client addClient(Person p) {
        Client c = new Client(p);
        CList.add(c);
        return c;
    }

    public Account addAccount(String id, float amount, Client c) {
        Account acc = new Account(amount, c);
        AcList.add(acc);      
        c.addAccount(acc);    
        return acc;
    }

    public Account searchAccount(String id) {
        for (Account a : AcList) {
            if (a.getNumber().equals(id)) {
                return a;
            }
        }
        return null;
    }

    public boolean removeClient(String id) {
        Client clientToRemove = null;
        for (Client c : CList) {
            if (c.getId().equals(id)) {
                clientToRemove = c;
                break;
            }
        }

        if (clientToRemove != null) {
            List<String> accountsToRemove = new ArrayList<>();
            for(Account acc : clientToRemove.getAcList()){
                accountsToRemove.add(acc.getNumber());
            }

            Iterator<Account> iterator = AcList.iterator();
            while (iterator.hasNext()) {
                Account acc = iterator.next();
                if (accountsToRemove.contains(acc.getNumber())) {
                    iterator.remove();
                }
            }
            CList.remove(clientToRemove);
            return true;
        }
        return false;
    }

    public float totalAmount() {
        float total = 0;
        for (Account acc : AcList) {
            total += acc.getAmount();
        }
        return total;
    }

    public Client searchCustomerDetail(String CNIC) {
        for (Client c : CList) {
            if (c.getPersonDetails().getCNIC().equals(CNIC)) {
                return c;
            }
        }
        return null;
    }
}