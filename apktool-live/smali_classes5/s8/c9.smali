.class public final Ls8/c9;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Lg8/p;

.field public final l:Lk8/n;

.field public final m:Lg8/p;


# direct methods
.method public constructor <init>(Lg8/l;Lg8/p;Lk8/n;Lg8/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/l<",
            "Ljava/lang/Object;",
            ">;",
            "Lg8/p;",
            "Lk8/n;",
            "Lg8/p;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ls8/c9;->k:Lg8/p;

    .line 5
    .line 6
    iput-object p3, p0, Ls8/c9;->l:Lk8/n;

    .line 7
    .line 8
    iput-object p4, p0, Ls8/c9;->m:Lg8/p;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 7

    .line 1
    iget-object v0, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lg8/p;

    .line 4
    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    iget-object v3, p0, Ls8/c9;->k:Lg8/p;

    .line 8
    .line 9
    iget-object v4, p0, Ls8/c9;->l:Lk8/n;

    .line 10
    .line 11
    iget-object v5, p0, Ls8/c9;->m:Lg8/p;

    .line 12
    .line 13
    if-nez v5, :cond_1

    .line 14
    .line 15
    new-instance v5, Ls8/a9;

    .line 16
    .line 17
    invoke-direct {v5, p1, v4}, Ls8/a9;-><init>(Lg8/r;Lk8/n;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p1, v5}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 21
    .line 22
    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    new-instance p1, Ls8/z;

    .line 26
    .line 27
    invoke-direct {p1, v1, v2, v5}, Ls8/z;-><init>(JLs8/b9;)V

    .line 28
    .line 29
    .line 30
    iget-object v1, v5, Ls8/a9;->l:Ll8/g;

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    invoke-static {v1, p1}, Ll8/c;->c(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_0

    .line 40
    .line 41
    invoke-interface {v3, p1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    invoke-interface {v0, v5}, Lg8/p;->subscribe(Lg8/r;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_1
    new-instance v6, Ls8/z8;

    .line 49
    .line 50
    invoke-direct {v6, v5, p1, v4}, Ls8/z8;-><init>(Lg8/p;Lg8/r;Lk8/n;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {p1, v6}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 54
    .line 55
    .line 56
    if-eqz v3, :cond_2

    .line 57
    .line 58
    new-instance p1, Ls8/z;

    .line 59
    .line 60
    invoke-direct {p1, v1, v2, v6}, Ls8/z;-><init>(JLs8/b9;)V

    .line 61
    .line 62
    .line 63
    iget-object v1, v6, Ls8/z8;->l:Ll8/g;

    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    invoke-static {v1, p1}, Ll8/c;->c(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_2

    .line 73
    .line 74
    invoke-interface {v3, p1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 75
    .line 76
    .line 77
    :cond_2
    invoke-interface {v0, v6}, Lg8/p;->subscribe(Lg8/r;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method
