package com.google.android.gms.internal.ads;

import com.bumptech.glide.d;
import ea.a1;
import ea.c0;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfzj {
    public static final zzfzh zza(final ExecutorService executorService) {
        s.g(executorService, "executorService");
        return new zzfzh() { // from class: com.google.android.gms.internal.ads.zzfzi
            @Override // com.google.android.gms.internal.ads.zzfzh
            public final c0 zza() {
                return d.b(new a1(executorService));
            }
        };
    }
}
