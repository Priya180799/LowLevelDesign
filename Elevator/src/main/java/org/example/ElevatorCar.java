package org.example;

import org.example.enums.Direction;

public class ElevatorCar {
    int id;
    Direction direction;
    int nextFloor;
    int currentFloor;
    Door door;

    ElevatorCar(int id){
       this.id= id;
       door= new Door();
       currentFloor=0;
       direction= Direction.IDLE;
    }

    public void showDisplay(){
        System.out.println("Elevator " + id + " is currently on floor " +
                currentFloor + " and direction is " + direction);
    }




}
