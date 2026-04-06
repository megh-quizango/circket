package androidx.compose.ui.semantics;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import java.util.List;
import kotlin.jvm.internal.k;
import s9.a;
import s9.c;
import s9.e;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class SemanticsActions {
    public static final int $stable;
    private static final SemanticsPropertyKey<AccessibilityAction<a>> ClearTextSubstitution;
    private static final SemanticsPropertyKey<AccessibilityAction<a>> Collapse;
    private static final SemanticsPropertyKey<AccessibilityAction<a>> CopyText;
    private static final SemanticsPropertyKey<List<CustomAccessibilityAction>> CustomActions;
    private static final SemanticsPropertyKey<AccessibilityAction<a>> CutText;
    private static final SemanticsPropertyKey<AccessibilityAction<a>> Dismiss;
    private static final SemanticsPropertyKey<AccessibilityAction<a>> Expand;
    private static final SemanticsPropertyKey<AccessibilityAction<c>> GetScrollViewportLength;
    private static final SemanticsPropertyKey<AccessibilityAction<c>> GetTextLayoutResult;
    public static final SemanticsActions INSTANCE = new SemanticsActions();
    private static final SemanticsPropertyKey<AccessibilityAction<c>> InsertTextAtCursor;
    private static final SemanticsPropertyKey<AccessibilityAction<c>> OnAutofillText;
    private static final SemanticsPropertyKey<AccessibilityAction<a>> OnClick;
    private static final SemanticsPropertyKey<AccessibilityAction<a>> OnImeAction;
    private static final SemanticsPropertyKey<AccessibilityAction<a>> OnLongClick;
    private static final SemanticsPropertyKey<AccessibilityAction<a>> PageDown;
    private static final SemanticsPropertyKey<AccessibilityAction<a>> PageLeft;
    private static final SemanticsPropertyKey<AccessibilityAction<a>> PageRight;
    private static final SemanticsPropertyKey<AccessibilityAction<a>> PageUp;
    private static final SemanticsPropertyKey<AccessibilityAction<a>> PasteText;
    private static final SemanticsPropertyKey<AccessibilityAction<a>> PerformImeAction;
    private static final SemanticsPropertyKey<AccessibilityAction<a>> RequestFocus;
    private static final SemanticsPropertyKey<AccessibilityAction<e>> ScrollBy;
    private static final SemanticsPropertyKey<e> ScrollByOffset;
    private static final SemanticsPropertyKey<AccessibilityAction<c>> ScrollToIndex;
    private static final SemanticsPropertyKey<AccessibilityAction<c>> SetProgress;
    private static final SemanticsPropertyKey<AccessibilityAction<f>> SetSelection;
    private static final SemanticsPropertyKey<AccessibilityAction<c>> SetText;
    private static final SemanticsPropertyKey<AccessibilityAction<c>> SetTextSubstitution;
    private static final SemanticsPropertyKey<AccessibilityAction<c>> ShowTextSubstitution;

    static {
        SemanticsPropertiesKt.AnonymousClass1 anonymousClass1 = SemanticsPropertiesKt.AnonymousClass1.INSTANCE;
        GetTextLayoutResult = new SemanticsPropertyKey<>("GetTextLayoutResult", true, anonymousClass1, null, 8, null);
        OnClick = new SemanticsPropertyKey<>("OnClick", true, anonymousClass1, null, 8, null);
        OnLongClick = new SemanticsPropertyKey<>("OnLongClick", true, anonymousClass1, null, 8, null);
        ScrollBy = new SemanticsPropertyKey<>("ScrollBy", true, anonymousClass1, null, 8, null);
        ScrollByOffset = new SemanticsPropertyKey<>("ScrollByOffset", (e) null, 2, (k) null);
        ScrollToIndex = new SemanticsPropertyKey<>("ScrollToIndex", true, anonymousClass1, null, 8, null);
        OnAutofillText = new SemanticsPropertyKey<>("OnAutofillText", true, anonymousClass1, null, 8, null);
        SetProgress = new SemanticsPropertyKey<>("SetProgress", true, anonymousClass1, null, 8, null);
        SetSelection = new SemanticsPropertyKey<>("SetSelection", true, anonymousClass1, null, 8, null);
        SetText = new SemanticsPropertyKey<>("SetText", true, anonymousClass1, null, 8, null);
        SetTextSubstitution = new SemanticsPropertyKey<>("SetTextSubstitution", true, anonymousClass1, null, 8, null);
        ShowTextSubstitution = new SemanticsPropertyKey<>("ShowTextSubstitution", true, anonymousClass1, null, 8, null);
        ClearTextSubstitution = new SemanticsPropertyKey<>("ClearTextSubstitution", true, anonymousClass1, null, 8, null);
        InsertTextAtCursor = new SemanticsPropertyKey<>("InsertTextAtCursor", true, anonymousClass1, null, 8, null);
        OnImeAction = new SemanticsPropertyKey<>("PerformImeAction", true, anonymousClass1, null, 8, null);
        PerformImeAction = new SemanticsPropertyKey<>("PerformImeAction", true, anonymousClass1, null, 8, null);
        CopyText = new SemanticsPropertyKey<>("CopyText", true, anonymousClass1, null, 8, null);
        CutText = new SemanticsPropertyKey<>("CutText", true, anonymousClass1, null, 8, null);
        PasteText = new SemanticsPropertyKey<>("PasteText", true, anonymousClass1, null, 8, null);
        Expand = new SemanticsPropertyKey<>("Expand", true, anonymousClass1, null, 8, null);
        Collapse = new SemanticsPropertyKey<>("Collapse", true, anonymousClass1, null, 8, null);
        Dismiss = new SemanticsPropertyKey<>("Dismiss", true, anonymousClass1, null, 8, null);
        RequestFocus = new SemanticsPropertyKey<>("RequestFocus", true, anonymousClass1, null, 8, null);
        CustomActions = new SemanticsPropertyKey<>("CustomActions", true);
        PageUp = new SemanticsPropertyKey<>("PageUp", true, anonymousClass1, null, 8, null);
        PageLeft = new SemanticsPropertyKey<>("PageLeft", true, anonymousClass1, null, 8, null);
        PageDown = new SemanticsPropertyKey<>("PageDown", true, anonymousClass1, null, 8, null);
        PageRight = new SemanticsPropertyKey<>("PageRight", true, anonymousClass1, null, 8, null);
        GetScrollViewportLength = new SemanticsPropertyKey<>("GetScrollViewportLength", true, anonymousClass1, null, 8, null);
        $stable = 8;
    }

    private SemanticsActions() {
    }

    @d9.e
    public static /* synthetic */ void getPerformImeAction$annotations() {
    }

    public final SemanticsPropertyKey<AccessibilityAction<a>> getClearTextSubstitution() {
        return ClearTextSubstitution;
    }

    public final SemanticsPropertyKey<AccessibilityAction<a>> getCollapse() {
        return Collapse;
    }

    public final SemanticsPropertyKey<AccessibilityAction<a>> getCopyText() {
        return CopyText;
    }

    public final SemanticsPropertyKey<List<CustomAccessibilityAction>> getCustomActions() {
        return CustomActions;
    }

    public final SemanticsPropertyKey<AccessibilityAction<a>> getCutText() {
        return CutText;
    }

    public final SemanticsPropertyKey<AccessibilityAction<a>> getDismiss() {
        return Dismiss;
    }

    public final SemanticsPropertyKey<AccessibilityAction<a>> getExpand() {
        return Expand;
    }

    public final SemanticsPropertyKey<AccessibilityAction<c>> getGetScrollViewportLength() {
        return GetScrollViewportLength;
    }

    public final SemanticsPropertyKey<AccessibilityAction<c>> getGetTextLayoutResult() {
        return GetTextLayoutResult;
    }

    public final SemanticsPropertyKey<AccessibilityAction<c>> getInsertTextAtCursor() {
        return InsertTextAtCursor;
    }

    public final SemanticsPropertyKey<AccessibilityAction<c>> getOnAutofillText() {
        return OnAutofillText;
    }

    public final SemanticsPropertyKey<AccessibilityAction<a>> getOnClick() {
        return OnClick;
    }

    public final SemanticsPropertyKey<AccessibilityAction<a>> getOnImeAction() {
        return OnImeAction;
    }

    public final SemanticsPropertyKey<AccessibilityAction<a>> getOnLongClick() {
        return OnLongClick;
    }

    public final SemanticsPropertyKey<AccessibilityAction<a>> getPageDown() {
        return PageDown;
    }

    public final SemanticsPropertyKey<AccessibilityAction<a>> getPageLeft() {
        return PageLeft;
    }

    public final SemanticsPropertyKey<AccessibilityAction<a>> getPageRight() {
        return PageRight;
    }

    public final SemanticsPropertyKey<AccessibilityAction<a>> getPageUp() {
        return PageUp;
    }

    public final SemanticsPropertyKey<AccessibilityAction<a>> getPasteText() {
        return PasteText;
    }

    public final SemanticsPropertyKey<AccessibilityAction<a>> getPerformImeAction() {
        return PerformImeAction;
    }

    public final SemanticsPropertyKey<AccessibilityAction<a>> getRequestFocus() {
        return RequestFocus;
    }

    public final SemanticsPropertyKey<AccessibilityAction<e>> getScrollBy() {
        return ScrollBy;
    }

    public final SemanticsPropertyKey<e> getScrollByOffset() {
        return ScrollByOffset;
    }

    public final SemanticsPropertyKey<AccessibilityAction<c>> getScrollToIndex() {
        return ScrollToIndex;
    }

    public final SemanticsPropertyKey<AccessibilityAction<c>> getSetProgress() {
        return SetProgress;
    }

    public final SemanticsPropertyKey<AccessibilityAction<f>> getSetSelection() {
        return SetSelection;
    }

    public final SemanticsPropertyKey<AccessibilityAction<c>> getSetText() {
        return SetText;
    }

    public final SemanticsPropertyKey<AccessibilityAction<c>> getSetTextSubstitution() {
        return SetTextSubstitution;
    }

    public final SemanticsPropertyKey<AccessibilityAction<c>> getShowTextSubstitution() {
        return ShowTextSubstitution;
    }
}
