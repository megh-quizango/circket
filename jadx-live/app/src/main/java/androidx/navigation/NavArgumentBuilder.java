package androidx.navigation;

import androidx.navigation.NavArgument;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@NavDestinationDsl
public final class NavArgumentBuilder {
    private NavType<?> _type;
    private final NavArgument.Builder builder = new NavArgument.Builder();
    private Object defaultValue;
    private boolean nullable;

    public final NavArgument build() {
        NavArgument navArgumentBuild = this.builder.build();
        s.c(navArgumentBuild, "builder.build()");
        return navArgumentBuild;
    }

    public final Object getDefaultValue() {
        return this.defaultValue;
    }

    public final boolean getNullable() {
        return this.nullable;
    }

    public final NavType<?> getType() {
        NavType<?> navType = this._type;
        if (navType != null) {
            return navType;
        }
        throw new IllegalStateException("NavType has not been set on this builder.");
    }

    public final void setDefaultValue(Object obj) {
        this.defaultValue = obj;
        this.builder.setDefaultValue(obj);
    }

    public final void setNullable(boolean z10) {
        this.nullable = z10;
        this.builder.setIsNullable(z10);
    }

    public final void setType(NavType<?> value) {
        s.h(value, "value");
        this._type = value;
        this.builder.setType(value);
    }
}
