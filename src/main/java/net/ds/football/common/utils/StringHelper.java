package net.ds.football.common.utils;

import java.util.Random;

public class StringHelper {

    /**
     * 임시 비밀번호
     * @return
     */
    public static String excuteGeneratePwd() {
        char[] passwordTable1 = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L',
                'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X',
                'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j',
                'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v',
                'w', 'x', 'y', 'z'};
        char[] passwordTable2 = {'!', '@', '#', '$', '%', '^', '&', '*', '(', ')'};
        char[] passwordTable3 = {'1', '2', '3', '4', '5', '6', '7', '8', '9', '0'};

        Random random = new Random(System.currentTimeMillis());
        int tablelength1 = passwordTable1.length;
        int tablelength2 = passwordTable2.length;
        int tablelength3 = passwordTable3.length;
        StringBuffer buf = new StringBuffer();

        for (int i = 0; i < 5; i++) {
            buf.append(passwordTable1[random.nextInt(tablelength1)]);
        }
        for (int i = 0; i < 1; i++) {
            buf.append(passwordTable2[random.nextInt(tablelength2)]);
        }
        for (int i = 0; i < 2; i++) {
            buf.append(passwordTable3[random.nextInt(tablelength3)]);
        }

        return buf.toString();
    }

}
