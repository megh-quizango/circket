package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ScrollingLogic$performScrollForOverscroll$1 extends t implements c {
    final /* synthetic */ ScrollingLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollingLogic$performScrollForOverscroll$1(ScrollingLogic scrollingLogic) {
        super(1);
        this.this$0 = scrollingLogic;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return Offset.m3877boximpl(m513invokeMKHz9U(((Offset) obj).m3898unboximpl()));
    }

    /* JADX INFO: renamed from: invoke-MK-Hz9U, reason: not valid java name */
    public final long m513invokeMKHz9U(long j10) {
        ScrollScope scrollScope = this.this$0.outerStateScope;
        ScrollingLogic scrollingLogic = this.this$0;
        return scrollingLogic.m501performScroll3eAAhYA(scrollScope, j10, scrollingLogic.latestScrollSource);
    }
}
