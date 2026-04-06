package k2;

import android.util.Property;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends Property {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f2454a = new f(Integer.class, "circularRevealScrimColor");

    @Override // android.util.Property
    public final Object get(Object obj) {
        return Integer.valueOf(((h) obj).getCircularRevealScrimColor());
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        ((h) obj).setCircularRevealScrimColor(((Integer) obj2).intValue());
    }
}
