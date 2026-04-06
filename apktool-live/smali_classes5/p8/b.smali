.class public final Lp8/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Lza/b;


# instance fields
.field public final synthetic j:I

.field public final k:Ljava/lang/Object;

.field public l:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lg8/g;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lp8/b;->j:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lp8/b;->k:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lg8/r;Ljava/util/concurrent/atomic/AtomicReference;I)V
    .locals 0

    .line 1
    iput p3, p0, Lp8/b;->j:I

    iput-object p1, p0, Lp8/b;->k:Ljava/lang/Object;

    iput-object p2, p0, Lp8/b;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public cancel()V
    .locals 1

    .line 1
    iget-object v0, p0, Lp8/b;->l:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Li8/b;

    .line 4
    .line 5
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onComplete()V
    .locals 1

    .line 1
    iget v0, p0, Lp8/b;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lp8/b;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lg8/r;

    .line 9
    .line 10
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Lp8/b;->k:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lc9/b;

    .line 17
    .line 18
    invoke-virtual {v0}, Lc9/b;->onComplete()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    iget-object v0, p0, Lp8/b;->k:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lg8/g;

    .line 25
    .line 26
    invoke-interface {v0}, Lg8/g;->onComplete()V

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
    .locals 1

    .line 1
    iget v0, p0, Lp8/b;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lp8/b;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lg8/r;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Lp8/b;->k:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lc9/b;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lc9/b;->onError(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    iget-object v0, p0, Lp8/b;->k:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lg8/g;

    .line 25
    .line 26
    invoke-interface {v0, p1}, Lg8/g;->onError(Ljava/lang/Throwable;)V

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

.method public final onNext(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, Lp8/b;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lp8/b;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lg8/r;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Lp8/b;->k:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lc9/b;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lc9/b;->onNext(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    iget-object v0, p0, Lp8/b;->k:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lg8/g;

    .line 25
    .line 26
    invoke-interface {v0, p1}, Lg8/g;->onNext(Ljava/lang/Object;)V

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

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget v0, p0, Lp8/b;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lp8/b;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 9
    .line 10
    invoke-static {v0, p1}, Ll8/c;->c(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Lp8/b;->l:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Ls8/p5;

    .line 17
    .line 18
    invoke-static {v0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    iput-object p1, p0, Lp8/b;->l:Ljava/lang/Object;

    .line 23
    .line 24
    iget-object p1, p0, Lp8/b;->k:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p1, Lg8/g;

    .line 27
    .line 28
    invoke-interface {p1, p0}, Lg8/g;->a(Lza/b;)V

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

.method public request(J)V
    .locals 0

    .line 1
    return-void
.end method
