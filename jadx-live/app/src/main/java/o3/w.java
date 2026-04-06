package o3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w implements Iterator {
    public String k;
    public final CharSequence l;
    public final k m;
    public int o;
    public final /* synthetic */ int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ y f2747q;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2746j = 2;
    public int n = 0;

    public w(y yVar, z zVar, CharSequence charSequence, int i10) {
        this.p = i10;
        this.f2747q = yVar;
        this.m = zVar.f2749a;
        this.o = zVar.c;
        this.l = charSequence;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        r3 = r3 + 1;
     */
    @Override // java.util.Iterator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean hasNext() {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.w.hasNext():boolean");
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f2746j = 2;
        String str = this.k;
        this.k = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
