.class public final Ls8/z1;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;


# instance fields
.field public final synthetic j:I

.field public k:Ljava/lang/Object;

.field public l:Li8/b;


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Ls8/z1;->j:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, Ls8/z1;->j:I

    iput-object p1, p0, Ls8/z1;->k:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method private final b(Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 2

    .line 1
    iget v0, p0, Ls8/z1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/z1;->l:Li8/b;

    .line 7
    .line 8
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, Ls8/z1;->l:Li8/b;

    .line 13
    .line 14
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_1
    iget-object v0, p0, Ls8/z1;->l:Li8/b;

    .line 19
    .line 20
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_2
    iget-object v0, p0, Ls8/z1;->l:Li8/b;

    .line 25
    .line 26
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :pswitch_3
    iget-object v0, p0, Ls8/z1;->l:Li8/b;

    .line 31
    .line 32
    sget-object v1, Lx8/e;->j:Lx8/e;

    .line 33
    .line 34
    iput-object v1, p0, Ls8/z1;->l:Li8/b;

    .line 35
    .line 36
    iput-object v1, p0, Ls8/z1;->k:Ljava/lang/Object;

    .line 37
    .line 38
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    nop

    .line 43
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onComplete()V
    .locals 2

    .line 1
    iget v0, p0, Ls8/z1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/z1;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lg8/c;

    .line 9
    .line 10
    invoke-interface {v0}, Lg8/c;->onComplete()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Ls8/z1;->k:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lg8/r;

    .line 17
    .line 18
    sget-object v1, Lg8/k;->b:Lg8/k;

    .line 19
    .line 20
    invoke-interface {v0, v1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :pswitch_1
    iget-object v0, p0, Ls8/z1;->k:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Lg8/r;

    .line 30
    .line 31
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :pswitch_2
    iget-object v0, p0, Ls8/z1;->k:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v0, Lg8/r;

    .line 38
    .line 39
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :pswitch_3
    iget-object v0, p0, Ls8/z1;->k:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v0, Lg8/r;

    .line 46
    .line 47
    sget-object v1, Lx8/e;->j:Lx8/e;

    .line 48
    .line 49
    iput-object v1, p0, Ls8/z1;->l:Li8/b;

    .line 50
    .line 51
    iput-object v1, p0, Ls8/z1;->k:Ljava/lang/Object;

    .line 52
    .line 53
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget v0, p0, Ls8/z1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/z1;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lg8/c;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Lg8/c;->onError(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    const-string v0, "error is null"

    .line 15
    .line 16
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    new-instance v0, Lg8/k;

    .line 20
    .line 21
    new-instance v1, Lx8/k;

    .line 22
    .line 23
    invoke-direct {v1, p1}, Lx8/k;-><init>(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {v0, v1}, Lg8/k;-><init>(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Ls8/z1;->k:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p1, Lg8/r;

    .line 32
    .line 33
    invoke-interface {p1, v0}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-interface {p1}, Lg8/r;->onComplete()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :pswitch_1
    iget-object v0, p0, Ls8/z1;->k:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v0, Lg8/r;

    .line 43
    .line 44
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :pswitch_2
    iget-object v0, p0, Ls8/z1;->k:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v0, Lg8/r;

    .line 51
    .line 52
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :pswitch_3
    iget-object v0, p0, Ls8/z1;->k:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v0, Lg8/r;

    .line 59
    .line 60
    sget-object v1, Lx8/e;->j:Lx8/e;

    .line 61
    .line 62
    iput-object v1, p0, Ls8/z1;->l:Li8/b;

    .line 63
    .line 64
    iput-object v1, p0, Ls8/z1;->k:Ljava/lang/Object;

    .line 65
    .line 66
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    nop

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, Ls8/z1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :pswitch_0
    iget-object v0, p0, Ls8/z1;->k:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lg8/r;

    .line 10
    .line 11
    const-string v1, "value is null"

    .line 12
    .line 13
    invoke-static {p1, v1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Lg8/k;

    .line 17
    .line 18
    invoke-direct {v1, p1}, Lg8/k;-><init>(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {v0, v1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    :pswitch_1
    return-void

    .line 25
    :pswitch_2
    iget-object v0, p0, Ls8/z1;->k:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v0, Lg8/r;

    .line 28
    .line 29
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_3
    iget-object v0, p0, Ls8/z1;->k:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, Lg8/r;

    .line 36
    .line 37
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/z1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ls8/z1;->l:Li8/b;

    .line 7
    .line 8
    iget-object p1, p0, Ls8/z1;->k:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p1, Lg8/c;

    .line 11
    .line 12
    invoke-interface {p1, p0}, Lg8/c;->onSubscribe(Li8/b;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    iget-object v0, p0, Ls8/z1;->l:Li8/b;

    .line 17
    .line 18
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object p1, p0, Ls8/z1;->l:Li8/b;

    .line 25
    .line 26
    iget-object p1, p0, Ls8/z1;->k:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p1, Lg8/r;

    .line 29
    .line 30
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void

    .line 34
    :pswitch_1
    iput-object p1, p0, Ls8/z1;->l:Li8/b;

    .line 35
    .line 36
    iget-object p1, p0, Ls8/z1;->k:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p1, Lg8/r;

    .line 39
    .line 40
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :pswitch_2
    iget-object v0, p0, Ls8/z1;->l:Li8/b;

    .line 45
    .line 46
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    iput-object p1, p0, Ls8/z1;->l:Li8/b;

    .line 53
    .line 54
    iget-object p1, p0, Ls8/z1;->k:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast p1, Lg8/r;

    .line 57
    .line 58
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 59
    .line 60
    .line 61
    :cond_1
    return-void

    .line 62
    :pswitch_3
    iget-object v0, p0, Ls8/z1;->l:Li8/b;

    .line 63
    .line 64
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    iput-object p1, p0, Ls8/z1;->l:Li8/b;

    .line 71
    .line 72
    iget-object p1, p0, Ls8/z1;->k:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast p1, Lg8/r;

    .line 75
    .line 76
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 77
    .line 78
    .line 79
    :cond_2
    return-void

    .line 80
    nop

    .line 81
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
