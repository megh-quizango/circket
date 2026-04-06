.class public final Ls8/k4;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Li8/b;
.implements Ljava/lang/Runnable;


# instance fields
.field public final j:Lg8/r;

.field public final k:J

.field public l:J


# direct methods
.method public constructor <init>(Lg8/r;JJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/k4;->j:Lg8/r;

    .line 5
    .line 6
    iput-wide p2, p0, Ls8/k4;->l:J

    .line 7
    .line 8
    iput-wide p4, p0, Ls8/k4;->k:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 0

    .line 1
    invoke-static {p0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final run()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Ll8/c;->j:Ll8/c;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-wide v0, p0, Ls8/k4;->l:J

    .line 11
    .line 12
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    iget-object v3, p0, Ls8/k4;->j:Lg8/r;

    .line 17
    .line 18
    invoke-interface {v3, v2}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-wide v4, p0, Ls8/k4;->k:J

    .line 22
    .line 23
    cmp-long v2, v0, v4

    .line 24
    .line 25
    if-nez v2, :cond_1

    .line 26
    .line 27
    invoke-static {p0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 28
    .line 29
    .line 30
    invoke-interface {v3}, Lg8/r;->onComplete()V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    const-wide/16 v2, 0x1

    .line 35
    .line 36
    add-long/2addr v0, v2

    .line 37
    iput-wide v0, p0, Ls8/k4;->l:J

    .line 38
    .line 39
    return-void
.end method
