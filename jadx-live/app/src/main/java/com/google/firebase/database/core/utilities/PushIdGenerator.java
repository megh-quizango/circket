package com.google.firebase.database.core.utilities;

import com.google.firebase.database.snapshot.ChildKey;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class PushIdGenerator {
    private static final int MAX_KEY_LEN = 786;
    private static final char MAX_PUSH_CHAR = 'z';
    private static final char MIN_PUSH_CHAR = '-';
    private static final String PUSH_CHARS = "-0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz";
    private static final Random randGen = new Random();
    private static long lastPushTime = 0;
    private static final int[] lastRandChars = new int[12];

    public static synchronized String generatePushChildName(long j10) {
        StringBuilder sb;
        try {
            boolean z10 = j10 == lastPushTime;
            lastPushTime = j10;
            char[] cArr = new char[8];
            sb = new StringBuilder(20);
            for (int i10 = 7; i10 >= 0; i10--) {
                cArr[i10] = PUSH_CHARS.charAt((int) (j10 % 64));
                j10 /= 64;
            }
            Utilities.hardAssert(j10 == 0);
            sb.append(cArr);
            if (z10) {
                incrementArray();
            } else {
                for (int i11 = 0; i11 < 12; i11++) {
                    lastRandChars[i11] = randGen.nextInt(64);
                }
            }
            for (int i12 = 0; i12 < 12; i12++) {
                sb.append(PUSH_CHARS.charAt(lastRandChars[i12]));
            }
            Utilities.hardAssert(sb.length() == 20);
        } catch (Throwable th) {
            throw th;
        }
        return sb.toString();
    }

    private static void incrementArray() {
        for (int i10 = 11; i10 >= 0; i10--) {
            int[] iArr = lastRandChars;
            int i11 = iArr[i10];
            if (i11 != 63) {
                iArr[i10] = i11 + 1;
                return;
            }
            iArr[i10] = 0;
        }
    }

    public static final String predecessor(String str) {
        Validation.validateNullableKey(str);
        Integer numTryParseInt = Utilities.tryParseInt(str);
        if (numTryParseInt != null) {
            return numTryParseInt.intValue() == Integer.MIN_VALUE ? ChildKey.MIN_KEY_NAME : String.valueOf(numTryParseInt.intValue() - 1);
        }
        StringBuilder sb = new StringBuilder(str);
        if (sb.charAt(sb.length() - 1) == '-') {
            return sb.length() == 1 ? String.valueOf(Integer.MAX_VALUE) : sb.substring(0, sb.length() - 1);
        }
        sb.setCharAt(sb.length() - 1, PUSH_CHARS.charAt(PUSH_CHARS.indexOf(sb.charAt(sb.length() - 1)) - 1));
        sb.append(new String(new char[786 - sb.length()]).replace("\u0000", "z"));
        return sb.toString();
    }

    public static final String successor(String str) {
        Validation.validateNullableKey(str);
        Integer numTryParseInt = Utilities.tryParseInt(str);
        if (numTryParseInt != null) {
            return numTryParseInt.intValue() == Integer.MAX_VALUE ? String.valueOf(MIN_PUSH_CHAR) : String.valueOf(numTryParseInt.intValue() + 1);
        }
        StringBuilder sb = new StringBuilder(str);
        if (sb.length() < MAX_KEY_LEN) {
            sb.append(MIN_PUSH_CHAR);
            return sb.toString();
        }
        int length = sb.length() - 1;
        while (length >= 0 && sb.charAt(length) == 'z') {
            length--;
        }
        if (length == -1) {
            return ChildKey.MAX_KEY_NAME;
        }
        int i10 = length + 1;
        sb.replace(length, i10, String.valueOf(PUSH_CHARS.charAt(PUSH_CHARS.indexOf(sb.charAt(length)) + 1)));
        return sb.substring(0, i10);
    }
}
