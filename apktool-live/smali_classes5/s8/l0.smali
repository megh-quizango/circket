.class public final Ls8/l0;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:J

.field public final l:J

.field public final m:Ljava/util/concurrent/TimeUnit;

.field public final n:Lg8/v;

.field public final o:Ljava/util/concurrent/Callable;

.field public final p:I

.field public final q:Z


# direct methods
.method public constructor <init>(Lg8/p;JJLjava/util/concurrent/TimeUnit;Lg8/v;Ljava/util/concurrent/Callable;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            "Ljava/util/concurrent/Callable<",
            "Ljava/util/Collection<",
            "Ljava/lang/Object;",
            ">;>;IZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, Ls8/l0;->k:J

    .line 5
    .line 6
    iput-wide p4, p0, Ls8/l0;->l:J

    .line 7
    .line 8
    iput-object p6, p0, Ls8/l0;->m:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p7, p0, Ls8/l0;->n:Lg8/v;

    .line 11
    .line 12
    iput-object p8, p0, Ls8/l0;->o:Ljava/util/concurrent/Callable;

    .line 13
    .line 14
    iput p9, p0, Ls8/l0;->p:I

    .line 15
    .line 16
    iput-boolean p10, p0, Ls8/l0;->q:Z

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 12

    .line 1
    iget-object v0, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lg8/p;

    .line 4
    .line 5
    iget-wide v1, p0, Ls8/l0;->k:J

    .line 6
    .line 7
    iget-wide v3, p0, Ls8/l0;->l:J

    .line 8
    .line 9
    cmp-long v1, v1, v3

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    iget v2, p0, Ls8/l0;->p:I

    .line 14
    .line 15
    const v3, 0x7fffffff

    .line 16
    .line 17
    .line 18
    if-ne v2, v3, :cond_0

    .line 19
    .line 20
    new-instance v4, Ls8/h0;

    .line 21
    .line 22
    new-instance v5, Lz8/e;

    .line 23
    .line 24
    invoke-direct {v5, p1}, Lz8/e;-><init>(Lg8/r;)V

    .line 25
    .line 26
    .line 27
    iget-object v9, p0, Ls8/l0;->m:Ljava/util/concurrent/TimeUnit;

    .line 28
    .line 29
    iget-object v10, p0, Ls8/l0;->n:Lg8/v;

    .line 30
    .line 31
    iget-object v6, p0, Ls8/l0;->o:Ljava/util/concurrent/Callable;

    .line 32
    .line 33
    iget-wide v7, p0, Ls8/l0;->k:J

    .line 34
    .line 35
    invoke-direct/range {v4 .. v10}, Ls8/h0;-><init>(Lz8/e;Ljava/util/concurrent/Callable;JLjava/util/concurrent/TimeUnit;Lg8/v;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {v0, v4}, Lg8/p;->subscribe(Lg8/r;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_0
    iget-object v2, p0, Ls8/l0;->n:Lg8/v;

    .line 43
    .line 44
    invoke-virtual {v2}, Lg8/v;->b()Lg8/v$a;

    .line 45
    .line 46
    .line 47
    move-result-object v11

    .line 48
    if-nez v1, :cond_1

    .line 49
    .line 50
    new-instance v3, Ls8/g0;

    .line 51
    .line 52
    new-instance v4, Lz8/e;

    .line 53
    .line 54
    invoke-direct {v4, p1}, Lz8/e;-><init>(Lg8/r;)V

    .line 55
    .line 56
    .line 57
    iget v9, p0, Ls8/l0;->p:I

    .line 58
    .line 59
    iget-boolean v10, p0, Ls8/l0;->q:Z

    .line 60
    .line 61
    iget-object v5, p0, Ls8/l0;->o:Ljava/util/concurrent/Callable;

    .line 62
    .line 63
    iget-wide v6, p0, Ls8/l0;->k:J

    .line 64
    .line 65
    iget-object v8, p0, Ls8/l0;->m:Ljava/util/concurrent/TimeUnit;

    .line 66
    .line 67
    invoke-direct/range {v3 .. v11}, Ls8/g0;-><init>(Lz8/e;Ljava/util/concurrent/Callable;JLjava/util/concurrent/TimeUnit;IZLg8/v$a;)V

    .line 68
    .line 69
    .line 70
    invoke-interface {v0, v3}, Lg8/p;->subscribe(Lg8/r;)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_1
    new-instance v3, Ls8/k0;

    .line 75
    .line 76
    new-instance v4, Lz8/e;

    .line 77
    .line 78
    invoke-direct {v4, p1}, Lz8/e;-><init>(Lg8/r;)V

    .line 79
    .line 80
    .line 81
    iget-wide v8, p0, Ls8/l0;->l:J

    .line 82
    .line 83
    iget-object v10, p0, Ls8/l0;->m:Ljava/util/concurrent/TimeUnit;

    .line 84
    .line 85
    iget-object v5, p0, Ls8/l0;->o:Ljava/util/concurrent/Callable;

    .line 86
    .line 87
    iget-wide v6, p0, Ls8/l0;->k:J

    .line 88
    .line 89
    invoke-direct/range {v3 .. v11}, Ls8/k0;-><init>(Lz8/e;Ljava/util/concurrent/Callable;JJLjava/util/concurrent/TimeUnit;Lg8/v$a;)V

    .line 90
    .line 91
    .line 92
    invoke-interface {v0, v3}, Lg8/p;->subscribe(Lg8/r;)V

    .line 93
    .line 94
    .line 95
    return-void
.end method
