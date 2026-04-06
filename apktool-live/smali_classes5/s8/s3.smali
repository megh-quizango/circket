.class public final Ls8/s3;
.super Lg8/l;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final j:Ljava/util/concurrent/Callable;

.field public final k:Lk8/c;

.field public final l:Lk8/f;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Callable;Lk8/c;Lk8/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Callable<",
            "Ljava/lang/Object;",
            ">;",
            "Lk8/c;",
            "Lk8/f;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lg8/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/s3;->j:Ljava/util/concurrent/Callable;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/s3;->k:Lk8/c;

    .line 7
    .line 8
    iput-object p3, p0, Ls8/s3;->l:Lk8/f;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 5

    .line 1
    :try_start_0
    iget-object v0, p0, Ls8/s3;->j:Ljava/util/concurrent/Callable;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 7
    new-instance v1, Ls8/r3;

    .line 8
    .line 9
    iget-object v2, p0, Ls8/s3;->k:Lk8/c;

    .line 10
    .line 11
    iget-object v3, p0, Ls8/s3;->l:Lk8/f;

    .line 12
    .line 13
    invoke-direct {v1, p1, v2, v3, v0}, Ls8/r3;-><init>(Lg8/r;Lk8/c;Lk8/f;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1, v1}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, v1, Ls8/r3;->l:Ljava/lang/Object;

    .line 20
    .line 21
    iget-boolean v0, v1, Ls8/r3;->m:Z

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iput-object v3, v1, Ls8/r3;->l:Ljava/lang/Object;

    .line 27
    .line 28
    invoke-virtual {v1, p1}, Ls8/r3;->a(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    iget-boolean v0, v1, Ls8/r3;->m:Z

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iput-object v3, v1, Ls8/r3;->l:Ljava/lang/Object;

    .line 37
    .line 38
    invoke-virtual {v1, p1}, Ls8/r3;->a(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_1
    const/4 v0, 0x1

    .line 43
    :try_start_1
    invoke-interface {v2, p1, v1}, Lk8/c;->apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    iget-boolean v4, v1, Ls8/r3;->n:Z

    .line 48
    .line 49
    if-eqz v4, :cond_0

    .line 50
    .line 51
    iput-boolean v0, v1, Ls8/r3;->m:Z

    .line 52
    .line 53
    iput-object v3, v1, Ls8/r3;->l:Ljava/lang/Object;

    .line 54
    .line 55
    invoke-virtual {v1, p1}, Ls8/r3;->a(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :catchall_0
    move-exception v2

    .line 60
    invoke-static {v2}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
    iput-object v3, v1, Ls8/r3;->l:Ljava/lang/Object;

    .line 64
    .line 65
    iput-boolean v0, v1, Ls8/r3;->m:Z

    .line 66
    .line 67
    iget-boolean v3, v1, Ls8/r3;->n:Z

    .line 68
    .line 69
    if-eqz v3, :cond_2

    .line 70
    .line 71
    invoke-static {v2}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    iput-boolean v0, v1, Ls8/r3;->n:Z

    .line 76
    .line 77
    iget-object v0, v1, Ls8/r3;->j:Lg8/r;

    .line 78
    .line 79
    invoke-interface {v0, v2}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    :goto_0
    invoke-virtual {v1, p1}, Ls8/r3;->a(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :catchall_1
    move-exception v0

    .line 87
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    invoke-static {v0, p1}, Ll8/d;->c(Ljava/lang/Throwable;Lg8/r;)V

    .line 91
    .line 92
    .line 93
    return-void
.end method
