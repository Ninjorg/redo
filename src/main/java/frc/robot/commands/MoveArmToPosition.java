package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.ArmSubsystem;

public class MoveArmToPosition extends Command {
    private final ArmSubsystem arm;
    private final double target;

    public MoveArmToPosition(ArmSubsystem arm, double targetPosition) {
        this.arm = arm;
        this.target = targetPosition;
        addRequirements(arm);
    }

    @Override
    public void initialize() {
        arm.setTargetPosition(target);
    }

    @Override
    public boolean isFinished() {
        return arm.atSetpoint();
    }

    @Override
    public void end(boolean interrupted) {
        if (interrupted) arm.stop();
    }
}
