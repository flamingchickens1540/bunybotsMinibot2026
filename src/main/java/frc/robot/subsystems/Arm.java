package frc.robot.subsystems;
import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;
import com.ctre.phoenix.motorcontrol.can.TalonSRXConfiguration;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import java.util.function.DoubleSupplier;

public class Arm extends SubsystemBase {
    private final TalonSRX arm = new TalonSRX(3);

    public Command rise() {
        return Commands.run(() -> {
            arm.set(TalonSRXControlMode.PercentOutput, 0.5);
        }, this).until(()->Math.abs(arm.getStatorCurrent()) > 30);
    }
    public Command fall() {
        return Commands.run(() -> {
            arm.set(TalonSRXControlMode.PercentOutput, -.5);
        }, this).until(()->Math.abs(arm.getStatorCurrent()) > 30);
    }

    public Command doStuff(DoubleSupplier lefty) {
        return Commands.run(() -> {
            if (lefty.getAsDouble() > .2||lefty.getAsDouble() < -.2) {
                arm.set(TalonSRXControlMode.PercentOutput, lefty.getAsDouble()/3);
            }
            else {
                arm.set(TalonSRXControlMode.PercentOutput, -0.08);
            }
        },this);
    }

    public Arm() {
        TalonSRXConfiguration config = new TalonSRXConfiguration();
        config.continuousCurrentLimit = 2;
        arm.configAllSettings(config);
        arm.setNeutralMode(NeutralMode.Brake);
    }
}