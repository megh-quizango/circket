.class public final synthetic Landroidx/activity/compose/e;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/c;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/activity/compose/e;->j:I

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/activity/compose/e;->k:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/activity/compose/e;->l:Ljava/lang/Object;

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
    iget v0, p0, Landroidx/activity/compose/e;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/activity/compose/e;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroidx/activity/FullyDrawnReporter;

    .line 9
    .line 10
    iget-object v1, p0, Landroidx/activity/compose/e;->l:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Ls9/a;

    .line 13
    .line 14
    check-cast p1, Landroidx/compose/runtime/DisposableEffectScope;

    .line 15
    .line 16
    invoke-static {v0, v1, p1}, Landroidx/activity/compose/ReportDrawnKt;->b(Landroidx/activity/FullyDrawnReporter;Ls9/a;Landroidx/compose/runtime/DisposableEffectScope;)Landroidx/compose/runtime/DisposableEffectResult;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1

    .line 21
    :pswitch_0
    iget-object v0, p0, Landroidx/activity/compose/e;->k:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Landroidx/activity/compose/internal/BackHandlerDispatcherCompat;

    .line 24
    .line 25
    iget-object v1, p0, Landroidx/activity/compose/e;->l:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v1, Landroidx/activity/compose/ComposeBackHandler;

    .line 28
    .line 29
    check-cast p1, Landroidx/lifecycle/compose/LifecycleStartStopEffectScope;

    .line 30
    .line 31
    invoke-static {v0, v1, p1}, Landroidx/activity/compose/BackHandlerKt;->e(Landroidx/activity/compose/internal/BackHandlerDispatcherCompat;Landroidx/activity/compose/ComposeBackHandler;Landroidx/lifecycle/compose/LifecycleStartStopEffectScope;)Landroidx/lifecycle/compose/LifecycleStopOrDisposeEffectResult;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1

    .line 36
    :pswitch_1
    iget-object v0, p0, Landroidx/activity/compose/e;->k:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, Landroidx/activity/compose/internal/BackHandlerDispatcherCompat;

    .line 39
    .line 40
    iget-object v1, p0, Landroidx/activity/compose/e;->l:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v1, Landroidx/activity/compose/ComposeBackHandler;

    .line 43
    .line 44
    check-cast p1, Landroidx/compose/runtime/DisposableEffectScope;

    .line 45
    .line 46
    invoke-static {v0, v1, p1}, Landroidx/activity/compose/BackHandlerKt;->d(Landroidx/activity/compose/internal/BackHandlerDispatcherCompat;Landroidx/activity/compose/ComposeBackHandler;Landroidx/compose/runtime/DisposableEffectScope;)Landroidx/compose/runtime/DisposableEffectResult;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    return-object p1

    .line 51
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
