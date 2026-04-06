.class public final synthetic Landroidx/navigationevent/compose/c;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/a;


# instance fields
.field public final synthetic j:Landroidx/navigationevent/compose/ComposeNavigationEventHandler;

.field public final synthetic k:Z

.field public final synthetic l:Ls9/a;

.field public final synthetic m:Ls9/a;

.field public final synthetic n:Z

.field public final synthetic o:Ls9/a;

.field public final synthetic p:Ls9/a;

.field public final synthetic q:Landroidx/navigationevent/compose/NavigationEventState;


# direct methods
.method public synthetic constructor <init>(Landroidx/navigationevent/compose/ComposeNavigationEventHandler;ZLs9/a;Ls9/a;ZLs9/a;Ls9/a;Landroidx/navigationevent/compose/NavigationEventState;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/navigationevent/compose/c;->j:Landroidx/navigationevent/compose/ComposeNavigationEventHandler;

    .line 5
    .line 6
    iput-boolean p2, p0, Landroidx/navigationevent/compose/c;->k:Z

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/navigationevent/compose/c;->l:Ls9/a;

    .line 9
    .line 10
    iput-object p4, p0, Landroidx/navigationevent/compose/c;->m:Ls9/a;

    .line 11
    .line 12
    iput-boolean p5, p0, Landroidx/navigationevent/compose/c;->n:Z

    .line 13
    .line 14
    iput-object p6, p0, Landroidx/navigationevent/compose/c;->o:Ls9/a;

    .line 15
    .line 16
    iput-object p7, p0, Landroidx/navigationevent/compose/c;->p:Ls9/a;

    .line 17
    .line 18
    iput-object p8, p0, Landroidx/navigationevent/compose/c;->q:Landroidx/navigationevent/compose/NavigationEventState;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v6, p0, Landroidx/navigationevent/compose/c;->p:Ls9/a;

    .line 2
    .line 3
    iget-object v7, p0, Landroidx/navigationevent/compose/c;->q:Landroidx/navigationevent/compose/NavigationEventState;

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/navigationevent/compose/c;->j:Landroidx/navigationevent/compose/ComposeNavigationEventHandler;

    .line 6
    .line 7
    iget-boolean v1, p0, Landroidx/navigationevent/compose/c;->k:Z

    .line 8
    .line 9
    iget-object v2, p0, Landroidx/navigationevent/compose/c;->l:Ls9/a;

    .line 10
    .line 11
    iget-object v3, p0, Landroidx/navigationevent/compose/c;->m:Ls9/a;

    .line 12
    .line 13
    iget-boolean v4, p0, Landroidx/navigationevent/compose/c;->n:Z

    .line 14
    .line 15
    iget-object v5, p0, Landroidx/navigationevent/compose/c;->o:Ls9/a;

    .line 16
    .line 17
    invoke-static/range {v0 .. v7}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->d(Landroidx/navigationevent/compose/ComposeNavigationEventHandler;ZLs9/a;Ls9/a;ZLs9/a;Ls9/a;Landroidx/navigationevent/compose/NavigationEventState;)Ld9/r0;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method
