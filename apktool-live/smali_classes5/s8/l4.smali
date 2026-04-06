.class public final Ls8/l4;
.super Lg8/l;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final j:Lg8/v;

.field public final k:J

.field public final l:J

.field public final m:J

.field public final n:J

.field public final o:Ljava/util/concurrent/TimeUnit;


# direct methods
.method public constructor <init>(JJJJLjava/util/concurrent/TimeUnit;Lg8/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lg8/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p5, p0, Ls8/l4;->m:J

    .line 5
    .line 6
    iput-wide p7, p0, Ls8/l4;->n:J

    .line 7
    .line 8
    iput-object p9, p0, Ls8/l4;->o:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p10, p0, Ls8/l4;->j:Lg8/v;

    .line 11
    .line 12
    iput-wide p1, p0, Ls8/l4;->k:J

    .line 13
    .line 14
    iput-wide p3, p0, Ls8/l4;->l:J

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 7

    .line 1
    new-instance v1, Ls8/k4;

    .line 2
    .line 3
    iget-wide v2, p0, Ls8/l4;->k:J

    .line 4
    .line 5
    iget-wide v4, p0, Ls8/l4;->l:J

    .line 6
    .line 7
    move-object v0, v1

    .line 8
    move-object v1, p1

    .line 9
    invoke-direct/range {v0 .. v5}, Ls8/k4;-><init>(Lg8/r;JJ)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v1, v0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 13
    .line 14
    .line 15
    move-object v1, v0

    .line 16
    iget-object v0, p0, Ls8/l4;->j:Lg8/v;

    .line 17
    .line 18
    instance-of p1, v0, Lv8/w;

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    new-instance v0, Lv8/v;

    .line 23
    .line 24
    invoke-direct {v0}, Lv8/v;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-static {v1, v0}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 28
    .line 29
    .line 30
    iget-wide v4, p0, Ls8/l4;->n:J

    .line 31
    .line 32
    iget-object v6, p0, Ls8/l4;->o:Ljava/util/concurrent/TimeUnit;

    .line 33
    .line 34
    iget-wide v2, p0, Ls8/l4;->m:J

    .line 35
    .line 36
    invoke-virtual/range {v0 .. v6}, Lg8/v$a;->c(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    iget-wide v4, p0, Ls8/l4;->n:J

    .line 41
    .line 42
    iget-object v6, p0, Ls8/l4;->o:Ljava/util/concurrent/TimeUnit;

    .line 43
    .line 44
    iget-wide v2, p0, Ls8/l4;->m:J

    .line 45
    .line 46
    invoke-virtual/range {v0 .. v6}, Lg8/v;->e(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-static {v1, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 51
    .line 52
    .line 53
    return-void
.end method
