.class public final Ls8/t5;
.super Lg8/l;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final j:J

.field public final k:J


# direct methods
.method public constructor <init>(JJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lg8/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Ls8/t5;->j:J

    .line 5
    .line 6
    iput-wide p3, p0, Ls8/t5;->k:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 7

    .line 1
    new-instance v0, Ls8/r5;

    .line 2
    .line 3
    iget-wide v1, p0, Ls8/t5;->k:J

    .line 4
    .line 5
    move-wide v4, v1

    .line 6
    iget-wide v2, p0, Ls8/t5;->j:J

    .line 7
    .line 8
    add-long/2addr v4, v2

    .line 9
    const/4 v6, 0x1

    .line 10
    move-object v1, p1

    .line 11
    invoke-direct/range {v0 .. v6}, Ls8/r5;-><init>(Lg8/r;JJI)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v1, v0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 15
    .line 16
    .line 17
    iget-boolean p1, v0, Ls8/r5;->n:Z

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    iget-wide v1, v0, Ls8/r5;->m:J

    .line 23
    .line 24
    :goto_0
    iget-wide v3, v0, Ls8/r5;->l:J

    .line 25
    .line 26
    cmp-long p1, v1, v3

    .line 27
    .line 28
    iget-object v3, v0, Ls8/r5;->k:Lg8/r;

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_1

    .line 37
    .line 38
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-interface {v3, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    const-wide/16 v3, 0x1

    .line 46
    .line 47
    add-long/2addr v1, v3

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-nez p1, :cond_2

    .line 54
    .line 55
    const/4 p1, 0x1

    .line 56
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicInteger;->lazySet(I)V

    .line 57
    .line 58
    .line 59
    invoke-interface {v3}, Lg8/r;->onComplete()V

    .line 60
    .line 61
    .line 62
    :cond_2
    :goto_1
    return-void
.end method
