package s0;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import s8.i6;
import s8.n6;
import s8.u6;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class m0 implements i6, u.b, y0.h, y0.g, y0.p, y0.n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3157j;

    public /* synthetic */ m0(int i10) {
        this.f3157j = i10;
    }

    @Override // y0.h
    public void a(y0.j jVar) {
    }

    @Override // u.b
    public boolean b(float f) {
        throw new IllegalStateException("not implemented");
    }

    @Override // u.b
    public f0.a c() {
        throw new IllegalStateException("not implemented");
    }

    @Override // s8.i6
    public n6 call() {
        return new u6(16);
    }

    @Override // u.b
    public boolean d(float f) {
        return false;
    }

    @Override // y0.g
    public void e(FragmentActivity fragmentActivity) {
    }

    @Override // y0.h
    public void f(y0.j jVar) {
        jVar.onStart();
    }

    @Override // u.b
    public float g() {
        return 0.0f;
    }

    @Override // u.b
    public float h() {
        return 1.0f;
    }

    public float i(float f) {
        return 1.0f;
    }

    @Override // u.b
    public boolean isEmpty() {
        return true;
    }

    public m0(y0.l lVar, FragmentManager fragmentManager) {
        this.f3157j = 11;
    }
}
