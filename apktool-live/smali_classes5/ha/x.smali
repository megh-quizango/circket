.class public final Lha/x;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lha/j;


# instance fields
.field public final synthetic j:Lha/j;

.field public final synthetic k:I


# direct methods
.method public constructor <init>(Lha/j;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lha/x;->j:Lha/j;

    .line 2
    .line 3
    iput p2, p0, Lha/x;->k:I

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
    new-instance v0, Lkotlin/jvm/internal/j0;

    .line 2
    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/j0;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lha/z;

    .line 7
    .line 8
    iget v2, p0, Lha/x;->k:I

    .line 9
    .line 10
    invoke-direct {v1, v0, v2, p1}, Lha/z;-><init>(Lkotlin/jvm/internal/j0;ILha/k;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lha/x;->j:Lha/j;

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
