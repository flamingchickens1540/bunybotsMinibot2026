package frc.robot.subsystems;
import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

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
}