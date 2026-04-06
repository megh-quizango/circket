package com.personal.sdk.AppSecure;

import android.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Secure {
    static String alg1 = "QUVT";
    static String hashkey = "";
    static String hashkey1 = "TXlBY3Rpdml0eS5jbGFzcw==";
    private static byte[] keyValue;

    private static byte[] decrypt(byte[] bArr) throws Exception {
        String str = new String(Base64.decode(alg1, 0), "UTF-8");
        SecretKeySpec secretKeySpec = new SecretKeySpec(keyValue, str);
        Cipher cipher = Cipher.getInstance(str);
        cipher.init(2, secretKeySpec);
        return cipher.doFinal(bArr);
    }

    public static String decryptA(String str) throws Exception {
        String str2 = new String(Base64.decode(hashkey1, 0), "UTF-8");
        hashkey = str2;
        keyValue = str2.getBytes();
        return new String(decrypt(toByte(str)));
    }

    public static byte[] toByte(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            bArr[i10] = Integer.valueOf(str.substring(i11, i11 + 2), 16).byteValue();
        }
        return bArr;
    }
}
