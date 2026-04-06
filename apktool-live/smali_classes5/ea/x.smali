.class public abstract Lea/x;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public static final a(Li9/j;Li9/j;Z)Li9/j;
    .locals 3

    .line 1
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    .line 3
    new-instance v0, Landroidx/compose/ui/text/e;

    .line 4
    .line 5
    const/16 v1, 0x1a

    .line 6
    .line 7
    invoke-direct {v0, v1}, Landroidx/compose/ui/text/e;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p0, p2, v0}, Li9/j;->fold(Ljava/lang/Object;Ls9/e;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/lang/Boolean;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    new-instance v1, Landroidx/compose/ui/text/e;

    .line 21
    .line 22
    const/16 v2, 0x1a

    .line 23
    .line 24
    invoke-direct {v1, v2}, Landroidx/compose/ui/text/e;-><init>(I)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p1, p2, v1}, Li9/j;->fold(Ljava/lang/Object;Ls9/e;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    check-cast p2, Ljava/lang/Boolean;

    .line 32
    .line 33
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    if-nez p2, :cond_0

    .line 40
    .line 41
    invoke-interface {p0, p1}, Li9/j;->plus(Li9/j;)Li9/j;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :cond_0
    new-instance v0, Lkotlin/jvm/internal/l0;

    .line 47
    .line 48
    invoke-direct {v0}, Lkotlin/jvm/internal/l0;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object p1, v0, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 52
    .line 53
    new-instance p1, Landroidx/compose/ui/text/e;

    .line 54
    .line 55
    const/16 v1, 0x1b

    .line 56
    .line 57
    invoke-direct {p1, v1}, Landroidx/compose/ui/text/e;-><init>(I)V

    .line 58
    .line 59
    .line 60
    sget-object v1, Li9/k;->j:Li9/k;

    .line 61
    .line 62
    invoke-interface {p0, v1, p1}, Li9/j;->fold(Ljava/lang/Object;Ls9/e;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    check-cast p0, Li9/j;

    .line 67
    .line 68
    if-eqz p2, :cond_1

    .line 69
    .line 70
    iget-object p1, v0, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast p1, Li9/j;

    .line 73
    .line 74
    new-instance p2, Landroidx/compose/ui/text/e;

    .line 75
    .line 76
    const/16 v2, 0x1c

    .line 77
    .line 78
    invoke-direct {p2, v2}, Landroidx/compose/ui/text/e;-><init>(I)V

    .line 79
    .line 80
    .line 81
    invoke-interface {p1, v1, p2}, Li9/j;->fold(Ljava/lang/Object;Ls9/e;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    iput-object p1, v0, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 86
    .line 87
    :cond_1
    iget-object p1, v0, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast p1, Li9/j;

    .line 90
    .line 91
    invoke-interface {p0, p1}, Li9/j;->plus(Li9/j;)Li9/j;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0
.end method

.method public static final b(Lea/c0;Li9/j;)Li9/j;
    .locals 1

    .line 1
    invoke-interface {p0}, Lea/c0;->getCoroutineContext()Li9/j;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-static {p0, p1, v0}, Lea/x;->a(Li9/j;Li9/j;Z)Li9/j;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    sget-object p1, Lea/p0;->a:Lla/d;

    .line 11
    .line 12
    if-eq p0, p1, :cond_0

    .line 13
    .line 14
    sget-object v0, Li9/f;->j:Li9/f;

    .line 15
    .line 16
    invoke-interface {p0, v0}, Li9/j;->get(Li9/i;)Li9/h;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    invoke-interface {p0, p1}, Li9/j;->plus(Li9/j;)Li9/j;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    :cond_0
    return-object p0
.end method

.method public static final c(Li9/e;Li9/j;Ljava/lang/Object;)Lea/j2;
    .locals 2

    .line 1
    instance-of v0, p0, Lk9/d;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_1

    .line 7
    :cond_0
    sget-object v0, Lea/k2;->j:Lea/k2;

    .line 8
    .line 9
    invoke-interface {p1, v0}, Li9/j;->get(Li9/i;)Li9/h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_4

    .line 14
    .line 15
    check-cast p0, Lk9/d;

    .line 16
    .line 17
    :cond_1
    instance-of v0, p0, Lea/m0;

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    invoke-interface {p0}, Lk9/d;->getCallerFrame()Lk9/d;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-nez p0, :cond_3

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_3
    instance-of v0, p0, Lea/j2;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    move-object v1, p0

    .line 34
    check-cast v1, Lea/j2;

    .line 35
    .line 36
    :goto_0
    if-eqz v1, :cond_4

    .line 37
    .line 38
    invoke-virtual {v1, p1, p2}, Lea/j2;->e0(Li9/j;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_4
    :goto_1
    return-object v1
.end method
