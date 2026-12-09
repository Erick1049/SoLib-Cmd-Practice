package org.firstinspires.ftc.teamcode;

import java.util.Scanner;
import com.seattlesolvers.solverslib.command.CommandBase;

public class main extends CommandBase {
    @SuppressWarnings({"PMD.UnusedPrivateField", "PMD.SingularField"})

    Scanner scanner;
    public main() {
        scanner = new Scanner(System.in);
    }

    @Override
    public void execute() {
        String INPUT = scanner.nextLine();
        byte level = 0;
        byte[] orders;
        int[] opPos;
        for (int i = 0; i <= INPUT.length(); ++i) {
            if (INPUT.charAt(i) == '(') { level += 1; }
            if (INPUT.charAt(i) == ')') { level -= 1; }
            if (INPUT.charAt(i) == '+') {
                orders[orders.length] = (byte) (3 * level);
                opPos[opPos.length] = i;
            }
        }
    }
}