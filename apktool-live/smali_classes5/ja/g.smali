.class public abstract Lja/g;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final a:Lja/x;

.field public static final b:Lja/x;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lja/x;

    .line 2
    .line 3
    const-string v1, "UNDEFINED"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lja/x;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lja/g;->a:Lja/x;

    .line 9
    .line 10
    new-instance v0, Lja/x;

    .line 11
    .line 12
    const-string v1, "REUSABLE_CLAIMED"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lja/x;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lja/g;->b:Lja/x;

    .line 18
    .line 19
    return-void
.end method

.method public static final a(Li9/e;Ljava/lang/Object;)V
    .locals 10

    .line 1
    instance-of v0, p0, Lja/f;

    .line 2
    .line 3
    if-eqz v0, :cond_9

    .line 4
    .line 5
    check-cast p0, Lja/f;

    .line 6
    .line 7
    iget-object v0, p0, Lja/f;->m:Lea/y;

    .line 8
    .line 9
    iget-object v1, p0, Lja/f;->n:Li9/e;

    .line 10
    .line 11
    invoke-static {p1}, Ld9/u;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const/4 v3, 0x0

    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    move-object v4, p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v4, Lea/v;

    .line 21
    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v6, 0x2

    .line 24
    invoke-direct {v4, v2, v5, v6, v3}, Lea/v;-><init>(Ljava/lang/Throwable;ZILkotlin/jvm/internal/k;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    invoke-interface {v1}, Li9/e;->getContext()Li9/j;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v0, v2}, Lea/y;->isDispatchNeeded(Li9/j;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    const/4 v5, 0x1

    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    iput-object v4, p0, Lja/f;->o:Ljava/lang/Object;

    .line 39
    .line 40
    iput v5, p0, Lea/n0;->l:I

    .line 41
    .line 42
    invoke-interface {v1}, Li9/e;->getContext()Li9/j;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {v0, p1, p0}, Lea/y;->dispatch(Li9/j;Ljava/lang/Runnable;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_1
    invoke-static {}, Lea/d2;->a()Lea/v0;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iget-wide v6, v0, Lea/v0;->j:J

    .line 55
    .line 56
    const-wide v8, 0x100000000L

    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    cmp-long v2, v6, v8

    .line 62
    .line 63
    if-ltz v2, :cond_2

    .line 64
    .line 65
    iput-object v4, p0, Lja/f;->o:Ljava/lang/Object;

    .line 66
    .line 67
    iput v5, p0, Lea/n0;->l:I

    .line 68
    .line 69
    invoke-virtual {v0, p0}, Lea/v0;->h(Lea/n0;)V

    .line 70
    .line 71
    .line 72
    goto :goto_4

    .line 73
    :cond_2
    invoke-virtual {v0, v5}, Lea/v0;->k(Z)V

    .line 74
    .line 75
    .line 76
    :try_start_0
    invoke-interface {v1}, Li9/e;->getContext()Li9/j;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    sget-object v4, Lea/h1;->j:Lea/h1;

    .line 81
    .line 82
    invoke-interface {v2, v4}, Li9/j;->get(Li9/i;)Li9/h;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    check-cast v2, Lea/i1;

    .line 87
    .line 88
    if-eqz v2, :cond_3

    .line 89
    .line 90
    invoke-interface {v2}, Lea/i1;->isActive()Z

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    if-nez v4, :cond_3

    .line 95
    .line 96
    invoke-interface {v2}, Lea/i1;->d()Ljava/util/concurrent/CancellationException;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-static {p1}, Lcom/bumptech/glide/d;->D(Ljava/lang/Throwable;)Ld9/t;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p0, p1}, Lja/f;->resumeWith(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :catchall_0
    move-exception p1

    .line 109
    goto :goto_3

    .line 110
    :cond_3
    iget-object v2, p0, Lja/f;->p:Ljava/lang/Object;

    .line 111
    .line 112
    invoke-interface {v1}, Li9/e;->getContext()Li9/j;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    invoke-static {v4, v2}, Lja/z;->c(Li9/j;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    sget-object v6, Lja/z;->a:Lja/x;

    .line 121
    .line 122
    if-eq v2, v6, :cond_4

    .line 123
    .line 124
    invoke-static {v1, v4, v2}, Lea/x;->c(Li9/e;Li9/j;Ljava/lang/Object;)Lea/j2;

    .line 125
    .line 126
    .line 127
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 128
    :cond_4
    :try_start_1
    invoke-interface {v1, p1}, Li9/e;->resumeWith(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 129
    .line 130
    .line 131
    if-eqz v3, :cond_5

    .line 132
    .line 133
    :try_start_2
    invoke-virtual {v3}, Lea/j2;->d0()Z

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    if-eqz p1, :cond_6

    .line 138
    .line 139
    :cond_5
    invoke-static {v4, v2}, Lja/z;->a(Li9/j;Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    :cond_6
    :goto_1
    invoke-virtual {v0}, Lea/v0;->m()Z

    .line 143
    .line 144
    .line 145
    move-result p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 146
    if-nez p1, :cond_6

    .line 147
    .line 148
    :goto_2
    invoke-virtual {v0, v5}, Lea/v0;->g(Z)V

    .line 149
    .line 150
    .line 151
    goto :goto_4

    .line 152
    :catchall_1
    move-exception p1

    .line 153
    if-eqz v3, :cond_7

    .line 154
    .line 155
    :try_start_3
    invoke-virtual {v3}, Lea/j2;->d0()Z

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    if-eqz v1, :cond_8

    .line 160
    .line 161
    :cond_7
    invoke-static {v4, v2}, Lja/z;->a(Li9/j;Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    :cond_8
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 165
    :goto_3
    :try_start_4
    invoke-virtual {p0, p1}, Lea/n0;->f(Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 166
    .line 167
    .line 168
    goto :goto_2

    .line 169
    :goto_4
    return-void

    .line 170
    :catchall_2
    move-exception p0

    .line 171
    invoke-virtual {v0, v5}, Lea/v0;->g(Z)V

    .line 172
    .line 173
    .line 174
    throw p0

    .line 175
    :cond_9
    invoke-interface {p0, p1}, Li9/e;->resumeWith(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    return-void
.end method
