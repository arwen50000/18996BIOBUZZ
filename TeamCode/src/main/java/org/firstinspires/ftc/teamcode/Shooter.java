package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.Range;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

public class Shooter {
    private static double KS=0.15;
    private static double KV=0.00033;
    private static double KP=0.0025;
    private double shooterTargetTps=1700;
    private final MotorEx shooterMotor;
    private final boolean shooterIsInverted=true;

    public Shooter(HardwareMap hardwareMap){
        shooterMotor=new MotorEx(hardwareMap,"shooterMotor", Motor.GoBILDA.BARE);

        shooterMotor.setInverted(shooterIsInverted);
        shooterMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.FLOAT);
        shooterMotor.setRunMode(MotorEx.RunMode.RawPower);
    }
    public void periodic(){
        double output = 0;
        output += KS * Math.signum(shooterTargetTps);
        output += KV * shooterTargetTps;
        output += KP * (shooterTargetTps-shooterMotor.getVelocity());
        output = Range.clip(output, -1.0, 1.0);
        shooterMotor.set(output);
    }

    public void setShooterTargetTps(double shooterTargetTps){
        this.shooterTargetTps=shooterTargetTps;
    }
    public void stopShooter(){shooterMotor.set(0);}
}
