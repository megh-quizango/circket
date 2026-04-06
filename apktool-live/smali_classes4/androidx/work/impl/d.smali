.class public final synthetic Landroidx/work/impl/d;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:Landroidx/work/impl/WorkManagerImpl;

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:Landroidx/work/impl/OperationImpl;

.field public final synthetic m:Ls9/a;

.field public final synthetic n:Landroidx/work/WorkRequest;


# direct methods
.method public synthetic constructor <init>(Landroidx/work/impl/WorkManagerImpl;Ljava/lang/String;Landroidx/work/impl/OperationImpl;Ls9/a;Landroidx/work/WorkRequest;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/work/impl/d;->j:Landroidx/work/impl/WorkManagerImpl;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/work/impl/d;->k:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/work/impl/d;->l:Landroidx/work/impl/OperationImpl;

    .line 9
    .line 10
    iput-object p4, p0, Landroidx/work/impl/d;->m:Ls9/a;

    .line 11
    .line 12
    iput-object p5, p0, Landroidx/work/impl/d;->n:Landroidx/work/WorkRequest;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/work/impl/d;->m:Ls9/a;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/work/impl/d;->n:Landroidx/work/WorkRequest;

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/work/impl/d;->j:Landroidx/work/impl/WorkManagerImpl;

    .line 6
    .line 7
    iget-object v3, p0, Landroidx/work/impl/d;->k:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Landroidx/work/impl/d;->l:Landroidx/work/impl/OperationImpl;

    .line 10
    .line 11
    invoke-static {v2, v3, v4, v0, v1}, Landroidx/work/impl/WorkerUpdater;->a(Landroidx/work/impl/WorkManagerImpl;Ljava/lang/String;Landroidx/work/impl/OperationImpl;Ls9/a;Landroidx/work/WorkRequest;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
