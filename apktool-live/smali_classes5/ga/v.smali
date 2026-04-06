.class public final Lga/v;
.super Lga/i;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lga/w;


# direct methods
.method public constructor <init>(Li9/j;Lga/h;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li9/j;",
            "Lga/h;",
            ")V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Lga/i;-><init>(Li9/j;Lga/h;ZZ)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a0(Ljava/lang/Throwable;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lga/i;->m:Lga/h;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lga/z;->n(Ljava/lang/Throwable;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    iget-object p2, p0, Lea/a;->l:Li9/j;

    .line 12
    .line 13
    invoke-static {p2, p1}, Lea/f0;->F(Li9/j;Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final b0(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Ld9/r0;

    .line 2
    .line 3
    iget-object p1, p0, Lga/i;->m:Lga/h;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-interface {p1, v0}, Lga/z;->n(Ljava/lang/Throwable;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method
