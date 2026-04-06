.class public final synthetic Landroidx/lifecycle/i;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/c;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/LifecycleOwner;Ls9/c;I)V
    .locals 0

    .line 1
    iput p4, p0, Landroidx/lifecycle/i;->j:I

    iput-object p1, p0, Landroidx/lifecycle/i;->l:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/lifecycle/i;->m:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/lifecycle/i;->k:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/io/Serializable;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Landroidx/lifecycle/i;->j:I

    iput-object p1, p0, Landroidx/lifecycle/i;->k:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/lifecycle/i;->l:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/lifecycle/i;->m:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Landroidx/lifecycle/i;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/lifecycle/i;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroidx/lifecycle/LifecycleOwner;

    .line 9
    .line 10
    iget-object v1, p0, Landroidx/lifecycle/i;->m:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Landroidx/lifecycle/compose/LifecycleResumePauseEffectScope;

    .line 13
    .line 14
    iget-object v2, p0, Landroidx/lifecycle/i;->k:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, Ls9/c;

    .line 17
    .line 18
    check-cast p1, Landroidx/compose/runtime/DisposableEffectScope;

    .line 19
    .line 20
    invoke-static {v0, v1, v2, p1}, Landroidx/lifecycle/compose/LifecycleEffectKt;->l(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/compose/LifecycleResumePauseEffectScope;Ls9/c;Landroidx/compose/runtime/DisposableEffectScope;)Landroidx/compose/runtime/DisposableEffectResult;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :pswitch_0
    iget-object v0, p0, Landroidx/lifecycle/i;->l:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v0, Landroidx/lifecycle/LifecycleOwner;

    .line 28
    .line 29
    iget-object v1, p0, Landroidx/lifecycle/i;->m:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v1, Landroidx/lifecycle/compose/LifecycleStartStopEffectScope;

    .line 32
    .line 33
    iget-object v2, p0, Landroidx/lifecycle/i;->k:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v2, Ls9/c;

    .line 36
    .line 37
    check-cast p1, Landroidx/compose/runtime/DisposableEffectScope;

    .line 38
    .line 39
    invoke-static {v0, v1, v2, p1}, Landroidx/lifecycle/compose/LifecycleEffectKt;->p(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/compose/LifecycleStartStopEffectScope;Ls9/c;Landroidx/compose/runtime/DisposableEffectScope;)Landroidx/compose/runtime/DisposableEffectResult;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    return-object p1

    .line 44
    :pswitch_1
    iget-object v0, p0, Landroidx/lifecycle/i;->k:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, Landroidx/lifecycle/LifecycleOwner;

    .line 47
    .line 48
    iget-object v1, p0, Landroidx/lifecycle/i;->l:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v1, Landroidx/lifecycle/Lifecycle$Event;

    .line 51
    .line 52
    iget-object v2, p0, Landroidx/lifecycle/i;->m:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v2, Landroidx/compose/runtime/State;

    .line 55
    .line 56
    check-cast p1, Landroidx/compose/runtime/DisposableEffectScope;

    .line 57
    .line 58
    invoke-static {v0, v1, v2, p1}, Landroidx/lifecycle/compose/LifecycleEffectKt;->o(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;Landroidx/compose/runtime/State;Landroidx/compose/runtime/DisposableEffectScope;)Landroidx/compose/runtime/DisposableEffectResult;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    return-object p1

    .line 63
    :pswitch_2
    iget-object v0, p0, Landroidx/lifecycle/i;->k:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v0, Ls9/c;

    .line 66
    .line 67
    iget-object v1, p0, Landroidx/lifecycle/i;->l:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v1, Lkotlin/jvm/internal/l0;

    .line 70
    .line 71
    iget-object v2, p0, Landroidx/lifecycle/i;->m:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v2, Landroidx/lifecycle/MediatorLiveData;

    .line 74
    .line 75
    invoke-static {v0, v1, v2, p1}, Landroidx/lifecycle/Transformations;->a(Ls9/c;Lkotlin/jvm/internal/l0;Landroidx/lifecycle/MediatorLiveData;Ljava/lang/Object;)Ld9/r0;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    return-object p1

    .line 80
    nop

    .line 81
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
