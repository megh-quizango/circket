package androidx.compose.runtime.saveable;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements s9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f378j;
    public final /* synthetic */ Object k;

    public /* synthetic */ d(Object obj, int i10) {
        this.f378j = i10;
        this.k = obj;
    }

    @Override // s9.c
    public final Object invoke(Object obj) {
        switch (this.f378j) {
            case 0:
                return Boolean.valueOf(SaveableStateHolderImpl.canBeSaved$lambda$0((SaveableStateHolderImpl) this.k, obj));
            default:
                return MapSaverKt.mapSaver$lambda$4((s9.c) this.k, (List) obj);
        }
    }
}
