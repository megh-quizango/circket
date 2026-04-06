.class public final synthetic Li9/c;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# instance fields
.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Li9/c;->j:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Li9/c;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lja/c0;

    .line 7
    .line 8
    check-cast p2, Li9/h;

    .line 9
    .line 10
    instance-of v0, p2, Lea/c2;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    check-cast p2, Lea/c2;

    .line 15
    .line 16
    iget-object v0, p1, Lja/c0;->a:Li9/j;

    .line 17
    .line 18
    invoke-interface {p2, v0}, Lea/c2;->updateThreadContext(Li9/j;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p1, Lja/c0;->b:[Ljava/lang/Object;

    .line 23
    .line 24
    iget v2, p1, Lja/c0;->d:I

    .line 25
    .line 26
    aput-object v0, v1, v2

    .line 27
    .line 28
    iget-object v0, p1, Lja/c0;->c:[Lea/c2;

    .line 29
    .line 30
    add-int/lit8 v1, v2, 0x1

    .line 31
    .line 32
    iput v1, p1, Lja/c0;->d:I

    .line 33
    .line 34
    aput-object p2, v0, v2

    .line 35
    .line 36
    :cond_0
    return-object p1

    .line 37
    :pswitch_0
    check-cast p1, Lea/c2;

    .line 38
    .line 39
    check-cast p2, Li9/h;

    .line 40
    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    instance-of p1, p2, Lea/c2;

    .line 45
    .line 46
    if-eqz p1, :cond_2

    .line 47
    .line 48
    move-object p1, p2

    .line 49
    check-cast p1, Lea/c2;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const/4 p1, 0x0

    .line 53
    :goto_0
    return-object p1

    .line 54
    :pswitch_1
    check-cast p2, Li9/h;

    .line 55
    .line 56
    instance-of v0, p2, Lea/c2;

    .line 57
    .line 58
    if-eqz v0, :cond_6

    .line 59
    .line 60
    instance-of v0, p1, Ljava/lang/Integer;

    .line 61
    .line 62
    if-eqz v0, :cond_3

    .line 63
    .line 64
    check-cast p1, Ljava/lang/Integer;

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_3
    const/4 p1, 0x0

    .line 68
    :goto_1
    const/4 v0, 0x1

    .line 69
    if-eqz p1, :cond_4

    .line 70
    .line 71
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    goto :goto_2

    .line 76
    :cond_4
    move p1, v0

    .line 77
    :goto_2
    if-nez p1, :cond_5

    .line 78
    .line 79
    move-object p1, p2

    .line 80
    goto :goto_3

    .line 81
    :cond_5
    add-int/2addr p1, v0

    .line 82
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    :cond_6
    :goto_3
    return-object p1

    .line 87
    :pswitch_2
    check-cast p1, Ljava/lang/Integer;

    .line 88
    .line 89
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    check-cast p2, Li9/h;

    .line 94
    .line 95
    add-int/lit8 p1, p1, 0x1

    .line 96
    .line 97
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    return-object p1

    .line 102
    :pswitch_3
    check-cast p1, Li9/j;

    .line 103
    .line 104
    check-cast p2, Li9/h;

    .line 105
    .line 106
    const-string v0, "acc"

    .line 107
    .line 108
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    const-string v0, "element"

    .line 112
    .line 113
    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-interface {p2}, Li9/h;->getKey()Li9/i;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-interface {p1, v0}, Li9/j;->minusKey(Li9/i;)Li9/j;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    sget-object v0, Li9/k;->j:Li9/k;

    .line 125
    .line 126
    if-ne p1, v0, :cond_7

    .line 127
    .line 128
    goto :goto_5

    .line 129
    :cond_7
    sget-object v1, Li9/f;->j:Li9/f;

    .line 130
    .line 131
    invoke-interface {p1, v1}, Li9/j;->get(Li9/i;)Li9/h;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    check-cast v2, Li9/g;

    .line 136
    .line 137
    if-nez v2, :cond_8

    .line 138
    .line 139
    new-instance v0, Li9/d;

    .line 140
    .line 141
    invoke-direct {v0, p1, p2}, Li9/d;-><init>(Li9/j;Li9/h;)V

    .line 142
    .line 143
    .line 144
    :goto_4
    move-object p2, v0

    .line 145
    goto :goto_5

    .line 146
    :cond_8
    invoke-interface {p1, v1}, Li9/j;->minusKey(Li9/i;)Li9/j;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    if-ne p1, v0, :cond_9

    .line 151
    .line 152
    new-instance p1, Li9/d;

    .line 153
    .line 154
    invoke-direct {p1, p2, v2}, Li9/d;-><init>(Li9/j;Li9/h;)V

    .line 155
    .line 156
    .line 157
    move-object p2, p1

    .line 158
    goto :goto_5

    .line 159
    :cond_9
    new-instance v0, Li9/d;

    .line 160
    .line 161
    new-instance v1, Li9/d;

    .line 162
    .line 163
    invoke-direct {v1, p1, p2}, Li9/d;-><init>(Li9/j;Li9/h;)V

    .line 164
    .line 165
    .line 166
    invoke-direct {v0, v1, v2}, Li9/d;-><init>(Li9/j;Li9/h;)V

    .line 167
    .line 168
    .line 169
    goto :goto_4

    .line 170
    :goto_5
    return-object p2

    .line 171
    :pswitch_4
    check-cast p1, Ljava/lang/String;

    .line 172
    .line 173
    check-cast p2, Li9/h;

    .line 174
    .line 175
    const-string v0, "acc"

    .line 176
    .line 177
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    const-string v0, "element"

    .line 181
    .line 182
    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-nez v0, :cond_a

    .line 190
    .line 191
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    goto :goto_6

    .line 196
    :cond_a
    new-instance v0, Ljava/lang/StringBuilder;

    .line 197
    .line 198
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    const-string p1, ", "

    .line 205
    .line 206
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    :goto_6
    return-object p1

    .line 217
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
