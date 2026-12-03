public class Dispatcher {

    Elevator[] elevators;

    public Dispatcher(Elevator[] elevators) {
        this.elevators = elevators;
    }

    public Elevator findBestElevator(Passenger passenger) {

        Elevator bestElevator = null;
        long bestScore = Long.MAX_VALUE;

        int passengerDirection = Integer.compare(passenger.targetFloor, passenger.startFloor);

        for (Elevator elevator : elevators) {

            if (passenger.weight > elevator.capacity) {
                continue;
            }

            int floor = elevator.currentFloor;
            int direction = elevator.direction;

            int distance = Math.abs(floor - passenger.startFloor);

            int queueSize = elevator.requests.size();

            int busy = elevator.busy ? 1 : 0;

            long score = distance + queueSize * 5L + busy * 5L;

            boolean onTheWay = (direction == 1 && passenger.startFloor >= floor) || (direction == -1 && passenger.startFloor <= floor);

            if (busy == 1) {

                if (onTheWay && direction == passengerDirection) {
                    score -= 5;
                } else {
                    score += 5;
                }
            }

            if (score < bestScore) {
                bestScore = score;
                bestElevator = elevator;
            }
        }

        return bestElevator;
    }

    public void dispatch(Passenger passenger) {

        Elevator elevator = findBestElevator(passenger);

        if (elevator != null) {

            System.out.println("Диспетчер назначил лифт №" + elevator.id + " пассажиру №" + passenger.id);

            elevator.addRequest(passenger);

        } else {

            System.out.println("Нет подходящего лифта для пассажира №" + passenger.id);
        }
    }
}
