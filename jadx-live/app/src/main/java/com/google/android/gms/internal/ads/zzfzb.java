package com.google.android.gms.internal.ads;

import androidx.datastore.core.Serializer;
import d9.r0;
import i9.e;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfzb implements Serializer {
    public static final zzfzb zza = new zzfzb();
    private static final zzfyy zzb;

    static {
        zzfyy zzfyyVarZzd = zzfyy.zzd();
        s.f(zzfyyVarZzd, "getDefaultInstance(...)");
        zzb = zzfyyVarZzd;
    }

    private zzfzb() {
    }

    @Override // androidx.datastore.core.Serializer
    public final /* synthetic */ Object getDefaultValue() {
        return zzb;
    }

    @Override // androidx.datastore.core.Serializer
    public final Object readFrom(InputStream inputStream, e eVar) {
        try {
            zzfyy zzfyyVarZzc = zzfyy.zzc(inputStream);
            s.d(zzfyyVarZzc);
            return zzfyyVarZzc;
        } catch (Exception unused) {
            return zzb;
        }
    }

    @Override // androidx.datastore.core.Serializer
    public final /* synthetic */ Object writeTo(Object obj, OutputStream outputStream, e eVar) throws IOException {
        ((zzfyy) obj).zzaO(outputStream);
        return r0.f1833a;
    }
}
