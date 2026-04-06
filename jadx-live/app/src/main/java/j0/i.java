package j0;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class i {
    public static final b4.c e = new b4.c(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2364a;
    public final h b;
    public final String c;
    public volatile byte[] d;

    public i(String str, Object obj, h hVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        this.c = str;
        this.f2364a = obj;
        this.b = hVar;
    }

    public static i a(Object obj, String str) {
        return new i(str, obj, e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.c.equals(((i) obj).c);
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.b.w(new StringBuilder("Option{key='"), this.c, "'}");
    }
}
