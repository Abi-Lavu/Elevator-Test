package frc.robot.subsystems.Elevator;

import com.ctre.phoenix6.hardware.TalonFX;

public class Elevator {
    private final TalonFX leader = new TalonFX(1);
    private final TalonFX follower = new TalonFX(2);
}
