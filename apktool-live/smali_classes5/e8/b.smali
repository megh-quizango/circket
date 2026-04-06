.class public abstract Le8/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract a(Ljava/lang/Object;Ljava/lang/Object;)Ld8/b;
.end method

.method public abstract b(Ljava/lang/Object;)Ljava/lang/Object;
.end method

.method public abstract c(Ljava/lang/Object;Ljava/lang/Object;Le8/a;)V
.end method

.method public final d(Lcom/tbuonomo/viewpagerdotsindicator/a;Landroid/view/ViewGroup;)V
    .locals 2

    .line 1
    invoke-virtual {p0, p2}, Le8/b;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v1, Le8/a;

    .line 8
    .line 9
    invoke-direct {v1, p1}, Le8/a;-><init>(Lcom/tbuonomo/viewpagerdotsindicator/a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p2, v0, v1}, Le8/b;->c(Ljava/lang/Object;Ljava/lang/Object;Le8/a;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p2, v0}, Le8/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ld8/b;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {p1, p2}, Lcom/tbuonomo/viewpagerdotsindicator/a;->setPager(Ld8/b;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/tbuonomo/viewpagerdotsindicator/a;->d()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string p2, "Please set an adapter to the view pager (1 or 2) or the recycler before initializing the dots indicator"

    .line 29
    .line 30
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p1
.end method
