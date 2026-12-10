package org.firstinspires.ftc.teamcode.commands;

import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;
import com.seattlesolvers.solverslib.command.WaitUntilCommand;

import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Transfer;

public class ZeroTransferCommand extends SequentialCommandGroup {
    private static final double TICKS_THRESHOLD=30;
    private static final long EXTRA_RUN_TIME=2000;
    //if motor is spinning freely at top/skipping may be an issue? may need to change ticks threshold

    public ZeroTransferCommand(Transfer transfer, Intake intake){
        addCommands(
                new InstantCommand(()->transfer.setTransferState(Transfer.TransferState.ZEROING)),
                new InstantCommand(()->intake.setIntakeState(Intake.IntakeState.REVERSED)),
                new WaitUntilCommand(()->transfer.getTransferTicks()<TICKS_THRESHOLD),
                new WaitCommand(EXTRA_RUN_TIME),
                new InstantCommand(()->transfer.setTransferState(Transfer.TransferState.BRAKING)),
                new InstantCommand(()->intake.setIntakeState(Intake.IntakeState.OFF)),
                new InstantCommand(()->transfer.resetTransferEncoder())
        );
    }

}
