package androidx.compose.foundation.layout;

import androidx.annotation.FloatRange;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.WrapContentElement;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SizeKt {
    private static final FillElement FillWholeMaxHeight;
    private static final FillElement FillWholeMaxSize;
    private static final FillElement FillWholeMaxWidth;
    private static final WrapContentElement WrapContentHeightCenter;
    private static final WrapContentElement WrapContentHeightTop;
    private static final WrapContentElement WrapContentSizeCenter;
    private static final WrapContentElement WrapContentSizeTopStart;
    private static final WrapContentElement WrapContentWidthCenter;
    private static final WrapContentElement WrapContentWidthStart;

    static {
        FillElement.Companion companion = FillElement.Companion;
        FillWholeMaxWidth = companion.width(1.0f);
        FillWholeMaxHeight = companion.height(1.0f);
        FillWholeMaxSize = companion.size(1.0f);
        WrapContentElement.Companion companion2 = WrapContentElement.Companion;
        Alignment.Companion companion3 = Alignment.Companion;
        WrapContentWidthCenter = companion2.width(companion3.getCenterHorizontally(), false);
        WrapContentWidthStart = companion2.width(companion3.getStart(), false);
        WrapContentHeightCenter = companion2.height(companion3.getCenterVertically(), false);
        WrapContentHeightTop = companion2.height(companion3.getTop(), false);
        WrapContentSizeCenter = companion2.size(companion3.getCenter(), false);
        WrapContentSizeTopStart = companion2.size(companion3.getTopStart(), false);
    }

    @Stable
    /* JADX INFO: renamed from: defaultMinSize-VpY3zN4, reason: not valid java name */
    public static final Modifier m722defaultMinSizeVpY3zN4(Modifier modifier, float f, float f8) {
        return modifier.then(new UnspecifiedConstraintsElement(f, f8, null));
    }

    /* JADX INFO: renamed from: defaultMinSize-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ Modifier m723defaultMinSizeVpY3zN4$default(Modifier modifier, float f, float f8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        if ((i10 & 2) != 0) {
            f8 = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        return m722defaultMinSizeVpY3zN4(modifier, f, f8);
    }

    @Stable
    public static final Modifier fillMaxHeight(Modifier modifier, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        return modifier.then(f == 1.0f ? FillWholeMaxHeight : FillElement.Companion.height(f));
    }

    public static /* synthetic */ Modifier fillMaxHeight$default(Modifier modifier, float f, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = 1.0f;
        }
        return fillMaxHeight(modifier, f);
    }

    @Stable
    public static final Modifier fillMaxSize(Modifier modifier, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        return modifier.then(f == 1.0f ? FillWholeMaxSize : FillElement.Companion.size(f));
    }

    public static /* synthetic */ Modifier fillMaxSize$default(Modifier modifier, float f, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = 1.0f;
        }
        return fillMaxSize(modifier, f);
    }

    @Stable
    public static final Modifier fillMaxWidth(Modifier modifier, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        return modifier.then(f == 1.0f ? FillWholeMaxWidth : FillElement.Companion.width(f));
    }

    public static /* synthetic */ Modifier fillMaxWidth$default(Modifier modifier, float f, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = 1.0f;
        }
        return fillMaxWidth(modifier, f);
    }

    @Stable
    /* JADX INFO: renamed from: height-3ABfNKs, reason: not valid java name */
    public static final Modifier m724height3ABfNKs(Modifier modifier, float f) {
        return modifier.then(new SizeElement(0.0f, f, 0.0f, f, true, InspectableValueKt.isDebugInspectorInfoEnabled() ? new SizeKt$height3ABfNKs$$inlined$debugInspectorInfo$1(f) : InspectableValueKt.getNoInspectorInfo(), 5, null));
    }

    @Stable
    /* JADX INFO: renamed from: heightIn-VpY3zN4, reason: not valid java name */
    public static final Modifier m725heightInVpY3zN4(Modifier modifier, float f, float f8) {
        return modifier.then(new SizeElement(0.0f, f, 0.0f, f8, true, InspectableValueKt.isDebugInspectorInfoEnabled() ? new SizeKt$heightInVpY3zN4$$inlined$debugInspectorInfo$1(f, f8) : InspectableValueKt.getNoInspectorInfo(), 5, null));
    }

    /* JADX INFO: renamed from: heightIn-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ Modifier m726heightInVpY3zN4$default(Modifier modifier, float f, float f8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        if ((i10 & 2) != 0) {
            f8 = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        return m725heightInVpY3zN4(modifier, f, f8);
    }

    @Stable
    /* JADX INFO: renamed from: requiredHeight-3ABfNKs, reason: not valid java name */
    public static final Modifier m727requiredHeight3ABfNKs(Modifier modifier, float f) {
        return modifier.then(new SizeElement(0.0f, f, 0.0f, f, false, InspectableValueKt.isDebugInspectorInfoEnabled() ? new SizeKt$requiredHeight3ABfNKs$$inlined$debugInspectorInfo$1(f) : InspectableValueKt.getNoInspectorInfo(), 5, null));
    }

    @Stable
    /* JADX INFO: renamed from: requiredHeightIn-VpY3zN4, reason: not valid java name */
    public static final Modifier m728requiredHeightInVpY3zN4(Modifier modifier, float f, float f8) {
        return modifier.then(new SizeElement(0.0f, f, 0.0f, f8, false, InspectableValueKt.isDebugInspectorInfoEnabled() ? new SizeKt$requiredHeightInVpY3zN4$$inlined$debugInspectorInfo$1(f, f8) : InspectableValueKt.getNoInspectorInfo(), 5, null));
    }

    /* JADX INFO: renamed from: requiredHeightIn-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ Modifier m729requiredHeightInVpY3zN4$default(Modifier modifier, float f, float f8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        if ((i10 & 2) != 0) {
            f8 = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        return m728requiredHeightInVpY3zN4(modifier, f, f8);
    }

    @Stable
    /* JADX INFO: renamed from: requiredSize-3ABfNKs, reason: not valid java name */
    public static final Modifier m730requiredSize3ABfNKs(Modifier modifier, float f) {
        return modifier.then(new SizeElement(f, f, f, f, false, InspectableValueKt.isDebugInspectorInfoEnabled() ? new SizeKt$requiredSize3ABfNKs$$inlined$debugInspectorInfo$1(f) : InspectableValueKt.getNoInspectorInfo(), null));
    }

    @Stable
    /* JADX INFO: renamed from: requiredSize-6HolHcs, reason: not valid java name */
    public static final Modifier m731requiredSize6HolHcs(Modifier modifier, long j10) {
        return m732requiredSizeVpY3zN4(modifier, DpSize.m6937getWidthD9Ej5fM(j10), DpSize.m6935getHeightD9Ej5fM(j10));
    }

    @Stable
    /* JADX INFO: renamed from: requiredSize-VpY3zN4, reason: not valid java name */
    public static final Modifier m732requiredSizeVpY3zN4(Modifier modifier, float f, float f8) {
        return modifier.then(new SizeElement(f, f8, f, f8, false, InspectableValueKt.isDebugInspectorInfoEnabled() ? new SizeKt$requiredSizeVpY3zN4$$inlined$debugInspectorInfo$1(f, f8) : InspectableValueKt.getNoInspectorInfo(), null));
    }

    @Stable
    /* JADX INFO: renamed from: requiredSizeIn-qDBjuR0, reason: not valid java name */
    public static final Modifier m733requiredSizeInqDBjuR0(Modifier modifier, float f, float f8, float f10, float f11) {
        return modifier.then(new SizeElement(f, f8, f10, f11, false, InspectableValueKt.isDebugInspectorInfoEnabled() ? new SizeKt$requiredSizeInqDBjuR0$$inlined$debugInspectorInfo$1(f, f8, f10, f11) : InspectableValueKt.getNoInspectorInfo(), null));
    }

    /* JADX INFO: renamed from: requiredSizeIn-qDBjuR0$default, reason: not valid java name */
    public static /* synthetic */ Modifier m734requiredSizeInqDBjuR0$default(Modifier modifier, float f, float f8, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        if ((i10 & 2) != 0) {
            f8 = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        if ((i10 & 4) != 0) {
            f10 = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        if ((i10 & 8) != 0) {
            f11 = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        return m733requiredSizeInqDBjuR0(modifier, f, f8, f10, f11);
    }

    @Stable
    /* JADX INFO: renamed from: requiredWidth-3ABfNKs, reason: not valid java name */
    public static final Modifier m735requiredWidth3ABfNKs(Modifier modifier, float f) {
        return modifier.then(new SizeElement(f, 0.0f, f, 0.0f, false, InspectableValueKt.isDebugInspectorInfoEnabled() ? new SizeKt$requiredWidth3ABfNKs$$inlined$debugInspectorInfo$1(f) : InspectableValueKt.getNoInspectorInfo(), 10, null));
    }

    @Stable
    /* JADX INFO: renamed from: requiredWidthIn-VpY3zN4, reason: not valid java name */
    public static final Modifier m736requiredWidthInVpY3zN4(Modifier modifier, float f, float f8) {
        return modifier.then(new SizeElement(f, 0.0f, f8, 0.0f, false, InspectableValueKt.isDebugInspectorInfoEnabled() ? new SizeKt$requiredWidthInVpY3zN4$$inlined$debugInspectorInfo$1(f, f8) : InspectableValueKt.getNoInspectorInfo(), 10, null));
    }

    /* JADX INFO: renamed from: requiredWidthIn-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ Modifier m737requiredWidthInVpY3zN4$default(Modifier modifier, float f, float f8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        if ((i10 & 2) != 0) {
            f8 = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        return m736requiredWidthInVpY3zN4(modifier, f, f8);
    }

    @Stable
    /* JADX INFO: renamed from: size-3ABfNKs, reason: not valid java name */
    public static final Modifier m738size3ABfNKs(Modifier modifier, float f) {
        return modifier.then(new SizeElement(f, f, f, f, true, InspectableValueKt.isDebugInspectorInfoEnabled() ? new SizeKt$size3ABfNKs$$inlined$debugInspectorInfo$1(f) : InspectableValueKt.getNoInspectorInfo(), null));
    }

    @Stable
    /* JADX INFO: renamed from: size-6HolHcs, reason: not valid java name */
    public static final Modifier m739size6HolHcs(Modifier modifier, long j10) {
        return m740sizeVpY3zN4(modifier, DpSize.m6937getWidthD9Ej5fM(j10), DpSize.m6935getHeightD9Ej5fM(j10));
    }

    @Stable
    /* JADX INFO: renamed from: size-VpY3zN4, reason: not valid java name */
    public static final Modifier m740sizeVpY3zN4(Modifier modifier, float f, float f8) {
        return modifier.then(new SizeElement(f, f8, f, f8, true, InspectableValueKt.isDebugInspectorInfoEnabled() ? new SizeKt$sizeVpY3zN4$$inlined$debugInspectorInfo$1(f, f8) : InspectableValueKt.getNoInspectorInfo(), null));
    }

    @Stable
    /* JADX INFO: renamed from: sizeIn-qDBjuR0, reason: not valid java name */
    public static final Modifier m741sizeInqDBjuR0(Modifier modifier, float f, float f8, float f10, float f11) {
        return modifier.then(new SizeElement(f, f8, f10, f11, true, InspectableValueKt.isDebugInspectorInfoEnabled() ? new SizeKt$sizeInqDBjuR0$$inlined$debugInspectorInfo$1(f, f8, f10, f11) : InspectableValueKt.getNoInspectorInfo(), null));
    }

    /* JADX INFO: renamed from: sizeIn-qDBjuR0$default, reason: not valid java name */
    public static /* synthetic */ Modifier m742sizeInqDBjuR0$default(Modifier modifier, float f, float f8, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        if ((i10 & 2) != 0) {
            f8 = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        if ((i10 & 4) != 0) {
            f10 = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        if ((i10 & 8) != 0) {
            f11 = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        return m741sizeInqDBjuR0(modifier, f, f8, f10, f11);
    }

    @Stable
    /* JADX INFO: renamed from: width-3ABfNKs, reason: not valid java name */
    public static final Modifier m743width3ABfNKs(Modifier modifier, float f) {
        return modifier.then(new SizeElement(f, 0.0f, f, 0.0f, true, InspectableValueKt.isDebugInspectorInfoEnabled() ? new SizeKt$width3ABfNKs$$inlined$debugInspectorInfo$1(f) : InspectableValueKt.getNoInspectorInfo(), 10, null));
    }

    @Stable
    /* JADX INFO: renamed from: widthIn-VpY3zN4, reason: not valid java name */
    public static final Modifier m744widthInVpY3zN4(Modifier modifier, float f, float f8) {
        return modifier.then(new SizeElement(f, 0.0f, f8, 0.0f, true, InspectableValueKt.isDebugInspectorInfoEnabled() ? new SizeKt$widthInVpY3zN4$$inlined$debugInspectorInfo$1(f, f8) : InspectableValueKt.getNoInspectorInfo(), 10, null));
    }

    /* JADX INFO: renamed from: widthIn-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ Modifier m745widthInVpY3zN4$default(Modifier modifier, float f, float f8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        if ((i10 & 2) != 0) {
            f8 = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        return m744widthInVpY3zN4(modifier, f, f8);
    }

    @Stable
    public static final Modifier wrapContentHeight(Modifier modifier, Alignment.Vertical vertical, boolean z10) {
        Alignment.Companion companion = Alignment.Companion;
        return modifier.then((!s.b(vertical, companion.getCenterVertically()) || z10) ? (!s.b(vertical, companion.getTop()) || z10) ? WrapContentElement.Companion.height(vertical, z10) : WrapContentHeightTop : WrapContentHeightCenter);
    }

    public static /* synthetic */ Modifier wrapContentHeight$default(Modifier modifier, Alignment.Vertical vertical, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            vertical = Alignment.Companion.getCenterVertically();
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return wrapContentHeight(modifier, vertical, z10);
    }

    @Stable
    public static final Modifier wrapContentSize(Modifier modifier, Alignment alignment, boolean z10) {
        Alignment.Companion companion = Alignment.Companion;
        return modifier.then((!s.b(alignment, companion.getCenter()) || z10) ? (!s.b(alignment, companion.getTopStart()) || z10) ? WrapContentElement.Companion.size(alignment, z10) : WrapContentSizeTopStart : WrapContentSizeCenter);
    }

    public static /* synthetic */ Modifier wrapContentSize$default(Modifier modifier, Alignment alignment, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            alignment = Alignment.Companion.getCenter();
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return wrapContentSize(modifier, alignment, z10);
    }

    @Stable
    public static final Modifier wrapContentWidth(Modifier modifier, Alignment.Horizontal horizontal, boolean z10) {
        Alignment.Companion companion = Alignment.Companion;
        return modifier.then((!s.b(horizontal, companion.getCenterHorizontally()) || z10) ? (!s.b(horizontal, companion.getStart()) || z10) ? WrapContentElement.Companion.width(horizontal, z10) : WrapContentWidthStart : WrapContentWidthCenter);
    }

    public static /* synthetic */ Modifier wrapContentWidth$default(Modifier modifier, Alignment.Horizontal horizontal, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            horizontal = Alignment.Companion.getCenterHorizontally();
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return wrapContentWidth(modifier, horizontal, z10);
    }
}
