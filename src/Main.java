import java.util.Scanner;

public class Main {

    public static int readInt(Scanner scanner, String message, int min, int max) {

        while (true) {

            System.out.print(message);

            if (scanner.hasNextInt()) {

                int value = scanner.nextInt();

                if (value >= min && value <= max) {
                    return value;
                }

            } else {
                scanner.next();
            }

            System.out.println("Некорректное значение! Повторите ввод.");
        }
    }

    public static void main(String[] args) throws InterruptedException {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Симуляция работы лифтов ===");

        int floors = readInt(scanner, "Введите количество этажей: ", 2, 200);

        int elevatorCount = readInt(scanner, "Введите количество лифтов: ", 1, 100);

        int[] capacities = new int[elevatorCount];

        for (int i = 0; i < elevatorCount; i++) {

            capacities[i] = readInt(scanner, "Грузоподъемность лифта №" + (i + 1) + " (кг): ", 110, Integer.MAX_VALUE);
        }

        int passengerCount = readInt(scanner, "Введите количество пассажиров: ", 1, Integer.MAX_VALUE - 1);

        int minInterval = readInt(scanner, "Минимальный интервал вызовов (мс): ", 0, Integer.MAX_VALUE - 1);

        int maxInterval = readInt(scanner, "Максимальный интервал вызовов (мс): ", minInterval, Integer.MAX_VALUE - 1);

        System.out.println("\nНастройка завершена!");

        Statistics statistics = new Statistics();

        Elevator[] elevators = new Elevator[elevatorCount];

        for (int i = 0; i < elevatorCount; i++) {
            elevators[i] = new Elevator(i + 1, capacities[i]);
            elevators[i].start();
        }

        Dispatcher dispatcher = new Dispatcher(elevators);

        PassengerGenerator generator = new PassengerGenerator(floors, minInterval, maxInterval);

        for (int i = 0; i < passengerCount; i++) {

            Passenger passenger = generator.generatePassenger(i + 1);

            statistics.addPassenger(passenger);

            System.out.println("\nНовый вызов: пассажир №" + passenger.id + ", этаж " + passenger.startFloor + " -> " + passenger.targetFloor + ", вес " + passenger.weight + " кг" + ", направление: " + passenger.getDirection());

            dispatcher.dispatch(passenger);

            if (i < passengerCount - 1) {
                Thread.sleep(generator.generateInterval());
            }
        }

        for (Elevator elevator : elevators) {
            elevator.stopElevator();
        }

        for (Elevator elevator : elevators) {
            elevator.join();
        }

        System.out.println("\nВсе лифты завершили работу!");

        statistics.printReport(elevators);

        scanner.close();
    }
}
