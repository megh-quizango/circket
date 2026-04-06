package androidx.compose.foundation.layout;

import androidx.compose.foundation.b;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.media3.extractor.text.ttml.TtmlNode;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PaddingKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.PaddingKt$padding$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements c {
        final /* synthetic */ float $bottom;
        final /* synthetic */ float $end;
        final /* synthetic */ float $start;
        final /* synthetic */ float $top;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(float f, float f8, float f10, float f11) {
            super(1);
            this.$start = f;
            this.$top = f8;
            this.$end = f10;
            this.$bottom = f11;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((InspectorInfo) obj);
            return r0.f1833a;
        }

        public final void invoke(InspectorInfo inspectorInfo) {
            inspectorInfo.setName("padding");
            b.j(this.$end, b.j(this.$top, b.j(this.$start, inspectorInfo.getProperties(), TtmlNode.START, inspectorInfo), "top", inspectorInfo), TtmlNode.END, inspectorInfo).set("bottom", Dp.m6837boximpl(this.$bottom));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.PaddingKt$padding$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass2 extends t implements c {
        final /* synthetic */ float $horizontal;
        final /* synthetic */ float $vertical;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(float f, float f8) {
            super(1);
            this.$horizontal = f;
            this.$vertical = f8;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((InspectorInfo) obj);
            return r0.f1833a;
        }

        public final void invoke(InspectorInfo inspectorInfo) {
            inspectorInfo.setName("padding");
            b.j(this.$horizontal, inspectorInfo.getProperties(), "horizontal", inspectorInfo).set("vertical", Dp.m6837boximpl(this.$vertical));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.PaddingKt$padding$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass3 extends t implements c {
        final /* synthetic */ float $all;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(float f) {
            super(1);
            this.$all = f;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((InspectorInfo) obj);
            return r0.f1833a;
        }

        public final void invoke(InspectorInfo inspectorInfo) {
            inspectorInfo.setName("padding");
            inspectorInfo.setValue(Dp.m6837boximpl(this.$all));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.PaddingKt$padding$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass4 extends t implements c {
        final /* synthetic */ PaddingValues $paddingValues;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(PaddingValues paddingValues) {
            super(1);
            this.$paddingValues = paddingValues;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((InspectorInfo) obj);
            return r0.f1833a;
        }

        public final void invoke(InspectorInfo inspectorInfo) {
            inspectorInfo.setName("padding");
            inspectorInfo.getProperties().set("paddingValues", this.$paddingValues);
        }
    }

    @Stable
    /* JADX INFO: renamed from: PaddingValues-0680j_4, reason: not valid java name */
    public static final PaddingValues m686PaddingValues0680j_4(float f) {
        return new PaddingValuesImpl(f, f, f, f, null);
    }

    @Stable
    /* JADX INFO: renamed from: PaddingValues-YgX7TsA, reason: not valid java name */
    public static final PaddingValues m687PaddingValuesYgX7TsA(float f, float f8) {
        return new PaddingValuesImpl(f, f8, f, f8, null);
    }

    /* JADX INFO: renamed from: PaddingValues-YgX7TsA$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m688PaddingValuesYgX7TsA$default(float f, float f8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = Dp.m6839constructorimpl(0);
        }
        if ((i10 & 2) != 0) {
            f8 = Dp.m6839constructorimpl(0);
        }
        return m687PaddingValuesYgX7TsA(f, f8);
    }

    @Stable
    /* JADX INFO: renamed from: PaddingValues-a9UjIt4, reason: not valid java name */
    public static final PaddingValues m689PaddingValuesa9UjIt4(float f, float f8, float f10, float f11) {
        return new PaddingValuesImpl(f, f8, f10, f11, null);
    }

    /* JADX INFO: renamed from: PaddingValues-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m690PaddingValuesa9UjIt4$default(float f, float f8, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = Dp.m6839constructorimpl(0);
        }
        if ((i10 & 2) != 0) {
            f8 = Dp.m6839constructorimpl(0);
        }
        if ((i10 & 4) != 0) {
            f10 = Dp.m6839constructorimpl(0);
        }
        if ((i10 & 8) != 0) {
            f11 = Dp.m6839constructorimpl(0);
        }
        return m689PaddingValuesa9UjIt4(f, f8, f10, f11);
    }

    @Stable
    /* JADX INFO: renamed from: absolutePadding-qDBjuR0, reason: not valid java name */
    public static final Modifier m691absolutePaddingqDBjuR0(Modifier modifier, float f, float f8, float f10, float f11) {
        return modifier.then(new PaddingElement(f, f8, f10, f11, false, new PaddingKt$absolutePadding$1(f, f8, f10, f11), null));
    }

    /* JADX INFO: renamed from: absolutePadding-qDBjuR0$default, reason: not valid java name */
    public static /* synthetic */ Modifier m692absolutePaddingqDBjuR0$default(Modifier modifier, float f, float f8, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = Dp.m6839constructorimpl(0);
        }
        if ((i10 & 2) != 0) {
            f8 = Dp.m6839constructorimpl(0);
        }
        if ((i10 & 4) != 0) {
            f10 = Dp.m6839constructorimpl(0);
        }
        if ((i10 & 8) != 0) {
            f11 = Dp.m6839constructorimpl(0);
        }
        return m691absolutePaddingqDBjuR0(modifier, f, f8, f10, f11);
    }

    @Stable
    public static final float calculateEndPadding(PaddingValues paddingValues, LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? paddingValues.mo645calculateRightPaddingu2uoSUM(layoutDirection) : paddingValues.mo644calculateLeftPaddingu2uoSUM(layoutDirection);
    }

    @Stable
    public static final float calculateStartPadding(PaddingValues paddingValues, LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? paddingValues.mo644calculateLeftPaddingu2uoSUM(layoutDirection) : paddingValues.mo645calculateRightPaddingu2uoSUM(layoutDirection);
    }

    @Stable
    public static final Modifier padding(Modifier modifier, PaddingValues paddingValues) {
        return modifier.then(new PaddingValuesElement(paddingValues, new AnonymousClass4(paddingValues)));
    }

    @Stable
    /* JADX INFO: renamed from: padding-3ABfNKs, reason: not valid java name */
    public static final Modifier m693padding3ABfNKs(Modifier modifier, float f) {
        return modifier.then(new PaddingElement(f, f, f, f, true, new AnonymousClass3(f), null));
    }

    @Stable
    /* JADX INFO: renamed from: padding-VpY3zN4, reason: not valid java name */
    public static final Modifier m694paddingVpY3zN4(Modifier modifier, float f, float f8) {
        return modifier.then(new PaddingElement(f, f8, f, f8, true, new AnonymousClass2(f, f8), null));
    }

    /* JADX INFO: renamed from: padding-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ Modifier m695paddingVpY3zN4$default(Modifier modifier, float f, float f8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = Dp.m6839constructorimpl(0);
        }
        if ((i10 & 2) != 0) {
            f8 = Dp.m6839constructorimpl(0);
        }
        return m694paddingVpY3zN4(modifier, f, f8);
    }

    @Stable
    /* JADX INFO: renamed from: padding-qDBjuR0, reason: not valid java name */
    public static final Modifier m696paddingqDBjuR0(Modifier modifier, float f, float f8, float f10, float f11) {
        return modifier.then(new PaddingElement(f, f8, f10, f11, true, new AnonymousClass1(f, f8, f10, f11), null));
    }

    /* JADX INFO: renamed from: padding-qDBjuR0$default, reason: not valid java name */
    public static /* synthetic */ Modifier m697paddingqDBjuR0$default(Modifier modifier, float f, float f8, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = Dp.m6839constructorimpl(0);
        }
        if ((i10 & 2) != 0) {
            f8 = Dp.m6839constructorimpl(0);
        }
        if ((i10 & 4) != 0) {
            f10 = Dp.m6839constructorimpl(0);
        }
        if ((i10 & 8) != 0) {
            f11 = Dp.m6839constructorimpl(0);
        }
        return m696paddingqDBjuR0(modifier, f, f8, f10, f11);
    }
}
