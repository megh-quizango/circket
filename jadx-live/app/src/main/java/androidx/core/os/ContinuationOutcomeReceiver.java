package androidx.core.os;

import android.os.OutcomeReceiver;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.d;
import d9.u;
import i9.e;
import java.lang.Throwable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(31)
final class ContinuationOutcomeReceiver<R, E extends Throwable> extends AtomicBoolean implements OutcomeReceiver {
    private final e<R> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public ContinuationOutcomeReceiver(e<? super R> eVar) {
        super(false);
        this.continuation = eVar;
    }

    public void onError(E e) {
        if (compareAndSet(false, true)) {
            e<R> eVar = this.continuation;
            int i10 = u.f1836j;
            eVar.resumeWith(d.D(e));
        }
    }

    public void onResult(R r10) {
        if (compareAndSet(false, true)) {
            e<R> eVar = this.continuation;
            int i10 = u.f1836j;
            eVar.resumeWith(r10);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + ')';
    }
}
