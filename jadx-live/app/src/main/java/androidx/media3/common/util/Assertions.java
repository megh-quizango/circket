package androidx.media3.common.util;

import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class Assertions {
    private Assertions() {
    }

    @Deprecated
    public static void checkArgument(boolean z10) {
        com.bumptech.glide.d.m(z10);
    }

    @Deprecated
    public static int checkIndex(int i10, int i11, int i12) {
        if (i10 < i11 || i10 >= i12) {
            throw new IndexOutOfBoundsException();
        }
        return i10;
    }

    @Deprecated
    public static void checkMainThread() {
        com.bumptech.glide.d.A(Looper.myLooper() == Looper.getMainLooper(), "Not in application's main thread");
    }

    @Deprecated
    public static String checkNotEmpty(@Nullable String str) {
        com.bumptech.glide.d.m(!TextUtils.isEmpty(str));
        return str;
    }

    @Deprecated
    public static <T> T checkNotNull(@Nullable T t2, Object obj) {
        com.bumptech.glide.d.v(t2, obj);
        return t2;
    }

    @Deprecated
    public static void checkState(boolean z10) {
        com.bumptech.glide.d.z(z10);
    }

    @Deprecated
    public static <T> T checkStateNotNull(@Nullable T t2, Object obj) {
        com.bumptech.glide.d.v(t2, obj);
        return t2;
    }

    @Deprecated
    public static void checkArgument(boolean z10, Object obj) {
        com.bumptech.glide.d.n(z10, obj);
    }

    @Deprecated
    public static String checkNotEmpty(@Nullable String str, Object obj) {
        com.bumptech.glide.d.n(!TextUtils.isEmpty(str), obj);
        return str;
    }

    @Deprecated
    public static <T> T checkNotNull(@Nullable T t2) {
        t2.getClass();
        return t2;
    }

    @Deprecated
    public static void checkState(boolean z10, Object obj) {
        com.bumptech.glide.d.A(z10, obj);
    }

    @Deprecated
    public static <T> T checkStateNotNull(@Nullable T t2) {
        t2.getClass();
        return t2;
    }
}
