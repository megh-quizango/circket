package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.ContentInViewNode;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Rect;
import d9.r0;
import d9.u;
import ea.i;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.c;
import y9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class BringIntoViewRequestPriorityQueue {
    public static final int $stable = MutableVector.$stable;
    private final MutableVector<ContentInViewNode.Request> requests = new MutableVector<>(new ContentInViewNode.Request[16], 0);

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.BringIntoViewRequestPriorityQueue$enqueue$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements c {
        final /* synthetic */ ContentInViewNode.Request $request;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ContentInViewNode.Request request) {
            super(1);
            this.$request = request;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return r0.f1833a;
        }

        public final void invoke(Throwable th) {
            BringIntoViewRequestPriorityQueue.this.requests.remove(this.$request);
        }
    }

    public final void cancelAndRemoveAll(Throwable th) {
        MutableVector<ContentInViewNode.Request> mutableVector = this.requests;
        int size = mutableVector.getSize();
        i[] iVarArr = new i[size];
        for (int i10 = 0; i10 < size; i10++) {
            iVarArr[i10] = mutableVector.getContent()[i10].getContinuation();
        }
        for (int i11 = 0; i11 < size; i11++) {
            iVarArr[i11].g(th);
        }
        if (!this.requests.isEmpty()) {
            throw new IllegalStateException("uncancelled requests present");
        }
    }

    public final boolean enqueue(ContentInViewNode.Request request) {
        Rect rect = (Rect) request.getCurrentBounds().invoke();
        if (rect == null) {
            i continuation = request.getContinuation();
            int i10 = u.f1836j;
            continuation.resumeWith(r0.f1833a);
            return false;
        }
        request.getContinuation().q(new AnonymousClass1(request));
        f fVar = new f(0, this.requests.getSize() - 1);
        int i11 = fVar.f4030j;
        int i12 = fVar.k;
        if (i11 <= i12) {
            while (true) {
                Rect rect2 = (Rect) this.requests.getContent()[i12].getCurrentBounds().invoke();
                if (rect2 != null) {
                    Rect rectIntersect = rect.intersect(rect2);
                    if (s.b(rectIntersect, rect)) {
                        this.requests.add(i12 + 1, request);
                        return true;
                    }
                    if (!s.b(rectIntersect, rect2)) {
                        CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                        int size = this.requests.getSize() - 1;
                        if (size <= i12) {
                            while (true) {
                                this.requests.getContent()[i12].getContinuation().g(cancellationException);
                                if (size == i12) {
                                    break;
                                }
                                size++;
                            }
                        }
                    }
                }
                if (i12 == i11) {
                    break;
                }
                i12--;
            }
        }
        this.requests.add(0, request);
        return true;
    }

    public final void forEachFromSmallest(c cVar) {
        MutableVector mutableVector = this.requests;
        int size = mutableVector.getSize();
        if (size > 0) {
            int i10 = size - 1;
            Object[] content = mutableVector.getContent();
            do {
                cVar.invoke(((ContentInViewNode.Request) content[i10]).getCurrentBounds().invoke());
                i10--;
            } while (i10 >= 0);
        }
    }

    public final int getSize() {
        return this.requests.getSize();
    }

    public final boolean isEmpty() {
        return this.requests.isEmpty();
    }

    public final void resumeAndRemoveAll() {
        f fVar = new f(0, this.requests.getSize() - 1);
        int i10 = fVar.f4030j;
        int i11 = fVar.k;
        if (i10 <= i11) {
            while (true) {
                i continuation = this.requests.getContent()[i10].getContinuation();
                int i12 = u.f1836j;
                continuation.resumeWith(r0.f1833a);
                if (i10 == i11) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        this.requests.clear();
    }

    public final void resumeAndRemoveWhile(c cVar) {
        while (this.requests.isNotEmpty() && ((Boolean) cVar.invoke(((ContentInViewNode.Request) this.requests.last()).getCurrentBounds().invoke())).booleanValue()) {
            i continuation = ((ContentInViewNode.Request) this.requests.removeAt(this.requests.getSize() - 1)).getContinuation();
            int i10 = u.f1836j;
            continuation.resumeWith(r0.f1833a);
        }
    }
}
