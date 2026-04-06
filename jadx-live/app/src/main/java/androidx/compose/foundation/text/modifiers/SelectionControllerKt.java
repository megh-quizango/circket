package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.selection.MouseSelectionObserver;
import androidx.compose.foundation.text.selection.SelectionAdjustment;
import androidx.compose.foundation.text.selection.SelectionGesturesKt;
import androidx.compose.foundation.text.selection.SelectionRegistrar;
import androidx.compose.foundation.text.selection.SelectionRegistrarKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SelectionControllerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier makeSelectionModifier(final SelectionRegistrar selectionRegistrar, final long j10, final a aVar) {
        TextDragObserver textDragObserver = new TextDragObserver() { // from class: androidx.compose.foundation.text.modifiers.SelectionControllerKt$makeSelectionModifier$longPressDragObserver$1
            private long dragTotalDistance;
            private long lastPosition;

            {
                Offset.Companion companion = Offset.Companion;
                this.lastPosition = companion.m3904getZeroF1C5BW0();
                this.dragTotalDistance = companion.m3904getZeroF1C5BW0();
            }

            public final long getDragTotalDistance() {
                return this.dragTotalDistance;
            }

            public final long getLastPosition() {
                return this.lastPosition;
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public void onCancel() {
                if (SelectionRegistrarKt.hasSelection(selectionRegistrar, j10)) {
                    selectionRegistrar.notifySelectionUpdateEnd();
                }
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: onDown-k-4lQ0M */
            public void mo1084onDownk4lQ0M(long j11) {
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: onDrag-k-4lQ0M */
            public void mo1085onDragk4lQ0M(long j11) {
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) aVar.invoke();
                if (layoutCoordinates != null) {
                    SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                    long j12 = j10;
                    if (layoutCoordinates.isAttached() && SelectionRegistrarKt.hasSelection(selectionRegistrar2, j12)) {
                        long jM3893plusMKHz9U = Offset.m3893plusMKHz9U(this.dragTotalDistance, j11);
                        this.dragTotalDistance = jM3893plusMKHz9U;
                        long jM3893plusMKHz9U2 = Offset.m3893plusMKHz9U(this.lastPosition, jM3893plusMKHz9U);
                        if (selectionRegistrar2.mo1436notifySelectionUpdatenjBpvok(layoutCoordinates, jM3893plusMKHz9U2, this.lastPosition, false, SelectionAdjustment.Companion.getWord(), true)) {
                            this.lastPosition = jM3893plusMKHz9U2;
                            this.dragTotalDistance = Offset.Companion.m3904getZeroF1C5BW0();
                        }
                    }
                }
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* JADX INFO: renamed from: onStart-k-4lQ0M */
            public void mo1086onStartk4lQ0M(long j11) {
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) aVar.invoke();
                if (layoutCoordinates != null) {
                    SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                    if (!layoutCoordinates.isAttached()) {
                        return;
                    }
                    selectionRegistrar2.mo1437notifySelectionUpdateStartubNVwUQ(layoutCoordinates, j11, SelectionAdjustment.Companion.getWord(), true);
                    this.lastPosition = j11;
                }
                if (SelectionRegistrarKt.hasSelection(selectionRegistrar, j10)) {
                    this.dragTotalDistance = Offset.Companion.m3904getZeroF1C5BW0();
                }
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public void onStop() {
                if (SelectionRegistrarKt.hasSelection(selectionRegistrar, j10)) {
                    selectionRegistrar.notifySelectionUpdateEnd();
                }
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public void onUp() {
            }

            public final void setDragTotalDistance(long j11) {
                this.dragTotalDistance = j11;
            }

            public final void setLastPosition(long j11) {
                this.lastPosition = j11;
            }
        };
        return SelectionGesturesKt.selectionGestureInput(Modifier.Companion, new MouseSelectionObserver() { // from class: androidx.compose.foundation.text.modifiers.SelectionControllerKt$makeSelectionModifier$mouseSelectionObserver$1
            private long lastPosition = Offset.Companion.m3904getZeroF1C5BW0();

            public final long getLastPosition() {
                return this.lastPosition;
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            /* JADX INFO: renamed from: onDrag-3MmeM6k */
            public boolean mo1300onDrag3MmeM6k(long j11, SelectionAdjustment selectionAdjustment) {
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) aVar.invoke();
                if (layoutCoordinates == null) {
                    return true;
                }
                SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                long j12 = j10;
                if (!layoutCoordinates.isAttached() || !SelectionRegistrarKt.hasSelection(selectionRegistrar2, j12)) {
                    return false;
                }
                if (!selectionRegistrar2.mo1436notifySelectionUpdatenjBpvok(layoutCoordinates, j11, this.lastPosition, false, selectionAdjustment, false)) {
                    return true;
                }
                this.lastPosition = j11;
                return true;
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            public void onDragDone() {
                selectionRegistrar.notifySelectionUpdateEnd();
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            /* JADX INFO: renamed from: onExtend-k-4lQ0M */
            public boolean mo1301onExtendk4lQ0M(long j11) {
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) aVar.invoke();
                if (layoutCoordinates == null) {
                    return false;
                }
                SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                long j12 = j10;
                if (!layoutCoordinates.isAttached()) {
                    return false;
                }
                if (selectionRegistrar2.mo1436notifySelectionUpdatenjBpvok(layoutCoordinates, j11, this.lastPosition, false, SelectionAdjustment.Companion.getNone(), false)) {
                    this.lastPosition = j11;
                }
                return SelectionRegistrarKt.hasSelection(selectionRegistrar2, j12);
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            /* JADX INFO: renamed from: onExtendDrag-k-4lQ0M */
            public boolean mo1302onExtendDragk4lQ0M(long j11) {
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) aVar.invoke();
                if (layoutCoordinates == null) {
                    return true;
                }
                SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                long j12 = j10;
                if (!layoutCoordinates.isAttached() || !SelectionRegistrarKt.hasSelection(selectionRegistrar2, j12)) {
                    return false;
                }
                if (!selectionRegistrar2.mo1436notifySelectionUpdatenjBpvok(layoutCoordinates, j11, this.lastPosition, false, SelectionAdjustment.Companion.getNone(), false)) {
                    return true;
                }
                this.lastPosition = j11;
                return true;
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            /* JADX INFO: renamed from: onStart-3MmeM6k */
            public boolean mo1303onStart3MmeM6k(long j11, SelectionAdjustment selectionAdjustment) {
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) aVar.invoke();
                if (layoutCoordinates == null) {
                    return false;
                }
                SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                long j12 = j10;
                if (!layoutCoordinates.isAttached()) {
                    return false;
                }
                selectionRegistrar2.mo1437notifySelectionUpdateStartubNVwUQ(layoutCoordinates, j11, selectionAdjustment, false);
                this.lastPosition = j11;
                return SelectionRegistrarKt.hasSelection(selectionRegistrar2, j12);
            }

            public final void setLastPosition(long j11) {
                this.lastPosition = j11;
            }
        }, textDragObserver);
    }
}
