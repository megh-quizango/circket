package com.bumptech.glide.load.data;

import java.io.InputStream;
import s0.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f0 f1018j;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m0.b f1019a;

        public a(m0.b bVar) {
            this.f1019a = bVar;
        }

        @Override // com.bumptech.glide.load.data.f
        public final Class a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.f
        public final g b(Object obj) {
            return new o((InputStream) obj, this.f1019a);
        }
    }

    public o(InputStream inputStream, m0.b bVar) {
        f0 f0Var = new f0(inputStream, bVar);
        this.f1018j = f0Var;
        f0Var.mark(5242880);
    }

    @Override // com.bumptech.glide.load.data.g
    public final Object a() {
        f0 f0Var = this.f1018j;
        f0Var.reset();
        return f0Var;
    }

    @Override // com.bumptech.glide.load.data.g
    public final void b() {
        this.f1018j.release();
    }
}
