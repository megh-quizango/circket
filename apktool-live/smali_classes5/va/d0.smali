.class public Lva/d0;
.super Lsa/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lua/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lva/d0$a;
    }
.end annotation


# instance fields
.field public final a:Lua/b;

.field public final b:Lva/j0;

.field public final c:Lva/a;

.field public final d:Lwa/d;

.field public e:I

.field public f:Lva/d0$a;

.field public final g:Lua/g;

.field public final h:Lva/p;


# direct methods
.method public constructor <init>(Lua/b;Lva/j0;Lva/a;Lra/p;Lva/d0$a;)V
    .locals 1

    .line 1
    const-string v0, "json"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mode"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "lexer"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "descriptor"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Lsa/a;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lva/d0;->a:Lua/b;

    .line 25
    .line 26
    iput-object p2, p0, Lva/d0;->b:Lva/j0;

    .line 27
    .line 28
    iput-object p3, p0, Lva/d0;->c:Lva/a;

    .line 29
    .line 30
    iget-object p2, p1, Lua/b;->b:Lwa/d;

    .line 31
    .line 32
    iput-object p2, p0, Lva/d0;->d:Lwa/d;

    .line 33
    .line 34
    const/4 p2, -0x1

    .line 35
    iput p2, p0, Lva/d0;->e:I

    .line 36
    .line 37
    iput-object p5, p0, Lva/d0;->f:Lva/d0$a;

    .line 38
    .line 39
    iget-object p1, p1, Lua/b;->a:Lua/g;

    .line 40
    .line 41
    iput-object p1, p0, Lva/d0;->g:Lua/g;

    .line 42
    .line 43
    iget-boolean p1, p1, Lua/g;->f:Z

    .line 44
    .line 45
    if-eqz p1, :cond_0

    .line 46
    .line 47
    const/4 p1, 0x0

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    new-instance p1, Lva/p;

    .line 50
    .line 51
    invoke-direct {p1, p4}, Lva/p;-><init>(Lra/p;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    iput-object p1, p0, Lva/d0;->h:Lva/p;

    .line 55
    .line 56
    return-void
.end method


# virtual methods
.method public final a()Lua/i;
    .locals 3

    .line 1
    new-instance v0, Lva/c0;

    .line 2
    .line 3
    iget-object v1, p0, Lva/d0;->a:Lua/b;

    .line 4
    .line 5
    iget-object v1, v1, Lua/b;->a:Lua/g;

    .line 6
    .line 7
    iget-object v2, p0, Lva/d0;->c:Lva/a;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2}, Lva/c0;-><init>(Lua/g;Lva/a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Lva/c0;->b()Lua/i;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method public final beginStructure(Lra/p;)Lsa/c;
    .locals 9

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lva/d0;->a:Lua/b;

    .line 7
    .line 8
    invoke-static {p1, v0}, Lpa/e;->N(Lra/p;Lua/b;)Lva/j0;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    iget-object v1, p0, Lva/d0;->c:Lva/a;

    .line 13
    .line 14
    iget-object v2, v1, Lva/a;->b:Lva/u;

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    iget v4, v2, Lva/u;->c:I

    .line 20
    .line 21
    const/4 v5, 0x1

    .line 22
    add-int/2addr v4, v5

    .line 23
    iput v4, v2, Lva/u;->c:I

    .line 24
    .line 25
    iget-object v6, v2, Lva/u;->a:[Ljava/lang/Object;

    .line 26
    .line 27
    array-length v7, v6

    .line 28
    if-ne v4, v7, :cond_0

    .line 29
    .line 30
    mul-int/lit8 v7, v4, 0x2

    .line 31
    .line 32
    invoke-static {v6, v7}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    const-string v8, "copyOf(...)"

    .line 37
    .line 38
    invoke-static {v6, v8}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iput-object v6, v2, Lva/u;->a:[Ljava/lang/Object;

    .line 42
    .line 43
    iget-object v6, v2, Lva/u;->b:[I

    .line 44
    .line 45
    invoke-static {v6, v7}, Ljava/util/Arrays;->copyOf([II)[I

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    invoke-static {v6, v8}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    iput-object v6, v2, Lva/u;->b:[I

    .line 53
    .line 54
    :cond_0
    iget-object v2, v2, Lva/u;->a:[Ljava/lang/Object;

    .line 55
    .line 56
    aput-object p1, v2, v4

    .line 57
    .line 58
    iget-char v2, v3, Lva/j0;->j:C

    .line 59
    .line 60
    invoke-virtual {v1, v2}, Lva/a;->g(C)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1}, Lva/a;->s()B

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    const/4 v4, 0x4

    .line 68
    if-eq v2, v4, :cond_3

    .line 69
    .line 70
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eq v1, v5, :cond_2

    .line 75
    .line 76
    const/4 v2, 0x2

    .line 77
    if-eq v1, v2, :cond_2

    .line 78
    .line 79
    const/4 v2, 0x3

    .line 80
    if-eq v1, v2, :cond_2

    .line 81
    .line 82
    iget-object v1, p0, Lva/d0;->b:Lva/j0;

    .line 83
    .line 84
    if-ne v1, v3, :cond_1

    .line 85
    .line 86
    iget-object v0, v0, Lua/b;->a:Lua/g;

    .line 87
    .line 88
    iget-boolean v0, v0, Lua/g;->f:Z

    .line 89
    .line 90
    if-eqz v0, :cond_1

    .line 91
    .line 92
    return-object p0

    .line 93
    :cond_1
    new-instance v1, Lva/d0;

    .line 94
    .line 95
    iget-object v4, p0, Lva/d0;->c:Lva/a;

    .line 96
    .line 97
    iget-object v6, p0, Lva/d0;->f:Lva/d0$a;

    .line 98
    .line 99
    iget-object v2, p0, Lva/d0;->a:Lua/b;

    .line 100
    .line 101
    move-object v5, p1

    .line 102
    invoke-direct/range {v1 .. v6}, Lva/d0;-><init>(Lua/b;Lva/j0;Lva/a;Lra/p;Lva/d0$a;)V

    .line 103
    .line 104
    .line 105
    return-object v1

    .line 106
    :cond_2
    move-object v5, p1

    .line 107
    new-instance v1, Lva/d0;

    .line 108
    .line 109
    iget-object v4, p0, Lva/d0;->c:Lva/a;

    .line 110
    .line 111
    iget-object v6, p0, Lva/d0;->f:Lva/d0$a;

    .line 112
    .line 113
    iget-object v2, p0, Lva/d0;->a:Lua/b;

    .line 114
    .line 115
    invoke-direct/range {v1 .. v6}, Lva/d0;-><init>(Lua/b;Lva/j0;Lva/a;Lra/p;Lva/d0$a;)V

    .line 116
    .line 117
    .line 118
    return-object v1

    .line 119
    :cond_3
    const/4 p1, 0x0

    .line 120
    const/4 v0, 0x6

    .line 121
    const-string v2, "Unexpected leading comma"

    .line 122
    .line 123
    const/4 v3, 0x0

    .line 124
    invoke-static {v1, v2, p1, v3, v0}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 125
    .line 126
    .line 127
    throw v3
.end method

.method public final decodeBoolean()Z
    .locals 11

    .line 1
    iget-object v0, p0, Lva/d0;->c:Lva/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lva/a;->v()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0}, Lva/a;->q()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const-string v3, "EOF"

    .line 16
    .line 17
    const/4 v4, 0x6

    .line 18
    const/4 v5, 0x0

    .line 19
    const/4 v6, 0x0

    .line 20
    if-eq v1, v2, :cond_7

    .line 21
    .line 22
    invoke-virtual {v0}, Lva/a;->q()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v2, v1}, Ljava/lang/String;->charAt(I)C

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const/16 v7, 0x22

    .line 31
    .line 32
    const/4 v8, 0x1

    .line 33
    if-ne v2, v7, :cond_0

    .line 34
    .line 35
    add-int/lit8 v1, v1, 0x1

    .line 36
    .line 37
    move v2, v8

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    move v2, v6

    .line 40
    :goto_0
    invoke-virtual {v0, v1}, Lva/a;->u(I)I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    invoke-virtual {v0}, Lva/a;->q()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v9

    .line 48
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 49
    .line 50
    .line 51
    move-result v9

    .line 52
    if-ge v1, v9, :cond_6

    .line 53
    .line 54
    const/4 v9, -0x1

    .line 55
    if-eq v1, v9, :cond_6

    .line 56
    .line 57
    invoke-virtual {v0}, Lva/a;->q()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v9

    .line 61
    add-int/lit8 v10, v1, 0x1

    .line 62
    .line 63
    invoke-virtual {v9, v1}, Ljava/lang/String;->charAt(I)C

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    or-int/lit8 v1, v1, 0x20

    .line 68
    .line 69
    const/16 v9, 0x66

    .line 70
    .line 71
    if-eq v1, v9, :cond_2

    .line 72
    .line 73
    const/16 v9, 0x74

    .line 74
    .line 75
    if-ne v1, v9, :cond_1

    .line 76
    .line 77
    const-string v1, "rue"

    .line 78
    .line 79
    invoke-virtual {v0, v10, v1}, Lva/a;->c(ILjava/lang/String;)V

    .line 80
    .line 81
    .line 82
    move v1, v8

    .line 83
    goto :goto_1

    .line 84
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    const-string v2, "Expected valid boolean literal prefix, but had \'"

    .line 87
    .line 88
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0}, Lva/a;->j()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const/16 v2, 0x27

    .line 99
    .line 100
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-static {v0, v1, v6, v5, v4}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 108
    .line 109
    .line 110
    throw v5

    .line 111
    :cond_2
    const-string v1, "alse"

    .line 112
    .line 113
    invoke-virtual {v0, v10, v1}, Lva/a;->c(ILjava/lang/String;)V

    .line 114
    .line 115
    .line 116
    move v1, v6

    .line 117
    :goto_1
    if-eqz v2, :cond_5

    .line 118
    .line 119
    iget v2, v0, Lva/a;->a:I

    .line 120
    .line 121
    invoke-virtual {v0}, Lva/a;->q()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v9

    .line 125
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 126
    .line 127
    .line 128
    move-result v9

    .line 129
    if-eq v2, v9, :cond_4

    .line 130
    .line 131
    invoke-virtual {v0}, Lva/a;->q()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    iget v3, v0, Lva/a;->a:I

    .line 136
    .line 137
    invoke-virtual {v2, v3}, Ljava/lang/String;->charAt(I)C

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    if-ne v2, v7, :cond_3

    .line 142
    .line 143
    iget v2, v0, Lva/a;->a:I

    .line 144
    .line 145
    add-int/2addr v2, v8

    .line 146
    iput v2, v0, Lva/a;->a:I

    .line 147
    .line 148
    return v1

    .line 149
    :cond_3
    const-string v1, "Expected closing quotation mark"

    .line 150
    .line 151
    invoke-static {v0, v1, v6, v5, v4}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 152
    .line 153
    .line 154
    throw v5

    .line 155
    :cond_4
    invoke-static {v0, v3, v6, v5, v4}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 156
    .line 157
    .line 158
    throw v5

    .line 159
    :cond_5
    return v1

    .line 160
    :cond_6
    invoke-static {v0, v3, v6, v5, v4}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 161
    .line 162
    .line 163
    throw v5

    .line 164
    :cond_7
    invoke-static {v0, v3, v6, v5, v4}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 165
    .line 166
    .line 167
    throw v5
.end method

.method public final decodeByte()B
    .locals 6

    .line 1
    iget-object v0, p0, Lva/d0;->c:Lva/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lva/a;->h()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    long-to-int v3, v1

    .line 8
    int-to-byte v3, v3

    .line 9
    int-to-long v4, v3

    .line 10
    cmp-long v4, v1, v4

    .line 11
    .line 12
    if-nez v4, :cond_0

    .line 13
    .line 14
    return v3

    .line 15
    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v4, "Failed to parse byte for input \'"

    .line 18
    .line 19
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const/16 v1, 0x27

    .line 26
    .line 27
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const/4 v2, 0x0

    .line 35
    const/4 v3, 0x6

    .line 36
    const/4 v4, 0x0

    .line 37
    invoke-static {v0, v1, v2, v4, v3}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 38
    .line 39
    .line 40
    throw v4
.end method

.method public final decodeChar()C
    .locals 5

    .line 1
    iget-object v0, p0, Lva/d0;->c:Lva/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lva/a;->j()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x1

    .line 12
    const/4 v4, 0x0

    .line 13
    if-ne v2, v3, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1, v4}, Ljava/lang/String;->charAt(I)C

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    return v0

    .line 20
    :cond_0
    const-string v2, "Expected single char, but got \'"

    .line 21
    .line 22
    const/16 v3, 0x27

    .line 23
    .line 24
    invoke-static {v3, v2, v1}, Landroidx/compose/ui/graphics/vector/a;->h(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const/4 v2, 0x6

    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-static {v0, v1, v4, v3, v2}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 31
    .line 32
    .line 33
    throw v3
.end method

.method public final decodeDouble()D
    .locals 5

    .line 1
    iget-object v0, p0, Lva/d0;->c:Lva/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lva/a;->j()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :try_start_0
    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 9
    .line 10
    .line 11
    move-result-wide v3
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    iget-object v1, p0, Lva/d0;->a:Lua/b;

    .line 13
    .line 14
    iget-object v1, v1, Lua/b;->a:Lua/g;

    .line 15
    .line 16
    iget-boolean v1, v1, Lua/g;->k:Z

    .line 17
    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    invoke-static {v3, v4}, Ljava/lang/Double;->isInfinite(D)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    invoke-static {v3, v4}, Ljava/lang/Double;->isNaN(D)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-static {v0, v1}, Lp9/a;->K(Lva/a;Ljava/lang/Number;)V

    .line 38
    .line 39
    .line 40
    throw v2

    .line 41
    :cond_1
    :goto_0
    return-wide v3

    .line 42
    :catch_0
    const-string v3, "Failed to parse type \'double\' for input \'"

    .line 43
    .line 44
    const/16 v4, 0x27

    .line 45
    .line 46
    invoke-static {v4, v3, v1}, Landroidx/compose/ui/graphics/vector/a;->h(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    const/4 v3, 0x0

    .line 51
    const/4 v4, 0x6

    .line 52
    invoke-static {v0, v1, v3, v2, v4}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 53
    .line 54
    .line 55
    throw v2
.end method

.method public final decodeElementIndex(Lra/p;)I
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "descriptor"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, v0, Lva/d0;->b:Lva/j0;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    const-string v4, "object"

    .line 17
    .line 18
    const/4 v5, 0x6

    .line 19
    const/16 v6, 0x3a

    .line 20
    .line 21
    const/4 v7, 0x0

    .line 22
    iget-object v8, v0, Lva/d0;->a:Lua/b;

    .line 23
    .line 24
    const/4 v9, 0x1

    .line 25
    const/4 v10, -0x1

    .line 26
    iget-object v11, v0, Lva/d0;->c:Lva/a;

    .line 27
    .line 28
    const/4 v12, 0x0

    .line 29
    if-eqz v3, :cond_e

    .line 30
    .line 31
    const/4 v1, 0x2

    .line 32
    if-eq v3, v1, :cond_4

    .line 33
    .line 34
    invoke-virtual {v11}, Lva/a;->w()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-virtual {v11}, Lva/a;->b()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_2

    .line 43
    .line 44
    iget v3, v0, Lva/d0;->e:I

    .line 45
    .line 46
    if-eq v3, v10, :cond_1

    .line 47
    .line 48
    if-eqz v1, :cond_0

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    const-string v1, "Expected end of the array or comma"

    .line 52
    .line 53
    invoke-static {v11, v1, v7, v12, v5}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 54
    .line 55
    .line 56
    throw v12

    .line 57
    :cond_1
    :goto_0
    add-int/lit8 v10, v3, 0x1

    .line 58
    .line 59
    iput v10, v0, Lva/d0;->e:I

    .line 60
    .line 61
    goto/16 :goto_17

    .line 62
    .line 63
    :cond_2
    if-eqz v1, :cond_30

    .line 64
    .line 65
    iget-object v1, v8, Lua/b;->a:Lua/g;

    .line 66
    .line 67
    iget-boolean v1, v1, Lua/g;->n:Z

    .line 68
    .line 69
    if-eqz v1, :cond_3

    .line 70
    .line 71
    goto/16 :goto_17

    .line 72
    .line 73
    :cond_3
    const-string v1, "array"

    .line 74
    .line 75
    invoke-static {v11, v1}, Lp9/a;->x(Lva/a;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw v12

    .line 79
    :cond_4
    iget v1, v0, Lva/d0;->e:I

    .line 80
    .line 81
    rem-int/lit8 v3, v1, 0x2

    .line 82
    .line 83
    if-eqz v3, :cond_5

    .line 84
    .line 85
    move v3, v9

    .line 86
    goto :goto_1

    .line 87
    :cond_5
    move v3, v7

    .line 88
    :goto_1
    if-eqz v3, :cond_6

    .line 89
    .line 90
    if-eq v1, v10, :cond_7

    .line 91
    .line 92
    invoke-virtual {v11}, Lva/a;->w()Z

    .line 93
    .line 94
    .line 95
    move-result v7

    .line 96
    goto :goto_2

    .line 97
    :cond_6
    invoke-virtual {v11, v6}, Lva/a;->g(C)V

    .line 98
    .line 99
    .line 100
    :cond_7
    :goto_2
    invoke-virtual {v11}, Lva/a;->b()Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_c

    .line 105
    .line 106
    if-eqz v3, :cond_b

    .line 107
    .line 108
    iget v1, v0, Lva/d0;->e:I

    .line 109
    .line 110
    const/4 v3, 0x4

    .line 111
    if-ne v1, v10, :cond_9

    .line 112
    .line 113
    iget v1, v11, Lva/a;->a:I

    .line 114
    .line 115
    if-nez v7, :cond_8

    .line 116
    .line 117
    goto :goto_3

    .line 118
    :cond_8
    const-string v2, "Unexpected leading comma"

    .line 119
    .line 120
    invoke-static {v11, v2, v1, v12, v3}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 121
    .line 122
    .line 123
    throw v12

    .line 124
    :cond_9
    iget v1, v11, Lva/a;->a:I

    .line 125
    .line 126
    if-eqz v7, :cond_a

    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_a
    const-string v2, "Expected comma after the key-value pair"

    .line 130
    .line 131
    invoke-static {v11, v2, v1, v12, v3}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 132
    .line 133
    .line 134
    throw v12

    .line 135
    :cond_b
    :goto_3
    iget v1, v0, Lva/d0;->e:I

    .line 136
    .line 137
    add-int/lit8 v10, v1, 0x1

    .line 138
    .line 139
    iput v10, v0, Lva/d0;->e:I

    .line 140
    .line 141
    goto/16 :goto_17

    .line 142
    .line 143
    :cond_c
    if-eqz v7, :cond_30

    .line 144
    .line 145
    iget-object v1, v8, Lua/b;->a:Lua/g;

    .line 146
    .line 147
    iget-boolean v1, v1, Lua/g;->n:Z

    .line 148
    .line 149
    if-eqz v1, :cond_d

    .line 150
    .line 151
    goto/16 :goto_17

    .line 152
    .line 153
    :cond_d
    invoke-static {v11, v4}, Lp9/a;->x(Lva/a;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    throw v12

    .line 157
    :cond_e
    invoke-virtual {v11}, Lva/a;->w()Z

    .line 158
    .line 159
    .line 160
    move-result v3

    .line 161
    :goto_4
    invoke-virtual {v11}, Lva/a;->b()Z

    .line 162
    .line 163
    .line 164
    move-result v13

    .line 165
    iget-object v10, v0, Lva/d0;->h:Lva/p;

    .line 166
    .line 167
    if-eqz v13, :cond_28

    .line 168
    .line 169
    iget-object v3, v0, Lva/d0;->g:Lua/g;

    .line 170
    .line 171
    iget-boolean v13, v3, Lua/g;->c:Z

    .line 172
    .line 173
    if-eqz v13, :cond_f

    .line 174
    .line 175
    invoke-virtual {v11}, Lva/a;->k()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v17

    .line 179
    :goto_5
    move-object/from16 v15, v17

    .line 180
    .line 181
    const-wide/16 v18, 0x1

    .line 182
    .line 183
    goto :goto_6

    .line 184
    :cond_f
    invoke-virtual {v11}, Lva/a;->d()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v17

    .line 188
    goto :goto_5

    .line 189
    :goto_6
    invoke-virtual {v11, v6}, Lva/a;->g(C)V

    .line 190
    .line 191
    .line 192
    invoke-static {v1, v8, v15}, Lva/s;->b(Lra/p;Lua/b;Ljava/lang/String;)I

    .line 193
    .line 194
    .line 195
    move-result v6

    .line 196
    const/4 v5, -0x3

    .line 197
    if-eq v6, v5, :cond_19

    .line 198
    .line 199
    iget-boolean v12, v3, Lua/g;->h:Z

    .line 200
    .line 201
    if-eqz v12, :cond_15

    .line 202
    .line 203
    invoke-interface {v1, v6}, Lra/p;->i(I)Z

    .line 204
    .line 205
    .line 206
    move-result v12

    .line 207
    invoke-interface {v1, v6}, Lra/p;->g(I)Lra/p;

    .line 208
    .line 209
    .line 210
    move-result-object v14

    .line 211
    if-eqz v12, :cond_10

    .line 212
    .line 213
    invoke-interface {v14}, Lra/p;->b()Z

    .line 214
    .line 215
    .line 216
    move-result v21

    .line 217
    if-nez v21, :cond_10

    .line 218
    .line 219
    invoke-virtual {v11, v9}, Lva/a;->x(Z)Z

    .line 220
    .line 221
    .line 222
    move-result v21

    .line 223
    if-eqz v21, :cond_10

    .line 224
    .line 225
    move/from16 v21, v9

    .line 226
    .line 227
    goto :goto_9

    .line 228
    :cond_10
    move/from16 v21, v9

    .line 229
    .line 230
    invoke-interface {v14}, Lra/p;->getKind()Lra/u;

    .line 231
    .line 232
    .line 233
    move-result-object v9

    .line 234
    sget-object v5, Lra/t;->a:Lra/t;

    .line 235
    .line 236
    invoke-static {v9, v5}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v5

    .line 240
    if-eqz v5, :cond_16

    .line 241
    .line 242
    invoke-interface {v14}, Lra/p;->b()Z

    .line 243
    .line 244
    .line 245
    move-result v5

    .line 246
    if-eqz v5, :cond_11

    .line 247
    .line 248
    invoke-virtual {v11, v7}, Lva/a;->x(Z)Z

    .line 249
    .line 250
    .line 251
    move-result v5

    .line 252
    if-eqz v5, :cond_11

    .line 253
    .line 254
    goto :goto_a

    .line 255
    :cond_11
    invoke-virtual {v11, v13}, Lva/a;->t(Z)Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v5

    .line 259
    if-nez v5, :cond_12

    .line 260
    .line 261
    goto :goto_a

    .line 262
    :cond_12
    invoke-static {v14, v8, v5}, Lva/s;->b(Lra/p;Lua/b;Ljava/lang/String;)I

    .line 263
    .line 264
    .line 265
    move-result v5

    .line 266
    iget-object v9, v8, Lua/b;->a:Lua/g;

    .line 267
    .line 268
    iget-boolean v9, v9, Lua/g;->f:Z

    .line 269
    .line 270
    if-nez v9, :cond_13

    .line 271
    .line 272
    invoke-interface {v14}, Lra/p;->b()Z

    .line 273
    .line 274
    .line 275
    move-result v9

    .line 276
    if-eqz v9, :cond_13

    .line 277
    .line 278
    move/from16 v9, v21

    .line 279
    .line 280
    :goto_7
    const/4 v14, -0x3

    .line 281
    goto :goto_8

    .line 282
    :cond_13
    move v9, v7

    .line 283
    goto :goto_7

    .line 284
    :goto_8
    if-ne v5, v14, :cond_16

    .line 285
    .line 286
    if-nez v12, :cond_14

    .line 287
    .line 288
    if-eqz v9, :cond_16

    .line 289
    .line 290
    :cond_14
    invoke-virtual {v11}, Lva/a;->i()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    :goto_9
    invoke-virtual {v11}, Lva/a;->w()Z

    .line 294
    .line 295
    .line 296
    move-result v5

    .line 297
    move v6, v7

    .line 298
    goto :goto_c

    .line 299
    :cond_15
    move/from16 v21, v9

    .line 300
    .line 301
    :cond_16
    :goto_a
    if-eqz v10, :cond_17

    .line 302
    .line 303
    iget-object v1, v10, Lva/p;->a:Lta/v;

    .line 304
    .line 305
    const/16 v3, 0x40

    .line 306
    .line 307
    if-ge v6, v3, :cond_18

    .line 308
    .line 309
    iget-wide v3, v1, Lta/v;->c:J

    .line 310
    .line 311
    shl-long v7, v18, v6

    .line 312
    .line 313
    or-long/2addr v3, v7

    .line 314
    iput-wide v3, v1, Lta/v;->c:J

    .line 315
    .line 316
    :cond_17
    :goto_b
    move v10, v6

    .line 317
    goto/16 :goto_17

    .line 318
    .line 319
    :cond_18
    ushr-int/lit8 v3, v6, 0x6

    .line 320
    .line 321
    add-int/lit8 v3, v3, -0x1

    .line 322
    .line 323
    and-int/lit8 v4, v6, 0x3f

    .line 324
    .line 325
    iget-object v1, v1, Lta/v;->d:[J

    .line 326
    .line 327
    aget-wide v7, v1, v3

    .line 328
    .line 329
    shl-long v4, v18, v4

    .line 330
    .line 331
    or-long/2addr v4, v7

    .line 332
    aput-wide v4, v1, v3

    .line 333
    .line 334
    goto :goto_b

    .line 335
    :cond_19
    move/from16 v21, v9

    .line 336
    .line 337
    move v5, v7

    .line 338
    move/from16 v6, v21

    .line 339
    .line 340
    :goto_c
    if-eqz v6, :cond_27

    .line 341
    .line 342
    iget-boolean v3, v3, Lua/g;->b:Z

    .line 343
    .line 344
    if-nez v3, :cond_1b

    .line 345
    .line 346
    iget-object v3, v0, Lva/d0;->f:Lva/d0$a;

    .line 347
    .line 348
    if-eqz v3, :cond_1a

    .line 349
    .line 350
    iget-object v5, v3, Lva/d0$a;->a:Ljava/lang/String;

    .line 351
    .line 352
    invoke-static {v5, v15}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 353
    .line 354
    .line 355
    move-result v5

    .line 356
    if-eqz v5, :cond_1a

    .line 357
    .line 358
    const/4 v5, 0x0

    .line 359
    iput-object v5, v3, Lva/d0$a;->a:Ljava/lang/String;

    .line 360
    .line 361
    goto :goto_d

    .line 362
    :cond_1a
    iget v1, v11, Lva/a;->a:I

    .line 363
    .line 364
    invoke-virtual {v11}, Lva/a;->q()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v2

    .line 368
    invoke-virtual {v2, v7, v1}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 369
    .line 370
    .line 371
    move-result-object v1

    .line 372
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v1

    .line 376
    const/4 v2, 0x6

    .line 377
    invoke-static {v2, v1, v15}, Lba/a0;->D(ILjava/lang/String;Ljava/lang/String;)I

    .line 378
    .line 379
    .line 380
    move-result v1

    .line 381
    const-string v2, "Encountered an unknown key \'"

    .line 382
    .line 383
    const/16 v3, 0x27

    .line 384
    .line 385
    invoke-static {v3, v2, v15}, Landroidx/compose/ui/graphics/vector/a;->h(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v2

    .line 389
    const-string v3, "Use \'ignoreUnknownKeys = true\' in \'Json {}\' builder to ignore unknown keys."

    .line 390
    .line 391
    invoke-virtual {v11, v1, v2, v3}, Lva/a;->m(ILjava/lang/String;Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    const/16 v20, 0x0

    .line 395
    .line 396
    throw v20

    .line 397
    :cond_1b
    :goto_d
    iget-object v3, v11, Lva/a;->b:Lva/u;

    .line 398
    .line 399
    new-instance v6, Ljava/util/ArrayList;

    .line 400
    .line 401
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v11}, Lva/a;->s()B

    .line 405
    .line 406
    .line 407
    move-result v5

    .line 408
    const/16 v9, 0x8

    .line 409
    .line 410
    if-eq v5, v9, :cond_1c

    .line 411
    .line 412
    const/4 v10, 0x6

    .line 413
    if-eq v5, v10, :cond_1c

    .line 414
    .line 415
    invoke-virtual {v11}, Lva/a;->j()Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move/from16 v12, v21

    .line 419
    .line 420
    const/4 v14, 0x6

    .line 421
    goto/16 :goto_13

    .line 422
    .line 423
    :cond_1c
    :goto_e
    invoke-virtual {v11}, Lva/a;->s()B

    .line 424
    .line 425
    .line 426
    move-result v5

    .line 427
    move/from16 v12, v21

    .line 428
    .line 429
    if-ne v5, v12, :cond_1f

    .line 430
    .line 431
    if-eqz v13, :cond_1d

    .line 432
    .line 433
    invoke-virtual {v11}, Lva/a;->j()Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    goto :goto_f

    .line 437
    :cond_1d
    invoke-virtual {v11}, Lva/a;->d()Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    :cond_1e
    :goto_f
    move/from16 v21, v12

    .line 441
    .line 442
    goto :goto_e

    .line 443
    :cond_1f
    if-eq v5, v9, :cond_26

    .line 444
    .line 445
    const/4 v10, 0x6

    .line 446
    if-ne v5, v10, :cond_20

    .line 447
    .line 448
    move v14, v10

    .line 449
    goto :goto_11

    .line 450
    :cond_20
    const/16 v10, 0x9

    .line 451
    .line 452
    if-ne v5, v10, :cond_22

    .line 453
    .line 454
    invoke-static {v6}, Le9/m0;->H(Ljava/util/List;)Ljava/lang/Object;

    .line 455
    .line 456
    .line 457
    move-result-object v5

    .line 458
    check-cast v5, Ljava/lang/Number;

    .line 459
    .line 460
    invoke-virtual {v5}, Ljava/lang/Number;->byteValue()B

    .line 461
    .line 462
    .line 463
    move-result v5

    .line 464
    if-ne v5, v9, :cond_21

    .line 465
    .line 466
    invoke-static {v6}, Le9/i0;->y(Ljava/util/List;)Ljava/lang/Object;

    .line 467
    .line 468
    .line 469
    :goto_10
    const/4 v14, 0x6

    .line 470
    goto :goto_12

    .line 471
    :cond_21
    iget v1, v11, Lva/a;->a:I

    .line 472
    .line 473
    new-instance v2, Ljava/lang/StringBuilder;

    .line 474
    .line 475
    const-string v4, "found ] instead of } at path: "

    .line 476
    .line 477
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 478
    .line 479
    .line 480
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 481
    .line 482
    .line 483
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 484
    .line 485
    .line 486
    move-result-object v2

    .line 487
    invoke-virtual {v11}, Lva/a;->q()Ljava/lang/String;

    .line 488
    .line 489
    .line 490
    move-result-object v3

    .line 491
    invoke-static {v2, v3, v1}, Lp9/a;->e(Ljava/lang/String;Ljava/lang/CharSequence;I)Lva/n;

    .line 492
    .line 493
    .line 494
    move-result-object v1

    .line 495
    throw v1

    .line 496
    :cond_22
    const/4 v10, 0x7

    .line 497
    if-ne v5, v10, :cond_24

    .line 498
    .line 499
    invoke-static {v6}, Le9/m0;->H(Ljava/util/List;)Ljava/lang/Object;

    .line 500
    .line 501
    .line 502
    move-result-object v5

    .line 503
    check-cast v5, Ljava/lang/Number;

    .line 504
    .line 505
    invoke-virtual {v5}, Ljava/lang/Number;->byteValue()B

    .line 506
    .line 507
    .line 508
    move-result v5

    .line 509
    const/4 v10, 0x6

    .line 510
    if-ne v5, v10, :cond_23

    .line 511
    .line 512
    invoke-static {v6}, Le9/i0;->y(Ljava/util/List;)Ljava/lang/Object;

    .line 513
    .line 514
    .line 515
    goto :goto_10

    .line 516
    :cond_23
    iget v1, v11, Lva/a;->a:I

    .line 517
    .line 518
    new-instance v2, Ljava/lang/StringBuilder;

    .line 519
    .line 520
    const-string v4, "found } instead of ] at path: "

    .line 521
    .line 522
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 523
    .line 524
    .line 525
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 526
    .line 527
    .line 528
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object v2

    .line 532
    invoke-virtual {v11}, Lva/a;->q()Ljava/lang/String;

    .line 533
    .line 534
    .line 535
    move-result-object v3

    .line 536
    invoke-static {v2, v3, v1}, Lp9/a;->e(Ljava/lang/String;Ljava/lang/CharSequence;I)Lva/n;

    .line 537
    .line 538
    .line 539
    move-result-object v1

    .line 540
    throw v1

    .line 541
    :cond_24
    const/16 v10, 0xa

    .line 542
    .line 543
    if-eq v5, v10, :cond_25

    .line 544
    .line 545
    goto :goto_10

    .line 546
    :cond_25
    const-string v1, "Unexpected end of input due to malformed JSON during ignoring unknown keys"

    .line 547
    .line 548
    const/4 v5, 0x0

    .line 549
    const/4 v14, 0x6

    .line 550
    invoke-static {v11, v1, v7, v5, v14}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 551
    .line 552
    .line 553
    throw v5

    .line 554
    :cond_26
    const/4 v14, 0x6

    .line 555
    :goto_11
    invoke-static {v5}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 556
    .line 557
    .line 558
    move-result-object v5

    .line 559
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 560
    .line 561
    .line 562
    :goto_12
    invoke-virtual {v11}, Lva/a;->e()B

    .line 563
    .line 564
    .line 565
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 566
    .line 567
    .line 568
    move-result v5

    .line 569
    if-nez v5, :cond_1e

    .line 570
    .line 571
    :goto_13
    invoke-virtual {v11}, Lva/a;->w()Z

    .line 572
    .line 573
    .line 574
    move-result v3

    .line 575
    move v9, v12

    .line 576
    move v5, v14

    .line 577
    :goto_14
    const/16 v6, 0x3a

    .line 578
    .line 579
    const/4 v10, -0x1

    .line 580
    const/4 v12, 0x0

    .line 581
    goto/16 :goto_4

    .line 582
    .line 583
    :cond_27
    move v3, v5

    .line 584
    move/from16 v9, v21

    .line 585
    .line 586
    const/4 v5, 0x6

    .line 587
    goto :goto_14

    .line 588
    :cond_28
    const-wide/16 v18, 0x1

    .line 589
    .line 590
    if-eqz v3, :cond_2a

    .line 591
    .line 592
    iget-object v1, v8, Lua/b;->a:Lua/g;

    .line 593
    .line 594
    iget-boolean v1, v1, Lua/g;->n:Z

    .line 595
    .line 596
    if-eqz v1, :cond_29

    .line 597
    .line 598
    goto :goto_15

    .line 599
    :cond_29
    invoke-static {v11, v4}, Lp9/a;->x(Lva/a;Ljava/lang/String;)V

    .line 600
    .line 601
    .line 602
    const/16 v20, 0x0

    .line 603
    .line 604
    throw v20

    .line 605
    :cond_2a
    :goto_15
    if-eqz v10, :cond_2f

    .line 606
    .line 607
    iget-object v1, v10, Lva/p;->a:Lta/v;

    .line 608
    .line 609
    iget-object v3, v1, Lta/v;->b:Ls9/e;

    .line 610
    .line 611
    iget-object v4, v1, Lta/v;->a:Lra/p;

    .line 612
    .line 613
    invoke-interface {v4}, Lra/p;->d()I

    .line 614
    .line 615
    .line 616
    move-result v5

    .line 617
    :cond_2b
    iget-wide v8, v1, Lta/v;->c:J

    .line 618
    .line 619
    const-wide/16 v12, -0x1

    .line 620
    .line 621
    cmp-long v6, v8, v12

    .line 622
    .line 623
    if-eqz v6, :cond_2c

    .line 624
    .line 625
    not-long v8, v8

    .line 626
    invoke-static {v8, v9}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 627
    .line 628
    .line 629
    move-result v6

    .line 630
    iget-wide v8, v1, Lta/v;->c:J

    .line 631
    .line 632
    shl-long v12, v18, v6

    .line 633
    .line 634
    or-long/2addr v8, v12

    .line 635
    iput-wide v8, v1, Lta/v;->c:J

    .line 636
    .line 637
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 638
    .line 639
    .line 640
    move-result-object v8

    .line 641
    invoke-interface {v3, v4, v8}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 642
    .line 643
    .line 644
    move-result-object v8

    .line 645
    check-cast v8, Ljava/lang/Boolean;

    .line 646
    .line 647
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 648
    .line 649
    .line 650
    move-result v8

    .line 651
    if-eqz v8, :cond_2b

    .line 652
    .line 653
    goto/16 :goto_b

    .line 654
    .line 655
    :cond_2c
    const/16 v6, 0x40

    .line 656
    .line 657
    if-le v5, v6, :cond_2f

    .line 658
    .line 659
    iget-object v1, v1, Lta/v;->d:[J

    .line 660
    .line 661
    array-length v5, v1

    .line 662
    :goto_16
    if-ge v7, v5, :cond_2f

    .line 663
    .line 664
    add-int/lit8 v6, v7, 0x1

    .line 665
    .line 666
    mul-int/lit8 v8, v6, 0x40

    .line 667
    .line 668
    aget-wide v9, v1, v7

    .line 669
    .line 670
    :cond_2d
    cmp-long v14, v9, v12

    .line 671
    .line 672
    if-eqz v14, :cond_2e

    .line 673
    .line 674
    not-long v14, v9

    .line 675
    invoke-static {v14, v15}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 676
    .line 677
    .line 678
    move-result v14

    .line 679
    shl-long v15, v18, v14

    .line 680
    .line 681
    or-long/2addr v9, v15

    .line 682
    add-int/2addr v14, v8

    .line 683
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 684
    .line 685
    .line 686
    move-result-object v15

    .line 687
    invoke-interface {v3, v4, v15}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 688
    .line 689
    .line 690
    move-result-object v15

    .line 691
    check-cast v15, Ljava/lang/Boolean;

    .line 692
    .line 693
    invoke-virtual {v15}, Ljava/lang/Boolean;->booleanValue()Z

    .line 694
    .line 695
    .line 696
    move-result v15

    .line 697
    if-eqz v15, :cond_2d

    .line 698
    .line 699
    aput-wide v9, v1, v7

    .line 700
    .line 701
    move v10, v14

    .line 702
    goto :goto_17

    .line 703
    :cond_2e
    aput-wide v9, v1, v7

    .line 704
    .line 705
    move v7, v6

    .line 706
    goto :goto_16

    .line 707
    :cond_2f
    const/4 v10, -0x1

    .line 708
    :cond_30
    :goto_17
    sget-object v1, Lva/j0;->n:Lva/j0;

    .line 709
    .line 710
    if-eq v2, v1, :cond_31

    .line 711
    .line 712
    iget-object v1, v11, Lva/a;->b:Lva/u;

    .line 713
    .line 714
    iget-object v2, v1, Lva/u;->b:[I

    .line 715
    .line 716
    iget v1, v1, Lva/u;->c:I

    .line 717
    .line 718
    aput v10, v2, v1

    .line 719
    .line 720
    :cond_31
    return v10
.end method

.method public final decodeEnum(Lra/p;)I
    .locals 3

    .line 1
    const-string v0, "enumDescriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lva/d0;->decodeString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lva/d0;->c:Lva/a;

    .line 11
    .line 12
    iget-object v1, v1, Lva/a;->b:Lva/u;

    .line 13
    .line 14
    invoke-virtual {v1}, Lva/u;->a()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, " at path "

    .line 19
    .line 20
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iget-object v2, p0, Lva/d0;->a:Lua/b;

    .line 25
    .line 26
    invoke-static {p1, v2, v0, v1}, Lva/s;->c(Lra/p;Lua/b;Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    return p1
.end method

.method public final decodeFloat()F
    .locals 5

    .line 1
    iget-object v0, p0, Lva/d0;->c:Lva/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lva/a;->j()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :try_start_0
    invoke-static {v1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 9
    .line 10
    .line 11
    move-result v1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    iget-object v3, p0, Lva/d0;->a:Lua/b;

    .line 13
    .line 14
    iget-object v3, v3, Lua/b;->a:Lua/g;

    .line 15
    .line 16
    iget-boolean v3, v3, Lua/g;->k:Z

    .line 17
    .line 18
    if-nez v3, :cond_1

    .line 19
    .line 20
    invoke-static {v1}, Ljava/lang/Float;->isInfinite(F)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-nez v3, :cond_0

    .line 25
    .line 26
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-nez v3, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-static {v0, v1}, Lp9/a;->K(Lva/a;Ljava/lang/Number;)V

    .line 38
    .line 39
    .line 40
    throw v2

    .line 41
    :cond_1
    :goto_0
    return v1

    .line 42
    :catch_0
    const-string v3, "Failed to parse type \'float\' for input \'"

    .line 43
    .line 44
    const/16 v4, 0x27

    .line 45
    .line 46
    invoke-static {v4, v3, v1}, Landroidx/compose/ui/graphics/vector/a;->h(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    const/4 v3, 0x0

    .line 51
    const/4 v4, 0x6

    .line 52
    invoke-static {v0, v1, v3, v2, v4}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 53
    .line 54
    .line 55
    throw v2
.end method

.method public final decodeInline(Lra/p;)Lsa/e;
    .locals 2

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lva/f0;->a(Lra/p;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    new-instance p1, Lva/m;

    .line 13
    .line 14
    iget-object v0, p0, Lva/d0;->c:Lva/a;

    .line 15
    .line 16
    iget-object v1, p0, Lva/d0;->a:Lua/b;

    .line 17
    .line 18
    invoke-direct {p1, v0, v1}, Lva/m;-><init>(Lva/a;Lua/b;)V

    .line 19
    .line 20
    .line 21
    return-object p1

    .line 22
    :cond_0
    invoke-super {p0, p1}, Lsa/a;->decodeInline(Lra/p;)Lsa/e;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public final decodeInt()I
    .locals 6

    .line 1
    iget-object v0, p0, Lva/d0;->c:Lva/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lva/a;->h()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    long-to-int v3, v1

    .line 8
    int-to-long v4, v3

    .line 9
    cmp-long v4, v1, v4

    .line 10
    .line 11
    if-nez v4, :cond_0

    .line 12
    .line 13
    return v3

    .line 14
    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v4, "Failed to parse int for input \'"

    .line 17
    .line 18
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const/16 v1, 0x27

    .line 25
    .line 26
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const/4 v2, 0x0

    .line 34
    const/4 v3, 0x6

    .line 35
    const/4 v4, 0x0

    .line 36
    invoke-static {v0, v1, v2, v4, v3}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    throw v4
.end method

.method public final decodeLong()J
    .locals 2

    .line 1
    iget-object v0, p0, Lva/d0;->c:Lva/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lva/a;->h()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final decodeNotNullMark()Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lva/d0;->h:Lva/p;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    iget-boolean v1, v1, Lva/p;->b:Z

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v1, v0

    .line 10
    :goto_0
    if-nez v1, :cond_1

    .line 11
    .line 12
    iget-object v1, p0, Lva/d0;->c:Lva/a;

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    invoke-virtual {v1, v2}, Lva/a;->x(Z)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    return v2

    .line 22
    :cond_1
    return v0
.end method

.method public final decodeNull()Ljava/lang/Void;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final decodeSerializableElement(Lra/p;ILpa/a;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "deserializer"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lva/d0;->b:Lva/j0;

    .line 12
    .line 13
    sget-object v1, Lva/j0;->n:Lva/j0;

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    and-int/lit8 v0, p2, 0x1

    .line 19
    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    move v0, v2

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    :goto_0
    const/4 v1, -0x2

    .line 26
    iget-object v3, p0, Lva/d0;->c:Lva/a;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    iget-object v4, v3, Lva/a;->b:Lva/u;

    .line 31
    .line 32
    iget-object v5, v4, Lva/u;->b:[I

    .line 33
    .line 34
    iget v6, v4, Lva/u;->c:I

    .line 35
    .line 36
    aget v5, v5, v6

    .line 37
    .line 38
    if-ne v5, v1, :cond_1

    .line 39
    .line 40
    iget-object v4, v4, Lva/u;->a:[Ljava/lang/Object;

    .line 41
    .line 42
    sget-object v5, Lva/t;->a:Lva/t;

    .line 43
    .line 44
    aput-object v5, v4, v6

    .line 45
    .line 46
    :cond_1
    invoke-super {p0, p1, p2, p3, p4}, Lsa/a;->decodeSerializableElement(Lra/p;ILpa/a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    iget-object p2, v3, Lva/a;->b:Lva/u;

    .line 53
    .line 54
    iget-object p3, p2, Lva/u;->b:[I

    .line 55
    .line 56
    iget p4, p2, Lva/u;->c:I

    .line 57
    .line 58
    aget p3, p3, p4

    .line 59
    .line 60
    if-eq p3, v1, :cond_2

    .line 61
    .line 62
    add-int/2addr p4, v2

    .line 63
    iput p4, p2, Lva/u;->c:I

    .line 64
    .line 65
    iget-object p3, p2, Lva/u;->a:[Ljava/lang/Object;

    .line 66
    .line 67
    array-length v0, p3

    .line 68
    if-ne p4, v0, :cond_2

    .line 69
    .line 70
    mul-int/lit8 p4, p4, 0x2

    .line 71
    .line 72
    invoke-static {p3, p4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p3

    .line 76
    const-string v0, "copyOf(...)"

    .line 77
    .line 78
    invoke-static {p3, v0}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    iput-object p3, p2, Lva/u;->a:[Ljava/lang/Object;

    .line 82
    .line 83
    iget-object p3, p2, Lva/u;->b:[I

    .line 84
    .line 85
    invoke-static {p3, p4}, Ljava/util/Arrays;->copyOf([II)[I

    .line 86
    .line 87
    .line 88
    move-result-object p3

    .line 89
    invoke-static {p3, v0}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    iput-object p3, p2, Lva/u;->b:[I

    .line 93
    .line 94
    :cond_2
    iget-object p3, p2, Lva/u;->a:[Ljava/lang/Object;

    .line 95
    .line 96
    iget p4, p2, Lva/u;->c:I

    .line 97
    .line 98
    aput-object p1, p3, p4

    .line 99
    .line 100
    iget-object p2, p2, Lva/u;->b:[I

    .line 101
    .line 102
    aput v1, p2, p4

    .line 103
    .line 104
    :cond_3
    return-object p1
.end method

.method public final decodeSerializableValue(Lpa/a;)Ljava/lang/Object;
    .locals 10

    .line 1
    iget-object v0, p0, Lva/d0;->a:Lua/b;

    .line 2
    .line 3
    iget-object v1, p0, Lva/d0;->c:Lva/a;

    .line 4
    .line 5
    const-string v2, "Expected "

    .line 6
    .line 7
    const-string v3, "deserializer"

    .line 8
    .line 9
    invoke-static {p1, v3}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    :try_start_0
    instance-of v4, p1, Lta/b;

    .line 14
    .line 15
    if-eqz v4, :cond_8

    .line 16
    .line 17
    iget-object v4, v0, Lua/b;->a:Lua/g;

    .line 18
    .line 19
    iget-boolean v4, v4, Lua/g;->i:Z

    .line 20
    .line 21
    if-eqz v4, :cond_0

    .line 22
    .line 23
    goto/16 :goto_3

    .line 24
    .line 25
    :cond_0
    move-object v4, p1

    .line 26
    check-cast v4, Lta/b;

    .line 27
    .line 28
    invoke-interface {v4}, Lpa/i;->getDescriptor()Lra/p;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    invoke-static {v4, v0}, Lpa/e;->o(Lra/p;Lua/b;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    iget-object v5, p0, Lva/d0;->g:Lua/g;

    .line 37
    .line 38
    iget-boolean v5, v5, Lua/g;->c:Z

    .line 39
    .line 40
    invoke-virtual {v1, v4, v5}, Lva/a;->r(Ljava/lang/String;Z)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    const/4 v6, 0x0

    .line 45
    if-nez v5, :cond_6

    .line 46
    .line 47
    instance-of v4, p1, Lta/b;

    .line 48
    .line 49
    if-eqz v4, :cond_5

    .line 50
    .line 51
    iget-object v4, v0, Lua/b;->a:Lua/g;

    .line 52
    .line 53
    iget-boolean v4, v4, Lua/g;->i:Z

    .line 54
    .line 55
    if-eqz v4, :cond_1

    .line 56
    .line 57
    goto/16 :goto_1

    .line 58
    .line 59
    :cond_1
    move-object v4, p1

    .line 60
    check-cast v4, Lta/b;

    .line 61
    .line 62
    invoke-interface {v4}, Lpa/i;->getDescriptor()Lra/p;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-static {v4, v0}, Lpa/e;->o(Lra/p;Lua/b;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-virtual {p0}, Lva/d0;->a()Lua/i;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    move-object v7, p1

    .line 75
    check-cast v7, Lta/b;

    .line 76
    .line 77
    invoke-interface {v7}, Lpa/i;->getDescriptor()Lra/p;

    .line 78
    .line 79
    .line 80
    move-result-object v7

    .line 81
    invoke-interface {v7}, Lra/p;->h()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v7

    .line 85
    instance-of v8, v5, Lua/t;

    .line 86
    .line 87
    const/4 v9, -0x1

    .line 88
    if-eqz v8, :cond_4

    .line 89
    .line 90
    check-cast v5, Lua/t;

    .line 91
    .line 92
    invoke-virtual {v5, v4}, Lua/t;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    check-cast v2, Lua/i;

    .line 97
    .line 98
    if-eqz v2, :cond_3

    .line 99
    .line 100
    invoke-static {v2}, Lua/j;->b(Lua/i;)Lua/w;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    instance-of v7, v2, Lua/r;

    .line 105
    .line 106
    if-eqz v7, :cond_2

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_2
    invoke-virtual {v2}, Lua/w;->a()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v6
    :try_end_0
    .catch Lpa/c; {:try_start_0 .. :try_end_0} :catch_0

    .line 113
    goto :goto_0

    .line 114
    :catch_0
    move-exception p1

    .line 115
    goto/16 :goto_4

    .line 116
    .line 117
    :cond_3
    :goto_0
    :try_start_1
    check-cast p1, Lta/b;

    .line 118
    .line 119
    invoke-static {p1, p0, v6}, Lpa/e;->x(Lta/b;Lsa/c;Ljava/lang/String;)Lpa/a;

    .line 120
    .line 121
    .line 122
    move-result-object p1
    :try_end_1
    .catch Lpa/h; {:try_start_1 .. :try_end_1} :catch_1

    .line 123
    :try_start_2
    invoke-static {v0, v4, v5, p1}, Lp9/a;->F(Lua/b;Ljava/lang/String;Lua/t;Lpa/a;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    return-object p1

    .line 128
    :catch_1
    move-exception p1

    .line 129
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    invoke-static {p1}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v5}, Lua/t;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-static {p1, v0, v9}, Lp9/a;->e(Ljava/lang/String;Ljava/lang/CharSequence;I)Lva/n;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    throw p1

    .line 145
    :cond_4
    new-instance p1, Ljava/lang/StringBuilder;

    .line 146
    .line 147
    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    const-class v0, Lua/t;

    .line 151
    .line 152
    invoke-static {v0}, Lkotlin/jvm/internal/m0;->a(Ljava/lang/Class;)Lkotlin/jvm/internal/j;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-virtual {v0}, Lkotlin/jvm/internal/j;->c()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    const-string v0, ", but had "

    .line 164
    .line 165
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-static {v0}, Lkotlin/jvm/internal/m0;->a(Ljava/lang/Class;)Lkotlin/jvm/internal/j;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-virtual {v0}, Lkotlin/jvm/internal/j;->c()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    const-string v0, " as the serialized body of "

    .line 184
    .line 185
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    const-string v0, " at element: "

    .line 192
    .line 193
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    iget-object v0, v1, Lva/a;->b:Lva/u;

    .line 197
    .line 198
    invoke-virtual {v0}, Lva/u;->a()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    invoke-static {p1, v0, v9}, Lp9/a;->e(Ljava/lang/String;Ljava/lang/CharSequence;I)Lva/n;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    throw p1

    .line 218
    :cond_5
    :goto_1
    invoke-interface {p1, p0}, Lpa/a;->deserialize(Lsa/e;)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object p1
    :try_end_2
    .catch Lpa/c; {:try_start_2 .. :try_end_2} :catch_0

    .line 222
    return-object p1

    .line 223
    :cond_6
    :try_start_3
    check-cast p1, Lta/b;

    .line 224
    .line 225
    invoke-static {p1, p0, v5}, Lpa/e;->x(Lta/b;Lsa/c;Ljava/lang/String;)Lpa/a;

    .line 226
    .line 227
    .line 228
    move-result-object p1
    :try_end_3
    .catch Lpa/h; {:try_start_3 .. :try_end_3} :catch_2

    .line 229
    :try_start_4
    new-instance v0, Lva/d0$a;

    .line 230
    .line 231
    invoke-direct {v0, v4}, Lva/d0$a;-><init>(Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    iput-object v0, p0, Lva/d0;->f:Lva/d0$a;

    .line 235
    .line 236
    invoke-interface {p1, p0}, Lpa/a;->deserialize(Lsa/e;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    return-object p1

    .line 241
    :catch_2
    move-exception p1

    .line 242
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    invoke-static {v0}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 247
    .line 248
    .line 249
    const/4 v2, 0x6

    .line 250
    const/16 v4, 0xa

    .line 251
    .line 252
    const/4 v5, 0x0

    .line 253
    invoke-static {v0, v4, v5, v2}, Lba/a0;->z(Ljava/lang/CharSequence;CII)I

    .line 254
    .line 255
    .line 256
    move-result v2

    .line 257
    const/4 v7, -0x1

    .line 258
    if-ne v2, v7, :cond_7

    .line 259
    .line 260
    goto :goto_2

    .line 261
    :cond_7
    invoke-virtual {v0, v5, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    const-string v2, "substring(...)"

    .line 266
    .line 267
    invoke-static {v0, v2}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    :goto_2
    const-string v2, "."

    .line 271
    .line 272
    invoke-static {v0, v2}, Lba/a0;->I(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    invoke-static {p1}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 281
    .line 282
    .line 283
    const-string v2, ""

    .line 284
    .line 285
    invoke-static {v4, p1, v2}, Lba/a0;->Q(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object p1

    .line 289
    const/4 v2, 0x2

    .line 290
    invoke-static {v1, v0, v3, p1, v2}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 291
    .line 292
    .line 293
    throw v6

    .line 294
    :cond_8
    :goto_3
    invoke-interface {p1, p0}, Lpa/a;->deserialize(Lsa/e;)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object p1
    :try_end_4
    .catch Lpa/c; {:try_start_4 .. :try_end_4} :catch_0

    .line 298
    return-object p1

    .line 299
    :goto_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    invoke-static {v0}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 304
    .line 305
    .line 306
    const-string v2, "at path"

    .line 307
    .line 308
    invoke-static {v0, v2, v3}, Lba/a0;->t(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 309
    .line 310
    .line 311
    move-result v0

    .line 312
    if-eqz v0, :cond_9

    .line 313
    .line 314
    throw p1

    .line 315
    :cond_9
    new-instance v0, Lpa/c;

    .line 316
    .line 317
    new-instance v2, Ljava/lang/StringBuilder;

    .line 318
    .line 319
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 320
    .line 321
    .line 322
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v3

    .line 326
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 327
    .line 328
    .line 329
    const-string v3, " at path: "

    .line 330
    .line 331
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 332
    .line 333
    .line 334
    iget-object v1, v1, Lva/a;->b:Lva/u;

    .line 335
    .line 336
    invoke-virtual {v1}, Lva/u;->a()Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v1

    .line 340
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 341
    .line 342
    .line 343
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v1

    .line 347
    iget-object v2, p1, Lpa/c;->j:Ljava/util/List;

    .line 348
    .line 349
    invoke-direct {v0, v2, v1, p1}, Lpa/c;-><init>(Ljava/util/List;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 350
    .line 351
    .line 352
    throw v0
.end method

.method public final decodeShort()S
    .locals 6

    .line 1
    iget-object v0, p0, Lva/d0;->c:Lva/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lva/a;->h()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    long-to-int v3, v1

    .line 8
    int-to-short v3, v3

    .line 9
    int-to-long v4, v3

    .line 10
    cmp-long v4, v1, v4

    .line 11
    .line 12
    if-nez v4, :cond_0

    .line 13
    .line 14
    return v3

    .line 15
    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v4, "Failed to parse short for input \'"

    .line 18
    .line 19
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const/16 v1, 0x27

    .line 26
    .line 27
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const/4 v2, 0x0

    .line 35
    const/4 v3, 0x6

    .line 36
    const/4 v4, 0x0

    .line 37
    invoke-static {v0, v1, v2, v4, v3}, Lva/a;->n(Lva/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 38
    .line 39
    .line 40
    throw v4
.end method

.method public final decodeString()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lva/d0;->g:Lua/g;

    .line 2
    .line 3
    iget-boolean v0, v0, Lua/g;->c:Z

    .line 4
    .line 5
    iget-object v1, p0, Lva/d0;->c:Lva/a;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Lva/a;->k()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    invoke-virtual {v1}, Lva/a;->i()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public final endStructure(Lra/p;)V
    .locals 5

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lva/d0;->a:Lua/b;

    .line 7
    .line 8
    iget-object v1, v0, Lua/b;->a:Lua/g;

    .line 9
    .line 10
    iget-boolean v1, v1, Lua/g;->b:Z

    .line 11
    .line 12
    const/4 v2, -0x1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-interface {p1}, Lra/p;->d()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    :cond_0
    invoke-virtual {p0, p1}, Lva/d0;->decodeElementIndex(Lra/p;)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-ne v1, v2, :cond_0

    .line 26
    .line 27
    :cond_1
    iget-object p1, p0, Lva/d0;->c:Lva/a;

    .line 28
    .line 29
    invoke-virtual {p1}, Lva/a;->w()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_3

    .line 34
    .line 35
    iget-object v0, v0, Lua/b;->a:Lua/g;

    .line 36
    .line 37
    iget-boolean v0, v0, Lua/g;->n:Z

    .line 38
    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    const-string v0, ""

    .line 43
    .line 44
    invoke-static {p1, v0}, Lp9/a;->x(Lva/a;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const/4 p1, 0x0

    .line 48
    throw p1

    .line 49
    :cond_3
    :goto_0
    iget-object v0, p0, Lva/d0;->b:Lva/j0;

    .line 50
    .line 51
    iget-char v0, v0, Lva/j0;->k:C

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Lva/a;->g(C)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p1, Lva/a;->b:Lva/u;

    .line 57
    .line 58
    iget v0, p1, Lva/u;->c:I

    .line 59
    .line 60
    iget-object v1, p1, Lva/u;->b:[I

    .line 61
    .line 62
    aget v3, v1, v0

    .line 63
    .line 64
    const/4 v4, -0x2

    .line 65
    if-ne v3, v4, :cond_4

    .line 66
    .line 67
    aput v2, v1, v0

    .line 68
    .line 69
    add-int/2addr v0, v2

    .line 70
    iput v0, p1, Lva/u;->c:I

    .line 71
    .line 72
    :cond_4
    iget v0, p1, Lva/u;->c:I

    .line 73
    .line 74
    if-eq v0, v2, :cond_5

    .line 75
    .line 76
    add-int/2addr v0, v2

    .line 77
    iput v0, p1, Lva/u;->c:I

    .line 78
    .line 79
    :cond_5
    return-void
.end method

.method public final getSerializersModule()Lwa/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lva/d0;->d:Lwa/d;

    .line 2
    .line 3
    return-object v0
.end method
