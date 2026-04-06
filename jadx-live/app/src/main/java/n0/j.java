package n0;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends h {
    public j(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public j(Context context, long j10) {
        this(context, "image_manager_disk_cache", j10);
    }

    public j(Context context, String str, long j10) {
        super(new d0.c(14, context, str), j10);
    }
}
