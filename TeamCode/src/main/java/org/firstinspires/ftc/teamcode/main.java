package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.teamcode.Calculator.evaluate;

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
        String input = scanner.nextLine();
        evaluate(input);
    }
}