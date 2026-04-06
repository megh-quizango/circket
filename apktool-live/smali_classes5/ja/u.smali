.class public Lja/u;
.super Lea/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lk9/d;


# instance fields
.field public final m:Li9/e;


# direct methods
.method public constructor <init>(Li9/j;Li9/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li9/j;",
            "Li9/e<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0, v0}, Lea/a;-><init>(Li9/j;ZZ)V

    .line 3
    .line 4
    .line 5
    iput-object p2, p0, Lja/u;->m:Li9/e;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final M()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final getCallerFrame()Lk9/d;
    .locals 2

    .line 1
    iget-object v0, p0, Lja/u;->m:Li9/e;

    .line 2
    .line 3
    instance-of v1, v0, Lk9/d;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lk9/d;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method

.method public t(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lja/u;->m:Li9/e;

    .line 2
    .line 3
    invoke-static {v0}, Lj9/f;->b(Li9/e;)Li9/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p1}, Lcom/bumptech/glide/d;->g0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {v0, p1}, Lja/g;->a(Li9/e;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public u(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lja/u;->m:Li9/e;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/bumptech/glide/d;->g0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Li9/e;->resumeWith(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
