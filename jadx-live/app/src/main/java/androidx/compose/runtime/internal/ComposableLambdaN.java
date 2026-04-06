package androidx.compose.runtime.internal;

import androidx.compose.runtime.ComposeCompilerApi;
import androidx.compose.runtime.Stable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Stable
@ComposeCompilerApi
public interface ComposableLambdaN extends d9.h, kotlin.jvm.internal.n {
    @Override // kotlin.jvm.internal.n
    /* synthetic */ int getArity();

    Object invoke(Object... objArr);
}
