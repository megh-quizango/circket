.class public final synthetic Landroidx/activity/compose/i;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/c;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Landroidx/activity/compose/internal/BackHandlerDispatcherCompat;

.field public final synthetic l:Landroidx/activity/compose/ComposePredictiveBackHandler;


# direct methods
.method public synthetic constructor <init>(Landroidx/activity/compose/internal/BackHandlerDispatcherCompat;Landroidx/activity/compose/ComposePredictiveBackHandler;I)V
    .locals 0

    .line 1
    iput p3, p0, Landroidx/activity/compose/i;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/activity/compose/i;->k:Landroidx/activity/compose/internal/BackHandlerDispatcherCompat;

    .line 4
    .line 5
    iput-object p2, p0, Landroidx/activity/compose/i;->l:Landroidx/activity/compose/ComposePredictiveBackHandler;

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
    iget v0, p0, Landroidx/activity/compose/i;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/activity/compose/i;->l:Landroidx/activity/compose/ComposePredictiveBackHandler;

    .line 7
    .line 8
    check-cast p1, Landroidx/lifecycle/compose/LifecycleStartStopEffectScope;

    .line 9
    .line 10
    iget-object v1, p0, Landroidx/activity/compose/i;->k:Landroidx/activity/compose/internal/BackHandlerDispatcherCompat;

    .line 11
    .line 12
    invoke-static {v1, v0, p1}, Landroidx/activity/compose/PredictiveBackHandlerKt;->b(Landroidx/activity/compose/internal/BackHandlerDispatcherCompat;Landroidx/activity/compose/ComposePredictiveBackHandler;Landroidx/lifecycle/compose/LifecycleStartStopEffectScope;)Landroidx/lifecycle/compose/LifecycleStopOrDisposeEffectResult;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :pswitch_0
    iget-object v0, p0, Landroidx/activity/compose/i;->l:Landroidx/activity/compose/ComposePredictiveBackHandler;

    .line 18
    .line 19
    check-cast p1, Landroidx/compose/runtime/DisposableEffectScope;

    .line 20
    .line 21
    iget-object v1, p0, Landroidx/activity/compose/i;->k:Landroidx/activity/compose/internal/BackHandlerDispatcherCompat;

    .line 22
    .line 23
    invoke-static {v1, v0, p1}, Landroidx/activity/compose/PredictiveBackHandlerKt;->f(Landroidx/activity/compose/internal/BackHandlerDispatcherCompat;Landroidx/activity/compose/ComposePredictiveBackHandler;Landroidx/compose/runtime/DisposableEffectScope;)Landroidx/compose/runtime/DisposableEffectResult;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
