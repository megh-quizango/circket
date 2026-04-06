package androidx.compose.material3;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Stable
public interface NavigationDrawerItemColors {
    @Composable
    State<Color> badgeColor(boolean z10, Composer composer, int i10);

    @Composable
    State<Color> containerColor(boolean z10, Composer composer, int i10);

    @Composable
    State<Color> iconColor(boolean z10, Composer composer, int i10);

    @Composable
    State<Color> textColor(boolean z10, Composer composer, int i10);
}
