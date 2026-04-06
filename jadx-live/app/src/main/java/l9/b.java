package l9;

import e9.a0;
import e9.c;
import e9.g;
import java.io.Serializable;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends g implements a, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Enum[] f2563j;

    public b(Enum<Object>[] entries) {
        s.g(entries, "entries");
        this.f2563j = entries;
    }

    @Override // e9.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r42 = (Enum) obj;
        return ((Enum) a0.E(r42.ordinal(), this.f2563j)) == r42;
    }

    @Override // e9.g, java.util.List
    public final Object get(int i10) {
        c cVar = g.Companion;
        Enum[] enumArr = this.f2563j;
        int length = enumArr.length;
        cVar.getClass();
        c.b(i10, length);
        return enumArr[i10];
    }

    @Override // e9.g, e9.a
    public final int getSize() {
        return this.f2563j.length;
    }

    @Override // e9.g, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r42 = (Enum) obj;
        int iOrdinal = r42.ordinal();
        if (((Enum) a0.E(iOrdinal, this.f2563j)) == r42) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // e9.g, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r42 = (Enum) obj;
        int iOrdinal = r42.ordinal();
        if (((Enum) a0.E(iOrdinal, this.f2563j)) == r42) {
            return iOrdinal;
        }
        return -1;
    }
}
