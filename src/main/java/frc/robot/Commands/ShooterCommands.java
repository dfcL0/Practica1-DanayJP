package frc.robot.Commands;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Subsystems.Shooter;

public class ShooterCommands extends Command{
    
    private final Shooter shooter;
    private final double shooterSpeed;

    public ShooterCommands(Shooter shooter, double shooterSpeed) {
        this.shooter = shooter;
        this.shooterSpeed = shooterSpeed;
        addRequirements(shooter);
    }

    @Override
    public void initialize() {
    }

    @Override
    public void execute() {
        shooter.setShooterSpeed(shooterSpeed);
    }

    @Override
    public void end(boolean interrupted) {
        shooter.setShooterSpeed(0);
    }
    

    @Override
    public boolean isFinished() {
        return false;
    }
}
