import java.util.ArrayList;

public class Statistics {

    ArrayList<Passenger> passengers = new ArrayList<>();

    long startTime = System.currentTimeMillis();

    public void addPassenger(Passenger passenger) {
        passengers.add(passenger);
    }

    public void printReport(Elevator[] elevators) {

        int completed = 0;

        long totalWaitingTime = 0;
        long totalTravelTime = 0;

        long minWaitingTime = Long.MAX_VALUE;
        long maxWaitingTime = 0;

        for (Passenger passenger : passengers) {

            if (passenger.arrivalTime > 0) {

                completed++;

                long waitingTime = passenger.pickupTime - passenger.requestTime;

                long travelTime = passenger.arrivalTime - passenger.pickupTime;

                totalWaitingTime += waitingTime;
                totalTravelTime += travelTime;

                minWaitingTime = Math.min(minWaitingTime, waitingTime);

                maxWaitingTime = Math.max(maxWaitingTime, waitingTime);
            }
        }

        double duration = (System.currentTimeMillis() - startTime) / 1000.0;

        System.out.println("\n================================");
        System.out.println("       ИТОГОВЫЙ ОТЧЕТ");
        System.out.println("================================");

        System.out.println("Всего вызовов: " + passengers.size());

        System.out.println("Обслужено пассажиров: " + completed);

        System.out.println("Не обслужено пассажиров: " + (passengers.size() - completed));

        if (completed > 0) {

            System.out.printf("Среднее время ожидания: %.2f сек.%n", totalWaitingTime / (completed * 1000.0));

            System.out.printf("Минимальное время ожидания: %.2f сек.%n", minWaitingTime / 1000.0);

            System.out.printf("Максимальное время ожидания: %.2f сек.%n", maxWaitingTime / 1000.0);

            System.out.printf("Среднее время поездки: %.2f сек.%n", totalTravelTime / (completed * 1000.0));
        }

        System.out.printf("Продолжительность симуляции: %.2f сек.%n", duration);

        System.out.println("\n=== Статистика по лифтам ===");

        for (Elevator elevator : elevators) {

            System.out.println("Лифт №" + elevator.id + ": перевезено пассажиров — " + elevator.transportedPassengers);

            System.out.println("Конечный этаж: " + elevator.currentFloor);

            System.out.println("Грузоподъемность: " + elevator.capacity + " кг");

            System.out.println();
        }

        System.out.println("================================");
    }
}

