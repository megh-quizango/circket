package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.PathFillType;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class VectorComposeKt$Path$2$3 extends t implements e {
    public static final VectorComposeKt$Path$2$3 INSTANCE = new VectorComposeKt$Path$2$3();

    public VectorComposeKt$Path$2$3() {
        super(2);
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m4873invokepweu1eQ((PathComponent) obj, ((PathFillType) obj2).m4424unboximpl());
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke-pweu1eQ, reason: not valid java name */
    public final void m4873invokepweu1eQ(PathComponent pathComponent, int i10) {
        pathComponent.m4864setPathFillTypeoQ8Xj4U(i10);
    }
}
