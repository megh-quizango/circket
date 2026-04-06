package androidx.media3.extractor.text;

import androidx.media3.common.text.Cue;
import o3.l;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f747a;

    public /* synthetic */ a(int i10) {
        this.f747a = i10;
    }

    @Override // o3.l
    public final Object apply(Object obj) {
        switch (this.f747a) {
            case 0:
                return CuesWithTimingSubtitle.lambda$static$0((CuesWithTiming) obj);
            default:
                return ((Cue) obj).toSerializableBundle();
        }
    }
}
