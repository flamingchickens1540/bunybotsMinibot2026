package frc.robot.subsystems;
import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;
import com.ctre.phoenix.motorcontrol.can.TalonSRXConfiguration;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.config.SparkBaseConfig;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import java.util.function.DoubleSupplier;

public class Grabber extends SubsystemBase {
    private final PWMSparkMax grabber = new PWMSparkMax(4);

    public Command grab() {
        return Commands.run(() -> {
            grabber.set(.5);
        }, this);
    }
    public Command letGo() {
        return Commands.run(() -> {
            grabber.set(-.5);
        }, this);
    }
    public Grabber() {
        SparkBaseConfig config = new SparkMaxConfig();
        config.smartCurrentLimit(5);
        grabber.configure(config, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);
    }

}