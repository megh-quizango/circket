.class final Landroidx/compose/material3/ListItemKt$ListItem$3;
.super Lkotlin/jvm/internal/t;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/ListItemKt;->ListItem-HXNGIdc(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/e;Ls9/e;Ls9/e;Landroidx/compose/material3/ListItemColors;FFLandroidx/compose/runtime/Composer;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/t;",
        "Ls9/e;"
    }
.end annotation


# instance fields
.field final synthetic $$changed:I

.field final synthetic $$default:I

.field final synthetic $colors:Landroidx/compose/material3/ListItemColors;

.field final synthetic $headlineContent:Ls9/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/e;"
        }
    .end annotation
.end field

.field final synthetic $leadingContent:Ls9/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/e;"
        }
    .end annotation
.end field

.field final synthetic $modifier:Landroidx/compose/ui/Modifier;

.field final synthetic $overlineContent:Ls9/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/e;"
        }
    .end annotation
.end field

.field final synthetic $shadowElevation:F

.field final synthetic $supportingContent:Ls9/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/e;"
        }
    .end annotation
.end field

.field final synthetic $tonalElevation:F

.field final synthetic $trailingContent:Ls9/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/e;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/e;Ls9/e;Ls9/e;Landroidx/compose/material3/ListItemColors;FFII)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/e;",
            "Landroidx/compose/ui/Modifier;",
            "Ls9/e;",
            "Ls9/e;",
            "Ls9/e;",
            "Ls9/e;",
            "Landroidx/compose/material3/ListItemColors;",
            "FFII)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/compose/material3/ListItemKt$ListItem$3;->$headlineContent:Ls9/e;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/compose/material3/ListItemKt$ListItem$3;->$modifier:Landroidx/compose/ui/Modifier;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/compose/material3/ListItemKt$ListItem$3;->$overlineContent:Ls9/e;

    .line 6
    .line 7
    iput-object p4, p0, Landroidx/compose/material3/ListItemKt$ListItem$3;->$supportingContent:Ls9/e;

    .line 8
    .line 9
    iput-object p5, p0, Landroidx/compose/material3/ListItemKt$ListItem$3;->$leadingContent:Ls9/e;

    .line 10
    .line 11
    iput-object p6, p0, Landroidx/compose/material3/ListItemKt$ListItem$3;->$trailingContent:Ls9/e;

    .line 12
    .line 13
    iput-object p7, p0, Landroidx/compose/material3/ListItemKt$ListItem$3;->$colors:Landroidx/compose/material3/ListItemColors;

    .line 14
    .line 15
    iput p8, p0, Landroidx/compose/material3/ListItemKt$ListItem$3;->$tonalElevation:F

    .line 16
    .line 17
    iput p9, p0, Landroidx/compose/material3/ListItemKt$ListItem$3;->$shadowElevation:F

    .line 18
    .line 19
    iput p10, p0, Landroidx/compose/material3/ListItemKt$ListItem$3;->$$changed:I

    .line 20
    .line 21
    iput p11, p0, Landroidx/compose/material3/ListItemKt$ListItem$3;->$$default:I

    .line 22
    .line 23
    const/4 p1, 0x2

    .line 24
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/t;-><init>(I)V

    .line 25
    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroidx/compose/runtime/Composer;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/ListItemKt$ListItem$3;->invoke(Landroidx/compose/runtime/Composer;I)V

    sget-object p1, Ld9/r0;->a:Ld9/r0;

    return-object p1
.end method

.method public final invoke(Landroidx/compose/runtime/Composer;I)V
    .locals 12

    .line 2
    iget-object v0, p0, Landroidx/compose/material3/ListItemKt$ListItem$3;->$headlineContent:Ls9/e;

    iget-object v1, p0, Landroidx/compose/material3/ListItemKt$ListItem$3;->$modifier:Landroidx/compose/ui/Modifier;

    iget-object v2, p0, Landroidx/compose/material3/ListItemKt$ListItem$3;->$overlineContent:Ls9/e;

    iget-object v3, p0, Landroidx/compose/material3/ListItemKt$ListItem$3;->$supportingContent:Ls9/e;

    iget-object v4, p0, Landroidx/compose/material3/ListItemKt$ListItem$3;->$leadingContent:Ls9/e;

    iget-object v5, p0, Landroidx/compose/material3/ListItemKt$ListItem$3;->$trailingContent:Ls9/e;

    iget-object v6, p0, Landroidx/compose/material3/ListItemKt$ListItem$3;->$colors:Landroidx/compose/material3/ListItemColors;

    iget v7, p0, Landroidx/compose/material3/ListItemKt$ListItem$3;->$tonalElevation:F

    iget v8, p0, Landroidx/compose/material3/ListItemKt$ListItem$3;->$shadowElevation:F

    iget p2, p0, Landroidx/compose/material3/ListItemKt$ListItem$3;->$$changed:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, Landroidx/compose/runtime/RecomposeScopeImplKt;->updateChangedFlags(I)I

    move-result v10

    iget v11, p0, Landroidx/compose/material3/ListItemKt$ListItem$3;->$$default:I

    move-object v9, p1

    invoke-static/range {v0 .. v11}, Landroidx/compose/material3/ListItemKt;->ListItem-HXNGIdc(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/e;Ls9/e;Ls9/e;Landroidx/compose/material3/ListItemColors;FFLandroidx/compose/runtime/Composer;II)V

    return-void
.end method
