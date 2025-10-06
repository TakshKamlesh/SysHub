package Elevator.service;

import Elevator.entities.*;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class ElevatorService {

    private Building building;
    private List<Request> requests;

    public ElevatorService(Building building, List<Request> requests) {
        this.requests = requests;
        this.building = building;
    }
    public void serveElevator(){
        Queue<Request> requestQueue = new LinkedList<>();
        for(Request request : requests){
            requestQueue.add(request);
        }
        while(!requestQueue.isEmpty()){
            Request request = requestQueue.poll();
            ExternalRequest externalRequest = request.getExternalRequest();
            List<Elevator> validElevators = new ArrayList<>();
            int closestFloor = Integer.MAX_VALUE;
            Elevator chosenElevator = null;
            Direction chosenDirection = null;
            for(Elevator elevator : building.getElevators()){
                if(externalRequest.getFloor() > elevator.getCurrentFloor() &&
                        (elevator.getStatus() == Status.MOVING_UP || elevator.getStatus() == Status.IDLE)){

                    elevator.getUpQueue().add(externalRequest.getFloor());
                    validElevators.add(elevator);
                    if(Math.abs(elevator.getCurrentFloor() - externalRequest.getFloor()) < closestFloor){
                        closestFloor = Math.abs(elevator.getCurrentFloor() - externalRequest.getFloor());
                        chosenElevator = elevator;
                        chosenDirection = Direction.UP;
                    }
                }
                if(externalRequest.getFloor() < elevator.getCurrentFloor() &&
                        (elevator.getStatus() == Status.MOVING_DOWN || elevator.getStatus() == Status.IDLE)){

                    elevator.getDownQueue().add(externalRequest.getFloor());
                    validElevators.add(elevator);
                    if(Math.abs(elevator.getCurrentFloor() - externalRequest.getFloor()) < closestFloor){
                        closestFloor = Math.abs(elevator.getCurrentFloor() - externalRequest.getFloor());
                        chosenElevator = elevator;
                        chosenDirection = Direction.DOWN;
                    }
                }
            }

            if(chosenElevator == null){
                System.out.println("All elevators are busy, re-add the request to the queue");
                requestQueue.add(request);
                continue;
            }

            InternalRequest internalRequest = request.getInternalRequest();
            if(chosenDirection == Direction.UP){
                chosenElevator.getUpQueue().add(internalRequest.getDestinationFloor());
                chosenElevator.setStatus(Status.MOVING_UP);
            } else {
                chosenElevator.getDownQueue().add(internalRequest.getDestinationFloor());
                chosenElevator.setStatus(Status.MOVING_DOWN);
            }

        }
    }

    private void transportUser(Elevator elevator){

    }
}
