package frc.robot.subsystems;
import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import java.util.function.DoubleSupplier;

import static java.util.Collections.min;

public class Elevator extends SubsystemBase {
    private final SparkMax motor = new SparkMax(3, SparkLowLevel.MotorType.kBrushless);
//    public Command doStuff(DoubleSupplier leftskib) {
//        return Commands.run(() -> {
//            if (leftskib.getAsDouble() > .2||leftskib.getAsDouble() < -.2){
//                if (leftskib.getAsDouble() > 0){
//                    motor.set(-leftskib.getAsDouble()/5);
//                }
//                else if (leftskib.getAsDouble() < 0){
//                    motor.set(-leftskib.getAsDouble()/1.5);
//                }
//
//            }
//            else {
//                motor.set(.0);
//            }
//        },this);
    //    }


    public Command moveUp() {
        return Commands.run(() -> motor.set(0.2)).finallyDo(() -> motor.set(0));
    }
    public Command moveDown() {
        return Commands.run(() -> motor.set(-0.1)).finallyDo(() -> motor.set(0));
    }

    public Elevator() {
        SparkBaseConfig config = new SparkMaxConfig();
        config.smartCurrentLimit(25);
        config.idleMode(SparkBaseConfig.IdleMode.kBrake);
        motor.configure(config, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);
    }
}