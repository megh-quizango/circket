.class public final Lt1/m;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljavax/inject/Provider;


# instance fields
.field public final j:Ljavax/inject/Provider;

.field public final k:Ljavax/inject/Provider;

.field public final l:Ljavax/inject/Provider;

.field public final m:Ljavax/inject/Provider;


# direct methods
.method public constructor <init>(Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/inject/Provider<",
            "Ljava/util/concurrent/Executor;",
            ">;",
            "Ljavax/inject/Provider<",
            "Lu1/d;",
            ">;",
            "Ljavax/inject/Provider<",
            "Lt1/n;",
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
    iput-object p1, p0, Lt1/m;->j:Ljavax/inject/Provider;

    .line 5
    .line 6
    iput-object p2, p0, Lt1/m;->k:Ljavax/inject/Provider;

    .line 7
    .line 8
    iput-object p3, p0, Lt1/m;->l:Ljavax/inject/Provider;

    .line 9
    .line 10
    iput-object p4, p0, Lt1/m;->m:Ljavax/inject/Provider;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lt1/m;->j:Ljavax/inject/Provider;

    .line 2
    .line 3
    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/concurrent/Executor;

    .line 8
    .line 9
    iget-object v1, p0, Lt1/m;->k:Ljavax/inject/Provider;

    .line 10
    .line 11
    invoke-interface {v1}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Lu1/d;

    .line 16
    .line 17
    iget-object v2, p0, Lt1/m;->l:Ljavax/inject/Provider;

    .line 18
    .line 19
    invoke-interface {v2}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Lt1/n;

    .line 24
    .line 25
    iget-object v3, p0, Lt1/m;->m:Ljavax/inject/Provider;

    .line 26
    .line 27
    invoke-interface {v3}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Lv1/c;

    .line 32
    .line 33
    new-instance v4, Lt1/l;

    .line 34
    .line 35
    invoke-direct {v4, v0, v1, v2, v3}, Lt1/l;-><init>(Ljava/util/concurrent/Executor;Lu1/d;Lt1/n;Lv1/c;)V

    .line 36
    .line 37
    .line 38
    return-object v4
.end method
