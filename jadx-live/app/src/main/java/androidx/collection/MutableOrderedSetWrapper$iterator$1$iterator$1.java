package androidx.collection;

import aa.j;
import androidx.collection.MutableOrderedSetWrapper;
import com.bumptech.glide.d;
import d9.r0;
import j9.a;
import k9.e;
import k9.i;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.collection.MutableOrderedSetWrapper$iterator$1$iterator$1", f = "OrderedScatterSet.kt", l = {1489}, m = "invokeSuspend")
public final class MutableOrderedSetWrapper$iterator$1$iterator$1 extends i implements s9.e {
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ MutableOrderedSetWrapper<E> this$0;
    final /* synthetic */ MutableOrderedSetWrapper.AnonymousClass1 this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutableOrderedSetWrapper$iterator$1$iterator$1(MutableOrderedSetWrapper<E> mutableOrderedSetWrapper, MutableOrderedSetWrapper.AnonymousClass1 anonymousClass1, i9.e<? super MutableOrderedSetWrapper$iterator$1$iterator$1> eVar) {
        super(2, eVar);
        this.this$0 = mutableOrderedSetWrapper;
        this.this$1 = anonymousClass1;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        MutableOrderedSetWrapper$iterator$1$iterator$1 mutableOrderedSetWrapper$iterator$1$iterator$1 = new MutableOrderedSetWrapper$iterator$1$iterator$1(this.this$0, this.this$1, eVar);
        mutableOrderedSetWrapper$iterator$1$iterator$1.L$0 = obj;
        return mutableOrderedSetWrapper$iterator$1$iterator$1;
    }

    @Override // s9.e
    public final Object invoke(j jVar, i9.e<? super r0> eVar) {
        return ((MutableOrderedSetWrapper$iterator$1$iterator$1) create(jVar, eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        j jVar;
        MutableOrderedSetWrapper.AnonymousClass1 anonymousClass1;
        MutableOrderedSetWrapper mutableOrderedSetWrapper;
        long[] jArr;
        int i10;
        a aVar = a.f2417j;
        int i11 = this.label;
        if (i11 == 0) {
            d.p0(obj);
            jVar = (j) this.L$0;
            MutableOrderedScatterSet mutableOrderedScatterSet = ((MutableOrderedSetWrapper) this.this$0).parent;
            anonymousClass1 = this.this$1;
            mutableOrderedSetWrapper = this.this$0;
            jArr = mutableOrderedScatterSet.nodes;
            i10 = mutableOrderedScatterSet.tail;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = this.I$0;
            jArr = (long[]) this.L$3;
            mutableOrderedSetWrapper = (MutableOrderedSetWrapper) this.L$2;
            anonymousClass1 = (MutableOrderedSetWrapper.AnonymousClass1) this.L$1;
            jVar = (j) this.L$0;
            d.p0(obj);
        }
        if (i10 == Integer.MAX_VALUE) {
            return r0.f1833a;
        }
        int i12 = (int) ((jArr[i10] >> 31) & SieveCacheKt.NodeLinkMask);
        anonymousClass1.setCurrent(i10);
        Object obj2 = mutableOrderedSetWrapper.parent.elements[i10];
        this.L$0 = jVar;
        this.L$1 = anonymousClass1;
        this.L$2 = mutableOrderedSetWrapper;
        this.L$3 = jArr;
        this.I$0 = i12;
        this.label = 1;
        jVar.a(this, obj2);
        return aVar;
    }
}
