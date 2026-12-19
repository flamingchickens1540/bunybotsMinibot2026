package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import java.util.function.DoubleSupplier;

public class DriveTrain extends SubsystemBase {
    private final TalonSRX l = new TalonSRX(1);
    private final TalonSRX r = new TalonSRX(2);

    public DriveTrain() {
        r.configFactoryDefault();
        l.configFactoryDefault();

    }


    public Command Drive(
            DoubleSupplier forward,
            DoubleSupplier turn) {

        return Commands.run(() -> {
            double speed = forward.getAsDouble();
            double rotation = -turn.getAsDouble();

            if (Math.abs(speed) < 0.1) speed = 0;
            if (Math.abs(rotation) < 0.1) rotation = 0;

            double left = speed + rotation;
            double right = speed - rotation;

            double max = Math.max(1.0,
                    Math.max(Math.abs(left), Math.abs(right)));

            left /= max;
            right /= max;

            l.set(TalonSRXControlMode.PercentOutput, left);
            r.set(TalonSRXControlMode.PercentOutput, -right);

        }, this);
    }
}