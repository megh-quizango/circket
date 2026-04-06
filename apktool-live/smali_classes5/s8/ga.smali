.class public final Ls8/ga;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:J

.field public final l:J

.field public final m:Ljava/util/concurrent/TimeUnit;

.field public final n:Lg8/v;

.field public final o:J

.field public final p:I

.field public final q:Z


# direct methods
.method public constructor <init>(Lg8/p;JJLjava/util/concurrent/TimeUnit;Lg8/v;JIZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            "JIZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, Ls8/ga;->k:J

    .line 5
    .line 6
    iput-wide p4, p0, Ls8/ga;->l:J

    .line 7
    .line 8
    iput-object p6, p0, Ls8/ga;->m:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p7, p0, Ls8/ga;->n:Lg8/v;

    .line 11
    .line 12
    iput-wide p8, p0, Ls8/ga;->o:J

    .line 13
    .line 14
    iput p10, p0, Ls8/ga;->p:I

    .line 15
    .line 16
    iput-boolean p11, p0, Ls8/ga;->q:Z

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 11

    .line 1
    iget-object v0, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lg8/p;

    .line 4
    .line 5
    new-instance v2, Lz8/e;

    .line 6
    .line 7
    invoke-direct {v2, p1}, Lz8/e;-><init>(Lg8/r;)V

    .line 8
    .line 9
    .line 10
    iget-wide v3, p0, Ls8/ga;->k:J

    .line 11
    .line 12
    iget-wide v5, p0, Ls8/ga;->l:J

    .line 13
    .line 14
    cmp-long p1, v3, v5

    .line 15
    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    const-wide v5, 0x7fffffffffffffffL

    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    iget-wide v8, p0, Ls8/ga;->o:J

    .line 24
    .line 25
    cmp-long p1, v8, v5

    .line 26
    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    new-instance v1, Ls8/da;

    .line 30
    .line 31
    iget-object v6, p0, Ls8/ga;->n:Lg8/v;

    .line 32
    .line 33
    iget v7, p0, Ls8/ga;->p:I

    .line 34
    .line 35
    iget-object v5, p0, Ls8/ga;->m:Ljava/util/concurrent/TimeUnit;

    .line 36
    .line 37
    invoke-direct/range {v1 .. v7}, Ls8/da;-><init>(Lz8/e;JLjava/util/concurrent/TimeUnit;Lg8/v;I)V

    .line 38
    .line 39
    .line 40
    invoke-interface {v0, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    new-instance v1, Ls8/ca;

    .line 45
    .line 46
    iget v7, p0, Ls8/ga;->p:I

    .line 47
    .line 48
    iget-boolean v10, p0, Ls8/ga;->q:Z

    .line 49
    .line 50
    iget-object v5, p0, Ls8/ga;->m:Ljava/util/concurrent/TimeUnit;

    .line 51
    .line 52
    iget-object v6, p0, Ls8/ga;->n:Lg8/v;

    .line 53
    .line 54
    invoke-direct/range {v1 .. v10}, Ls8/ca;-><init>(Lz8/e;JLjava/util/concurrent/TimeUnit;Lg8/v;IJZ)V

    .line 55
    .line 56
    .line 57
    invoke-interface {v0, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_1
    new-instance v1, Ls8/fa;

    .line 62
    .line 63
    iget-object p1, p0, Ls8/ga;->n:Lg8/v;

    .line 64
    .line 65
    invoke-virtual {p1}, Lg8/v;->b()Lg8/v$a;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    iget v9, p0, Ls8/ga;->p:I

    .line 70
    .line 71
    iget-object v7, p0, Ls8/ga;->m:Ljava/util/concurrent/TimeUnit;

    .line 72
    .line 73
    invoke-direct/range {v1 .. v9}, Ls8/fa;-><init>(Lz8/e;JJLjava/util/concurrent/TimeUnit;Lg8/v$a;I)V

    .line 74
    .line 75
    .line 76
    invoke-interface {v0, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 77
    .line 78
    .line 79
    return-void
.end method
