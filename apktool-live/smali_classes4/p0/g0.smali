.class public Lp0/g0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final a:Lp0/k0;

.field public final b:Lcom/bumptech/glide/g;


# direct methods
.method public constructor <init>(Landroidx/core/util/Pools$Pool;)V
    .locals 2
    .param p1    # Landroidx/core/util/Pools$Pool;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/core/util/Pools$Pool<",
            "Ljava/util/List<",
            "Ljava/lang/Throwable;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lp0/k0;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lp0/k0;-><init>(Landroidx/core/util/Pools$Pool;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance p1, Lcom/bumptech/glide/g;

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    invoke-direct {p1, v1}, Lcom/bumptech/glide/g;-><init>(I)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lp0/g0;->b:Lcom/bumptech/glide/g;

    .line 16
    .line 17
    iput-object v0, p0, Lp0/g0;->a:Lp0/k0;

    .line 18
    .line 19
    return-void
.end method
