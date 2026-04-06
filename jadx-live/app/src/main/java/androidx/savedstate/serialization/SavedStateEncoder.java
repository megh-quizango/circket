package androidx.savedstate.serialization;

import a5.a;
import android.os.Bundle;
import androidx.core.os.BundleKt;
import androidx.savedstate.SavedStateReader;
import androidx.savedstate.SavedStateWriter;
import d9.q;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.s;
import pa.i;
import ra.p;
import ra.v;
import ra.y;
import sa.b;
import sa.d;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SavedStateEncoder extends b {
    private final SavedStateConfiguration configuration;
    private String key;
    private final Bundle savedState;

    public SavedStateEncoder(Bundle savedState, SavedStateConfiguration configuration) {
        s.g(savedState, "savedState");
        s.g(configuration, "configuration");
        this.savedState = savedState;
        this.configuration = configuration;
        this.key = "";
    }

    private final void putClassDiscriminatorIfRequired(SavedStateConfiguration savedStateConfiguration, p pVar, Bundle bundle) {
        if (savedStateConfiguration.getClassDiscriminatorMode() == 1 && !SavedStateReader.m7167containsimpl(SavedStateReader.m7166constructorimpl(bundle), "type")) {
            if (s.b(pVar.getKind(), v.f3134a) || s.b(pVar.getKind(), y.f3137a)) {
                SavedStateWriter.m7285putStringimpl(SavedStateWriter.m7252constructorimpl(bundle), "type", pVar.h());
            }
        }
    }

    @Override // sa.b, sa.f
    public d beginStructure(p descriptor) {
        s.g(descriptor, "descriptor");
        if (s.b(this.key, "")) {
            putClassDiscriminatorIfRequired(this.configuration, descriptor, this.savedState);
            return this;
        }
        q[] qVarArr = new q[0];
        Bundle bundleBundleOf = BundleKt.bundleOf((q[]) Arrays.copyOf(qVarArr, qVarArr.length));
        SavedStateWriter.m7252constructorimpl(bundleBundleOf);
        SavedStateWriter.m7279putSavedStateimpl(SavedStateWriter.m7252constructorimpl(this.savedState), this.key, bundleBundleOf);
        putClassDiscriminatorIfRequired(this.configuration, descriptor, bundleBundleOf);
        return new SavedStateEncoder(bundleBundleOf, this.configuration);
    }

    @Override // sa.b, sa.f
    public void encodeBoolean(boolean z10) {
        SavedStateWriter.m7258putBooleanimpl(SavedStateWriter.m7252constructorimpl(this.savedState), this.key, z10);
    }

    @Override // sa.b, sa.f
    public void encodeByte(byte b) {
        SavedStateWriter.m7269putIntimpl(SavedStateWriter.m7252constructorimpl(this.savedState), this.key, b);
    }

    @Override // sa.b, sa.f
    public void encodeChar(char c) {
        SavedStateWriter.m7260putCharimpl(SavedStateWriter.m7252constructorimpl(this.savedState), this.key, c);
    }

    @Override // sa.b, sa.f
    public void encodeDouble(double d) {
        SavedStateWriter.m7265putDoubleimpl(SavedStateWriter.m7252constructorimpl(this.savedState), this.key, d);
    }

    @Override // sa.b
    public boolean encodeElement(p descriptor, int i10) {
        s.g(descriptor, "descriptor");
        this.key = descriptor.e(i10);
        if (this.configuration.getClassDiscriminatorMode() == 1) {
            boolean zM7167containsimpl = SavedStateReader.m7167containsimpl(SavedStateReader.m7166constructorimpl(this.savedState), "type");
            boolean zB = s.b(this.key, "type");
            if (zM7167containsimpl && zB) {
                throw new IllegalArgumentException(androidx.compose.foundation.b.w(a.u("SavedStateEncoder for ", SavedStateReader.m7237getStringimpl(SavedStateReader.m7166constructorimpl(this.savedState), "type"), " has property '"), this.key, "' that conflicts with the class discriminator. You can rename a property with @SerialName annotation."));
            }
        }
        return true;
    }

    public void encodeEnum(p enumDescriptor, int i10) {
        s.g(enumDescriptor, "enumDescriptor");
        SavedStateWriter.m7269putIntimpl(SavedStateWriter.m7252constructorimpl(this.savedState), this.key, i10);
    }

    @Override // sa.b, sa.f
    public void encodeFloat(float f) {
        SavedStateWriter.m7267putFloatimpl(SavedStateWriter.m7252constructorimpl(this.savedState), this.key, f);
    }

    @Override // sa.b, sa.f
    public void encodeInt(int i10) {
        SavedStateWriter.m7269putIntimpl(SavedStateWriter.m7252constructorimpl(this.savedState), this.key, i10);
    }

    @Override // sa.b, sa.f
    public void encodeLong(long j10) {
        SavedStateWriter.m7273putLongimpl(SavedStateWriter.m7252constructorimpl(this.savedState), this.key, j10);
    }

    @Override // sa.b, sa.f
    public void encodeNull() {
        SavedStateWriter.m7275putNullimpl(SavedStateWriter.m7252constructorimpl(this.savedState), this.key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sa.b, sa.f
    public <T> void encodeSerializableValue(i serializer, T t2) {
        s.g(serializer, "serializer");
        if (SavedStateEncoder_androidKt.encodeFormatSpecificTypesOnPlatform(this, serializer, t2)) {
            return;
        }
        p descriptor = serializer.getDescriptor();
        if (s.b(descriptor, SavedStateCodecUtilsKt.getIntListDescriptor())) {
            Bundle bundleM7252constructorimpl = SavedStateWriter.m7252constructorimpl(this.savedState);
            String str = this.key;
            s.e(t2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Int>");
            SavedStateWriter.m7271putIntListimpl(bundleM7252constructorimpl, str, (List) t2);
            return;
        }
        if (s.b(descriptor, SavedStateCodecUtilsKt.getStringListDescriptor())) {
            Bundle bundleM7252constructorimpl2 = SavedStateWriter.m7252constructorimpl(this.savedState);
            String str2 = this.key;
            s.e(t2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            SavedStateWriter.m7287putStringListimpl(bundleM7252constructorimpl2, str2, (List) t2);
            return;
        }
        if (s.b(descriptor, SavedStateCodecUtilsKt.getBooleanArrayDescriptor())) {
            Bundle bundleM7252constructorimpl3 = SavedStateWriter.m7252constructorimpl(this.savedState);
            String str3 = this.key;
            s.e(t2, "null cannot be cast to non-null type kotlin.BooleanArray");
            SavedStateWriter.m7259putBooleanArrayimpl(bundleM7252constructorimpl3, str3, (boolean[]) t2);
            return;
        }
        if (s.b(descriptor, SavedStateCodecUtilsKt.getCharArrayDescriptor())) {
            Bundle bundleM7252constructorimpl4 = SavedStateWriter.m7252constructorimpl(this.savedState);
            String str4 = this.key;
            s.e(t2, "null cannot be cast to non-null type kotlin.CharArray");
            SavedStateWriter.m7261putCharArrayimpl(bundleM7252constructorimpl4, str4, (char[]) t2);
            return;
        }
        if (s.b(descriptor, SavedStateCodecUtilsKt.getDoubleArrayDescriptor())) {
            Bundle bundleM7252constructorimpl5 = SavedStateWriter.m7252constructorimpl(this.savedState);
            String str5 = this.key;
            s.e(t2, "null cannot be cast to non-null type kotlin.DoubleArray");
            SavedStateWriter.m7266putDoubleArrayimpl(bundleM7252constructorimpl5, str5, (double[]) t2);
            return;
        }
        if (s.b(descriptor, SavedStateCodecUtilsKt.getFloatArrayDescriptor())) {
            Bundle bundleM7252constructorimpl6 = SavedStateWriter.m7252constructorimpl(this.savedState);
            String str6 = this.key;
            s.e(t2, "null cannot be cast to non-null type kotlin.FloatArray");
            SavedStateWriter.m7268putFloatArrayimpl(bundleM7252constructorimpl6, str6, (float[]) t2);
            return;
        }
        if (s.b(descriptor, SavedStateCodecUtilsKt.getIntArrayDescriptor())) {
            Bundle bundleM7252constructorimpl7 = SavedStateWriter.m7252constructorimpl(this.savedState);
            String str7 = this.key;
            s.e(t2, "null cannot be cast to non-null type kotlin.IntArray");
            SavedStateWriter.m7270putIntArrayimpl(bundleM7252constructorimpl7, str7, (int[]) t2);
            return;
        }
        if (s.b(descriptor, SavedStateCodecUtilsKt.getLongArrayDescriptor())) {
            Bundle bundleM7252constructorimpl8 = SavedStateWriter.m7252constructorimpl(this.savedState);
            String str8 = this.key;
            s.e(t2, "null cannot be cast to non-null type kotlin.LongArray");
            SavedStateWriter.m7274putLongArrayimpl(bundleM7252constructorimpl8, str8, (long[]) t2);
            return;
        }
        if (!s.b(descriptor, SavedStateCodecUtilsKt.getStringArrayDescriptor())) {
            serializer.serialize(this, t2);
            return;
        }
        Bundle bundleM7252constructorimpl9 = SavedStateWriter.m7252constructorimpl(this.savedState);
        String str9 = this.key;
        s.e(t2, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
        SavedStateWriter.m7286putStringArrayimpl(bundleM7252constructorimpl9, str9, (String[]) t2);
    }

    @Override // sa.b, sa.f
    public void encodeShort(short s10) {
        SavedStateWriter.m7269putIntimpl(SavedStateWriter.m7252constructorimpl(this.savedState), this.key, s10);
    }

    @Override // sa.b, sa.f
    public void encodeString(String value) {
        s.g(value, "value");
        SavedStateWriter.m7285putStringimpl(SavedStateWriter.m7252constructorimpl(this.savedState), this.key, value);
    }

    public final String getKey$savedstate() {
        return this.key;
    }

    public final Bundle getSavedState$savedstate() {
        return this.savedState;
    }

    @Override // sa.f
    public wa.d getSerializersModule() {
        return this.configuration.getSerializersModule();
    }

    @Override // sa.b, sa.d
    public boolean shouldEncodeElementDefault(p descriptor, int i10) {
        s.g(descriptor, "descriptor");
        return this.configuration.getEncodeDefaults();
    }
}
