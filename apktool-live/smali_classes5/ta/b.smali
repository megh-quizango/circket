.class public abstract Lta/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lpa/b;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Lsa/c;Ljava/lang/String;)Lpa/a;
    .locals 1

    .line 1
    invoke-interface {p1}, Lsa/c;->getSerializersModule()Lwa/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0}, Lta/b;->c()Lz9/c;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1, p2, v0}, Lwa/d;->c(Ljava/lang/String;Lz9/c;)Lpa/a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public b(Lsa/b;Ljava/lang/Object;)Lpa/i;
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lsa/f;->getSerializersModule()Lwa/d;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0}, Lta/b;->c()Lz9/c;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p1, v0, p2}, Lwa/d;->d(Lz9/c;Ljava/lang/Object;)Lpa/i;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public abstract c()Lz9/c;
.end method

.method public final deserialize(Lsa/e;)Ljava/lang/Object;
    .locals 7

    .line 1
    const-string v0, "decoder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lpa/i;->getDescriptor()Lra/p;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {p1, v0}, Lsa/e;->beginStructure(Lra/p;)Lsa/c;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    new-instance v1, Lkotlin/jvm/internal/l0;

    .line 15
    .line 16
    invoke-direct {v1}, Lkotlin/jvm/internal/l0;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1}, Lsa/c;->decodeSequentially()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x1

    .line 24
    const/4 v4, 0x0

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    invoke-interface {p0}, Lpa/i;->getDescriptor()Lra/p;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const/4 v2, 0x0

    .line 32
    invoke-interface {p1, v1, v2}, Lsa/c;->decodeStringElement(Lra/p;I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-static {p0, p1, v1}, Lpa/e;->x(Lta/b;Lsa/c;Ljava/lang/String;)Lpa/a;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-interface {p0}, Lpa/i;->getDescriptor()Lra/p;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-interface {p1, v2, v3, v1, v4}, Lsa/c;->decodeSerializableElement(Lra/p;ILpa/a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    goto :goto_1

    .line 49
    :cond_0
    move-object v2, v4

    .line 50
    :goto_0
    invoke-interface {p0}, Lpa/i;->getDescriptor()Lra/p;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    invoke-interface {p1, v5}, Lsa/c;->decodeElementIndex(Lra/p;)I

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    const/4 v6, -0x1

    .line 59
    if-eq v5, v6, :cond_5

    .line 60
    .line 61
    if-eqz v5, :cond_4

    .line 62
    .line 63
    if-eq v5, v3, :cond_2

    .line 64
    .line 65
    new-instance p1, Lpa/h;

    .line 66
    .line 67
    new-instance v0, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    const-string v2, "Invalid index in polymorphic deserialization of "

    .line 70
    .line 71
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    iget-object v1, v1, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v1, Ljava/lang/String;

    .line 77
    .line 78
    if-nez v1, :cond_1

    .line 79
    .line 80
    const-string v1, "unknown class"

    .line 81
    .line 82
    :cond_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string v1, "\n Expected 0, 1 or DECODE_DONE(-1), but found "

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-direct {p1, v0}, Lpa/h;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw p1

    .line 101
    :cond_2
    iget-object v2, v1, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 102
    .line 103
    if-eqz v2, :cond_3

    .line 104
    .line 105
    iput-object v2, v1, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v2, Ljava/lang/String;

    .line 108
    .line 109
    invoke-static {p0, p1, v2}, Lpa/e;->x(Lta/b;Lsa/c;Ljava/lang/String;)Lpa/a;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-interface {p0}, Lpa/i;->getDescriptor()Lra/p;

    .line 114
    .line 115
    .line 116
    move-result-object v6

    .line 117
    invoke-interface {p1, v6, v5, v2, v4}, Lsa/c;->decodeSerializableElement(Lra/p;ILpa/a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    goto :goto_0

    .line 122
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 123
    .line 124
    const-string v0, "Cannot read polymorphic value before its type token"

    .line 125
    .line 126
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    throw p1

    .line 130
    :cond_4
    invoke-interface {p0}, Lpa/i;->getDescriptor()Lra/p;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    invoke-interface {p1, v6, v5}, Lsa/c;->decodeStringElement(Lra/p;I)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v5

    .line 138
    iput-object v5, v1, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_5
    if-eqz v2, :cond_6

    .line 142
    .line 143
    move-object v1, v2

    .line 144
    :goto_1
    invoke-interface {p1, v0}, Lsa/c;->endStructure(Lra/p;)V

    .line 145
    .line 146
    .line 147
    return-object v1

    .line 148
    :cond_6
    new-instance p1, Ljava/lang/StringBuilder;

    .line 149
    .line 150
    const-string v0, "Polymorphic value has not been read for class "

    .line 151
    .line 152
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    iget-object v0, v1, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast v0, Ljava/lang/String;

    .line 158
    .line 159
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 167
    .line 168
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    throw v0
.end method

.method public final serialize(Lsa/f;Ljava/lang/Object;)V
    .locals 5

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Lsa/b;

    .line 8
    .line 9
    invoke-static {p0, v0, p2}, Lpa/e;->y(Lta/b;Lsa/b;Ljava/lang/Object;)Lpa/i;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {p0}, Lpa/i;->getDescriptor()Lra/p;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-interface {p1, v1}, Lsa/f;->beginStructure(Lra/p;)Lsa/d;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-interface {p0}, Lpa/i;->getDescriptor()Lra/p;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-interface {v0}, Lpa/i;->getDescriptor()Lra/p;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-interface {v3}, Lra/p;->h()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    const/4 v4, 0x0

    .line 34
    invoke-interface {p1, v2, v4, v3}, Lsa/d;->encodeStringElement(Lra/p;ILjava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-interface {p0}, Lpa/i;->getDescriptor()Lra/p;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    const/4 v3, 0x1

    .line 42
    invoke-interface {p1, v2, v3, v0, p2}, Lsa/d;->encodeSerializableElement(Lra/p;ILpa/i;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {p1, v1}, Lsa/d;->endStructure(Lra/p;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method
