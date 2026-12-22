package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.Elevator.Elevator;
import frc.robot.subsystems.Elevator.Endeffector;

public class Superstructure extends SubsystemBase{
    public enum SuperstructureWantedState{
        IDLE,
        MOVING,
        HOLDING
    }
    public enum SuperstructureCurrentState{
        IDLE,
        MOVING,
        HOLDING
    }

    private final Elevator elevator;
    private final Endeffector endeffector;

    public SuperstructureWantedState wantedState = SuperstructureWantedState.IDLE;
    public SuperstructureCurrentState currentState = SuperstructureCurrentState.IDLE;
    private SuperstructureCurrentState previosCurrentState = SuperstructureCurrentState.IDLE;


    public Superstructure(Elevator elevator, Endeffector endeffector){
        this.elevator = elevator;
        this.endeffector = endeffector;
    }

    @Override 
    public void periodic(){
        handleStates();
        applyStates();
    }

    private void handleStates(){
        switch (wantedState){
            case IDLE:
                currentState = SuperstructureCurrentState.IDLE;
                break;
            case MOVING:
                currentState = SuperstructureCurrentState.MOVING;
                break;
            case HOLDING:
                currentState = SuperstructureCurrentState.HOLDING;
                break;
        }
    }
    private void applyStates(){
        switch (currentState){
            case IDLE:
                break;
            case MOVING:
                break;
            case HOLDING:
                break;
        }
    }

    }

