package l0;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 implements Appendable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Appendable f2492j;
    public boolean k = true;

    public d0(Appendable appendable) {
        this.f2492j = appendable;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) throws IOException {
        boolean z10 = this.k;
        Appendable appendable = this.f2492j;
        if (z10) {
            this.k = false;
            appendable.append("  ");
        }
        this.k = c == '\n';
        appendable.append(c);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) throws IOException {
        if (charSequence == null) {
            charSequence = "";
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i10, int i11) throws IOException {
        if (charSequence == null) {
            charSequence = "";
        }
        boolean z10 = this.k;
        Appendable appendable = this.f2492j;
        boolean z11 = false;
        if (z10) {
            this.k = false;
            appendable.append("  ");
        }
        if (charSequence.length() > 0 && charSequence.charAt(i11 - 1) == '\n') {
            z11 = true;
        }
        this.k = z11;
        appendable.append(charSequence, i10, i11);
        return this;
    }
}
