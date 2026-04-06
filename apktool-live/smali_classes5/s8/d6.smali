.class public final Ls8/d6;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public constructor <init>(Lg8/l;Lk8/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/l<",
            "Ljava/lang/Object;",
            ">;",
            "Lk8/e;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 3

    .line 1
    new-instance v0, Ll8/g;

    .line 2
    .line 3
    invoke-direct {v0}, Ll8/g;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 7
    .line 8
    .line 9
    new-instance v1, Ls8/c6;

    .line 10
    .line 11
    iget-object v2, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v2, Lg8/p;

    .line 14
    .line 15
    invoke-direct {v1, p1, v0, v2}, Ls8/c6;-><init>(Lg8/r;Ll8/g;Lg8/p;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-nez p1, :cond_1

    .line 23
    .line 24
    const/4 p1, 0x1

    .line 25
    :cond_0
    iget-object v0, v1, Ls8/c6;->l:Lg8/p;

    .line 26
    .line 27
    invoke-interface {v0, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 28
    .line 29
    .line 30
    neg-int p1, p1

    .line 31
    invoke-virtual {v1, p1}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-nez p1, :cond_0

    .line 36
    .line 37
    :cond_1
    return-void
.end method
