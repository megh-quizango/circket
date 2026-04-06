package com.bumptech.glide;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements y0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y0.q f1022a;
    public final /* synthetic */ p b;

    public o(p pVar, y0.q qVar) {
        this.b = pVar;
        this.f1022a = qVar;
    }

    @Override // y0.a
    public final void a(boolean z10) {
        if (z10) {
            synchronized (this.b) {
                y0.q qVar = this.f1022a;
                ArrayList arrayListE = f1.q.e(qVar.f4013a);
                int size = arrayListE.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayListE.get(i10);
                    i10++;
                    b1.d dVar = (b1.d) obj;
                    if (!dVar.isComplete() && !dVar.e()) {
                        dVar.clear();
                        if (qVar.c) {
                            qVar.b.add(dVar);
                        } else {
                            dVar.i();
                        }
                    }
                }
            }
        }
    }
}
