.class public final Ls8/da;
.super Lo8/p;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Li8/b;
.implements Ljava/lang/Runnable;


# static fields
.field public static final x:Ljava/lang/Object;


# instance fields
.field public final p:J

.field public final q:Ljava/util/concurrent/TimeUnit;

.field public final r:Lg8/v;

.field public final s:I

.field public t:Li8/b;

.field public u:Lc9/f;

.field public final v:Ll8/g;

.field public volatile w:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ls8/da;->x:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lz8/e;JLjava/util/concurrent/TimeUnit;Lg8/v;I)V
    .locals 1

    .line 1
    new-instance v0, Lu8/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lu8/b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, v0}, Lo8/p;-><init>(Lg8/r;Ln8/e;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Ll8/g;

    .line 10
    .line 11
    invoke-direct {p1}, Ll8/g;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Ls8/da;->v:Ll8/g;

    .line 15
    .line 16
    iput-wide p2, p0, Ls8/da;->p:J

    .line 17
    .line 18
    iput-object p4, p0, Ls8/da;->q:Ljava/util/concurrent/TimeUnit;

    .line 19
    .line 20
    iput-object p5, p0, Ls8/da;->r:Lg8/v;

    .line 21
    .line 22
    iput p6, p0, Ls8/da;->s:I

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lo8/p;->m:Z

    .line 3
    .line 4
    return-void
.end method

.method public final onComplete()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lo8/p;->n:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lo8/p;->m0()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Ls8/da;->q0()V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lo8/p;->k:Lg8/r;

    .line 14
    .line 15
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lo8/p;->o:Ljava/lang/Throwable;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lo8/p;->n:Z

    .line 5
    .line 6
    invoke-virtual {p0}, Lo8/p;->m0()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Ls8/da;->q0()V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lo8/p;->k:Lg8/r;

    .line 16
    .line 17
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Ls8/da;->w:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p0}, Lo8/p;->n0()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Ls8/da;->u:Lc9/f;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lc9/f;->onNext(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    const/4 p1, -0x1

    .line 18
    iget-object v0, p0, Lo8/p;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-nez p1, :cond_2

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    iget-object v0, p0, Lo8/p;->l:Ln8/e;

    .line 28
    .line 29
    invoke-interface {v0, p1}, Ln8/f;->offer(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lo8/p;->m0()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_2

    .line 37
    .line 38
    :goto_0
    return-void

    .line 39
    :cond_2
    invoke-virtual {p0}, Ls8/da;->q0()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 7

    .line 1
    iget-object v0, p0, Ls8/da;->t:Li8/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Ls8/da;->t:Li8/b;

    .line 10
    .line 11
    iget p1, p0, Ls8/da;->s:I

    .line 12
    .line 13
    new-instance v0, Lc9/f;

    .line 14
    .line 15
    invoke-direct {v0, p1}, Lc9/f;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Ls8/da;->u:Lc9/f;

    .line 19
    .line 20
    iget-object p1, p0, Lo8/p;->k:Lg8/r;

    .line 21
    .line 22
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Ls8/da;->u:Lc9/f;

    .line 26
    .line 27
    invoke-interface {p1, v0}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-boolean p1, p0, Lo8/p;->m:Z

    .line 31
    .line 32
    if-nez p1, :cond_0

    .line 33
    .line 34
    iget-object v0, p0, Ls8/da;->r:Lg8/v;

    .line 35
    .line 36
    iget-wide v2, p0, Ls8/da;->p:J

    .line 37
    .line 38
    iget-object v6, p0, Ls8/da;->q:Ljava/util/concurrent/TimeUnit;

    .line 39
    .line 40
    move-wide v4, v2

    .line 41
    move-object v1, p0

    .line 42
    invoke-virtual/range {v0 .. v6}, Lg8/v;->e(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iget-object v0, v1, Ls8/da;->v:Ll8/g;

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    invoke-static {v0, p1}, Ll8/c;->c(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_0
    move-object v1, p0

    .line 56
    return-void
.end method

.method public final q0()V
    .locals 8

    .line 1
    sget-object v0, Ls8/da;->x:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lo8/p;->l:Ln8/e;

    .line 4
    .line 5
    check-cast v1, Lu8/b;

    .line 6
    .line 7
    iget-object v2, p0, Lo8/p;->k:Lg8/r;

    .line 8
    .line 9
    iget-object v3, p0, Ls8/da;->u:Lc9/f;

    .line 10
    .line 11
    const/4 v4, 0x1

    .line 12
    :cond_0
    :goto_0
    iget-boolean v5, p0, Ls8/da;->w:Z

    .line 13
    .line 14
    iget-boolean v6, p0, Lo8/p;->n:Z

    .line 15
    .line 16
    invoke-virtual {v1}, Lu8/b;->poll()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v7

    .line 20
    if-eqz v6, :cond_3

    .line 21
    .line 22
    if-eqz v7, :cond_1

    .line 23
    .line 24
    if-ne v7, v0, :cond_3

    .line 25
    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    iput-object v0, p0, Ls8/da;->u:Lc9/f;

    .line 28
    .line 29
    invoke-virtual {v1}, Lu8/b;->clear()V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lo8/p;->o:Ljava/lang/Throwable;

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    invoke-virtual {v3, v0}, Lc9/f;->onError(Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    invoke-virtual {v3}, Lc9/f;->onComplete()V

    .line 41
    .line 42
    .line 43
    :goto_1
    iget-object v0, p0, Ls8/da;->v:Ll8/g;

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_3
    if-nez v7, :cond_4

    .line 53
    .line 54
    neg-int v4, v4

    .line 55
    iget-object v5, p0, Lo8/p;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 56
    .line 57
    invoke-virtual {v5, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-nez v4, :cond_0

    .line 62
    .line 63
    return-void

    .line 64
    :cond_4
    if-ne v7, v0, :cond_6

    .line 65
    .line 66
    invoke-virtual {v3}, Lc9/f;->onComplete()V

    .line 67
    .line 68
    .line 69
    if-nez v5, :cond_5

    .line 70
    .line 71
    iget v3, p0, Ls8/da;->s:I

    .line 72
    .line 73
    new-instance v5, Lc9/f;

    .line 74
    .line 75
    invoke-direct {v5, v3}, Lc9/f;-><init>(I)V

    .line 76
    .line 77
    .line 78
    iput-object v5, p0, Ls8/da;->u:Lc9/f;

    .line 79
    .line 80
    invoke-interface {v2, v5}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    move-object v3, v5

    .line 84
    goto :goto_0

    .line 85
    :cond_5
    iget-object v5, p0, Ls8/da;->t:Li8/b;

    .line 86
    .line 87
    invoke-interface {v5}, Li8/b;->dispose()V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_6
    invoke-virtual {v3, v7}, Lc9/f;->onNext(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    goto :goto_0
.end method

.method public final run()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lo8/p;->m:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Ls8/da;->w:Z

    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lo8/p;->l:Ln8/e;

    .line 9
    .line 10
    sget-object v1, Ls8/da;->x:Ljava/lang/Object;

    .line 11
    .line 12
    invoke-interface {v0, v1}, Ln8/f;->offer(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lo8/p;->m0()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Ls8/da;->q0()V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method
