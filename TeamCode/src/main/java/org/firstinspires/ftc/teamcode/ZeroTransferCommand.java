package org.firstinspires.ftc.teamcode;

import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;
import com.seattlesolvers.solverslib.command.WaitUntilCommand;

public class ZeroTransferCommand extends SequentialCommandGroup {
    private static final long extraRunTime=2000;

    public ZeroTransferCommand(Transfer transfer, Intake intake){
        addCommands(
                new InstantCommand(()->transfer.setTransferState(Transfer.TransferState.ZEROING)),
                new InstantCommand(()->intake.setIntakeState(Intake.IntakeState.REVERSED)),
                new WaitUntilCommand(()->transfer.getTransferTicks()<30),
                new WaitCommand(extraRunTime),
                new InstantCommand(()->transfer.setTransferState(Transfer.TransferState.BRAKING)),
                new InstantCommand(()->intake.setIntakeState(Intake.IntakeState.OFF))
        );
    }

}
