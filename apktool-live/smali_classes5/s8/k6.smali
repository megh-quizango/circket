.class public final Ls8/k6;
.super Lg8/l;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic j:I

.field public final k:Lk8/n;

.field public final l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Lk8/n;I)V
    .locals 0

    .line 1
    iput p3, p0, Ls8/k6;->j:I

    .line 2
    .line 3
    invoke-direct {p0}, Lg8/l;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ls8/k6;->l:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p2, p0, Ls8/k6;->k:Lk8/n;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 3

    .line 1
    iget v0, p0, Ls8/k6;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Ls8/k6;->k:Lk8/n;

    .line 7
    .line 8
    iget-object v1, p0, Ls8/k6;->l:Ljava/lang/Object;

    .line 9
    .line 10
    invoke-interface {v0, v1}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v1, "The mapper returned a null ObservableSource"

    .line 15
    .line 16
    invoke-static {v0, v1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    check-cast v0, Lg8/p;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 20
    .line 21
    instance-of v1, v0, Ljava/util/concurrent/Callable;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    :try_start_1
    check-cast v0, Ljava/util/concurrent/Callable;

    .line 26
    .line 27
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    invoke-static {p1}, Ll8/d;->a(Lg8/r;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance v1, Ls8/j7;

    .line 38
    .line 39
    invoke-direct {v1, p1, v0}, Ls8/j7;-><init>(Lg8/r;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, v1}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Ls8/j7;->run()V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    move-exception v0

    .line 50
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    invoke-static {v0, p1}, Ll8/d;->c(Ljava/lang/Throwable;Lg8/r;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-interface {v0, p1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :catchall_1
    move-exception v0

    .line 62
    invoke-static {v0, p1}, Ll8/d;->c(Ljava/lang/Throwable;Lg8/r;)V

    .line 63
    .line 64
    .line 65
    :goto_0
    return-void

    .line 66
    :pswitch_0
    :try_start_2
    iget-object v0, p0, Ls8/k6;->l:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, Ljava/util/concurrent/Callable;

    .line 69
    .line 70
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const-string v1, "The connectableFactory returned a null ConnectableObservable"

    .line 75
    .line 76
    invoke-static {v0, v1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    check-cast v0, Ly8/a;

    .line 80
    .line 81
    iget-object v1, p0, Ls8/k6;->k:Lk8/n;

    .line 82
    .line 83
    invoke-interface {v1, v0}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    const-string v2, "The selector returned a null ObservableSource"

    .line 88
    .line 89
    invoke-static {v1, v2}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    check-cast v1, Lg8/p;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 93
    .line 94
    new-instance v2, Ls8/qa;

    .line 95
    .line 96
    invoke-direct {v2, p1}, Ls8/qa;-><init>(Lg8/r;)V

    .line 97
    .line 98
    .line 99
    invoke-interface {v1, v2}, Lg8/p;->subscribe(Lg8/r;)V

    .line 100
    .line 101
    .line 102
    new-instance p1, Lo3/x;

    .line 103
    .line 104
    const/16 v1, 0x8

    .line 105
    .line 106
    invoke-direct {p1, v2, v1}, Lo3/x;-><init>(Ljava/lang/Object;I)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, p1}, Ly8/a;->d(Lk8/f;)V

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :catchall_2
    move-exception v0

    .line 114
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 115
    .line 116
    .line 117
    invoke-static {v0, p1}, Ll8/d;->c(Ljava/lang/Throwable;Lg8/r;)V

    .line 118
    .line 119
    .line 120
    :goto_1
    return-void

    .line 121
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
