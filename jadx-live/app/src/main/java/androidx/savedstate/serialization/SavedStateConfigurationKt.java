package androidx.savedstate.serialization;

import android.os.Bundle;
import androidx.compose.ui.text.f;
import androidx.savedstate.serialization.SavedStateConfiguration;
import androidx.savedstate.serialization.serializers.MutableStateFlowSerializer;
import androidx.savedstate.serialization.serializers.SavedStateSerializer;
import ha.v0;
import java.util.List;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.s;
import s9.c;
import wa.b;
import wa.d;
import wa.e;
import wa.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SavedStateConfigurationKt {
    private static final d DEFAULT_SERIALIZERS_MODULE;

    static {
        e eVar = new e();
        eVar.b(m0.a(Bundle.class), SavedStateSerializer.INSTANCE);
        eVar.d(m0.a(v0.class), new f(6));
        b bVarF = eVar.f();
        d other = SavedStateConfiguration_androidKt.getDefaultSerializersModuleOnPlatform();
        b bVar = h.f3961a;
        s.g(other, "other");
        e eVar2 = new e();
        bVarF.a(eVar2);
        other.a(eVar2);
        DEFAULT_SERIALIZERS_MODULE = eVar2.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final pa.b DEFAULT_SERIALIZERS_MODULE$lambda$1$lambda$0(List elementSerializers) {
        s.g(elementSerializers, "elementSerializers");
        return new MutableStateFlowSerializer((pa.b) e9.m0.B(elementSerializers));
    }

    public static final SavedStateConfiguration SavedStateConfiguration(c builderAction) {
        s.g(builderAction, "builderAction");
        return SavedStateConfiguration$default(null, builderAction, 1, null);
    }

    public static /* synthetic */ SavedStateConfiguration SavedStateConfiguration$default(SavedStateConfiguration savedStateConfiguration, c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            savedStateConfiguration = SavedStateConfiguration.DEFAULT;
        }
        return SavedStateConfiguration(savedStateConfiguration, cVar);
    }

    public static final SavedStateConfiguration SavedStateConfiguration(SavedStateConfiguration from, c builderAction) {
        s.g(from, "from");
        s.g(builderAction, "builderAction");
        SavedStateConfiguration.Builder builder = new SavedStateConfiguration.Builder(from);
        builderAction.invoke(builder);
        return builder.build$savedstate();
    }
}
