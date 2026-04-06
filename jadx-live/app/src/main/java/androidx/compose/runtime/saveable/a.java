package androidx.compose.runtime.saveable;

import androidx.compose.runtime.MutableState;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements s9.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f375j;
    public final /* synthetic */ Object k;

    public /* synthetic */ a(Object obj, int i10) {
        this.f375j = i10;
        this.k = obj;
    }

    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f375j) {
            case 0:
                return ListSaverKt.listSaver$lambda$1((s9.e) this.k, (SaverScope) obj, obj2);
            case 1:
                return MapSaverKt.mapSaver$lambda$2((s9.e) this.k, (SaverScope) obj, obj2);
            default:
                return RememberSaveableKt.mutableStateSaver$lambda$6$lambda$5((Saver) this.k, (SaverScope) obj, (MutableState) obj2);
        }
    }
}
