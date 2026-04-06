.class public Ll0/u;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ll0/z;
.implements Ll0/b0;


# static fields
.field public static final h:Z


# instance fields
.field public final a:Lcom/bumptech/glide/g;

.field public final b:Lb4/c;

.field public final c:Ln0/l;

.field public final d:Ll0/t;

.field public final e:Lg0/u0;

.field public final f:Ll0/r;

.field public final g:Ll0/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "Engine"

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    sput-boolean v0, Ll0/u;->h:Z

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Ln0/l;Ln0/a;Lo0/e;Lo0/e;Lo0/e;Lo0/e;Z)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll0/u;->c:Ln0/l;

    .line 5
    .line 6
    new-instance v0, Lf1/i;

    .line 7
    .line 8
    invoke-direct {v0, p2}, Lf1/i;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    new-instance p2, Ll0/d;

    .line 12
    .line 13
    invoke-direct {p2, p7}, Ll0/d;-><init>(Z)V

    .line 14
    .line 15
    .line 16
    iput-object p2, p0, Ll0/u;->g:Ll0/d;

    .line 17
    .line 18
    monitor-enter p0

    .line 19
    :try_start_0
    monitor-enter p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    :try_start_1
    iput-object p0, p2, Ll0/d;->e:Ll0/u;

    .line 21
    .line 22
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 23
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 24
    new-instance p2, Lb4/c;

    .line 25
    .line 26
    const/16 p7, 0xf

    .line 27
    .line 28
    invoke-direct {p2, p7}, Lb4/c;-><init>(I)V

    .line 29
    .line 30
    .line 31
    iput-object p2, p0, Ll0/u;->b:Lb4/c;

    .line 32
    .line 33
    new-instance p2, Lcom/bumptech/glide/g;

    .line 34
    .line 35
    const/4 p7, 0x1

    .line 36
    invoke-direct {p2, p7}, Lcom/bumptech/glide/g;-><init>(I)V

    .line 37
    .line 38
    .line 39
    iput-object p2, p0, Ll0/u;->a:Lcom/bumptech/glide/g;

    .line 40
    .line 41
    new-instance v1, Ll0/t;

    .line 42
    .line 43
    move-object v7, p0

    .line 44
    move-object v6, p0

    .line 45
    move-object v2, p3

    .line 46
    move-object v3, p4

    .line 47
    move-object v4, p5

    .line 48
    move-object v5, p6

    .line 49
    invoke-direct/range {v1 .. v7}, Ll0/t;-><init>(Lo0/e;Lo0/e;Lo0/e;Lo0/e;Ll0/u;Ll0/u;)V

    .line 50
    .line 51
    .line 52
    iput-object v1, v6, Ll0/u;->d:Ll0/t;

    .line 53
    .line 54
    new-instance p2, Ll0/r;

    .line 55
    .line 56
    invoke-direct {p2, v0}, Ll0/r;-><init>(Lf1/i;)V

    .line 57
    .line 58
    .line 59
    iput-object p2, v6, Ll0/u;->f:Ll0/r;

    .line 60
    .line 61
    new-instance p2, Lg0/u0;

    .line 62
    .line 63
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 64
    .line 65
    .line 66
    new-instance p3, Landroid/os/Handler;

    .line 67
    .line 68
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 69
    .line 70
    .line 71
    move-result-object p4

    .line 72
    new-instance p5, Ld3/a;

    .line 73
    .line 74
    const/4 p6, 0x1

    .line 75
    invoke-direct {p5, p6}, Ld3/a;-><init>(I)V

    .line 76
    .line 77
    .line 78
    invoke-direct {p3, p4, p5}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 79
    .line 80
    .line 81
    iput-object p3, p2, Lg0/u0;->k:Ljava/lang/Object;

    .line 82
    .line 83
    iput-object p2, v6, Ll0/u;->e:Lg0/u0;

    .line 84
    .line 85
    check-cast p1, Ln0/k;

    .line 86
    .line 87
    iput-object v6, p1, Ln0/k;->d:Ll0/u;

    .line 88
    .line 89
    return-void

    .line 90
    :catchall_0
    move-exception v0

    .line 91
    move-object v6, p0

    .line 92
    :goto_0
    move-object p1, v0

    .line 93
    goto :goto_2

    .line 94
    :catchall_1
    move-exception v0

    .line 95
    move-object v6, p0

    .line 96
    :goto_1
    move-object p1, v0

    .line 97
    :try_start_3
    monitor-exit p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 98
    :try_start_4
    throw p1

    .line 99
    :catchall_2
    move-exception v0

    .line 100
    goto :goto_0

    .line 101
    :catchall_3
    move-exception v0

    .line 102
    goto :goto_1

    .line 103
    :goto_2
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 104
    throw p1
