import java.util.Random;

public class PassengerGenerator {

    int floors;
    int minInterval;
    int maxInterval;

    Random random = new Random();

    public PassengerGenerator(int floors, int minInterval, int maxInterval) {

        this.floors = floors;
        this.minInterval = minInterval;
        this.maxInterval = maxInterval;
    }

    public Passenger generatePassenger(int id) {

        int startFloor = random.nextInt(floors) + 1;
        int targetFloor = random.nextInt(floors) + 1;

        while (targetFloor == startFloor) {
            targetFloor = random.nextInt(floors) + 1;
        }

        int weight = random.nextInt(66) + 45;

        return new Passenger(id, startFloor, targetFloor, weight);
    }

    public int generateInterval() {

        return random.nextInt(maxInterval - minInterval + 1) + minInterval;
    }
}
