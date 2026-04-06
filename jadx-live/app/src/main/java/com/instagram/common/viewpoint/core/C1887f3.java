package com.instagram.common.viewpoint.core;

import android.text.TextUtils;
import androidx.media3.extractor.ts.TsExtractor;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import okhttp3.internal.ws.WebSocketProtocol;
import okio.Utf8;
import org.json.JSONObject;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.f3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C1887f3 extends AbstractRunnableC1477Wc {
    public static byte[] A05;
    public final /* synthetic */ int A00;
    public final /* synthetic */ T8 A01;
    public final /* synthetic */ TW A02;
    public final /* synthetic */ C1403Te A03;
    public final /* synthetic */ String A04;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 7);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{115, -97, -64, -67, -48, -62, 123, -66, -51, -68, -50, -61, 123, -67, -64, -66, -68, -48, -50, -64, 123, -50, -96, -55, -47, -60, -51, -54, -55, -56, -64, -55, -49, -97, -68, -49, -68, -85, -51, -54, -47, -60, -65, -64, -51, 123, -55, -54, -49, 123, -60, -55, -59, -64, -66, -49, -64, -65, 113, -121, -116, -119, 62, -121, -111, 62, -116, -109, -118, -118, Utf8.REPLACEMENT_BYTE, -109, -106, -106, -101, -90, -101, -95, -96, -109, -98, -111, -101, -96, -104, -95, 116, -119, 116, 124, 127, 116, 117, 127, 120, 114, 119, 124, -122, 126, 114, -122, -125, 116, 118, 120, -26, -28, -26, -21, -24, -106, -119, -121, -109, -106, -120, -125, -120, -123, -104, -123, -122, -123, -105, -119, -59, -72, -60, -56, -72, -58, -57, -78, -68, -73, -115, -113, 124, -114, -109, -118, 127, -104, -102, -121, -103, -98, -107, -118, -124, -120, -108, -119, -118};
    }

    public C1887f3(T8 t82, String str, int i10, C1403Te c1403Te, TW tw) {
        this.A01 = t82;
        this.A04 = str;
        this.A00 = i10;
        this.A03 = c1403Te;
        this.A02 = tw;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC1477Wc
    public final void A07() {
        String strA03;
        Map<String, String> mapA5a;
        String strA8L;
        try {
            if (TX.A0K(this.A01, this.A04, this.A00, this.A03)) {
                return;
            }
            VL.A08(this.A01, VD.A0A.toString() + A00(0, 1, 50) + this.A04);
            Throwable cause = this.A03.getCause();
            if (cause != null) {
                strA03 = AbstractC1517Xt.A03(this.A01, cause);
            } else if (AbstractC1442Ur.A0R(this.A01)) {
                T8 t82 = this.A01;
                Throwable deLogExceptionCause = this.A03;
                strA03 = AbstractC1517Xt.A03(t82, deLogExceptionCause);
            } else {
                strA03 = A00(0, 0, 81) + this.A03.getMessage();
            }
            if (AbstractC1442Ur.A0V(this.A01)) {
                mapA5a = this.A01.A04().A5a();
            } else if (this.A02 != null) {
                mapA5a = this.A02.A7z();
            } else if (TX.A02) {
                TX.A0F(new RuntimeException(A00(1, 57, 84), this.A03));
                mapA5a = new HashMap<>();
            } else {
                mapA5a = this.A01.A04().A5a();
            }
            mapA5a.put(A00(TsExtractor.TS_STREAM_TYPE_DTS_HD, 7, 19), this.A04);
            mapA5a.put(A00(143, 12, 30), String.valueOf(this.A00));
            JSONObject jSONObjectA03 = this.A03.A03();
            if (jSONObjectA03 != null) {
                mapA5a.put(A00(71, 15, 43), jSONObjectA03.toString());
            }
            if ((A00(FacebookMediationAdapter.ERROR_WRONG_NATIVE_TYPE, 5, 124).equals(this.A04) || A00(FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION, 15, 29).equals(this.A04)) && (strA8L = this.A01.A04().A8L()) != null) {
                mapA5a.put(A00(86, 20, 12), strA8L);
            }
            String strA0C = this.A01.A0C();
            if (strA0C != null && !TextUtils.isEmpty(strA0C)) {
                mapA5a.put(A00(WebSocketProtocol.PAYLOAD_SHORT, 10, 76), strA0C);
            }
            TV tv = (TV) TX.A0A.get();
            if (tv == null) {
                TX.A0F(new RuntimeException(A00(58, 13, 23)));
            } else {
                tv.AL5(strA03, mapA5a, this.A01);
            }
        } catch (Throwable t2) {
            TX.A0F(t2);
        }
    }
}
