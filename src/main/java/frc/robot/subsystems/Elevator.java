package frc.robot.subsystems;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkLowLevel;
import com.revrobotics.spark.SparkMax;
import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.trajectory.TrapezoidProfile;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Elevator extends SubsystemBase {
    private final SparkMax motor = new SparkMax(204, SparkLowLevel.MotorType.kBrushless);
    private final ProfiledPIDController pidController = new ProfiledPIDController(39.92,0.00,0.00, new TrapezoidProfile.Constraints(5, 2));
    private final RelativeEncoder encoder = motor.getEncoder();
    public Command elevate(ElevatorProvince targetPos){
        return Commands.run(() -> {
            motor.setVoltage(pidController.calculate(encoder.getPosition()));

        }).until(()-> encoder.getPosition()-targetPos.position<.1)
                .beforeStarting(Commands.runOnce(()-> pidController.setGoal(targetPos.position)));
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








//heyo its me bong, i make file virus rah