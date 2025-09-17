package lab3;

public class Bus {
    private int seats;
    private double price;
    private int busySeats;

    public Bus(){
        this.seats = 0;
        this.price = 0;
        this.busySeats = 0;
    }

    public Bus(Bus bus){
        this.seats = bus.seats;
        this.price = bus.price;
        this.busySeats = bus.busySeats;
    }

    public Bus(int seats, double price, int busySeats){
        this.seats = seats;
        this.price = price;
        this.busySeats = busySeats;
    }

    public int getBusySeats() {
        return this.busySeats;
    }

    public void setBusySeats(int busySeats) {
        this.busySeats = busySeats;
    }

    public int getSeats(){
        return this.seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public double getPrice() {
        return this.price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int countFreeSeats(){
        return this.seats - this.busySeats;
    }

    public boolean isFree(){
        return (this.busySeats == 0);
    }

    public double isPrice(){
        return this.busySeats * this.price;
    }

    public void rent(){
        if (isPrice() > 11000)
            System.out.println("Поездка на автобусе рентабельна");
        else
            System.out.println("Поездка на автобусе не рентабельна");
    }
}
