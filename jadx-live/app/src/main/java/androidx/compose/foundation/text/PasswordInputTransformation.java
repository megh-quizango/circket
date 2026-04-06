package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.TextRange;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class PasswordInputTransformation implements InputTransformation {
    public static final int $stable = 0;
    private final MutableIntState revealCodepointIndex$delegate = SnapshotIntStateKt.mutableIntStateOf(-1);
    private final s9.a scheduleHide;

    public PasswordInputTransformation(s9.a aVar) {
        this.scheduleHide = aVar;
    }

    private final void setRevealCodepointIndex(int i10) {
        this.revealCodepointIndex$delegate.setIntValue(i10);
    }

    public final int getRevealCodepointIndex$foundation_release() {
        return this.revealCodepointIndex$delegate.getIntValue();
    }

    public final s9.a getScheduleHide() {
        return this.scheduleHide;
    }

    public final void hide() {
        setRevealCodepointIndex(-1);
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    public void transformInput(TextFieldBuffer textFieldBuffer) {
        if (textFieldBuffer.getChanges().getChangeCount() != 1 || TextRange.m6302getLengthimpl(textFieldBuffer.getChanges().mo1133getRangejx7JFs(0)) != 1 || TextRange.m6302getLengthimpl(textFieldBuffer.getChanges().mo1132getOriginalRangejx7JFs(0)) != 0 || textFieldBuffer.hasSelection()) {
            setRevealCodepointIndex(-1);
            return;
        }
        int iM6304getMinimpl = TextRange.m6304getMinimpl(textFieldBuffer.getChanges().mo1133getRangejx7JFs(0));
        if (getRevealCodepointIndex$foundation_release() != iM6304getMinimpl) {
            this.scheduleHide.invoke();
            setRevealCodepointIndex(iM6304getMinimpl);
        }
    }
}
