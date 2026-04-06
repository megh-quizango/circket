package j3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.search.SearchBar;
import z2.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2411a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public e(View view, boolean z10) {
        this.b = z10;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i10 = this.f2411a;
        boolean z10 = this.b;
        Object obj = this.c;
        switch (i10) {
            case 0:
                if (!z10) {
                    ((View) obj).setVisibility(4);
                }
                break;
            default:
                k kVar = (k) obj;
                EditText editText = kVar.f4085j;
                k.a(kVar, z10 ? 1.0f : 0.0f);
                editText.setAlpha(1.0f);
                SearchBar searchBar = kVar.p;
                if (searchBar != null) {
                    searchBar.getTextView().setAlpha(1.0f);
                }
                editText.setClipBounds(null);
                ClippableRoundedCornerLayout clippableRoundedCornerLayout = kVar.c;
                clippableRoundedCornerLayout.f1288j = null;
                clippableRoundedCornerLayout.k = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
                clippableRoundedCornerLayout.invalidate();
                if (!z10) {
                    kVar.n.l = null;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f2411a) {
            case 0:
                if (this.b) {
                    ((View) this.c).setVisibility(0);
                }
                break;
            default:
                k.a((k) this.c, this.b ? 0.0f : 1.0f);
                break;
        }
    }

    public e(k kVar, boolean z10) {
        this.c = kVar;
        this.b = z10;
    }
}
