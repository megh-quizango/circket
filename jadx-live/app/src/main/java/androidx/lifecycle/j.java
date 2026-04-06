package androidx.lifecycle;

import androidx.arch.core.util.Function;
import kotlin.jvm.internal.h0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements s9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f537j;
    public final /* synthetic */ MediatorLiveData k;
    public final /* synthetic */ Object l;

    public /* synthetic */ j(MediatorLiveData mediatorLiveData, Object obj, int i10) {
        this.f537j = i10;
        this.k = mediatorLiveData;
        this.l = obj;
    }

    @Override // s9.c
    public final Object invoke(Object obj) {
        switch (this.f537j) {
            case 0:
                return Transformations.map$lambda$0(this.k, (s9.c) this.l, obj);
            case 1:
                return Transformations.distinctUntilChanged$lambda$0(this.k, (h0) this.l, obj);
            default:
                return Transformations.map$lambda$1(this.k, (Function) this.l, obj);
        }
    }
}
