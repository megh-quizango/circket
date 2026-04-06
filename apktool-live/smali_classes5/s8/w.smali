.class public final Ls8/w;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:I

.field public final l:I

.field public final m:Ljava/util/concurrent/Callable;


# direct methods
.method public constructor <init>(Lg8/p;IILjava/util/concurrent/Callable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "II",
            "Ljava/util/concurrent/Callable<",
            "Ljava/util/Collection<",
            "Ljava/lang/Object;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput p2, p0, Ls8/w;->k:I

    .line 5
    .line 6
    iput p3, p0, Ls8/w;->l:I

    .line 7
    .line 8
    iput-object p4, p0, Ls8/w;->m:Ljava/util/concurrent/Callable;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 5

    .line 1
    iget-object v0, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lg8/p;

    .line 4
    .line 5
    iget-object v1, p0, Ls8/w;->m:Ljava/util/concurrent/Callable;

    .line 6
    .line 7
    iget v2, p0, Ls8/w;->l:I

    .line 8
    .line 9
    iget v3, p0, Ls8/w;->k:I

    .line 10
    .line 11
    if-ne v2, v3, :cond_1

    .line 12
    .line 13
    new-instance v2, Ls8/u;

    .line 14
    .line 15
    invoke-direct {v2, p1, v3, v1}, Ls8/u;-><init>(Lg8/r;ILjava/util/concurrent/Callable;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2}, Ls8/u;->a()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    invoke-interface {v0, v2}, Lg8/p;->subscribe(Lg8/r;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void

    .line 28
    :cond_1
    new-instance v4, Ls8/v;

    .line 29
    .line 30
    invoke-direct {v4, p1, v3, v2, v1}, Ls8/v;-><init>(Lg8/r;IILjava/util/concurrent/Callable;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v0, v4}, Lg8/p;->subscribe(Lg8/r;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
