.class final Landroidx/compose/material3/pulltorefresh/PullToRefreshKt$PullToRefreshBox$3;
.super Lkotlin/jvm/internal/t;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/pulltorefresh/PullToRefreshKt;->PullToRefreshBox(ZLs9/a;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/pulltorefresh/PullToRefreshState;Landroidx/compose/ui/Alignment;Ls9/f;Ls9/f;Landroidx/compose/runtime/Composer;II)V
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

.field final synthetic $content:Ls9/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/f;"
        }
    .end annotation
.end field

.field final synthetic $contentAlignment:Landroidx/compose/ui/Alignment;

.field final synthetic $indicator:Ls9/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/f;"
        }
    .end annotation
.end field

.field final synthetic $isRefreshing:Z

.field final synthetic $modifier:Landroidx/compose/ui/Modifier;

.field final synthetic $onRefresh:Ls9/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/a;"
        }
    .end annotation
.end field

.field final synthetic $state:Landroidx/compose/material3/pulltorefresh/PullToRefreshState;


# direct methods
.method public constructor <init>(ZLs9/a;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/pulltorefresh/PullToRefreshState;Landroidx/compose/ui/Alignment;Ls9/f;Ls9/f;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ls9/a;",
            "Landroidx/compose/ui/Modifier;",
            "Landroidx/compose/material3/pulltorefresh/PullToRefreshState;",
            "Landroidx/compose/ui/Alignment;",
            "Ls9/f;",
            "Ls9/f;",
            "II)V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, Landroidx/compose/material3/pulltorefresh/PullToRefreshKt$PullToRefreshBox$3;->$isRefreshing:Z

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/compose/material3/pulltorefresh/PullToRefreshKt$PullToRefreshBox$3;->$onRefresh:Ls9/a;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/compose/material3/pulltorefresh/PullToRefreshKt$PullToRefreshBox$3;->$modifier:Landroidx/compose/ui/Modifier;

    .line 6
    .line 7
    iput-object p4, p0, Landroidx/compose/material3/pulltorefresh/PullToRefreshKt$PullToRefreshBox$3;->$state:Landroidx/compose/material3/pulltorefresh/PullToRefreshState;

    .line 8
    .line 9
    iput-object p5, p0, Landroidx/compose/material3/pulltorefresh/PullToRefreshKt$PullToRefreshBox$3;->$contentAlignment:Landroidx/compose/ui/Alignment;

    .line 10
    .line 11
    iput-object p6, p0, Landroidx/compose/material3/pulltorefresh/PullToRefreshKt$PullToRefreshBox$3;->$indicator:Ls9/f;

    .line 12
    .line 13
    iput-object p7, p0, Landroidx/compose/material3/pulltorefresh/PullToRefreshKt$PullToRefreshBox$3;->$content:Ls9/f;

    .line 14
    .line 15
    iput p8, p0, Landroidx/compose/material3/pulltorefresh/PullToRefreshKt$PullToRefreshBox$3;->$$changed:I

    .line 16
    .line 17
    iput p9, p0, Landroidx/compose/material3/pulltorefresh/PullToRefreshKt$PullToRefreshBox$3;->$$default:I

    .line 18
    .line 19
    const/4 p1, 0x2

    .line 20
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/t;-><init>(I)V

    .line 21
    .line 22
    .line 23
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

    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/pulltorefresh/PullToRefreshKt$PullToRefreshBox$3;->invoke(Landroidx/compose/runtime/Composer;I)V

    sget-object p1, Ld9/r0;->a:Ld9/r0;

    return-object p1
.end method

.method public final invoke(Landroidx/compose/runtime/Composer;I)V
    .locals 10

    .line 2
    iget-boolean v0, p0, Landroidx/compose/material3/pulltorefresh/PullToRefreshKt$PullToRefreshBox$3;->$isRefreshing:Z

    iget-object v1, p0, Landroidx/compose/material3/pulltorefresh/PullToRefreshKt$PullToRefreshBox$3;->$onRefresh:Ls9/a;

    iget-object v2, p0, Landroidx/compose/material3/pulltorefresh/PullToRefreshKt$PullToRefreshBox$3;->$modifier:Landroidx/compose/ui/Modifier;

    iget-object v3, p0, Landroidx/compose/material3/pulltorefresh/PullToRefreshKt$PullToRefreshBox$3;->$state:Landroidx/compose/material3/pulltorefresh/PullToRefreshState;

    iget-object v4, p0, Landroidx/compose/material3/pulltorefresh/PullToRefreshKt$PullToRefreshBox$3;->$contentAlignment:Landroidx/compose/ui/Alignment;

    iget-object v5, p0, Landroidx/compose/material3/pulltorefresh/PullToRefreshKt$PullToRefreshBox$3;->$indicator:Ls9/f;

    iget-object v6, p0, Landroidx/compose/material3/pulltorefresh/PullToRefreshKt$PullToRefreshBox$3;->$content:Ls9/f;

    iget p2, p0, Landroidx/compose/material3/pulltorefresh/PullToRefreshKt$PullToRefreshBox$3;->$$changed:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, Landroidx/compose/runtime/RecomposeScopeImplKt;->updateChangedFlags(I)I

    move-result v8

    iget v9, p0, Landroidx/compose/material3/pulltorefresh/PullToRefreshKt$PullToRefreshBox$3;->$$default:I

    move-object v7, p1

    invoke-static/range {v0 .. v9}, Landroidx/compose/material3/pulltorefresh/PullToRefreshKt;->PullToRefreshBox(ZLs9/a;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/pulltorefresh/PullToRefreshState;Landroidx/compose/ui/Alignment;Ls9/f;Ls9/f;Landroidx/compose/runtime/Composer;II)V

    return-void
.end method
