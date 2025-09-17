package lab3;

public class lab3_1 {
    public static void main(String[] args) {
        Bus firstBus = new Bus(54, 400, 25);
        Bus secondBus = new Bus(45, 500, 30);

        firstBus.rent();
        secondBus.rent();
    }
}
