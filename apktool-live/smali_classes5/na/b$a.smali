.class public final Lna/b$a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lea/i;
.implements Lea/l2;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lna/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final j:Lea/k;

.field public final k:Ljava/lang/Object;

.field public final synthetic l:Lna/b;


# direct methods
.method public constructor <init>(Lna/b;Lea/k;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lea/k;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lna/b$a;->l:Lna/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lna/b$a;->j:Lea/k;

    .line 7
    .line 8
    iput-object p3, p0, Lna/b$a;->k:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final b(Lja/v;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lna/b$a;->j:Lea/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lea/k;->b(Lja/v;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final g(Ljava/lang/Throwable;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lna/b$a;->j:Lea/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lea/k;->g(Ljava/lang/Throwable;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final getContext()Li9/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lna/b$a;->j:Lea/k;

    .line 2
    .line 3
    iget-object v0, v0, Lea/k;->n:Li9/j;

    .line 4
    .line 5
    return-object v0
.end method

.method public final isActive()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lna/b$a;->j:Lea/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Lea/k;->isActive()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final m(Lea/y;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lna/b$a;->j:Lea/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lea/k;->m(Lea/y;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final o(Ljava/lang/Object;Ls9/c;)V
    .locals 1

    .line 1
    check-cast p1, Ld9/r0;

    .line 2
    .line 3
    iget-object v0, p0, Lna/b$a;->j:Lea/k;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lea/k;->o(Ljava/lang/Object;Ls9/c;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final p(Ljava/lang/Object;Ls9/f;)Lja/x;
    .locals 2

    .line 1
    check-cast p1, Ld9/r0;

    .line 2
    .line 3
    new-instance p2, Lga/b;

    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    iget-object v1, p0, Lna/b$a;->l:Lna/b;

    .line 7
    .line 8
    invoke-direct {p2, v0, v1, p0}, Lga/b;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lna/b$a;->j:Lea/k;

    .line 12
    .line 13
    invoke-virtual {v0, p1, p2}, Lea/k;->p(Ljava/lang/Object;Ls9/f;)Lja/x;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    sget-object p2, Lna/b;->h:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 20
    .line 21
    iget-object v0, p0, Lna/b$a;->k:Ljava/lang/Object;

    .line 22
    .line 23
    invoke-virtual {p2, v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-object p1
.end method

.method public final q(Ls9/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lna/b$a;->j:Lea/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lea/k;->q(Ls9/c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lna/b$a;->j:Lea/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lea/k;->resumeWith(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final s(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lna/b$a;->j:Lea/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lea/k;->s(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
