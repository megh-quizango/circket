.class public final Lp3/p0;
.super Lp3/l0;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-direct {p0, v0}, Lp3/l0;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lp3/m0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lp3/l0;->c(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final g()Lp3/k2;
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lp3/l0;->c:Z

    .line 3
    .line 4
    iget-object v0, p0, Lp3/l0;->a:[Ljava/lang/Object;

    .line 5
    .line 6
    iget v1, p0, Lp3/l0;->b:I

    .line 7
    .line 8
    invoke-static {v1, v0}, Lp3/s0;->h(I[Ljava/lang/Object;)Lp3/k2;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method
