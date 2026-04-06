package p3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n1 implements Iterator {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final n1 f2846j;
    public static final /* synthetic */ n1[] k;

    static {
        n1 n1Var = new n1("INSTANCE", 0);
        f2846j = n1Var;
        k = new n1[]{n1Var};
    }

    public static n1 valueOf(String str) {
        return (n1) Enum.valueOf(n1.class, str);
    }

    public static n1[] values() {
        return (n1[]) k.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        com.bumptech.glide.d.A(false, "no calls to next() since the last call to remove()");
    }
}
