.class public final Ls8/v1;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;


# instance fields
.field public final synthetic j:I

.field public final k:Lg8/r;

.field public final l:Ll8/g;

.field public m:Z

.field public final n:Lg8/p;


# direct methods
.method public constructor <init>(Lg8/r;Lg8/p;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Ls8/v1;->j:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Ls8/v1;->k:Lg8/r;

    .line 3
    iput-object p2, p0, Ls8/v1;->n:Lg8/p;

    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Ls8/v1;->m:Z

    .line 5
    new-instance p1, Ll8/g;

    invoke-direct {p1}, Ll8/g;-><init>()V

    iput-object p1, p0, Ls8/v1;->l:Ll8/g;

    return-void
.end method

.method public constructor <init>(Ls8/w1;Ll8/g;Lg8/r;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Ls8/v1;->j:I

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ls8/v1;->n:Lg8/p;

    .line 7
    iput-object p2, p0, Ls8/v1;->l:Ll8/g;

    .line 8
    iput-object p3, p0, Ls8/v1;->k:Lg8/r;

    return-void
.end method


# virtual methods
.method public final onComplete()V
    .locals 3

    .line 1
    iget v0, p0, Ls8/v1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Ls8/v1;->m:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Ls8/v1;->m:Z

    .line 12
    .line 13
    iget-object v0, p0, Ls8/v1;->n:Lg8/p;

    .line 14
    .line 15
    invoke-interface {v0, p0}, Lg8/p;->subscribe(Lg8/r;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, p0, Ls8/v1;->k:Lg8/r;

    .line 20
    .line 21
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 22
    .line 23
    .line 24
    :goto_0
    return-void

    .line 25
    :pswitch_0
    iget-boolean v0, p0, Ls8/v1;->m:Z

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/4 v0, 0x1

    .line 31
    iput-boolean v0, p0, Ls8/v1;->m:Z

    .line 32
    .line 33
    iget-object v0, p0, Ls8/v1;->n:Lg8/p;

    .line 34
    .line 35
    check-cast v0, Ls8/w1;

    .line 36
    .line 37
    iget-object v0, v0, Ls8/w1;->j:Lg8/p;

    .line 38
    .line 39
    new-instance v1, Ls8/u1;

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    invoke-direct {v1, p0, v2}, Ls8/u1;-><init>(Lg8/r;I)V

    .line 43
    .line 44
    .line 45
    invoke-interface {v0, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 46
    .line 47
    .line 48
    :goto_1
    return-void

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/v1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/v1;->k:Lg8/r;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-boolean v0, p0, Ls8/v1;->m:Z

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x1

    .line 21
    iput-boolean v0, p0, Ls8/v1;->m:Z

    .line 22
    .line 23
    iget-object v0, p0, Ls8/v1;->k:Lg8/r;

    .line 24
    .line 25
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/v1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Ls8/v1;->m:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Ls8/v1;->m:Z

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Ls8/v1;->k:Lg8/r;

    .line 14
    .line 15
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_0
    invoke-virtual {p0}, Ls8/v1;->onComplete()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/v1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/v1;->l:Ll8/g;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-static {v0, p1}, Ll8/c;->d(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :pswitch_0
    iget-object v0, p0, Ls8/v1;->l:Ll8/g;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-static {v0, p1}, Ll8/c;->d(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
