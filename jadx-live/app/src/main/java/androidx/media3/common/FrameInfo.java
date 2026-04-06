package androidx.media3.common;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public class FrameInfo {
    public final Format format;
    public final long offsetToAddUs;

    public FrameInfo(Format format, long j10) {
        com.bumptech.glide.d.n(format.colorInfo != null, "format colorInfo must be set");
        int i10 = format.width;
        com.bumptech.glide.d.l(i10, "format width must be positive, but is: %s", i10 > 0);
        int i11 = format.height;
        com.bumptech.glide.d.l(i11, "format height must be positive, but is: %s", i11 > 0);
        this.format = format;
        this.offsetToAddUs = j10;
    }
}
