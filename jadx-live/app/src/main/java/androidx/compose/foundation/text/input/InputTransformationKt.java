package androidx.compose.foundation.text.input;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.text.intl.Locale;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class InputTransformationKt {
    @Stable
    public static final InputTransformation allCaps(InputTransformation inputTransformation, Locale locale) {
        return then(inputTransformation, new AllCapsTransformation(locale));
    }

    @Stable
    public static final InputTransformation byValue(InputTransformation inputTransformation, e eVar) {
        return then(inputTransformation, new InputTransformationByValue(eVar));
    }

    @Stable
    public static final InputTransformation maxLength(InputTransformation inputTransformation, int i10) {
        return then(inputTransformation, new MaxLengthFilter(i10));
    }

    @Stable
    public static final InputTransformation then(InputTransformation inputTransformation, InputTransformation inputTransformation2) {
        return new FilterChain(inputTransformation, inputTransformation2);
    }
}
