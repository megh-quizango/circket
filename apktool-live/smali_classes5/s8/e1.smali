.class public final Ls8/e1;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;


# instance fields
.field public final synthetic j:I

.field public final k:Ljava/lang/Object;

.field public l:J

.field public m:Li8/b;


# direct methods
.method public constructor <init>(Lg8/r;J)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Ls8/e1;->j:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Ls8/e1;->k:Ljava/lang/Object;

    .line 4
    iput-wide p2, p0, Ls8/e1;->l:J

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Ls8/e1;->j:I

    iput-object p1, p0, Ls8/e1;->k:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget v0, p0, Ls8/e1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/e1;->m:Li8/b;

    .line 7
    .line 8
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 9
    .line 10
    .line 11
    sget-object v0, Ll8/c;->j:Ll8/c;

    .line 12
    .line 13
    iput-object v0, p0, Ls8/e1;->m:Li8/b;

    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    iget-object v0, p0, Ls8/e1;->m:Li8/b;

    .line 17
    .line 18
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    iget-object v0, p0, Ls8/e1;->m:Li8/b;

    .line 23
    .line 24
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onComplete()V
    .locals 3

    .line 1
    iget v0, p0, Ls8/e1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object v0, Ll8/c;->j:Ll8/c;

    .line 7
    .line 8
    iput-object v0, p0, Ls8/e1;->m:Li8/b;

    .line 9
    .line 10
    iget-object v0, p0, Ls8/e1;->k:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lg8/x;

    .line 13
    .line 14
    iget-wide v1, p0, Ls8/e1;->l:J

    .line 15
    .line 16
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v0, v1}, Lg8/x;->onSuccess(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_0
    iget-object v0, p0, Ls8/e1;->k:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Lg8/r;

    .line 27
    .line 28
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :pswitch_1
    iget-object v0, p0, Ls8/e1;->k:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v0, Lg8/r;

    .line 35
    .line 36
    iget-wide v1, p0, Ls8/e1;->l:J

    .line 37
    .line 38
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-interface {v0, v1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/e1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object v0, Ll8/c;->j:Ll8/c;

    .line 7
    .line 8
    iput-object v0, p0, Ls8/e1;->m:Li8/b;

    .line 9
    .line 10
    iget-object v0, p0, Ls8/e1;->k:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lg8/x;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Lg8/x;->onError(Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object v0, p0, Ls8/e1;->k:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lg8/r;

    .line 21
    .line 22
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_1
    iget-object v0, p0, Ls8/e1;->k:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Lg8/r;

    .line 29
    .line 30
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    nop

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget v0, p0, Ls8/e1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Ls8/e1;->l:J

    .line 7
    .line 8
    const-wide/16 v2, 0x1

    .line 9
    .line 10
    add-long/2addr v0, v2

    .line 11
    iput-wide v0, p0, Ls8/e1;->l:J

    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-wide v0, p0, Ls8/e1;->l:J

    .line 15
    .line 16
    const-wide/16 v2, 0x0

    .line 17
    .line 18
    cmp-long v2, v0, v2

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    const-wide/16 v2, 0x1

    .line 23
    .line 24
    sub-long/2addr v0, v2

    .line 25
    iput-wide v0, p0, Ls8/e1;->l:J

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, p0, Ls8/e1;->k:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v0, Lg8/r;

    .line 31
    .line 32
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void

    .line 36
    :pswitch_1
    iget-wide v0, p0, Ls8/e1;->l:J

    .line 37
    .line 38
    const-wide/16 v2, 0x1

    .line 39
    .line 40
    add-long/2addr v0, v2

    .line 41
    iput-wide v0, p0, Ls8/e1;->l:J

    .line 42
    .line 43
    return-void

    .line 44
    nop

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/e1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/e1;->m:Li8/b;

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
    iput-object p1, p0, Ls8/e1;->m:Li8/b;

    .line 15
    .line 16
    iget-object p1, p0, Ls8/e1;->k:Ljava/lang/Object;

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
    iget-object v0, p0, Ls8/e1;->m:Li8/b;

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
    iput-object p1, p0, Ls8/e1;->m:Li8/b;

    .line 33
    .line 34
    iget-object p1, p0, Ls8/e1;->k:Ljava/lang/Object;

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
    iget-object v0, p0, Ls8/e1;->m:Li8/b;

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
    iput-object p1, p0, Ls8/e1;->m:Li8/b;

    .line 51
    .line 52
    iget-object p1, p0, Ls8/e1;->k:Ljava/lang/Object;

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
    nop

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
