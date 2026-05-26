package frc.robot.Subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Shooter extends SubsystemBase {

    SparkBaseConfig config;
    SparkMax motorLead;
    SparkMax motorFollower;

    public Shooter(){
        motorLead = new SparkMax(1, MotorType.kBrushless);
        motorFollower = new SparkMax(2, MotorType.kBrushless);
        config.follow(motorLead);
        config.inverted(true);
        motorFollower.configure(config, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);
    }

    public void setShooterSpeed(double speed){
        motorLead.set(speed);
    }
    



}
