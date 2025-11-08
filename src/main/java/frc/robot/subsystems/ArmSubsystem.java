package frc.robot.subsystems;

import edu.wpi.first.wpilibj.Encoder;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.MathUtil;
import frc.robot.Constants;

public class ArmSubsystem extends SubsystemBase {
    private final PWMSparkMax motor = new PWMSparkMax(Constants.ARM_MOTOR_PORT);
    private final Encoder encoder = new Encoder(Constants.ARM_ENCODER_CHANNEL_A, Constants.ARM_ENCODER_CHANNEL_B);


    private final PIDController pid = new PIDController(Constants.kP, Constants.kI, Constants.kD);

    private double setpoint = 0.0;
    private boolean enabled = false;

    public ArmSubsystem() {

        encoder.setDistancePerPulse(Constants.ARM_DEGREES_PER_PULSE);


        pid.setTolerance(Constants.ARM_TOLERANCE_DEGREES);


        encoder.reset();
        setpoint = 0.0;
        enabled = false;
    }

    @Override
    public void periodic() {
        if (enabled) {
            double measurement = getMeasurement();
            double output = pid.calculate(measurement, setpoint); // output in "motor units"
            // clamp to [-1,1] for motor.set()
            motor.set(MathUtil.clamp(output, -1.0, 1.0));
        }
    }


    public double getMeasurement() {
        return encoder.getDistance();
    }


    public void setTargetPosition(double position) {
        setpoint = position;
        pid.reset(); 
        enabled = true;
    }

    public void stop() {
        enabled = false;
        motor.stopMotor();
    }

    public boolean atSetpoint() {

        return pid.atSetpoint(getMeasurement(), setpoint);
    }


    public double getSetpoint() {
        return setpoint;
    }
}
