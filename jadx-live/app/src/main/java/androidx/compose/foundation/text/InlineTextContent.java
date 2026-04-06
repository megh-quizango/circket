package androidx.compose.foundation.text;

import androidx.compose.runtime.Immutable;
import androidx.compose.ui.text.Placeholder;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class InlineTextContent {
    public static final int $stable = 0;
    private final f children;
    private final Placeholder placeholder;

    public InlineTextContent(Placeholder placeholder, f fVar) {
        this.placeholder = placeholder;
        this.children = fVar;
    }

    public final f getChildren() {
        return this.children;
    }

    public final Placeholder getPlaceholder() {
        return this.placeholder;
    }
}
