package frc.robot.subsystems;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Grabber extends SubsystemBase {
    private final SparkMax grabber = new SparkMax(4, SparkLowLevel.MotorType.kBrushless);

    public Command grab() {
        return Commands.run(() -> {
                    grabber.set(.25);
                }, this)
                .finallyDo(() -> grabber.set(.08));

    }
    public Command letGo() {
        return Commands.run(() -> {
                    grabber.set(-.25);
                }, this)
                .finallyDo(() -> grabber.set(0));
    }
    public Grabber() {
        SparkBaseConfig config = new SparkMaxConfig();
        config.smartCurrentLimit(4);
        config.idleMode(SparkBaseConfig.IdleMode.kBrake);
        grabber.configure(config, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);
    }

}