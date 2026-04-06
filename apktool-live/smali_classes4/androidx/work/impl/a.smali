.class public final synthetic Landroidx/work/impl/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:Landroidx/work/impl/Processor;

.field public final synthetic k:Landroidx/work/impl/model/WorkGenerationalId;

.field public final synthetic l:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/work/impl/Processor;Landroidx/work/impl/model/WorkGenerationalId;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/work/impl/a;->j:Landroidx/work/impl/Processor;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/work/impl/a;->k:Landroidx/work/impl/model/WorkGenerationalId;

    .line 7
    .line 8
    iput-boolean p3, p0, Landroidx/work/impl/a;->l:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/work/impl/a;->k:Landroidx/work/impl/model/WorkGenerationalId;

    .line 2
    .line 3
    iget-boolean v1, p0, Landroidx/work/impl/a;->l:Z

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/work/impl/a;->j:Landroidx/work/impl/Processor;

    .line 6
    .line 7
    invoke-static {v2, v0, v1}, Landroidx/work/impl/Processor;->a(Landroidx/work/impl/Processor;Landroidx/work/impl/model/WorkGenerationalId;Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
