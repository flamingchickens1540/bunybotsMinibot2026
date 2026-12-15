package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.trajectory.TrapezoidProfile;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Elevator extends SubsystemBase {
    private final SparkMax motor = new SparkMax(204, SparkLowLevel.MotorType.kBrushless);
    private final ProfiledPIDController pidController = new ProfiledPIDController(4.92,0.00,0.00, new TrapezoidProfile.Constraints(5, 2));
    private final RelativeEncoder encoder = motor.getEncoder();
    public Command elevate(ElevatorProvince targetPos){
        return this.run(() -> {
            motor.setVoltage(pidController.calculate(encoder.getPosition()));
        }).until(()-> Math.abs(encoder.getPosition()-targetPos.position)<.1)
                .beforeStarting(Commands.runOnce(()-> pidController.setGoal(targetPos.position)));
    }
    public Elevator(){
        SparkBaseConfig bingle = new SparkMaxConfig();
        bingle.smartCurrentLimit(15);
        motor.configure(bingle, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);
    }
public enum ElevatorProvince{
        STOW(0),
        PICKUP(3),
        SCORE(7);
    public final double position;

    ElevatorProvince(double position) {
        this.position = position;
    }
}
    @Override
    public void periodic() {
        System.out.println(encoder.getPosition());
    }
}
