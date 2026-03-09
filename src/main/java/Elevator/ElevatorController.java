package Elevator;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.PriorityQueue;

public class
ElevatorController implements Runnable {

    ElevatorCar elevatorCar;

    PriorityQueue<Integer> activeUp = new PriorityQueue<>();
    PriorityQueue<Integer> activeDown = new PriorityQueue<>((a, b) -> b - a);

    PriorityQueue<Integer> pendingUp = new PriorityQueue<>();
    PriorityQueue<Integer> pendingDown = new PriorityQueue<>((a, b) -> b - a);

    private Thread worker;

    private void log(String msg) {
        System.out.println("[" + LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")) +
                "][Elevator-" + elevatorCar.id + "][" + Thread.currentThread().getName() + "] " + msg);
    }

    public ElevatorController(ElevatorCar elevatorCar) {
        this.elevatorCar = elevatorCar;
    }

    public void start() {
        if (worker == null) {
            worker = new Thread(this, "Elevator-" + elevatorCar.id);
            worker.start();
            log("Controller Thread Started");
        }
    }

    @Override
    public void run() {
        moveElevatorCar();
    }

    public void submitExternalRequest(int floor, Direction direction) {
        log("External Request: floor=" + floor + " direction=" + direction);

        if (direction == Direction.UP) {
            if (floor >= elevatorCar.currentFloor && elevatorCar.direction == Direction.UP) {
                activeUp.offer(floor);
                log("Added to activeUp → " + activeUp);
            } else {
                pendingUp.offer(floor);
                log("Added to pendingUp → " + pendingUp);
            }
        } else {
            if (floor <= elevatorCar.currentFloor && elevatorCar.direction == Direction.DOWN) {
                activeDown.offer(floor);
                log("Added to activeDown → " + activeDown);
            } else {
                pendingDown.offer(floor);
                log("Added to pendingDown → " + pendingDown);
            }
        }
    }

    public void submitInternalRequest(int floorId) {
        log("Internal Request: floor=" + floorId);

        if (floorId > elevatorCar.currentFloor) {
            activeUp.offer(floorId);
            log("Added to activeUp → " + activeUp);
        } else if (floorId < elevatorCar.currentFloor) {
            activeDown.offer(floorId);
            log("Added to activeDown → " + activeDown);
        }
    }

    public void moveElevatorCar() {

        while (true) {

            if (elevatorCar.direction == Direction.UP) {

                if (!activeUp.isEmpty()) {
                    log("Processing UP direction. activeUp=" + activeUp);

                    while (!activeUp.isEmpty()) {
                        int nextFloor = activeUp.poll();
                        log("Next target floor (UP): " + nextFloor);
                        elevatorCar.moveElevator(nextFloor);
                    }

                    // finished UP requests → now check DOWN queue
                    if (!activeDown.isEmpty() || !pendingDown.isEmpty()) {
                        elevatorCar.direction = Direction.DOWN;
                        log("Switching direction → DOWN");

                        activeDown.addAll(pendingDown);
                        pendingDown.clear();
                    }
                }
            }

            // DOWN direction
            if (elevatorCar.direction == Direction.DOWN) {

                if (!activeDown.isEmpty()) {
                    log("Processing DOWN direction. activeDown=" + activeDown);

                    while (!activeDown.isEmpty()) {
                        int nextFloor = activeDown.poll();
                        log("Next target floor (DOWN): " + nextFloor);
                        elevatorCar.moveElevator(nextFloor);
                    }

                    // finished DOWN requests → now check UP queue
                    if (!activeUp.isEmpty() || !pendingUp.isEmpty()) {
                        elevatorCar.direction = Direction.UP;
                        log("Switching direction → UP");

                        activeUp.addAll(pendingUp);
                        pendingUp.clear();
                    }
                }
            }

            // SLEEP ONLY when nothing to do
            if (activeUp.isEmpty() && activeDown.isEmpty()
                    && pendingUp.isEmpty() && pendingDown.isEmpty()) {

                log("Idle — No pending requests");
                try { Thread.sleep(300); } catch (Exception ignored) {}
            }

        }
    }
}
