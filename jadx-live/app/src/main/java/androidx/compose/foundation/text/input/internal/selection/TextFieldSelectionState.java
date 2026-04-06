package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.content.TransferableContent;
import androidx.compose.foundation.content.TransferableContent_androidKt;
import androidx.compose.foundation.content.internal.ReceiveContentConfiguration;
import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.TextFieldCursorKt;
import androidx.compose.foundation.text.input.TextFieldCharSequence;
import androidx.compose.foundation.text.input.TextFieldCharSequenceKt;
import androidx.compose.foundation.text.input.internal.IndexTransformationType;
import androidx.compose.foundation.text.input.internal.MathUtilsKt;
import androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity;
import androidx.compose.foundation.text.input.internal.TextLayoutState;
import androidx.compose.foundation.text.input.internal.TextLayoutStateKt;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.input.internal.WedgeAffinity;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.foundation.text.selection.MouseSelectionObserver;
import androidx.compose.foundation.text.selection.SelectionAdjustment;
import androidx.compose.foundation.text.selection.SelectionGesturesKt;
import androidx.compose.foundation.text.selection.SelectionHandlesKt;
import androidx.compose.foundation.text.selection.SelectionLayout;
import androidx.compose.foundation.text.selection.SelectionLayoutKt;
import androidx.compose.foundation.text.selection.SelectionManagerKt;
import androidx.compose.foundation.text.selection.TextSelectionDelegateKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.platform.ClipEntry;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.platform.TextToolbarStatus;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bumptech.glide.d;
import d9.o;
import d9.r0;
import ea.c0;
import ea.d0;
import ea.f0;
import ea.i1;
import ha.k;
import k9.e;
import k9.i;
import k9.j;
import kotlin.jvm.internal.k0;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.a;
import s9.c;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class TextFieldSelectionState {
    public static final int $stable = 8;
    private ClipboardManager clipboardManager;
    private Density density;
    private final MutableState directDragGestureInitiator$delegate;
    private final MutableState draggingHandle$delegate;
    private boolean enabled;
    private HapticFeedback hapticFeedBack;
    private boolean isFocused;
    private final MutableState isInTouchMode$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.TRUE, null, 2, null);
    private boolean isPassword;
    private PressInteraction.Press pressInteraction;
    private int previousRawDragOffset;
    private SelectionLayout previousSelectionLayout;
    private final MutableState rawHandleDragPosition$delegate;
    private boolean readOnly;
    private a receiveContentConfiguration;
    private final MutableState showCursorHandle$delegate;
    private final MutableState startTextLayoutPositionInWindow$delegate;
    private final TransformedTextFieldState textFieldState;
    private final TextLayoutState textLayoutState;
    private TextToolbar textToolbar;
    private final MutableState textToolbarState$delegate;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public enum InputType {
        None,
        Touch,
        Mouse
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public final class TextFieldMouseSelectionObserver implements MouseSelectionObserver {
        private int dragBeginOffsetInText = -1;
        private long dragBeginPosition = Offset.Companion.m3903getUnspecifiedF1C5BW0();
        private final a requestFocus;

        public TextFieldMouseSelectionObserver(a aVar) {
            this.requestFocus = aVar;
        }

        /* JADX INFO: renamed from: updateSelection-r1Wruf4, reason: not valid java name */
        private final long m1299updateSelectionr1Wruf4(long j10, SelectionAdjustment selectionAdjustment, boolean z10) {
            Integer numValueOf = Integer.valueOf(this.dragBeginOffsetInText);
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : TextFieldSelectionState.this.textLayoutState.m1244getOffsetForPosition3MmeM6k(this.dragBeginPosition, false);
            int iM1244getOffsetForPosition3MmeM6k = TextFieldSelectionState.this.textLayoutState.m1244getOffsetForPosition3MmeM6k(j10, false);
            TextFieldSelectionState textFieldSelectionState = TextFieldSelectionState.this;
            long jM1295updateSelectionSsLRf8 = textFieldSelectionState.m1295updateSelectionSsLRf8(textFieldSelectionState.textFieldState.getVisualText(), iIntValue, iM1244getOffsetForPosition3MmeM6k, false, selectionAdjustment, false, z10);
            if (this.dragBeginOffsetInText == -1 && !TextRange.m6300getCollapsedimpl(jM1295updateSelectionSsLRf8)) {
                this.dragBeginOffsetInText = TextRange.m6306getStartimpl(jM1295updateSelectionSsLRf8);
            }
            if (TextRange.m6305getReversedimpl(jM1295updateSelectionSsLRf8)) {
                jM1295updateSelectionSsLRf8 = TextFieldSelectionStateKt.m1322reverse5zctL8(jM1295updateSelectionSsLRf8);
            }
            TextFieldSelectionState.this.textFieldState.m1261selectCharsIn5zctL8(jM1295updateSelectionSsLRf8);
            TextFieldSelectionState.this.updateTextToolbarState(TextToolbarState.Selection);
            return jM1295updateSelectionSsLRf8;
        }

        @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
        /* JADX INFO: renamed from: onDrag-3MmeM6k, reason: not valid java name */
        public boolean mo1300onDrag3MmeM6k(long j10, SelectionAdjustment selectionAdjustment) {
            if (!TextFieldSelectionState.this.enabled || TextFieldSelectionState.this.textFieldState.getVisualText().length() == 0) {
                return false;
            }
            TextFieldSelectionStateKt.logDebug(new TextFieldSelectionState$TextFieldMouseSelectionObserver$onDrag$1(j10));
            m1299updateSelectionr1Wruf4(j10, selectionAdjustment, false);
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
        public void onDragDone() {
            TextFieldSelectionStateKt.logDebug(TextFieldSelectionState$TextFieldMouseSelectionObserver$onDragDone$1.INSTANCE);
            TextFieldSelectionState.this.setDirectDragGestureInitiator(InputType.None);
        }

        @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
        /* JADX INFO: renamed from: onExtend-k-4lQ0M, reason: not valid java name */
        public boolean mo1301onExtendk4lQ0M(long j10) {
            TextFieldSelectionStateKt.logDebug(TextFieldSelectionState$TextFieldMouseSelectionObserver$onExtend$1.INSTANCE);
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
        /* JADX INFO: renamed from: onExtendDrag-k-4lQ0M, reason: not valid java name */
        public boolean mo1302onExtendDragk4lQ0M(long j10) {
            TextFieldSelectionStateKt.logDebug(TextFieldSelectionState$TextFieldMouseSelectionObserver$onExtendDrag$1.INSTANCE);
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
        /* JADX INFO: renamed from: onStart-3MmeM6k, reason: not valid java name */
        public boolean mo1303onStart3MmeM6k(long j10, SelectionAdjustment selectionAdjustment) {
            if (!TextFieldSelectionState.this.enabled || TextFieldSelectionState.this.textFieldState.getVisualText().length() == 0) {
                return false;
            }
            TextFieldSelectionStateKt.logDebug(TextFieldSelectionState$TextFieldMouseSelectionObserver$onStart$1.INSTANCE);
            TextFieldSelectionState.this.setDirectDragGestureInitiator(InputType.Mouse);
            this.requestFocus.invoke();
            TextFieldSelectionState.this.previousRawDragOffset = -1;
            this.dragBeginOffsetInText = -1;
            this.dragBeginPosition = j10;
            this.dragBeginOffsetInText = TextRange.m6306getStartimpl(m1299updateSelectionr1Wruf4(j10, selectionAdjustment, true));
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public final class TextFieldTextDragObserver implements TextDragObserver {
        private Handle actingHandle;
        private int dragBeginOffsetInText = -1;
        private long dragBeginPosition;
        private long dragTotalDistance;
        private final a requestFocus;

        public TextFieldTextDragObserver(a aVar) {
            this.requestFocus = aVar;
            Offset.Companion companion = Offset.Companion;
            this.dragBeginPosition = companion.m3903getUnspecifiedF1C5BW0();
            this.dragTotalDistance = companion.m3904getZeroF1C5BW0();
            this.actingHandle = Handle.SelectionEnd;
        }

        private final void onDragStop() {
            if (OffsetKt.m3907isSpecifiedk4lQ0M(this.dragBeginPosition)) {
                TextFieldSelectionStateKt.logDebug(TextFieldSelectionState$TextFieldTextDragObserver$onDragStop$1.INSTANCE);
                TextFieldSelectionState.this.clearHandleDragging();
                this.dragBeginOffsetInText = -1;
                Offset.Companion companion = Offset.Companion;
                this.dragBeginPosition = companion.m3903getUnspecifiedF1C5BW0();
                this.dragTotalDistance = companion.m3904getZeroF1C5BW0();
                TextFieldSelectionState.this.previousRawDragOffset = -1;
                TextFieldSelectionState.this.setDirectDragGestureInitiator(InputType.None);
                this.requestFocus.invoke();
            }
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        public void onCancel() {
            onDragStop();
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        /* JADX INFO: renamed from: onDown-k-4lQ0M */
        public void mo1084onDownk4lQ0M(long j10) {
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        /* JADX INFO: renamed from: onDrag-k-4lQ0M */
        public void mo1085onDragk4lQ0M(long j10) {
            int iIntValue;
            int iM1244getOffsetForPosition3MmeM6k;
            SelectionAdjustment word;
            Handle handle;
            if (!TextFieldSelectionState.this.enabled || TextFieldSelectionState.this.textFieldState.getVisualText().length() == 0) {
                return;
            }
            long jM3893plusMKHz9U = Offset.m3893plusMKHz9U(this.dragTotalDistance, j10);
            this.dragTotalDistance = jM3893plusMKHz9U;
            long jM3893plusMKHz9U2 = Offset.m3893plusMKHz9U(this.dragBeginPosition, jM3893plusMKHz9U);
            TextFieldSelectionStateKt.logDebug(new TextFieldSelectionState$TextFieldTextDragObserver$onDrag$1(jM3893plusMKHz9U2));
            if (this.dragBeginOffsetInText >= 0 || TextFieldSelectionState.this.textLayoutState.m1245isPositionOnTextk4lQ0M(jM3893plusMKHz9U2)) {
                Integer numValueOf = Integer.valueOf(this.dragBeginOffsetInText);
                if (numValueOf.intValue() < 0) {
                    numValueOf = null;
                }
                iIntValue = numValueOf != null ? numValueOf.intValue() : TextFieldSelectionState.this.textLayoutState.m1244getOffsetForPosition3MmeM6k(this.dragBeginPosition, false);
                iM1244getOffsetForPosition3MmeM6k = TextFieldSelectionState.this.textLayoutState.m1244getOffsetForPosition3MmeM6k(jM3893plusMKHz9U2, false);
                if (this.dragBeginOffsetInText < 0 && iIntValue == iM1244getOffsetForPosition3MmeM6k) {
                    return;
                }
                word = SelectionAdjustment.Companion.getWord();
                TextFieldSelectionState.this.updateTextToolbarState(TextToolbarState.Selection);
            } else {
                iIntValue = TextLayoutState.m1241getOffsetForPosition3MmeM6k$default(TextFieldSelectionState.this.textLayoutState, this.dragBeginPosition, false, 2, null);
                iM1244getOffsetForPosition3MmeM6k = TextLayoutState.m1241getOffsetForPosition3MmeM6k$default(TextFieldSelectionState.this.textLayoutState, jM3893plusMKHz9U2, false, 2, null);
                word = iIntValue == iM1244getOffsetForPosition3MmeM6k ? SelectionAdjustment.Companion.getNone() : SelectionAdjustment.Companion.getWord();
            }
            int i10 = iIntValue;
            int i11 = iM1244getOffsetForPosition3MmeM6k;
            SelectionAdjustment selectionAdjustment = word;
            long jM1135getSelectiond9O1mEE = TextFieldSelectionState.this.textFieldState.getVisualText().m1135getSelectiond9O1mEE();
            TextFieldSelectionState textFieldSelectionState = TextFieldSelectionState.this;
            long jM1296updateSelectionSsLRf8$default = TextFieldSelectionState.m1296updateSelectionSsLRf8$default(textFieldSelectionState, textFieldSelectionState.textFieldState.getVisualText(), i10, i11, false, selectionAdjustment, false, false, 64, null);
            if (this.dragBeginOffsetInText == -1 && !TextRange.m6300getCollapsedimpl(jM1296updateSelectionSsLRf8$default)) {
                this.dragBeginOffsetInText = TextRange.m6306getStartimpl(jM1296updateSelectionSsLRf8$default);
            }
            if (TextRange.m6305getReversedimpl(jM1296updateSelectionSsLRf8$default)) {
                jM1296updateSelectionSsLRf8$default = TextFieldSelectionStateKt.m1322reverse5zctL8(jM1296updateSelectionSsLRf8$default);
            }
            if (!TextRange.m6299equalsimpl0(jM1296updateSelectionSsLRf8$default, jM1135getSelectiond9O1mEE)) {
                if (TextRange.m6306getStartimpl(jM1296updateSelectionSsLRf8$default) != TextRange.m6306getStartimpl(jM1135getSelectiond9O1mEE) && TextRange.m6301getEndimpl(jM1296updateSelectionSsLRf8$default) == TextRange.m6301getEndimpl(jM1135getSelectiond9O1mEE)) {
                    handle = Handle.SelectionStart;
                } else if (TextRange.m6306getStartimpl(jM1296updateSelectionSsLRf8$default) != TextRange.m6306getStartimpl(jM1135getSelectiond9O1mEE) || TextRange.m6301getEndimpl(jM1296updateSelectionSsLRf8$default) == TextRange.m6301getEndimpl(jM1135getSelectiond9O1mEE)) {
                    handle = ((float) (TextRange.m6301getEndimpl(jM1296updateSelectionSsLRf8$default) + TextRange.m6306getStartimpl(jM1296updateSelectionSsLRf8$default))) / 2.0f > ((float) (TextRange.m6301getEndimpl(jM1135getSelectiond9O1mEE) + TextRange.m6306getStartimpl(jM1135getSelectiond9O1mEE))) / 2.0f ? Handle.SelectionEnd : Handle.SelectionStart;
                } else {
                    handle = Handle.SelectionEnd;
                }
                this.actingHandle = handle;
            }
            if (TextRange.m6300getCollapsedimpl(jM1135getSelectiond9O1mEE) || !TextRange.m6300getCollapsedimpl(jM1296updateSelectionSsLRf8$default)) {
                TextFieldSelectionState.this.textFieldState.m1261selectCharsIn5zctL8(jM1296updateSelectionSsLRf8$default);
            }
            TextFieldSelectionState.this.m1298updateHandleDraggingUv8p0NA(this.actingHandle, jM3893plusMKHz9U2);
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        /* JADX INFO: renamed from: onStart-k-4lQ0M */
        public void mo1086onStartk4lQ0M(long j10) {
            if (TextFieldSelectionState.this.enabled) {
                TextFieldSelectionStateKt.logDebug(new TextFieldSelectionState$TextFieldTextDragObserver$onStart$1(j10));
                TextFieldSelectionState.this.m1298updateHandleDraggingUv8p0NA(this.actingHandle, j10);
                TextFieldSelectionState.this.setShowCursorHandle(false);
                TextFieldSelectionState.this.setDirectDragGestureInitiator(InputType.Touch);
                this.dragBeginPosition = j10;
                this.dragTotalDistance = Offset.Companion.m3904getZeroF1C5BW0();
                TextFieldSelectionState.this.previousRawDragOffset = -1;
                if (!TextFieldSelectionState.this.textLayoutState.m1245isPositionOnTextk4lQ0M(j10)) {
                    int iM1241getOffsetForPosition3MmeM6k$default = TextLayoutState.m1241getOffsetForPosition3MmeM6k$default(TextFieldSelectionState.this.textLayoutState, j10, false, 2, null);
                    HapticFeedback hapticFeedback = TextFieldSelectionState.this.hapticFeedBack;
                    if (hapticFeedback != null) {
                        hapticFeedback.mo4897performHapticFeedbackCdsT49E(HapticFeedbackType.Companion.m4914getTextHandleMove5zf0vsI());
                    }
                    TextFieldSelectionState.this.textFieldState.placeCursorBeforeCharAt(iM1241getOffsetForPosition3MmeM6k$default);
                    TextFieldSelectionState.this.setShowCursorHandle(true);
                    TextFieldSelectionState.this.updateTextToolbarState(TextToolbarState.Cursor);
                    return;
                }
                if (TextFieldSelectionState.this.textFieldState.getVisualText().length() == 0) {
                    return;
                }
                int iM1241getOffsetForPosition3MmeM6k$default2 = TextLayoutState.m1241getOffsetForPosition3MmeM6k$default(TextFieldSelectionState.this.textLayoutState, j10, false, 2, null);
                TextFieldSelectionState textFieldSelectionState = TextFieldSelectionState.this;
                long jM1296updateSelectionSsLRf8$default = TextFieldSelectionState.m1296updateSelectionSsLRf8$default(textFieldSelectionState, new TextFieldCharSequence(textFieldSelectionState.textFieldState.getVisualText(), TextRange.Companion.m6311getZerod9O1mEE(), null, null, 12, null), iM1241getOffsetForPosition3MmeM6k$default2, iM1241getOffsetForPosition3MmeM6k$default2, false, SelectionAdjustment.Companion.getWord(), false, false, 96, null);
                TextFieldSelectionState.this.textFieldState.m1261selectCharsIn5zctL8(jM1296updateSelectionSsLRf8$default);
                TextFieldSelectionState.this.updateTextToolbarState(TextToolbarState.Selection);
                this.dragBeginOffsetInText = TextRange.m6306getStartimpl(jM1296updateSelectionSsLRf8$default);
            }
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        public void onStop() {
            onDragStop();
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        public void onUp() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IndexTransformationType.values().length];
            try {
                iArr[IndexTransformationType.Untransformed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IndexTransformationType.Deletion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IndexTransformationType.Insertion.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IndexTransformationType.Replacement.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2", f = "TextFieldSelectionState.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends j implements s9.e {
        final /* synthetic */ PointerInputScope $this_cursorHandleGestures;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$1", f = "TextFieldSelectionState.kt", l = {368}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends j implements s9.e {
            final /* synthetic */ PointerInputScope $this_cursorHandleGestures;
            int label;
            final /* synthetic */ TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, i9.e<? super AnonymousClass1> eVar) {
                super(2, eVar);
                this.this$0 = textFieldSelectionState;
                this.$this_cursorHandleGestures = pointerInputScope;
            }

            @Override // k9.a
            public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                return new AnonymousClass1(this.this$0, this.$this_cursorHandleGestures, eVar);
            }

            @Override // s9.e
            public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
                return ((AnonymousClass1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
            }

            @Override // k9.a
            public final Object invokeSuspend(Object obj) {
                j9.a aVar = j9.a.f2417j;
                int i10 = this.label;
                if (i10 == 0) {
                    d.p0(obj);
                    TextFieldSelectionState textFieldSelectionState = this.this$0;
                    PointerInputScope pointerInputScope = this.$this_cursorHandleGestures;
                    this.label = 1;
                    if (textFieldSelectionState.detectTouchMode(pointerInputScope, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    d.p0(obj);
                }
                return r0.f1833a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$2", f = "TextFieldSelectionState.kt", l = {371}, m = "invokeSuspend")
        public static final class C00592 extends j implements s9.e {
            final /* synthetic */ PointerInputScope $this_cursorHandleGestures;
            int label;
            final /* synthetic */ TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00592(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, i9.e<? super C00592> eVar) {
                super(2, eVar);
                this.this$0 = textFieldSelectionState;
                this.$this_cursorHandleGestures = pointerInputScope;
            }

            @Override // k9.a
            public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                return new C00592(this.this$0, this.$this_cursorHandleGestures, eVar);
            }

            @Override // s9.e
            public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
                return ((C00592) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
            }

            @Override // k9.a
            public final Object invokeSuspend(Object obj) {
                j9.a aVar = j9.a.f2417j;
                int i10 = this.label;
                if (i10 == 0) {
                    d.p0(obj);
                    TextFieldSelectionState textFieldSelectionState = this.this$0;
                    PointerInputScope pointerInputScope = this.$this_cursorHandleGestures;
                    this.label = 1;
                    if (textFieldSelectionState.detectCursorHandleDragGestures(pointerInputScope, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    d.p0(obj);
                }
                return r0.f1833a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$3", f = "TextFieldSelectionState.kt", l = {374}, m = "invokeSuspend")
        public static final class AnonymousClass3 extends j implements s9.e {
            final /* synthetic */ PointerInputScope $this_cursorHandleGestures;
            int label;
            final /* synthetic */ TextFieldSelectionState this$0;

            /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$3$1, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
            public static final class AnonymousClass1 extends t implements c {
                final /* synthetic */ TextFieldSelectionState this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(TextFieldSelectionState textFieldSelectionState) {
                    super(1);
                    this.this$0 = textFieldSelectionState;
                }

                @Override // s9.c
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m1304invokek4lQ0M(((Offset) obj).m3898unboximpl());
                    return r0.f1833a;
                }

                /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
                public final void m1304invokek4lQ0M(long j10) {
                    TextFieldSelectionState textFieldSelectionState = this.this$0;
                    TextToolbarState textToolbarState = textFieldSelectionState.getTextToolbarState();
                    TextToolbarState textToolbarState2 = TextToolbarState.Cursor;
                    if (textToolbarState == textToolbarState2) {
                        textToolbarState2 = TextToolbarState.None;
                    }
                    textFieldSelectionState.setTextToolbarState(textToolbarState2);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(PointerInputScope pointerInputScope, TextFieldSelectionState textFieldSelectionState, i9.e<? super AnonymousClass3> eVar) {
                super(2, eVar);
                this.$this_cursorHandleGestures = pointerInputScope;
                this.this$0 = textFieldSelectionState;
            }

            @Override // k9.a
            public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                return new AnonymousClass3(this.$this_cursorHandleGestures, this.this$0, eVar);
            }

            @Override // s9.e
            public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
                return ((AnonymousClass3) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
            }

            @Override // k9.a
            public final Object invokeSuspend(Object obj) {
                j9.a aVar = j9.a.f2417j;
                int i10 = this.label;
                if (i10 == 0) {
                    d.p0(obj);
                    PointerInputScope pointerInputScope = this.$this_cursorHandleGestures;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0);
                    this.label = 1;
                    if (TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, anonymousClass1, this, 7, null) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    d.p0(obj);
                }
                return r0.f1833a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(PointerInputScope pointerInputScope, i9.e<? super AnonymousClass2> eVar) {
            super(2, eVar);
            this.$this_cursorHandleGestures = pointerInputScope;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            AnonymousClass2 anonymousClass2 = TextFieldSelectionState.this.new AnonymousClass2(this.$this_cursorHandleGestures, eVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super i1> eVar) {
            return ((AnonymousClass2) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.p0(obj);
            c0 c0Var = (c0) this.L$0;
            d0 d0Var = d0.f1934j;
            f0.J(c0Var, null, new AnonymousClass1(TextFieldSelectionState.this, this.$this_cursorHandleGestures, null), 1);
            f0.J(c0Var, null, new C00592(TextFieldSelectionState.this, this.$this_cursorHandleGestures, null), 1);
            return f0.J(c0Var, null, new AnonymousClass3(this.$this_cursorHandleGestures, TextFieldSelectionState.this, null), 1);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", f = "TextFieldSelectionState.kt", l = {614}, m = "detectCursorHandleDragGestures")
    public static final class AnonymousClass1 extends k9.c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(i9.e<? super AnonymousClass1> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TextFieldSelectionState.this.detectCursorHandleDragGestures(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C04262 extends t implements c {
        final /* synthetic */ k0 $cursorDragDelta;
        final /* synthetic */ k0 $cursorDragStart;
        final /* synthetic */ TextFieldSelectionState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04262(k0 k0Var, TextFieldSelectionState textFieldSelectionState, k0 k0Var2) {
            super(1);
            this.$cursorDragStart = k0Var;
            this.this$0 = textFieldSelectionState;
            this.$cursorDragDelta = k0Var2;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m1305invokek4lQ0M(((Offset) obj).m3898unboximpl());
            return r0.f1833a;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m1305invokek4lQ0M(long j10) {
            this.$cursorDragStart.f2478j = SelectionHandlesKt.m1384getAdjustedCoordinatesk4lQ0M(this.this$0.getCursorRect().m3915getBottomCenterF1C5BW0());
            this.$cursorDragDelta.f2478j = Offset.Companion.m3904getZeroF1C5BW0();
            this.this$0.setInTouchMode(true);
            this.this$0.markStartContentVisibleOffset();
            this.this$0.m1298updateHandleDraggingUv8p0NA(Handle.Cursor, this.$cursorDragStart.f2478j);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass3 extends t implements a {
        final /* synthetic */ k0 $cursorDragDelta;
        final /* synthetic */ k0 $cursorDragStart;
        final /* synthetic */ TextFieldSelectionState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(k0 k0Var, k0 k0Var2, TextFieldSelectionState textFieldSelectionState) {
            super(0);
            this.$cursorDragStart = k0Var;
            this.$cursorDragDelta = k0Var2;
            this.this$0 = textFieldSelectionState;
        }

        @Override // s9.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m1306invoke();
            return r0.f1833a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1306invoke() {
            TextFieldSelectionState.detectCursorHandleDragGestures$onDragStop(this.$cursorDragStart, this.$cursorDragDelta, this.this$0);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass4 extends t implements a {
        final /* synthetic */ k0 $cursorDragDelta;
        final /* synthetic */ k0 $cursorDragStart;
        final /* synthetic */ TextFieldSelectionState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(k0 k0Var, k0 k0Var2, TextFieldSelectionState textFieldSelectionState) {
            super(0);
            this.$cursorDragStart = k0Var;
            this.$cursorDragDelta = k0Var2;
            this.this$0 = textFieldSelectionState;
        }

        @Override // s9.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m1307invoke();
            return r0.f1833a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1307invoke() {
            TextFieldSelectionState.detectCursorHandleDragGestures$onDragStop(this.$cursorDragStart, this.$cursorDragDelta, this.this$0);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass5 extends t implements s9.e {
        final /* synthetic */ k0 $cursorDragDelta;
        final /* synthetic */ k0 $cursorDragStart;
        final /* synthetic */ TextFieldSelectionState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(k0 k0Var, TextFieldSelectionState textFieldSelectionState, k0 k0Var2) {
            super(2);
            this.$cursorDragDelta = k0Var;
            this.this$0 = textFieldSelectionState;
            this.$cursorDragStart = k0Var2;
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m1308invokeUv8p0NA((PointerInputChange) obj, ((Offset) obj2).m3898unboximpl());
            return r0.f1833a;
        }

        /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
        public final void m1308invokeUv8p0NA(PointerInputChange pointerInputChange, long j10) {
            k0 k0Var = this.$cursorDragDelta;
            k0Var.f2478j = Offset.m3893plusMKHz9U(k0Var.f2478j, j10);
            this.this$0.m1298updateHandleDraggingUv8p0NA(Handle.Cursor, Offset.m3893plusMKHz9U(this.$cursorDragStart.f2478j, this.$cursorDragDelta.f2478j));
            TextFieldSelectionState textFieldSelectionState = this.this$0;
            if (textFieldSelectionState.m1292placeCursorAtNearestOffsetk4lQ0M(textFieldSelectionState.m1297getHandleDragPositionF1C5BW0())) {
                pointerInputChange.consume();
                HapticFeedback hapticFeedback = this.this$0.hapticFeedBack;
                if (hapticFeedback != null) {
                    hapticFeedback.mo4897performHapticFeedbackCdsT49E(HapticFeedbackType.Companion.m4914getTextHandleMove5zf0vsI());
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", f = "TextFieldSelectionState.kt", l = {980}, m = "detectSelectionHandleDragGestures")
    public static final class C04271 extends k9.c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C04271(i9.e<? super C04271> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TextFieldSelectionState.this.detectSelectionHandleDragGestures(null, false, this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C04282 extends t implements c {
        final /* synthetic */ k0 $dragBeginPosition;
        final /* synthetic */ k0 $dragTotalDistance;
        final /* synthetic */ Handle $handle;
        final /* synthetic */ boolean $isStartHandle;
        final /* synthetic */ TextFieldSelectionState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04282(k0 k0Var, TextFieldSelectionState textFieldSelectionState, boolean z10, Handle handle, k0 k0Var2) {
            super(1);
            this.$dragBeginPosition = k0Var;
            this.this$0 = textFieldSelectionState;
            this.$isStartHandle = z10;
            this.$handle = handle;
            this.$dragTotalDistance = k0Var2;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m1309invokek4lQ0M(((Offset) obj).m3898unboximpl());
            return r0.f1833a;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m1309invokek4lQ0M(long j10) {
            this.$dragBeginPosition.f2478j = SelectionHandlesKt.m1384getAdjustedCoordinatesk4lQ0M(this.this$0.m1288getHandlePositiontuRUvjQ(this.$isStartHandle));
            this.this$0.m1298updateHandleDraggingUv8p0NA(this.$handle, this.$dragBeginPosition.f2478j);
            this.$dragTotalDistance.f2478j = Offset.Companion.m3904getZeroF1C5BW0();
            this.this$0.previousRawDragOffset = -1;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C04293 extends t implements a {
        final /* synthetic */ k0 $dragBeginPosition;
        final /* synthetic */ k0 $dragTotalDistance;
        final /* synthetic */ TextFieldSelectionState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04293(k0 k0Var, TextFieldSelectionState textFieldSelectionState, k0 k0Var2) {
            super(0);
            this.$dragBeginPosition = k0Var;
            this.this$0 = textFieldSelectionState;
            this.$dragTotalDistance = k0Var2;
        }

        @Override // s9.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m1310invoke();
            return r0.f1833a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1310invoke() {
            TextFieldSelectionState.detectSelectionHandleDragGestures$onDragStop$5(this.$dragBeginPosition, this.this$0, this.$dragTotalDistance);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C04304 extends t implements a {
        final /* synthetic */ k0 $dragBeginPosition;
        final /* synthetic */ k0 $dragTotalDistance;
        final /* synthetic */ TextFieldSelectionState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04304(k0 k0Var, TextFieldSelectionState textFieldSelectionState, k0 k0Var2) {
            super(0);
            this.$dragBeginPosition = k0Var;
            this.this$0 = textFieldSelectionState;
            this.$dragTotalDistance = k0Var2;
        }

        @Override // s9.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m1311invoke();
            return r0.f1833a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1311invoke() {
            TextFieldSelectionState.detectSelectionHandleDragGestures$onDragStop$5(this.$dragBeginPosition, this.this$0, this.$dragTotalDistance);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$5, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C04315 extends t implements s9.e {
        final /* synthetic */ k0 $dragBeginPosition;
        final /* synthetic */ k0 $dragTotalDistance;
        final /* synthetic */ Handle $handle;
        final /* synthetic */ boolean $isStartHandle;
        final /* synthetic */ TextFieldSelectionState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04315(k0 k0Var, TextFieldSelectionState textFieldSelectionState, Handle handle, k0 k0Var2, boolean z10) {
            super(2);
            this.$dragTotalDistance = k0Var;
            this.this$0 = textFieldSelectionState;
            this.$handle = handle;
            this.$dragBeginPosition = k0Var2;
            this.$isStartHandle = z10;
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m1312invokeUv8p0NA((PointerInputChange) obj, ((Offset) obj2).m3898unboximpl());
            return r0.f1833a;
        }

        /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
        public final void m1312invokeUv8p0NA(PointerInputChange pointerInputChange, long j10) {
            k0 k0Var = this.$dragTotalDistance;
            k0Var.f2478j = Offset.m3893plusMKHz9U(k0Var.f2478j, j10);
            TextLayoutResult layoutResult = this.this$0.textLayoutState.getLayoutResult();
            if (layoutResult == null) {
                return;
            }
            this.this$0.m1298updateHandleDraggingUv8p0NA(this.$handle, Offset.m3893plusMKHz9U(this.$dragBeginPosition.f2478j, this.$dragTotalDistance.f2478j));
            int iM6276getOffsetForPositionk4lQ0M = this.$isStartHandle ? layoutResult.m6276getOffsetForPositionk4lQ0M(this.this$0.m1297getHandleDragPositionF1C5BW0()) : TextRange.m6306getStartimpl(this.this$0.textFieldState.getVisualText().m1135getSelectiond9O1mEE());
            int iM6301getEndimpl = this.$isStartHandle ? TextRange.m6301getEndimpl(this.this$0.textFieldState.getVisualText().m1135getSelectiond9O1mEE()) : layoutResult.m6276getOffsetForPositionk4lQ0M(this.this$0.m1297getHandleDragPositionF1C5BW0());
            long jM1135getSelectiond9O1mEE = this.this$0.textFieldState.getVisualText().m1135getSelectiond9O1mEE();
            TextFieldSelectionState textFieldSelectionState = this.this$0;
            long jM1296updateSelectionSsLRf8$default = TextFieldSelectionState.m1296updateSelectionSsLRf8$default(textFieldSelectionState, textFieldSelectionState.textFieldState.getVisualText(), iM6276getOffsetForPositionk4lQ0M, iM6301getEndimpl, this.$isStartHandle, SelectionAdjustment.Companion.getCharacterWithWordAccelerate(), false, false, 96, null);
            if (TextRange.m6300getCollapsedimpl(jM1135getSelectiond9O1mEE) || !TextRange.m6300getCollapsedimpl(jM1296updateSelectionSsLRf8$default)) {
                this.this$0.textFieldState.m1261selectCharsIn5zctL8(jM1296updateSelectionSsLRf8$default);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$6, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass6 extends t implements a {
        final /* synthetic */ Handle $handle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(Handle handle) {
            super(0);
            this.$handle = handle;
        }

        @Override // s9.a
        public final String invoke() {
            return "Selection Handle drag cancelled for draggingHandle: " + TextFieldSelectionState.this.getDraggingHandle() + " definedOn: " + this.$handle;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$2", f = "TextFieldSelectionState.kt", l = {491}, m = "invokeSuspend")
    public static final class C04322 extends j implements f {
        final /* synthetic */ MutableInteractionSource $interactionSource;
        /* synthetic */ long J$0;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ TextFieldSelectionState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04322(MutableInteractionSource mutableInteractionSource, TextFieldSelectionState textFieldSelectionState, i9.e<? super C04322> eVar) {
            super(3, eVar);
            this.$interactionSource = mutableInteractionSource;
            this.this$0 = textFieldSelectionState;
        }

        @Override // s9.f
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m1313invoked4ec7I((PressGestureScope) obj, ((Offset) obj2).m3898unboximpl(), (i9.e) obj3);
        }

        /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m1313invoked4ec7I(PressGestureScope pressGestureScope, long j10, i9.e<? super r0> eVar) {
            C04322 c04322 = new C04322(this.$interactionSource, this.this$0, eVar);
            c04322.L$0 = pressGestureScope;
            c04322.J$0 = j10;
            return c04322.invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                PressGestureScope pressGestureScope = (PressGestureScope) this.L$0;
                long j10 = this.J$0;
                MutableInteractionSource mutableInteractionSource = this.$interactionSource;
                if (mutableInteractionSource != null) {
                    TextFieldSelectionState$detectTextFieldTapGestures$2$1$1 textFieldSelectionState$detectTextFieldTapGestures$2$1$1 = new TextFieldSelectionState$detectTextFieldTapGestures$2$1$1(pressGestureScope, this.this$0, j10, mutableInteractionSource, null);
                    this.label = 1;
                    if (d.B(textFieldSelectionState$detectTextFieldTapGestures$2$1$1, this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.p0(obj);
            }
            return r0.f1833a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C04333 extends t implements c {
        final /* synthetic */ a $requestFocus;
        final /* synthetic */ a $showKeyboard;
        final /* synthetic */ TextFieldSelectionState this$0;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class AnonymousClass1 extends t implements a {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            public AnonymousClass1() {
                super(0);
            }

            @Override // s9.a
            public final String invoke() {
                return "onTapTextField";
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04333(a aVar, TextFieldSelectionState textFieldSelectionState, a aVar2) {
            super(1);
            this.$requestFocus = aVar;
            this.this$0 = textFieldSelectionState;
            this.$showKeyboard = aVar2;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m1314invokek4lQ0M(((Offset) obj).m3898unboximpl());
            return r0.f1833a;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m1314invokek4lQ0M(long j10) {
            TextFieldSelectionStateKt.logDebug(AnonymousClass1.INSTANCE);
            this.$requestFocus.invoke();
            if (this.this$0.enabled && this.this$0.isFocused()) {
                if (!this.this$0.readOnly) {
                    this.$showKeyboard.invoke();
                    if (this.this$0.textFieldState.getVisualText().length() > 0) {
                        this.this$0.setShowCursorHandle(true);
                    }
                }
                this.this$0.updateTextToolbarState(TextToolbarState.None);
                long jM1242coercedInVisibleBoundsOfInputTextMKHz9U$foundation_release = this.this$0.textLayoutState.m1242coercedInVisibleBoundsOfInputTextMKHz9U$foundation_release(j10);
                TextFieldSelectionState textFieldSelectionState = this.this$0;
                textFieldSelectionState.m1292placeCursorAtNearestOffsetk4lQ0M(TextLayoutStateKt.m1249fromDecorationToTextLayoutUv8p0NA(textFieldSelectionState.textLayoutState, jM1242coercedInVisibleBoundsOfInputTextMKHz9U$foundation_release));
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTouchMode$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTouchMode$2", f = "TextFieldSelectionState.kt", l = {455}, m = "invokeSuspend")
    public static final class C04342 extends i implements s9.e {
        private /* synthetic */ Object L$0;
        int label;

        public C04342(i9.e<? super C04342> eVar) {
            super(2, eVar);
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            C04342 c04342 = TextFieldSelectionState.this.new C04342(eVar);
            c04342.L$0 = obj;
            return c04342;
        }

        @Override // s9.e
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, i9.e<? super r0> eVar) {
            return ((C04342) create(awaitPointerEventScope, eVar)).invokeSuspend(r0.f1833a);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x002d A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002b -> B:12:0x002e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // k9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                j9.a r0 = j9.a.f2417j
                int r1 = r4.label
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                java.lang.Object r1 = r4.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r1 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r1
                com.bumptech.glide.d.p0(r5)
                goto L2e
            L11:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L19:
                com.bumptech.glide.d.p0(r5)
                java.lang.Object r5 = r4.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r5 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r5
                r1 = r5
            L21:
                androidx.compose.ui.input.pointer.PointerEventPass r5 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                r4.L$0 = r1
                r4.label = r2
                java.lang.Object r5 = r1.awaitPointerEvent(r5, r4)
                if (r5 != r0) goto L2e
                return r0
            L2e:
                androidx.compose.ui.input.pointer.PointerEvent r5 = (androidx.compose.ui.input.pointer.PointerEvent) r5
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r3 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.this
                boolean r5 = androidx.compose.foundation.text.selection.SelectionGesturesKt.isPrecisePointer(r5)
                r5 = r5 ^ r2
                r3.setInTouchMode(r5)
                goto L21
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.C04342.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$menuItem$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C04351 extends t implements a {
        final /* synthetic */ TextToolbarState $desiredState;
        final /* synthetic */ a $operation;
        final /* synthetic */ TextFieldSelectionState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04351(a aVar, TextFieldSelectionState textFieldSelectionState, TextToolbarState textToolbarState) {
            super(0);
            this.$operation = aVar;
            this.this$0 = textFieldSelectionState;
            this.$desiredState = textToolbarState;
        }

        @Override // s9.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m1315invoke();
            return r0.f1833a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1315invoke() {
            this.$operation.invoke();
            this.this$0.updateTextToolbarState(this.$desiredState);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", f = "TextFieldSelectionState.kt", l = {TypedValues.CycleType.TYPE_WAVE_PERIOD}, m = "observeChanges")
    public static final class C04361 extends k9.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04361(i9.e<? super C04361> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TextFieldSelectionState.this.observeChanges(this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$2", f = "TextFieldSelectionState.kt", l = {}, m = "invokeSuspend")
    public static final class C04372 extends j implements s9.e {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$2$1", f = "TextFieldSelectionState.kt", l = {TypedValues.CycleType.TYPE_WAVE_OFFSET}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends j implements s9.e {
            int label;
            final /* synthetic */ TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(TextFieldSelectionState textFieldSelectionState, i9.e<? super AnonymousClass1> eVar) {
                super(2, eVar);
                this.this$0 = textFieldSelectionState;
            }

            @Override // k9.a
            public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                return new AnonymousClass1(this.this$0, eVar);
            }

            @Override // s9.e
            public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
                return ((AnonymousClass1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
            }

            @Override // k9.a
            public final Object invokeSuspend(Object obj) {
                j9.a aVar = j9.a.f2417j;
                int i10 = this.label;
                if (i10 == 0) {
                    d.p0(obj);
                    TextFieldSelectionState textFieldSelectionState = this.this$0;
                    this.label = 1;
                    if (textFieldSelectionState.observeTextChanges(this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    d.p0(obj);
                }
                return r0.f1833a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$2$2", f = "TextFieldSelectionState.kt", l = {TypedValues.CycleType.TYPE_WAVE_PHASE}, m = "invokeSuspend")
        public static final class C00602 extends j implements s9.e {
            int label;
            final /* synthetic */ TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00602(TextFieldSelectionState textFieldSelectionState, i9.e<? super C00602> eVar) {
                super(2, eVar);
                this.this$0 = textFieldSelectionState;
            }

            @Override // k9.a
            public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                return new C00602(this.this$0, eVar);
            }

            @Override // s9.e
            public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
                return ((C00602) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
            }

            @Override // k9.a
            public final Object invokeSuspend(Object obj) {
                j9.a aVar = j9.a.f2417j;
                int i10 = this.label;
                if (i10 == 0) {
                    d.p0(obj);
                    TextFieldSelectionState textFieldSelectionState = this.this$0;
                    this.label = 1;
                    if (textFieldSelectionState.observeTextToolbarVisibility(this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    d.p0(obj);
                }
                return r0.f1833a;
            }
        }

        public C04372(i9.e<? super C04372> eVar) {
            super(2, eVar);
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            C04372 c04372 = TextFieldSelectionState.this.new C04372(eVar);
            c04372.L$0 = obj;
            return c04372;
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super i1> eVar) {
            return ((C04372) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.p0(obj);
            c0 c0Var = (c0) this.L$0;
            f0.J(c0Var, null, new AnonymousClass1(TextFieldSelectionState.this, null), 3);
            return f0.J(c0Var, null, new C00602(TextFieldSelectionState.this, null), 3);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextChanges$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C04382 extends t implements a {
        public C04382() {
            super(0);
        }

        @Override // s9.a
        public final TextFieldCharSequence invoke() {
            return TextFieldSelectionState.this.textFieldState.getVisualText();
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextChanges$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public /* synthetic */ class C04393 extends p implements s9.e {
        public static final C04393 INSTANCE = new C04393();

        public C04393() {
            super(2, TextFieldCharSequence.class, "contentEquals", "contentEquals(Ljava/lang/CharSequence;)Z", 0);
        }

        @Override // s9.e
        public final Boolean invoke(TextFieldCharSequence textFieldCharSequence, CharSequence charSequence) {
            return Boolean.valueOf(textFieldCharSequence.contentEquals(charSequence));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextToolbarVisibility$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C04412 extends t implements a {
        public C04412() {
            super(0);
        }

        @Override // s9.a
        public final Rect invoke() {
            Rect rectIntersect;
            boolean zM6300getCollapsedimpl = TextRange.m6300getCollapsedimpl(TextFieldSelectionState.this.textFieldState.getVisualText().m1135getSelectiond9O1mEE());
            if (((!zM6300getCollapsedimpl || TextFieldSelectionState.this.getTextToolbarState() != TextToolbarState.Cursor) && (zM6300getCollapsedimpl || TextFieldSelectionState.this.getTextToolbarState() != TextToolbarState.Selection)) || TextFieldSelectionState.this.getDraggingHandle() != null || !TextFieldSelectionState.this.isInTouchMode()) {
                return Rect.Companion.getZero();
            }
            LayoutCoordinates textLayoutCoordinates = TextFieldSelectionState.this.getTextLayoutCoordinates();
            Rect rectVisibleBounds = textLayoutCoordinates != null ? SelectionManagerKt.visibleBounds(textLayoutCoordinates) : null;
            if (rectVisibleBounds == null) {
                return Rect.Companion.getZero();
            }
            LayoutCoordinates textLayoutCoordinates2 = TextFieldSelectionState.this.getTextLayoutCoordinates();
            Offset offsetM3877boximpl = textLayoutCoordinates2 != null ? Offset.m3877boximpl(textLayoutCoordinates2.mo5554localToRootMKHz9U(rectVisibleBounds.m3923getTopLeftF1C5BW0())) : null;
            s.d(offsetM3877boximpl);
            Rect rectM3928Recttz77jQw = RectKt.m3928Recttz77jQw(offsetM3877boximpl.m3898unboximpl(), rectVisibleBounds.m3921getSizeNHjbRc());
            Rect contentRect = TextFieldSelectionState.this.getContentRect();
            Rect rect = rectM3928Recttz77jQw.overlaps(contentRect) ? contentRect : null;
            return (rect == null || (rectIntersect = rect.intersect(rectM3928Recttz77jQw)) == null) ? Rect.Companion.getZero() : rectIntersect;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2", f = "TextFieldSelectionState.kt", l = {}, m = "invokeSuspend")
    public static final class C04432 extends j implements s9.e {
        final /* synthetic */ boolean $isStartHandle;
        final /* synthetic */ PointerInputScope $this_selectionHandleGestures;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$1", f = "TextFieldSelectionState.kt", l = {391}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends j implements s9.e {
            final /* synthetic */ PointerInputScope $this_selectionHandleGestures;
            int label;
            final /* synthetic */ TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, i9.e<? super AnonymousClass1> eVar) {
                super(2, eVar);
                this.this$0 = textFieldSelectionState;
                this.$this_selectionHandleGestures = pointerInputScope;
            }

            @Override // k9.a
            public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                return new AnonymousClass1(this.this$0, this.$this_selectionHandleGestures, eVar);
            }

            @Override // s9.e
            public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
                return ((AnonymousClass1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
            }

            @Override // k9.a
            public final Object invokeSuspend(Object obj) {
                j9.a aVar = j9.a.f2417j;
                int i10 = this.label;
                if (i10 == 0) {
                    d.p0(obj);
                    TextFieldSelectionState textFieldSelectionState = this.this$0;
                    PointerInputScope pointerInputScope = this.$this_selectionHandleGestures;
                    this.label = 1;
                    if (textFieldSelectionState.detectTouchMode(pointerInputScope, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    d.p0(obj);
                }
                return r0.f1833a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$2", f = "TextFieldSelectionState.kt", l = {394}, m = "invokeSuspend")
        public static final class C00612 extends j implements s9.e {
            final /* synthetic */ boolean $isStartHandle;
            final /* synthetic */ PointerInputScope $this_selectionHandleGestures;
            int label;
            final /* synthetic */ TextFieldSelectionState this$0;

            /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$2$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
            public static final class C00622 extends t implements a {
                final /* synthetic */ TextFieldSelectionState this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00622(TextFieldSelectionState textFieldSelectionState) {
                    super(0);
                    this.this$0 = textFieldSelectionState;
                }

                @Override // s9.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1316invoke();
                    return r0.f1833a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1316invoke() {
                    this.this$0.clearHandleDragging();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00612(PointerInputScope pointerInputScope, TextFieldSelectionState textFieldSelectionState, boolean z10, i9.e<? super C00612> eVar) {
                super(2, eVar);
                this.$this_selectionHandleGestures = pointerInputScope;
                this.this$0 = textFieldSelectionState;
                this.$isStartHandle = z10;
            }

            @Override // k9.a
            public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                return new C00612(this.$this_selectionHandleGestures, this.this$0, this.$isStartHandle, eVar);
            }

            @Override // s9.e
            public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
                return ((C00612) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
            }

            @Override // k9.a
            public final Object invokeSuspend(Object obj) {
                j9.a aVar = j9.a.f2417j;
                int i10 = this.label;
                if (i10 == 0) {
                    d.p0(obj);
                    PointerInputScope pointerInputScope = this.$this_selectionHandleGestures;
                    final TextFieldSelectionState textFieldSelectionState = this.this$0;
                    final boolean z10 = this.$isStartHandle;
                    TapOnPosition tapOnPosition = new TapOnPosition() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.selectionHandleGestures.2.2.1
                        @Override // androidx.compose.foundation.text.input.internal.selection.TapOnPosition
                        /* JADX INFO: renamed from: onEvent-k-4lQ0M */
                        public final void mo1268onEventk4lQ0M(long j10) {
                            textFieldSelectionState.markStartContentVisibleOffset();
                            TextFieldSelectionState textFieldSelectionState2 = textFieldSelectionState;
                            boolean z11 = z10;
                            textFieldSelectionState2.m1298updateHandleDraggingUv8p0NA(z11 ? Handle.SelectionStart : Handle.SelectionEnd, SelectionHandlesKt.m1384getAdjustedCoordinatesk4lQ0M(textFieldSelectionState2.m1288getHandlePositiontuRUvjQ(z11)));
                        }
                    };
                    C00622 c00622 = new C00622(this.this$0);
                    this.label = 1;
                    if (PressDownGestureKt.detectPressDownGesture(pointerInputScope, tapOnPosition, c00622, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    d.p0(obj);
                }
                return r0.f1833a;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        @e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$3", f = "TextFieldSelectionState.kt", l = {412}, m = "invokeSuspend")
        public static final class AnonymousClass3 extends j implements s9.e {
            final /* synthetic */ boolean $isStartHandle;
            final /* synthetic */ PointerInputScope $this_selectionHandleGestures;
            int label;
            final /* synthetic */ TextFieldSelectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, boolean z10, i9.e<? super AnonymousClass3> eVar) {
                super(2, eVar);
                this.this$0 = textFieldSelectionState;
                this.$this_selectionHandleGestures = pointerInputScope;
                this.$isStartHandle = z10;
            }

            @Override // k9.a
            public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                return new AnonymousClass3(this.this$0, this.$this_selectionHandleGestures, this.$isStartHandle, eVar);
            }

            @Override // s9.e
            public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
                return ((AnonymousClass3) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
            }

            @Override // k9.a
            public final Object invokeSuspend(Object obj) {
                j9.a aVar = j9.a.f2417j;
                int i10 = this.label;
                if (i10 == 0) {
                    d.p0(obj);
                    TextFieldSelectionState textFieldSelectionState = this.this$0;
                    PointerInputScope pointerInputScope = this.$this_selectionHandleGestures;
                    boolean z10 = this.$isStartHandle;
                    this.label = 1;
                    if (textFieldSelectionState.detectSelectionHandleDragGestures(pointerInputScope, z10, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    d.p0(obj);
                }
                return r0.f1833a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04432(PointerInputScope pointerInputScope, boolean z10, i9.e<? super C04432> eVar) {
            super(2, eVar);
            this.$this_selectionHandleGestures = pointerInputScope;
            this.$isStartHandle = z10;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            C04432 c04432 = TextFieldSelectionState.this.new C04432(this.$this_selectionHandleGestures, this.$isStartHandle, eVar);
            c04432.L$0 = obj;
            return c04432;
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super i1> eVar) {
            return ((C04432) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.p0(obj);
            c0 c0Var = (c0) this.L$0;
            d0 d0Var = d0.f1934j;
            f0.J(c0Var, null, new AnonymousClass1(TextFieldSelectionState.this, this.$this_selectionHandleGestures, null), 1);
            f0.J(c0Var, null, new C00612(this.$this_selectionHandleGestures, TextFieldSelectionState.this, this.$isStartHandle, null), 1);
            return f0.J(c0Var, null, new AnonymousClass3(TextFieldSelectionState.this, this.$this_selectionHandleGestures, this.$isStartHandle, null), 1);
        }
    }

    public TextFieldSelectionState(TransformedTextFieldState transformedTextFieldState, TextLayoutState textLayoutState, Density density, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.textFieldState = transformedTextFieldState;
        this.textLayoutState = textLayoutState;
        this.density = density;
        this.enabled = z10;
        this.readOnly = z11;
        this.isFocused = z12;
        this.isPassword = z13;
        Offset.Companion companion = Offset.Companion;
        this.startTextLayoutPositionInWindow$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m3877boximpl(companion.m3903getUnspecifiedF1C5BW0()), null, 2, null);
        this.rawHandleDragPosition$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m3877boximpl(companion.m3903getUnspecifiedF1C5BW0()), null, 2, null);
        this.draggingHandle$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.directDragGestureInitiator$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(InputType.None, null, 2, null);
        this.showCursorHandle$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.textToolbarState$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(TextToolbarState.None, null, 2, null);
        this.previousRawDragOffset = -1;
    }

    public static /* synthetic */ void copy$default(TextFieldSelectionState textFieldSelectionState, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        textFieldSelectionState.copy(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object detectCursorHandleDragGestures(androidx.compose.ui.input.pointer.PointerInputScope r9, i9.e<? super d9.r0> r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r10
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$1 r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$1 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$1
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r6.result
            j9.a r0 = j9.a.f2417j
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L42
            if (r1 != r2) goto L3a
            java.lang.Object r9 = r6.L$2
            kotlin.jvm.internal.k0 r9 = (kotlin.jvm.internal.k0) r9
            java.lang.Object r0 = r6.L$1
            r1 = r0
            kotlin.jvm.internal.k0 r1 = (kotlin.jvm.internal.k0) r1
            java.lang.Object r0 = r6.L$0
            r2 = r0
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r2 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState) r2
            com.bumptech.glide.d.p0(r10)     // Catch: java.lang.Throwable -> L37
            goto L85
        L37:
            r0 = move-exception
            r10 = r0
            goto L91
        L3a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L42:
            com.bumptech.glide.d.p0(r10)
            kotlin.jvm.internal.k0 r10 = new kotlin.jvm.internal.k0
            r10.<init>()
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r3 = r1.m3903getUnspecifiedF1C5BW0()
            r10.f2478j = r3
            kotlin.jvm.internal.k0 r7 = new kotlin.jvm.internal.k0
            r7.<init>()
            long r3 = r1.m3903getUnspecifiedF1C5BW0()
            r7.f2478j = r3
            r1 = r2
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$2 r2 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$2     // Catch: java.lang.Throwable -> L8b
            r2.<init>(r10, r8, r7)     // Catch: java.lang.Throwable -> L8b
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$3 r3 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$3     // Catch: java.lang.Throwable -> L8b
            r3.<init>(r10, r7, r8)     // Catch: java.lang.Throwable -> L8b
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$4 r4 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$4     // Catch: java.lang.Throwable -> L8b
            r4.<init>(r10, r7, r8)     // Catch: java.lang.Throwable -> L8b
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$5 r5 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$5     // Catch: java.lang.Throwable -> L8b
            r5.<init>(r7, r8, r10)     // Catch: java.lang.Throwable -> L8b
            r6.L$0 = r8     // Catch: java.lang.Throwable -> L8b
            r6.L$1 = r10     // Catch: java.lang.Throwable -> L8b
            r6.L$2 = r7     // Catch: java.lang.Throwable -> L8b
            r6.label = r1     // Catch: java.lang.Throwable -> L8b
            r1 = r9
            java.lang.Object r9 = androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L8b
            if (r9 != r0) goto L82
            return r0
        L82:
            r2 = r8
            r1 = r10
            r9 = r7
        L85:
            detectCursorHandleDragGestures$onDragStop(r1, r9, r2)
            d9.r0 r9 = d9.r0.f1833a
            return r9
        L8b:
            r0 = move-exception
            r9 = r0
            r2 = r8
            r1 = r10
            r10 = r9
            r9 = r7
        L91:
            detectCursorHandleDragGestures$onDragStop(r1, r9, r2)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.detectCursorHandleDragGestures(androidx.compose.ui.input.pointer.PointerInputScope, i9.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void detectCursorHandleDragGestures$onDragStop(k0 k0Var, k0 k0Var2, TextFieldSelectionState textFieldSelectionState) {
        if (OffsetKt.m3907isSpecifiedk4lQ0M(k0Var.f2478j)) {
            Offset.Companion companion = Offset.Companion;
            k0Var.f2478j = companion.m3903getUnspecifiedF1C5BW0();
            k0Var2.f2478j = companion.m3903getUnspecifiedF1C5BW0();
            textFieldSelectionState.clearHandleDragging();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object detectSelectionHandleDragGestures(androidx.compose.ui.input.pointer.PointerInputScope r15, boolean r16, i9.e<? super d9.r0> r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.detectSelectionHandleDragGestures(androidx.compose.ui.input.pointer.PointerInputScope, boolean, i9.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void detectSelectionHandleDragGestures$onDragStop$5(k0 k0Var, TextFieldSelectionState textFieldSelectionState, k0 k0Var2) {
        if (OffsetKt.m3907isSpecifiedk4lQ0M(k0Var.f2478j)) {
            textFieldSelectionState.clearHandleDragging();
            Offset.Companion companion = Offset.Companion;
            k0Var.f2478j = companion.m3903getUnspecifiedF1C5BW0();
            k0Var2.f2478j = companion.m3904getZeroF1C5BW0();
            textFieldSelectionState.previousRawDragOffset = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rect getContentRect() {
        float fM3889getYimpl;
        Rect cursorRect;
        Rect cursorRect2;
        TextFieldCharSequence visualText = this.textFieldState.getVisualText();
        if (TextRange.m6300getCollapsedimpl(visualText.m1135getSelectiond9O1mEE())) {
            Rect cursorRect3 = getCursorRect();
            LayoutCoordinates textLayoutCoordinates = getTextLayoutCoordinates();
            return RectKt.m3928Recttz77jQw(textLayoutCoordinates != null ? textLayoutCoordinates.mo5554localToRootMKHz9U(cursorRect3.m3923getTopLeftF1C5BW0()) : Offset.Companion.m3904getZeroF1C5BW0(), cursorRect3.m3921getSizeNHjbRc());
        }
        LayoutCoordinates textLayoutCoordinates2 = getTextLayoutCoordinates();
        long jMo5554localToRootMKHz9U = textLayoutCoordinates2 != null ? textLayoutCoordinates2.mo5554localToRootMKHz9U(m1288getHandlePositiontuRUvjQ(true)) : Offset.Companion.m3904getZeroF1C5BW0();
        LayoutCoordinates textLayoutCoordinates3 = getTextLayoutCoordinates();
        long jMo5554localToRootMKHz9U2 = textLayoutCoordinates3 != null ? textLayoutCoordinates3.mo5554localToRootMKHz9U(m1288getHandlePositiontuRUvjQ(false)) : Offset.Companion.m3904getZeroF1C5BW0();
        LayoutCoordinates textLayoutCoordinates4 = getTextLayoutCoordinates();
        float fM3889getYimpl2 = 0.0f;
        if (textLayoutCoordinates4 != null) {
            TextLayoutResult layoutResult = this.textLayoutState.getLayoutResult();
            fM3889getYimpl = Offset.m3889getYimpl(textLayoutCoordinates4.mo5554localToRootMKHz9U(OffsetKt.Offset(0.0f, (layoutResult == null || (cursorRect2 = layoutResult.getCursorRect(TextRange.m6306getStartimpl(visualText.m1135getSelectiond9O1mEE()))) == null) ? 0.0f : cursorRect2.getTop())));
        } else {
            fM3889getYimpl = 0.0f;
        }
        LayoutCoordinates textLayoutCoordinates5 = getTextLayoutCoordinates();
        if (textLayoutCoordinates5 != null) {
            TextLayoutResult layoutResult2 = this.textLayoutState.getLayoutResult();
            fM3889getYimpl2 = Offset.m3889getYimpl(textLayoutCoordinates5.mo5554localToRootMKHz9U(OffsetKt.Offset(0.0f, (layoutResult2 == null || (cursorRect = layoutResult2.getCursorRect(TextRange.m6301getEndimpl(visualText.m1135getSelectiond9O1mEE()))) == null) ? 0.0f : cursorRect.getTop())));
        }
        return new Rect(Math.min(Offset.m3888getXimpl(jMo5554localToRootMKHz9U), Offset.m3888getXimpl(jMo5554localToRootMKHz9U2)), Math.min(fM3889getYimpl, fM3889getYimpl2), Math.max(Offset.m3888getXimpl(jMo5554localToRootMKHz9U), Offset.m3888getXimpl(jMo5554localToRootMKHz9U2)), Math.max(Offset.m3889getYimpl(jMo5554localToRootMKHz9U), Offset.m3889getYimpl(jMo5554localToRootMKHz9U2)));
    }

    /* JADX INFO: renamed from: getCurrentTextLayoutPositionInWindow-F1C5BW0, reason: not valid java name */
    private final long m1287getCurrentTextLayoutPositionInWindowF1C5BW0() {
        LayoutCoordinates textLayoutCoordinates = getTextLayoutCoordinates();
        return textLayoutCoordinates != null ? LayoutCoordinatesKt.positionInWindow(textLayoutCoordinates) : Offset.Companion.m3903getUnspecifiedF1C5BW0();
    }

    private final boolean getEditable() {
        return this.enabled && !this.readOnly;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getHandlePosition-tuRUvjQ, reason: not valid java name */
    public final long m1288getHandlePositiontuRUvjQ(boolean z10) {
        TextLayoutResult layoutResult = this.textLayoutState.getLayoutResult();
        if (layoutResult == null) {
            return Offset.Companion.m3904getZeroF1C5BW0();
        }
        long jM1135getSelectiond9O1mEE = this.textFieldState.getVisualText().m1135getSelectiond9O1mEE();
        return TextSelectionDelegateKt.getSelectionHandleCoordinates(layoutResult, z10 ? TextRange.m6306getStartimpl(jM1135getSelectiond9O1mEE) : TextRange.m6301getEndimpl(jM1135getSelectiond9O1mEE), z10, TextRange.m6305getReversedimpl(jM1135getSelectiond9O1mEE));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getRawHandleDragPosition-F1C5BW0, reason: not valid java name */
    private final long m1289getRawHandleDragPositionF1C5BW0() {
        return ((Offset) this.rawHandleDragPosition$delegate.getValue()).m3898unboximpl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getShowCursorHandle() {
        return ((Boolean) this.showCursorHandle$delegate.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getStartTextLayoutPositionInWindow-F1C5BW0, reason: not valid java name */
    private final long m1290getStartTextLayoutPositionInWindowF1C5BW0() {
        return ((Offset) this.startTextLayoutPositionInWindow$delegate.getValue()).m3898unboximpl();
    }

    /* JADX INFO: renamed from: getTextFieldSelection-qeG_v_k, reason: not valid java name */
    private final long m1291getTextFieldSelectionqeG_v_k(int i10, int i11, TextRange textRange, boolean z10, SelectionAdjustment selectionAdjustment) {
        TextLayoutResult layoutResult = this.textLayoutState.getLayoutResult();
        if (layoutResult == null) {
            return TextRange.Companion.m6311getZerod9O1mEE();
        }
        if (textRange == null && s.b(selectionAdjustment, SelectionAdjustment.Companion.getCharacter())) {
            return TextRangeKt.TextRange(i10, i11);
        }
        SelectionLayout selectionLayoutM1387getTextFieldSelectionLayoutRcvTLA = SelectionLayoutKt.m1387getTextFieldSelectionLayoutRcvTLA(layoutResult, i10, i11, this.previousRawDragOffset, textRange != null ? textRange.m6310unboximpl() : TextRange.Companion.m6311getZerod9O1mEE(), textRange == null, z10);
        if (textRange != null && !selectionLayoutM1387getTextFieldSelectionLayoutRcvTLA.shouldRecomputeSelection(this.previousSelectionLayout)) {
            return textRange.m6310unboximpl();
        }
        long jM1376toTextRanged9O1mEE = selectionAdjustment.adjust(selectionLayoutM1387getTextFieldSelectionLayoutRcvTLA).m1376toTextRanged9O1mEE();
        this.previousSelectionLayout = selectionLayoutM1387getTextFieldSelectionLayoutRcvTLA;
        this.previousRawDragOffset = z10 ? i10 : i11;
        return jM1376toTextRanged9O1mEE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LayoutCoordinates getTextLayoutCoordinates() {
        LayoutCoordinates textLayoutNodeCoordinates = this.textLayoutState.getTextLayoutNodeCoordinates();
        if (textLayoutNodeCoordinates == null || !textLayoutNodeCoordinates.isAttached()) {
            return null;
        }
        return textLayoutNodeCoordinates;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final TextToolbarState getTextToolbarState() {
        return (TextToolbarState) this.textToolbarState$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideTextToolbar() {
        TextToolbar textToolbar;
        TextToolbar textToolbar2 = this.textToolbar;
        if ((textToolbar2 != null ? textToolbar2.getStatus() : null) != TextToolbarStatus.Shown || (textToolbar = this.textToolbar) == null) {
            return;
        }
        textToolbar.hide();
    }

    private final boolean isCursorHandleInVisibleBounds() {
        Rect rectVisibleBounds;
        Snapshot.Companion companion = Snapshot.Companion;
        Snapshot currentThreadSnapshot = companion.getCurrentThreadSnapshot();
        c readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot snapshotMakeCurrentNonObservable = companion.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            long jM3915getBottomCenterF1C5BW0 = getCursorRect().m3915getBottomCenterF1C5BW0();
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            LayoutCoordinates textLayoutCoordinates = getTextLayoutCoordinates();
            if (textLayoutCoordinates == null || (rectVisibleBounds = SelectionManagerKt.visibleBounds(textLayoutCoordinates)) == null) {
                return false;
            }
            return SelectionManagerKt.m1425containsInclusiveUv8p0NA(rectVisibleBounds, jM3915getBottomCenterF1C5BW0);
        } catch (Throwable th) {
            companion.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void markStartContentVisibleOffset() {
        m1294setStartTextLayoutPositionInWindowk4lQ0M(m1287getCurrentTextLayoutPositionInWindowF1C5BW0());
    }

    private final a menuItem(boolean z10, TextToolbarState textToolbarState, a aVar) {
        if (z10) {
            return new C04351(aVar, this, textToolbarState);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object observeTextChanges(i9.e<? super d9.r0> r6) {
        /*
            r5 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextChanges$2 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextChanges$2
            r0.<init>()
            ha.j r0 = androidx.compose.runtime.SnapshotStateKt.snapshotFlow(r0)
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextChanges$3 r1 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.C04393.INSTANCE
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Boolean>"
            kotlin.jvm.internal.s.e(r1, r2)
            r2 = 2
            kotlin.jvm.internal.p0.d(r2, r1)
            boolean r2 = r0 instanceof ha.i
            androidx.compose.ui.text.f r3 = ha.m.f2263a
            if (r2 == 0) goto L26
            r2 = r0
            ha.i r2 = (ha.i) r2
            s9.c r4 = r2.k
            if (r4 != r3) goto L26
            s9.e r4 = r2.l
            if (r4 != r1) goto L26
            goto L2b
        L26:
            ha.i r2 = new ha.i
            r2.<init>(r0, r3, r1)
        L2b:
            ha.x r0 = ha.m.g(r2)
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextChanges$4 r1 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextChanges$4
            r1.<init>()
            java.lang.Object r6 = r0.collect(r1, r6)
            j9.a r0 = j9.a.f2417j
            if (r6 != r0) goto L3d
            return r6
        L3d:
            d9.r0 r6 = d9.r0.f1833a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.observeTextChanges(i9.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object observeTextToolbarVisibility(i9.e<? super r0> eVar) {
        Object objCollect = SnapshotStateKt.snapshotFlow(new C04412()).collect(new k() { // from class: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.observeTextToolbarVisibility.3
            @Override // ha.k
            public /* bridge */ /* synthetic */ Object emit(Object obj, i9.e eVar2) {
                return emit((Rect) obj, (i9.e<? super r0>) eVar2);
            }

            public final Object emit(Rect rect, i9.e<? super r0> eVar2) {
                if (s.b(rect, Rect.Companion.getZero())) {
                    TextFieldSelectionState.this.hideTextToolbar();
                } else {
                    TextFieldSelectionState.this.showTextToolbar(rect);
                }
                return r0.f1833a;
            }
        }, eVar);
        return objCollect == j9.a.f2417j ? objCollect : r0.f1833a;
    }

    private final void pasteAsPlainText() {
        AnnotatedString text;
        String text2;
        ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager == null || (text = clipboardManager.getText()) == null || (text2 = text.getText()) == null) {
            return;
        }
        TransformedTextFieldState.replaceSelectedText$default(this.textFieldState, text2, false, TextFieldEditUndoBehavior.NeverMerge, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: placeCursorAtNearestOffset-k-4lQ0M, reason: not valid java name */
    public final boolean m1292placeCursorAtNearestOffsetk4lQ0M(long j10) {
        int iM6276getOffsetForPositionk4lQ0M;
        int iM6306getStartimpl;
        TextLayoutResult layoutResult = this.textLayoutState.getLayoutResult();
        if (layoutResult == null || (iM6276getOffsetForPositionk4lQ0M = layoutResult.m6276getOffsetForPositionk4lQ0M(j10)) == -1) {
            return false;
        }
        TransformedTextFieldState transformedTextFieldState = this.textFieldState;
        long jM1256mapFromTransformedjx7JFs = transformedTextFieldState.m1256mapFromTransformedjx7JFs(iM6276getOffsetForPositionk4lQ0M);
        long jM1259mapToTransformedGEjPoXI = transformedTextFieldState.m1259mapToTransformedGEjPoXI(jM1256mapFromTransformedjx7JFs);
        int i10 = WhenMappings.$EnumSwitchMapping$0[((TextRange.m6300getCollapsedimpl(jM1256mapFromTransformedjx7JFs) && TextRange.m6300getCollapsedimpl(jM1259mapToTransformedGEjPoXI)) ? IndexTransformationType.Untransformed : (TextRange.m6300getCollapsedimpl(jM1256mapFromTransformedjx7JFs) || TextRange.m6300getCollapsedimpl(jM1259mapToTransformedGEjPoXI)) ? (!TextRange.m6300getCollapsedimpl(jM1256mapFromTransformedjx7JFs) || TextRange.m6300getCollapsedimpl(jM1259mapToTransformedGEjPoXI)) ? IndexTransformationType.Deletion : IndexTransformationType.Insertion : IndexTransformationType.Replacement).ordinal()];
        SelectionWedgeAffinity selectionWedgeAffinity = null;
        if (i10 == 1 || i10 == 2) {
            iM6306getStartimpl = TextRange.m6306getStartimpl(jM1256mapFromTransformedjx7JFs);
        } else if (i10 == 3) {
            selectionWedgeAffinity = MathUtilsKt.m1199findClosestRect9KIMszo(j10, layoutResult.getCursorRect(TextRange.m6306getStartimpl(jM1259mapToTransformedGEjPoXI)), layoutResult.getCursorRect(TextRange.m6301getEndimpl(jM1259mapToTransformedGEjPoXI))) < 0 ? new SelectionWedgeAffinity(WedgeAffinity.Start) : new SelectionWedgeAffinity(WedgeAffinity.End);
            iM6306getStartimpl = TextRange.m6306getStartimpl(jM1256mapFromTransformedjx7JFs);
        } else {
            if (i10 != 4) {
                throw new o();
            }
            iM6306getStartimpl = MathUtilsKt.m1199findClosestRect9KIMszo(j10, layoutResult.getCursorRect(TextRange.m6306getStartimpl(jM1259mapToTransformedGEjPoXI)), layoutResult.getCursorRect(TextRange.m6301getEndimpl(jM1259mapToTransformedGEjPoXI))) < 0 ? TextRange.m6306getStartimpl(jM1256mapFromTransformedjx7JFs) : TextRange.m6301getEndimpl(jM1256mapFromTransformedjx7JFs);
        }
        long jTextRange = TextRangeKt.TextRange(iM6306getStartimpl);
        if (TextRange.m6299equalsimpl0(jTextRange, this.textFieldState.getUntransformedText().m1135getSelectiond9O1mEE()) && (selectionWedgeAffinity == null || selectionWedgeAffinity.equals(this.textFieldState.getSelectionWedgeAffinity()))) {
            return false;
        }
        this.textFieldState.m1262selectUntransformedCharsIn5zctL8(jTextRange);
        if (selectionWedgeAffinity != null) {
            this.textFieldState.setSelectionWedgeAffinity(selectionWedgeAffinity);
        }
        return true;
    }

    /* JADX INFO: renamed from: setRawHandleDragPosition-k-4lQ0M, reason: not valid java name */
    private final void m1293setRawHandleDragPositionk4lQ0M(long j10) {
        this.rawHandleDragPosition$delegate.setValue(Offset.m3877boximpl(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setShowCursorHandle(boolean z10) {
        this.showCursorHandle$delegate.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: setStartTextLayoutPositionInWindow-k-4lQ0M, reason: not valid java name */
    private final void m1294setStartTextLayoutPositionInWindowk4lQ0M(long j10) {
        this.startTextLayoutPositionInWindow$delegate.setValue(Offset.m3877boximpl(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTextToolbarState(TextToolbarState textToolbarState) {
        this.textToolbarState$delegate.setValue(textToolbarState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showTextToolbar(Rect rect) {
        TextToolbar textToolbar = this.textToolbar;
        if (textToolbar != null) {
            boolean zCanCopy = canCopy();
            TextToolbarState textToolbarState = TextToolbarState.None;
            textToolbar.showMenu(rect, !zCanCopy ? null : new TextFieldSelectionState$showTextToolbar$$inlined$menuItem$1(this, textToolbarState, this), !canPaste() ? null : new TextFieldSelectionState$showTextToolbar$$inlined$menuItem$2(this, textToolbarState, this), !canCut() ? null : new TextFieldSelectionState$showTextToolbar$$inlined$menuItem$3(this, textToolbarState, this), canSelectAll() ? new TextFieldSelectionState$showTextToolbar$$inlined$menuItem$4(this, TextToolbarState.Selection, this) : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: updateSelection-SsL-Rf8, reason: not valid java name */
    public final long m1295updateSelectionSsLRf8(TextFieldCharSequence textFieldCharSequence, int i10, int i11, boolean z10, SelectionAdjustment selectionAdjustment, boolean z11, boolean z12) {
        HapticFeedback hapticFeedback;
        TextRange textRangeM6294boximpl = TextRange.m6294boximpl(textFieldCharSequence.m1135getSelectiond9O1mEE());
        long jM6310unboximpl = textRangeM6294boximpl.m6310unboximpl();
        if (z12 || (!z11 && TextRange.m6300getCollapsedimpl(jM6310unboximpl))) {
            textRangeM6294boximpl = null;
        }
        long jM1291getTextFieldSelectionqeG_v_k = m1291getTextFieldSelectionqeG_v_k(i10, i11, textRangeM6294boximpl, z10, selectionAdjustment);
        if (!TextRange.m6299equalsimpl0(jM1291getTextFieldSelectionqeG_v_k, textFieldCharSequence.m1135getSelectiond9O1mEE())) {
            boolean z13 = TextRange.m6305getReversedimpl(jM1291getTextFieldSelectionqeG_v_k) != TextRange.m6305getReversedimpl(textFieldCharSequence.m1135getSelectiond9O1mEE()) && TextRange.m6299equalsimpl0(TextRangeKt.TextRange(TextRange.m6301getEndimpl(jM1291getTextFieldSelectionqeG_v_k), TextRange.m6306getStartimpl(jM1291getTextFieldSelectionqeG_v_k)), textFieldCharSequence.m1135getSelectiond9O1mEE());
            if (isInTouchMode() && !z13 && (hapticFeedback = this.hapticFeedBack) != null) {
                hapticFeedback.mo4897performHapticFeedbackCdsT49E(HapticFeedbackType.Companion.m4914getTextHandleMove5zf0vsI());
            }
        }
        return jM1291getTextFieldSelectionqeG_v_k;
    }

    /* JADX INFO: renamed from: updateSelection-SsL-Rf8$default, reason: not valid java name */
    public static /* synthetic */ long m1296updateSelectionSsLRf8$default(TextFieldSelectionState textFieldSelectionState, TextFieldCharSequence textFieldCharSequence, int i10, int i11, boolean z10, SelectionAdjustment selectionAdjustment, boolean z11, boolean z12, int i12, Object obj) {
        if ((i12 & 32) != 0) {
            z11 = false;
        }
        if ((i12 & 64) != 0) {
            z12 = false;
        }
        return textFieldSelectionState.m1295updateSelectionSsLRf8(textFieldCharSequence, i10, i11, z10, selectionAdjustment, z11, z12);
    }

    public final boolean canCopy() {
        return (TextRange.m6300getCollapsedimpl(this.textFieldState.getVisualText().m1135getSelectiond9O1mEE()) || this.isPassword) ? false : true;
    }

    public final boolean canCut() {
        return (TextRange.m6300getCollapsedimpl(this.textFieldState.getVisualText().m1135getSelectiond9O1mEE()) || !getEditable() || this.isPassword) ? false : true;
    }

    public final boolean canPaste() {
        if (!getEditable()) {
            return false;
        }
        ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager != null && clipboardManager.hasText()) {
            return true;
        }
        a aVar = this.receiveContentConfiguration;
        if ((aVar != null ? (ReceiveContentConfiguration) aVar.invoke() : null) != null) {
            ClipboardManager clipboardManager2 = this.clipboardManager;
            if ((clipboardManager2 != null ? clipboardManager2.getClip() : null) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean canSelectAll() {
        return TextRange.m6302getLengthimpl(this.textFieldState.getVisualText().m1135getSelectiond9O1mEE()) != this.textFieldState.getVisualText().length();
    }

    public final void clearHandleDragging() {
        setDraggingHandle(null);
        Offset.Companion companion = Offset.Companion;
        m1293setRawHandleDragPositionk4lQ0M(companion.m3903getUnspecifiedF1C5BW0());
        m1294setStartTextLayoutPositionInWindowk4lQ0M(companion.m3903getUnspecifiedF1C5BW0());
    }

    public final void copy(boolean z10) {
        TextFieldCharSequence visualText = this.textFieldState.getVisualText();
        if (TextRange.m6300getCollapsedimpl(visualText.m1135getSelectiond9O1mEE())) {
            return;
        }
        ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager != null) {
            clipboardManager.setText(new AnnotatedString(TextFieldCharSequenceKt.getSelectedText(visualText).toString(), null, null, 6, null));
        }
        if (z10) {
            this.textFieldState.collapseSelectionToMax();
        }
    }

    public final Object cursorHandleGestures(PointerInputScope pointerInputScope, i9.e<? super r0> eVar) throws Throwable {
        Object objB = d.B(new AnonymousClass2(pointerInputScope, null), eVar);
        return objB == j9.a.f2417j ? objB : r0.f1833a;
    }

    public final void cut() {
        TextFieldCharSequence visualText = this.textFieldState.getVisualText();
        if (TextRange.m6300getCollapsedimpl(visualText.m1135getSelectiond9O1mEE())) {
            return;
        }
        ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager != null) {
            clipboardManager.setText(new AnnotatedString(TextFieldCharSequenceKt.getSelectedText(visualText).toString(), null, null, 6, null));
        }
        this.textFieldState.deleteSelectedText();
    }

    public final void deselect() {
        if (!TextRange.m6300getCollapsedimpl(this.textFieldState.getVisualText().m1135getSelectiond9O1mEE())) {
            this.textFieldState.collapseSelectionToEnd();
        }
        setShowCursorHandle(false);
        updateTextToolbarState(TextToolbarState.None);
    }

    public final Object detectTextFieldTapGestures(PointerInputScope pointerInputScope, MutableInteractionSource mutableInteractionSource, a aVar, a aVar2, i9.e<? super r0> eVar) {
        Object objDetectTapAndPress = TapGestureDetectorKt.detectTapAndPress(pointerInputScope, new C04322(mutableInteractionSource, this, null), new C04333(aVar, this, aVar2), eVar);
        return objDetectTapAndPress == j9.a.f2417j ? objDetectTapAndPress : r0.f1833a;
    }

    public final Object detectTouchMode(PointerInputScope pointerInputScope, i9.e<? super r0> eVar) {
        Object objAwaitPointerEventScope = pointerInputScope.awaitPointerEventScope(new C04342(null), eVar);
        return objAwaitPointerEventScope == j9.a.f2417j ? objAwaitPointerEventScope : r0.f1833a;
    }

    public final void dispose() {
        hideTextToolbar();
        this.textToolbar = null;
        this.clipboardManager = null;
        this.hapticFeedBack = null;
    }

    public final TextFieldHandleState getCursorHandleState$foundation_release(boolean z10) {
        TextFieldCharSequence visualText = this.textFieldState.getVisualText();
        boolean showCursorHandle = getShowCursorHandle();
        boolean z11 = getDirectDragGestureInitiator() == InputType.None;
        Handle draggingHandle = getDraggingHandle();
        if (showCursorHandle && z11 && TextRange.m6300getCollapsedimpl(visualText.m1135getSelectiond9O1mEE()) && visualText.shouldShowSelection() && visualText.length() > 0 && (draggingHandle == Handle.Cursor || isCursorHandleInVisibleBounds())) {
            return new TextFieldHandleState(true, z10 ? getCursorRect().m3915getBottomCenterF1C5BW0() : Offset.Companion.m3903getUnspecifiedF1C5BW0(), ResolvedTextDirection.Ltr, false, null);
        }
        return TextFieldHandleState.Companion.getHidden();
    }

    public final Rect getCursorRect() {
        float right;
        TextLayoutResult layoutResult = this.textLayoutState.getLayoutResult();
        if (layoutResult == null) {
            return Rect.Companion.getZero();
        }
        TextFieldCharSequence visualText = this.textFieldState.getVisualText();
        if (!TextRange.m6300getCollapsedimpl(visualText.m1135getSelectiond9O1mEE())) {
            return Rect.Companion.getZero();
        }
        Rect cursorRect = layoutResult.getCursorRect(TextRange.m6306getStartimpl(visualText.m1135getSelectiond9O1mEE()));
        float fMo374toPx0680j_4 = this.density.mo374toPx0680j_4(TextFieldCursorKt.getDefaultCursorThickness());
        if (layoutResult.getLayoutInput().getLayoutDirection() == LayoutDirection.Ltr) {
            right = (fMo374toPx0680j_4 / 2) + cursorRect.getLeft();
        } else {
            right = cursorRect.getRight() - (fMo374toPx0680j_4 / 2);
        }
        float f = fMo374toPx0680j_4 / 2;
        float fM7010getWidthimpl = IntSize.m7010getWidthimpl(layoutResult.m6277getSizeYbymL2g()) - f;
        if (right > fM7010getWidthimpl) {
            right = fM7010getWidthimpl;
        }
        if (right < f) {
            right = f;
        }
        return new Rect(right - f, cursorRect.getTop(), right + f, cursorRect.getBottom());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InputType getDirectDragGestureInitiator() {
        return (InputType) this.directDragGestureInitiator$delegate.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Handle getDraggingHandle() {
        return (Handle) this.draggingHandle$delegate.getValue();
    }

    /* JADX INFO: renamed from: getHandleDragPosition-F1C5BW0, reason: not valid java name */
    public final long m1297getHandleDragPositionF1C5BW0() {
        return OffsetKt.m3909isUnspecifiedk4lQ0M(m1289getRawHandleDragPositionF1C5BW0()) ? Offset.Companion.m3903getUnspecifiedF1C5BW0() : OffsetKt.m3909isUnspecifiedk4lQ0M(m1290getStartTextLayoutPositionInWindowF1C5BW0()) ? TextLayoutStateKt.m1249fromDecorationToTextLayoutUv8p0NA(this.textLayoutState, m1289getRawHandleDragPositionF1C5BW0()) : Offset.m3893plusMKHz9U(m1289getRawHandleDragPositionF1C5BW0(), Offset.m3892minusMKHz9U(m1290getStartTextLayoutPositionInWindowF1C5BW0(), m1287getCurrentTextLayoutPositionInWindowF1C5BW0()));
    }

    public final a getReceiveContentConfiguration() {
        return this.receiveContentConfiguration;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState getSelectionHandleState$foundation_release(boolean r14, boolean r15) {
        /*
            r13 = this;
            if (r14 == 0) goto L5
            androidx.compose.foundation.text.Handle r0 = androidx.compose.foundation.text.Handle.SelectionStart
            goto L7
        L5:
            androidx.compose.foundation.text.Handle r0 = androidx.compose.foundation.text.Handle.SelectionEnd
        L7:
            androidx.compose.foundation.text.input.internal.TextLayoutState r1 = r13.textLayoutState
            androidx.compose.ui.text.TextLayoutResult r1 = r1.getLayoutResult()
            if (r1 != 0) goto L16
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState$Companion r14 = androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState.Companion
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r14 = r14.getHidden()
            return r14
        L16:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2 = r13.textFieldState
            androidx.compose.foundation.text.input.TextFieldCharSequence r2 = r2.getVisualText()
            long r2 = r2.m1135getSelectiond9O1mEE()
            boolean r4 = androidx.compose.ui.text.TextRange.m6300getCollapsedimpl(r2)
            if (r4 == 0) goto L2d
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState$Companion r14 = androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState.Companion
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r14 = r14.getHidden()
            return r14
        L2d:
            long r4 = r13.m1288getHandlePositiontuRUvjQ(r14)
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r6 = r13.getDirectDragGestureInitiator()
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r7 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType.None
            r8 = 1
            r9 = 0
            if (r6 != r7) goto L57
            androidx.compose.foundation.text.Handle r6 = r13.getDraggingHandle()
            if (r6 == r0) goto L55
            androidx.compose.ui.layout.LayoutCoordinates r0 = r13.getTextLayoutCoordinates()
            if (r0 == 0) goto L52
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.foundation.text.selection.SelectionManagerKt.visibleBounds(r0)
            if (r0 == 0) goto L52
            boolean r0 = androidx.compose.foundation.text.selection.SelectionManagerKt.m1425containsInclusiveUv8p0NA(r0, r4)
            goto L53
        L52:
            r0 = r9
        L53:
            if (r0 == 0) goto L57
        L55:
            r0 = r8
            goto L58
        L57:
            r0 = r9
        L58:
            if (r0 != 0) goto L61
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState$Companion r14 = androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState.Companion
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r14 = r14.getHidden()
            return r14
        L61:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r13.textFieldState
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r0.getVisualText()
            boolean r0 = r0.shouldShowSelection()
            if (r0 != 0) goto L74
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState$Companion r14 = androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState.Companion
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r14 = r14.getHidden()
            return r14
        L74:
            if (r14 == 0) goto L7b
            int r14 = androidx.compose.ui.text.TextRange.m6306getStartimpl(r2)
            goto L84
        L7b:
            int r14 = androidx.compose.ui.text.TextRange.m6301getEndimpl(r2)
            int r14 = r14 - r8
            int r14 = java.lang.Math.max(r14, r9)
        L84:
            androidx.compose.ui.text.style.ResolvedTextDirection r10 = r1.getBidiRunDirection(r14)
            boolean r11 = androidx.compose.ui.text.TextRange.m6305getReversedimpl(r2)
            if (r15 == 0) goto La0
            androidx.compose.ui.layout.LayoutCoordinates r14 = r13.getTextLayoutCoordinates()
            if (r14 == 0) goto L9e
            androidx.compose.ui.geometry.Rect r14 = androidx.compose.foundation.text.selection.SelectionManagerKt.visibleBounds(r14)
            if (r14 == 0) goto L9e
            long r4 = androidx.compose.foundation.text.input.internal.TextLayoutStateKt.m1248coerceIn3MmeM6k(r4, r14)
        L9e:
            r8 = r4
            goto La7
        La0:
            androidx.compose.ui.geometry.Offset$Companion r14 = androidx.compose.ui.geometry.Offset.Companion
            long r4 = r14.m3903getUnspecifiedF1C5BW0()
            goto L9e
        La7:
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r6 = new androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState
            r7 = 1
            r12 = 0
            r6.<init>(r7, r8, r10, r11, r12)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.getSelectionHandleState$foundation_release(boolean, boolean):androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState");
    }

    public final boolean isFocused() {
        return this.isFocused;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isInTouchMode() {
        return ((Boolean) this.isInTouchMode$delegate.getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object observeChanges(i9.e<? super d9.r0> r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.C04361
            if (r0 == 0) goto L13
            r0 = r6
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$1 r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.C04361) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$1 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r0 = r0.L$0
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState) r0
            com.bumptech.glide.d.p0(r6)     // Catch: java.lang.Throwable -> L2c
            goto L4b
        L2c:
            r6 = move-exception
            goto L5e
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L36:
            com.bumptech.glide.d.p0(r6)
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$2 r6 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$2     // Catch: java.lang.Throwable -> L5c
            r2 = 0
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L5c
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L5c
            r0.label = r4     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r6 = com.bumptech.glide.d.B(r6, r0)     // Catch: java.lang.Throwable -> L5c
            if (r6 != r1) goto L4a
            return r1
        L4a:
            r0 = r5
        L4b:
            r0.setShowCursorHandle(r3)
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r6 = r0.getTextToolbarState()
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r1 = androidx.compose.foundation.text.input.internal.selection.TextToolbarState.None
            if (r6 == r1) goto L59
            r0.hideTextToolbar()
        L59:
            d9.r0 r6 = d9.r0.f1833a
            return r6
        L5c:
            r6 = move-exception
            r0 = r5
        L5e:
            r0.setShowCursorHandle(r3)
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r1 = r0.getTextToolbarState()
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r2 = androidx.compose.foundation.text.input.internal.selection.TextToolbarState.None
            if (r1 == r2) goto L6c
            r0.hideTextToolbar()
        L6c:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.observeChanges(i9.e):java.lang.Object");
    }

    public final void paste() {
        ReceiveContentConfiguration receiveContentConfiguration;
        ClipEntry clip;
        ClipEntry clipEntry;
        String plainText;
        a aVar = this.receiveContentConfiguration;
        if (aVar == null || (receiveContentConfiguration = (ReceiveContentConfiguration) aVar.invoke()) == null) {
            pasteAsPlainText();
            return;
        }
        ClipboardManager clipboardManager = this.clipboardManager;
        if (clipboardManager == null || (clip = clipboardManager.getClip()) == null) {
            pasteAsPlainText();
            return;
        }
        TransferableContent transferableContentOnReceive = receiveContentConfiguration.getReceiveContentListener().onReceive(new TransferableContent(clip, clip.getClipMetadata(), TransferableContent.Source.Companion.m336getClipboardkB6V9T0(), null, 8, null));
        if (transferableContentOnReceive == null || (clipEntry = transferableContentOnReceive.getClipEntry()) == null || (plainText = TransferableContent_androidKt.readPlainText(clipEntry)) == null) {
            return;
        }
        TransformedTextFieldState.replaceSelectedText$default(this.textFieldState, plainText, false, TextFieldEditUndoBehavior.NeverMerge, 2, null);
    }

    public final void selectAll() {
        this.textFieldState.selectAll();
    }

    public final Object selectionHandleGestures(PointerInputScope pointerInputScope, boolean z10, i9.e<? super r0> eVar) throws Throwable {
        Object objB = d.B(new C04432(pointerInputScope, z10, null), eVar);
        return objB == j9.a.f2417j ? objB : r0.f1833a;
    }

    public final void setDirectDragGestureInitiator(InputType inputType) {
        this.directDragGestureInitiator$delegate.setValue(inputType);
    }

    public final void setDraggingHandle(Handle handle) {
        this.draggingHandle$delegate.setValue(handle);
    }

    public final void setFocused(boolean z10) {
        this.isFocused = z10;
    }

    public final void setInTouchMode(boolean z10) {
        this.isInTouchMode$delegate.setValue(Boolean.valueOf(z10));
    }

    public final void setReceiveContentConfiguration(a aVar) {
        this.receiveContentConfiguration = aVar;
    }

    public final Object textFieldSelectionGestures(PointerInputScope pointerInputScope, a aVar, i9.e<? super r0> eVar) {
        Object objSelectionGesturePointerInputBtf2 = SelectionGesturesKt.selectionGesturePointerInputBtf2(pointerInputScope, new TextFieldMouseSelectionObserver(aVar), new TextFieldTextDragObserver(aVar), eVar);
        return objSelectionGesturePointerInputBtf2 == j9.a.f2417j ? objSelectionGesturePointerInputBtf2 : r0.f1833a;
    }

    public final void update(HapticFeedback hapticFeedback, ClipboardManager clipboardManager, TextToolbar textToolbar, Density density, boolean z10, boolean z11, boolean z12) {
        if (!z10) {
            hideTextToolbar();
        }
        this.hapticFeedBack = hapticFeedback;
        this.clipboardManager = clipboardManager;
        this.textToolbar = textToolbar;
        this.density = density;
        this.enabled = z10;
        this.readOnly = z11;
        this.isPassword = z12;
    }

    /* JADX INFO: renamed from: updateHandleDragging-Uv8p0NA, reason: not valid java name */
    public final void m1298updateHandleDraggingUv8p0NA(Handle handle, long j10) {
        setDraggingHandle(handle);
        m1293setRawHandleDragPositionk4lQ0M(j10);
    }

    public final void updateTextToolbarState(TextToolbarState textToolbarState) {
        setTextToolbarState(textToolbarState);
    }
}
