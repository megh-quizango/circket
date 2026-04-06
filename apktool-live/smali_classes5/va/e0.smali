.class public final Lva/e0;
.super Lsa/b;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lua/m;


# instance fields
.field public final a:Lva/g;

.field public final b:Lua/b;

.field public final c:Lva/j0;

.field public final d:[Lua/m;

.field public final e:Lwa/d;

.field public final f:Lua/g;

.field public g:Z

.field public h:Ljava/lang/String;

.field public i:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lva/g;Lua/b;Lva/j0;[Lua/m;)V
    .locals 1

    const-string v0, "composer"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "json"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "mode"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Lsa/b;-><init>()V

    .line 2
    iput-object p1, p0, Lva/e0;->a:Lva/g;

    .line 3
    iput-object p2, p0, Lva/e0;->b:Lua/b;

    .line 4
    iput-object p3, p0, Lva/e0;->c:Lva/j0;

    .line 5
    iput-object p4, p0, Lva/e0;->d:[Lua/m;

    .line 6
    iget-object p1, p2, Lua/b;->b:Lwa/d;

    .line 7
    iput-object p1, p0, Lva/e0;->e:Lwa/d;

    .line 8
    iget-object p1, p2, Lua/b;->a:Lua/g;

    .line 9
    iput-object p1, p0, Lva/e0;->f:Lua/g;

    .line 10
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    if-eqz p4, :cond_1

    .line 11
    aget-object p2, p4, p1

    if-nez p2, :cond_0

    if-eq p2, p0, :cond_1

    .line 12
    :cond_0
    aput-object p0, p4, p1

    :cond_1
    return-void
.end method

.method public constructor <init>(Lva/l;Lua/b;Lva/j0;[Lua/m;)V
    .locals 1

    const-string v0, "output"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "json"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "mode"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "modeReuseCache"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    iget-object v0, p2, Lua/b;->a:Lua/g;

    .line 14
    iget-boolean v0, v0, Lua/g;->e:Z

    if-eqz v0, :cond_0

    .line 15
    new-instance v0, Lva/j;

    invoke-direct {v0, p1, p2}, Lva/j;-><init>(Lva/l;Lua/b;)V

    goto :goto_0

    :cond_0
    new-instance v0, Lva/g;

    invoke-direct {v0, p1}, Lva/g;-><init>(Lva/l;)V

    .line 16
    :goto_0
    invoke-direct {p0, v0, p2, p3, p4}, Lva/e0;-><init>(Lva/g;Lua/b;Lva/j0;[Lua/m;)V

    return-void
.end method


# virtual methods
.method public final beginStructure(Lra/p;)Lsa/d;
    .locals 5

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lva/e0;->b:Lua/b;

    .line 7
    .line 8
    invoke-static {p1, v0}, Lpa/e;->N(Lra/p;Lua/b;)Lva/j0;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget-char v2, v1, Lva/j0;->j:C

    .line 13
    .line 14
    iget-object v3, p0, Lva/e0;->a:Lva/g;

    .line 15
    .line 16
    invoke-virtual {v3, v2}, Lva/g;->e(C)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v3}, Lva/g;->a()V

    .line 20
    .line 21
    .line 22
    iget-object v2, p0, Lva/e0;->h:Ljava/lang/String;

    .line 23
    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    iget-object v4, p0, Lva/e0;->i:Ljava/lang/String;

    .line 27
    .line 28
    if-nez v4, :cond_0

    .line 29
    .line 30
    invoke-interface {p1}, Lra/p;->h()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    :cond_0
    invoke-virtual {v3}, Lva/g;->b()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v2}, Lva/e0;->encodeString(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const/16 p1, 0x3a

    .line 41
    .line 42
    invoke-virtual {v3, p1}, Lva/g;->e(C)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v3}, Lva/g;->k()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v4}, Lva/e0;->encodeString(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const/4 p1, 0x0

    .line 52
    iput-object p1, p0, Lva/e0;->h:Ljava/lang/String;

    .line 53
    .line 54
    iput-object p1, p0, Lva/e0;->i:Ljava/lang/String;

    .line 55
    .line 56
    :cond_1
    iget-object p1, p0, Lva/e0;->c:Lva/j0;

    .line 57
    .line 58
    if-ne p1, v1, :cond_2

    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_2
    iget-object p1, p0, Lva/e0;->d:[Lua/m;

    .line 62
    .line 63
    if-eqz p1, :cond_3

    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    aget-object v2, p1, v2

    .line 70
    .line 71
    if-eqz v2, :cond_3

    .line 72
    .line 73
    return-object v2

    .line 74
    :cond_3
    new-instance v2, Lva/e0;

    .line 75
    .line 76
    invoke-direct {v2, v3, v0, v1, p1}, Lva/e0;-><init>(Lva/g;Lua/b;Lva/j0;[Lua/m;)V

    .line 77
    .line 78
    .line 79
    return-object v2
.end method

.method public final encodeBoolean(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lva/e0;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lva/e0;->encodeString(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Lva/e0;->a:Lva/g;

    .line 14
    .line 15
    iget-object v0, v0, Lva/g;->a:Lva/l;

    .line 16
    .line 17
    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast v0, Lva/w;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lva/w;->c(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final encodeByte(B)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lva/e0;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lva/e0;->encodeString(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Lva/e0;->a:Lva/g;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lva/g;->d(B)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final encodeChar(C)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lva/e0;->encodeString(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final encodeDouble(D)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lva/e0;->g:Z

    .line 2
    .line 3
    iget-object v1, p0, Lva/e0;->a:Lva/g;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v0}, Lva/e0;->encodeString(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, v1, Lva/g;->a:Lva/l;

    .line 16
    .line 17
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v0, Lva/w;

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Lva/w;->c(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    iget-object v0, p0, Lva/e0;->f:Lua/g;

    .line 27
    .line 28
    iget-boolean v0, v0, Lua/g;->k:Z

    .line 29
    .line 30
    if-nez v0, :cond_2

    .line 31
    .line 32
    invoke-static {p1, p2}, Ljava/lang/Double;->isInfinite(D)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    invoke-static {p1, p2}, Ljava/lang/Double;->isNaN(D)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_1

    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iget-object p2, v1, Lva/g;->a:Lva/l;

    .line 50
    .line 51
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-static {p2, p1}, Lp9/a;->b(Ljava/lang/String;Ljava/lang/Number;)Lva/q;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    throw p1

    .line 60
    :cond_2
    return-void
.end method

.method public final encodeElement(Lra/p;I)Z
    .locals 7

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lva/e0;->c:Lva/j0;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/16 v1, 0x2c

    .line 13
    .line 14
    iget-object v2, p0, Lva/e0;->a:Lva/g;

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    if-eq v0, v3, :cond_7

    .line 18
    .line 19
    const/16 v4, 0x3a

    .line 20
    .line 21
    const/4 v5, 0x0

    .line 22
    const/4 v6, 0x2

    .line 23
    if-eq v0, v6, :cond_4

    .line 24
    .line 25
    const/4 v6, 0x3

    .line 26
    if-eq v0, v6, :cond_1

    .line 27
    .line 28
    iget-boolean v0, v2, Lva/g;->b:Z

    .line 29
    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    invoke-virtual {v2, v1}, Lva/g;->e(C)V

    .line 33
    .line 34
    .line 35
    :cond_0
    invoke-virtual {v2}, Lva/g;->b()V

    .line 36
    .line 37
    .line 38
    sget-object v0, Lva/s;->a:Lva/k$a;

    .line 39
    .line 40
    const-string v0, "json"

    .line 41
    .line 42
    iget-object v1, p0, Lva/e0;->b:Lua/b;

    .line 43
    .line 44
    invoke-static {v1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-static {p1, v1}, Lva/s;->d(Lra/p;Lua/b;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {p1, p2}, Lra/p;->e(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p0, p1}, Lva/e0;->encodeString(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2, v4}, Lva/g;->e(C)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2}, Lva/g;->k()V

    .line 61
    .line 62
    .line 63
    return v3

    .line 64
    :cond_1
    if-nez p2, :cond_2

    .line 65
    .line 66
    iput-boolean v3, p0, Lva/e0;->g:Z

    .line 67
    .line 68
    :cond_2
    if-ne p2, v3, :cond_3

    .line 69
    .line 70
    invoke-virtual {v2, v1}, Lva/g;->e(C)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2}, Lva/g;->k()V

    .line 74
    .line 75
    .line 76
    iput-boolean v5, p0, Lva/e0;->g:Z

    .line 77
    .line 78
    :cond_3
    return v3

    .line 79
    :cond_4
    iget-boolean p1, v2, Lva/g;->b:Z

    .line 80
    .line 81
    if-nez p1, :cond_6

    .line 82
    .line 83
    rem-int/2addr p2, v6

    .line 84
    if-nez p2, :cond_5

    .line 85
    .line 86
    invoke-virtual {v2, v1}, Lva/g;->e(C)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v2}, Lva/g;->b()V

    .line 90
    .line 91
    .line 92
    move v5, v3

    .line 93
    goto :goto_0

    .line 94
    :cond_5
    invoke-virtual {v2, v4}, Lva/g;->e(C)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v2}, Lva/g;->k()V

    .line 98
    .line 99
    .line 100
    :goto_0
    iput-boolean v5, p0, Lva/e0;->g:Z

    .line 101
    .line 102
    return v3

    .line 103
    :cond_6
    iput-boolean v3, p0, Lva/e0;->g:Z

    .line 104
    .line 105
    invoke-virtual {v2}, Lva/g;->b()V

    .line 106
    .line 107
    .line 108
    return v3

    .line 109
    :cond_7
    iget-boolean p1, v2, Lva/g;->b:Z

    .line 110
    .line 111
    if-nez p1, :cond_8

    .line 112
    .line 113
    invoke-virtual {v2, v1}, Lva/g;->e(C)V

    .line 114
    .line 115
    .line 116
    :cond_8
    invoke-virtual {v2}, Lva/g;->b()V

    .line 117
    .line 118
    .line 119
    return v3
.end method

.method public final encodeFloat(F)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lva/e0;->g:Z

    .line 2
    .line 3
    iget-object v1, p0, Lva/e0;->a:Lva/g;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v0}, Lva/e0;->encodeString(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, v1, Lva/g;->a:Lva/l;

    .line 16
    .line 17
    invoke-static {p1}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v0, Lva/w;

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Lva/w;->c(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    iget-object v0, p0, Lva/e0;->f:Lua/g;

    .line 27
    .line 28
    iget-boolean v0, v0, Lua/g;->k:Z

    .line 29
    .line 30
    if-nez v0, :cond_2

    .line 31
    .line 32
    invoke-static {p1}, Ljava/lang/Float;->isInfinite(F)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_1

    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iget-object v0, v1, Lva/g;->a:Lva/l;

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {v0, p1}, Lp9/a;->b(Ljava/lang/String;Ljava/lang/Number;)Lva/q;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    throw p1

    .line 60
    :cond_2
    return-void
.end method

.method public final encodeInline(Lra/p;)Lsa/f;
    .locals 5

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
    const/4 v1, 0x0

    .line 11
    iget-object v2, p0, Lva/e0;->c:Lva/j0;

    .line 12
    .line 13
    iget-object v3, p0, Lva/e0;->b:Lua/b;

    .line 14
    .line 15
    iget-object v4, p0, Lva/e0;->a:Lva/g;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    instance-of p1, v4, Lva/i;

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object p1, v4, Lva/g;->a:Lva/l;

    .line 25
    .line 26
    iget-boolean v0, p0, Lva/e0;->g:Z

    .line 27
    .line 28
    new-instance v4, Lva/i;

    .line 29
    .line 30
    invoke-direct {v4, p1, v0}, Lva/i;-><init>(Lva/l;Z)V

    .line 31
    .line 32
    .line 33
    :goto_0
    new-instance p1, Lva/e0;

    .line 34
    .line 35
    invoke-direct {p1, v4, v3, v2, v1}, Lva/e0;-><init>(Lva/g;Lua/b;Lva/j0;[Lua/m;)V

    .line 36
    .line 37
    .line 38
    return-object p1

    .line 39
    :cond_1
    invoke-interface {p1}, Lra/p;->isInline()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    sget-object v0, Lua/j;->a:Lta/a0;

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    instance-of p1, v4, Lva/h;

    .line 54
    .line 55
    if-eqz p1, :cond_2

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    iget-object p1, v4, Lva/g;->a:Lva/l;

    .line 59
    .line 60
    iget-boolean v0, p0, Lva/e0;->g:Z

    .line 61
    .line 62
    new-instance v4, Lva/h;

    .line 63
    .line 64
    invoke-direct {v4, p1, v0}, Lva/h;-><init>(Lva/l;Z)V

    .line 65
    .line 66
    .line 67
    :goto_1
    new-instance p1, Lva/e0;

    .line 68
    .line 69
    invoke-direct {p1, v4, v3, v2, v1}, Lva/e0;-><init>(Lva/g;Lua/b;Lva/j0;[Lua/m;)V

    .line 70
    .line 71
    .line 72
    return-object p1

    .line 73
    :cond_3
    iget-object v0, p0, Lva/e0;->h:Ljava/lang/String;

    .line 74
    .line 75
    if-eqz v0, :cond_4

    .line 76
    .line 77
    invoke-interface {p1}, Lra/p;->h()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iput-object p1, p0, Lva/e0;->i:Ljava/lang/String;

    .line 82
    .line 83
    return-object p0

    .line 84
    :cond_4
    invoke-super {p0, p1}, Lsa/b;->encodeInline(Lra/p;)Lsa/f;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    return-object p1
.end method

.method public final encodeInt(I)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lva/e0;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lva/e0;->encodeString(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Lva/e0;->a:Lva/g;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lva/g;->f(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final encodeLong(J)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lva/e0;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lva/e0;->encodeString(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Lva/e0;->a:Lva/g;

    .line 14
    .line 15
    invoke-virtual {v0, p1, p2}, Lva/g;->g(J)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final encodeNull()V
    .locals 2

    .line 1
    iget-object v0, p0, Lva/e0;->a:Lva/g;

    .line 2
    .line 3
    const-string v1, "null"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lva/g;->h(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final encodeNullableSerializableElement(Lra/p;ILpa/i;Ljava/lang/Object;)V
    .locals 1

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "serializer"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    if-nez p4, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lva/e0;->f:Lua/g;

    .line 14
    .line 15
    iget-boolean v0, v0, Lua/g;->f:Z

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-void

    .line 21
    :cond_1
    :goto_0
    invoke-super {p0, p1, p2, p3, p4}, Lsa/b;->encodeNullableSerializableElement(Lra/p;ILpa/i;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final encodeSerializableValue(Lpa/i;Ljava/lang/Object;)V
    .locals 5

    .line 1
    const-string v0, "serializer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lva/e0;->b:Lua/b;

    .line 7
    .line 8
    iget-object v1, v0, Lua/b;->a:Lua/g;

    .line 9
    .line 10
    iget-boolean v2, v1, Lua/g;->i:Z

    .line 11
    .line 12
    iget-object v1, v1, Lua/g;->p:Lua/a;

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-interface {p1, p0, p2}, Lpa/i;->serialize(Lsa/f;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    instance-of v2, p1, Lta/b;

    .line 21
    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    sget-object v3, Lua/a;->j:Lua/a;

    .line 25
    .line 26
    if-eq v1, v3, :cond_5

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_5

    .line 34
    .line 35
    const/4 v3, 0x1

    .line 36
    if-eq v1, v3, :cond_3

    .line 37
    .line 38
    const/4 v0, 0x2

    .line 39
    if-ne v1, v0, :cond_2

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    new-instance p1, Ld9/o;

    .line 43
    .line 44
    invoke-direct {p1}, Ld9/o;-><init>()V

    .line 45
    .line 46
    .line 47
    throw p1

    .line 48
    :cond_3
    invoke-interface {p1}, Lpa/i;->getDescriptor()Lra/p;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-interface {v1}, Lra/p;->getKind()Lra/u;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    sget-object v3, Lra/v;->a:Lra/v;

    .line 57
    .line 58
    invoke-static {v1, v3}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-nez v3, :cond_4

    .line 63
    .line 64
    sget-object v3, Lra/y;->a:Lra/y;

    .line 65
    .line 66
    invoke-static {v1, v3}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_5

    .line 71
    .line 72
    :cond_4
    :goto_0
    invoke-interface {p1}, Lpa/i;->getDescriptor()Lra/p;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-static {v1, v0}, Lpa/e;->o(Lra/p;Lua/b;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    goto :goto_2

    .line 81
    :cond_5
    :goto_1
    const/4 v0, 0x0

    .line 82
    :goto_2
    if-eqz v2, :cond_d

    .line 83
    .line 84
    move-object v1, p1

    .line 85
    check-cast v1, Lta/b;

    .line 86
    .line 87
    if-eqz p2, :cond_c

    .line 88
    .line 89
    invoke-static {v1, p0, p2}, Lpa/e;->y(Lta/b;Lsa/b;Ljava/lang/Object;)Lpa/i;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    if-eqz v0, :cond_8

    .line 94
    .line 95
    instance-of v2, p1, Lpa/g;

    .line 96
    .line 97
    if-nez v2, :cond_6

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_6
    invoke-interface {v1}, Lpa/i;->getDescriptor()Lra/p;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    const-string v3, "<this>"

    .line 105
    .line 106
    invoke-static {v2, v3}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-static {v2}, Lta/u0;->b(Lra/p;)Ljava/util/Set;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-interface {v2, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-nez v2, :cond_7

    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_7
    check-cast p1, Lpa/g;

    .line 121
    .line 122
    invoke-virtual {p1}, Lpa/g;->getDescriptor()Lra/p;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-interface {p1}, Lra/p;->h()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-interface {v1}, Lpa/i;->getDescriptor()Lra/p;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    invoke-interface {p2}, Lra/p;->h()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 139
    .line 140
    const-string v2, "\' cannot be serialized as base class \'"

    .line 141
    .line 142
    const-string v3, "\' because it has property name that conflicts with JSON class discriminator \'"

    .line 143
    .line 144
    const-string v4, "Sealed class \'"

    .line 145
    .line 146
    invoke-static {v4, p2, v2, p1, v3}, Landroidx/compose/ui/graphics/vector/a;->p(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    const-string p2, "\'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism"

    .line 154
    .line 155
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    invoke-direct {v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    throw v1

    .line 170
    :cond_8
    :goto_3
    invoke-interface {v1}, Lpa/i;->getDescriptor()Lra/p;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    invoke-interface {p1}, Lra/p;->getKind()Lra/u;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    const-string v2, "kind"

    .line 179
    .line 180
    invoke-static {p1, v2}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    instance-of v2, p1, Lra/t;

    .line 184
    .line 185
    if-nez v2, :cond_b

    .line 186
    .line 187
    instance-of v2, p1, Lra/o;

    .line 188
    .line 189
    if-nez v2, :cond_a

    .line 190
    .line 191
    instance-of p1, p1, Lra/e;

    .line 192
    .line 193
    if-nez p1, :cond_9

    .line 194
    .line 195
    move-object p1, v1

    .line 196
    goto :goto_4

    .line 197
    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 198
    .line 199
    const-string p2, "Actual serializer for polymorphic cannot be polymorphic itself"

    .line 200
    .line 201
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    throw p1

    .line 205
    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 206
    .line 207
    const-string p2, "Primitives cannot be serialized polymorphically with \'type\' parameter. You can use \'JsonBuilder.useArrayPolymorphism\' instead"

    .line 208
    .line 209
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    throw p1

    .line 213
    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 214
    .line 215
    const-string p2, "Enums cannot be serialized polymorphically with \'type\' parameter. You can use \'JsonBuilder.useArrayPolymorphism\' instead"

    .line 216
    .line 217
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    throw p1

    .line 221
    :cond_c
    new-instance p1, Ljava/lang/StringBuilder;

    .line 222
    .line 223
    const-string p2, "Value for serializer "

    .line 224
    .line 225
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    invoke-interface {v1}, Lpa/i;->getDescriptor()Lra/p;

    .line 229
    .line 230
    .line 231
    move-result-object p2

    .line 232
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    const-string p2, " should always be non-null. Please report issue to the kotlinx.serialization tracker."

    .line 236
    .line 237
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 245
    .line 246
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    throw p2

    .line 254
    :cond_d
    :goto_4
    if-eqz v0, :cond_e

    .line 255
    .line 256
    invoke-interface {p1}, Lpa/i;->getDescriptor()Lra/p;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    invoke-interface {v1}, Lra/p;->h()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    iput-object v0, p0, Lva/e0;->h:Ljava/lang/String;

    .line 265
    .line 266
    iput-object v1, p0, Lva/e0;->i:Ljava/lang/String;

    .line 267
    .line 268
    :cond_e
    invoke-interface {p1, p0, p2}, Lpa/i;->serialize(Lsa/f;Ljava/lang/Object;)V

    .line 269
    .line 270
    .line 271
    return-void
.end method

.method public final encodeShort(S)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lva/e0;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lva/e0;->encodeString(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Lva/e0;->a:Lva/g;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lva/g;->i(S)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final encodeString(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lva/e0;->a:Lva/g;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lva/g;->j(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final endStructure(Lra/p;)V
    .locals 1

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lva/e0;->c:Lva/j0;

    .line 7
    .line 8
    iget-char v0, p1, Lva/j0;->k:C

    .line 9
    .line 10
    iget-object v0, p0, Lva/e0;->a:Lva/g;

    .line 11
    .line 12
    invoke-virtual {v0}, Lva/g;->l()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Lva/g;->c()V

    .line 16
    .line 17
    .line 18
    iget-char p1, p1, Lva/j0;->k:C

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lva/g;->e(C)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final getSerializersModule()Lwa/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lva/e0;->e:Lwa/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final shouldEncodeElementDefault(Lra/p;I)Z
    .locals 0

    .line 1
    const-string p2, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lva/e0;->f:Lua/g;

    .line 7
    .line 8
    iget-boolean p1, p1, Lua/g;->a:Z

    .line 9
    .line 10
    return p1
.end method
