package u3;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n extends pa.e {
    public static final Unsafe b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e10) {
                throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new m());
        }
        try {
            d = unsafe.objectFieldOffset(p.class.getDeclaredField(CmcdData.STREAM_TYPE_LIVE));
            c = unsafe.objectFieldOffset(p.class.getDeclaredField("k"));
            e = unsafe.objectFieldOffset(p.class.getDeclaredField("j"));
            f = unsafe.objectFieldOffset(o.class.getDeclaredField("a"));
            g = unsafe.objectFieldOffset(o.class.getDeclaredField("b"));
            b = unsafe;
        } catch (NoSuchFieldException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // pa.e
    public final o A(p pVar) {
        o oVar;
        o oVar2 = o.c;
        do {
            oVar = pVar.l;
            if (oVar2 == oVar) {
                break;
            }
        } while (!i(pVar, oVar, oVar2));
        return oVar;
    }

    @Override // pa.e
    public final void I(o oVar, o oVar2) {
        b.putObject(oVar, g, oVar2);
    }

    @Override // pa.e
    public final void J(o oVar, Thread thread) {
        b.putObject(oVar, f, thread);
    }

    @Override // pa.e
    public final boolean g(p pVar, d dVar, d dVar2) {
        return k.a(b, pVar, c, dVar, dVar2);
    }

    @Override // pa.e
    public final boolean h(p pVar, Object obj, Object obj2) {
        return l.a(b, pVar, e, obj, obj2);
    }

    @Override // pa.e
    public final boolean i(p pVar, o oVar, o oVar2) {
        return j.a(b, pVar, d, oVar, oVar2);
    }

    @Override // pa.e
    public final d z(p pVar) {
        d dVar;
        d dVar2 = d.d;
        do {
            dVar = pVar.k;
            if (dVar2 == dVar) {
                break;
            }
        } while (!g(pVar, dVar, dVar2));
        return dVar;
    }
}
