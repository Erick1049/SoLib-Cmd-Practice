package org.firstinspires.ftc.teamcode;

import java.util.Scanner;
import com.seattlesolvers.solverslib.command.CommandBase;

public class main extends CommandBase {
    @SuppressWarnings({"PMD.UnusedPrivateField", "PMD.SingularField"})
    Scanner scanner;
    public main() {}

    @Override
    public void initialize() { scanner = new Scanner(System.in); }

    @Override
    public void execute() {
        String INPUT = scanner.nextLine();

    }
}