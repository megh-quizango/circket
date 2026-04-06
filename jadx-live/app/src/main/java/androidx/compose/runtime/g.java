package androidx.compose.runtime;

import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ComposableLambdaNImpl;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements s9.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f258j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ int l;
    public final /* synthetic */ Object m;

    public /* synthetic */ g(int i10, int i11, Object obj, Object obj2) {
        this.f258j = i11;
        this.m = obj;
        this.k = obj2;
        this.l = i10;
    }

    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f258j) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return CompositionLocalKt.CompositionLocalProvider$lambda$1((ProvidedValue) this.m, (s9.e) this.k, this.l, (Composer) obj, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj2).intValue();
                return CompositionLocalKt.CompositionLocalProvider$lambda$0((ProvidedValue[]) this.m, (s9.e) this.k, this.l, (Composer) obj, iIntValue2);
            case 2:
                int iIntValue3 = ((Integer) obj2).intValue();
                return CompositionLocalKt.CompositionLocalProvider$lambda$3((CompositionLocalContext) this.m, (s9.e) this.k, this.l, (Composer) obj, iIntValue3);
            case 3:
                int iIntValue4 = ((Integer) obj2).intValue();
                return ComposableLambdaImpl.invoke$lambda$0((ComposableLambdaImpl) this.m, this.k, this.l, (Composer) obj, iIntValue4);
            default:
                int iIntValue5 = ((Integer) obj2).intValue();
                return ComposableLambdaNImpl.invoke$lambda$0((Object[]) this.m, this.l, (ComposableLambdaNImpl) this.k, (Composer) obj, iIntValue5);
        }
    }

    public /* synthetic */ g(Object[] objArr, int i10, ComposableLambdaNImpl composableLambdaNImpl) {
        this.f258j = 4;
        this.m = objArr;
        this.l = i10;
        this.k = composableLambdaNImpl;
    }
}
