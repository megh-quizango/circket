package androidx.compose.ui.viewinterop;

import androidx.compose.ui.node.LayoutNode;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidView_androidKt$AndroidView$2$3 extends t implements e {
    public static final AndroidView_androidKt$AndroidView$2$3 INSTANCE = new AndroidView_androidKt$AndroidView$2$3();

    public AndroidView_androidKt$AndroidView$2$3() {
        super(2);
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((LayoutNode) obj, (c) obj2);
        return r0.f1833a;
    }

    public final void invoke(LayoutNode layoutNode, c cVar) {
        AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(cVar);
    }
}
