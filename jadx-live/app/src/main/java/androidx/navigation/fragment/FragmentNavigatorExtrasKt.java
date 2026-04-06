package androidx.navigation.fragment;

import android.view.View;
import androidx.navigation.fragment.FragmentNavigator;
import d9.q;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class FragmentNavigatorExtrasKt {
    public static final FragmentNavigator.Extras FragmentNavigatorExtras(q... sharedElements) {
        s.h(sharedElements, "sharedElements");
        FragmentNavigator.Extras.Builder builder = new FragmentNavigator.Extras.Builder();
        for (q qVar : sharedElements) {
            builder.addSharedElement((View) qVar.f1832j, (String) qVar.k);
        }
        FragmentNavigator.Extras extrasBuild = builder.build();
        s.c(extrasBuild, "FragmentNavigator.Extras…      }\n        }.build()");
        return extrasBuild;
    }
}