.end method

.method public static c(Ljava/lang/String;JLl0/a0;)V
    .locals 1

    .line 1
    const-string v0, " in "

    .line 2
    .line 3
    invoke-static {p0, v0}, La5/a;->t(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p1, p2}, Lf1/k;->a(J)D

    .line 8
    .line 9
    .line 10
    move-result-wide p1

    .line 11
    invoke-virtual {p0, p1, p2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string p1, "ms, key: "

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const-string p1, "Engine"

    .line 27
    .line 28
    invoke-static {p1, p0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public static f(Ll0/i0;)V
    .locals 1

    .line 1
    instance-of v0, p0, Ll0/c0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Ll0/c0;

    .line 6
    .line 7
    invoke-virtual {p0}, Ll0/c0;->c()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 12
    .line 13
    const-string v0, "Cannot release anything but an EngineResource"

    .line 14
    .line 15
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p0
.end method


# virtual methods
.method public final a(Lcom/bumptech/glide/f;Ljava/lang/Object;Lj0/g;IILjava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/i;Ll0/p;Lf1/d;ZZLj0/j;ZZLb1/h;Lf1/g;)Ll0/h;
    .locals 23

    .line 1
    move-object/from16 v2, p0

    .line 2
    .line 3
    sget-boolean v0, Ll0/u;->h:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget v0, Lf1/k;->b:I

    .line 8
    .line 9
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-wide/16 v0, 0x0

    .line 15
    .line 16
    :goto_0
    iget-object v3, v2, Ll0/u;->b:Lb4/c;

    .line 17
    .line 18
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    new-instance v4, Ll0/a0;

    .line 22
    .line 23
    move-object/from16 v5, p2

    .line 24
    .line 25
    move-object/from16 v6, p3

    .line 26
    .line 27
    move/from16 v7, p4

    .line 28
    .line 29
    move/from16 v8, p5

    .line 30
    .line 31
    move-object/from16 v10, p6

    .line 32
    .line 33
    move-object/from16 v11, p7

    .line 34
    .line 35
    move-object/from16 v9, p10

    .line 36
    .line 37
    move-object/from16 v12, p13

    .line 38
    .line 39
    invoke-direct/range {v4 .. v12}, Ll0/a0;-><init>(Ljava/lang/Object;Lj0/g;IILjava/util/Map;Ljava/lang/Class;Ljava/lang/Class;Lj0/j;)V

    .line 40
    .line 41
    .line 42
    monitor-enter p0

    .line 43
    move/from16 v3, p14

    .line 44
    .line 45
    :try_start_0
    invoke-virtual {v2, v4, v3, v0, v1}, Ll0/u;->b(Ll0/a0;ZJ)Ll0/c0;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    if-nez v5, :cond_1

    .line 50
    .line 51
    move-object/from16 v5, p3

    .line 52
    .line 53
    move/from16 v6, p4

    .line 54
    .line 55
    move/from16 v7, p5

    .line 56
    .line 57
    move-object/from16 v8, p6

    .line 58
    .line 59
    move-object/from16 v9, p7

    .line 60
    .line 61
    move-object/from16 v10, p8

    .line 62
    .line 63
    move-object/from16 v11, p9

    .line 64
    .line 65
    move-object/from16 v12, p10

    .line 66
    .line 67
    move/from16 v13, p11

    .line 68
    .line 69
    move/from16 v14, p12

    .line 70
    .line 71
    move-object/from16 v15, p13

    .line 72
    .line 73
    move/from16 v17, p15

    .line 74
    .line 75
    move-object/from16 v18, p16

    .line 76
    .line 77
    move-object/from16 v19, p17

    .line 78
    .line 79
    move-wide/from16 v21, v0

    .line 80
    .line 81
    move/from16 v16, v3

    .line 82
    .line 83
    move-object/from16 v20, v4

    .line 84
    .line 85
    move-object/from16 v3, p1

    .line 86
    .line 87
    move-object/from16 v4, p2

    .line 88
    .line 89
    invoke-virtual/range {v2 .. v22}, Ll0/u;->g(Lcom/bumptech/glide/f;Ljava/lang/Object;Lj0/g;IILjava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/i;Ll0/p;Ljava/util/Map;ZZLj0/j;ZZLb1/h;Ljava/util/concurrent/Executor;Ll0/a0;J)Ll0/h;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    monitor-exit p0

    .line 94
    return-object v0

    .line 95
    :catchall_0
    move-exception v0

    .line 96
    goto :goto_1

    .line 97
    :cond_1
    move-object v0, v5

    .line 98
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 99
    sget-object v1, Lj0/a;->n:Lj0/a;

    .line 100
    .line 101
    const/4 v2, 0x0

    .line 102
    move-object/from16 v3, p16

    .line 103
    .line 104
    invoke-virtual {v3, v0, v1, v2}, Lb1/h;->h(Ll0/i0;Lj0/a;Z)V

    .line 105
    .line 106
    .line 107
    const/4 v0, 0x0

    .line 108
    return-object v0

    .line 109
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 110
    throw v0
.end method

.method public final b(Ll0/a0;ZJ)Ll0/c0;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    move-object v6, p0

    .line 5
    goto/16 :goto_4

    .line 6
    .line 7
    :cond_0
    iget-object p2, p0, Ll0/u;->g:Ll0/d;

    .line 8
    .line 9
    monitor-enter p2

    .line 10
    :try_start_0
    iget-object v1, p2, Ll0/d;->c:Ljava/util/HashMap;

    .line 11
    .line 12
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Ll0/c;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 17
    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    monitor-exit p2

    .line 21
    move-object v2, v0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :try_start_1
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Ll0/c0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 28
    .line 29
    if-nez v2, :cond_2

    .line 30
    .line 31
    :try_start_2
    invoke-virtual {p2, v1}, Ll0/d;->b(Ll0/c;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception v0

    .line 36
    move-object p1, v0

    .line 37
    move-object v6, p0

    .line 38
    goto/16 :goto_7

    .line 39
    .line 40
    :cond_2
    :goto_0
    monitor-exit p2

    .line 41
    :goto_1
    if-eqz v2, :cond_3

    .line 42
    .line 43
    invoke-virtual {v2}, Ll0/c0;->b()V

    .line 44
    .line 45
    .line 46
    :cond_3
    if-eqz v2, :cond_5

    .line 47
    .line 48
    sget-boolean p2, Ll0/u;->h:Z

    .line 49
    .line 50
    if-eqz p2, :cond_4

    .line 51
    .line 52
    const-string p2, "Loaded resource from active resources"

    .line 53
    .line 54
    invoke-static {p2, p3, p4, p1}, Ll0/u;->c(Ljava/lang/String;JLl0/a0;)V

    .line 55
    .line 56
    .line 57
    :cond_4
    return-object v2

    .line 58
    :cond_5
    iget-object p2, p0, Ll0/u;->c:Ln0/l;

    .line 59
    .line 60
    move-object v1, p2

    .line 61
    check-cast v1, Ln0/k;

    .line 62
    .line 63
    monitor-enter v1

    .line 64
    :try_start_3
    iget-object p2, v1, Lf1/m;->a:Ljava/util/LinkedHashMap;

    .line 65
    .line 66
    invoke-interface {p2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    check-cast p2, Lf1/l;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 71
    .line 72
    if-nez p2, :cond_6

    .line 73
    .line 74
    monitor-exit v1

    .line 75
    move-object p2, v0

    .line 76
    goto :goto_2

    .line 77
    :cond_6
    :try_start_4
    iget-wide v2, v1, Lf1/m;->c:J

    .line 78
    .line 79
    iget v4, p2, Lf1/l;->b:I

    .line 80
    .line 81
    int-to-long v4, v4

    .line 82
    sub-long/2addr v2, v4

    .line 83
    iput-wide v2, v1, Lf1/m;->c:J

    .line 84
    .line 85
    iget-object p2, p2, Lf1/l;->a:Ljava/lang/Object;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 86
    .line 87
    monitor-exit v1

    .line 88
    :goto_2
    move-object v2, p2

    .line 89
    check-cast v2, Ll0/i0;

    .line 90
    .line 91
    if-nez v2, :cond_7

    .line 92
    .line 93
    move-object v6, p0

    .line 94
    move-object v5, p1

    .line 95
    move-object v2, v0

    .line 96
    goto :goto_3

    .line 97
    :cond_7
    instance-of p2, v2, Ll0/c0;

    .line 98
    .line 99
    if-eqz p2, :cond_8

    .line 100
    .line 101
    check-cast v2, Ll0/c0;

    .line 102
    .line 103
    move-object v6, p0

    .line 104
    move-object v5, p1

    .line 105
    goto :goto_3

    .line 106
    :cond_8
    new-instance v1, Ll0/c0;

    .line 107
    .line 108
    const/4 v3, 0x1

    .line 109
    const/4 v4, 0x1

    .line 110
    move-object v6, p0

    .line 111
    move-object v5, p1

    .line 112
    invoke-direct/range {v1 .. v6}, Ll0/c0;-><init>(Ll0/i0;ZZLj0/g;Ll0/b0;)V

    .line 113
    .line 114
    .line 115
    move-object v2, v1

    .line 116
    :goto_3
    if-eqz v2, :cond_9

    .line 117
    .line 118
    invoke-virtual {v2}, Ll0/c0;->b()V

    .line 119
    .line 120
    .line 121
    iget-object p1, v6, Ll0/u;->g:Ll0/d;

    .line 122
    .line 123
    invoke-virtual {p1, v5, v2}, Ll0/d;->a(Lj0/g;Ll0/c0;)V

    .line 124
    .line 125
    .line 126
    :cond_9
    if-eqz v2, :cond_b

    .line 127
    .line 128
    sget-boolean p1, Ll0/u;->h:Z

    .line 129
    .line 130
    if-eqz p1, :cond_a

    .line 131
    .line 132
    const-string p1, "Loaded resource from cache"

    .line 133
    .line 134
    invoke-static {p1, p3, p4, v5}, Ll0/u;->c(Ljava/lang/String;JLl0/a0;)V

    .line 135
    .line 136
    .line 137
    :cond_a
    return-object v2

    .line 138
    :cond_b
    :goto_4
    return-object v0

    .line 139
    :catchall_1
    move-exception v0

    .line 140
    move-object v6, p0

    .line 141
    :goto_5
    move-object p1, v0

    .line 142
    :try_start_5
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 143
    throw p1

    .line 144
    :catchall_2
    move-exception v0

    .line 145
    goto :goto_5

    .line 146
    :catchall_3
    move-exception v0

    .line 147
    move-object v6, p0

    .line 148
    :goto_6
    move-object p1, v0

    .line 149
    :goto_7
    :try_start_6
    monitor-exit p2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 150
    throw p1

    .line 151
    :catchall_4
    move-exception v0

    .line 152
    goto :goto_6
.end method

.method public final declared-synchronized d(Ll0/y;Lj0/g;Ll0/c0;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    if-eqz p3, :cond_0

    .line 3
    .line 4
    :try_start_0
    iget-boolean v0, p3, Ll0/c0;->j:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Ll0/u;->g:Ll0/d;

    .line 9
    .line 10
    invoke-virtual {v0, p2, p3}, Ll0/d;->a(Lj0/g;Ll0/c0;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    :goto_0
    iget-object p3, p0, Ll0/u;->a:Lcom/bumptech/glide/g;

    .line 17
    .line 18
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    iget-object p3, p3, Lcom/bumptech/glide/g;->a:Ljava/util/HashMap;

    .line 25
    .line 26
    invoke-virtual {p3, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    invoke-virtual {p3, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    .line 39
    :cond_1
    monitor-exit p0

    .line 40
    return-void

    .line 41
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    throw p1
.end method

.method public final e(Lj0/g;Ll0/c0;)V
    .locals 3

    .line 1
    iget-object v0, p0, Ll0/u;->g:Ll0/d;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, v0, Ll0/d;->c:Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Ll0/c;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    iput-object v2, v1, Ll0/c;->c:Ll0/i0;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    .line 20
    :cond_0
    monitor-exit v0

    .line 21
    iget-boolean v0, p2, Ll0/c0;->j:Z

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iget-object v0, p0, Ll0/u;->c:Ln0/l;

    .line 26
    .line 27
    check-cast v0, Ln0/k;

    .line 28
    .line 29
    invoke-virtual {v0, p1, p2}, Lf1/m;->d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Ll0/i0;

    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    iget-object p1, p0, Ll0/u;->e:Lg0/u0;

    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-virtual {p1, p2, v0}, Lg0/u0;->a(Ll0/i0;Z)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :catchall_0
    move-exception p1

    .line 44
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 45
    throw p1
.end method

.method public final g(Lcom/bumptech/glide/f;Ljava/lang/Object;Lj0/g;IILjava/lang/Class;Ljava/lang/Class;Lcom/bumptech/glide/i;Ll0/p;Ljava/util/Map;ZZLj0/j;ZZLb1/h;Ljava/util/concurrent/Executor;Ll0/a0;J)Ll0/h;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move/from16 v4, p4

    .line 10
    .line 11
    move/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p8

    .line 14
    .line 15
    move-object/from16 v7, p9

    .line 16
    .line 17
    move-object/from16 v8, p13

    .line 18
    .line 19
    move-object/from16 v9, p16

    .line 20
    .line 21
    move-object/from16 v10, p17

    .line 22
    .line 23
    move-object/from16 v11, p18

    .line 24
    .line 25
    move-wide/from16 v12, p19

    .line 26
    .line 27
    iget-object v14, v1, Ll0/u;->a:Lcom/bumptech/glide/g;

    .line 28
    .line 29
    iget-object v14, v14, Lcom/bumptech/glide/g;->a:Ljava/util/HashMap;

    .line 30
    .line 31
    invoke-virtual {v14, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v14

    .line 35
    check-cast v14, Ll0/y;

    .line 36
    .line 37
    if-eqz v14, :cond_1

    .line 38
    .line 39
    invoke-virtual {v14, v9, v10}, Ll0/y;->a(Lb1/h;Ljava/util/concurrent/Executor;)V

    .line 40
    .line 41
    .line 42
    sget-boolean v0, Ll0/u;->h:Z

    .line 43
    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    const-string v0, "Added to existing load"

    .line 47
    .line 48
    invoke-static {v0, v12, v13, v11}, Ll0/u;->c(Ljava/lang/String;JLl0/a0;)V

    .line 49
    .line 50
    .line 51
    :cond_0
    new-instance v0, Ll0/h;

    .line 52
    .line 53
    invoke-direct {v0, v1, v9, v14}, Ll0/h;-><init>(Ll0/u;Lb1/h;Ll0/y;)V

    .line 54
    .line 55
    .line 56
    return-object v0

    .line 57
    :cond_1
    iget-object v14, v1, Ll0/u;->d:Ll0/t;

    .line 58
    .line 59
    iget-object v14, v14, Ll0/t;->g:Lg1/d;

    .line 60
    .line 61
    invoke-virtual {v14}, Lg1/d;->acquire()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v14

    .line 65
    check-cast v14, Ll0/y;

    .line 66
    .line 67
    monitor-enter v14

    .line 68
    :try_start_0
    iput-object v11, v14, Ll0/y;->t:Ll0/a0;

    .line 69
    .line 70
    move/from16 v15, p14

    .line 71
    .line 72
    iput-boolean v15, v14, Ll0/y;->u:Z

    .line 73
    .line 74
    move/from16 v15, p15

    .line 75
    .line 76
    iput-boolean v15, v14, Ll0/y;->v:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 77
    .line 78
    monitor-exit v14

    .line 79
    iget-object v15, v1, Ll0/u;->f:Ll0/r;

    .line 80
    .line 81
    iget-object v12, v15, Ll0/r;->b:Lg1/d;

    .line 82
    .line 83
    invoke-virtual {v12}, Lg1/d;->acquire()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v12

    .line 87
    check-cast v12, Ll0/m;

    .line 88
    .line 89
    iget v13, v15, Ll0/r;->c:I

    .line 90
    .line 91
    add-int/lit8 v9, v13, 0x1

    .line 92
    .line 93
    iput v9, v15, Ll0/r;->c:I

    .line 94
    .line 95
    iget-object v9, v12, Ll0/m;->j:Ll0/k;

    .line 96
    .line 97
    iget-object v15, v12, Ll0/m;->m:Lf1/i;

    .line 98
    .line 99
    iput-object v0, v9, Ll0/k;->c:Lcom/bumptech/glide/f;

    .line 100
    .line 101
    iput-object v2, v9, Ll0/k;->d:Ljava/lang/Object;

    .line 102
    .line 103
    iput-object v3, v9, Ll0/k;->n:Lj0/g;

    .line 104
    .line 105
    iput v4, v9, Ll0/k;->e:I

    .line 106
    .line 107
    iput v5, v9, Ll0/k;->f:I

    .line 108
    .line 109
    iput-object v7, v9, Ll0/k;->p:Ll0/p;

    .line 110
    .line 111
    move-object/from16 v10, p6

    .line 112
    .line 113
    iput-object v10, v9, Ll0/k;->g:Ljava/lang/Class;

    .line 114
    .line 115
    iput-object v15, v9, Ll0/k;->h:Lf1/i;

    .line 116
    .line 117
    move-object/from16 v10, p7

    .line 118
    .line 119
    iput-object v10, v9, Ll0/k;->k:Ljava/lang/Class;

    .line 120
    .line 121
    iput-object v6, v9, Ll0/k;->o:Lcom/bumptech/glide/i;

    .line 122
    .line 123
    iput-object v8, v9, Ll0/k;->i:Lj0/j;

    .line 124
    .line 125
    move-object/from16 v10, p10

    .line 126
    .line 127
    iput-object v10, v9, Ll0/k;->j:Ljava/util/Map;

    .line 128
    .line 129
    move/from16 v10, p11

    .line 130
    .line 131
    iput-boolean v10, v9, Ll0/k;->q:Z

    .line 132
    .line 133
    move/from16 v10, p12

    .line 134
    .line 135
    iput-boolean v10, v9, Ll0/k;->r:Z

    .line 136
    .line 137
    iput-object v0, v12, Ll0/m;->q:Lcom/bumptech/glide/f;

    .line 138
    .line 139
    iput-object v3, v12, Ll0/m;->r:Lj0/g;

    .line 140
    .line 141
    iput-object v6, v12, Ll0/m;->s:Lcom/bumptech/glide/i;

    .line 142
    .line 143
    iput-object v11, v12, Ll0/m;->t:Ll0/a0;

    .line 144
    .line 145
    iput v4, v12, Ll0/m;->u:I

    .line 146
    .line 147
    iput v5, v12, Ll0/m;->v:I

    .line 148
    .line 149
    iput-object v7, v12, Ll0/m;->w:Ll0/p;

    .line 150
    .line 151
    iput-object v8, v12, Ll0/m;->x:Lj0/j;

    .line 152
    .line 153
    iput-object v14, v12, Ll0/m;->y:Ll0/y;

    .line 154
    .line 155
    iput v13, v12, Ll0/m;->z:I

    .line 156
    .line 157
    const/4 v3, 0x1

    .line 158
    iput v3, v12, Ll0/m;->P:I

    .line 159
    .line 160
    iput-object v2, v12, Ll0/m;->B:Ljava/lang/Object;

    .line 161
    .line 162
    iget-object v0, v0, Lcom/bumptech/glide/f;->h:Lcom/bumptech/glide/h;

    .line 163
    .line 164
    iput-object v0, v12, Ll0/m;->C:Lcom/bumptech/glide/h;

    .line 165
    .line 166
    sget-object v0, Ll0/m;->Q:Lj0/i;

    .line 167
    .line 168
    invoke-virtual {v8, v0}, Lj0/j;->c(Lj0/i;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    check-cast v0, Ljava/util/function/Supplier;

    .line 173
    .line 174
    iput-object v0, v12, Ll0/m;->D:Ljava/util/function/Supplier;

    .line 175
    .line 176
    iget-object v0, v1, Ll0/u;->a:Lcom/bumptech/glide/g;

    .line 177
    .line 178
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 179
    .line 180
    .line 181
    iget-object v0, v0, Lcom/bumptech/glide/g;->a:Ljava/util/HashMap;

    .line 182
    .line 183
    invoke-virtual {v0, v11, v14}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-object/from16 v9, p16

    .line 187
    .line 188
    move-object/from16 v10, p17

    .line 189
    .line 190
    invoke-virtual {v14, v9, v10}, Ll0/y;->a(Lb1/h;Ljava/util/concurrent/Executor;)V

    .line 191
    .line 192
    .line 193
    monitor-enter v14

    .line 194
    :try_start_1
    iput-object v12, v14, Ll0/y;->C:Ll0/m;

    .line 195
    .line 196
    invoke-virtual {v12, v3}, Ll0/m;->h(I)I

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    const/4 v2, 0x2

    .line 201
    if-eq v0, v2, :cond_4

    .line 202
    .line 203
    const/4 v2, 0x3

    .line 204
    if-ne v0, v2, :cond_2

    .line 205
    .line 206
    goto :goto_0

    .line 207
    :cond_2
    iget-boolean v0, v14, Ll0/y;->v:Z

    .line 208
    .line 209
    if-eqz v0, :cond_3

    .line 210
    .line 211
    iget-object v0, v14, Ll0/y;->r:Lo0/e;

    .line 212
    .line 213
    goto :goto_1

    .line 214
    :cond_3
    iget-object v0, v14, Ll0/y;->q:Lo0/e;

    .line 215
    .line 216
    goto :goto_1

    .line 217
    :cond_4
    :goto_0
    iget-object v0, v14, Ll0/y;->p:Lo0/e;

    .line 218
    .line 219
    :goto_1
    invoke-virtual {v0, v12}, Lo0/e;->execute(Ljava/lang/Runnable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 220
    .line 221
    .line 222
    monitor-exit v14

    .line 223
    sget-boolean v0, Ll0/u;->h:Z

    .line 224
    .line 225
    if-eqz v0, :cond_5

    .line 226
    .line 227
    const-string v0, "Started new load"

    .line 228
    .line 229
    move-wide/from16 v12, p19

    .line 230
    .line 231
    invoke-static {v0, v12, v13, v11}, Ll0/u;->c(Ljava/lang/String;JLl0/a0;)V

    .line 232
    .line 233
    .line 234
    :cond_5
    new-instance v0, Ll0/h;

    .line 235
    .line 236
    invoke-direct {v0, v1, v9, v14}, Ll0/h;-><init>(Ll0/u;Lb1/h;Ll0/y;)V

    .line 237
    .line 238
    .line 239
    return-object v0

    .line 240
    :catchall_0
    move-exception v0

    .line 241
    :try_start_2
    monitor-exit v14
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 242
    throw v0

    .line 243
    :catchall_1
    move-exception v0

    .line 244
    :try_start_3
    monitor-exit v14
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 245
    throw v0
.end method
