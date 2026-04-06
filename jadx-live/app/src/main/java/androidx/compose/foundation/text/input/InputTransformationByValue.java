package androidx.compose.foundation.text.input;

import kotlin.jvm.internal.s;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class InputTransformationByValue implements InputTransformation {
    private final e transformation;

    public InputTransformationByValue(e eVar) {
        this.transformation = eVar;
    }

    public static /* synthetic */ InputTransformationByValue copy$default(InputTransformationByValue inputTransformationByValue, e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = inputTransformationByValue.transformation;
        }
        return inputTransformationByValue.copy(eVar);
    }

    public final e component1() {
        return this.transformation;
    }

    public final InputTransformationByValue copy(e eVar) {
        return new InputTransformationByValue(eVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InputTransformationByValue) && s.b(this.transformation, ((InputTransformationByValue) obj).transformation);
    }

    public final e getTransformation() {
        return this.transformation;
    }

    public int hashCode() {
        return this.transformation.hashCode();
    }

    public String toString() {
        return "InputTransformation.byValue(transformation=" + this.transformation + ')';
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    public void transformInput(TextFieldBuffer textFieldBuffer) {
        TextFieldCharSequence textFieldCharSequenceM1127toTextFieldCharSequenceudt6zUU$foundation_release$default = TextFieldBuffer.m1127toTextFieldCharSequenceudt6zUU$foundation_release$default(textFieldBuffer, 0L, null, 3, null);
        CharSequence charSequence = (CharSequence) this.transformation.invoke(textFieldBuffer.getOriginalValue$foundation_release(), textFieldCharSequenceM1127toTextFieldCharSequenceudt6zUU$foundation_release$default);
        if (charSequence == textFieldCharSequenceM1127toTextFieldCharSequenceudt6zUU$foundation_release$default) {
            return;
        }
        if (charSequence == textFieldBuffer.getOriginalValue$foundation_release()) {
            textFieldBuffer.revertAllChanges();
        } else {
            textFieldBuffer.setTextIfChanged$foundation_release(charSequence);
        }
    }
}
