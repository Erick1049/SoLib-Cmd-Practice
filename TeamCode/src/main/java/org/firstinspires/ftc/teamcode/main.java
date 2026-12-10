package org.firstinspires.ftc.teamcode;

import java.util.ArrayList;
import java.util.Scanner;
import com.seattlesolvers.solverslib.command.CommandBase;

public class main extends CommandBase {
    @SuppressWarnings({"PMD.UnusedPrivateField", "PMD.SingularField"})

    private final char[] OPERATIONS = {'!', '·', '*', 'x', '÷', '/', '+', '-'};
    private final byte[] PRIORITIES = {2, 1, 1, 1, 1, 1, 0, 0};
    Scanner scanner;
    public main() {}

    @Override
    public void initialize() { scanner = new Scanner(System.in); }

    @Override
    public void execute() {
        String INPUT = scanner.nextLine();
        byte level = 0;
        byte maxPriority = 0;
        ArrayList<Byte> priorities = new ArrayList<>();
        ArrayList<Integer> opPos = new ArrayList<>();
        for (int i = 0; i <= INPUT.length(); ++i) {
            if (INPUT.charAt(i) == '(') {
                level += 1;
            } else if (INPUT.charAt(i) == ')') {
                level -= 1;
            } else {
                for (int j = 0; j <= OPERATIONS.length; j++) {
                    if (INPUT.charAt(i) == OPERATIONS[j]) {
                        opPos.add(i);
                        byte priority = (byte) (3 * level + PRIORITIES[j]);
                        priorities.add(priority);
                        if (priority > maxPriority) { maxPriority = priority; }
                        break;
                    }
                }
            }
        }
        /* We now have a list of every operation in the expression with their priority, and
        the highest priority. */
    }
}