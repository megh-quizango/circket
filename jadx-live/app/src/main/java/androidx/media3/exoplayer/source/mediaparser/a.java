package androidx.media3.exoplayer.source.mediaparser;

import android.app.ApplicationExitInfo;
import android.media.MediaParser$InputReader;
import android.media.RouteDiscoveryPreference;
import com.google.android.gms.internal.ads.zzguf;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ ApplicationExitInfo i(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* bridge */ /* synthetic */ MediaParser$InputReader o(Object obj) {
        return (MediaParser$InputReader) obj;
    }

    public static /* synthetic */ RouteDiscoveryPreference.Builder p(zzguf zzgufVar) {
        return new RouteDiscoveryPreference.Builder(zzgufVar, false);
    }
}
