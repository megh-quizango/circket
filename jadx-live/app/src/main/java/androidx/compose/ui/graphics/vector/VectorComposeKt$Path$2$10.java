package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.StrokeCap;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class VectorComposeKt$Path$2$10 extends t implements e {
    public static final VectorComposeKt$Path$2$10 INSTANCE = new VectorComposeKt$Path$2$10();

    public VectorComposeKt$Path$2$10() {
        super(2);
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m4872invokeCSYIeUk((PathComponent) obj, ((StrokeCap) obj2).m4500unboximpl());
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke-CSYIeUk, reason: not valid java name */
    public final void m4872invokeCSYIeUk(PathComponent pathComponent, int i10) {
        pathComponent.m4865setStrokeLineCapBeK7IIE(i10);
    }
}
