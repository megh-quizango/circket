package w8;

import com.bumptech.glide.d;
import j8.e;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements za.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f3954j;
    public static final /* synthetic */ b[] k;

    static {
        b bVar = new b("CANCELLED", 0);
        f3954j = bVar;
        k = new b[]{bVar};
    }

    public static boolean a(long j10) {
        if (j10 > 0) {
            return true;
        }
        d.d0(new IllegalArgumentException(androidx.compose.foundation.b.q(j10, "n > 0 required but it was ")));
        return false;
    }

    public static boolean b(za.b bVar, za.b bVar2) {
        if (bVar == null) {
            return true;
        }
        bVar2.cancel();
        d.d0(new e("Subscription already set!"));
        return false;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) k.clone();
    }

    @Override // za.b
    public final void cancel() {
    }

    @Override // za.b
    public final void request(long j10) {
    }
}
