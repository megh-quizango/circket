package androidx.savedstate.serialization;

import android.os.Bundle;
import androidx.savedstate.SavedStateReader;
import kotlin.jvm.internal.s;
import ra.p;
import ra.w;
import ra.x;
import sa.a;
import sa.c;
import wa.d;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SavedStateDecoder extends a {
    private final SavedStateConfiguration configuration;
    private int index;
    private String key;
    private final Bundle savedState;

    public SavedStateDecoder(Bundle savedState, SavedStateConfiguration configuration) {
        s.g(savedState, "savedState");
        s.g(configuration, "configuration");
        this.savedState = savedState;
        this.configuration = configuration;
        this.key = "";
    }

    @Override // sa.a, sa.e
    public c beginStructure(p descriptor) {
        s.g(descriptor, "descriptor");
        return s.b(this.key, "") ? this : new SavedStateDecoder(SavedStateReader.m7223getSavedStateimpl(SavedStateReader.m7166constructorimpl(this.savedState), this.key), this.configuration);
    }

    @Override // sa.a, sa.e
    public boolean decodeBoolean() {
        return SavedStateReader.m7175getBooleanimpl(SavedStateReader.m7166constructorimpl(this.savedState), this.key);
    }

    @Override // sa.a, sa.e
    public byte decodeByte() {
        return (byte) SavedStateReader.m7197getIntimpl(SavedStateReader.m7166constructorimpl(this.savedState), this.key);
    }

    @Override // sa.a, sa.e
    public char decodeChar() {
        return SavedStateReader.m7179getCharimpl(SavedStateReader.m7166constructorimpl(this.savedState), this.key);
    }

    @Override // sa.a, sa.e
    public double decodeDouble() {
        return SavedStateReader.m7189getDoubleimpl(SavedStateReader.m7166constructorimpl(this.savedState), this.key);
    }

    @Override // sa.c
    public int decodeElementIndex(p descriptor) {
        String strE;
        s.g(descriptor, "descriptor");
        int iM7246sizeimpl = (s.b(descriptor.getKind(), w.f3135a) || s.b(descriptor.getKind(), x.f3136a)) ? SavedStateReader.m7246sizeimpl(SavedStateReader.m7166constructorimpl(this.savedState)) : descriptor.d();
        while (true) {
            int i10 = this.index;
            if (i10 >= iM7246sizeimpl) {
                return -1;
            }
            strE = descriptor.e(i10);
            if (!descriptor.i(this.index) || SavedStateReader.m7167containsimpl(SavedStateReader.m7166constructorimpl(this.savedState), strE)) {
                break;
            }
            this.index++;
        }
        this.key = strE;
        int i11 = this.index;
        this.index = i11 + 1;
        return i11;
    }

    @Override // sa.a
    public int decodeEnum(p enumDescriptor) {
        s.g(enumDescriptor, "enumDescriptor");
        return SavedStateReader.m7197getIntimpl(SavedStateReader.m7166constructorimpl(this.savedState), this.key);
    }

    @Override // sa.a, sa.e
    public float decodeFloat() {
        return SavedStateReader.m7193getFloatimpl(SavedStateReader.m7166constructorimpl(this.savedState), this.key);
    }

    @Override // sa.a, sa.e
    public int decodeInt() {
        return SavedStateReader.m7197getIntimpl(SavedStateReader.m7166constructorimpl(this.savedState), this.key);
    }

    @Override // sa.a, sa.e
    public long decodeLong() {
        return SavedStateReader.m7207getLongimpl(SavedStateReader.m7166constructorimpl(this.savedState), this.key);
    }

    @Override // sa.a, sa.e
    public boolean decodeNotNullMark() {
        return !SavedStateReader.m7245isNullimpl(SavedStateReader.m7166constructorimpl(this.savedState), this.key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sa.a, sa.e
    public <T> T decodeSerializableValue(pa.a deserializer) {
        s.g(deserializer, "deserializer");
        T t2 = (T) SavedStateDecoder_androidKt.decodeFormatSpecificTypesOnPlatform(this, deserializer);
        if (t2 != null) {
            return t2;
        }
        p descriptor = deserializer.getDescriptor();
        return s.b(descriptor, SavedStateCodecUtilsKt.getIntListDescriptor()) ? (T) SavedStateReader.m7200getIntListimpl(SavedStateReader.m7166constructorimpl(this.savedState), this.key) : s.b(descriptor, SavedStateCodecUtilsKt.getStringListDescriptor()) ? (T) SavedStateReader.m7240getStringListimpl(SavedStateReader.m7166constructorimpl(this.savedState), this.key) : s.b(descriptor, SavedStateCodecUtilsKt.getBooleanArrayDescriptor()) ? (T) SavedStateReader.m7176getBooleanArrayimpl(SavedStateReader.m7166constructorimpl(this.savedState), this.key) : s.b(descriptor, SavedStateCodecUtilsKt.getCharArrayDescriptor()) ? (T) SavedStateReader.m7180getCharArrayimpl(SavedStateReader.m7166constructorimpl(this.savedState), this.key) : s.b(descriptor, SavedStateCodecUtilsKt.getDoubleArrayDescriptor()) ? (T) SavedStateReader.m7190getDoubleArrayimpl(SavedStateReader.m7166constructorimpl(this.savedState), this.key) : s.b(descriptor, SavedStateCodecUtilsKt.getFloatArrayDescriptor()) ? (T) SavedStateReader.m7194getFloatArrayimpl(SavedStateReader.m7166constructorimpl(this.savedState), this.key) : s.b(descriptor, SavedStateCodecUtilsKt.getIntArrayDescriptor()) ? (T) SavedStateReader.m7198getIntArrayimpl(SavedStateReader.m7166constructorimpl(this.savedState), this.key) : s.b(descriptor, SavedStateCodecUtilsKt.getLongArrayDescriptor()) ? (T) SavedStateReader.m7208getLongArrayimpl(SavedStateReader.m7166constructorimpl(this.savedState), this.key) : s.b(descriptor, SavedStateCodecUtilsKt.getStringArrayDescriptor()) ? (T) SavedStateReader.m7238getStringArrayimpl(SavedStateReader.m7166constructorimpl(this.savedState), this.key) : (T) super.decodeSerializableValue(deserializer);
    }

    @Override // sa.a, sa.e
    public short decodeShort() {
        return (short) SavedStateReader.m7197getIntimpl(SavedStateReader.m7166constructorimpl(this.savedState), this.key);
    }

    @Override // sa.a, sa.e
    public String decodeString() {
        return SavedStateReader.m7237getStringimpl(SavedStateReader.m7166constructorimpl(this.savedState), this.key);
    }

    public final String getKey$savedstate() {
        return this.key;
    }

    public final Bundle getSavedState$savedstate() {
        return this.savedState;
    }

    @Override // sa.c
    public d getSerializersModule() {
        return this.configuration.getSerializersModule();
    }
}
