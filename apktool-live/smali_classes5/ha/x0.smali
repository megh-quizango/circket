.class public final Lha/x0;
.super Lha/b;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final j:Ls9/e;


# direct methods
.method public constructor <init>(Ls9/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/e;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lha/b;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lha/x0;->j:Ls9/e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final d(Lia/s;Lha/a;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lha/x0;->j:Ls9/e;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Ls9/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget-object p2, Lj9/a;->j:Lj9/a;

    .line 8
    .line 9
    if-ne p1, p2, :cond_0

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 13
    .line 14
    return-object p1
.end method
