.class public final synthetic Landroidx/navigationevent/compose/d;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/c;


# instance fields
.field public final synthetic j:Landroidx/navigationevent/compose/NavigationEventState;

.field public final synthetic k:Landroidx/navigationevent/compose/ComposeNavigationEventHandler;

.field public final synthetic l:Landroidx/navigationevent/NavigationEventDispatcher;


# direct methods
.method public synthetic constructor <init>(Landroidx/navigationevent/compose/NavigationEventState;Landroidx/navigationevent/compose/ComposeNavigationEventHandler;Landroidx/navigationevent/NavigationEventDispatcher;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/navigationevent/compose/d;->j:Landroidx/navigationevent/compose/NavigationEventState;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/navigationevent/compose/d;->k:Landroidx/navigationevent/compose/ComposeNavigationEventHandler;

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/navigationevent/compose/d;->l:Landroidx/navigationevent/NavigationEventDispatcher;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/navigationevent/compose/d;->l:Landroidx/navigationevent/NavigationEventDispatcher;

    .line 2
    .line 3
    check-cast p1, Landroidx/compose/runtime/DisposableEffectScope;

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/navigationevent/compose/d;->j:Landroidx/navigationevent/compose/NavigationEventState;

    .line 6
    .line 7
    iget-object v2, p0, Landroidx/navigationevent/compose/d;->k:Landroidx/navigationevent/compose/ComposeNavigationEventHandler;

    .line 8
    .line 9
    invoke-static {v1, v2, v0, p1}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->k(Landroidx/navigationevent/compose/NavigationEventState;Landroidx/navigationevent/compose/ComposeNavigationEventHandler;Landroidx/navigationevent/NavigationEventDispatcher;Landroidx/compose/runtime/DisposableEffectScope;)Landroidx/compose/runtime/DisposableEffectResult;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
