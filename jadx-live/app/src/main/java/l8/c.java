package l8;

import java.util.concurrent.atomic.AtomicReference;
import m8.i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f2560j;
    public static final /* synthetic */ c[] k;

    static {
        c cVar = new c("DISPOSED", 0);
        f2560j = cVar;
        k = new c[]{cVar};
    }

    public static boolean a(AtomicReference atomicReference) {
        i8.b bVar;
        i8.b bVar2 = (i8.b) atomicReference.get();
        c cVar = f2560j;
        if (bVar2 == cVar || (bVar = (i8.b) atomicReference.getAndSet(cVar)) == cVar) {
            return false;
        }
        if (bVar == null) {
            return true;
        }
        bVar.dispose();
        return true;
    }

    public static boolean b(i8.b bVar) {
        return bVar == f2560j;
    }

    public static boolean c(AtomicReference atomicReference, i8.b bVar) {
        while (true) {
            i8.b bVar2 = (i8.b) atomicReference.get();
            if (bVar2 == f2560j) {
                if (bVar == null) {
                    return false;
                }
                bVar.dispose();
                return false;
            }
            while (!atomicReference.compareAndSet(bVar2, bVar)) {
                if (atomicReference.get() != bVar2) {
                    break;
                }
            }
            return true;
        }
    }

    public static boolean d(AtomicReference atomicReference, i8.b bVar) {
        while (true) {
            i8.b bVar2 = (i8.b) atomicReference.get();
            if (bVar2 == f2560j) {
                if (bVar == null) {
                    return false;
                }
                bVar.dispose();
                return false;
            }
            while (!atomicReference.compareAndSet(bVar2, bVar)) {
                if (atomicReference.get() != bVar2) {
                    break;
                }
            }
            if (bVar2 == null) {
                return true;
            }
            bVar2.dispose();
            return true;
        }
    }

    public static boolean e(AtomicReference atomicReference, i8.b bVar) {
        i.b(bVar, "d is null");
        while (!atomicReference.compareAndSet(null, bVar)) {
            if (atomicReference.get() != null) {
                bVar.dispose();
                if (atomicReference.get() == f2560j) {
                    return false;
                }
                com.bumptech.glide.d.d0(new j8.e("Disposable already set!"));
                return false;
            }
        }
        return true;
    }

    public static boolean f(i8.b bVar, i8.b bVar2) {
        if (bVar2 == null) {
            com.bumptech.glide.d.d0(new NullPointerException("next is null"));
            return false;
        }
        if (bVar == null) {
            return true;
        }
        bVar2.dispose();
        com.bumptech.glide.d.d0(new j8.e("Disposable already set!"));
        return false;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) k.clone();
    }

    @Override // i8.b
    public final void dispose() {
    }
}
