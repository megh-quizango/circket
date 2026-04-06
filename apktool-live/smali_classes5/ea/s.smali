.class public final Lea/s;
.super Lea/n1;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lea/r;


# direct methods
.method public constructor <init>(Lea/i1;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lea/n1;-><init>(Z)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lea/n1;->J(Lea/i1;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a0(Li9/e;)Ljava/lang/Object;
    .locals 2

    .line 1
    :cond_0
    sget-object v0, Lea/n1;->j:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, v0, Lea/d1;

    .line 8
    .line 9
    if-nez v1, :cond_2

    .line 10
    .line 11
    instance-of p1, v0, Lea/v;

    .line 12
    .line 13
    if-nez p1, :cond_1

    .line 14
    .line 15
    invoke-static {v0}, Lea/p1;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    check-cast v0, Lea/v;

    .line 21
    .line 22
    iget-object p1, v0, Lea/v;->a:Ljava/lang/Throwable;

    .line 23
    .line 24
    throw p1

    .line 25
    :cond_2
    invoke-virtual {p0, v0}, Lea/n1;->W(Ljava/lang/Object;)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-ltz v0, :cond_0

    .line 30
    .line 31
    new-instance v0, Lea/n1$a;

    .line 32
    .line 33
    invoke-static {p1}, Lj9/f;->b(Li9/e;)Li9/e;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-direct {v0, p1, p0}, Lea/n1$a;-><init>(Li9/e;Lea/n1;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Lea/k;->u()V

    .line 41
    .line 42
    .line 43
    new-instance p1, Lea/x1;

    .line 44
    .line 45
    invoke-direct {p1, v0}, Lea/x1;-><init>(Lea/k;)V

    .line 46
    .line 47
    .line 48
    const/4 v1, 0x1

    .line 49
    invoke-static {p0, v1, p1}, Lea/f0;->G(Lea/i1;ZLea/m1;)Lea/r0;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    new-instance v1, Lea/s0;

    .line 54
    .line 55
    invoke-direct {v1, p1}, Lea/s0;-><init>(Lea/r0;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Lea/k;->w(Lea/v1;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Lea/k;->t()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    sget-object v0, Lj9/a;->j:Lj9/a;

    .line 66
    .line 67
    :goto_0
    sget-object v0, Lj9/a;->j:Lj9/a;

    .line 68
    .line 69
    return-object p1
.end method
