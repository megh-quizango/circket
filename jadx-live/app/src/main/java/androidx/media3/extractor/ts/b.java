package androidx.media3.extractor.ts;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.container.ReorderingBufferQueue;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements ReorderingBufferQueue.OutputConsumer {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f752j;
    public final /* synthetic */ Object k;

    public /* synthetic */ b(Object obj, int i10) {
        this.f752j = i10;
        this.k = obj;
    }

    @Override // androidx.media3.container.ReorderingBufferQueue.OutputConsumer
    public final void consume(long j10, ParsableByteArray parsableByteArray) {
        switch (this.f752j) {
            case 0:
                ((UserDataReader) this.k).lambda$new$0(j10, parsableByteArray);
                break;
            default:
                ((SeiReader) this.k).lambda$new$0(j10, parsableByteArray);
                break;
        }
    }
}
