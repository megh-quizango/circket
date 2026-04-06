.class public final Lja/f;
.super Lea/n0;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lk9/d;
.implements Li9/e;


# static fields
.field public static final synthetic q:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;


# instance fields
.field private volatile synthetic _reusableCancellableContinuation$volatile:Ljava/lang/Object;

.field public final m:Lea/y;

.field public final n:Li9/e;

.field public o:Ljava/lang/Object;

.field public final p:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-class v0, Ljava/lang/Object;

    .line 2
    .line 3
    const-string v1, "_reusableCancellableContinuation$volatile"

    .line 4
    .line 5
    const-class v2, Lja/f;

    .line 6
    .line 7
    invoke-static {v2, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lja/f;->q:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lea/y;Li9/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lea/y;",
            "Li9/e<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-direct {p0, v0}, Lea/n0;-><init>(I)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lja/f;->m:Lea/y;

    .line 6
    .line 7
    iput-object p2, p0, Lja/f;->n:Li9/e;

    .line 8
    .line 9
    sget-object p1, Lja/g;->a:Lja/x;

    .line 10
    .line 11
    iput-object p1, p0, Lja/f;->o:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-interface {p2}, Li9/e;->getContext()Li9/j;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p1}, Lja/z;->b(Li9/j;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lja/f;->p:Ljava/lang/Object;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final c()Li9/e;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final getCallerFrame()Lk9/d;
    .locals 2

    .line 1
    iget-object v0, p0, Lja/f;->n:Li9/e;

    .line 2
    .line 3
    instance-of v1, v0, Lk9/d;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lk9/d;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method

.method public final getContext()Li9/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lja/f;->n:Li9/e;

    .line 2
    .line 3
    invoke-interface {v0}, Li9/e;->getContext()Li9/j;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final h()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lja/f;->o:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v1, Lja/g;->a:Lja/x;

    .line 4
    .line 5
    iput-object v1, p0, Lja/f;->o:Ljava/lang/Object;

    .line 6
    .line 7
    return-object v0
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 8

    .line 1
    invoke-static {p1}, Ld9/u;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    move-object v2, p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v2, Lea/v;

    .line 11
    .line 12
    const/4 v3, 0x2

    .line 13
    const/4 v4, 0x0

    .line 14
    invoke-direct {v2, v0, v1, v3, v4}, Lea/v;-><init>(Ljava/lang/Throwable;ZILkotlin/jvm/internal/k;)V

    .line 15
    .line 16
    .line 17
    :goto_0
    iget-object v0, p0, Lja/f;->n:Li9/e;

    .line 18
    .line 19
    invoke-interface {v0}, Li9/e;->getContext()Li9/j;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    iget-object v4, p0, Lja/f;->m:Lea/y;

    .line 24
    .line 25
    invoke-virtual {v4, v3}, Lea/y;->isDispatchNeeded(Li9/j;)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    iput-object v2, p0, Lja/f;->o:Ljava/lang/Object;

    .line 32
    .line 33
    iput v1, p0, Lea/n0;->l:I

    .line 34
    .line 35
    invoke-interface {v0}, Li9/e;->getContext()Li9/j;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {v4, p1, p0}, Lea/y;->dispatch(Li9/j;Ljava/lang/Runnable;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_1
    invoke-static {}, Lea/d2;->a()Lea/v0;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    iget-wide v4, v3, Lea/v0;->j:J

    .line 48
    .line 49
    const-wide v6, 0x100000000L

    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    cmp-long v4, v4, v6

    .line 55
    .line 56
    if-ltz v4, :cond_2

    .line 57
    .line 58
    iput-object v2, p0, Lja/f;->o:Ljava/lang/Object;

    .line 59
    .line 60
    iput v1, p0, Lea/n0;->l:I

    .line 61
    .line 62
    invoke-virtual {v3, p0}, Lea/v0;->h(Lea/n0;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_2
    const/4 v1, 0x1

    .line 67
    invoke-virtual {v3, v1}, Lea/v0;->k(Z)V

    .line 68
    .line 69
    .line 70
    :try_start_0
    invoke-interface {v0}, Li9/e;->getContext()Li9/j;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    iget-object v4, p0, Lja/f;->p:Ljava/lang/Object;

    .line 75
    .line 76
    invoke-static {v2, v4}, Lja/z;->c(Li9/j;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    :try_start_1
    invoke-interface {v0, p1}, Li9/e;->resumeWith(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 81
    .line 82
    .line 83
    :try_start_2
    invoke-static {v2, v4}, Lja/z;->a(Li9/j;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_3
    invoke-virtual {v3}, Lea/v0;->m()Z

    .line 87
    .line 88
    .line 89
    move-result p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 90
    if-nez p1, :cond_3

    .line 91
    .line 92
    :goto_1
    invoke-virtual {v3, v1}, Lea/v0;->g(Z)V

    .line 93
    .line 94
    .line 95
    goto :goto_3

    .line 96
    :catchall_0
    move-exception p1

    .line 97
    goto :goto_2

    .line 98
    :catchall_1
    move-exception p1

    .line 99
    :try_start_3
    invoke-static {v2, v4}, Lja/z;->a(Li9/j;Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 103
    :goto_2
    :try_start_4
    invoke-virtual {p0, p1}, Lea/n0;->f(Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :goto_3
    return-void

    .line 108
    :catchall_2
    move-exception p1

    .line 109
    invoke-virtual {v3, v1}, Lea/v0;->g(Z)V

    .line 110
    .line 111
    .line 112
    throw p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "DispatchedContinuation["

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lja/f;->m:Lea/y;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lja/f;->n:Li9/e;

    .line 19
    .line 20
    invoke-static {v1}, Lea/f0;->c0(Li9/e;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const/16 v1, 0x5d

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    return-object v0
.end method
