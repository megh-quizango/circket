.class public final Lha/a0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lha/j;


# instance fields
.field public final synthetic j:Lha/j;

.field public final synthetic k:Ls9/e;


# direct methods
.method public constructor <init>(Lha/j;Ls9/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lha/a0;->j:Lha/j;

    .line 2
    .line 3
    iput-object p2, p0, Lha/a0;->k:Ls9/e;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final collect(Lha/k;Li9/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, Lkotlin/jvm/internal/h0;

    .line 2
    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/h0;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lha/h;

    .line 7
    .line 8
    iget-object v2, p0, Lha/a0;->k:Ls9/e;

    .line 9
    .line 10
    invoke-direct {v1, v0, p1, v2}, Lha/h;-><init>(Lkotlin/jvm/internal/h0;Lha/k;Ls9/e;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lha/a0;->j:Lha/j;

    .line 14
    .line 15
    invoke-interface {p1, v1, p2}, Lha/j;->collect(Lha/k;Li9/e;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    sget-object p2, Lj9/a;->j:Lj9/a;

    .line 20
    .line 21
    if-ne p1, p2, :cond_0

    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_0
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 25
    .line 26
    return-object p1
.end method
