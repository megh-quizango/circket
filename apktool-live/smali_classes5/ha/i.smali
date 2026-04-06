.class public final Lha/i;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lha/j;


# instance fields
.field public final j:Lha/j;

.field public final k:Ls9/c;

.field public final l:Ls9/e;


# direct methods
.method public constructor <init>(Lha/j;Ls9/c;Ls9/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lha/j;",
            "Ls9/c;",
            "Ls9/e;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lha/i;->j:Lha/j;

    .line 5
    .line 6
    iput-object p2, p0, Lha/i;->k:Ls9/c;

    .line 7
    .line 8
    iput-object p3, p0, Lha/i;->l:Ls9/e;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final collect(Lha/k;Li9/e;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Lkotlin/jvm/internal/l0;

    .line 2
    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/l0;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lia/r;->a:Lja/x;

    .line 7
    .line 8
    iput-object v1, v0, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 9
    .line 10
    new-instance v1, Lha/h;

    .line 11
    .line 12
    invoke-direct {v1, p0, v0, p1}, Lha/h;-><init>(Lha/i;Lkotlin/jvm/internal/l0;Lha/k;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lha/i;->j:Lha/j;

    .line 16
    .line 17
    invoke-interface {p1, v1, p2}, Lha/j;->collect(Lha/k;Li9/e;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    sget-object p2, Lj9/a;->j:Lj9/a;

    .line 22
    .line 23
    if-ne p1, p2, :cond_0

    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_0
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 27
    .line 28
    return-object p1
.end method
