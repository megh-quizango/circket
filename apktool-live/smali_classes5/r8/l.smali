.class public final Lr8/l;
.super Lg8/l;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final j:Lg8/l;

.field public final k:Lk8/n;

.field public final l:Z


# direct methods
.method public constructor <init>(Lg8/l;Lk8/n;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/l<",
            "Ljava/lang/Object;",
            ">;",
            "Lk8/n;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lg8/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr8/l;->j:Lg8/l;

    .line 5
    .line 6
    iput-object p2, p0, Lr8/l;->k:Lk8/n;

    .line 7
    .line 8
    iput-boolean p3, p0, Lr8/l;->l:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lr8/l;->j:Lg8/l;

    .line 2
    .line 3
    iget-object v1, p0, Lr8/l;->k:Lk8/n;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lp9/a;->N(Ljava/lang/Object;Lk8/n;Lg8/r;)Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    new-instance v2, Lr8/k;

    .line 12
    .line 13
    iget-boolean v3, p0, Lr8/l;->l:Z

    .line 14
    .line 15
    invoke-direct {v2, p1, v1, v3}, Lr8/k;-><init>(Lg8/r;Lk8/n;Z)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v2}, Lg8/l;->subscribe(Lg8/r;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method
