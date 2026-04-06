.class final Landroidx/navigationevent/compose/ComposeNavigationEventHandler;
.super Landroidx/navigationevent/NavigationEventHandler;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Landroidx/navigationevent/NavigationEventInfo;",
        ">",
        "Landroidx/navigationevent/NavigationEventHandler<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private currentOnBackCancelled:Ls9/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/a;"
        }
    .end annotation
.end field

.field private currentOnBackCompleted:Ls9/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/a;"
        }
    .end annotation
.end field

.field private currentOnForwardCancelled:Ls9/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/a;"
        }
    .end annotation
.end field

.field private currentOnForwardCompleted:Ls9/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/a;"
        }
    .end annotation
.end field

.field private final onTransitionStateChanged:Ls9/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/c;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/navigationevent/NavigationEventInfo;Ls9/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Ls9/c;",
            ")V"
        }
    .end annotation

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, v0, v0}, Landroidx/navigationevent/NavigationEventHandler;-><init>(Landroidx/navigationevent/NavigationEventInfo;ZZ)V

    .line 4
    iput-object p2, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->onTransitionStateChanged:Ls9/c;

    .line 5
    new-instance p1, Landroidx/navigationevent/compose/b;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Landroidx/navigationevent/compose/b;-><init>(I)V

    iput-object p1, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->currentOnForwardCancelled:Ls9/a;

    .line 6
    new-instance p1, Landroidx/navigationevent/compose/b;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, Landroidx/navigationevent/compose/b;-><init>(I)V

    iput-object p1, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->currentOnForwardCompleted:Ls9/a;

    .line 7
    new-instance p1, Landroidx/navigationevent/compose/b;

    const/4 p2, 0x2

    invoke-direct {p1, p2}, Landroidx/navigationevent/compose/b;-><init>(I)V

    iput-object p1, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->currentOnBackCancelled:Ls9/a;

    .line 8
    new-instance p1, Landroidx/navigationevent/compose/b;

    const/4 p2, 0x3

    invoke-direct {p1, p2}, Landroidx/navigationevent/compose/b;-><init>(I)V

    iput-object p1, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->currentOnBackCompleted:Ls9/a;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/navigationevent/NavigationEventInfo;Ls9/c;ILkotlin/jvm/internal/k;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 1
    new-instance p2, Landroidx/navigationevent/compose/a;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;-><init>(Landroidx/navigationevent/NavigationEventInfo;Ls9/c;)V

    return-void
.end method

