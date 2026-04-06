.class public final Ls8/j4;
.super Lg8/l;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final j:Lg8/v;

.field public final k:J

.field public final l:J

.field public final m:Ljava/util/concurrent/TimeUnit;


# direct methods
.method public constructor <init>(JJLjava/util/concurrent/TimeUnit;Lg8/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lg8/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Ls8/j4;->k:J

    .line 5
    .line 6
    iput-wide p3, p0, Ls8/j4;->l:J

    .line 7
    .line 8
    iput-object p5, p0, Ls8/j4;->m:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p6, p0, Ls8/j4;->j:Lg8/v;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 7

    .line 1
    new-instance v1, Ls8/i4;

    .line 2
    .line 3
    invoke-direct {v1, p1}, Ls8/i4;-><init>(Lg8/r;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v1}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ls8/j4;->j:Lg8/v;

    .line 10
    .line 11
    instance-of p1, v0, Lv8/w;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    new-instance v0, Lv8/v;

    .line 16
    .line 17
    invoke-direct {v0}, Lv8/v;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-static {v1, v0}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 21
    .line 22
    .line 23
    iget-wide v4, p0, Ls8/j4;->l:J

    .line 24
    .line 25
    iget-object v6, p0, Ls8/j4;->m:Ljava/util/concurrent/TimeUnit;

    .line 26
    .line 27
    iget-wide v2, p0, Ls8/j4;->k:J

    .line 28
    .line 29
    invoke-virtual/range {v0 .. v6}, Lg8/v$a;->c(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    iget-wide v4, p0, Ls8/j4;->l:J

    .line 34
    .line 35
    iget-object v6, p0, Ls8/j4;->m:Ljava/util/concurrent/TimeUnit;

    .line 36
    .line 37
    iget-wide v2, p0, Ls8/j4;->k:J

    .line 38
    .line 39
    invoke-virtual/range {v0 .. v6}, Lg8/v;->e(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-static {v1, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 44
    .line 45
    .line 46
    return-void
.end method
