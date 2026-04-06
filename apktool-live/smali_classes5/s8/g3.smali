.class public final Ls8/g3;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;


# instance fields
.field public final synthetic j:I

.field public final k:Lg8/r;

.field public final l:Lk8/n;

.field public m:Li8/b;


# direct methods
.method public synthetic constructor <init>(Lg8/r;Lk8/n;I)V
    .locals 0

    .line 1
    iput p3, p0, Ls8/g3;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Ls8/g3;->k:Lg8/r;

    .line 4
    .line 5
    iput-object p2, p0, Ls8/g3;->l:Lk8/n;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget v0, p0, Ls8/g3;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/g3;->m:Li8/b;

    .line 7
    .line 8
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, Ls8/g3;->m:Li8/b;

    .line 13
    .line 14
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 15
    .line 16
    .line 17
    sget-object v0, Ll8/c;->j:Ll8/c;

    .line 18
    .line 19
    iput-object v0, p0, Ls8/g3;->m:Li8/b;

    .line 20
    .line 21
    return-void

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onComplete()V
    .locals 2

    .line 1
    iget v0, p0, Ls8/g3;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/g3;->k:Lg8/r;

    .line 7
    .line 8
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, Ls8/g3;->m:Li8/b;

    .line 13
    .line 14
    sget-object v1, Ll8/c;->j:Ll8/c;

    .line 15
    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iput-object v1, p0, Ls8/g3;->m:Li8/b;

    .line 20
    .line 21
    iget-object v0, p0, Ls8/g3;->k:Lg8/r;

    .line 22
    .line 23
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget v0, p0, Ls8/g3;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/g3;->k:Lg8/r;

    .line 7
    .line 8
    :try_start_0
    iget-object v1, p0, Ls8/g3;->l:Lk8/n;

    .line 9
    .line 10
    invoke-interface {v1, p1}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    new-instance v1, Ljava/lang/NullPointerException;

    .line 17
    .line 18
    const-string v2, "The supplied value is null"

    .line 19
    .line 20
    invoke-direct {v1, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 24
    .line 25
    .line 26
    invoke-interface {v0, v1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v0, v1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception v1

    .line 38
    invoke-static {v1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    new-instance v2, Lj8/b;

    .line 42
    .line 43
    filled-new-array {p1, v1}, [Ljava/lang/Throwable;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-direct {v2, p1}, Lj8/b;-><init>([Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {v0, v2}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    :goto_0
    return-void

    .line 54
    :pswitch_0
    iget-object v0, p0, Ls8/g3;->m:Li8/b;

    .line 55
    .line 56
    sget-object v1, Ll8/c;->j:Ll8/c;

    .line 57
    .line 58
    if-ne v0, v1, :cond_1

    .line 59
    .line 60
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    iput-object v1, p0, Ls8/g3;->m:Li8/b;

    .line 65
    .line 66
    iget-object v0, p0, Ls8/g3;->k:Lg8/r;

    .line 67
    .line 68
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    :goto_1
    return-void

    .line 72
    nop

    .line 73
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, Ls8/g3;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/g3;->k:Lg8/r;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, Ls8/g3;->m:Li8/b;

    .line 13
    .line 14
    sget-object v1, Ll8/c;->j:Ll8/c;

    .line 15
    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    :try_start_0
    iget-object v0, p0, Ls8/g3;->l:Lk8/n;

    .line 20
    .line 21
    invoke-interface {v0, p1}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Ljava/lang/Iterable;

    .line 26
    .line 27
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 31
    :goto_0
    :try_start_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    :try_start_2
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const-string v1, "The iterator returned a null value"

    .line 42
    .line 43
    invoke-static {v0, v1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 44
    .line 45
    .line 46
    iget-object v1, p0, Ls8/g3;->k:Lg8/r;

    .line 47
    .line 48
    invoke-interface {v1, v0}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :catchall_0
    move-exception p1

    .line 53
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Ls8/g3;->m:Li8/b;

    .line 57
    .line 58
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, p1}, Ls8/g3;->onError(Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :catchall_1
    move-exception p1

    .line 66
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Ls8/g3;->m:Li8/b;

    .line 70
    .line 71
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, p1}, Ls8/g3;->onError(Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :catchall_2
    move-exception p1

    .line 79
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, Ls8/g3;->m:Li8/b;

    .line 83
    .line 84
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, p1}, Ls8/g3;->onError(Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    :cond_1
    :goto_1
    return-void

    .line 91
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/g3;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/g3;->m:Li8/b;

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
    iput-object p1, p0, Ls8/g3;->m:Li8/b;

    .line 15
    .line 16
    iget-object p1, p0, Ls8/g3;->k:Lg8/r;

    .line 17
    .line 18
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void

    .line 22
    :pswitch_0
    iget-object v0, p0, Ls8/g3;->m:Li8/b;

    .line 23
    .line 24
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    iput-object p1, p0, Ls8/g3;->m:Li8/b;

    .line 31
    .line 32
    iget-object p1, p0, Ls8/g3;->k:Lg8/r;

    .line 33
    .line 34
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
