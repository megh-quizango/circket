.class public final Ln1/z;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lk1/i;


# instance fields
.field public final a:Ln1/x;

.field public final b:Ljava/lang/String;

.field public final c:Lk1/c;

.field public final d:Lk1/h;

.field public final e:Ln1/a0;


# direct methods
.method public constructor <init>(Ln1/x;Ljava/lang/String;Lk1/c;Lk1/h;Ln1/a0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ln1/z;->a:Ln1/x;

    .line 5
    .line 6
    iput-object p2, p0, Ln1/z;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Ln1/z;->c:Lk1/c;

    .line 9
    .line 10
    iput-object p4, p0, Ln1/z;->d:Lk1/h;

    .line 11
    .line 12
    iput-object p5, p0, Ln1/z;->e:Ln1/a0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(Lk1/a;Lk1/k;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Ln1/k;

    .line 4
    .line 5
    invoke-direct {v1}, Ln1/w;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v2, v0, Ln1/z;->a:Ln1/x;

    .line 9
    .line 10
    if-eqz v2, :cond_5

    .line 11
    .line 12
    iput-object v2, v1, Ln1/k;->a:Ln1/x;

    .line 13
    .line 14
    move-object/from16 v2, p1

    .line 15
    .line 16
    iput-object v2, v1, Ln1/k;->c:Lk1/a;

    .line 17
    .line 18
    iget-object v2, v0, Ln1/z;->b:Ljava/lang/String;

    .line 19
    .line 20
    iput-object v2, v1, Ln1/k;->b:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v2, v0, Ln1/z;->d:Lk1/h;

    .line 23
    .line 24
    if-eqz v2, :cond_4

    .line 25
    .line 26
    iput-object v2, v1, Ln1/k;->d:Lk1/h;

    .line 27
    .line 28
    iget-object v2, v0, Ln1/z;->c:Lk1/c;

    .line 29
    .line 30
    iput-object v2, v1, Ln1/k;->e:Lk1/c;

    .line 31
    .line 32
    iget-object v2, v1, Ln1/k;->e:Lk1/c;

    .line 33
    .line 34
    const-string v3, ""

    .line 35
    .line 36
    if-nez v2, :cond_0

    .line 37
    .line 38
    const-string v2, " encoding"

    .line 39
    .line 40
    invoke-static {v3, v2}, Landroidx/compose/foundation/b;->s(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    :cond_0
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_3

    .line 49
    .line 50
    iget-object v2, v1, Ln1/k;->a:Ln1/x;

    .line 51
    .line 52
    iget-object v3, v1, Ln1/k;->b:Ljava/lang/String;

    .line 53
    .line 54
    iget-object v4, v1, Ln1/k;->c:Lk1/a;

    .line 55
    .line 56
    iget-object v5, v1, Ln1/k;->d:Lk1/h;

    .line 57
    .line 58
    iget-object v1, v1, Ln1/k;->e:Lk1/c;

    .line 59
    .line 60
    iget-object v6, v0, Ln1/z;->e:Ln1/a0;

    .line 61
    .line 62
    iget-object v7, v6, Ln1/a0;->c:Ls1/c;

    .line 63
    .line 64
    iget-object v8, v4, Lk1/a;->b:Lk1/f;

    .line 65
    .line 66
    iget-object v9, v4, Lk1/a;->c:Lk1/g;

    .line 67
    .line 68
    invoke-virtual {v2, v8}, Ln1/x;->d(Lk1/f;)Ln1/x;

    .line 69
    .line 70
    .line 71
    move-result-object v12

    .line 72
    new-instance v2, Ln1/i;

    .line 73
    .line 74
    invoke-direct {v2}, Ln1/r$a;-><init>()V

    .line 75
    .line 76
    .line 77
    new-instance v8, Ljava/util/HashMap;

    .line 78
    .line 79
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 80
    .line 81
    .line 82
    iput-object v8, v2, Ln1/i;->f:Ljava/util/HashMap;

    .line 83
    .line 84
    iget-object v8, v6, Ln1/a0;->a:Lw1/a;

    .line 85
    .line 86
    invoke-interface {v8}, Lw1/a;->a()J

    .line 87
    .line 88
    .line 89
    move-result-wide v10

    .line 90
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 91
    .line 92
    .line 93
    move-result-object v8

    .line 94
    iput-object v8, v2, Ln1/i;->d:Ljava/lang/Long;

    .line 95
    .line 96
    iget-object v6, v6, Ln1/a0;->b:Lw1/a;

    .line 97
    .line 98
    invoke-interface {v6}, Lw1/a;->a()J

    .line 99
    .line 100
    .line 101
    move-result-wide v10

    .line 102
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    iput-object v6, v2, Ln1/i;->e:Ljava/lang/Long;

    .line 107
    .line 108
    if-eqz v3, :cond_2

    .line 109
    .line 110
    iput-object v3, v2, Ln1/i;->a:Ljava/lang/String;

    .line 111
    .line 112
    new-instance v3, Ln1/q;

    .line 113
    .line 114
    iget-object v4, v4, Lk1/a;->a:Ljava/lang/Object;

    .line 115
    .line 116
    invoke-interface {v5, v4}, Lk1/h;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    check-cast v4, [B

    .line 121
    .line 122
    invoke-direct {v3, v1, v4}, Ln1/q;-><init>(Lk1/c;[B)V

    .line 123
    .line 124
    .line 125
    iput-object v3, v2, Ln1/i;->c:Ln1/q;

    .line 126
    .line 127
    const/4 v1, 0x0

    .line 128
    iput-object v1, v2, Ln1/i;->b:Ljava/lang/Integer;

    .line 129
    .line 130
    if-eqz v9, :cond_1

    .line 131
    .line 132
    invoke-virtual {v9}, Lk1/g;->a()Ljava/lang/Integer;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    if-eqz v1, :cond_1

    .line 137
    .line 138
    invoke-virtual {v9}, Lk1/g;->a()Ljava/lang/Integer;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    iput-object v1, v2, Ln1/i;->g:Ljava/lang/Integer;

    .line 143
    .line 144
    :cond_1
    invoke-virtual {v2}, Ln1/i;->c()Ln1/j;

    .line 145
    .line 146
    .line 147
    move-result-object v14

    .line 148
    move-object v11, v7

    .line 149
    check-cast v11, Ls1/a;

    .line 150
    .line 151
    iget-object v1, v11, Ls1/a;->b:Ljava/util/concurrent/Executor;

    .line 152
    .line 153
    new-instance v10, Landroidx/media3/exoplayer/source/preload/b;

    .line 154
    .line 155
    const/4 v15, 0x3

    .line 156
    move-object/from16 v13, p2

    .line 157
    .line 158
    invoke-direct/range {v10 .. v15}, Landroidx/media3/exoplayer/source/preload/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 159
    .line 160
    .line 161
    invoke-interface {v1, v10}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 162
    .line 163
    .line 164
    return-void

    .line 165
    :cond_2
    new-instance v1, Ljava/lang/NullPointerException;

    .line 166
    .line 167
    const-string v2, "Null transportName"

    .line 168
    .line 169
    invoke-direct {v1, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    throw v1

    .line 173
    :cond_3
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 174
    .line 175
    const-string v2, "Missing required properties:"

    .line 176
    .line 177
    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    throw v1

    .line 185
    :cond_4
    new-instance v1, Ljava/lang/NullPointerException;

    .line 186
    .line 187
    const-string v2, "Null transformer"

    .line 188
    .line 189
    invoke-direct {v1, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    throw v1

    .line 193
    :cond_5
    new-instance v1, Ljava/lang/NullPointerException;

    .line 194
    .line 195
    const-string v2, "Null transportContext"

    .line 196
    .line 197
    invoke-direct {v1, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    throw v1
.end method
