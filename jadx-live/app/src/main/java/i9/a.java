package i9;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements h {
    private final i key;

    public a(i key) {
        s.g(key, "key");
        this.key = key;
    }

    @Override // i9.j
    public /* bridge */ <R> R fold(R r10, s9.e eVar) {
        return (R) com.bumptech.glide.d.G(this, r10, eVar);
    }

    @Override // i9.j
    public /* bridge */ <E extends h> E get(i iVar) {
        return (E) com.bumptech.glide.d.I(this, iVar);
    }

    @Override // i9.h
    public i getKey() {
        return this.key;
    }

    @Override // i9.j
    public /* bridge */ j minusKey(i iVar) {
        return com.bumptech.glide.d.c0(this, iVar);
    }

    @Override // i9.j
    public /* bridge */ j plus(j jVar) {
        return com.bumptech.glide.d.e0(jVar, this);
    }
}
