.class public final synthetic Landroidx/activity/compose/d;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/c;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Z

.field public final synthetic l:Landroidx/activity/compose/internal/BackHandlerCompat;


# direct methods
.method public synthetic constructor <init>(Landroidx/activity/compose/internal/BackHandlerCompat;ZI)V
    .locals 0

    .line 1
    iput p3, p0, Landroidx/activity/compose/d;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/activity/compose/d;->l:Landroidx/activity/compose/internal/BackHandlerCompat;

    .line 4
    .line 5
    iput-boolean p2, p0, Landroidx/activity/compose/d;->k:Z

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Landroidx/activity/compose/d;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/activity/compose/d;->l:Landroidx/activity/compose/internal/BackHandlerCompat;

    .line 7
    .line 8
    check-cast v0, Landroidx/activity/compose/ComposePredictiveBackHandler;

    .line 9
    .line 10
    iget-boolean v1, p0, Landroidx/activity/compose/d;->k:Z

    .line 11
    .line 12
    check-cast p1, Landroidx/lifecycle/compose/LifecycleStartStopEffectScope;

    .line 13
    .line 14
    invoke-static {v0, v1, p1}, Landroidx/activity/compose/PredictiveBackHandlerKt;->a(Landroidx/activity/compose/ComposePredictiveBackHandler;ZLandroidx/lifecycle/compose/LifecycleStartStopEffectScope;)Landroidx/lifecycle/compose/LifecycleStopOrDisposeEffectResult;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1

    .line 19
    :pswitch_0
    iget-object v0, p0, Landroidx/activity/compose/d;->l:Landroidx/activity/compose/internal/BackHandlerCompat;

    .line 20
    .line 21
    check-cast v0, Landroidx/activity/compose/ComposeBackHandler;

    .line 22
    .line 23
    iget-boolean v1, p0, Landroidx/activity/compose/d;->k:Z

    .line 24
    .line 25
    check-cast p1, Landroidx/lifecycle/compose/LifecycleStartStopEffectScope;

    .line 26
    .line 27
    invoke-static {v0, v1, p1}, Landroidx/activity/compose/BackHandlerKt;->b(Landroidx/activity/compose/ComposeBackHandler;ZLandroidx/lifecycle/compose/LifecycleStartStopEffectScope;)Landroidx/lifecycle/compose/LifecycleStopOrDisposeEffectResult;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
