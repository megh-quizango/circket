.class public final Lha/w0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lha/l1;
.implements Lha/j;
.implements Lia/o;


# instance fields
.field public final synthetic j:Lha/l1;


# direct methods
.method public constructor <init>(Lha/l1;Lea/i1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lha/l1;",
            "Lea/i1;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lha/w0;->j:Lha/l1;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b(Li9/j;ILga/a;)Lha/j;
    .locals 1

    .line 1
    sget-object v0, Lha/o1;->a:Lja/x;

    .line 2
    .line 3
    if-ltz p2, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    if-ge p2, v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, -0x2

    .line 10
    if-ne p2, v0, :cond_1

    .line 11
    .line 12
    :goto_0
    sget-object v0, Lga/a;->k:Lga/a;

    .line 13
    .line 14
    if-ne p3, v0, :cond_1

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    sget-object v0, Lha/a1;->a:Lja/x;

    .line 18
    .line 19
    if-eqz p2, :cond_2

    .line 20
    .line 21
    const/4 v0, -0x3

    .line 22
    if-ne p2, v0, :cond_3

    .line 23
    .line 24
    :cond_2
    sget-object v0, Lga/a;->j:Lga/a;

    .line 25
    .line 26
    if-ne p3, v0, :cond_3

    .line 27
    .line 28
    :goto_1
    return-object p0

    .line 29
    :cond_3
    new-instance v0, Lia/h;

    .line 30
    .line 31
    invoke-direct {v0, p0, p1, p2, p3}, Lia/h;-><init>(Lha/j;Li9/j;ILga/a;)V

    .line 32
    .line 33
    .line 34
    return-object v0
.end method

.method public final collect(Lha/k;Li9/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lha/w0;->j:Lha/l1;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lha/j;->collect(Lha/k;Li9/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lha/w0;->j:Lha/l1;

    .line 2
    .line 3
    invoke-interface {v0}, Lha/l1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