.method private static final _init_$lambda$0(Landroidx/navigationevent/NavigationEventTransitionState;)Ld9/r0;
    .locals 0

    .line 1
    sget-object p0, Ld9/r0;->a:Ld9/r0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic a()Ld9/r0;
    .locals 1

    .line 1
    invoke-static {}, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->currentOnBackCancelled$lambda$3()Ld9/r0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic b()Ld9/r0;
    .locals 1

    .line 1
    invoke-static {}, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->currentOnBackCompleted$lambda$4()Ld9/r0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic c()Ld9/r0;
    .locals 1

    .line 1
    invoke-static {}, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->currentOnForwardCompleted$lambda$2()Ld9/r0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final currentOnBackCancelled$lambda$3()Ld9/r0;
    .locals 1

    .line 1
    sget-object v0, Ld9/r0;->a:Ld9/r0;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final currentOnBackCompleted$lambda$4()Ld9/r0;
    .locals 1

    .line 1
    sget-object v0, Ld9/r0;->a:Ld9/r0;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final currentOnForwardCancelled$lambda$1()Ld9/r0;
    .locals 1

    .line 1
    sget-object v0, Ld9/r0;->a:Ld9/r0;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final currentOnForwardCompleted$lambda$2()Ld9/r0;
    .locals 1

    .line 1
    sget-object v0, Ld9/r0;->a:Ld9/r0;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic d()Ld9/r0;
    .locals 1

    .line 1
    invoke-static {}, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->currentOnForwardCancelled$lambda$1()Ld9/r0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic e(Landroidx/navigationevent/NavigationEventTransitionState;)Ld9/r0;
    .locals 0

    .line 1
    invoke-static {p0}, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->_init_$lambda$0(Landroidx/navigationevent/NavigationEventTransitionState;)Ld9/r0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final getCurrentOnBackCancelled()Ls9/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ls9/a;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->currentOnBackCancelled:Ls9/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getCurrentOnBackCompleted()Ls9/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ls9/a;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->currentOnBackCompleted:Ls9/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getCurrentOnForwardCancelled()Ls9/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ls9/a;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->currentOnForwardCancelled:Ls9/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getCurrentOnForwardCompleted()Ls9/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ls9/a;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->currentOnForwardCompleted:Ls9/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public onBackCancelled()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->onTransitionStateChanged:Ls9/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/navigationevent/NavigationEventHandler;->getTransitionState()Landroidx/navigationevent/NavigationEventTransitionState;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ls9/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->currentOnBackCancelled:Ls9/a;

    .line 11
    .line 12
    invoke-interface {v0}, Ls9/a;->invoke()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onBackCompleted()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->onTransitionStateChanged:Ls9/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/navigationevent/NavigationEventHandler;->getTransitionState()Landroidx/navigationevent/NavigationEventTransitionState;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ls9/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->currentOnBackCompleted:Ls9/a;

    .line 11
    .line 12
    invoke-interface {v0}, Ls9/a;->invoke()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onBackProgressed(Landroidx/navigationevent/NavigationEvent;)V
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->onTransitionStateChanged:Ls9/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/navigationevent/NavigationEventHandler;->getTransitionState()Landroidx/navigationevent/NavigationEventTransitionState;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1, v0}, Ls9/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onBackStarted(Landroidx/navigationevent/NavigationEvent;)V
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->onTransitionStateChanged:Ls9/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/navigationevent/NavigationEventHandler;->getTransitionState()Landroidx/navigationevent/NavigationEventTransitionState;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1, v0}, Ls9/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onForwardCancelled()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->onTransitionStateChanged:Ls9/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/navigationevent/NavigationEventHandler;->getTransitionState()Landroidx/navigationevent/NavigationEventTransitionState;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ls9/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->currentOnForwardCancelled:Ls9/a;

    .line 11
    .line 12
    invoke-interface {v0}, Ls9/a;->invoke()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onForwardCompleted()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->onTransitionStateChanged:Ls9/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/navigationevent/NavigationEventHandler;->getTransitionState()Landroidx/navigationevent/NavigationEventTransitionState;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ls9/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->currentOnForwardCompleted:Ls9/a;

    .line 11
    .line 12
    invoke-interface {v0}, Ls9/a;->invoke()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onForwardProgressed(Landroidx/navigationevent/NavigationEvent;)V
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->onTransitionStateChanged:Ls9/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/navigationevent/NavigationEventHandler;->getTransitionState()Landroidx/navigationevent/NavigationEventTransitionState;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1, v0}, Ls9/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onForwardStarted(Landroidx/navigationevent/NavigationEvent;)V
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->onTransitionStateChanged:Ls9/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/navigationevent/NavigationEventHandler;->getTransitionState()Landroidx/navigationevent/NavigationEventTransitionState;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1, v0}, Ls9/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final setCurrentOnBackCancelled(Ls9/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/a;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->currentOnBackCancelled:Ls9/a;

    .line 2
    .line 3
    return-void
.end method

.method public final setCurrentOnBackCompleted(Ls9/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/a;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->currentOnBackCompleted:Ls9/a;

    .line 2
    .line 3
    return-void
.end method

.method public final setCurrentOnForwardCancelled(Ls9/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/a;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->currentOnForwardCancelled:Ls9/a;

    .line 2
    .line 3
    return-void
.end method

.method public final setCurrentOnForwardCompleted(Ls9/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/a;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->currentOnForwardCompleted:Ls9/a;

    .line 2
    .line 3
    return-void
.end method
