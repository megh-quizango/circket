package androidx.compose.runtime.tooling;

import androidx.compose.runtime.ExperimentalComposeRuntimeApi;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalComposeRuntimeApi
public interface CompositionRegistrationObserver {
    void onCompositionRegistered(ObservableComposition observableComposition);

    void onCompositionUnregistered(ObservableComposition observableComposition);
}
