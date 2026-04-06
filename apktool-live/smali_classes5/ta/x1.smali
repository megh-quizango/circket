.class public final Lta/x1;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lpa/b;


# static fields
.field public static final a:Lta/x1;

.field public static final b:Lta/a1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lta/x1;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lta/x1;->a:Lta/x1;

    .line 7
    .line 8
    new-instance v0, Lta/a1;

    .line 9
    .line 10
    const-string v1, "kotlin.uuid.Uuid"

    .line 11
    .line 12
    sget-object v2, Lra/n;->a:Lra/n;

    .line 13
    .line 14
    invoke-direct {v0, v1, v2}, Lta/a1;-><init>(Ljava/lang/String;Lra/o;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lta/x1;->b:Lta/a1;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final deserialize(Lsa/e;)Ljava/lang/Object;
    .locals 16

    .line 1
    const-string v0, "decoder"

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lda/a;->l:Lda/a$a;

    .line 9
    .line 10
    invoke-interface {v1}, Lsa/e;->decodeString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    const-string v0, "uuidString"

    .line 18
    .line 19
    invoke-static {v1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const-wide/16 v2, 0x0

    .line 27
    .line 28
    const/16 v4, 0x10

    .line 29
    .line 30
    const/4 v5, 0x0

    .line 31
    const/16 v6, 0x20

    .line 32
    .line 33
    if-eq v0, v6, :cond_3

    .line 34
    .line 35
    const/16 v7, 0x24

    .line 36
    .line 37
    if-eq v0, v7, :cond_1

    .line 38
    .line 39
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 40
    .line 41
    new-instance v2, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    const-string v3, "Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \""

    .line 44
    .line 45
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    const/16 v4, 0x40

    .line 53
    .line 54
    if-gt v3, v4, :cond_0

    .line 55
    .line 56
    move-object v3, v1

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    invoke-virtual {v1, v5, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    const-string v4, "substring(...)"

    .line 63
    .line 64
    invoke-static {v3, v4}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const-string v4, "..."

    .line 68
    .line 69
    invoke-virtual {v3, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    :goto_0
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string v3, "\" of length "

    .line 77
    .line 78
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    throw v0

    .line 96
    :cond_1
    const/16 v0, 0x8

    .line 97
    .line 98
    invoke-static {v5, v0, v1}, Lba/g;->b(IILjava/lang/String;)J

    .line 99
    .line 100
    .line 101
    move-result-wide v8

    .line 102
    invoke-static {v0, v1}, Lda/c;->b(ILjava/lang/String;)V

    .line 103
    .line 104
    .line 105
    const/16 v0, 0x9

    .line 106
    .line 107
    const/16 v5, 0xd

    .line 108
    .line 109
    invoke-static {v0, v5, v1}, Lba/g;->b(IILjava/lang/String;)J

    .line 110
    .line 111
    .line 112
    move-result-wide v10

    .line 113
    invoke-static {v5, v1}, Lda/c;->b(ILjava/lang/String;)V

    .line 114
    .line 115
    .line 116
    const/16 v0, 0xe

    .line 117
    .line 118
    const/16 v5, 0x12

    .line 119
    .line 120
    invoke-static {v0, v5, v1}, Lba/g;->b(IILjava/lang/String;)J

    .line 121
    .line 122
    .line 123
    move-result-wide v12

    .line 124
    invoke-static {v5, v1}, Lda/c;->b(ILjava/lang/String;)V

    .line 125
    .line 126
    .line 127
    const/16 v0, 0x13

    .line 128
    .line 129
    const/16 v5, 0x17

    .line 130
    .line 131
    invoke-static {v0, v5, v1}, Lba/g;->b(IILjava/lang/String;)J

    .line 132
    .line 133
    .line 134
    move-result-wide v14

    .line 135
    invoke-static {v5, v1}, Lda/c;->b(ILjava/lang/String;)V

    .line 136
    .line 137
    .line 138
    const/16 v0, 0x18

    .line 139
    .line 140
    invoke-static {v0, v7, v1}, Lba/g;->b(IILjava/lang/String;)J

    .line 141
    .line 142
    .line 143
    move-result-wide v0

    .line 144
    shl-long v5, v8, v6

    .line 145
    .line 146
    shl-long v7, v10, v4

    .line 147
    .line 148
    or-long v4, v5, v7

    .line 149
    .line 150
    or-long v7, v4, v12

    .line 151
    .line 152
    const/16 v4, 0x30

    .line 153
    .line 154
    shl-long v4, v14, v4

    .line 155
    .line 156
    or-long v9, v4, v0

    .line 157
    .line 158
    cmp-long v0, v7, v2

    .line 159
    .line 160
    if-nez v0, :cond_2

    .line 161
    .line 162
    cmp-long v0, v9, v2

    .line 163
    .line 164
    if-nez v0, :cond_2

    .line 165
    .line 166
    sget-object v0, Lda/a;->m:Lda/a;

    .line 167
    .line 168
    return-object v0

    .line 169
    :cond_2
    new-instance v6, Lda/a;

    .line 170
    .line 171
    const/4 v11, 0x0

    .line 172
    invoke-direct/range {v6 .. v11}, Lda/a;-><init>(JJLkotlin/jvm/internal/k;)V

    .line 173
    .line 174
    .line 175
    return-object v6

    .line 176
    :cond_3
    invoke-static {v5, v4, v1}, Lba/g;->b(IILjava/lang/String;)J

    .line 177
    .line 178
    .line 179
    move-result-wide v7

    .line 180
    invoke-static {v4, v6, v1}, Lba/g;->b(IILjava/lang/String;)J

    .line 181
    .line 182
    .line 183
    move-result-wide v0

    .line 184
    cmp-long v4, v7, v2

    .line 185
    .line 186
    if-nez v4, :cond_4

    .line 187
    .line 188
    cmp-long v2, v0, v2

    .line 189
    .line 190
    if-nez v2, :cond_4

    .line 191
    .line 192
    sget-object v0, Lda/a;->m:Lda/a;

    .line 193
    .line 194
    return-object v0

    .line 195
    :cond_4
    move-wide v3, v0

    .line 196
    new-instance v0, Lda/a;

    .line 197
    .line 198
    const/4 v5, 0x0

    .line 199
    move-wide v1, v7

    .line 200
    invoke-direct/range {v0 .. v5}, Lda/a;-><init>(JJLkotlin/jvm/internal/k;)V

    .line 201
    .line 202
    .line 203
    return-object v0
.end method

.method public final getDescriptor()Lra/p;
    .locals 1

    .line 1
    sget-object v0, Lta/x1;->b:Lta/a1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final serialize(Lsa/f;Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p2, Lda/a;

    .line 2
    .line 3
    const-string v0, "value"

    .line 4
    .line 5
    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p2}, Lda/a;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-interface {p1, p2}, Lsa/f;->encodeString(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
