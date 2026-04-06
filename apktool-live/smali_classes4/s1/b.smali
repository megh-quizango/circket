.class public final Ls1/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljavax/inject/Provider;


# instance fields
.field public final j:Ljavax/inject/Provider;

.field public final k:Ljavax/inject/Provider;

.field public final l:Ljavax/inject/Provider;

.field public final m:Ljavax/inject/Provider;

.field public final n:Ljavax/inject/Provider;


# direct methods
.method public constructor <init>(Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/inject/Provider<",
            "Ljava/util/concurrent/Executor;",
            ">;",
            "Ljavax/inject/Provider<",
            "Lo1/e;",
            ">;",
            "Ljavax/inject/Provider<",
            "Lt1/n;",
            ">;",
            "Ljavax/inject/Provider<",
            "Lu1/d;",
            ">;",
            "Ljavax/inject/Provider<",
            "Lv1/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls1/b;->j:Ljavax/inject/Provider;

    .line 5
    .line 6
    iput-object p2, p0, Ls1/b;->k:Ljavax/inject/Provider;

    .line 7
    .line 8
    iput-object p3, p0, Ls1/b;->l:Ljavax/inject/Provider;

    .line 9
    .line 10
    iput-object p4, p0, Ls1/b;->m:Ljavax/inject/Provider;

    .line 11
    .line 12
    iput-object p5, p0, Ls1/b;->n:Ljavax/inject/Provider;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, Ls1/b;->j:Ljavax/inject/Provider;

    .line 2
    .line 3
    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v2, v0

    .line 8
    check-cast v2, Ljava/util/concurrent/Executor;

    .line 9
    .line 10
    iget-object v0, p0, Ls1/b;->k:Ljavax/inject/Provider;

    .line 11
    .line 12
    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    move-object v3, v0

    .line 17
    check-cast v3, Lo1/e;

    .line 18
    .line 19
    iget-object v0, p0, Ls1/b;->l:Ljavax/inject/Provider;

    .line 20
    .line 21
    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    move-object v4, v0

    .line 26
    check-cast v4, Lt1/n;

    .line 27
    .line 28
    iget-object v0, p0, Ls1/b;->m:Ljavax/inject/Provider;

    .line 29
    .line 30
    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    move-object v5, v0

    .line 35
    check-cast v5, Lu1/d;

    .line 36
    .line 37
    iget-object v0, p0, Ls1/b;->n:Ljavax/inject/Provider;

    .line 38
    .line 39
    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    move-object v6, v0

    .line 44
    check-cast v6, Lv1/c;

    .line 45
    .line 46
    new-instance v1, Ls1/a;

    .line 47
    .line 48
    invoke-direct/range {v1 .. v6}, Ls1/a;-><init>(Ljava/util/concurrent/Executor;Lo1/e;Lt1/n;Lu1/d;Lv1/c;)V

    .line 49
    .line 50
    .line 51
    return-object v1
.end method
