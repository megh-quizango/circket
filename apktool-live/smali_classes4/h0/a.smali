.class public final Lh0/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/util/concurrent/Callable;
.implements Lk8/n;


# instance fields
.field public final synthetic j:I

.field public final k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lh0/a;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lh0/a;->k:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p1, p0, Lh0/a;->k:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p1
.end method

.method public final call()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lh0/a;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lh0/a;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroidx/media3/exoplayer/a;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/media3/exoplayer/a;->run()V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    return-object v0

    .line 15
    :pswitch_0
    iget-object v0, p0, Lh0/a;->k:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, Lg8/l;

    .line 18
    .line 19
    invoke-virtual {v0}, Lg8/l;->replay()Ly8/a;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0

    .line 24
    :pswitch_1
    iget-object v0, p0, Lh0/a;->k:Ljava/lang/Object;

    .line 25
    .line 26
    return-object v0

    .line 27
    :pswitch_2
    iget-object v0, p0, Lh0/a;->k:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Lh0/e;

    .line 30
    .line 31
    monitor-enter v0

    .line 32
    :try_start_0
    iget-object v1, p0, Lh0/a;->k:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v1, Lh0/e;

    .line 35
    .line 36
    iget-object v2, v1, Lh0/e;->r:Ljava/io/BufferedWriter;

    .line 37
    .line 38
    if-nez v2, :cond_0

    .line 39
    .line 40
    monitor-exit v0

    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception v1

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    invoke-virtual {v1}, Lh0/e;->n()V

    .line 45
    .line 46
    .line 47
    iget-object v1, p0, Lh0/a;->k:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v1, Lh0/e;

    .line 50
    .line 51
    invoke-virtual {v1}, Lh0/e;->g()Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_1

    .line 56
    .line 57
    iget-object v1, p0, Lh0/a;->k:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v1, Lh0/e;

    .line 60
    .line 61
    invoke-virtual {v1}, Lh0/e;->l()V

    .line 62
    .line 63
    .line 64
    iget-object v1, p0, Lh0/a;->k:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v1, Lh0/e;

    .line 67
    .line 68
    const/4 v2, 0x0

    .line 69
    iput v2, v1, Lh0/e;->t:I

    .line 70
    .line 71
    :cond_1
    monitor-exit v0

    .line 72
    :goto_0
    const/4 v0, 0x0

    .line 73
    return-object v0

    .line 74
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    throw v1

    .line 76
    nop

    .line 77
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
