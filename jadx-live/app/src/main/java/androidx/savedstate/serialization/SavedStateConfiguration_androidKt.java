package androidx.savedstate.serialization;

import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.compose.ui.text.f;
import androidx.savedstate.serialization.serializers.SizeFSerializer;
import androidx.savedstate.serialization.serializers.SizeSerializer;
import androidx.savedstate.serialization.serializers.SparseArraySerializer;
import java.util.List;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.s;
import pa.b;
import wa.d;
import wa.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SavedStateConfiguration_androidKt {
    public static final d getDefaultSerializersModuleOnPlatform() {
        e eVar = new e();
        eVar.b(m0.a(Size.class), SizeSerializer.INSTANCE);
        eVar.b(m0.a(SizeF.class), SizeFSerializer.INSTANCE);
        eVar.d(m0.a(SparseArray.class), new f(7));
        return eVar.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b getDefaultSerializersModuleOnPlatform$lambda$1$lambda$0(List argSerializers) {
        s.g(argSerializers, "argSerializers");
        return new SparseArraySerializer((b) e9.m0.B(argSerializers));
    }
}
