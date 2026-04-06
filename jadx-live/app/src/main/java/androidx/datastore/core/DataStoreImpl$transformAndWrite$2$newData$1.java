package androidx.datastore.core;

import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import k9.e;
import k9.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2$newData$1", f = "DataStoreImpl.kt", l = {331}, m = "invokeSuspend")
public final class DataStoreImpl$transformAndWrite$2$newData$1 extends j implements s9.e {
    final /* synthetic */ Data<T> $curData;
    final /* synthetic */ s9.e $transform;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$transformAndWrite$2$newData$1(s9.e eVar, Data<T> data, i9.e<? super DataStoreImpl$transformAndWrite$2$newData$1> eVar2) {
        super(2, eVar2);
        this.$transform = eVar;
        this.$curData = data;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        return new DataStoreImpl$transformAndWrite$2$newData$1(this.$transform, this.$curData, eVar);
    }

    @Override // s9.e
    public final Object invoke(c0 c0Var, i9.e<? super T> eVar) {
        return ((DataStoreImpl$transformAndWrite$2$newData$1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        j9.a aVar = j9.a.f2417j;
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.p0(obj);
            return obj;
        }
        d.p0(obj);
        s9.e eVar = this.$transform;
        Object value = this.$curData.getValue();
        this.label = 1;
        Object objInvoke = eVar.invoke(value, this);
        return objInvoke == aVar ? aVar : objInvoke;
    }
}
