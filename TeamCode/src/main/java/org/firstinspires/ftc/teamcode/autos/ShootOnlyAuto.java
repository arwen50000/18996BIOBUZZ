package org.firstinspires.ftc.teamcode.autos;


import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.Transfer;


@Autonomous(name = "BIOBUZZ Shoot Only", group = "BIOBUZZ")
public class ShootOnlyAuto extends LinearOpMode {
    private static final double FORWARD = 0.30;
    private static final double STRAFE = 0.50;
    private static final int SHOOTING_MS = 3000;
    private static final int SHOOTING_WAIT_MS=3000;
    private static final int DRIVE_MS = 500;

    private DcMotor frontLeftDrive;
    private DcMotor frontRightDrive;
    private DcMotor backLeftDrive;
    private DcMotor backRightDrive;
    private Transfer transfer;
    private Shooter shooter;
    private Intake intake;
    @Override
    public void runOpMode() {
        frontLeftDrive = hardwareMap.get(DcMotor.class, "frontLeft");
        frontRightDrive = hardwareMap.get(DcMotor.class, "frontRight");
        backLeftDrive = hardwareMap.get(DcMotor.class, "backLeft");
        backRightDrive = hardwareMap.get(DcMotor.class, "backRight");

        transfer=new Transfer(hardwareMap);
        shooter=new Shooter(hardwareMap);
        intake=new Intake(hardwareMap);

        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        waitForStart();

        ElapsedTime timer = new ElapsedTime();
        while (opModeIsActive() && timer.milliseconds() < SHOOTING_WAIT_MS) {
            shooter.periodic();
            idle();
        }
        timer.reset();
        while (opModeIsActive() && timer.milliseconds() < SHOOTING_MS) {
            shooter.periodic();
            transfer.setTransferState(Transfer.TransferState.SHOOTING);
        }
        timer.reset();
        while (opModeIsActive() && timer.milliseconds() < SHOOTING_MS) {
            shooter.periodic();
            transfer.setTransferState(Transfer.TransferState.ZEROING);
        }
        timer.reset();
        while (opModeIsActive() && timer.milliseconds() < SHOOTING_MS) {
            shooter.periodic();
            transfer.setTransferState(Transfer.TransferState.SHOOTING);
        }
        timer.reset();
        while (opModeIsActive() && timer.milliseconds() < DRIVE_MS) {
            shooter.stopShooter();
            drive(FORWARD, 0, 0);
            transfer.setTransferState(Transfer.TransferState.ZEROING);
        }
        transfer.setTransferState(Transfer.TransferState.BRAKING);
        drive(0, 0, 0);
        idle();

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
