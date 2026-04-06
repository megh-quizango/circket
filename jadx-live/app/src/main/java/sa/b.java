package sa;

import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.s;
import pa.h;
import pa.i;
import ra.p;
import ta.o0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b implements f, d {
    @Override // sa.f
    public d beginCollection(p descriptor, int i10) {
        s.g(descriptor, "descriptor");
        return beginStructure(descriptor);
    }

    @Override // sa.f
    public d beginStructure(p descriptor) {
        s.g(descriptor, "descriptor");
        return this;
    }

    @Override // sa.f
    public void encodeBoolean(boolean z10) {
        encodeValue(Boolean.valueOf(z10));
    }

    @Override // sa.d
    public final void encodeBooleanElement(p descriptor, int i10, boolean z10) {
        s.g(descriptor, "descriptor");
        if (encodeElement(descriptor, i10)) {
            encodeBoolean(z10);
        }
    }

    @Override // sa.f
    public void encodeByte(byte b) {
        encodeValue(Byte.valueOf(b));
    }

    @Override // sa.d
    public final void encodeByteElement(p descriptor, int i10, byte b) {
        s.g(descriptor, "descriptor");
        if (encodeElement(descriptor, i10)) {
            encodeByte(b);
        }
    }

    @Override // sa.f
    public void encodeChar(char c) {
        encodeValue(Character.valueOf(c));
    }

    @Override // sa.d
    public final void encodeCharElement(p descriptor, int i10, char c) {
        s.g(descriptor, "descriptor");
        if (encodeElement(descriptor, i10)) {
            encodeChar(c);
        }
    }

    @Override // sa.f
    public void encodeDouble(double d) {
        encodeValue(Double.valueOf(d));
    }

    @Override // sa.d
    public final void encodeDoubleElement(p descriptor, int i10, double d) {
        s.g(descriptor, "descriptor");
        if (encodeElement(descriptor, i10)) {
            encodeDouble(d);
        }
    }

    public boolean encodeElement(p descriptor, int i10) {
        s.g(descriptor, "descriptor");
        return true;
    }

    @Override // sa.f
    public void encodeFloat(float f) {
        encodeValue(Float.valueOf(f));
    }

    @Override // sa.d
    public final void encodeFloatElement(p descriptor, int i10, float f) {
        s.g(descriptor, "descriptor");
        if (encodeElement(descriptor, i10)) {
            encodeFloat(f);
        }
    }

    @Override // sa.f
    public f encodeInline(p descriptor) {
        s.g(descriptor, "descriptor");
        return this;
    }

    @Override // sa.d
    public final f encodeInlineElement(p descriptor, int i10) {
        s.g(descriptor, "descriptor");
        return encodeElement(descriptor, i10) ? encodeInline(descriptor.g(i10)) : o0.f3690a;
    }

    @Override // sa.f
    public void encodeInt(int i10) {
        encodeValue(Integer.valueOf(i10));
    }

    @Override // sa.d
    public final void encodeIntElement(p descriptor, int i10, int i11) {
        s.g(descriptor, "descriptor");
        if (encodeElement(descriptor, i10)) {
            encodeInt(i11);
        }
    }

    @Override // sa.f
    public void encodeLong(long j10) {
        encodeValue(Long.valueOf(j10));
    }

    @Override // sa.d
    public final void encodeLongElement(p descriptor, int i10, long j10) {
        s.g(descriptor, "descriptor");
        if (encodeElement(descriptor, i10)) {
            encodeLong(j10);
        }
    }

    @Override // sa.f
    public void encodeNotNullMark() {
    }

    @Override // sa.f
    public void encodeNull() {
        throw new h("'null' is not supported by default");
    }

    @Override // sa.d
    public <T> void encodeNullableSerializableElement(p descriptor, int i10, i serializer, T t2) {
        s.g(descriptor, "descriptor");
        s.g(serializer, "serializer");
        if (encodeElement(descriptor, i10)) {
            encodeNullableSerializableValue(serializer, t2);
        }
    }

    public <T> void encodeNullableSerializableValue(i serializer, T t2) {
        s.g(serializer, "serializer");
        if (serializer.getDescriptor().b()) {
            encodeSerializableValue(serializer, t2);
        } else if (t2 == null) {
            encodeNull();
        } else {
            encodeNotNullMark();
            encodeSerializableValue(serializer, t2);
        }
    }

    @Override // sa.d
    public <T> void encodeSerializableElement(p descriptor, int i10, i serializer, T t2) {
        s.g(descriptor, "descriptor");
        s.g(serializer, "serializer");
        if (encodeElement(descriptor, i10)) {
            encodeSerializableValue(serializer, t2);
        }
    }

    @Override // sa.f
    public void encodeSerializableValue(i serializer, Object obj) {
        s.g(serializer, "serializer");
        serializer.serialize(this, obj);
    }

    @Override // sa.f
    public void encodeShort(short s10) {
        encodeValue(Short.valueOf(s10));
    }

    @Override // sa.d
    public final void encodeShortElement(p descriptor, int i10, short s10) {
        s.g(descriptor, "descriptor");
        if (encodeElement(descriptor, i10)) {
            encodeShort(s10);
        }
    }

    @Override // sa.f
    public void encodeString(String value) {
        s.g(value, "value");
        encodeValue(value);
    }

    @Override // sa.d
    public final void encodeStringElement(p descriptor, int i10, String value) {
        s.g(descriptor, "descriptor");
        s.g(value, "value");
        if (encodeElement(descriptor, i10)) {
            encodeString(value);
        }
    }

    public void encodeValue(Object value) {
        s.g(value, "value");
        throw new h("Non-serializable " + m0.a(value.getClass()) + " is not supported by " + m0.a(getClass()) + " encoder");
    }

    @Override // sa.d
    public void endStructure(p descriptor) {
        s.g(descriptor, "descriptor");
    }

    public boolean shouldEncodeElementDefault(p descriptor, int i10) {
        s.g(descriptor, "descriptor");
        return true;
    }
}
