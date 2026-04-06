.class final Landroidx/navigationevent/compose/ComposeNavigationEventDispatcherOwner;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroidx/navigationevent/NavigationEventDispatcherOwner;


# instance fields
.field private final navigationEventDispatcher:Landroidx/navigationevent/NavigationEventDispatcher;


# direct methods
.method public constructor <init>(Landroidx/navigationevent/NavigationEventDispatcher;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/navigationevent/compose/ComposeNavigationEventDispatcherOwner;->navigationEventDispatcher:Landroidx/navigationevent/NavigationEventDispatcher;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getNavigationEventDispatcher()Landroidx/navigationevent/NavigationEventDispatcher;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/navigationevent/compose/ComposeNavigationEventDispatcherOwner;->navigationEventDispatcher:Landroidx/navigationevent/NavigationEventDispatcher;

    .line 2
    .line 3
    return-object v0
.end method
