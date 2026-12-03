package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.StartEndCommand;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

public class Transfer {
    private final double transferMotorSpeed=0.5;
    private final double transferMotorReversedSpeed=-0.5;
    private final boolean transferIsInverted=false;
    private final Servo transferServo;
    private final double downPosition=0;
    private final double upPosition=1;
    public TransferState transferState;
    private final MotorEx transferMotor;
    private ServoState servoState;

    public Transfer(HardwareMap hardwareMap){
        //ALSO NOT A BARE MOTOR, CHANGE IF MAKES A DIFFERENCE
        transferMotor=new MotorEx(hardwareMap,"transferMotor", Motor.GoBILDA.BARE);
        transferServo=hardwareMap.get(Servo.class,"transferServo");

        transferMotor.setRunMode(Motor.RunMode.RawPower);
        transferMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        transferMotor.setInverted(transferIsInverted);
        setTransferState(TransferState.BRAKING);
        setTransferServoState(ServoState.DOWN);

    }
    public enum TransferState{
        SHOOTING,
        ZEROING,
        BRAKING
    }
    public enum ServoState{UP,DOWN}
    public void resetEncoder(){
        transferMotor.resetEncoder();

    }
    public void setTransferState(TransferState transferState){
        this.transferState=transferState;
        if(this.transferState==TransferState.SHOOTING){transferMotor.set(transferMotorSpeed);}
        else if(this.transferState==TransferState.BRAKING){transferMotor.set(0);}
        else if(this.transferState==TransferState.ZEROING){transferMotor.set(transferMotorReversedSpeed);}
    }
    public void setTransferServoState(ServoState servoState){
        this.servoState=servoState;
        if(this.servoState==ServoState.UP){transferServo.setPosition(upPosition);}
        else{transferServo.setPosition(downPosition);}
    }
    public double getTransferTicks(){
        return transferMotor.getCurrentPosition();
    }
    public void resetTransferEncoder(){transferMotor.resetEncoder();}
}
