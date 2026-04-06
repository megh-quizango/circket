package androidx.compose.ui.input.pointer;

import android.os.SystemClock;
import androidx.compose.ui.ComposeUiFlags;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInteropFilter;
import androidx.compose.ui.layout.LayoutCoordinates;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PointerInteropFilter$pointerInputFilter$1 extends PointerInputFilter {
    private PointerEvent lastEventDispatchedToInitialPass;
    private PointerInteropFilter.DispatchToViewState state = PointerInteropFilter.DispatchToViewState.Unknown;
    final /* synthetic */ PointerInteropFilter this$0;

    public PointerInteropFilter$pointerInputFilter$1(PointerInteropFilter pointerInteropFilter) {
        this.this$0 = pointerInteropFilter;
    }

    private final void dispatchToView(PointerEvent pointerEvent, boolean z10) {
        List<PointerInputChange> changes = pointerEvent.getChanges();
        int size = changes.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            if (changes.get(i11).isConsumed()) {
                stopDispatching(pointerEvent);
                return;
            }
        }
        LayoutCoordinates layoutCoordinates$ui_release = getLayoutCoordinates$ui_release();
        if (layoutCoordinates$ui_release == null) {
            throw new IllegalStateException("layoutCoordinates not set");
        }
        PointerInteropUtils_androidKt.m5474toMotionEventScoped4ec7I(pointerEvent, layoutCoordinates$ui_release.mo5554localToRootMKHz9U(Offset.Companion.m3904getZeroF1C5BW0()), new PointerInteropFilter$pointerInputFilter$1$dispatchToView$2(this, this.this$0));
        if (this.state == PointerInteropFilter.DispatchToViewState.Dispatching) {
            if (!ComposeUiFlags.isPointerInteropFilterDispatchingFixEnabled) {
                int size2 = changes.size();
                while (i10 < size2) {
                    changes.get(i10).consume();
                    i10++;
                }
            } else if (z10) {
                int size3 = changes.size();
                while (i10 < size3) {
                    changes.get(i10).consume();
                    i10++;
                }
            }
            InternalPointerEvent internalPointerEvent$ui_release = pointerEvent.getInternalPointerEvent$ui_release();
            if (internalPointerEvent$ui_release != null) {
                internalPointerEvent$ui_release.setSuppressMovementConsumption(!this.this$0.getDisallowIntercept$ui_release());
            }
        }
    }

    private final void reset() {
        this.state = PointerInteropFilter.DispatchToViewState.Unknown;
        this.this$0.setDisallowIntercept$ui_release(false);
        this.lastEventDispatchedToInitialPass = null;
    }

    private final void stopDispatching(PointerEvent pointerEvent) {
        if (this.state == PointerInteropFilter.DispatchToViewState.Dispatching) {
            LayoutCoordinates layoutCoordinates$ui_release = getLayoutCoordinates$ui_release();
            if (layoutCoordinates$ui_release == null) {
                throw new IllegalStateException("layoutCoordinates not set");
            }
            PointerInteropUtils_androidKt.m5473toCancelMotionEventScoped4ec7I(pointerEvent, layoutCoordinates$ui_release.mo5554localToRootMKHz9U(Offset.Companion.m3904getZeroF1C5BW0()), new PointerInteropFilter$pointerInputFilter$1$stopDispatching$1(this.this$0));
        }
        this.state = PointerInteropFilter.DispatchToViewState.NotDispatching;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputFilter
    public boolean getShareWithSiblings() {
        return true;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputFilter
    public void onCancel() {
        if (this.state == PointerInteropFilter.DispatchToViewState.Dispatching) {
            PointerInteropUtils_androidKt.emptyCancelMotionEventScope(SystemClock.uptimeMillis(), new PointerInteropFilter$pointerInputFilter$1$onCancel$1(this.this$0));
            reset();
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputFilter
    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    public void mo5438onPointerEventH0pRuoY(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j10) {
        boolean z10;
        boolean z11;
        boolean z12;
        List<PointerInputChange> changes = pointerEvent.getChanges();
        int size = changes.size();
        for (int i10 = 0; i10 < size; i10++) {
            PointerInputChange pointerInputChange = changes.get(i10);
            if (PointerEventKt.changedToDownIgnoreConsumed(pointerInputChange) || PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange)) {
                z10 = false;
                break;
            }
        }
        z10 = true;
        if (!z10) {
            z11 = false;
            break;
        }
        int size2 = changes.size();
        for (int i11 = 0; i11 < size2; i11++) {
            if (changes.get(i11).isConsumed()) {
                z11 = false;
                break;
            }
        }
        z11 = true;
        if (this.this$0.getDisallowIntercept$ui_release()) {
            z12 = true;
        } else {
            int size3 = changes.size();
            int i12 = 0;
            while (true) {
                if (i12 < size3) {
                    PointerInputChange pointerInputChange2 = changes.get(i12);
                    if (PointerEventKt.changedToDownIgnoreConsumed(pointerInputChange2) || PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange2)) {
                        break;
                    } else {
                        i12++;
                    }
                } else if (!z11 || !ComposeUiFlags.isPointerInteropFilterDispatchingFixEnabled) {
                    z12 = false;
                }
            }
            z12 = true;
        }
        if (this.state != PointerInteropFilter.DispatchToViewState.NotDispatching) {
            if (pointerEventPass == PointerEventPass.Initial && z12) {
                this.lastEventDispatchedToInitialPass = pointerEvent;
                dispatchToView(pointerEvent, !z10 || this.this$0.getDisallowIntercept$ui_release());
            }
            if (pointerEventPass == PointerEventPass.Main && z10 && pointerEvent.equals(this.lastEventDispatchedToInitialPass) && this.this$0.getDisallowIntercept$ui_release() && ComposeUiFlags.isPointerInteropFilterDispatchingFixEnabled) {
                int size4 = changes.size();
                for (int i13 = 0; i13 < size4; i13++) {
                    changes.get(i13).consume();
                }
            }
            if (!ComposeUiFlags.isPointerInteropFilterDispatchingFixEnabled ? !(pointerEventPass != PointerEventPass.Final || z12) : !(pointerEventPass != PointerEventPass.Final || z12 || pointerEvent.equals(this.lastEventDispatchedToInitialPass))) {
                dispatchToView(pointerEvent, true);
            }
        }
        if (pointerEventPass == PointerEventPass.Final) {
            int size5 = changes.size();
            int i14 = 0;
            while (true) {
                if (i14 >= size5) {
                    reset();
                    break;
                } else if (!PointerEventKt.changedToUpIgnoreConsumed(changes.get(i14))) {
                    break;
                } else {
                    i14++;
                }
            }
            if (pointerEvent.equals(this.lastEventDispatchedToInitialPass) && z10 && ComposeUiFlags.isPointerInteropFilterDispatchingFixEnabled) {
                int size6 = changes.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size6) {
                        break;
                    }
                    if (!changes.get(i15).isConsumed()) {
                        i15++;
                    } else if (!this.this$0.getDisallowIntercept$ui_release()) {
                        stopDispatching(pointerEvent);
                        return;
                    }
                }
                int size7 = changes.size();
                for (int i16 = 0; i16 < size7; i16++) {
                    changes.get(i16).consume();
                }
            }
        }
    }
}
