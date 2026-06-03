package org.example;
import org.example.enums.DoorState;

public class Door {
    private DoorState doorState;
    // private so that it cannot be randomly opened/ closed

    Door(){
        doorState= DoorState.CLOSED;
    }
    public void openDoor(){
        doorState=DoorState.OPEN;
        System.out.println("Opening Elevator door");
    }
    public void closeDoor(){
        doorState=DoorState.CLOSED;
        System.out.println("Closing Elevator door");
    }
}
