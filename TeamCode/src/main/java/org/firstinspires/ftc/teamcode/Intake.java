package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

public class Intake {
    private final double intakePower=1;
    private final double reversedPower=-0.5;
    //private final boolean intakeIsInverted=false;
    private final DcMotor intakeMotor;
    private IntakeState intakeState;
    public Intake(HardwareMap hardwareMap){
        intakeMotor=hardwareMap.get(DcMotor.class, "intakeMotor");
        intakeMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        intakeMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        intakeMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        setIntakeState(IntakeState.OFF);
    }
    public enum IntakeState{
        ACTIVE,
        OFF,
        REVERSED
    }
    /*public void periodic(){
        if(intakeState==IntakeState.ACTIVE){intakeMotor.setPower(intakePower);}
        else if(intakeState==IntakeState.REVERSED){intakeMotor.setPower(reversedPower);}
        else if(intakeState==IntakeState.OFF){intakeMotor.setPower(0);}
    }*/
    public void setIntakeState(IntakeState intakeState){
        this.intakeState=intakeState;
        if(intakeState==IntakeState.ACTIVE){intakeMotor.setPower(intakePower);}
        else if(intakeState==IntakeState.REVERSED){intakeMotor.setPower(reversedPower);}
        else if(intakeState==IntakeState.OFF){intakeMotor.setPower(0);}
    }
}
