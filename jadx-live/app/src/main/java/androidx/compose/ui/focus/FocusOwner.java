package androidx.compose.ui.focus;

import android.view.KeyEvent;
import androidx.collection.MutableObjectList;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.indirect.IndirectTouchEvent;
import androidx.compose.ui.input.rotary.RotaryScrollEvent;
import kotlin.jvm.internal.t;
import s9.a;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface FocusOwner extends FocusManager {

    /* JADX INFO: renamed from: androidx.compose.ui.focus.FocusOwner$dispatchIndirectTouchEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements a {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0);
        }

        @Override // s9.a
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.focus.FocusOwner$dispatchRotaryEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C06181 extends t implements a {
        public static final C06181 INSTANCE = new C06181();

        public C06181() {
            super(0);
        }

        @Override // s9.a
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    static /* synthetic */ boolean dispatchIndirectTouchEvent$default(FocusOwner focusOwner, IndirectTouchEvent indirectTouchEvent, a aVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dispatchIndirectTouchEvent");
        }
        if ((i10 & 2) != 0) {
            aVar = AnonymousClass1.INSTANCE;
        }
        return focusOwner.dispatchIndirectTouchEvent(indirectTouchEvent, aVar);
    }

    /* JADX INFO: renamed from: dispatchKeyEvent-YhN2O0w$default, reason: not valid java name */
    static /* synthetic */ boolean m3780dispatchKeyEventYhN2O0w$default(FocusOwner focusOwner, KeyEvent keyEvent, a aVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dispatchKeyEvent-YhN2O0w");
        }
        if ((i10 & 2) != 0) {
            aVar = FocusOwner$dispatchKeyEvent$1.INSTANCE;
        }
        return focusOwner.mo3783dispatchKeyEventYhN2O0w(keyEvent, aVar);
    }

    static /* synthetic */ boolean dispatchRotaryEvent$default(FocusOwner focusOwner, RotaryScrollEvent rotaryScrollEvent, a aVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dispatchRotaryEvent");
        }
        if ((i10 & 2) != 0) {
            aVar = C06181.INSTANCE;
        }
        return focusOwner.dispatchRotaryEvent(rotaryScrollEvent, aVar);
    }

    /* JADX INFO: renamed from: clearFocus-I7lrPNg, reason: not valid java name */
    boolean mo3781clearFocusI7lrPNg(boolean z10, boolean z11, boolean z12, int i10);

    void clearOwnerFocus();

    boolean dispatchIndirectTouchEvent(IndirectTouchEvent indirectTouchEvent, a aVar);

    /* JADX INFO: renamed from: dispatchInterceptedSoftKeyboardEvent-ZmokQxo, reason: not valid java name */
    boolean mo3782dispatchInterceptedSoftKeyboardEventZmokQxo(KeyEvent keyEvent);

    /* JADX INFO: renamed from: dispatchKeyEvent-YhN2O0w, reason: not valid java name */
    boolean mo3783dispatchKeyEventYhN2O0w(KeyEvent keyEvent, a aVar);

    boolean dispatchRotaryEvent(RotaryScrollEvent rotaryScrollEvent, a aVar);

    /* JADX INFO: renamed from: focusSearch-ULY8qGw, reason: not valid java name */
    Boolean mo3784focusSearchULY8qGw(int i10, Rect rect, c cVar);

    FocusTargetNode getActiveFocusTargetNode();

    Rect getFocusRect();

    MutableObjectList<FocusListener> getListeners();

    Modifier getModifier();

    FocusState getRootState();

    boolean isFocusCaptured();

    void releaseFocus();

    /* JADX INFO: renamed from: requestOwnerFocus-7o62pno, reason: not valid java name */
    boolean mo3785requestOwnerFocus7o62pno(FocusDirection focusDirection, Rect rect);

    void scheduleInvalidation(FocusEventModifierNode focusEventModifierNode);

    void scheduleInvalidation(FocusTargetNode focusTargetNode);

    void scheduleInvalidationForOwner();

    void setActiveFocusTargetNode(FocusTargetNode focusTargetNode);

    void setFocusCaptured(boolean z10);

    /* JADX INFO: renamed from: takeFocus-aToIllA, reason: not valid java name */
    boolean mo3786takeFocusaToIllA(int i10, Rect rect);
}
