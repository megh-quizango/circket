package com.personal.sdk.AppSecure;

import android.content.Context;
import android.util.Base64;
import android.widget.Toast;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class SecureText {
    private static Cipher ecipher = null;
    private static int iterationCount = 2000;
    private static byte[] iv;
    private static String pass;
    private static byte[] salt = new byte[8];
    Context context;
    SecretKey secret;

    public SecureText(Context context, String str) {
        try {
            this.context = context;
            pass = str;
            new SecureRandom().nextBytes(salt);
            this.secret = new SecretKeySpec(SecretKeyFactory.getInstance(Secure.decryptA("ECC1C5AFFC6A1D65FECEEEBF15AF2848C715A298BE1645D682C2CDBAD89651CA")).generateSecret(new PBEKeySpec(str.toCharArray(), salt, iterationCount, 256)).getEncoded(), Secure.decryptA("05652C468BFD07EC567CDB1CFF985586"));
            Cipher cipher = Cipher.getInstance(Secure.decryptA("19C7E3413D19681AB406CF2CE098B0F6FDA2AF4C96009E42874D0C9AFA543CB6"));
            ecipher = cipher;
            cipher.init(1, this.secret);
            iv = ((IvParameterSpec) ecipher.getParameters().getParameterSpec(IvParameterSpec.class)).getIV();
        } catch (Exception unused) {
        }
    }

    public String EncryptToFinalTransferText(String str) {
        try {
            return Base64.encodeToString(ecipher.doFinal(str.getBytes("UTF8")), 0) + Base64.encodeToString(salt, 0) + Base64.encodeToString(iv, 0);
        } catch (Exception unused) {
            return null;
        }
    }

    public String decrypt(Context context, String str) {
        String strSubstring = str.substring(0, str.length() - 38);
        String strSubstring2 = str.substring(str.length() - 38, str.length() - 25);
        String strSubstring3 = str.substring(str.length() - 25);
        byte[] bArrDecode = Base64.decode(strSubstring2, 0);
        byte[] bArrDecode2 = Base64.decode(strSubstring3, 0);
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(SecretKeyFactory.getInstance(Secure.decryptA("ECC1C5AFFC6A1D65FECEEEBF15AF2848C715A298BE1645D682C2CDBAD89651CA")).generateSecret(new PBEKeySpec(pass.toCharArray(), bArrDecode, iterationCount, 256)).getEncoded(), Secure.decryptA("05652C468BFD07EC567CDB1CFF985586"));
            Cipher cipher = Cipher.getInstance(Secure.decryptA("19C7E3413D19681AB406CF2CE098B0F6FDA2AF4C96009E42874D0C9AFA543CB6"));
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArrDecode2));
            return new String(cipher.doFinal(Base64.decode(strSubstring, 0)), "UTF8");
        } catch (BadPaddingException unused) {
            Toast.makeText(this.context, "Wrong password", 0).show();
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
