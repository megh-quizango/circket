package com.bumptech.glide;

import d1.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class q implements Cloneable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a.C0226a f1029j = d1.a.f1782a;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final q clone() {
        try {
            return (q) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof q) {
            return f1.q.b(this.f1029j, ((q) obj).f1029j);
        }
        return false;
    }

    public int hashCode() {
        a.C0226a c0226a = this.f1029j;
        if (c0226a != null) {
            return c0226a.hashCode();
        }
        return 0;
    }
}
