package ta;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class j1 implements sa.e, sa.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f3680a = new ArrayList();
    public boolean b;

    public boolean b(Object obj) {
        m();
        throw null;
    }

    @Override // sa.e
    public sa.c beginStructure(ra.p descriptor) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        return this;
    }

    public byte c(Object obj) {
        m();
        throw null;
    }

    public char d(Object obj) {
        m();
        throw null;
    }

    @Override // sa.e
    public final boolean decodeBoolean() {
        return b(o());
    }

    @Override // sa.c
    public final boolean decodeBooleanElement(ra.p descriptor, int i10) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        return b(n(descriptor, i10));
    }

    @Override // sa.e
    public final byte decodeByte() {
        return c(o());
    }

    @Override // sa.c
    public final byte decodeByteElement(ra.p descriptor, int i10) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        return c(n(descriptor, i10));
    }

    @Override // sa.e
    public final char decodeChar() {
        return d(o());
    }

    @Override // sa.c
    public final char decodeCharElement(ra.p descriptor, int i10) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        return d(n(descriptor, i10));
    }

    @Override // sa.c
    public final int decodeCollectionSize(ra.p descriptor) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        return -1;
    }

    @Override // sa.e
    public final double decodeDouble() {
        return e(o());
    }

    @Override // sa.c
    public final double decodeDoubleElement(ra.p descriptor, int i10) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        return e(n(descriptor, i10));
    }

    @Override // sa.e
    public final float decodeFloat() {
        return f(o());
    }

    @Override // sa.c
    public final float decodeFloatElement(ra.p descriptor, int i10) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        return f(n(descriptor, i10));
    }

    @Override // sa.e
    public sa.e decodeInline(ra.p descriptor) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        return g(o(), descriptor);
    }

    @Override // sa.c
    public final sa.e decodeInlineElement(ra.p descriptor, int i10) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        return g(n(descriptor, i10), ((h0) descriptor).g(i10));
    }

    @Override // sa.e
    public final int decodeInt() {
        return h(o());
    }

    @Override // sa.c
    public final int decodeIntElement(ra.p descriptor, int i10) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        return h(n(descriptor, i10));
    }

    @Override // sa.e
    public final long decodeLong() {
        return i(o());
    }

    @Override // sa.c
    public final long decodeLongElement(ra.p descriptor, int i10) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        return i(n(descriptor, i10));
    }

    @Override // sa.e
    public boolean decodeNotNullMark() {
        Object objI = e9.m0.I(this.f3680a);
        if (objI == null) {
            return false;
        }
        return j(objI);
    }

    @Override // sa.e
    public final Void decodeNull() {
        return null;
    }

    @Override // sa.c
    public final Object decodeNullableSerializableElement(ra.p descriptor, int i10, pa.a deserializer, Object obj) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        kotlin.jvm.internal.s.g(deserializer, "deserializer");
        this.f3680a.add(n(descriptor, i10));
        Object objDecodeSerializableValue = (deserializer.getDescriptor().b() || decodeNotNullMark()) ? decodeSerializableValue(deserializer) : null;
        if (!this.b) {
            o();
        }
        this.b = false;
        return objDecodeSerializableValue;
    }

    @Override // sa.c
    public final boolean decodeSequentially() {
        return false;
    }

    @Override // sa.c
    public final Object decodeSerializableElement(ra.p descriptor, int i10, pa.a deserializer, Object obj) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        kotlin.jvm.internal.s.g(deserializer, "deserializer");
        this.f3680a.add(n(descriptor, i10));
        kotlin.jvm.internal.s.g(deserializer, "deserializer");
        Object objDecodeSerializableValue = decodeSerializableValue(deserializer);
        if (!this.b) {
            o();
        }
        this.b = false;
        return objDecodeSerializableValue;
    }

    @Override // sa.e
    public Object decodeSerializableValue(pa.a deserializer) {
        kotlin.jvm.internal.s.g(deserializer, "deserializer");
        return deserializer.deserialize(this);
    }

    @Override // sa.e
    public final short decodeShort() {
        return k(o());
    }

    @Override // sa.c
    public final short decodeShortElement(ra.p descriptor, int i10) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        return k(n(descriptor, i10));
    }

    @Override // sa.e
    public final String decodeString() {
        return l(o());
    }

    @Override // sa.c
    public final String decodeStringElement(ra.p descriptor, int i10) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        return l(n(descriptor, i10));
    }

    public double e(Object obj) {
        m();
        throw null;
    }

    @Override // sa.c
    public void endStructure(ra.p descriptor) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
    }

    public float f(Object obj) {
        m();
        throw null;
    }

    public sa.e g(Object obj, ra.p inlineDescriptor) {
        kotlin.jvm.internal.s.g(inlineDescriptor, "inlineDescriptor");
        this.f3680a.add(obj);
        return this;
    }

    @Override // sa.c
    public wa.d getSerializersModule() {
        return wa.h.f3961a;
    }

    public int h(Object obj) {
        m();
        throw null;
    }

    public long i(Object obj) {
        m();
        throw null;
    }

    public boolean j(Object obj) {
        return true;
    }

    public short k(Object obj) {
        m();
        throw null;
    }

    public String l(Object obj) {
        m();
        throw null;
    }

    public final void m() {
        throw new pa.h(kotlin.jvm.internal.m0.a(getClass()) + " can't retrieve untyped values");
    }

    public abstract String n(ra.p pVar, int i10);

    public final Object o() {
        ArrayList arrayList = this.f3680a;
        Object objRemove = arrayList.remove(e9.d0.h(arrayList));
        this.b = true;
        return objRemove;
    }
}
