import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;

public class Elevator extends Thread {

    int id;
    volatile int currentFloor;
    int capacity;
    int currentWeight;
    int transportedPassengers;

    volatile int direction = 0;
    volatile boolean running = true;
    volatile boolean busy = false;

    LinkedBlockingQueue<Passenger> requests = new LinkedBlockingQueue<>();

    ArrayList<Passenger> passengers = new ArrayList<>();

    public Elevator(int id, int capacity) {
        this.id = id;
        this.capacity = capacity;
        this.currentFloor = 1;
        this.currentWeight = 0;
        this.transportedPassengers = 0;
    }

    public void addRequest(Passenger passenger) {
        requests.add(passenger);
    }

    public void moveOneFloor(int direction) throws InterruptedException {

        Thread.sleep(500);

        currentFloor += direction;

        System.out.println("Лифт №" + id + ": этаж " + currentFloor);
    }


    public void pickupPassengers() {

        boolean doorsOpened = false;

        for (Passenger passenger : requests) {

            int passengerDirection = Integer.compare(passenger.targetFloor, passenger.startFloor);

            if (passenger.startFloor == currentFloor && passengerDirection == direction) {

                if (!doorsOpened) {
                    System.out.println("Лифт №" + id + ": двери открыты");
                    doorsOpened = true;
                }

                if (passenger.weight > capacity - currentWeight) {

                    System.out.println("Пассажир №" + passenger.id + " не помещается в лифт №" + id + ". Ожидает следующей поездки.");

                    continue;
                }

                if (requests.remove(passenger)) {

                    passengers.add(passenger);
                    currentWeight += passenger.weight;

                    passenger.pickupTime = System.currentTimeMillis();

                    System.out.println("Пассажир №" + passenger.id + " вошел в лифт №" + id);

                    System.out.println("Лифт №" + id + ": нагрузка " + currentWeight + "/" + capacity + " кг");
                }
            }
        }

        if (doorsOpened) {

            if (currentWeight <= capacity) {
                System.out.println("Лифт №" + id + ": вес в норме, двери закрыты");
            } else {
                throw new IllegalStateException("Превышена грузоподъемность лифта!");
            }
        }
    }


    public void dropOffPassengers() {

        Iterator<Passenger> iterator = passengers.iterator();

        while (iterator.hasNext()) {

            Passenger passenger = iterator.next();

            if (passenger.targetFloor == currentFloor) {

                currentWeight -= passenger.weight;

                passenger.arrivalTime = System.currentTimeMillis();

                transportedPassengers++;

                iterator.remove();

                System.out.println("Пассажир №" + passenger.id + " вышел из лифта №" + id);

                System.out.println("Лифт №" + id + ": нагрузка " + currentWeight + "/" + capacity + " кг");
            }
        }
    }

    @Override
    public void run() {

        System.out.println("Лифт №" + id + " запущен");

        try {

            while (running || !requests.isEmpty() || !passengers.isEmpty()) {

                if (passengers.isEmpty()) {

                    Passenger next = requests.peek();

                    if (next == null) {
                        busy = false;
                        direction = 0;
                        Thread.sleep(100);
                        continue;
                    }

                    busy = true;

                    while (currentFloor != next.startFloor) {

                        direction = Integer.compare(next.startFloor, currentFloor);

                        moveOneFloor(direction);
                    }

                    direction = Integer.compare(next.targetFloor, next.startFloor);
                }

                dropOffPassengers();

                pickupPassengers();

                if (!passengers.isEmpty()) {
                    moveOneFloor(direction);
                }
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            busy = false;
            direction = 0;
        }

        System.out.println("Лифт №" + id + " завершил работу");
    }

    public void stopElevator() {
        running = false;
    }
}
