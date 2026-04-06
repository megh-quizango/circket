package androidx.media3.common.util;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class GlRect {
    public int bottom;
    public int left;
    public int right;
    public int top;

    public GlRect(int i10, int i11) {
        this(0, 0, i10, i11);
    }

    public GlRect(int i10, int i11, int i12, int i13) {
        com.bumptech.glide.d.m(i10 <= i12 && i11 <= i13);
        this.left = i10;
        this.bottom = i11;
        this.right = i12;
        this.top = i13;
    }
}
