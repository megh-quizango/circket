.class public final Lta/u;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lpa/b;


# static fields
.field public static final a:Lta/u;

.field public static final b:Lta/a1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lta/u;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lta/u;->a:Lta/u;

    .line 7
    .line 8
    new-instance v0, Lta/a1;

    .line 9
    .line 10
    const-string v1, "kotlin.time.Duration"

    .line 11
    .line 12
    sget-object v2, Lra/n;->a:Lra/n;

    .line 13
    .line 14
    invoke-direct {v0, v1, v2}, Lta/a1;-><init>(Ljava/lang/String;Lra/o;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lta/u;->b:Lta/a1;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final deserialize(Lsa/e;)Ljava/lang/Object;
    .locals 4

    .line 1
    const-string v0, "decoder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lca/b;->k:Lca/a;

    .line 7
    .line 8
    invoke-interface {p1}, Lsa/e;->decodeString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    const-string v0, "value"

    .line 16
    .line 17
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :try_start_0
    invoke-static {p1}, Lea/f0;->e(Ljava/lang/String;)J

    .line 21
    .line 22
    .line 23
    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    new-instance p1, Lca/b;

    .line 25
    .line 26
    invoke-direct {p1, v0, v1}, Lca/b;-><init>(J)V

    .line 27
    .line 28
    .line 29
    return-object p1

    .line 30
    :catch_0
    move-exception v0

    .line 31
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 32
    .line 33
    const-string v2, "Invalid ISO duration string format: \'"

    .line 34
    .line 35
    const-string v3, "\'."

    .line 36
    .line 37
    invoke-static {v2, p1, v3}, La5/a;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-direct {v1, p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    throw v1
.end method

.method public final getDescriptor()Lra/p;
    .locals 1

    .line 1
    sget-object v0, Lta/u;->b:Lta/a1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final serialize(Lsa/f;Ljava/lang/Object;)V
    .locals 17

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    check-cast v0, Lca/b;

    .line 4
    .line 5
    iget-wide v0, v0, Lca/b;->j:J

    .line 6
    .line 7
    sget-object v2, Lca/b;->k:Lca/a;

    .line 8
    .line 9
    new-instance v3, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-wide/16 v4, 0x0

    .line 15
    .line 16
    cmp-long v2, v0, v4

    .line 17
    .line 18
    if-gez v2, :cond_0

    .line 19
    .line 20
    const/16 v6, 0x2d

    .line 21
    .line 22
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    :cond_0
    const-string v6, "PT"

    .line 26
    .line 27
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const/4 v6, 0x1

    .line 31
    if-gez v2, :cond_1

    .line 32
    .line 33
    shr-long v7, v0, v6

    .line 34
    .line 35
    neg-long v7, v7

    .line 36
    long-to-int v2, v0

    .line 37
    and-int/2addr v2, v6

    .line 38
    shl-long/2addr v7, v6

    .line 39
    int-to-long v9, v2

    .line 40
    add-long/2addr v7, v9

    .line 41
    sget v2, Lca/c;->a:I

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    move-wide v7, v0

    .line 45
    :goto_0
    sget-object v2, Lca/d;->o:Lca/d;

    .line 46
    .line 47
    invoke-static {v7, v8, v2}, Lca/b;->g(JLca/d;)J

    .line 48
    .line 49
    .line 50
    move-result-wide v9

    .line 51
    invoke-static {v7, v8}, Lca/b;->e(J)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    const/16 v11, 0x3c

    .line 56
    .line 57
    const/4 v12, 0x0

    .line 58
    if-eqz v2, :cond_2

    .line 59
    .line 60
    move-wide v15, v4

    .line 61
    move v2, v12

    .line 62
    goto :goto_1

    .line 63
    :cond_2
    sget-object v2, Lca/d;->n:Lca/d;

    .line 64
    .line 65
    invoke-static {v7, v8, v2}, Lca/b;->g(JLca/d;)J

    .line 66
    .line 67
    .line 68
    move-result-wide v13

    .line 69
    move-wide v15, v4

    .line 70
    int-to-long v4, v11

    .line 71
    rem-long/2addr v13, v4

    .line 72
    long-to-int v2, v13

    .line 73
    :goto_1
    invoke-static {v7, v8}, Lca/b;->e(J)Z

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    if-eqz v4, :cond_3

    .line 78
    .line 79
    move v4, v12

    .line 80
    goto :goto_2

    .line 81
    :cond_3
    sget-object v4, Lca/d;->m:Lca/d;

    .line 82
    .line 83
    invoke-static {v7, v8, v4}, Lca/b;->g(JLca/d;)J

    .line 84
    .line 85
    .line 86
    move-result-wide v4

    .line 87
    int-to-long v13, v11

    .line 88
    rem-long/2addr v4, v13

    .line 89
    long-to-int v4, v4

    .line 90
    :goto_2
    invoke-static {v7, v8}, Lca/b;->d(J)I

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    invoke-static {v0, v1}, Lca/b;->e(J)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_4

    .line 99
    .line 100
    const-wide v9, 0x9184e729fffL

    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    :cond_4
    cmp-long v0, v9, v15

    .line 106
    .line 107
    if-eqz v0, :cond_5

    .line 108
    .line 109
    move v0, v6

    .line 110
    goto :goto_3

    .line 111
    :cond_5
    move v0, v12

    .line 112
    :goto_3
    if-nez v4, :cond_7

    .line 113
    .line 114
    if-eqz v5, :cond_6

    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_6
    move v1, v12

    .line 118
    goto :goto_5

    .line 119
    :cond_7
    :goto_4
    move v1, v6

    .line 120
    :goto_5
    if-nez v2, :cond_9

    .line 121
    .line 122
    if-eqz v1, :cond_8

    .line 123
    .line 124
    if-eqz v0, :cond_8

    .line 125
    .line 126
    goto :goto_6

    .line 127
    :cond_8
    move v6, v12

    .line 128
    :cond_9
    :goto_6
    if-eqz v0, :cond_a

    .line 129
    .line 130
    invoke-virtual {v3, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    const/16 v7, 0x48

    .line 134
    .line 135
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    :cond_a
    if-eqz v6, :cond_b

    .line 139
    .line 140
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const/16 v2, 0x4d

    .line 144
    .line 145
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    :cond_b
    if-nez v1, :cond_c

    .line 149
    .line 150
    if-nez v0, :cond_d

    .line 151
    .line 152
    if-nez v6, :cond_d

    .line 153
    .line 154
    :cond_c
    const-string v7, "S"

    .line 155
    .line 156
    const/4 v8, 0x1

    .line 157
    const/16 v6, 0x9

    .line 158
    .line 159
    invoke-static/range {v3 .. v8}, Lca/b;->b(Ljava/lang/StringBuilder;IIILjava/lang/String;Z)V

    .line 160
    .line 161
    .line 162
    :cond_d
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    move-object/from16 v1, p1

    .line 167
    .line 168
    invoke-interface {v1, v0}, Lsa/f;->encodeString(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    return-void
.end method
