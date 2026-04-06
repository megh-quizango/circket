.class public final Lr8/e;
.super Lg8/l;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final j:Lg8/l;

.field public final k:Lk8/n;

.field public final l:Lx8/f;

.field public final m:I


# direct methods
.method public constructor <init>(Lg8/l;Lk8/n;Lx8/f;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/l<",
            "Ljava/lang/Object;",
            ">;",
            "Lk8/n;",
            "Lx8/f;",
            "I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lg8/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr8/e;->j:Lg8/l;

    .line 5
    .line 6
    iput-object p2, p0, Lr8/e;->k:Lk8/n;

    .line 7
    .line 8
    iput-object p3, p0, Lr8/e;->l:Lx8/f;

    .line 9
    .line 10
    iput p4, p0, Lr8/e;->m:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lr8/e;->j:Lg8/l;

    .line 2
    .line 3
    iget-object v5, p0, Lr8/e;->k:Lk8/n;

    .line 4
    .line 5
    invoke-static {v0, v5, p1}, Lp9/a;->N(Ljava/lang/Object;Lk8/n;Lg8/r;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    new-instance v1, Lr8/d;

    .line 12
    .line 13
    iget-object v6, p0, Lr8/e;->l:Lx8/f;

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    iget v2, p0, Lr8/e;->m:I

    .line 17
    .line 18
    move-object v4, p1

    .line 19
    invoke-direct/range {v1 .. v6}, Lr8/d;-><init>(IILg8/r;Lk8/n;Lx8/f;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lg8/l;->subscribe(Lg8/r;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method
