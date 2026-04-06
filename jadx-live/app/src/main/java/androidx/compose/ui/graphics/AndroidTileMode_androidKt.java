package androidx.compose.ui.graphics;

import android.graphics.Shader;
import android.os.Build;
import androidx.compose.ui.graphics.TileMode;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidTileMode_androidKt {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Shader.TileMode.values().length];
            try {
                iArr[Shader.TileMode.CLAMP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Shader.TileMode.MIRROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Shader.TileMode.REPEAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: isSupported-0vamqd0, reason: not valid java name */
    public static final boolean m4035isSupported0vamqd0(int i10) {
        return Build.VERSION.SDK_INT >= 31 || !TileMode.m4517equalsimpl0(i10, TileMode.Companion.m4522getDecal3opZhB0());
    }

    /* JADX INFO: renamed from: toAndroidTileMode-0vamqd0, reason: not valid java name */
    public static final Shader.TileMode m4036toAndroidTileMode0vamqd0(int i10) {
        TileMode.Companion companion = TileMode.Companion;
        return TileMode.m4517equalsimpl0(i10, companion.m4521getClamp3opZhB0()) ? Shader.TileMode.CLAMP : TileMode.m4517equalsimpl0(i10, companion.m4524getRepeated3opZhB0()) ? Shader.TileMode.REPEAT : TileMode.m4517equalsimpl0(i10, companion.m4523getMirror3opZhB0()) ? Shader.TileMode.MIRROR : TileMode.m4517equalsimpl0(i10, companion.m4522getDecal3opZhB0()) ? Build.VERSION.SDK_INT >= 31 ? TileModeVerificationHelper.INSTANCE.getFrameworkTileModeDecal() : Shader.TileMode.CLAMP : Shader.TileMode.CLAMP;
    }

    public static final int toComposeTileMode(Shader.TileMode tileMode) {
        int i10 = WhenMappings.$EnumSwitchMapping$0[tileMode.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? (Build.VERSION.SDK_INT < 31 || tileMode != Shader.TileMode.DECAL) ? TileMode.Companion.m4521getClamp3opZhB0() : TileModeVerificationHelper.INSTANCE.m4525getComposeTileModeDecal3opZhB0() : TileMode.Companion.m4524getRepeated3opZhB0() : TileMode.Companion.m4523getMirror3opZhB0() : TileMode.Companion.m4521getClamp3opZhB0();
    }
}
