package androidx.compose.foundation.layout;

import androidx.compose.foundation.b;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class OffsetKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.OffsetKt$absoluteOffset$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements c {
        final /* synthetic */ float $x;
        final /* synthetic */ float $y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(float f, float f8) {
            super(1);
            this.$x = f;
            this.$y = f8;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((InspectorInfo) obj);
            return r0.f1833a;
        }

        public final void invoke(InspectorInfo inspectorInfo) {
            inspectorInfo.setName("absoluteOffset");
            b.j(this.$x, inspectorInfo.getProperties(), "x", inspectorInfo).set("y", Dp.m6837boximpl(this.$y));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.OffsetKt$absoluteOffset$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass2 extends t implements c {
        final /* synthetic */ c $offset;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(c cVar) {
            super(1);
            this.$offset = cVar;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((InspectorInfo) obj);
            return r0.f1833a;
        }

        public final void invoke(InspectorInfo inspectorInfo) {
            inspectorInfo.setName("absoluteOffset");
            inspectorInfo.getProperties().set(TypedValues.CycleType.S_WAVE_OFFSET, this.$offset);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.OffsetKt$offset$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C03531 extends t implements c {
        final /* synthetic */ float $x;
        final /* synthetic */ float $y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03531(float f, float f8) {
            super(1);
            this.$x = f;
            this.$y = f8;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((InspectorInfo) obj);
            return r0.f1833a;
        }

        public final void invoke(InspectorInfo inspectorInfo) {
            inspectorInfo.setName(TypedValues.CycleType.S_WAVE_OFFSET);
            b.j(this.$x, inspectorInfo.getProperties(), "x", inspectorInfo).set("y", Dp.m6837boximpl(this.$y));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.OffsetKt$offset$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C03542 extends t implements c {
        final /* synthetic */ c $offset;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03542(c cVar) {
            super(1);
            this.$offset = cVar;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((InspectorInfo) obj);
            return r0.f1833a;
        }

        public final void invoke(InspectorInfo inspectorInfo) {
            inspectorInfo.setName(TypedValues.CycleType.S_WAVE_OFFSET);
            inspectorInfo.getProperties().set(TypedValues.CycleType.S_WAVE_OFFSET, this.$offset);
        }
    }

    public static final Modifier absoluteOffset(Modifier modifier, c cVar) {
        return modifier.then(new OffsetPxElement(cVar, false, new AnonymousClass2(cVar)));
    }

    @Stable
    /* JADX INFO: renamed from: absoluteOffset-VpY3zN4, reason: not valid java name */
    public static final Modifier m651absoluteOffsetVpY3zN4(Modifier modifier, float f, float f8) {
        return modifier.then(new OffsetElement(f, f8, false, new AnonymousClass1(f, f8), null));
    }

    /* JADX INFO: renamed from: absoluteOffset-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ Modifier m652absoluteOffsetVpY3zN4$default(Modifier modifier, float f, float f8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = Dp.m6839constructorimpl(0);
        }
        if ((i10 & 2) != 0) {
            f8 = Dp.m6839constructorimpl(0);
        }
        return m651absoluteOffsetVpY3zN4(modifier, f, f8);
    }

    public static final Modifier offset(Modifier modifier, c cVar) {
        return modifier.then(new OffsetPxElement(cVar, true, new C03542(cVar)));
    }

    @Stable
    /* JADX INFO: renamed from: offset-VpY3zN4, reason: not valid java name */
    public static final Modifier m653offsetVpY3zN4(Modifier modifier, float f, float f8) {
        return modifier.then(new OffsetElement(f, f8, true, new C03531(f, f8), null));
    }

    /* JADX INFO: renamed from: offset-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ Modifier m654offsetVpY3zN4$default(Modifier modifier, float f, float f8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = Dp.m6839constructorimpl(0);
        }
        if ((i10 & 2) != 0) {
            f8 = Dp.m6839constructorimpl(0);
        }
        return m653offsetVpY3zN4(modifier, f, f8);
    }
}
