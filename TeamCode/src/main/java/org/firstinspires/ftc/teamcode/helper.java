package org.firstinspires.ftc.teamcode;

class helper {
    static String delChar(String str, int index) {
        return str.substring(0, index) + str.substring(index + 1);
    }
}
