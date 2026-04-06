.class public final Ls8/k7;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;


# instance fields
.field public final synthetic j:I

.field public final k:Lg8/r;

.field public final l:Lk8/c;

.field public m:Ljava/lang/Object;

.field public n:Li8/b;

.field public o:Z


# direct methods
.method public constructor <init>(Lg8/r;Lk8/c;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Ls8/k7;->j:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Ls8/k7;->k:Lg8/r;

    .line 3
    iput-object p2, p0, Ls8/k7;->l:Lk8/c;

    return-void
.end method

.method public constructor <init>(Lg8/r;Lk8/c;Ljava/lang/Object;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Ls8/k7;->j:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, Ls8/k7;->k:Lg8/r;

    .line 6
    iput-object p2, p0, Ls8/k7;->l:Lk8/c;

    .line 7
    iput-object p3, p0, Ls8/k7;->m:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget v0, p0, Ls8/k7;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/k7;->n:Li8/b;

    .line 7
    .line 8
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, Ls8/k7;->n:Li8/b;

    .line 13
    .line 14
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    nop

    .line 19
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onComplete()V
    .locals 1

    .line 1
    iget v0, p0, Ls8/k7;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Ls8/k7;->o:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Ls8/k7;->o:Z

    .line 13
    .line 14
    iget-object v0, p0, Ls8/k7;->k:Lg8/r;

    .line 15
    .line 16
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 17
    .line 18
    .line 19
    :goto_0
    return-void

    .line 20
    :pswitch_0
    iget-boolean v0, p0, Ls8/k7;->o:Z

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    const/4 v0, 0x1

    .line 26
    iput-boolean v0, p0, Ls8/k7;->o:Z

    .line 27
    .line 28
    iget-object v0, p0, Ls8/k7;->k:Lg8/r;

    .line 29
    .line 30
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 31
    .line 32
    .line 33
    :goto_1
    return-void

    .line 34
    nop

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/k7;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Ls8/k7;->o:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, Ls8/k7;->o:Z

    .line 16
    .line 17
    iget-object v0, p0, Ls8/k7;->k:Lg8/r;

    .line 18
    .line 19
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    return-void

    .line 23
    :pswitch_0
    iget-boolean v0, p0, Ls8/k7;->o:Z

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    const/4 v0, 0x1

    .line 32
    iput-boolean v0, p0, Ls8/k7;->o:Z

    .line 33
    .line 34
    iget-object v0, p0, Ls8/k7;->k:Lg8/r;

    .line 35
    .line 36
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    :goto_1
    return-void

    .line 40
    nop

    .line 41
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget v0, p0, Ls8/k7;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Ls8/k7;->o:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, Ls8/k7;->m:Ljava/lang/Object;

    .line 12
    .line 13
    :try_start_0
    iget-object v1, p0, Ls8/k7;->l:Lk8/c;

    .line 14
    .line 15
    invoke-interface {v1, v0, p1}, Lk8/c;->apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const-string v0, "The accumulator returned a null value"

    .line 20
    .line 21
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Ls8/k7;->m:Ljava/lang/Object;

    .line 25
    .line 26
    iget-object v0, p0, Ls8/k7;->k:Lg8/r;

    .line 27
    .line 28
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Ls8/k7;->n:Li8/b;

    .line 37
    .line 38
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, p1}, Ls8/k7;->onError(Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    :goto_0
    return-void

    .line 45
    :pswitch_0
    iget-boolean v0, p0, Ls8/k7;->o:Z

    .line 46
    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    iget-object v0, p0, Ls8/k7;->m:Ljava/lang/Object;

    .line 51
    .line 52
    iget-object v1, p0, Ls8/k7;->k:Lg8/r;

    .line 53
    .line 54
    if-nez v0, :cond_2

    .line 55
    .line 56
    iput-object p1, p0, Ls8/k7;->m:Ljava/lang/Object;

    .line 57
    .line 58
    invoke-interface {v1, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_2
    :try_start_1
    iget-object v2, p0, Ls8/k7;->l:Lk8/c;

    .line 63
    .line 64
    invoke-interface {v2, v0, p1}, Lk8/c;->apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    const-string v0, "The value returned by the accumulator is null"

    .line 69
    .line 70
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 71
    .line 72
    .line 73
    iput-object p1, p0, Ls8/k7;->m:Ljava/lang/Object;

    .line 74
    .line 75
    invoke-interface {v1, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :catchall_1
    move-exception p1

    .line 80
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, Ls8/k7;->n:Li8/b;

    .line 84
    .line 85
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, p1}, Ls8/k7;->onError(Ljava/lang/Throwable;)V

    .line 89
    .line 90
    .line 91
    :goto_1
    return-void

    .line 92
    nop

    .line 93
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/k7;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/k7;->n:Li8/b;

    .line 7
    .line 8
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iput-object p1, p0, Ls8/k7;->n:Li8/b;

    .line 15
    .line 16
    iget-object p1, p0, Ls8/k7;->k:Lg8/r;

    .line 17
    .line 18
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Ls8/k7;->m:Ljava/lang/Object;

    .line 22
    .line 23
    invoke-interface {p1, v0}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void

    .line 27
    :pswitch_0
    iget-object v0, p0, Ls8/k7;->n:Li8/b;

    .line 28
    .line 29
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iput-object p1, p0, Ls8/k7;->n:Li8/b;

    .line 36
    .line 37
    iget-object p1, p0, Ls8/k7;->k:Lg8/r;

    .line 38
    .line 39
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    return-void

    .line 43
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
