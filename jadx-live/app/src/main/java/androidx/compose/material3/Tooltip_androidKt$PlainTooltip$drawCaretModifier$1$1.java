package androidx.compose.material3;

import android.content.res.Configuration;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.unit.Density;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class Tooltip_androidKt$PlainTooltip$drawCaretModifier$1$1 extends t implements e {
    final /* synthetic */ long $caretSize;
    final /* synthetic */ Configuration $configuration;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ Density $density;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Tooltip_androidKt$PlainTooltip$drawCaretModifier$1$1(Density density, Configuration configuration, long j10, long j11) {
        super(2);
        this.$density = density;
        this.$configuration = configuration;
        this.$containerColor = j10;
        this.$caretSize = j11;
    }

    @Override // s9.e
    public final DrawResult invoke(CacheDrawScope cacheDrawScope, LayoutCoordinates layoutCoordinates) {
        return Tooltip_androidKt.m2614drawCaretWithPathJKumZY(cacheDrawScope, CaretType.Plain, this.$density, this.$configuration, this.$containerColor, this.$caretSize, layoutCoordinates);
    }
}
