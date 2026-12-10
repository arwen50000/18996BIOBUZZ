package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.Range;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

public class Shooter extends SubsystemBase {
    private static double SHOOTER_KS = 0.15;
    private static double SHOOTER_KV = 0.00033;
    private static double SHOOTER_KP = 0.0025;
    private double shooterTargetTps = 1550;
    private final double idlePower=0.4;
    private final MotorEx shooterMotor;
    private final boolean shooterIsInverted = true;
    private ShooterState shooterState;

    public enum ShooterState {

        BANGBANG,
        REGULAR,
        IDLE
}

    public Shooter(HardwareMap hardwareMap){
        shooterMotor=new MotorEx(hardwareMap,"shooterMotor", Motor.GoBILDA.BARE);

        shooterMotor.setInverted(shooterIsInverted);
        shooterMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.FLOAT);
        shooterMotor.setRunMode(MotorEx.RunMode.RawPower);
        setShooterState(ShooterState.REGULAR);
    }
    @Override
    public void periodic(){
        if(shooterState==ShooterState.REGULAR){pf();}
        else if(shooterState==ShooterState.BANGBANG){bangBangBangBangBang();}
        else if(shooterState==ShooterState.IDLE){shooterMotor.set(idlePower);}
    }

    public void setShooterTargetTps(double shooterTargetTps){this.shooterTargetTps=shooterTargetTps;}
    public void stopShooter(){shooterMotor.set(0);}
    public void setShooterState(ShooterState shooterState){this.shooterState=shooterState;}
    public void bangBangBangBangBang(){
        if(shooterMotor.getVelocity()>shooterTargetTps){setShooterTargetTps(0);}
        else{setShooterTargetTps(1);}
    }
    public void pf(){
        double output = 0;
        output += SHOOTER_KS * Math.signum(shooterTargetTps);
        output += SHOOTER_KV * shooterTargetTps;
        output += SHOOTER_KP * (shooterTargetTps-shooterMotor.getVelocity());
        output = Range.clip(output, -1.0, 1.0);
        shooterMotor.set(output);
    }
}