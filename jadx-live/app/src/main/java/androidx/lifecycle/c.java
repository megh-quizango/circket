package androidx.lifecycle;

import androidx.lifecycle.CoroutineLiveDataKt;
import androidx.lifecycle.Transformations;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements s9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f521j;
    public final /* synthetic */ MediatorLiveData k;

    public /* synthetic */ c(MediatorLiveData mediatorLiveData, int i10) {
        this.f521j = i10;
        this.k = mediatorLiveData;
    }

    @Override // s9.c
    public final Object invoke(Object obj) {
        switch (this.f521j) {
            case 0:
                return CoroutineLiveDataKt.AnonymousClass2.invokeSuspend$lambda$0(this.k, obj);
            case 1:
                return Transformations.switchMap$lambda$0$0(this.k, obj);
            default:
                return Transformations.AnonymousClass2.onChanged$lambda$0(this.k, obj);
        }
    }
}
