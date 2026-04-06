package androidx.compose.ui.draw;

import androidx.compose.ui.Modifier;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DrawModifierKt {
    public static final CacheDrawModifierNode CacheDrawModifierNode(c cVar) {
        return new CacheDrawModifierNodeImpl(new CacheDrawScope(), cVar);
    }

    public static final Modifier drawBehind(Modifier modifier, c cVar) {
        return modifier.then(new DrawBehindElement(cVar));
    }

    public static final Modifier drawWithCache(Modifier modifier, c cVar) {
        return modifier.then(new DrawWithCacheElement(cVar));
    }

    public static final Modifier drawWithContent(Modifier modifier, c cVar) {
        return modifier.then(new DrawWithContentElement(cVar));
    }
}
