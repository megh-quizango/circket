package w;

import android.content.res.AssetManager;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.Nullable;
import e0.e;
import java.util.HashMap;
import x.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class a {
    public final AssetManager d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f3936a = new j();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public String e = ".ttf";

    public a(Drawable.Callback callback, @Nullable r.b bVar) {
        if (callback instanceof View) {
            this.d = ((View) callback).getContext().getAssets();
        } else {
            e.b("LottieDrawable must be inside of a view for images to work.");
            this.d = null;
        }
    }
}
