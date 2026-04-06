package androidx.compose.runtime.saveable;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements s9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f382j;

    public /* synthetic */ h(int i10) {
        this.f382j = i10;
    }

    @Override // s9.c
    public final Object invoke(Object obj) {
        switch (this.f382j) {
            case 0:
                return SaveableStateHolderImpl.Saver$lambda$12((Map) obj);
            default:
                return SaverKt.AutoSaver$lambda$1(obj);
        }
    }
}
