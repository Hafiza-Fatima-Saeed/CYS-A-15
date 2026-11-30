class Account {
    private String number; 
    private float amount;
    private Client ACholder; 
    private static int count = 1000; 

    // Constructor
    public Account(float amount, Client holder) {
        this.number = String.valueOf(count++);
        this.amount = amount;
        this.ACholder = holder;
    }

    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }

    public float getAmount() { return amount; }
    public void setAmount(float amount) { this.amount = amount; }

    public Client getACholder() { return ACholder; }
    public void setACholder(Client ACholder) { this.ACholder = ACholder; }

    public float withdraw(float amt) {
        if (amt <= amount) {
            amount -= amt;
            System.out.println("Withdrawn: " + amt + " from Account " + number);
        } else {
            System.out.println("Insufficient funds in Account " + number);
        }
        return amount;
    }

    public float deposit(float amt) {
        amount += amt;
        System.out.println("Deposited: " + amt + " to Account " + number);
        return amount;
    }

    @Override
    public String toString() {
        return "Acc No: " + number + ", Balance: " + amount + ", Holder: " + ACholder.getPersonDetails().getName();
    }
}