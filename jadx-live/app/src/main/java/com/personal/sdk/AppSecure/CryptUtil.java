package com.personal.sdk.AppSecure;

import android.content.Context;
import android.util.Base64;
import com.personal.sdk.R$string;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class CryptUtil {
    private static final String ALGORITHM = "1B5992C9E4A138BB47E5862FD2209032";
    private static final String IV = "C2DEEBD14BA71AC04A3130B9D2473962";
    private static final String MODE = "93F10E7736FA5EBF3A7B3595E26B182407D96C021F291E5AB99389A7DEC93628";

    public static String decrypt(Context context, String str) throws Exception {
        byte[] bArrDecode = Base64.decode(str, 0);
        String strDecryptA = Secure.decryptA(ALGORITHM);
        String strDecryptA2 = Secure.decryptA(MODE);
        String strDecryptA3 = Secure.decryptA(IV);
        SecretKeySpec secretKeySpec = new SecretKeySpec(context.getResources().getString(R$string.word).getBytes(), strDecryptA);
        Cipher cipher = Cipher.getInstance(strDecryptA2);
        cipher.init(2, secretKeySpec, new IvParameterSpec(strDecryptA3.getBytes()));
        return new String(cipher.doFinal(bArrDecode));
    }
}
