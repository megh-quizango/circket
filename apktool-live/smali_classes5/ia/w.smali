.class public final Lia/w;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Li9/e;
.implements Lk9/d;


# instance fields
.field public final j:Li9/e;

.field public final k:Li9/j;


# direct methods
.method public constructor <init>(Li9/e;Li9/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li9/e<",
            "Ljava/lang/Object;",
            ">;",
            "Li9/j;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lia/w;->j:Li9/e;

    .line 5
    .line 6
    iput-object p2, p0, Lia/w;->k:Li9/j;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final getCallerFrame()Lk9/d;
    .locals 2

    .line 1
    iget-object v0, p0, Lia/w;->j:Li9/e;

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

.method public final getContext()Li9/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lia/w;->k:Li9/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lia/w;->j:Li9/e;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Li9/e;->resumeWith(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
