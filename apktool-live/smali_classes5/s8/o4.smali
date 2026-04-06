.class public final Ls8/o4;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;


# instance fields
.field public final synthetic j:I

.field public k:Li8/b;

.field public l:Ljava/lang/Object;

.field public final m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Ls8/o4;->j:I

    iput-object p1, p0, Ls8/o4;->m:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/util/Collection;I)V
    .locals 0

    .line 2
    iput p3, p0, Ls8/o4;->j:I

    iput-object p1, p0, Ls8/o4;->m:Ljava/lang/Object;

    iput-object p2, p0, Ls8/o4;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget v0, p0, Ls8/o4;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/o4;->k:Li8/b;

    .line 7
    .line 8
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, Ls8/o4;->k:Li8/b;

    .line 13
    .line 14
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_1
    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, Ls8/o4;->l:Ljava/lang/Object;

    .line 20
    .line 21
    iget-object v0, p0, Ls8/o4;->k:Li8/b;

    .line 22
    .line 23
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :pswitch_2
    iget-object v0, p0, Ls8/o4;->k:Li8/b;

    .line 28
    .line 29
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 30
    .line 31
    .line 32
    sget-object v0, Ll8/c;->j:Ll8/c;

    .line 33
    .line 34
    iput-object v0, p0, Ls8/o4;->k:Li8/b;

    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onComplete()V
    .locals 3

    .line 1
    iget v0, p0, Ls8/o4;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/o4;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Ljava/util/Collection;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iput-object v1, p0, Ls8/o4;->l:Ljava/lang/Object;

    .line 12
    .line 13
    iget-object v1, p0, Ls8/o4;->m:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Lg8/x;

    .line 16
    .line 17
    invoke-interface {v1, v0}, Lg8/x;->onSuccess(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    iget-object v0, p0, Ls8/o4;->l:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Ljava/util/Collection;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    iput-object v1, p0, Ls8/o4;->l:Ljava/lang/Object;

    .line 27
    .line 28
    iget-object v1, p0, Ls8/o4;->m:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, Lg8/r;

    .line 31
    .line 32
    invoke-interface {v1, v0}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v1}, Lg8/r;->onComplete()V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :pswitch_1
    iget-object v0, p0, Ls8/o4;->m:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v0, Lg8/r;

    .line 42
    .line 43
    iget-object v1, p0, Ls8/o4;->l:Ljava/lang/Object;

    .line 44
    .line 45
    if-eqz v1, :cond_0

    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    iput-object v2, p0, Ls8/o4;->l:Ljava/lang/Object;

    .line 49
    .line 50
    invoke-interface {v0, v1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :pswitch_2
    iget-object v0, p0, Ls8/o4;->m:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v0, Lg8/i;

    .line 60
    .line 61
    sget-object v1, Ll8/c;->j:Ll8/c;

    .line 62
    .line 63
    iput-object v1, p0, Ls8/o4;->k:Li8/b;

    .line 64
    .line 65
    iget-object v1, p0, Ls8/o4;->l:Ljava/lang/Object;

    .line 66
    .line 67
    if-eqz v1, :cond_1

    .line 68
    .line 69
    const/4 v2, 0x0

    .line 70
    iput-object v2, p0, Ls8/o4;->l:Ljava/lang/Object;

    .line 71
    .line 72
    invoke-interface {v0, v1}, Lg8/i;->onSuccess(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    invoke-interface {v0}, Lg8/i;->onComplete()V

    .line 77
    .line 78
    .line 79
    :goto_0
    return-void

    .line 80
    nop

    .line 81
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/o4;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Ls8/o4;->l:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v0, p0, Ls8/o4;->m:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v0, Lg8/x;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Lg8/x;->onError(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :pswitch_0
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Ls8/o4;->l:Ljava/lang/Object;

    .line 19
    .line 20
    iget-object v0, p0, Ls8/o4;->m:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, Lg8/r;

    .line 23
    .line 24
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :pswitch_1
    const/4 v0, 0x0

    .line 29
    iput-object v0, p0, Ls8/o4;->l:Ljava/lang/Object;

    .line 30
    .line 31
    iget-object v0, p0, Ls8/o4;->m:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, Lg8/r;

    .line 34
    .line 35
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :pswitch_2
    sget-object v0, Ll8/c;->j:Ll8/c;

    .line 40
    .line 41
    iput-object v0, p0, Ls8/o4;->k:Li8/b;

    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    iput-object v0, p0, Ls8/o4;->l:Ljava/lang/Object;

    .line 45
    .line 46
    iget-object v0, p0, Ls8/o4;->m:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v0, Lg8/i;

    .line 49
    .line 50
    invoke-interface {v0, p1}, Lg8/i;->onError(Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    nop

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/o4;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/o4;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Ljava/util/Collection;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Ls8/o4;->l:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Ljava/util/Collection;

    .line 17
    .line 18
    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    iput-object p1, p0, Ls8/o4;->l:Ljava/lang/Object;

    .line 23
    .line 24
    return-void

    .line 25
    :pswitch_2
    iput-object p1, p0, Ls8/o4;->l:Ljava/lang/Object;

    .line 26
    .line 27
    return-void

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/o4;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/o4;->k:Li8/b;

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
    iput-object p1, p0, Ls8/o4;->k:Li8/b;

    .line 15
    .line 16
    iget-object p1, p0, Ls8/o4;->m:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p1, Lg8/x;

    .line 19
    .line 20
    invoke-interface {p1, p0}, Lg8/x;->onSubscribe(Li8/b;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void

    .line 24
    :pswitch_0
    iget-object v0, p0, Ls8/o4;->k:Li8/b;

    .line 25
    .line 26
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    iput-object p1, p0, Ls8/o4;->k:Li8/b;

    .line 33
    .line 34
    iget-object p1, p0, Ls8/o4;->m:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p1, Lg8/r;

    .line 37
    .line 38
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void

    .line 42
    :pswitch_1
    iget-object v0, p0, Ls8/o4;->k:Li8/b;

    .line 43
    .line 44
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    iput-object p1, p0, Ls8/o4;->k:Li8/b;

    .line 51
    .line 52
    iget-object p1, p0, Ls8/o4;->m:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p1, Lg8/r;

    .line 55
    .line 56
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 57
    .line 58
    .line 59
    :cond_2
    return-void

    .line 60
    :pswitch_2
    iget-object v0, p0, Ls8/o4;->k:Li8/b;

    .line 61
    .line 62
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_3

    .line 67
    .line 68
    iput-object p1, p0, Ls8/o4;->k:Li8/b;

    .line 69
    .line 70
    iget-object p1, p0, Ls8/o4;->m:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast p1, Lg8/i;

    .line 73
    .line 74
    invoke-interface {p1, p0}, Lg8/i;->onSubscribe(Li8/b;)V

    .line 75
    .line 76
    .line 77
    :cond_3
    return-void

    .line 78
    nop

    .line 79
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
