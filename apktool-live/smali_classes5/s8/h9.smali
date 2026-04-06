.class public final Ls8/h9;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:J

.field public final l:Ljava/util/concurrent/TimeUnit;

.field public final m:Lg8/v;

.field public final n:Lg8/p;


# direct methods
.method public constructor <init>(Lg8/l;JLjava/util/concurrent/TimeUnit;Lg8/v;Lg8/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/l<",
            "Ljava/lang/Object;",
            ">;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            "Lg8/p;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, Ls8/h9;->k:J

    .line 5
    .line 6
    iput-object p4, p0, Ls8/h9;->l:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    iput-object p5, p0, Ls8/h9;->m:Lg8/v;

    .line 9
    .line 10
    iput-object p6, p0, Ls8/h9;->n:Lg8/p;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 10

    .line 1
    iget-object v0, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v7, v0

    .line 4
    check-cast v7, Lg8/p;

    .line 5
    .line 6
    iget-object v0, p0, Ls8/h9;->n:Lg8/p;

    .line 7
    .line 8
    const-wide/16 v8, 0x0

    .line 9
    .line 10
    iget-object v1, p0, Ls8/h9;->m:Lg8/v;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    new-instance v0, Ls8/e9;

    .line 15
    .line 16
    iget-object v4, p0, Ls8/h9;->l:Ljava/util/concurrent/TimeUnit;

    .line 17
    .line 18
    invoke-virtual {v1}, Lg8/v;->b()Lg8/v$a;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    iget-wide v2, p0, Ls8/h9;->k:J

    .line 23
    .line 24
    move-object v1, p1

    .line 25
    invoke-direct/range {v0 .. v5}, Ls8/e9;-><init>(Lg8/r;JLjava/util/concurrent/TimeUnit;Lg8/v$a;)V

    .line 26
    .line 27
    .line 28
    move-object v1, v0

    .line 29
    invoke-interface {p1, v1}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 30
    .line 31
    .line 32
    new-instance v0, Ls8/g9;

    .line 33
    .line 34
    invoke-direct {v0, v8, v9, v1}, Ls8/g9;-><init>(JLs8/f9;)V

    .line 35
    .line 36
    .line 37
    iget-wide v2, v1, Ls8/e9;->k:J

    .line 38
    .line 39
    iget-object v4, v1, Ls8/e9;->l:Ljava/util/concurrent/TimeUnit;

    .line 40
    .line 41
    iget-object v5, v1, Ls8/e9;->m:Lg8/v$a;

    .line 42
    .line 43
    invoke-virtual {v5, v0, v2, v3, v4}, Lg8/v$a;->a(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object v2, v1, Ls8/e9;->n:Ll8/g;

    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    invoke-static {v2, v0}, Ll8/c;->c(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 53
    .line 54
    .line 55
    invoke-interface {v7, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_0
    new-instance v0, Ls8/d9;

    .line 60
    .line 61
    invoke-virtual {v1}, Lg8/v;->b()Lg8/v$a;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    iget-object v6, p0, Ls8/h9;->n:Lg8/p;

    .line 66
    .line 67
    iget-wide v2, p0, Ls8/h9;->k:J

    .line 68
    .line 69
    iget-object v4, p0, Ls8/h9;->l:Ljava/util/concurrent/TimeUnit;

    .line 70
    .line 71
    move-object v1, p1

    .line 72
    invoke-direct/range {v0 .. v6}, Ls8/d9;-><init>(Lg8/r;JLjava/util/concurrent/TimeUnit;Lg8/v$a;Lg8/p;)V

    .line 73
    .line 74
    .line 75
    invoke-interface {p1, v0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 76
    .line 77
    .line 78
    new-instance v1, Ls8/g9;

    .line 79
    .line 80
    invoke-direct {v1, v8, v9, v0}, Ls8/g9;-><init>(JLs8/f9;)V

    .line 81
    .line 82
    .line 83
    iget-wide v2, v0, Ls8/d9;->k:J

    .line 84
    .line 85
    iget-object v4, v0, Ls8/d9;->l:Ljava/util/concurrent/TimeUnit;

    .line 86
    .line 87
    iget-object v5, v0, Ls8/d9;->m:Lg8/v$a;

    .line 88
    .line 89
    invoke-virtual {v5, v1, v2, v3, v4}, Lg8/v$a;->a(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    iget-object v2, v0, Ls8/d9;->n:Ll8/g;

    .line 94
    .line 95
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    invoke-static {v2, v1}, Ll8/c;->c(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 99
    .line 100
    .line 101
    invoke-interface {v7, v0}, Lg8/p;->subscribe(Lg8/r;)V

    .line 102
    .line 103
    .line 104
    return-void
.end method
