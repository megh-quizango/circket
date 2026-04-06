.class public final Lja/r;
.super Lea/y;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lea/k0;


# instance fields
.field public final synthetic j:Lea/k0;

.field public final k:Lea/y;

.field public final l:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lea/y;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lea/y;-><init>()V

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, Lea/k0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, Lea/k0;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-nez v0, :cond_1

    .line 14
    .line 15
    sget-object v0, Lea/h0;->a:Lea/k0;

    .line 16
    .line 17
    :cond_1
    iput-object v0, p0, Lja/r;->j:Lea/k0;

    .line 18
    .line 19
    iput-object p1, p0, Lja/r;->k:Lea/y;

    .line 20
    .line 21
    iput-object p2, p0, Lja/r;->l:Ljava/lang/String;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final dispatch(Li9/j;Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lja/r;->k:Lea/y;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lea/y;->dispatch(Li9/j;Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final dispatchYield(Li9/j;Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lja/r;->k:Lea/y;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lea/y;->dispatchYield(Li9/j;Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final e(JLea/k;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lja/r;->j:Lea/k0;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3}, Lea/k0;->e(JLea/k;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final f(JLea/g2;Li9/j;)Lea/r0;
    .locals 1

    .line 1
    iget-object v0, p0, Lja/r;->j:Lea/k0;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Lea/k0;->f(JLea/g2;Li9/j;)Lea/r0;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final isDispatchNeeded(Li9/j;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lja/r;->k:Lea/y;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lea/y;->isDispatchNeeded(Li9/j;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lja/r;->l:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
