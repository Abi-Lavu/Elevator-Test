package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.Elevator.Elevator;
import frc.robot.subsystems.Elevator.Endeffector;

public class Superstructure extends SubsystemBase{
    public enum SuperstructureWantedState{
        IDLE,
        RISING,
        FALLING,
        EXTENDING,
        RETRACTING
    }
    public enum SuperstructureCurrentState{
        IDLE,
        RISING,
        FALLING,
        EXTENDING,
        RETRACTING
    }

    private final Elevator elevator;
    private final Endeffector endeffector;

    public SuperstructureWantedState wantedState = SuperstructureWantedState.IDLE;
    public SuperstructureCurrentState currentState = SuperstructureCurrentState.IDLE;
    private SuperstructureCurrentState previousCurrentState = SuperstructureCurrentState.IDLE;


    public Superstructure(Elevator elevator, Endeffector endeffector){
        this.elevator = elevator;
        this.endeffector = endeffector;
    }

    @Override 
    public void periodic(){
        handleStates();
        applyStates();
    }
    public boolean isElevatorAtHome(){
        return Math.abs((elevator.motor1.getPosition().getValueAsDouble()) - 0) < elevator.toleranceTargetPosition;
    }
    public double getMotor1Position(){
        return elevator.motor1.getPosition().getValueAsDouble();
    }
    public double getMotor2Position(){
        return elevator.motor2.getPosition().getValueAsDouble();
    }
    public boolean isElevatorAtTargetPosition(){
        return Math.abs((elevator.motor1.getPosition().getValueAsDouble() - elevator.targetPosition)) < elevator.toleranceTargetPosition;
    }

    private void handleStates(){
        switch (wantedState){
            case IDLE:
                currentState = SuperstructureCurrentState.IDLE;
                break;
            case RISING:
                // add if statement to check if arm is retracted before extending
                currentState = SuperstructureCurrentState.RISING;
                break;
            case FALLING:
                currentState = SuperstructureCurrentState.FALLING;
                break;
            case RETRACTING:
                currentState = SuperstructureCurrentState.RETRACTING;
                break;
            case EXTENDING:
                currentState = SuperstructureCurrentState.EXTENDING;
        }
    }
    private void applyStates(){
        switch (currentState){
            case IDLE:
                elevator.requestStowed();
                break;
            case RISING:
                elevator.requestMovingUp();

                if (isElevatorAtTargetPosition()){
                    elevator.requestHolding();
                }
                break;
            case FALLING:
                elevator.requestMovingDown();

                if (isElevatorAtHome()){
                    requestIdle();
                }
                break;
            case EXTENDING:
                break;
            case RETRACTING:
                break;
        }
    }
    public void requestIdle(){
        wantedState = SuperstructureWantedState.IDLE;
    }
    public void requestRising(){
        wantedState = SuperstructureWantedState.RISING;
    }
    public void requestFalling(){
        wantedState = SuperstructureWantedState.FALLING;
    }
    public void requestExtending(){
        wantedState = SuperstructureWantedState.EXTENDING;
    }
    public void requestRetracting(){
        wantedState = SuperstructureWantedState.RETRACTING;
    }
    public Command setIdle(){
        return Commands.runOnce(() -> {
            requestIdle();
        });
    }
    public Command setRising(){
        return Commands.runOnce(() -> {
            requestRising();
        });
    }
    public Command setFalling(){
        return Commands.runOnce(() -> {
            requestFalling();
        });
    }
    public Command setExtending(){
        return Commands.runOnce(() -> {
            requestExtending();
        });
    }
    public Command setRetracting(){
        return Commands.runOnce(() -> {
            requestRetracting();
        });
    }
    












    }

