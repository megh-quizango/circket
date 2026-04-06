package p0;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class s implements j0.g {
    public final t b;
    public final URL c;
    public final String d;
    public String e;
    public URL f;
    public volatile byte[] g;
    public int h;

    public s(URL url) {
        this(url, t.f2813a);
    }

    @Override // j0.g
    public final void b(MessageDigest messageDigest) {
        if (this.g == null) {
            this.g = c().getBytes(j0.g.f2363a);
        }
        messageDigest.update(this.g);
    }

    public final String c() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        URL url = this.c;
        f1.h.c(url, "Argument must not be null");
        return url.toString();
    }

    public final URL d() {
        if (this.f == null) {
            if (TextUtils.isEmpty(this.e)) {
                String string = this.d;
                if (TextUtils.isEmpty(string)) {
                    URL url = this.c;
                    f1.h.c(url, "Argument must not be null");
                    string = url.toString();
                }
                this.e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$[]");
            }
            this.f = new URL(this.e);
        }
        return this.f;
    }

    @Override // j0.g
    public final boolean equals(Object obj) {
        if (obj instanceof s) {
            s sVar = (s) obj;
            if (c().equals(sVar.c()) && this.b.equals(sVar.b)) {
                return true;
            }
        }
        return false;
    }

    @Override // j0.g
    public final int hashCode() {
        if (this.h == 0) {
            int iHashCode = c().hashCode();
            this.h = iHashCode;
            this.h = this.b.hashCode() + (iHashCode * 31);
        }
        return this.h;
    }

    public final String toString() {
        return c();
    }

    public s(String str) {
        this(str, t.f2813a);
    }

    public s(URL url, t tVar) {
        f1.h.c(url, "Argument must not be null");
        this.c = url;
        this.d = null;
        f1.h.c(tVar, "Argument must not be null");
        this.b = tVar;
    }

    public s(String str, t tVar) {
        this.c = null;
        if (!TextUtils.isEmpty(str)) {
            this.d = str;
            f1.h.c(tVar, "Argument must not be null");
            this.b = tVar;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }
}
