package androidx.compose.ui.focus;

import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusInteropUtils;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.media3.extractor.ts.TsExtractor;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class FocusInteropUtils_androidKt {
    public static final Rect calculateBoundingRectRelativeTo(View view, View view2) {
        FocusInteropUtils.Companion companion = FocusInteropUtils.Companion;
        view.getLocationInWindow(companion.getTempCoordinates());
        int i10 = companion.getTempCoordinates()[0];
        int i11 = companion.getTempCoordinates()[1];
        view2.getLocationInWindow(companion.getTempCoordinates());
        float f = i10 - companion.getTempCoordinates()[0];
        float f8 = i11 - companion.getTempCoordinates()[1];
        return new Rect(f, f8, view.getWidth() + f, view.getHeight() + f8);
    }

    public static final boolean requestInteropFocus(View view, Integer num, android.graphics.Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if (viewGroup.isFocusable() && !viewGroup.hasFocus()) {
            return viewGroup.requestFocus(num.intValue(), rect);
        }
        if (view instanceof AndroidComposeView) {
            return ((AndroidComposeView) view).requestFocus(num.intValue(), rect);
        }
        if (rect != null) {
            View viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
            return viewFindNextFocusFromRect != null ? viewFindNextFocusFromRect.requestFocus(num.intValue(), rect) : viewGroup.requestFocus(num.intValue(), rect);
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, viewGroup.hasFocus() ? viewGroup.findFocus() : null, num.intValue());
        return viewFindNextFocus != null ? viewFindNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
    }

    /* JADX INFO: renamed from: toAndroidFocusDirection-3ESFkO8, reason: not valid java name */
    public static final Integer m3776toAndroidFocusDirection3ESFkO8(int i10) {
        FocusDirection.Companion companion = FocusDirection.Companion;
        if (FocusDirection.m3764equalsimpl0(i10, companion.m3775getUpdhqQ8s())) {
            return 33;
        }
        if (FocusDirection.m3764equalsimpl0(i10, companion.m3768getDowndhqQ8s())) {
            return Integer.valueOf(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
        }
        if (FocusDirection.m3764equalsimpl0(i10, companion.m3771getLeftdhqQ8s())) {
            return 17;
        }
        if (FocusDirection.m3764equalsimpl0(i10, companion.m3774getRightdhqQ8s())) {
            return 66;
        }
        if (FocusDirection.m3764equalsimpl0(i10, companion.m3772getNextdhqQ8s())) {
            return 2;
        }
        return FocusDirection.m3764equalsimpl0(i10, companion.m3773getPreviousdhqQ8s()) ? 1 : null;
    }

    public static final FocusDirection toFocusDirection(int i10) {
        if (i10 == 1) {
            return FocusDirection.m3761boximpl(FocusDirection.Companion.m3773getPreviousdhqQ8s());
        }
        if (i10 == 2) {
            return FocusDirection.m3761boximpl(FocusDirection.Companion.m3772getNextdhqQ8s());
        }
        if (i10 == 17) {
            return FocusDirection.m3761boximpl(FocusDirection.Companion.m3771getLeftdhqQ8s());
        }
        if (i10 == 33) {
            return FocusDirection.m3761boximpl(FocusDirection.Companion.m3775getUpdhqQ8s());
        }
        if (i10 == 66) {
            return FocusDirection.m3761boximpl(FocusDirection.Companion.m3774getRightdhqQ8s());
        }
        if (i10 != 130) {
            return null;
        }
        return FocusDirection.m3761boximpl(FocusDirection.Companion.m3768getDowndhqQ8s());
    }

    /* JADX INFO: renamed from: toFocusDirection-ZmokQxo, reason: not valid java name */
    public static final FocusDirection m3777toFocusDirectionZmokQxo(KeyEvent keyEvent) {
        long jM5269getKeyZmokQxo = KeyEvent_androidKt.m5269getKeyZmokQxo(keyEvent);
        Key.Companion companion = Key.Companion;
        if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo, companion.m5121getNavigatePreviousEK5gGoQ())) {
            return FocusDirection.m3761boximpl(FocusDirection.Companion.m3773getPreviousdhqQ8s());
        }
        if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo, companion.m5119getNavigateNextEK5gGoQ())) {
            return FocusDirection.m3761boximpl(FocusDirection.Companion.m3772getNextdhqQ8s());
        }
        if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo, companion.m5197getTabEK5gGoQ())) {
            return FocusDirection.m3761boximpl(KeyEvent_androidKt.m5275isShiftPressedZmokQxo(keyEvent) ? FocusDirection.Companion.m3773getPreviousdhqQ8s() : FocusDirection.Companion.m3772getNextdhqQ8s());
        }
        if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo, companion.m5038getDirectionRightEK5gGoQ())) {
            return FocusDirection.m3761boximpl(FocusDirection.Companion.m3774getRightdhqQ8s());
        }
        if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo, companion.m5037getDirectionLeftEK5gGoQ())) {
            return FocusDirection.m3761boximpl(FocusDirection.Companion.m3771getLeftdhqQ8s());
        }
        if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo, companion.m5039getDirectionUpEK5gGoQ()) || Key.m4961equalsimpl0(jM5269getKeyZmokQxo, companion.m5150getPageUpEK5gGoQ())) {
            return FocusDirection.m3761boximpl(FocusDirection.Companion.m3775getUpdhqQ8s());
        }
        if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo, companion.m5034getDirectionDownEK5gGoQ()) || Key.m4961equalsimpl0(jM5269getKeyZmokQxo, companion.m5149getPageDownEK5gGoQ())) {
            return FocusDirection.m3761boximpl(FocusDirection.Companion.m3768getDowndhqQ8s());
        }
        if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo, companion.m5033getDirectionCenterEK5gGoQ()) || Key.m4961equalsimpl0(jM5269getKeyZmokQxo, companion.m5047getEnterEK5gGoQ()) || Key.m4961equalsimpl0(jM5269getKeyZmokQxo, companion.m5139getNumPadEnterEK5gGoQ())) {
            return FocusDirection.m3761boximpl(FocusDirection.Companion.m3769getEnterdhqQ8s());
        }
        if (Key.m4961equalsimpl0(jM5269getKeyZmokQxo, companion.m4976getBackEK5gGoQ()) || Key.m4961equalsimpl0(jM5269getKeyZmokQxo, companion.m5050getEscapeEK5gGoQ())) {
            return FocusDirection.m3761boximpl(FocusDirection.Companion.m3770getExitdhqQ8s());
        }
        return null;
    }

    public static final LayoutDirection toLayoutDirection(int i10) {
        if (i10 == 0) {
            return LayoutDirection.Ltr;
        }
        if (i10 != 1) {
            return null;
        }
        return LayoutDirection.Rtl;
    }
}
