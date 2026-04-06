.class public final Ls8/e6;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/util/concurrent/atomic/AtomicInteger;


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/atomic/AtomicInteger;I)V
    .locals 0

    .line 1
    iput p2, p0, Ls8/e6;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Ls8/e6;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onComplete()V
    .locals 3

    .line 1
    iget v0, p0, Ls8/e6;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/e6;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    check-cast v0, Ls8/p8;

    .line 9
    .line 10
    iget-object v1, v0, Ls8/p8;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 11
    .line 12
    invoke-static {v1}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, Ls8/p8;->j:Lg8/r;

    .line 16
    .line 17
    iget-object v2, v0, Ls8/p8;->m:Lx8/c;

    .line 18
    .line 19
    invoke-static {v1, v0, v2}, Lp9/a;->B(Lg8/r;Ljava/util/concurrent/atomic/AtomicInteger;Lx8/c;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_0
    iget-object v0, p0, Ls8/e6;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 24
    .line 25
    check-cast v0, Ls8/f6;

    .line 26
    .line 27
    iget-object v1, v0, Ls8/f6;->o:Ljava/util/concurrent/atomic/AtomicReference;

    .line 28
    .line 29
    invoke-static {v1}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 30
    .line 31
    .line 32
    iget-object v1, v0, Ls8/f6;->k:Lg8/r;

    .line 33
    .line 34
    iget-object v2, v0, Ls8/f6;->m:Lx8/c;

    .line 35
    .line 36
    invoke-static {v1, v0, v2}, Lp9/a;->B(Lg8/r;Ljava/util/concurrent/atomic/AtomicInteger;Lx8/c;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :pswitch_1
    iget-object v0, p0, Ls8/e6;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 41
    .line 42
    check-cast v0, Ls8/f6;

    .line 43
    .line 44
    iget-object v1, v0, Ls8/f6;->o:Ljava/util/concurrent/atomic/AtomicReference;

    .line 45
    .line 46
    invoke-static {v1}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 47
    .line 48
    .line 49
    iget-object v1, v0, Ls8/f6;->k:Lg8/r;

    .line 50
    .line 51
    iget-object v2, v0, Ls8/f6;->m:Lx8/c;

    .line 52
    .line 53
    invoke-static {v1, v0, v2}, Lp9/a;->B(Lg8/r;Ljava/util/concurrent/atomic/AtomicInteger;Lx8/c;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget v0, p0, Ls8/e6;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/e6;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    check-cast v0, Ls8/p8;

    .line 9
    .line 10
    iget-object v1, v0, Ls8/p8;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 11
    .line 12
    invoke-static {v1}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, Ls8/p8;->j:Lg8/r;

    .line 16
    .line 17
    iget-object v2, v0, Ls8/p8;->m:Lx8/c;

    .line 18
    .line 19
    invoke-static {v1, p1, v0, v2}, Lp9/a;->C(Lg8/r;Ljava/lang/Throwable;Ljava/util/concurrent/atomic/AtomicInteger;Lx8/c;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_0
    iget-object v0, p0, Ls8/e6;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 24
    .line 25
    check-cast v0, Ls8/f6;

    .line 26
    .line 27
    iget-object v1, v0, Ls8/f6;->o:Ljava/util/concurrent/atomic/AtomicReference;

    .line 28
    .line 29
    invoke-static {v1}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 30
    .line 31
    .line 32
    iget-object v1, v0, Ls8/f6;->k:Lg8/r;

    .line 33
    .line 34
    iget-object v2, v0, Ls8/f6;->m:Lx8/c;

    .line 35
    .line 36
    invoke-static {v1, p1, v0, v2}, Lp9/a;->C(Lg8/r;Ljava/lang/Throwable;Ljava/util/concurrent/atomic/AtomicInteger;Lx8/c;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :pswitch_1
    iget-object v0, p0, Ls8/e6;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 41
    .line 42
    check-cast v0, Ls8/f6;

    .line 43
    .line 44
    iget-object v1, v0, Ls8/f6;->o:Ljava/util/concurrent/atomic/AtomicReference;

    .line 45
    .line 46
    invoke-static {v1}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 47
    .line 48
    .line 49
    iget-object v1, v0, Ls8/f6;->k:Lg8/r;

    .line 50
    .line 51
    iget-object v2, v0, Ls8/f6;->m:Lx8/c;

    .line 52
    .line 53
    invoke-static {v1, p1, v0, v2}, Lp9/a;->C(Lg8/r;Ljava/lang/Throwable;Ljava/util/concurrent/atomic/AtomicInteger;Lx8/c;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget p1, p0, Ls8/e6;->j:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Ls8/e6;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 10
    .line 11
    check-cast p1, Ls8/p8;

    .line 12
    .line 13
    iget-object v0, p1, Ls8/p8;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 14
    .line 15
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 16
    .line 17
    .line 18
    iget-object v0, p1, Ls8/p8;->j:Lg8/r;

    .line 19
    .line 20
    iget-object v1, p1, Ls8/p8;->m:Lx8/c;

    .line 21
    .line 22
    invoke-static {v0, p1, v1}, Lp9/a;->B(Lg8/r;Ljava/util/concurrent/atomic/AtomicInteger;Lx8/c;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_0
    iget-object p1, p0, Ls8/e6;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 27
    .line 28
    check-cast p1, Ls8/f6;

    .line 29
    .line 30
    invoke-virtual {p1}, Ls8/f6;->a()V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :pswitch_1
    iget-object p1, p0, Ls8/e6;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 35
    .line 36
    check-cast p1, Ls8/f6;

    .line 37
    .line 38
    invoke-virtual {p1}, Ls8/f6;->a()V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    nop

    .line 43
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/e6;->j:I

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
    return-void

    .line 10
    :pswitch_0
    invoke-static {p0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_1
    invoke-static {p0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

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
