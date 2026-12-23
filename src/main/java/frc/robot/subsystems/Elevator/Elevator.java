package frc.robot.subsystems.Elevator;

import java.util.function.DoubleSupplier;

import org.littletonrobotics.junction.Logger;

import com.ctre.phoenix.motorcontrol.InvertType;
import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix6.configs.MotionMagicConfigs;
import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class Elevator extends SubsystemBase{
    private final TalonFX motor1 = new TalonFX(Constants.elevatorConstants.kmotor1id);
    private final TalonFX motor2 = new TalonFX(Constants.elevatorConstants.kmotor2id);

    TalonFXConfiguration motor1configs = new TalonFXConfiguration();
    TalonFXConfiguration motor2configs = new TalonFXConfiguration();

    private Slot0Configs slot0motor1Configs = motor1configs.Slot0;
    MotionMagicConfigs motor1MotionMagicConfigs = motor1configs.MotionMagic;

    private Slot0Configs slot0motor2Configs = motor2configs.Slot0;
    MotionMagicConfigs motor2MotionMagicConfigs = motor2configs.MotionMagic;

    final MotionMagicVoltage motor1request = new MotionMagicVoltage(0);
    final MotionMagicVoltage motor2request = new MotionMagicVoltage(0);

    public enum WantedState{
        STOWED, // 0
        HOLDING, // 24
        MOVINGUP,
        MOVINGDOWN 
    }

    public enum CurrentState{
        STOWED,
        HOLDING,
        MOVINGUP,
        MOVINGDOWN
    }

    public WantedState wantedState = WantedState.STOWED;
    public CurrentState currentState = CurrentState.STOWED;
    public double startingPosition = 0;
    public double targetPosition = 24;
    public double toleranceTargetPosition = 0.5;
    public double tolerancevelocityRPS = 5;
    private static final double gearRatio = 5.0;
    private static final double drumDiamaterInches = 1.75;
    private static final double cascadeMultiplier = 2.0;
    private static final double motorRotationsPerInch = gearRatio / (Math.PI * drumDiamaterInches * cascadeMultiplier);
    

    public Elevator(){
        slot0motor1Configs.kG = 0.3;
        slot0motor1Configs.kS = 0.1;
        slot0motor1Configs.kA = 0.0;
        slot0motor1Configs.kP = 0.12;
        slot0motor1Configs.kI = 0.0;
        slot0motor1Configs.kD = 0.0;

        slot0motor2Configs.kG = 0.3;
        slot0motor2Configs.kS = 0.1;
        slot0motor2Configs.kA = 0.0;
        slot0motor2Configs.kP = 0.12;
        slot0motor2Configs.kI = 0.0;
        slot0motor2Configs.kD = 0.0;

        motor1MotionMagicConfigs.MotionMagicCruiseVelocity = 60;
        motor1MotionMagicConfigs.MotionMagicAcceleration = 100;

        motor2MotionMagicConfigs.MotionMagicCruiseVelocity = 60;
        motor2MotionMagicConfigs.MotionMagicAcceleration = 100;

        motor1configs.Feedback.SensorToMechanismRatio = motorRotationsPerInch;
        motor2configs.Feedback.SensorToMechanismRatio = motorRotationsPerInch;
        motor1configs.MotorOutput.NeutralMode = NeutralModeValue.Brake;
        motor2configs.MotorOutput.NeutralMode = NeutralModeValue.Brake;
        motor2configs.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
        motor1.getConfigurator().apply(motor1configs);
        motor2.getConfigurator().apply(motor2configs);
        
        motor1.setPosition(0);
        motor2.setPosition(0);
    }
    @Override 
    public void periodic(){
        handleStates();
        applyStates();
        Logger.recordOutput("Motor 1 Position", motor1.getPosition().getValueAsDouble());
        Logger.recordOutput("Motor 2 Position", motor2.getPosition().getValueAsDouble());
        Logger.recordOutput("Motor 1 Velocity", motor1.getVelocity().getValueAsDouble());
        Logger.recordOutput("Motor 2 Velocity", motor2.getVelocity().getValueAsDouble());
        Logger.recordOutput("Motor 1 Voltage", motor1.getMotorVoltage().getValueAsDouble());
        Logger.recordOutput("Motor 2 Voltage", motor2.getMotorVoltage().getValueAsDouble());
        Logger.recordOutput("Target Position", targetPosition);
        Logger.recordOutput("Wanted State", wantedState);
        Logger.recordOutput("Current State", currentState);
        Logger.recordOutput("Is home", isElevatorAtHome());
        Logger.recordOutput("Is at target", isElevatorAtTargetPosition());
    }
    public boolean isElevatorAtHome(){
        return Math.abs((motor1.getPosition().getValueAsDouble())) < toleranceTargetPosition;
    }
    public double getMotor1Position(){
        return motor1.getPosition().getValueAsDouble();
    }
    public double getMotor2Position(){
        return motor2.getPosition().getValueAsDouble();
    }
    public boolean isElevatorAtTargetPosition(){
        return Math.abs((motor1.getPosition().getValueAsDouble() - targetPosition)) < toleranceTargetPosition;
    }
    public void reset(){
        motor1.setPosition(0);
        motor2.setPosition(0);
    }
    private void handleStates(){
        switch(wantedState){
            case STOWED:
                currentState = currentState.STOWED;
                break;
            case HOLDING:
                currentState = currentState.HOLDING;
                break;
            case MOVINGUP:
                currentState = currentState.MOVINGUP;
                break;
            case MOVINGDOWN:
                currentState = currentState.MOVINGDOWN;
        }   

    }
    private void applyStates(){
        switch(currentState){
            case STOWED:
                motor1.setVoltage(0);
                motor2.setVoltage(0);
                break;
            case HOLDING:
                motor1.setControl(motor1request.withPosition(targetPosition));
                motor2.setControl(motor2request.withPosition(targetPosition));
                break;
            case MOVINGUP:
                motor1.setControl(motor1request.withPosition(targetPosition));
                motor2.setControl(motor2request.withPosition(targetPosition));
                break;
            case MOVINGDOWN:
                motor1.setControl(motor1request.withPosition(startingPosition));
                motor2.setControl(motor2request.withPosition(startingPosition));
                break;
        }
    }

    public void requestStowed(){
        wantedState = WantedState.STOWED;
    }
    public void requestHolding(){
        wantedState = WantedState.HOLDING;
    }
    public void requestMovingUp(){
        wantedState = WantedState.MOVINGUP;
    }
    public void requestMovingDown(){
        wantedState = WantedState.MOVINGDOWN;
    }
}
