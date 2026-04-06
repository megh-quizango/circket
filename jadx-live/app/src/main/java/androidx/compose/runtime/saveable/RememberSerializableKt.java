package androidx.compose.runtime.saveable;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.saveable.serialization.SerializableSaverKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.savedstate.serialization.SavedStateConfiguration;
import java.util.Arrays;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class RememberSerializableKt {
    @Composable
    /* JADX INFO: renamed from: rememberSerializable, reason: collision with other method in class */
    public static final <T> T m3585rememberSerializable(Object[] objArr, SavedStateConfiguration savedStateConfiguration, s9.a aVar, Composer composer, int i10, int i11) {
        if ((i11 & 2) != 0) {
            savedStateConfiguration = SavedStateConfiguration.DEFAULT;
        }
        Arrays.copyOf(objArr, objArr.length);
        savedStateConfiguration.getSerializersModule();
        s.n();
        throw null;
    }

    @Composable
    /* JADX INFO: renamed from: rememberSerializable, reason: collision with other method in class */
    public static final <T> T m3586rememberSerializable(Object[] objArr, pa.b bVar, SavedStateConfiguration savedStateConfiguration, s9.a aVar, Composer composer, int i10, int i11) {
        if ((i11 & 4) != 0) {
            savedStateConfiguration = SavedStateConfiguration.DEFAULT;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1261607160, i10, -1, "androidx.compose.runtime.saveable.rememberSerializable (RememberSerializable.kt:93)");
        }
        T t2 = (T) RememberSaveableKt.m3583rememberSaveable(Arrays.copyOf(objArr, objArr.length), SerializableSaverKt.serializableSaver(bVar, savedStateConfiguration), (String) null, aVar, composer, (i10 & 7168) | RendererCapabilities.DECODER_SUPPORT_MASK, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return t2;
    }

    @Composable
    public static final <T> MutableState<T> rememberSerializable(Object[] objArr, SavedStateConfiguration savedStateConfiguration, s9.a aVar, Composer composer, int i10, int i11) {
        if ((i11 & 2) != 0) {
            savedStateConfiguration = SavedStateConfiguration.DEFAULT;
        }
        Arrays.copyOf(objArr, objArr.length);
        savedStateConfiguration.getSerializersModule();
        s.n();
        throw null;
    }

    @Composable
    public static final <T> MutableState<T> rememberSerializable(Object[] objArr, pa.b bVar, SavedStateConfiguration savedStateConfiguration, s9.a aVar, Composer composer, int i10, int i11) {
        if ((i11 & 4) != 0) {
            savedStateConfiguration = SavedStateConfiguration.DEFAULT;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1248826527, i10, -1, "androidx.compose.runtime.saveable.rememberSerializable (RememberSerializable.kt:163)");
        }
        MutableState<T> mutableState = (MutableState) RememberSaveableKt.m3583rememberSaveable(Arrays.copyOf(objArr, objArr.length), RememberSaveableKt.mutableStateSaver(SerializableSaverKt.serializableSaver(bVar, savedStateConfiguration)), (String) null, aVar, composer, (i10 & 7168) | RendererCapabilities.DECODER_SUPPORT_MASK, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return mutableState;
    }
}
