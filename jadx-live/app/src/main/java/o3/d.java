package o3;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final char[] f2736j;

    public d(CharSequence charSequence) {
        char[] charArray = charSequence.toString().toCharArray();
        this.f2736j = charArray;
        Arrays.sort(charArray);
    }

    @Override // o3.o
    public final boolean apply(Object obj) {
        return c(((Character) obj).charValue());
    }

    @Override // o3.k
    public final boolean c(char c) {
        return Arrays.binarySearch(this.f2736j, c) >= 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CharMatcher.anyOf(\"");
        for (char c : this.f2736j) {
            sb.append(k.a(c));
        }
        sb.append("\")");
        return sb.toString();
    }
}
