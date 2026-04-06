.class public final Ls8/a1;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Lg8/c;
.implements Li8/b;
.implements Lg8/i;
.implements Lg8/x;


# instance fields
.field public final synthetic j:I

.field public final k:Lg8/r;

.field public l:Z

.field public m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lg8/r;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Ls8/a1;->j:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ls8/a1;->k:Lg8/r;

    .line 7
    .line 8
    iput-object p2, p0, Ls8/a1;->m:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget v0, p0, Ls8/a1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    invoke-static {p0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_1
    invoke-static {p0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    nop

    .line 19
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onComplete()V
    .locals 2

    .line 1
    iget v0, p0, Ls8/a1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Ls8/a1;->l:Z

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-static {p0, v0}, Ll8/c;->c(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Ls8/a1;->m:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Lg8/y;

    .line 16
    .line 17
    iput-object v0, p0, Ls8/a1;->m:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v1, Lg8/w;

    .line 20
    .line 21
    invoke-virtual {v1, p0}, Lg8/w;->b(Lg8/x;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :pswitch_0
    iget-boolean v0, p0, Ls8/a1;->l:Z

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    iget-object v0, p0, Ls8/a1;->k:Lg8/r;

    .line 30
    .line 31
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v0, 0x1

    .line 36
    iput-boolean v0, p0, Ls8/a1;->l:Z

    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-static {p0, v0}, Ll8/c;->c(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, Ls8/a1;->m:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v1, Lg8/j;

    .line 45
    .line 46
    iput-object v0, p0, Ls8/a1;->m:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v1, Lg8/h;

    .line 49
    .line 50
    invoke-virtual {v1, p0}, Lg8/h;->b(Lg8/i;)V

    .line 51
    .line 52
    .line 53
    :goto_0
    return-void

    .line 54
    :pswitch_1
    iget-boolean v0, p0, Ls8/a1;->l:Z

    .line 55
    .line 56
    if-eqz v0, :cond_1

    .line 57
    .line 58
    iget-object v0, p0, Ls8/a1;->k:Lg8/r;

    .line 59
    .line 60
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    const/4 v0, 0x1

    .line 65
    iput-boolean v0, p0, Ls8/a1;->l:Z

    .line 66
    .line 67
    const/4 v0, 0x0

    .line 68
    invoke-static {p0, v0}, Ll8/c;->c(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 69
    .line 70
    .line 71
    iget-object v1, p0, Ls8/a1;->m:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v1, Lg8/d;

    .line 74
    .line 75
    iput-object v0, p0, Ls8/a1;->m:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v1, Lg8/b;

    .line 78
    .line 79
    invoke-virtual {v1, p0}, Lg8/b;->b(Lg8/c;)V

    .line 80
    .line 81
    .line 82
    :goto_1
    return-void

    .line 83
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/a1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/a1;->k:Lg8/r;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, Ls8/a1;->k:Lg8/r;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_1
    iget-object v0, p0, Ls8/a1;->k:Lg8/r;

    .line 19
    .line 20
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/a1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/a1;->k:Lg8/r;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, Ls8/a1;->k:Lg8/r;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_1
    iget-object v0, p0, Ls8/a1;->k:Lg8/r;

    .line 19
    .line 20
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/a1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-boolean p1, p0, Ls8/a1;->l:Z

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, Ls8/a1;->k:Lg8/r;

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
    invoke-static {p0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    iget-boolean p1, p0, Ls8/a1;->l:Z

    .line 29
    .line 30
    if-nez p1, :cond_1

    .line 31
    .line 32
    iget-object p1, p0, Ls8/a1;->k:Lg8/r;

    .line 33
    .line 34
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void

    .line 38
    :pswitch_1
    invoke-static {p0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    iget-boolean p1, p0, Ls8/a1;->l:Z

    .line 45
    .line 46
    if-nez p1, :cond_2

    .line 47
    .line 48
    iget-object p1, p0, Ls8/a1;->k:Lg8/r;

    .line 49
    .line 50
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    return-void

    .line 54
    nop

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/a1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/a1;->k:Lg8/r;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :pswitch_0
    iget-object v0, p0, Ls8/a1;->k:Lg8/r;

    .line 16
    .line 17
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
