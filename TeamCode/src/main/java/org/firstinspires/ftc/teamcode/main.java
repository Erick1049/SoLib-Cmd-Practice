package org.firstinspires.ftc.teamcode;

import java.util.ArrayList;
import java.util.Scanner;
import com.seattlesolvers.solverslib.command.CommandBase;

public class main extends CommandBase {
    @SuppressWarnings({"PMD.UnusedPrivateField", "PMD.SingularField"})

    char[] OPERATIONS = {'!', '·', '*', 'x', '/', '÷', '+', '-'};
    Scanner scanner;
    public main() {
        scanner = new Scanner(System.in);
    }

    @Override
    public void execute() {
        String INPUT = scanner.nextLine();
        byte level = 0;
        ArrayList<Byte> orders = new ArrayList<>();
        ArrayList<Integer> opPos = new ArrayList<>();
        for (int i = 0; i <= INPUT.length(); ++i) {
            if (INPUT.charAt(i) == '(') { level += 1; }
            if (INPUT.charAt(i) == ')') { level -= 1; }
            if (
                INPUT.charAt(i) == '+' || INPUT.charAt(i) == '-'
            ) {
                orders.add((byte) (3 * level));
                opPos.add(i);
            } else if (
                ) {

            }
        }
    }
}