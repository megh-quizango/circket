.class final Landroidx/compose/ui/layout/LayoutBoundsNode$rectChanged$1;
.super Lkotlin/jvm/internal/t;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/layout/LayoutBoundsNode;-><init>(Landroidx/compose/ui/layout/LayoutBoundsHolder;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/t;",
        "Ls9/c;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Landroidx/compose/ui/layout/LayoutBoundsNode;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/layout/LayoutBoundsNode;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/layout/LayoutBoundsNode$rectChanged$1;->this$0:Landroidx/compose/ui/layout/LayoutBoundsNode;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/t;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroidx/compose/ui/spatial/RelativeLayoutBounds;

    invoke-virtual {p0, p1}, Landroidx/compose/ui/layout/LayoutBoundsNode$rectChanged$1;->invoke(Landroidx/compose/ui/spatial/RelativeLayoutBounds;)V

    sget-object p1, Ld9/r0;->a:Ld9/r0;

    return-object p1
.end method

.method public final invoke(Landroidx/compose/ui/spatial/RelativeLayoutBounds;)V
    .locals 1

    .line 2
    iget-object v0, p0, Landroidx/compose/ui/layout/LayoutBoundsNode$rectChanged$1;->this$0:Landroidx/compose/ui/layout/LayoutBoundsNode;

    invoke-virtual {v0}, Landroidx/compose/ui/layout/LayoutBoundsNode;->getHolder()Landroidx/compose/ui/layout/LayoutBoundsHolder;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroidx/compose/ui/layout/LayoutBoundsHolder;->setBounds$ui_release(Landroidx/compose/ui/spatial/RelativeLayoutBounds;)V

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/layout/LayoutBoundsNode$rectChanged$1;->this$0:Landroidx/compose/ui/layout/LayoutBoundsNode;

    invoke-virtual {v0, p1}, Landroidx/compose/ui/layout/LayoutBoundsNode;->setLastBounds(Landroidx/compose/ui/spatial/RelativeLayoutBounds;)V

    return-void
.end method
