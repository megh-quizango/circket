.class public final Lj4/b;
.super Landroid/os/Handler;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic a:Lj4/c;


# direct methods
.method public constructor <init>(Lj4/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lj4/b;->a:Lj4/c;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)V
    .locals 10

    .line 1
    iget-object p1, p0, Lj4/b;->a:Lj4/c;

    .line 2
    .line 3
    monitor-enter p1

    .line 4
    :try_start_0
    iget-object v0, p0, Lj4/b;->a:Lj4/c;

    .line 5
    .line 6
    iget-wide v1, v0, Lj4/c;->d:J

    .line 7
    .line 8
    const-wide/16 v3, 0x0

    .line 9
    .line 10
    cmp-long v5, v1, v3

    .line 11
    .line 12
    if-lez v5, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-wide v0, v0, Lj4/c;->f:J

    .line 16
    .line 17
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 18
    .line 19
    .line 20
    move-result-wide v5

    .line 21
    sub-long v1, v0, v5

    .line 22
    .line 23
    cmp-long v0, v1, v3

    .line 24
    .line 25
    if-gez v0, :cond_1

    .line 26
    .line 27
    move-wide v1, v3

    .line 28
    :cond_1
    :goto_0
    cmp-long v0, v1, v3

    .line 29
    .line 30
    const/4 v5, 0x1

    .line 31
    if-gtz v0, :cond_2

    .line 32
    .line 33
    iget-object v0, p0, Lj4/b;->a:Lj4/c;

    .line 34
    .line 35
    iget-object v0, v0, Lj4/c;->b:Lj4/b;

    .line 36
    .line 37
    invoke-virtual {v0, v5}, Landroid/os/Handler;->removeMessages(I)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lj4/b;->a:Lj4/c;

    .line 41
    .line 42
    invoke-virtual {v0}, Lj4/c;->a()V

    .line 43
    .line 44
    .line 45
    goto :goto_2

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    goto :goto_3

    .line 48
    :cond_2
    iget-object v0, p0, Lj4/b;->a:Lj4/c;

    .line 49
    .line 50
    iget-wide v6, v0, Lj4/c;->a:J

    .line 51
    .line 52
    cmp-long v0, v1, v6

    .line 53
    .line 54
    if-gez v0, :cond_3

    .line 55
    .line 56
    invoke-virtual {p0, v5}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {p0, v0, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_3
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 65
    .line 66
    .line 67
    move-result-wide v0

    .line 68
    iget-object v2, p0, Lj4/b;->a:Lj4/c;

    .line 69
    .line 70
    iget-wide v6, v2, Lj4/c;->a:J

    .line 71
    .line 72
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 73
    .line 74
    .line 75
    move-result-wide v8

    .line 76
    sub-long/2addr v8, v0

    .line 77
    sub-long/2addr v6, v8

    .line 78
    :goto_1
    cmp-long v0, v6, v3

    .line 79
    .line 80
    if-gez v0, :cond_4

    .line 81
    .line 82
    iget-object v0, p0, Lj4/b;->a:Lj4/c;

    .line 83
    .line 84
    iget-wide v0, v0, Lj4/c;->a:J

    .line 85
    .line 86
    add-long/2addr v6, v0

    .line 87
    goto :goto_1

    .line 88
    :cond_4
    invoke-virtual {p0, v5}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {p0, v0, v6, v7}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    .line 94
    .line 95
    :goto_2
    :try_start_1
    monitor-exit p1

    .line 96
    return-void

    .line 97
    :catchall_1
    move-exception v0

    .line 98
    goto :goto_4

    .line 99
    :goto_3
    throw v0

    .line 100
    :goto_4
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 101
    throw v0
.end method
