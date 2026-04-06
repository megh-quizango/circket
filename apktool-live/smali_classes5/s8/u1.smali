.class public final Ls8/u1;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;


# instance fields
.field public final synthetic j:I

.field public final k:Lg8/r;


# direct methods
.method public synthetic constructor <init>(Lg8/r;I)V
    .locals 0

    .line 1
    iput p2, p0, Ls8/u1;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Ls8/u1;->k:Lg8/r;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private final a()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final onComplete()V
    .locals 2

    .line 1
    iget v0, p0, Ls8/u1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :pswitch_0
    iget-object v0, p0, Ls8/u1;->k:Lg8/r;

    .line 8
    .line 9
    check-cast v0, Ls8/h7;

    .line 10
    .line 11
    iget-object v1, v0, Ls8/h7;->m:Li8/b;

    .line 12
    .line 13
    invoke-interface {v1}, Li8/b;->dispose()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ls8/h7;->a()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_1
    iget-object v0, p0, Ls8/u1;->k:Lg8/r;

    .line 21
    .line 22
    check-cast v0, Ls8/v1;

    .line 23
    .line 24
    iget-object v0, v0, Ls8/v1;->k:Lg8/r;

    .line 25
    .line 26
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget v0, p0, Ls8/u1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/u1;->k:Lg8/r;

    .line 7
    .line 8
    check-cast v0, Ls8/ha;

    .line 9
    .line 10
    iget-object v1, v0, Ls8/ha;->l:Ljava/util/concurrent/atomic/AtomicReference;

    .line 11
    .line 12
    invoke-static {v1}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 13
    .line 14
    .line 15
    iget-object v0, v0, Ls8/ha;->j:Lz8/e;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lz8/e;->onError(Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    iget-object v0, p0, Ls8/u1;->k:Lg8/r;

    .line 22
    .line 23
    check-cast v0, Ls8/h7;

    .line 24
    .line 25
    iget-object v1, v0, Ls8/h7;->m:Li8/b;

    .line 26
    .line 27
    invoke-interface {v1}, Li8/b;->dispose()V

    .line 28
    .line 29
    .line 30
    iget-object v0, v0, Ls8/h7;->j:Lz8/e;

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Lz8/e;->onError(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :pswitch_1
    iget-object v0, p0, Ls8/u1;->k:Lg8/r;

    .line 37
    .line 38
    check-cast v0, Ls8/v1;

    .line 39
    .line 40
    iget-object v0, v0, Ls8/v1;->k:Lg8/r;

    .line 41
    .line 42
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    nop

    .line 47
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/u1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/u1;->k:Lg8/r;

    .line 7
    .line 8
    check-cast v0, Ls8/ha;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object p1, p0, Ls8/u1;->k:Lg8/r;

    .line 15
    .line 16
    check-cast p1, Ls8/h7;

    .line 17
    .line 18
    invoke-virtual {p1}, Ls8/h7;->b()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    iget-object v0, p0, Ls8/u1;->k:Lg8/r;

    .line 23
    .line 24
    check-cast v0, Ls8/v1;

    .line 25
    .line 26
    iget-object v0, v0, Ls8/v1;->k:Lg8/r;

    .line 27
    .line 28
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/u1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/u1;->k:Lg8/r;

    .line 7
    .line 8
    check-cast v0, Ls8/ha;

    .line 9
    .line 10
    iget-object v0, v0, Ls8/ha;->m:Ljava/util/concurrent/atomic/AtomicReference;

    .line 11
    .line 12
    invoke-static {v0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    iget-object v0, p0, Ls8/u1;->k:Lg8/r;

    .line 17
    .line 18
    check-cast v0, Ls8/h7;

    .line 19
    .line 20
    iget-object v0, v0, Ls8/h7;->l:Ljava/util/concurrent/atomic/AtomicReference;

    .line 21
    .line 22
    invoke-static {v0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_1
    iget-object v0, p0, Ls8/u1;->k:Lg8/r;

    .line 27
    .line 28
    check-cast v0, Ls8/v1;

    .line 29
    .line 30
    iget-object v0, v0, Ls8/v1;->l:Ll8/g;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    invoke-static {v0, p1}, Ll8/c;->d(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
