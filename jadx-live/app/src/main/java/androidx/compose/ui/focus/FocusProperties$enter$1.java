package androidx.compose.ui.focus;

import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class FocusProperties$enter$1 extends t implements c {
    public static final FocusProperties$enter$1 INSTANCE = new FocusProperties$enter$1();

    public FocusProperties$enter$1() {
        super(1);
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m3791invoke3ESFkO8(((FocusDirection) obj).m3767unboximpl());
    }

    /* JADX INFO: renamed from: invoke-3ESFkO8, reason: not valid java name */
    public final FocusRequester m3791invoke3ESFkO8(int i10) {
        return FocusRequester.Companion.getDefault();
    }
}
