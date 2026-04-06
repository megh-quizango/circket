package l1;

import android.content.Context;
import android.net.ConnectivityManager;
import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;
import java.net.MalformedURLException;
import java.net.URL;
import m1.l;
import o1.m;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements m {
    public final ConnectivityManager b;
    public final Context c;
    public final w1.a e;
    public final w1.a f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DataEncoder f2547a = new JsonDataEncoderBuilder().configureWith(l.f2613a).ignoreNullValues(true).build();
    public final URL d = b(a.c);
    public final int g = 130000;

    public c(Context context, w1.a aVar, w1.a aVar2) {
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.e = aVar2;
        this.f = aVar;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(a5.a.j("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|2|(1:4)(1:5)|6|(1:8)(9:10|(1:12)(2:13|(0))|15|(1:18)|19|26|20|24|25)|9|15|(0)|19|26|20|24|25) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00f7, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00f8, code lost:
    
        pa.e.w("CctTransportBackend", "Unable to find version code for package", r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final n1.r a(n1.r r6) {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l1.c.a(n1.r):n1.r");
    }
}
