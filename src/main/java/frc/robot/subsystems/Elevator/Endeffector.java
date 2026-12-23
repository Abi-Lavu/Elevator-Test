package frc.robot.subsystems.Elevator;

import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class Endeffector extends SubsystemBase{
    private final TalonFX armMotor = new TalonFX(Constants.endEffectorConstants.kmotor3id);

    TalonFXConfiguration armMotorConfigs = new TalonFXConfiguration();
    private Slot0Configs slot0armMotorConfigs = armMotorConfigs.Slot0;

    final PositionVoltage armMotorRequest = new PositionVoltage(0);
        public enum WantedState{
        STOWED, // 0
        HOLDING, // 90
        MOVINGUP,
        MOVINGDOWN 
    }

    public enum CurrentState{
        STOWED,
        HOLDING,
        MOVINGUP,
        MOVINGDOWN
    }
    public WantedState wantedstate = WantedState.STOWED;
    public CurrentState currentState = CurrentState.STOWED;

    public double targetPositionDegrees = 90;
    public double tolerancePositionDegrees = 5;

    public Endeffector(){
        slot0armMotorConfigs.kP = 0.12;
        slot0armMotorConfigs.kI = 0.0;
        slot0armMotorConfigs.kD = 0.0;

        armMotorConfigs.MotorOutput.NeutralMode = NeutralModeValue.Brake;
        armMotor.getConfigurator().apply(armMotorConfigs);

        armMotor.setPosition(0);
    }

























}
