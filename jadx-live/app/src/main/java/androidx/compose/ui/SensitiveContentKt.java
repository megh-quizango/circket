package androidx.compose.ui;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SensitiveContentKt {
    public static final Modifier sensitiveContent(Modifier modifier, boolean z10) {
        return modifier.then(new SensitiveNodeElement(z10));
    }

    public static /* synthetic */ Modifier sensitiveContent$default(Modifier modifier, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return sensitiveContent(modifier, z10);
    }
}
