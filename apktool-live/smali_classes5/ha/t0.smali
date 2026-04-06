.class public final Lha/t0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lha/j;


# instance fields
.field public final synthetic j:Lha/j;


# direct methods
.method public constructor <init>(Lha/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lha/t0;->j:Lha/j;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final collect(Lha/k;Li9/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lha/s0;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lha/s0;-><init>(Lha/k;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lha/t0;->j:Lha/j;

    .line 7
    .line 8
    invoke-interface {p1, v0, p2}, Lha/j;->collect(Lha/k;Li9/e;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    sget-object p2, Lj9/a;->j:Lj9/a;

    .line 13
    .line 14
    if-ne p1, p2, :cond_0

    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_0
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 18
    .line 19
    return-object p1
.end method
