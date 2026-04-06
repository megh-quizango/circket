.class public final Ls8/q4;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;


# instance fields
.field public final synthetic j:I

.field public final k:Lg8/x;

.field public l:Ljava/lang/Object;

.field public m:Li8/b;

.field public n:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lg8/x;Ljava/lang/Object;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Ls8/q4;->j:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Ls8/q4;->k:Lg8/x;

    .line 3
    iput-object p2, p0, Ls8/q4;->l:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lg8/x;Lk8/c;Ljava/lang/Object;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Ls8/q4;->j:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, Ls8/q4;->k:Lg8/x;

    .line 6
    iput-object p3, p0, Ls8/q4;->l:Ljava/lang/Object;

    .line 7
    iput-object p2, p0, Ls8/q4;->n:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget v0, p0, Ls8/q4;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/q4;->m:Li8/b;

    .line 7
    .line 8
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, Ls8/q4;->m:Li8/b;

    .line 13
    .line 14
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 15
    .line 16
    .line 17
    sget-object v0, Ll8/c;->j:Ll8/c;

    .line 18
    .line 19
    iput-object v0, p0, Ls8/q4;->m:Li8/b;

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
    .locals 3

    .line 1
    iget v0, p0, Ls8/q4;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/q4;->l:Ljava/lang/Object;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iput-object v1, p0, Ls8/q4;->l:Ljava/lang/Object;

    .line 12
    .line 13
    iget-object v1, p0, Ls8/q4;->k:Lg8/x;

    .line 14
    .line 15
    invoke-interface {v1, v0}, Lg8/x;->onSuccess(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void

    .line 19
    :pswitch_0
    sget-object v0, Ll8/c;->j:Ll8/c;

    .line 20
    .line 21
    iput-object v0, p0, Ls8/q4;->m:Li8/b;

    .line 22
    .line 23
    iget-object v0, p0, Ls8/q4;->n:Ljava/lang/Object;

    .line 24
    .line 25
    iget-object v1, p0, Ls8/q4;->k:Lg8/x;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    iput-object v2, p0, Ls8/q4;->n:Ljava/lang/Object;

    .line 31
    .line 32
    invoke-interface {v1, v0}, Lg8/x;->onSuccess(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-object v0, p0, Ls8/q4;->l:Ljava/lang/Object;

    .line 37
    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    invoke-interface {v1, v0}, Lg8/x;->onSuccess(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 45
    .line 46
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 47
    .line 48
    .line 49
    invoke-interface {v1, v0}, Lg8/x;->onError(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    :goto_0
    return-void

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/q4;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/q4;->l:Ljava/lang/Object;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Ls8/q4;->l:Ljava/lang/Object;

    .line 12
    .line 13
    iget-object v0, p0, Ls8/q4;->k:Lg8/x;

    .line 14
    .line 15
    invoke-interface {v0, p1}, Lg8/x;->onError(Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    return-void

    .line 23
    :pswitch_0
    sget-object v0, Ll8/c;->j:Ll8/c;

    .line 24
    .line 25
    iput-object v0, p0, Ls8/q4;->m:Li8/b;

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput-object v0, p0, Ls8/q4;->n:Ljava/lang/Object;

    .line 29
    .line 30
    iget-object v0, p0, Ls8/q4;->k:Lg8/x;

    .line 31
    .line 32
    invoke-interface {v0, p1}, Lg8/x;->onError(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, Ls8/q4;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/q4;->l:Ljava/lang/Object;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    :try_start_0
    iget-object v1, p0, Ls8/q4;->n:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lk8/c;

    .line 13
    .line 14
    invoke-interface {v1, v0, p1}, Lk8/c;->apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string v0, "The reducer returned a null value"

    .line 19
    .line 20
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Ls8/q4;->l:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Ls8/q4;->m:Li8/b;

    .line 31
    .line 32
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, p1}, Ls8/q4;->onError(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    :goto_0
    return-void

    .line 39
    :pswitch_0
    iput-object p1, p0, Ls8/q4;->n:Ljava/lang/Object;

    .line 40
    .line 41
    return-void

    .line 42
    nop

    .line 43
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/q4;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/q4;->m:Li8/b;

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
    iput-object p1, p0, Ls8/q4;->m:Li8/b;

    .line 15
    .line 16
    iget-object p1, p0, Ls8/q4;->k:Lg8/x;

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
    iget-object v0, p0, Ls8/q4;->m:Li8/b;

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
    iput-object p1, p0, Ls8/q4;->m:Li8/b;

    .line 31
    .line 32
    iget-object p1, p0, Ls8/q4;->k:Lg8/x;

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
