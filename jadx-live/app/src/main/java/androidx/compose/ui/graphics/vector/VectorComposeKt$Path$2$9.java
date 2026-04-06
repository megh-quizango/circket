package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.StrokeJoin;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class VectorComposeKt$Path$2$9 extends t implements e {
    public static final VectorComposeKt$Path$2$9 INSTANCE = new VectorComposeKt$Path$2$9();

    public VectorComposeKt$Path$2$9() {
        super(2);
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m4874invokekLtJ_vA((PathComponent) obj, ((StrokeJoin) obj2).m4510unboximpl());
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke-kLtJ_vA, reason: not valid java name */
    public final void m4874invokekLtJ_vA(PathComponent pathComponent, int i10) {
        pathComponent.m4866setStrokeLineJoinWw9F2mQ(i10);
    }
}
