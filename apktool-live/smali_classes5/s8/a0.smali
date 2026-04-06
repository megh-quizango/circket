.class public final Ls8/a0;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Ljava/util/concurrent/Callable;

.field public final l:Lg8/p;

.field public final m:Lk8/n;


# direct methods
.method public constructor <init>(Lg8/p;Lg8/p;Lk8/n;Ljava/util/concurrent/Callable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/n;",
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
    iput-object p2, p0, Ls8/a0;->l:Lg8/p;

    .line 5
    .line 6
    iput-object p3, p0, Ls8/a0;->m:Lk8/n;

    .line 7
    .line 8
    iput-object p4, p0, Ls8/a0;->k:Ljava/util/concurrent/Callable;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 4

    .line 1
    new-instance v0, Ls8/y;

    .line 2
    .line 3
    iget-object v1, p0, Ls8/a0;->m:Lk8/n;

    .line 4
    .line 5
    iget-object v2, p0, Ls8/a0;->k:Ljava/util/concurrent/Callable;

    .line 6
    .line 7
    iget-object v3, p0, Ls8/a0;->l:Lg8/p;

    .line 8
    .line 9
    invoke-direct {v0, p1, v3, v1, v2}, Ls8/y;-><init>(Lg8/r;Lg8/p;Lk8/n;Ljava/util/concurrent/Callable;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p1, v0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p1, Lg8/p;

    .line 18
    .line 19
    invoke-interface {p1, v0}, Lg8/p;->subscribe(Lg8/r;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
