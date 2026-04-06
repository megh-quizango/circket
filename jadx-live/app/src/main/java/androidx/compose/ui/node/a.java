package androidx.compose.ui.node;

import androidx.compose.ui.text.android.LayoutIntrinsics;
import androidx.constraintlayout.core.utils.GridCore;
import androidx.media3.datasource.cache.CacheSpan;
import androidx.media3.datasource.cache.LeastRecentlyUsedCacheEvictor;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.extractor.metadata.mp4.SlowMotionData;
import com.google.firebase.crashlytics.internal.persistence.CrashlyticsReportPersistence;
import d9.q;
import java.io.File;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Comparator {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f422j;

    public /* synthetic */ a(int i10) {
        this.f422j = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f422j) {
            case 0:
                return LayoutNode.ZComparator$lambda$42((LayoutNode) obj, (LayoutNode) obj2);
            case 1:
                return LayoutIntrinsics.computeMinIntrinsicWidth$lambda$1((q) obj, (q) obj2);
            case 2:
                return GridCore.lambda$parseSpans$0((String) obj, (String) obj2);
            case 3:
                return LeastRecentlyUsedCacheEvictor.compare((CacheSpan) obj, (CacheSpan) obj2);
            case 4:
                return HlsMediaPlaylist.Interstitial.lambda$new$0((HlsMediaPlaylist.ClientDefinedAttribute) obj, (HlsMediaPlaylist.ClientDefinedAttribute) obj2);
            case 5:
                return SlowMotionData.Segment.lambda$static$0((SlowMotionData.Segment) obj, (SlowMotionData.Segment) obj2);
            case 6:
                return CrashlyticsReportPersistence.lambda$static$0((File) obj, (File) obj2);
            default:
                return CrashlyticsReportPersistence.oldestEventFileFirst((File) obj, (File) obj2);
        }
    }
}
