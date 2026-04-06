package sa;

import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.s;
import pa.h;
import ra.p;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements e, c {
    public static /* synthetic */ Object decodeSerializableValue$default(a aVar, pa.a aVar2, Object obj, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeSerializableValue");
        }
        if ((i10 & 2) != 0) {
            obj = null;
        }
        return aVar.decodeSerializableValue(aVar2, obj);
    }

    @Override // sa.e
    public c beginStructure(p descriptor) {
        s.g(descriptor, "descriptor");
        return this;
    }

    @Override // sa.e
    public boolean decodeBoolean() {
        Object objDecodeValue = decodeValue();
        s.e(objDecodeValue, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objDecodeValue).booleanValue();
    }

    @Override // sa.c
    public final boolean decodeBooleanElement(p descriptor, int i10) {
        s.g(descriptor, "descriptor");
        return decodeBoolean();
    }

    @Override // sa.e
    public byte decodeByte() {
        Object objDecodeValue = decodeValue();
        s.e(objDecodeValue, "null cannot be cast to non-null type kotlin.Byte");
        return ((Byte) objDecodeValue).byteValue();
    }

    @Override // sa.c
    public final byte decodeByteElement(p descriptor, int i10) {
        s.g(descriptor, "descriptor");
        return decodeByte();
    }

    @Override // sa.e
    public char decodeChar() {
        Object objDecodeValue = decodeValue();
        s.e(objDecodeValue, "null cannot be cast to non-null type kotlin.Char");
        return ((Character) objDecodeValue).charValue();
    }

    @Override // sa.c
    public final char decodeCharElement(p descriptor, int i10) {
        s.g(descriptor, "descriptor");
        return decodeChar();
    }

    @Override // sa.c
    public int decodeCollectionSize(p descriptor) {
        s.g(descriptor, "descriptor");
        return -1;
    }

    @Override // sa.e
    public double decodeDouble() {
        Object objDecodeValue = decodeValue();
        s.e(objDecodeValue, "null cannot be cast to non-null type kotlin.Double");
        return ((Double) objDecodeValue).doubleValue();
    }

    @Override // sa.c
    public final double decodeDoubleElement(p descriptor, int i10) {
        s.g(descriptor, "descriptor");
        return decodeDouble();
    }

    public int decodeEnum(p enumDescriptor) {
        s.g(enumDescriptor, "enumDescriptor");
        Object objDecodeValue = decodeValue();
        s.e(objDecodeValue, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objDecodeValue).intValue();
    }

    @Override // sa.e
    public float decodeFloat() {
        Object objDecodeValue = decodeValue();
        s.e(objDecodeValue, "null cannot be cast to non-null type kotlin.Float");
        return ((Float) objDecodeValue).floatValue();
    }

    @Override // sa.c
    public final float decodeFloatElement(p descriptor, int i10) {
        s.g(descriptor, "descriptor");
        return decodeFloat();
    }

    @Override // sa.e
    public e decodeInline(p descriptor) {
        s.g(descriptor, "descriptor");
        return this;
    }

    @Override // sa.c
    public e decodeInlineElement(p descriptor, int i10) {
        s.g(descriptor, "descriptor");
        return decodeInline(descriptor.g(i10));
    }

    @Override // sa.e
    public int decodeInt() {
        Object objDecodeValue = decodeValue();
        s.e(objDecodeValue, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objDecodeValue).intValue();
    }

    @Override // sa.c
    public final int decodeIntElement(p descriptor, int i10) {
        s.g(descriptor, "descriptor");
        return decodeInt();
    }

    @Override // sa.e
    public long decodeLong() {
        Object objDecodeValue = decodeValue();
        s.e(objDecodeValue, "null cannot be cast to non-null type kotlin.Long");
        return ((Long) objDecodeValue).longValue();
    }

    @Override // sa.c
    public final long decodeLongElement(p descriptor, int i10) {
        s.g(descriptor, "descriptor");
        return decodeLong();
    }

    @Override // sa.e
    public boolean decodeNotNullMark() {
        return true;
    }

    @Override // sa.e
    public Void decodeNull() {
        return null;
    }

    @Override // sa.c
    public final <T> T decodeNullableSerializableElement(p descriptor, int i10, pa.a deserializer, T t2) {
        s.g(descriptor, "descriptor");
        s.g(deserializer, "deserializer");
        return (deserializer.getDescriptor().b() || decodeNotNullMark()) ? (T) decodeSerializableValue(deserializer, t2) : (T) decodeNull();
    }

    public <T> T decodeNullableSerializableValue(pa.a deserializer) {
        s.g(deserializer, "deserializer");
        return (deserializer.getDescriptor().b() || decodeNotNullMark()) ? (T) decodeSerializableValue(deserializer) : (T) decodeNull();
    }

    @Override // sa.c
    public boolean decodeSequentially() {
        return false;
    }

    @Override // sa.c
    public <T> T decodeSerializableElement(p descriptor, int i10, pa.a deserializer, T t2) {
        s.g(descriptor, "descriptor");
        s.g(deserializer, "deserializer");
        return (T) decodeSerializableValue(deserializer, t2);
    }

    @Override // sa.e
    public <T> T decodeSerializableValue(pa.a deserializer) {
        s.g(deserializer, "deserializer");
        return (T) deserializer.deserialize(this);
    }

    @Override // sa.e
    public short decodeShort() {
        Object objDecodeValue = decodeValue();
        s.e(objDecodeValue, "null cannot be cast to non-null type kotlin.Short");
        return ((Short) objDecodeValue).shortValue();
    }

    @Override // sa.c
    public final short decodeShortElement(p descriptor, int i10) {
        s.g(descriptor, "descriptor");
        return decodeShort();
    }

    @Override // sa.e
    public String decodeString() {
        Object objDecodeValue = decodeValue();
        s.e(objDecodeValue, "null cannot be cast to non-null type kotlin.String");
        return (String) objDecodeValue;
    }

    @Override // sa.c
    public final String decodeStringElement(p descriptor, int i10) {
        s.g(descriptor, "descriptor");
        return decodeString();
    }

    public Object decodeValue() {
        throw new h(m0.a(getClass()) + " can't retrieve untyped values");
    }

    @Override // sa.c
    public void endStructure(p descriptor) {
        s.g(descriptor, "descriptor");
    }

    public <T> T decodeSerializableValue(pa.a deserializer, T t2) {
        s.g(deserializer, "deserializer");
        return (T) decodeSerializableValue(deserializer);
    }
}
