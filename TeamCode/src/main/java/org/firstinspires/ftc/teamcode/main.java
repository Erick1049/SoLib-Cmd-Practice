package org.firstinspires.ftc.teamcode;

import java.util.ArrayList;
import java.util.Scanner;
import com.seattlesolvers.solverslib.command.CommandBase;

public class main extends CommandBase {
    @SuppressWarnings({"PMD.UnusedPrivateField", "PMD.SingularField"})

    char[] OPERATIONS = {'!', '·', '*', 'x', '÷', '/', '+', '-'};
    byte[] PRIORITIES = {2, 1, 1, 1, 1, 1, 0, 0};
    Scanner scanner;
    public main() { scanner = new Scanner(System.in); }

    @Override
    public void execute() {
        String INPUT = scanner.nextLine();
        byte level = 0;
        ArrayList<Byte> orders = new ArrayList<>();
        ArrayList<Integer> opPos = new ArrayList<>();
        for (int i = 0; i <= INPUT.length(); ++i) {
            if (INPUT.charAt(i) == '(') { level += 1; }
            else if (INPUT.charAt(i) == ')') { level -= 1; }
            else {
                for (int j = 0; j <= OPERATIONS.length; j++) {
                    if (INPUT.charAt(i) == OPERATIONS[j]) {
                        opPos.add(i);
                        orders.add((byte) (3 * level + PRIORITIES[j]));
                    }
                }
            }
        }
    }
}