package w9;

import e0.k;
import java.util.Random;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends a {
    public final k l = new k(4);

    @Override // w9.a
    public final Random e() {
        Object obj = this.l.get();
        s.f(obj, "get(...)");
        return (Random) obj;
    }
}
