.class public Lp0/c0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final a:Lj0/g;

.field public final b:Ljava/util/List;

.field public final c:Lcom/bumptech/glide/load/data/e;


# direct methods
.method public constructor <init>(Lj0/g;Lcom/bumptech/glide/load/data/e;)V
    .locals 1
    .param p1    # Lj0/g;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Lcom/bumptech/glide/load/data/e;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lj0/g;",
            "Lcom/bumptech/glide/load/data/e;",
            ")V"
        }
    .end annotation

    .line 1
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {p0, p1, v0, p2}, Lp0/c0;-><init>(Lj0/g;Ljava/util/List;Lcom/bumptech/glide/load/data/e;)V

    return-void
.end method

.method public constructor <init>(Lj0/g;Ljava/util/List;Lcom/bumptech/glide/load/data/e;)V
    .locals 1
    .param p1    # Lj0/g;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p3    # Lcom/bumptech/glide/load/data/e;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lj0/g;",
            "Ljava/util/List<",
            "Lj0/g;",
            ">;",
            "Lcom/bumptech/glide/load/data/e;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    const-string v0, "Argument must not be null"

    invoke-static {p1, v0}, Lf1/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    iput-object p1, p0, Lp0/c0;->a:Lj0/g;

    .line 5
    invoke-static {p2, v0}, Lf1/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p2, p0, Lp0/c0;->b:Ljava/util/List;

    .line 7
    invoke-static {p3, v0}, Lf1/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iput-object p3, p0, Lp0/c0;->c:Lcom/bumptech/glide/load/data/e;

    return-void
.end method
