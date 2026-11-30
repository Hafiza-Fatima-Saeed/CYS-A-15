public class Task_40 {
    public static void main(String[] args) {
        System.out.println("Tower of Hanoi");
        int disks = 3;
        towerOfHanoi(disks, 'A', 'C', 'B');
        System.out.println("Total moves: " + ((int) Math.pow(2, disks) - 1));
    }
    public static void towerOfHanoi(int n, char fromRod, char toRod, char auxRod) {
        if (n == 1) {
            System.out.println("Move disk 1 from " + fromRod + " to " + toRod);
            return;
        }
        towerOfHanoi(n - 1, fromRod, auxRod, toRod);
        System.out.println("Move disk " + n + " from " + fromRod + " to " + toRod);
        towerOfHanoi(n - 1, auxRod, toRod, fromRod);
    }
}
