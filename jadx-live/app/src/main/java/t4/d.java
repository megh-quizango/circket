package t4;

import android.content.Context;
import d9.m;
import d9.w;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f3663a = m.b(c.f3662j);

    public static z4.b a() {
        a aVar = (a) f3663a.getValue();
        s.e(aVar, "null cannot be cast to non-null type com.onesignal.common.services.IServiceProvider");
        return (z4.b) aVar;
    }

    public static final boolean b(Context context) {
        return ((a) f3663a.getValue()).initWithContext(context, null);
    }
}
