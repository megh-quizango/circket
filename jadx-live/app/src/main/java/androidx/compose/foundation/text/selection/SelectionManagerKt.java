package androidx.compose.foundation.text.selection;

import androidx.annotation.VisibleForTesting;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.unit.IntSize;
import d9.o;
import d9.q;
import e9.d0;
import e9.m0;
import java.util.List;
import kotlin.jvm.internal.s;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SelectionManagerKt {
    private static final Rect invertedInfiniteRect = new Rect(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Handle.values().length];
            try {
                iArr[Handle.SelectionStart.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Handle.SelectionEnd.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Handle.Cursor.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: calculateSelectionMagnifierCenterAndroid-O0kMr_c, reason: not valid java name */
    public static final long m1424calculateSelectionMagnifierCenterAndroidO0kMr_c(SelectionManager selectionManager, long j10) {
        Selection selection = selectionManager.getSelection();
        if (selection == null) {
            return Offset.Companion.m3903getUnspecifiedF1C5BW0();
        }
        Handle draggingHandle = selectionManager.getDraggingHandle();
        int i10 = draggingHandle == null ? -1 : WhenMappings.$EnumSwitchMapping$0[draggingHandle.ordinal()];
        if (i10 == -1) {
            return Offset.Companion.m3903getUnspecifiedF1C5BW0();
        }
        if (i10 == 1) {
            return m1426getMagnifierCenterJVtK1S4(selectionManager, j10, selection.getStart());
        }
        if (i10 == 2) {
            return m1426getMagnifierCenterJVtK1S4(selectionManager, j10, selection.getEnd());
        }
        if (i10 != 3) {
            throw new o();
        }
        throw new IllegalStateException("SelectionContainer does not support cursor");
    }

    /* JADX INFO: renamed from: containsInclusive-Uv8p0NA, reason: not valid java name */
    public static final boolean m1425containsInclusiveUv8p0NA(Rect rect, long j10) {
        float left = rect.getLeft();
        float right = rect.getRight();
        float fM3888getXimpl = Offset.m3888getXimpl(j10);
        if (left > fM3888getXimpl || fM3888getXimpl > right) {
            return false;
        }
        float top = rect.getTop();
        float bottom = rect.getBottom();
        float fM3889getYimpl = Offset.m3889getYimpl(j10);
        return top <= fM3889getYimpl && fM3889getYimpl <= bottom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> List<T> firstAndLast(List<? extends T> list) {
        int size = list.size();
        return (size == 0 || size == 1) ? list : d0.i(m0.B(list), m0.H(list));
    }

    /* JADX INFO: renamed from: getMagnifierCenter-JVtK1S4, reason: not valid java name */
    private static final long m1426getMagnifierCenterJVtK1S4(SelectionManager selectionManager, long j10, Selection.AnchorInfo anchorInfo) {
        float fB;
        Selectable anchorSelectable$foundation_release = selectionManager.getAnchorSelectable$foundation_release(anchorInfo);
        if (anchorSelectable$foundation_release == null) {
            return Offset.Companion.m3903getUnspecifiedF1C5BW0();
        }
        LayoutCoordinates containerLayoutCoordinates = selectionManager.getContainerLayoutCoordinates();
        if (containerLayoutCoordinates == null) {
            return Offset.Companion.m3903getUnspecifiedF1C5BW0();
        }
        LayoutCoordinates layoutCoordinates = anchorSelectable$foundation_release.getLayoutCoordinates();
        if (layoutCoordinates == null) {
            return Offset.Companion.m3903getUnspecifiedF1C5BW0();
        }
        int offset = anchorInfo.getOffset();
        if (offset > anchorSelectable$foundation_release.getLastVisibleOffset()) {
            return Offset.Companion.m3903getUnspecifiedF1C5BW0();
        }
        Offset offsetM1409getCurrentDragPosition_m7T9E = selectionManager.m1409getCurrentDragPosition_m7T9E();
        s.d(offsetM1409getCurrentDragPosition_m7T9E);
        float fM3888getXimpl = Offset.m3888getXimpl(layoutCoordinates.mo5552localPositionOfR5De75A(containerLayoutCoordinates, offsetM1409getCurrentDragPosition_m7T9E.m3898unboximpl()));
        long jMo1371getRangeOfLineContainingjx7JFs = anchorSelectable$foundation_release.mo1371getRangeOfLineContainingjx7JFs(offset);
        if (TextRange.m6300getCollapsedimpl(jMo1371getRangeOfLineContainingjx7JFs)) {
            fB = anchorSelectable$foundation_release.getLineLeft(offset);
        } else {
            float lineLeft = anchorSelectable$foundation_release.getLineLeft(TextRange.m6306getStartimpl(jMo1371getRangeOfLineContainingjx7JFs));
            float lineRight = anchorSelectable$foundation_release.getLineRight(TextRange.m6301getEndimpl(jMo1371getRangeOfLineContainingjx7JFs) - 1);
            fB = h.b(fM3888getXimpl, Math.min(lineLeft, lineRight), Math.max(lineLeft, lineRight));
        }
        if (fB == -1.0f) {
            return Offset.Companion.m3903getUnspecifiedF1C5BW0();
        }
        if (!IntSize.m7008equalsimpl0(j10, IntSize.Companion.m7015getZeroYbymL2g()) && Math.abs(fM3888getXimpl - fB) > IntSize.m7010getWidthimpl(j10) / 2) {
            return Offset.Companion.m3903getUnspecifiedF1C5BW0();
        }
        float centerYForOffset = anchorSelectable$foundation_release.getCenterYForOffset(offset);
        return centerYForOffset == -1.0f ? Offset.Companion.m3903getUnspecifiedF1C5BW0() : containerLayoutCoordinates.mo5552localPositionOfR5De75A(layoutCoordinates, OffsetKt.Offset(fB, centerYForOffset));
    }

    @VisibleForTesting
    public static final Rect getSelectedRegionRect(List<? extends q> list, LayoutCoordinates layoutCoordinates) {
        int i10;
        LayoutCoordinates layoutCoordinates2;
        int[] iArr;
        if (list.isEmpty()) {
            return invertedInfiniteRect;
        }
        Rect rect = invertedInfiniteRect;
        float fComponent1 = rect.component1();
        float fComponent2 = rect.component2();
        float fComponent3 = rect.component3();
        float fComponent4 = rect.component4();
        int size = list.size();
        char c = 0;
        int i11 = 0;
        while (i11 < size) {
            q qVar = list.get(i11);
            Selectable selectable = (Selectable) qVar.f1832j;
            Selection selection = (Selection) qVar.k;
            int offset = selection.getStart().getOffset();
            int offset2 = selection.getEnd().getOffset();
            if (offset == offset2 || (layoutCoordinates2 = selectable.getLayoutCoordinates()) == null) {
                i10 = size;
            } else {
                int iMin = Math.min(offset, offset2);
                int iMax = Math.max(offset, offset2) - 1;
                if (iMin == iMax) {
                    iArr = new int[1];
                    iArr[c] = iMin;
                } else {
                    int[] iArr2 = new int[2];
                    iArr2[c] = iMin;
                    iArr2[1] = iMax;
                    iArr = iArr2;
                }
                Rect rect2 = invertedInfiniteRect;
                float fComponent12 = rect2.component1();
                float fComponent22 = rect2.component2();
                float fComponent32 = rect2.component3();
                float fComponent42 = rect2.component4();
                int length = iArr.length;
                i10 = size;
                int i12 = 0;
                while (i12 < length) {
                    int i13 = i12;
                    Rect boundingBox = selectable.getBoundingBox(iArr[i13]);
                    fComponent12 = Math.min(fComponent12, boundingBox.getLeft());
                    fComponent22 = Math.min(fComponent22, boundingBox.getTop());
                    fComponent32 = Math.max(fComponent32, boundingBox.getRight());
                    fComponent42 = Math.max(fComponent42, boundingBox.getBottom());
                    i12 = i13 + 1;
                }
                long jOffset = OffsetKt.Offset(fComponent12, fComponent22);
                long jOffset2 = OffsetKt.Offset(fComponent32, fComponent42);
                long jMo5552localPositionOfR5De75A = layoutCoordinates.mo5552localPositionOfR5De75A(layoutCoordinates2, jOffset);
                long jMo5552localPositionOfR5De75A2 = layoutCoordinates.mo5552localPositionOfR5De75A(layoutCoordinates2, jOffset2);
                fComponent1 = Math.min(fComponent1, Offset.m3888getXimpl(jMo5552localPositionOfR5De75A));
                fComponent2 = Math.min(fComponent2, Offset.m3889getYimpl(jMo5552localPositionOfR5De75A));
                fComponent3 = Math.max(fComponent3, Offset.m3888getXimpl(jMo5552localPositionOfR5De75A2));
                fComponent4 = Math.max(fComponent4, Offset.m3889getYimpl(jMo5552localPositionOfR5De75A2));
            }
            i11++;
            size = i10;
            c = 0;
        }
        return new Rect(fComponent1, fComponent2, fComponent3, fComponent4);
    }

    public static final Selection merge(Selection selection, Selection selection2) {
        Selection selectionMerge;
        return (selection == null || (selectionMerge = selection.merge(selection2)) == null) ? selection2 : selectionMerge;
    }

    public static final Rect visibleBounds(LayoutCoordinates layoutCoordinates) {
        Rect rectBoundsInWindow = LayoutCoordinatesKt.boundsInWindow(layoutCoordinates);
        return RectKt.m3926Rect0a9Yr6o(layoutCoordinates.mo5560windowToLocalMKHz9U(rectBoundsInWindow.m3923getTopLeftF1C5BW0()), layoutCoordinates.mo5560windowToLocalMKHz9U(rectBoundsInWindow.m3917getBottomRightF1C5BW0()));
    }
}
