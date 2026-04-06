package ba;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements Iterator, t9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CharSequence f911j;
    public int k;
    public int l;
    public int m;
    public int n;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public a(kotlin.jvm.internal.k kVar) {
        }
    }

    static {
        new a(null);
    }

    public i(CharSequence string) {
        kotlin.jvm.internal.s.g(string, "string");
        this.f911j = string;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10;
        int i11;
        int i12 = this.k;
        if (i12 != 0) {
            return i12 == 1;
        }
        if (this.n < 0) {
            this.k = 2;
            return false;
        }
        CharSequence charSequence = this.f911j;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i13 = this.l; i13 < length2; i13++) {
            char cCharAt = charSequence.charAt(i13);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i10 = (cCharAt == '\r' && (i11 = i13 + 1) < charSequence.length() && charSequence.charAt(i11) == '\n') ? 2 : 1;
                length = i13;
                this.k = 1;
                this.n = i10;
                this.m = length;
                return true;
            }
        }
        i10 = -1;
        this.k = 1;
        this.n = i10;
        this.m = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.k = 0;
        int i10 = this.m;
        int i11 = this.l;
        this.l = this.n + i10;
        return this.f911j.subSequence(i11, i10).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
