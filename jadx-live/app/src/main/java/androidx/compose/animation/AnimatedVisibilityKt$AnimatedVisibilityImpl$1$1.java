package androidx.compose.animation;

import androidx.compose.animation.core.Transition;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AnimatedVisibilityKt$AnimatedVisibilityImpl$1$1 extends t implements f {
    final /* synthetic */ Transition<T> $transition;
    final /* synthetic */ c $visible;

    /* JADX INFO: renamed from: androidx.compose.animation.AnimatedVisibilityKt$AnimatedVisibilityImpl$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements c {
        final /* synthetic */ Placeable $placeable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Placeable placeable) {
            super(1);
            this.$placeable = placeable;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Placeable.PlacementScope) obj);
            return r0.f1833a;
        }

        public final void invoke(Placeable.PlacementScope placementScope) {
            Placeable.PlacementScope.place$default(placementScope, this.$placeable, 0, 0, 0.0f, 4, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedVisibilityKt$AnimatedVisibilityImpl$1$1(c cVar, Transition<T> transition) {
        super(3);
        this.$visible = cVar;
        this.$transition = transition;
    }

    @Override // s9.f
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m59invoke3p2s80s((MeasureScope) obj, (Measurable) obj2, ((Constraints) obj3).m6798unboximpl());
    }

    /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
    public final MeasureResult m59invoke3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(j10);
        long jIntSize = (!measureScope.isLookingAhead() || ((Boolean) this.$visible.invoke(this.$transition.getTargetState())).booleanValue()) ? IntSizeKt.IntSize(placeableMo5543measureBRTryo0.getWidth(), placeableMo5543measureBRTryo0.getHeight()) : IntSize.Companion.m7015getZeroYbymL2g();
        return MeasureScope.layout$default(measureScope, IntSize.m7010getWidthimpl(jIntSize), IntSize.m7009getHeightimpl(jIntSize), null, new AnonymousClass1(placeableMo5543measureBRTryo0), 4, null);
    }
}
