package com.bumptech.glide.load;

import j0.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public enum ImageHeaderParser$ImageType {
    GIF(true),
    JPEG(false),
    RAW(false),
    PNG_A(true),
    PNG(false),
    WEBP_A(true),
    WEBP(false),
    ANIMATED_WEBP(true),
    AVIF(true),
    ANIMATED_AVIF(true),
    UNKNOWN(false);


    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f1009j;

    ImageHeaderParser$ImageType(boolean z10) {
        this.f1009j = z10;
    }

    public boolean hasAlpha() {
        return this.f1009j;
    }

    public boolean isWebp() {
        int i10 = e.f2362a[ordinal()];
        return i10 == 1 || i10 == 2 || i10 == 3;
    }
}
