package androidx.media3.exoplayer.source.preload;

import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.source.MediaSource;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import n1.x;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f696j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f696j = i10;
        this.k = obj;
        this.n = obj2;
        this.l = obj3;
        this.m = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f696j;
        Object obj = this.m;
        Object obj2 = this.l;
        Object obj3 = this.n;
        Object obj4 = this.k;
        switch (i10) {
            case 0:
                ((BasePreloadManager) obj4).lambda$onError$7((MediaItem) obj3, (o3.o) obj2, (PreloadException) obj);
                break;
            case 1:
                ((BasePreloadManager) obj4).lambda$onError$5((MediaSource) obj3, (o3.o) obj2, (PreloadException) obj);
                break;
            case 2:
                ((UserMetadata) obj4).lambda$setNewSession$0((String) obj3, (Map) obj2, (List) obj);
                break;
            default:
                s1.a aVar = (s1.a) obj4;
                x xVar = (x) obj3;
                k1.k kVar = (k1.k) obj2;
                n1.j jVar = (n1.j) obj;
                Logger logger = s1.a.f;
                aVar.getClass();
                Logger logger2 = s1.a.f;
                try {
                    o1.m mVarA = ((o1.k) aVar.c).a(xVar.a());
                    if (mVarA == null) {
                        String str = "Transport backend '" + xVar.a() + "' is not registered";
                        logger2.warning(str);
                        kVar.a(new IllegalArgumentException(str));
                    } else {
                        ((u1.o) aVar.e).f(new androidx.media3.exoplayer.hls.a(aVar, xVar, ((l1.c) mVarA).a(jVar), 9));
                        kVar.a(null);
                    }
                } catch (Exception e) {
                    logger2.warning("Error scheduling event " + e.getMessage());
                    kVar.a(e);
                    return;
                }
                break;
        }
    }
}
