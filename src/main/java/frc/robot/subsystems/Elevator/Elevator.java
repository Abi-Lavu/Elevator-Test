package frc.robot.subsystems.Elevator;

import com.ctre.phoenix.motorcontrol.InvertType;
import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix6.configs.MotionMagicConfigs;
import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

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

        motor1configs.MotorOutput.NeutralMode = NeutralModeValue.Brake;
        motor2configs.MotorOutput.NeutralMode = NeutralModeValue.Brake;

        motor1.getConfigurator().apply(motor1configs);
        motor2.getConfigurator().apply(motor2configs);

        
    }
    
}
