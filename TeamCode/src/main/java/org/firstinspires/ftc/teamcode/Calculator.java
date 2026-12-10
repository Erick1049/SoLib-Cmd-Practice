package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.teamcode.helper.delChar;

import java.util.ArrayList;

class Calculator {
    private static final char[] OPERATIONS = {'!', '·', '*', 'x', '÷', '/', '+', '-'};
    private static final byte[] PRIORITIES = {2, 1, 1, 1, 1, 1, 0, 0};

    static double solve(String INPUT) {
        byte level = 0;
        byte maxPriority = 0;
        ArrayList<Byte> priorities = new ArrayList<>();
        ArrayList<Integer> opPos = new ArrayList<>();
        for (int i = 0; i <= INPUT.length(); ++i) {
            if (INPUT.charAt(i) == '(') {
                ++level;
                INPUT = delChar(INPUT, i);
                --i;
            } else if (INPUT.charAt(i) == ')') {
                --level;
                INPUT = delChar(INPUT, i);
                --i;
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
        for (int i = maxPriority; i > -1; i--) {
            for (int j = 0; j <= priorities.size(); j)
        }
        /* We now have a list of every operation in the expression with their priority, and
        the highest priority. */
    }
}
