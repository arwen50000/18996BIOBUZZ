
package org.firstinspires.ftc.teamcode.teleops;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.CommandScheduler;
import com.seattlesolvers.solverslib.command.InstantCommand;

import org.firstinspires.ftc.teamcode.commands.ZeroTransferCommand;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.Transfer;


@TeleOp(name="Robot Centric", group="Linear OpMode")
public class RobotCentricOnly extends LinearOpMode {
    private Intake intake;
    private Shooter shooter;
    private Transfer transfer;

    private DcMotor frontLeftDrive;
    private DcMotor frontRightDrive;
    private DcMotor backLeftDrive;
    private DcMotor backRightDrive;

    private Command zeroTransferCommand;

    @Override
    public void runOpMode() {

        CommandScheduler.getInstance().reset();

        frontLeftDrive = hardwareMap.get(DcMotor.class, "frontLeft");
        frontRightDrive = hardwareMap.get(DcMotor.class, "frontRight");
        backLeftDrive = hardwareMap.get(DcMotor.class, "backLeft");
        backRightDrive = hardwareMap.get(DcMotor.class, "backRight");

        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        intake=new Intake(hardwareMap);
        shooter=new Shooter(hardwareMap);
        transfer=new Transfer(hardwareMap);

        zeroTransferCommand=new InstantCommand();

        waitForStart();
        while (opModeIsActive()) {
            if(gamepad1.left_trigger>0){intake.setIntakeState(Intake.IntakeState.REVERSED);}
            else if(gamepad1.right_trigger>0){intake.setIntakeState(Intake.IntakeState.ACTIVE);}
            else{intake.setIntakeState(Intake.IntakeState.OFF);}

            if(gamepad1.leftBumperWasPressed()){
                CommandScheduler.getInstance().cancel(zeroTransferCommand);
                transfer.setTransferState(Transfer.TransferState.SHOOTING);
            }
            else if(gamepad1.leftBumperWasReleased()){
                zeroTransferCommand=new ZeroTransferCommand(transfer,intake);
                CommandScheduler.getInstance().schedule(zeroTransferCommand);
            }
            //else if(gamepad1.right_bumper){transfer.setTransferState(Transfer.TransferState.ZEROING);}
            //else{transfer.setTransferState(Transfer.TransferState.BRAKING);}

            if(gamepad1.x){transfer.setTransferServoState(Transfer.ServoState.UP);}
            else{transfer.setTransferServoState(Transfer.ServoState.DOWN);}

            shooter.periodic();
            CommandScheduler.getInstance().run();
        }
    }
    public void drive(double forward, double right, double rotate) {
        double frontLeftPower = forward + right + rotate;
        double frontRightPower = forward - right - rotate;
        double backRightPower = forward + right - rotate;
        double backLeftPower = forward - right + rotate;

        double maxPower = 1.0;
        double maxSpeed = 1.0;

        maxPower = Math.max(maxPower, Math.abs(frontLeftPower));
        maxPower = Math.max(maxPower, Math.abs(frontRightPower));
        maxPower = Math.max(maxPower, Math.abs(backRightPower));
        maxPower = Math.max(maxPower, Math.abs(backLeftPower));

        frontLeftDrive.setPower(maxSpeed * (frontLeftPower / maxPower));
        frontRightDrive.setPower(maxSpeed * (frontRightPower / maxPower));
        backLeftDrive.setPower(maxSpeed * (backLeftPower / maxPower));
        backRightDrive.setPower(maxSpeed * (backRightPower / maxPower));
    }
}
