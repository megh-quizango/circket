.class public final Lc0/h;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lc0/f0;


# static fields
.field public static final a:Lc0/h;

.field public static final b:Ld0/c;


# direct methods
.method static constructor <clinit>()V
    .locals 14

    .line 1
    new-instance v0, Lc0/h;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lc0/h;->a:Lc0/h;

    .line 7
    .line 8
    const-string v12, "ps"

    .line 9
    .line 10
    const-string v13, "sz"

    .line 11
    .line 12
    const-string v1, "t"

    .line 13
    .line 14
    const-string v2, "f"

    .line 15
    .line 16
    const-string v3, "s"

    .line 17
    .line 18
    const-string v4, "j"

    .line 19
    .line 20
    const-string v5, "tr"

    .line 21
    .line 22
    const-string v6, "lh"

    .line 23
    .line 24
    const-string v7, "ls"

    .line 25
    .line 26
    const-string v8, "fc"

    .line 27
    .line 28
    const-string v9, "sc"

    .line 29
    .line 30
    const-string v10, "sw"

    .line 31
    .line 32
    const-string v11, "of"

    .line 33
    .line 34
    filled-new-array/range {v1 .. v13}, [Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {v0}, Ld0/c;->m([Ljava/lang/String;)Ld0/c;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    sput-object v0, Lc0/h;->b:Ld0/c;

    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public final a(Ld0/d;F)Ljava/lang/Object;
    .locals 19

    .line 1
    invoke-virtual/range {p1 .. p1}, Ld0/d;->b()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    const/4 v1, 0x0

    .line 6
    sget-object v2, Lx/b;->j:Lx/b;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x1

    .line 10
    move-object v6, v0

    .line 11
    move-object v7, v6

    .line 12
    move-object/from16 v17, v7

    .line 13
    .line 14
    move-object/from16 v18, v17

    .line 15
    .line 16
    move v8, v1

    .line 17
    move v11, v8

    .line 18
    move v12, v11

    .line 19
    move v15, v12

    .line 20
    move-object v9, v2

    .line 21
    move v10, v3

    .line 22
    move v13, v10

    .line 23
    move v14, v13

    .line 24
    move/from16 v16, v4

    .line 25
    .line 26
    :goto_0
    invoke-virtual/range {p1 .. p1}, Ld0/d;->e()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    sget-object v0, Lc0/h;->b:Ld0/c;

    .line 33
    .line 34
    move-object/from16 v1, p1

    .line 35
    .line 36
    invoke-virtual {v1, v0}, Ld0/d;->l(Ld0/c;)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    packed-switch v0, :pswitch_data_0

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Ld0/d;->m()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ld0/d;->n()V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :pswitch_0
    invoke-virtual {v1}, Ld0/d;->a()V

    .line 51
    .line 52
    .line 53
    new-instance v0, Landroid/graphics/PointF;

    .line 54
    .line 55
    invoke-virtual {v1}, Ld0/d;->g()D

    .line 56
    .line 57
    .line 58
    move-result-wide v3

    .line 59
    double-to-float v3, v3

    .line 60
    mul-float v3, v3, p2

    .line 61
    .line 62
    invoke-virtual {v1}, Ld0/d;->g()D

    .line 63
    .line 64
    .line 65
    move-result-wide v4

    .line 66
    double-to-float v4, v4

    .line 67
    mul-float v4, v4, p2

    .line 68
    .line 69
    invoke-direct {v0, v3, v4}, Landroid/graphics/PointF;-><init>(FF)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1}, Ld0/d;->c()V

    .line 73
    .line 74
    .line 75
    move-object/from16 v18, v0

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :pswitch_1
    invoke-virtual {v1}, Ld0/d;->a()V

    .line 79
    .line 80
    .line 81
    new-instance v0, Landroid/graphics/PointF;

    .line 82
    .line 83
    invoke-virtual {v1}, Ld0/d;->g()D

    .line 84
    .line 85
    .line 86
    move-result-wide v3

    .line 87
    double-to-float v3, v3

    .line 88
    mul-float v3, v3, p2

    .line 89
    .line 90
    invoke-virtual {v1}, Ld0/d;->g()D

    .line 91
    .line 92
    .line 93
    move-result-wide v4

    .line 94
    double-to-float v4, v4

    .line 95
    mul-float v4, v4, p2

    .line 96
    .line 97
    invoke-direct {v0, v3, v4}, Landroid/graphics/PointF;-><init>(FF)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1}, Ld0/d;->c()V

    .line 101
    .line 102
    .line 103
    move-object/from16 v17, v0

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :pswitch_2
    invoke-virtual {v1}, Ld0/d;->f()Z

    .line 107
    .line 108
    .line 109
    move-result v16

    .line 110
    goto :goto_0

    .line 111
    :pswitch_3
    invoke-virtual {v1}, Ld0/d;->g()D

    .line 112
    .line 113
    .line 114
    move-result-wide v3

    .line 115
    double-to-float v15, v3

    .line 116
    goto :goto_0

    .line 117
    :pswitch_4
    invoke-static {v1}, Lc0/p;->a(Ld0/d;)I

    .line 118
    .line 119
    .line 120
    move-result v14

    .line 121
    goto :goto_0

    .line 122
    :pswitch_5
    invoke-static {v1}, Lc0/p;->a(Ld0/d;)I

    .line 123
    .line 124
    .line 125
    move-result v13

    .line 126
    goto :goto_0

    .line 127
    :pswitch_6
    invoke-virtual {v1}, Ld0/d;->g()D

    .line 128
    .line 129
    .line 130
    move-result-wide v3

    .line 131
    double-to-float v12, v3

    .line 132
    goto :goto_0

    .line 133
    :pswitch_7
    invoke-virtual {v1}, Ld0/d;->g()D

    .line 134
    .line 135
    .line 136
    move-result-wide v3

    .line 137
    double-to-float v11, v3

    .line 138
    goto :goto_0

    .line 139
    :pswitch_8
    invoke-virtual {v1}, Ld0/d;->h()I

    .line 140
    .line 141
    .line 142
    move-result v10

    .line 143
    goto :goto_0

    .line 144
    :pswitch_9
    invoke-virtual {v1}, Ld0/d;->h()I

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    const/4 v3, 0x2

    .line 149
    if-gt v0, v3, :cond_1

    .line 150
    .line 151
    if-gez v0, :cond_0

    .line 152
    .line 153
    goto :goto_1

    .line 154
    :cond_0
    invoke-static {}, Lx/b;->values()[Lx/b;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    aget-object v9, v3, v0

    .line 159
    .line 160
    goto/16 :goto_0

    .line 161
    .line 162
    :cond_1
    :goto_1
    move-object v9, v2

    .line 163
    goto/16 :goto_0

    .line 164
    .line 165
    :pswitch_a
    invoke-virtual {v1}, Ld0/d;->g()D

    .line 166
    .line 167
    .line 168
    move-result-wide v3

    .line 169
    double-to-float v8, v3

    .line 170
    goto/16 :goto_0

    .line 171
    .line 172
    :pswitch_b
    invoke-virtual {v1}, Ld0/d;->i()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v7

    .line 176
    goto/16 :goto_0

    .line 177
    .line 178
    :pswitch_c
    invoke-virtual {v1}, Ld0/d;->i()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v6

    .line 182
    goto/16 :goto_0

    .line 183
    .line 184
    :cond_2
    move-object/from16 v1, p1

    .line 185
    .line 186
    invoke-virtual {v1}, Ld0/d;->d()V

    .line 187
    .line 188
    .line 189
    new-instance v5, Lx/c;

    .line 190
    .line 191
    invoke-direct/range {v5 .. v18}, Lx/c;-><init>(Ljava/lang/String;Ljava/lang/String;FLx/b;IFFIIFZLandroid/graphics/PointF;Landroid/graphics/PointF;)V

    .line 192
    .line 193
    .line 194
    return-object v5

    .line 195
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
