.class public final Lia/y;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lha/k;


# instance fields
.field public final j:Li9/j;

.field public final k:Ljava/lang/Object;

.field public final l:Lia/e;


# direct methods
.method public constructor <init>(Lha/k;Li9/j;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lha/k;",
            "Li9/j;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lia/y;->j:Li9/j;

    .line 5
    .line 6
    invoke-static {p2}, Lja/z;->b(Li9/j;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    iput-object p2, p0, Lia/y;->k:Ljava/lang/Object;

    .line 11
    .line 12
    new-instance p2, Lia/e;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    const/4 v1, 0x2

    .line 16
    invoke-direct {p2, p1, v0, v1}, Lia/e;-><init>(Ljava/lang/Object;Li9/e;I)V

    .line 17
    .line 18
    .line 19
    iput-object p2, p0, Lia/y;->l:Lia/e;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Li9/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lia/y;->k:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lia/y;->l:Lia/e;

    .line 4
    .line 5
    iget-object v2, p0, Lia/y;->j:Li9/j;

    .line 6
    .line 7
    invoke-static {v2, p1, v0, v1, p2}, Lia/c;->b(Li9/j;Ljava/lang/Object;Ljava/lang/Object;Ls9/e;Li9/e;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    sget-object p2, Lj9/a;->j:Lj9/a;

    .line 12
    .line 13
    if-ne p1, p2, :cond_0

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 17
    .line 18
    return-object p1
.end method
