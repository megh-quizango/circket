.class public final Le8/a;
.super Lkotlin/jvm/internal/t;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/a;


# instance fields
.field public final synthetic j:Lcom/tbuonomo/viewpagerdotsindicator/a;


# direct methods
.method public constructor <init>(Lcom/tbuonomo/viewpagerdotsindicator/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le8/a;->j:Lcom/tbuonomo/viewpagerdotsindicator/a;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/t;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, Ld8/a;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    iget-object v2, p0, Le8/a;->j:Lcom/tbuonomo/viewpagerdotsindicator/a;

    .line 5
    .line 6
    invoke-direct {v0, v2, v1}, Ld8/a;-><init>(Lcom/tbuonomo/viewpagerdotsindicator/a;I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v2, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 10
    .line 11
    .line 12
    sget-object v0, Ld9/r0;->a:Ld9/r0;

    .line 13
    .line 14
    return-object v0
.end method
