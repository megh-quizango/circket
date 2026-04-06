.class public final Lia/n;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Li9/j;


# instance fields
.field public final synthetic j:Li9/j;

.field public final k:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(Ljava/lang/Throwable;Li9/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lia/n;->j:Li9/j;

    .line 5
    .line 6
    iput-object p1, p0, Lia/n;->k:Ljava/lang/Throwable;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final fold(Ljava/lang/Object;Ls9/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lia/n;->j:Li9/j;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Li9/j;->fold(Ljava/lang/Object;Ls9/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final get(Li9/i;)Li9/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lia/n;->j:Li9/j;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Li9/j;->get(Li9/i;)Li9/h;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final minusKey(Li9/i;)Li9/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lia/n;->j:Li9/j;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Li9/j;->minusKey(Li9/i;)Li9/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final plus(Li9/j;)Li9/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lia/n;->j:Li9/j;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Li9/j;->plus(Li9/j;)Li9/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
