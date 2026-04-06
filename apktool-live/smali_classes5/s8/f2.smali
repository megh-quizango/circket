.class public final Ls8/f2;
.super Lo8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic o:I

.field public final p:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lg8/r;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Ls8/f2;->o:I

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lo8/a;-><init>(Lg8/r;)V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Ls8/f2;->p:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onNext(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, Ls8/f2;->o:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lo8/a;->m:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget v0, p0, Lo8/a;->n:I

    .line 12
    .line 13
    iget-object v1, p0, Lo8/a;->j:Lg8/r;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-interface {v1, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    :try_start_0
    iget-object v0, p0, Ls8/f2;->p:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lk8/n;

    .line 25
    .line 26
    invoke-interface {v0, p1}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const-string v0, "The mapper function returned a null value."

    .line 31
    .line 32
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    invoke-interface {v1, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    invoke-virtual {p0, p1}, Lo8/a;->a(Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    :goto_0
    return-void

    .line 44
    :pswitch_0
    iget v0, p0, Lo8/a;->n:I

    .line 45
    .line 46
    iget-object v1, p0, Lo8/a;->j:Lg8/r;

    .line 47
    .line 48
    if-nez v0, :cond_2

    .line 49
    .line 50
    :try_start_1
    iget-object v0, p0, Ls8/f2;->p:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v0, Lk8/o;

    .line 53
    .line 54
    invoke-interface {v0, p1}, Lk8/o;->test(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    invoke-interface {v1, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :catchall_1
    move-exception p1

    .line 65
    invoke-virtual {p0, p1}, Lo8/a;->a(Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    const/4 p1, 0x0

    .line 70
    invoke-interface {v1, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    :cond_3
    :goto_1
    return-void

    .line 74
    :pswitch_1
    iget-object v0, p0, Lo8/a;->j:Lg8/r;

    .line 75
    .line 76
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iget v0, p0, Lo8/a;->n:I

    .line 80
    .line 81
    if-nez v0, :cond_4

    .line 82
    .line 83
    :try_start_2
    iget-object v0, p0, Ls8/f2;->p:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v0, Lk8/f;

    .line 86
    .line 87
    invoke-interface {v0, p1}, Lk8/f;->accept(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 88
    .line 89
    .line 90
    goto :goto_2

    .line 91
    :catchall_2
    move-exception p1

    .line 92
    invoke-virtual {p0, p1}, Lo8/a;->a(Ljava/lang/Throwable;)V

    .line 93
    .line 94
    .line 95
    :cond_4
    :goto_2
    return-void

    .line 96
    nop

    .line 97
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final poll()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Ls8/f2;->o:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lo8/a;->l:Ln8/b;

    .line 7
    .line 8
    invoke-interface {v0}, Ln8/f;->poll()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Ls8/f2;->p:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v1, Lk8/n;

    .line 17
    .line 18
    invoke-interface {v1, v0}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "The mapper function returned a null value."

    .line 23
    .line 24
    invoke-static {v0, v1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    :goto_0
    return-object v0

    .line 30
    :cond_1
    :pswitch_0
    iget-object v0, p0, Lo8/a;->l:Ln8/b;

    .line 31
    .line 32
    invoke-interface {v0}, Ln8/f;->poll()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    iget-object v1, p0, Ls8/f2;->p:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v1, Lk8/o;

    .line 41
    .line 42
    invoke-interface {v1, v0}, Lk8/o;->test(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    :cond_2
    return-object v0

    .line 49
    :pswitch_1
    iget-object v0, p0, Lo8/a;->l:Ln8/b;

    .line 50
    .line 51
    invoke-interface {v0}, Ln8/f;->poll()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    if-eqz v0, :cond_3

    .line 56
    .line 57
    iget-object v1, p0, Ls8/f2;->p:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v1, Lk8/f;

    .line 60
    .line 61
    invoke-interface {v1, v0}, Lk8/f;->accept(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    :cond_3
    return-object v0

    .line 65
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
