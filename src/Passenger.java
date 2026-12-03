public class Passenger {

    int id;
    int startFloor;
    int targetFloor;
    int weight;

    long requestTime;
    long pickupTime;
    long arrivalTime;

    public Passenger(int id, int startFloor, int targetFloor, int weight) {
        this.id = id;
        this.startFloor = startFloor;
        this.targetFloor = targetFloor;
        this.weight = weight;
        this.requestTime = System.currentTimeMillis();
    }

    public String getDirection() {
        if (targetFloor > startFloor) {
            return "Вверх";
        } else {
            return "Вниз";
        }
    }
}
