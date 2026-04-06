.class public final Lea/o1;
.super Lk9/i;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# instance fields
.field public j:Lja/j;

.field public k:Lea/p;

.field public l:I

.field public synthetic m:Ljava/lang/Object;

.field public final synthetic n:Lea/n1;


# direct methods
.method public constructor <init>(Li9/e;Lea/n1;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lea/o1;->n:Lea/n1;

    .line 2
    .line 3
    const/4 p2, 0x2

    .line 4
    invoke-direct {p0, p2, p1}, Lk9/i;-><init>(ILi9/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Li9/e;)Li9/e;
    .locals 2

    .line 1
    new-instance v0, Lea/o1;

    .line 2
    .line 3
    iget-object v1, p0, Lea/o1;->n:Lea/n1;

    .line 4
    .line 5
    invoke-direct {v0, p2, v1}, Lea/o1;-><init>(Li9/e;Lea/n1;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lea/o1;->m:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Laa/j;

    .line 2
    .line 3
    check-cast p2, Li9/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lea/o1;->create(Ljava/lang/Object;Li9/e;)Li9/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lea/o1;

    .line 10
    .line 11
    sget-object p2, Ld9/r0;->a:Ld9/r0;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lea/o1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lj9/a;->j:Lj9/a;

    .line 2
    .line 3
    iget v1, p0, Lea/o1;->l:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lea/o1;->k:Lea/p;

    .line 14
    .line 15
    iget-object v3, p0, Lea/o1;->j:Lja/j;

    .line 16
    .line 17
    iget-object v4, p0, Lea/o1;->m:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v4, Laa/j;

    .line 20
    .line 21
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lea/o1;->m:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Laa/j;

    .line 43
    .line 44
    iget-object v1, p0, Lea/o1;->n:Lea/n1;

    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    sget-object v4, Lea/n1;->j:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 50
    .line 51
    invoke-virtual {v4, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    instance-of v4, v1, Lea/p;

    .line 56
    .line 57
    if-eqz v4, :cond_3

    .line 58
    .line 59
    check-cast v1, Lea/p;

    .line 60
    .line 61
    iget-object v1, v1, Lea/p;->n:Lea/q;

    .line 62
    .line 63
    iput v3, p0, Lea/o1;->l:I

    .line 64
    .line 65
    invoke-virtual {p1, p0, v1}, Laa/j;->a(Li9/e;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    return-object v0

    .line 69
    :cond_3
    instance-of v3, v1, Lea/d1;

    .line 70
    .line 71
    if-eqz v3, :cond_5

    .line 72
    .line 73
    check-cast v1, Lea/d1;

    .line 74
    .line 75
    invoke-interface {v1}, Lea/d1;->b()Lea/s1;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    if-eqz v1, :cond_5

    .line 80
    .line 81
    sget-object v3, Lja/l;->j:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 82
    .line 83
    invoke-virtual {v3, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    const-string v4, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"

    .line 88
    .line 89
    invoke-static {v3, v4}, Lkotlin/jvm/internal/s;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    check-cast v3, Lja/l;

    .line 93
    .line 94
    move-object v4, v3

    .line 95
    move-object v3, v1

    .line 96
    move-object v1, v4

    .line 97
    move-object v4, p1

    .line 98
    :goto_0
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    if-nez p1, :cond_5

    .line 103
    .line 104
    instance-of p1, v1, Lea/p;

    .line 105
    .line 106
    if-eqz p1, :cond_4

    .line 107
    .line 108
    check-cast v1, Lea/p;

    .line 109
    .line 110
    iget-object p1, v1, Lea/p;->n:Lea/q;

    .line 111
    .line 112
    iput-object v4, p0, Lea/o1;->m:Ljava/lang/Object;

    .line 113
    .line 114
    iput-object v3, p0, Lea/o1;->j:Lja/j;

    .line 115
    .line 116
    iput-object v1, p0, Lea/o1;->k:Lea/p;

    .line 117
    .line 118
    iput v2, p0, Lea/o1;->l:I

    .line 119
    .line 120
    invoke-virtual {v4, p0, p1}, Laa/j;->a(Li9/e;Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    sget-object p1, Lj9/a;->j:Lj9/a;

    .line 124
    .line 125
    return-object v0

    .line 126
    :cond_4
    :goto_1
    invoke-virtual {v1}, Lja/l;->f()Lja/l;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    goto :goto_0

    .line 131
    :cond_5
    :goto_2
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 132
    .line 133
    return-object p1
.end method
