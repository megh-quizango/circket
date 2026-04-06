.class public final Lu1/p;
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
            "Lw1/a;",
            ">;",
            "Ljavax/inject/Provider<",
            "Lw1/a;",
            ">;",
            "Ljavax/inject/Provider<",
            "Lu1/a;",
            ">;",
            "Ljavax/inject/Provider<",
            "Lu1/r;",
            ">;",
            "Ljavax/inject/Provider<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lu1/p;->j:Ljavax/inject/Provider;

    .line 5
    .line 6
    iput-object p2, p0, Lu1/p;->k:Ljavax/inject/Provider;

    .line 7
    .line 8
    iput-object p3, p0, Lu1/p;->l:Ljavax/inject/Provider;

    .line 9
    .line 10
    iput-object p4, p0, Lu1/p;->m:Ljavax/inject/Provider;

    .line 11
    .line 12
    iput-object p5, p0, Lu1/p;->n:Ljavax/inject/Provider;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, Lu1/p;->j:Ljavax/inject/Provider;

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
    check-cast v2, Lw1/a;

    .line 9
    .line 10
    iget-object v0, p0, Lu1/p;->k:Ljavax/inject/Provider;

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
    check-cast v3, Lw1/a;

    .line 18
    .line 19
    iget-object v0, p0, Lu1/p;->l:Ljavax/inject/Provider;

    .line 20
    .line 21
    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lu1/p;->m:Ljavax/inject/Provider;

    .line 26
    .line 27
    invoke-interface {v1}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    move-object v4, v1

    .line 32
    new-instance v1, Lu1/o;

    .line 33
    .line 34
    check-cast v0, Lu1/a;

    .line 35
    .line 36
    move-object v5, v4

    .line 37
    check-cast v5, Lu1/r;

    .line 38
    .line 39
    iget-object v6, p0, Lu1/p;->n:Ljavax/inject/Provider;

    .line 40
    .line 41
    move-object v4, v0

    .line 42
    invoke-direct/range {v1 .. v6}, Lu1/o;-><init>(Lw1/a;Lw1/a;Lu1/a;Lu1/r;Ljavax/inject/Provider;)V

    .line 43
    .line 44
    .line 45
    return-object v1
.end method
