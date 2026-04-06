package ba;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements aa.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f906a;
    public final int b;
    public final int c;
    public final s9.e d;

    public e(CharSequence input, int i10, int i11, s9.e getNextMatch) {
        kotlin.jvm.internal.s.g(input, "input");
        kotlin.jvm.internal.s.g(getNextMatch, "getNextMatch");
        this.f906a = input;
        this.b = i10;
        this.c = i11;
        this.d = getNextMatch;
    }

    @Override // aa.h
    public final Iterator iterator() {
        return new d(this);
    }
}
