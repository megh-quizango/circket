package androidx.compose.foundation.text.input.internal;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.PreviewableHandwritingGesture;
import androidx.compose.foundation.text.input.TextFieldCharSequence;
import androidx.compose.foundation.text.input.TextFieldCharSequenceKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeAction;
import androidx.core.view.inputmethod.InputConnectionCompat;
import androidx.core.view.inputmethod.InputContentInfoCompat;
import d9.r0;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class StatelessInputConnection implements InputConnection {
    public static final int $stable = 8;
    private int batchDepth;
    private final InputConnection commitContentDelegateInputConnection;
    private final MutableVector<s9.c> editCommands = new MutableVector<>(new s9.c[16], 0);
    private final TextInputSession session;
    private final StatelessInputConnection$terminalInputConnection$1 terminalInputConnection;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.StatelessInputConnection$commitText$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements s9.c {
        final /* synthetic */ int $newCursorPosition;
        final /* synthetic */ CharSequence $text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CharSequence charSequence, int i10) {
            super(1);
            this.$text = charSequence;
            this.$newCursorPosition = i10;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((EditingBuffer) obj);
            return r0.f1833a;
        }

        public final void invoke(EditingBuffer editingBuffer) {
            EditCommandKt.commitText(editingBuffer, String.valueOf(this.$text), this.$newCursorPosition);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.StatelessInputConnection$deleteSurroundingText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C04151 extends t implements s9.c {
        final /* synthetic */ int $afterLength;
        final /* synthetic */ int $beforeLength;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04151(int i10, int i11) {
            super(1);
            this.$beforeLength = i10;
            this.$afterLength = i11;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((EditingBuffer) obj);
            return r0.f1833a;
        }

        public final void invoke(EditingBuffer editingBuffer) {
            EditCommandKt.deleteSurroundingText(editingBuffer, this.$beforeLength, this.$afterLength);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.StatelessInputConnection$deleteSurroundingTextInCodePoints$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C04161 extends t implements s9.c {
        final /* synthetic */ int $afterLength;
        final /* synthetic */ int $beforeLength;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04161(int i10, int i11) {
            super(1);
            this.$beforeLength = i10;
            this.$afterLength = i11;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((EditingBuffer) obj);
            return r0.f1833a;
        }

        public final void invoke(EditingBuffer editingBuffer) {
            EditCommandKt.deleteSurroundingTextInCodePoints(editingBuffer, this.$beforeLength, this.$afterLength);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.StatelessInputConnection$endBatchEditInternal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C04171 extends t implements s9.c {
        public C04171() {
            super(1);
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((EditingBuffer) obj);
            return r0.f1833a;
        }

        public final void invoke(EditingBuffer editingBuffer) {
            MutableVector mutableVector = StatelessInputConnection.this.editCommands;
            int size = mutableVector.getSize();
            if (size > 0) {
                Object[] content = mutableVector.getContent();
                int i10 = 0;
                do {
                    ((s9.c) content[i10]).invoke(editingBuffer);
                    i10++;
                } while (i10 < size);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.StatelessInputConnection$finishComposingText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C04181 extends t implements s9.c {
        public static final C04181 INSTANCE = new C04181();

        public C04181() {
            super(1);
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((EditingBuffer) obj);
            return r0.f1833a;
        }

        public final void invoke(EditingBuffer editingBuffer) {
            EditCommandKt.finishComposingText(editingBuffer);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.StatelessInputConnection$performContextMenuAction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C04191 extends t implements s9.c {
        public C04191() {
            super(1);
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((EditingBuffer) obj);
            return r0.f1833a;
        }

        public final void invoke(EditingBuffer editingBuffer) {
            editingBuffer.setSelection(0, StatelessInputConnection.this.getText().length());
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.StatelessInputConnection$setComposingRegion$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C04201 extends t implements s9.c {
        final /* synthetic */ int $end;
        final /* synthetic */ int $start;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04201(int i10, int i11) {
            super(1);
            this.$start = i10;
            this.$end = i11;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((EditingBuffer) obj);
            return r0.f1833a;
        }

        public final void invoke(EditingBuffer editingBuffer) {
            EditCommandKt.setComposingRegion(editingBuffer, this.$start, this.$end);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.StatelessInputConnection$setComposingText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C04211 extends t implements s9.c {
        final /* synthetic */ int $newCursorPosition;
        final /* synthetic */ CharSequence $text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04211(CharSequence charSequence, int i10) {
            super(1);
            this.$text = charSequence;
            this.$newCursorPosition = i10;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((EditingBuffer) obj);
            return r0.f1833a;
        }

        public final void invoke(EditingBuffer editingBuffer) {
            EditCommandKt.setComposingText(editingBuffer, String.valueOf(this.$text), this.$newCursorPosition);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.StatelessInputConnection$setSelection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C04221 extends t implements s9.c {
        final /* synthetic */ int $end;
        final /* synthetic */ int $start;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04221(int i10, int i11) {
            super(1);
            this.$start = i10;
            this.$end = i11;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((EditingBuffer) obj);
            return r0.f1833a;
        }

        public final void invoke(EditingBuffer editingBuffer) {
            editingBuffer.setSelection(this.$start, this.$end);
        }
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [android.view.inputmethod.InputConnection, androidx.compose.foundation.text.input.internal.StatelessInputConnection$terminalInputConnection$1] */
    public StatelessInputConnection(TextInputSession textInputSession, EditorInfo editorInfo) {
        this.session = textInputSession;
        ?? r32 = new InputConnectionWrapper(this) { // from class: androidx.compose.foundation.text.input.internal.StatelessInputConnection$terminalInputConnection$1
            {
                super(this, false);
            }

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
                return false;
            }

            @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
            public boolean performPrivateCommand(String str, Bundle bundle) {
                return true;
            }
        };
        this.terminalInputConnection = r32;
        this.commitContentDelegateInputConnection = InputConnectionCompat.createWrapper((InputConnection) r32, editorInfo, new InputConnectionCompat.OnCommitContentListener() { // from class: androidx.compose.foundation.text.input.internal.StatelessInputConnection$commitContentDelegateInputConnection$1
            @Override // androidx.core.view.inputmethod.InputConnectionCompat.OnCommitContentListener
            public boolean onCommitContent(InputContentInfoCompat inputContentInfoCompat, int i10, Bundle bundle) {
                if (Build.VERSION.SDK_INT >= 25 && (i10 & 1) != 0) {
                    try {
                        inputContentInfoCompat.requestPermission();
                        Object objUnwrap = inputContentInfoCompat.unwrap();
                        s.e(objUnwrap, "null cannot be cast to non-null type android.os.Parcelable");
                        Parcelable parcelable = (Parcelable) objUnwrap;
                        bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                        bundle.putParcelable("EXTRA_INPUT_CONTENT_INFO", parcelable);
                    } catch (Exception e) {
                        this.this$0.logDebug("Can't insert content from IME; requestPermission() failed, " + e);
                        return false;
                    }
                }
                return this.this$0.session.onCommitContent(StatelessInputConnection_androidKt.toTransferableContent(inputContentInfoCompat, bundle));
            }
        });
    }

    private final void addEditCommandWithBatch(s9.c cVar) {
        beginBatchEditInternal();
        try {
            this.editCommands.add(cVar);
        } finally {
            endBatchEditInternal();
        }
    }

    private final boolean beginBatchEditInternal() {
        this.batchDepth++;
        return true;
    }

    private final boolean endBatchEditInternal() {
        int i10 = this.batchDepth - 1;
        this.batchDepth = i10;
        if (i10 == 0 && this.editCommands.isNotEmpty()) {
            this.session.requestEdit(new C04171());
            this.editCommands.clear();
        }
        return this.batchDepth > 0;
    }

    private static /* synthetic */ void getCommitContentDelegateInputConnection$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextFieldCharSequence getText() {
        return this.session.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logDebug(String str) {
    }

    private final void sendSynthesizedKeyEvent(int i10) {
        sendKeyEvent(new KeyEvent(0, i10));
        sendKeyEvent(new KeyEvent(1, i10));
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        logDebug("beginBatchEdit()");
        return beginBatchEditInternal();
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int i10) {
        logDebug(a5.a.i("clearMetaKeyStates(", i10, ')'));
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public void closeConnection() {
        logDebug("closeConnection()");
        this.editCommands.clear();
        this.batchDepth = 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCompletion(CompletionInfo completionInfo) {
        StringBuilder sb = new StringBuilder("commitCompletion(");
        sb.append((Object) (completionInfo != null ? completionInfo.getText() : null));
        sb.append(')');
        logDebug(sb.toString());
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
        logDebug("commitContent(" + inputContentInfo + ", " + i10 + ", " + bundle + ')');
        if (Build.VERSION.SDK_INT >= 25) {
            return Api25CommitContentImpl.INSTANCE.commitContent(this.commitContentDelegateInputConnection, inputContentInfo, i10, bundle);
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCorrection(CorrectionInfo correctionInfo) {
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence charSequence, int i10) {
        logDebug("commitText(\"" + ((Object) charSequence) + "\", " + i10 + ')');
        addEditCommandWithBatch(new AnonymousClass1(charSequence, i10));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i10, int i11) {
        logDebug("deleteSurroundingText(" + i10 + ", " + i11 + ')');
        addEditCommandWithBatch(new C04151(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        logDebug("deleteSurroundingTextInCodePoints(" + i10 + ", " + i11 + ')');
        addEditCommandWithBatch(new C04161(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        logDebug("endBatchEdit()");
        return endBatchEditInternal();
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
        logDebug("finishComposingText()");
        addEditCommandWithBatch(C04181.INSTANCE);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public int getCursorCapsMode(int i10) {
        logDebug(a5.a.i("getCursorCapsMode(", i10, ')'));
        return TextUtils.getCapsMode(getText(), TextRange.m6304getMinimpl(getText().m1135getSelectiond9O1mEE()), i10);
    }

    @Override // android.view.inputmethod.InputConnection
    public ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i10) {
        logDebug("getExtractedText(" + extractedTextRequest + ", " + i10 + ')');
        return StatelessInputConnection_androidKt.toExtractedText(getText());
    }

    @Override // android.view.inputmethod.InputConnection
    public Handler getHandler() {
        logDebug("getHandler()");
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getSelectedText(int i10) {
        String string = TextRange.m6300getCollapsedimpl(getText().m1135getSelectiond9O1mEE()) ? null : TextFieldCharSequenceKt.getSelectedText(getText()).toString();
        logDebug("getSelectedText(" + i10 + "): " + ((Object) string));
        return string;
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getTextAfterCursor(int i10, int i11) {
        String string = TextFieldCharSequenceKt.getTextAfterSelection(getText(), i10).toString();
        StringBuilder sbO = a5.a.o(i10, i11, "getTextAfterCursor(", ", ", "): ");
        sbO.append(string);
        logDebug(sbO.toString());
        return string;
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getTextBeforeCursor(int i10, int i11) {
        String string = TextFieldCharSequenceKt.getTextBeforeSelection(getText(), i10).toString();
        StringBuilder sbO = a5.a.o(i10, i11, "getTextBeforeCursor(", ", ", "): ");
        sbO.append(string);
        logDebug(sbO.toString());
        return string;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int i10) {
        logDebug(a5.a.i("performContextMenuAction(", i10, ')'));
        switch (i10) {
            case R.id.selectAll:
                addEditCommandWithBatch(new C04191());
                break;
            case R.id.cut:
                sendSynthesizedKeyEvent(277);
                break;
            case R.id.copy:
                sendSynthesizedKeyEvent(278);
                break;
            case R.id.paste:
                sendSynthesizedKeyEvent(279);
                break;
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performEditorAction(int i10) {
        int iM6485getDefaulteUduSuo;
        logDebug(a5.a.i("performEditorAction(", i10, ')'));
        if (i10 != 0) {
            switch (i10) {
                case 2:
                    iM6485getDefaulteUduSuo = ImeAction.Companion.m6487getGoeUduSuo();
                    break;
                case 3:
                    iM6485getDefaulteUduSuo = ImeAction.Companion.m6491getSearcheUduSuo();
                    break;
                case 4:
                    iM6485getDefaulteUduSuo = ImeAction.Companion.m6492getSendeUduSuo();
                    break;
                case 5:
                    iM6485getDefaulteUduSuo = ImeAction.Companion.m6488getNexteUduSuo();
                    break;
                case 6:
                    iM6485getDefaulteUduSuo = ImeAction.Companion.m6486getDoneeUduSuo();
                    break;
                case 7:
                    iM6485getDefaulteUduSuo = ImeAction.Companion.m6490getPreviouseUduSuo();
                    break;
                default:
                    logDebug(a5.a.h(i10, "IME sent an unrecognized editor action: "));
                    iM6485getDefaulteUduSuo = ImeAction.Companion.m6485getDefaulteUduSuo();
                    break;
            }
        } else {
            iM6485getDefaulteUduSuo = ImeAction.Companion.m6485getDefaulteUduSuo();
        }
        this.session.mo1162onImeActionKlQnJC8(iM6485getDefaulteUduSuo);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, IntConsumer intConsumer) {
        logDebug("performHandwritingGesture(" + handwritingGesture + ", " + executor + ", " + intConsumer + ')');
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        Api34PerformHandwritingGestureImpl.INSTANCE.performHandwritingGesture(this.session, handwritingGesture, executor, intConsumer);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(String str, Bundle bundle) {
        logDebug("performPrivateCommand(" + str + ", " + bundle + ')');
        return this.commitContentDelegateInputConnection.performPrivateCommand(str, bundle);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        logDebug("previewHandwritingGesture(" + previewableHandwritingGesture + ", " + cancellationSignal + ')');
        if (Build.VERSION.SDK_INT < 34) {
            return false;
        }
        return Api34PerformHandwritingGestureImpl.INSTANCE.previewHandwritingGesture(this.session, previewableHandwritingGesture, cancellationSignal);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean reportFullscreenMode(boolean z10) {
        logDebug("reportFullscreenMode(" + z10 + ')');
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean requestCursorUpdates(int i10) {
        logDebug(a5.a.i("requestCursorUpdates(", i10, ')'));
        this.session.requestCursorUpdates(i10);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent) {
        logDebug("sendKeyEvent(" + keyEvent + ')');
        this.session.sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int i10, int i11) {
        logDebug("setComposingRegion(" + i10 + ", " + i11 + ')');
        addEditCommandWithBatch(new C04201(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence charSequence, int i10) {
        logDebug("setComposingText(\"" + ((Object) charSequence) + "\", " + i10 + ')');
        addEditCommandWithBatch(new C04211(charSequence, i10));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setSelection(int i10, int i11) {
        logDebug("setSelection(" + i10 + ", " + i11 + ')');
        addEditCommandWithBatch(new C04221(i10, i11));
        return true;
    }
}
