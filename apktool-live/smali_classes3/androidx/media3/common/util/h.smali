.class public final synthetic Landroidx/media3/common/util/h;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Z

.field public final synthetic l:Z

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Runnable;ZZI)V
    .locals 0

    .line 1
    iput p5, p0, Landroidx/media3/common/util/h;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/media3/common/util/h;->m:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Landroidx/media3/common/util/h;->n:Ljava/lang/Runnable;

    .line 6
    .line 7
    iput-boolean p3, p0, Landroidx/media3/common/util/h;->k:Z

    .line 8
    .line 9
    iput-boolean p4, p0, Landroidx/media3/common/util/h;->l:Z

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, Landroidx/media3/common/util/h;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/media3/common/util/h;->m:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroidx/media3/common/util/WifiLockManager;

    .line 9
    .line 10
    iget-object v1, p0, Landroidx/media3/common/util/h;->n:Ljava/lang/Runnable;

    .line 11
    .line 12
    check-cast v1, Landroidx/media3/common/util/c;

    .line 13
    .line 14
    iget-boolean v2, p0, Landroidx/media3/common/util/h;->k:Z

    .line 15
    .line 16
    iget-boolean v3, p0, Landroidx/media3/common/util/h;->l:Z

    .line 17
    .line 18
    invoke-static {v0, v1, v2, v3}, Landroidx/media3/common/util/WifiLockManager;->c(Landroidx/media3/common/util/WifiLockManager;Landroidx/media3/common/util/c;ZZ)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    iget-object v0, p0, Landroidx/media3/common/util/h;->m:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Landroidx/media3/common/util/WakeLockManager;

    .line 25
    .line 26
    iget-object v1, p0, Landroidx/media3/common/util/h;->n:Ljava/lang/Runnable;

    .line 27
    .line 28
    check-cast v1, Landroidx/media3/common/util/c;

    .line 29
    .line 30
    iget-boolean v2, p0, Landroidx/media3/common/util/h;->k:Z

    .line 31
    .line 32
    iget-boolean v3, p0, Landroidx/media3/common/util/h;->l:Z

    .line 33
    .line 34
    invoke-static {v0, v1, v2, v3}, Landroidx/media3/common/util/WakeLockManager;->a(Landroidx/media3/common/util/WakeLockManager;Landroidx/media3/common/util/c;ZZ)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
