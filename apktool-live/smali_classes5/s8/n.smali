.class public final Ls8/n;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;


# instance fields
.field public final synthetic j:I

.field public final k:Lg8/x;

.field public final l:Lk8/o;

.field public m:Li8/b;

.field public n:Z


# direct methods
.method public synthetic constructor <init>(Lg8/x;Lk8/o;I)V
    .locals 0

    .line 1
    iput p3, p0, Ls8/n;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Ls8/n;->k:Lg8/x;

    .line 4
    .line 5
    iput-object p2, p0, Ls8/n;->l:Lk8/o;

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
    iget v0, p0, Ls8/n;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/n;->m:Li8/b;

    .line 7
    .line 8
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, Ls8/n;->m:Li8/b;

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
    .locals 2

    .line 1
    iget v0, p0, Ls8/n;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Ls8/n;->n:Z

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Ls8/n;->n:Z

    .line 12
    .line 13
    iget-object v0, p0, Ls8/n;->k:Lg8/x;

    .line 14
    .line 15
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-interface {v0, v1}, Lg8/x;->onSuccess(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void

    .line 21
    :pswitch_0
    iget-boolean v0, p0, Ls8/n;->n:Z

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 v0, 0x1

    .line 27
    iput-boolean v0, p0, Ls8/n;->n:Z

    .line 28
    .line 29
    iget-object v0, p0, Ls8/n;->k:Lg8/x;

    .line 30
    .line 31
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 32
    .line 33
    invoke-interface {v0, v1}, Lg8/x;->onSuccess(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    return-void

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/n;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Ls8/n;->n:Z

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
    iput-boolean v0, p0, Ls8/n;->n:Z

    .line 16
    .line 17
    iget-object v0, p0, Ls8/n;->k:Lg8/x;

    .line 18
    .line 19
    invoke-interface {v0, p1}, Lg8/x;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    return-void

    .line 23
    :pswitch_0
    iget-boolean v0, p0, Ls8/n;->n:Z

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
    iput-boolean v0, p0, Ls8/n;->n:Z

    .line 33
    .line 34
    iget-object v0, p0, Ls8/n;->k:Lg8/x;

    .line 35
    .line 36
    invoke-interface {v0, p1}, Lg8/x;->onError(Ljava/lang/Throwable;)V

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
    .locals 1

    .line 1
    iget v0, p0, Ls8/n;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Ls8/n;->n:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    :try_start_0
    iget-object v0, p0, Ls8/n;->l:Lk8/o;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Lk8/o;->test(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    iput-boolean p1, p0, Ls8/n;->n:Z

    .line 21
    .line 22
    iget-object p1, p0, Ls8/n;->m:Li8/b;

    .line 23
    .line 24
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Ls8/n;->k:Lg8/x;

    .line 28
    .line 29
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 30
    .line 31
    invoke-interface {p1, v0}, Lg8/x;->onSuccess(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Ls8/n;->m:Li8/b;

    .line 40
    .line 41
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, p1}, Ls8/n;->onError(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    :cond_1
    :goto_0
    return-void

    .line 48
    :pswitch_0
    iget-boolean v0, p0, Ls8/n;->n:Z

    .line 49
    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    :try_start_1
    iget-object v0, p0, Ls8/n;->l:Lk8/o;

    .line 54
    .line 55
    invoke-interface {v0, p1}, Lk8/o;->test(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 59
    if-nez p1, :cond_3

    .line 60
    .line 61
    const/4 p1, 0x1

    .line 62
    iput-boolean p1, p0, Ls8/n;->n:Z

    .line 63
    .line 64
    iget-object p1, p0, Ls8/n;->m:Li8/b;

    .line 65
    .line 66
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 67
    .line 68
    .line 69
    iget-object p1, p0, Ls8/n;->k:Lg8/x;

    .line 70
    .line 71
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 72
    .line 73
    invoke-interface {p1, v0}, Lg8/x;->onSuccess(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :catchall_1
    move-exception p1

    .line 78
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 79
    .line 80
    .line 81
    iget-object v0, p0, Ls8/n;->m:Li8/b;

    .line 82
    .line 83
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, p1}, Ls8/n;->onError(Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    :cond_3
    :goto_1
    return-void

    .line 90
    nop

    .line 91
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/n;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/n;->m:Li8/b;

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
    iput-object p1, p0, Ls8/n;->m:Li8/b;

    .line 15
    .line 16
    iget-object p1, p0, Ls8/n;->k:Lg8/x;

    .line 17
    .line 18
    invoke-interface {p1, p0}, Lg8/x;->onSubscribe(Li8/b;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void

    .line 22
    :pswitch_0
    iget-object v0, p0, Ls8/n;->m:Li8/b;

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
    iput-object p1, p0, Ls8/n;->m:Li8/b;

    .line 31
    .line 32
    iget-object p1, p0, Ls8/n;->k:Lg8/x;

    .line 33
    .line 34
    invoke-interface {p1, p0}, Lg8/x;->onSubscribe(Li8/b;)V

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
