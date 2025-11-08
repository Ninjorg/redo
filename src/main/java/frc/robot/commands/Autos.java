package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.subsystems.ArmSubsystem;
import frc.robot.commands.MoveArmToPosition;
import frc.robot.Constants;

public class Autos {
    public static SequentialCommandGroup moveArmUpThenStop(ArmSubsystem arm) {
        return new SequentialCommandGroup(
            new MoveArmToPosition(arm, Constants.ARM_UP_POSITION)

        );
    }
}
