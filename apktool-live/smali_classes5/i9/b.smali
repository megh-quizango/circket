.class public abstract Li9/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Li9/i;


# instance fields
.field public final j:Ls9/c;

.field public final k:Li9/i;


# direct methods
.method public constructor <init>(Li9/i;Ls9/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li9/i;",
            "Ls9/c;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "baseKey"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "safeCast"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Li9/b;->j:Ls9/c;

    .line 15
    .line 16
    instance-of p2, p1, Li9/b;

    .line 17
    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    check-cast p1, Li9/b;

    .line 21
    .line 22
    iget-object p1, p1, Li9/b;->k:Li9/i;

    .line 23
    .line 24
    :cond_0
    iput-object p1, p0, Li9/b;->k:Li9/i;

    .line 25
    .line 26
    return-void
.end method
