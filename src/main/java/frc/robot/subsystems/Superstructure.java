package frc.robot.subsystems;

import org.littletonrobotics.junction.AutoLog;
import org.littletonrobotics.junction.Logger;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.Elevator.Elevator;
import frc.robot.subsystems.Elevator.Endeffector;
import frc.robot.subsystems.Elevator.Elevator.WantedState;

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
        Logger.recordOutput("WantedState", wantedState);
        Logger.recordOutput("Current State", currentState);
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
                break;
        }
    }
    private void applyStates(){
        switch (currentState){
            case IDLE:
                elevator.requestStowed();
                endeffector.requestStowed();
                break;
            case RISING:
                if (endeffector.isArmAtHome()){
                elevator.requestMovingUp();
                    if (elevator.isElevatorAtTargetPosition()){
                        elevator.requestHolding();
                    }
                }
                break;
            case FALLING:
                if (endeffector.isArmAtHome()){
                elevator.requestMovingDown();
                    if (elevator.isElevatorAtHome()){
                        requestIdle();
                    }
                }
                break;
            case EXTENDING:
                if (elevator.isElevatorAtTargetPosition()){
                endeffector.requestMovingUp();
                    if (endeffector.isArmAtTargetPosition()){
                        endeffector.requestHolding();
                    }
                }
                break;
            case RETRACTING:
                if (elevator.isElevatorAtTargetPosition()){
                endeffector.requestMovingDown();
                    if (endeffector.isArmAtHome()){
                        endeffector.requestStowed();
                    }
                }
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

