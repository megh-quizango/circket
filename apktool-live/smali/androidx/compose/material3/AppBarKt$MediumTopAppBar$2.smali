.class final Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;
.super Lkotlin/jvm/internal/t;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/AppBarKt;->MediumTopAppBar-oKE7A98(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/f;FFLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V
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

.field final synthetic $actions:Ls9/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/f;"
        }
    .end annotation
.end field

.field final synthetic $collapsedHeight:F

.field final synthetic $colors:Landroidx/compose/material3/TopAppBarColors;

.field final synthetic $expandedHeight:F

.field final synthetic $modifier:Landroidx/compose/ui/Modifier;

.field final synthetic $navigationIcon:Ls9/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/e;"
        }
    .end annotation
.end field

.field final synthetic $scrollBehavior:Landroidx/compose/material3/TopAppBarScrollBehavior;

.field final synthetic $title:Ls9/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/e;"
        }
    .end annotation
.end field

.field final synthetic $windowInsets:Landroidx/compose/foundation/layout/WindowInsets;


# direct methods
.method public constructor <init>(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/f;FFLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/e;",
            "Landroidx/compose/ui/Modifier;",
            "Ls9/e;",
            "Ls9/f;",
            "FF",
            "Landroidx/compose/foundation/layout/WindowInsets;",
            "Landroidx/compose/material3/TopAppBarColors;",
            "Landroidx/compose/material3/TopAppBarScrollBehavior;",
            "II)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;->$title:Ls9/e;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;->$modifier:Landroidx/compose/ui/Modifier;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;->$navigationIcon:Ls9/e;

    .line 6
    .line 7
    iput-object p4, p0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;->$actions:Ls9/f;

    .line 8
    .line 9
    iput p5, p0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;->$collapsedHeight:F

    .line 10
    .line 11
    iput p6, p0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;->$expandedHeight:F

    .line 12
    .line 13
    iput-object p7, p0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;->$windowInsets:Landroidx/compose/foundation/layout/WindowInsets;

    .line 14
    .line 15
    iput-object p8, p0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;->$colors:Landroidx/compose/material3/TopAppBarColors;

    .line 16
    .line 17
    iput-object p9, p0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;->$scrollBehavior:Landroidx/compose/material3/TopAppBarScrollBehavior;

    .line 18
    .line 19
    iput p10, p0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;->$$changed:I

    .line 20
    .line 21
    iput p11, p0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;->$$default:I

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

    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;->invoke(Landroidx/compose/runtime/Composer;I)V

    sget-object p1, Ld9/r0;->a:Ld9/r0;

    return-object p1
.end method

.method public final invoke(Landroidx/compose/runtime/Composer;I)V
    .locals 12

    .line 2
    iget-object v0, p0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;->$title:Ls9/e;

    iget-object v1, p0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;->$modifier:Landroidx/compose/ui/Modifier;

    iget-object v2, p0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;->$navigationIcon:Ls9/e;

    iget-object v3, p0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;->$actions:Ls9/f;

    iget v4, p0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;->$collapsedHeight:F

    iget v5, p0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;->$expandedHeight:F

    iget-object v6, p0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;->$windowInsets:Landroidx/compose/foundation/layout/WindowInsets;

    iget-object v7, p0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;->$colors:Landroidx/compose/material3/TopAppBarColors;

    iget-object v8, p0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;->$scrollBehavior:Landroidx/compose/material3/TopAppBarScrollBehavior;

    iget p2, p0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;->$$changed:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, Landroidx/compose/runtime/RecomposeScopeImplKt;->updateChangedFlags(I)I

    move-result v10

    iget v11, p0, Landroidx/compose/material3/AppBarKt$MediumTopAppBar$2;->$$default:I

    move-object v9, p1

    invoke-static/range {v0 .. v11}, Landroidx/compose/material3/AppBarKt;->MediumTopAppBar-oKE7A98(Ls9/e;Landroidx/compose/ui/Modifier;Ls9/e;Ls9/f;FFLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V

    return-void
.end method
