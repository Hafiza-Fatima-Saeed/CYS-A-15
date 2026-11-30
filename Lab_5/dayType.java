public class dayType{
    private int day;
    private String[] daysofweek = {"Sun", "Mon", "Tue", "Wed", "Thurs", "Sat", "Fri"};

    public dayType() {
        this.day = 0;
    }

    public dayType(int d) {
        setDay(d);
    }

    public void setDay(int d) {
        if(day>=0 && day<=6){
            this.day = d;
        }
    }

    public void printDay(){
        System.out.println(daysofweek[this.day]);
    }

    public String returnDay(){
        return daysofweek[this.day];
    }

    public String returnNextDay(){
        int next = (this.day + 1) % 7;
        return daysofweek[next];
    }

    public String returnPreviousDay(){
        int pre = (this.day + 6) % 7 ;
        return daysofweek[pre];
    }

    public String addDays(int daystoadd){
        int newday = (this.day + daystoadd) % 7;
        return daysofweek[newday];
    }

    public static void main(String[] args) {
        dayType T = new dayType();
        T.setDay(3);
        T.printDay();
        System.out.println(T.returnDay());
        System.out.println(T.returnNextDay());
        System.out.println(T.returnPreviousDay());
        System.out.println(T.addDays(4));
        System.out.println(T.addDays(15));
    }
}