.class public final Landroidx/compose/ui/focus/FocusOwnerImpl;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroidx/compose/ui/focus/FocusOwner;


# annotations
.annotation build Landroidx/compose/runtime/internal/StabilityInferred;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/focus/FocusOwnerImpl$WhenMappings;
    }
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private activeFocusTargetNode:Landroidx/compose/ui/focus/FocusTargetNode;

.field private final focusInvalidationManager:Landroidx/compose/ui/focus/FocusInvalidationManager;

.field private isFocusCaptured:Z

.field private keysCurrentlyDown:Landroidx/collection/MutableLongSet;

.field private final listeners:Landroidx/collection/MutableObjectList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/MutableObjectList<",
            "Landroidx/compose/ui/focus/FocusListener;",
            ">;"
        }
    .end annotation
.end field

.field private final modifier:Landroidx/compose/ui/Modifier;

.field private final owner:Landroidx/compose/ui/node/Owner;

.field private final platformFocusOwner:Landroidx/compose/ui/focus/PlatformFocusOwner;

.field private rootFocusNode:Landroidx/compose/ui/focus/FocusTargetNode;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/focus/PlatformFocusOwner;Landroidx/compose/ui/node/Owner;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->platformFocusOwner:Landroidx/compose/ui/focus/PlatformFocusOwner;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->owner:Landroidx/compose/ui/node/Owner;

    .line 7
    .line 8
    new-instance v0, Landroidx/compose/ui/focus/FocusTargetNode;

    .line 9
    .line 10
    sget-object p1, Landroidx/compose/ui/focus/Focusability;->Companion:Landroidx/compose/ui/focus/Focusability$Companion;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroidx/compose/ui/focus/Focusability$Companion;->getNever-LCbbffg()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v4, 0x6

    .line 17
    const/4 v5, 0x0

    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/focus/FocusTargetNode;-><init>(ILs9/e;Ls9/c;ILkotlin/jvm/internal/k;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->rootFocusNode:Landroidx/compose/ui/focus/FocusTargetNode;

    .line 24
    .line 25
    new-instance p1, Landroidx/compose/ui/focus/FocusInvalidationManager;

    .line 26
    .line 27
    invoke-direct {p1, p0, p2}, Landroidx/compose/ui/focus/FocusInvalidationManager;-><init>(Landroidx/compose/ui/focus/FocusOwner;Landroidx/compose/ui/node/Owner;)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->focusInvalidationManager:Landroidx/compose/ui/focus/FocusInvalidationManager;

    .line 31
    .line 32
    new-instance p1, Landroidx/compose/ui/focus/FocusOwnerImpl$modifier$1;

    .line 33
    .line 34
    invoke-direct {p1, p0}, Landroidx/compose/ui/focus/FocusOwnerImpl$modifier$1;-><init>(Landroidx/compose/ui/focus/FocusOwnerImpl;)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->modifier:Landroidx/compose/ui/Modifier;

    .line 38
    .line 39
    new-instance p1, Landroidx/collection/MutableObjectList;

    .line 40
    .line 41
    const/4 p2, 0x1

    .line 42
    invoke-direct {p1, p2}, Landroidx/collection/MutableObjectList;-><init>(I)V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->listeners:Landroidx/collection/MutableObjectList;

    .line 46
    .line 47
    return-void
.end method

.method private final clearFocus(ZZ)Z
    .locals 9

    .line 2
    invoke-virtual {p0}, Landroidx/compose/ui/focus/FocusOwnerImpl;->getActiveFocusTargetNode()Landroidx/compose/ui/focus/FocusTargetNode;

    move-result-object v0

    const/4 v1, 0x1

    if-nez v0, :cond_0

    return v1

    .line 3
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/focus/FocusOwnerImpl;->isFocusCaptured()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    if-nez p1, :cond_1

    return v2

    .line 4
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/focus/FocusOwnerImpl;->getActiveFocusTargetNode()Landroidx/compose/ui/focus/FocusTargetNode;

    move-result-object p1

    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Landroidx/compose/ui/focus/FocusOwnerImpl;->setActiveFocusTargetNode(Landroidx/compose/ui/focus/FocusTargetNode;)V

    if-eqz p2, :cond_e

    if-eqz p1, :cond_e

    .line 6
    invoke-virtual {p0}, Landroidx/compose/ui/focus/FocusOwnerImpl;->isFocusCaptured()Z

    move-result p2

    if-eqz p2, :cond_2

    sget-object p2, Landroidx/compose/ui/focus/FocusStateImpl;->Captured:Landroidx/compose/ui/focus/FocusStateImpl;

    goto :goto_0

    :cond_2
    sget-object p2, Landroidx/compose/ui/focus/FocusStateImpl;->Active:Landroidx/compose/ui/focus/FocusStateImpl;

    .line 7
    :goto_0
    sget-object v3, Landroidx/compose/ui/focus/FocusStateImpl;->Inactive:Landroidx/compose/ui/focus/FocusStateImpl;

    .line 8
    invoke-virtual {p1, p2, v3}, Landroidx/compose/ui/focus/FocusTargetNode;->dispatchFocusCallbacks$ui_release(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V

    const/16 p2, 0x400

    .line 9
    invoke-static {p2}, Landroidx/compose/ui/node/NodeKind;->constructor-impl(I)I

    move-result p2

    .line 10
    invoke-interface {p1}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    move-result-object v3

    invoke-virtual {v3}, Landroidx/compose/ui/Modifier$Node;->isAttached()Z

    move-result v3

    if-nez v3, :cond_3

    const-string v3, "visitAncestors called on an unattached node"

    .line 11
    invoke-static {v3}, Landroidx/compose/ui/internal/InlineClassHelperKt;->throwIllegalStateException(Ljava/lang/String;)V

    .line 12
    :cond_3
    invoke-interface {p1}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    move-result-object v3

    invoke-virtual {v3}, Landroidx/compose/ui/Modifier$Node;->getParent$ui_release()Landroidx/compose/ui/Modifier$Node;

    move-result-object v3

    .line 13
    invoke-static {p1}, Landroidx/compose/ui/node/DelegatableNodeKt;->requireLayoutNode(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    :goto_1
    if-eqz p1, :cond_e

    .line 14
    invoke-static {p1}, Landroidx/compose/foundation/b;->i(Landroidx/compose/ui/node/LayoutNode;)I

    move-result v4

    and-int/2addr v4, p2

    if-eqz v4, :cond_c

    :goto_2
    if-eqz v3, :cond_c

    .line 15
    invoke-virtual {v3}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    move-result v4

    and-int/2addr v4, p2

    if-eqz v4, :cond_b

    move-object v5, v0

    move-object v4, v3

    :goto_3
    if-eqz v4, :cond_b

    .line 16
    instance-of v6, v4, Landroidx/compose/ui/focus/FocusTargetNode;

    if-eqz v6, :cond_4

    .line 17
    check-cast v4, Landroidx/compose/ui/focus/FocusTargetNode;

    .line 18
    sget-object v6, Landroidx/compose/ui/focus/FocusStateImpl;->ActiveParent:Landroidx/compose/ui/focus/FocusStateImpl;

    sget-object v7, Landroidx/compose/ui/focus/FocusStateImpl;->Inactive:Landroidx/compose/ui/focus/FocusStateImpl;

    invoke-virtual {v4, v6, v7}, Landroidx/compose/ui/focus/FocusTargetNode;->dispatchFocusCallbacks$ui_release(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V

    goto :goto_6

    .line 19
    :cond_4
    invoke-virtual {v4}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    move-result v6

    and-int/2addr v6, p2

    if-eqz v6, :cond_a

    .line 20
    instance-of v6, v4, Landroidx/compose/ui/node/DelegatingNode;

    if-eqz v6, :cond_a

    .line 21
    move-object v6, v4

    check-cast v6, Landroidx/compose/ui/node/DelegatingNode;

    .line 22
    invoke-virtual {v6}, Landroidx/compose/ui/node/DelegatingNode;->getDelegate$ui_release()Landroidx/compose/ui/Modifier$Node;

    move-result-object v6

    move v7, v2

    :goto_4
    if-eqz v6, :cond_9

    .line 23
    invoke-virtual {v6}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    move-result v8

    and-int/2addr v8, p2

    if-eqz v8, :cond_8

    add-int/lit8 v7, v7, 0x1

    if-ne v7, v1, :cond_5

    move-object v4, v6

    goto :goto_5

    :cond_5
    if-nez v5, :cond_6

    .line 24
    new-instance v5, Landroidx/compose/runtime/collection/MutableVector;

    const/16 v8, 0x10

    new-array v8, v8, [Landroidx/compose/ui/Modifier$Node;

    invoke-direct {v5, v8, v2}, Landroidx/compose/runtime/collection/MutableVector;-><init>([Ljava/lang/Object;I)V

    :cond_6
    if-eqz v4, :cond_7

    .line 25
    invoke-virtual {v5, v4}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    move-object v4, v0

    .line 26
    :cond_7
    invoke-virtual {v5, v6}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 27
    :cond_8
    :goto_5
    invoke-virtual {v6}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    move-result-object v6

    goto :goto_4

    :cond_9
    if-ne v7, v1, :cond_a

    goto :goto_3

    .line 28
    :cond_a
    :goto_6
    invoke-static {v5}, Landroidx/compose/ui/node/DelegatableNodeKt;->access$pop(Landroidx/compose/runtime/collection/MutableVector;)Landroidx/compose/ui/Modifier$Node;

    move-result-object v4

    goto :goto_3

    .line 29
    :cond_b
    invoke-virtual {v3}, Landroidx/compose/ui/Modifier$Node;->getParent$ui_release()Landroidx/compose/ui/Modifier$Node;

    move-result-object v3

    goto :goto_2

    .line 30
    :cond_c
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->getParent$ui_release()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    if-eqz p1, :cond_d

    .line 31
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->getNodes$ui_release()Landroidx/compose/ui/node/NodeChain;

    move-result-object v3

    if-eqz v3, :cond_d

    invoke-virtual {v3}, Landroidx/compose/ui/node/NodeChain;->getTail$ui_release()Landroidx/compose/ui/Modifier$Node;

    move-result-object v3

    goto :goto_1

    :cond_d
    move-object v3, v0

    goto :goto_1

    :cond_e
    return v1
.end method

.method public static synthetic clearFocus$default(Landroidx/compose/ui/focus/FocusOwnerImpl;ZZILjava/lang/Object;)Z
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/focus/FocusOwnerImpl;->clearFocus(ZZ)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method private final findFocusTargetNode()Landroidx/compose/ui/focus/FocusTargetNode;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->rootFocusNode:Landroidx/compose/ui/focus/FocusTargetNode;

    .line 2
    .line 3
    invoke-static {v0}, Landroidx/compose/ui/focus/FocusTraversalKt;->findActiveFocusNode(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/focus/FocusTargetNode;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private final lastLocalKeyInputNode(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/Modifier$Node;
    .locals 5

    .line 1
    const/16 v0, 0x400

    .line 2
    .line 3
    invoke-static {v0}, Landroidx/compose/ui/node/NodeKind;->constructor-impl(I)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/16 v2, 0x2000

    .line 8
    .line 9
    invoke-static {v2}, Landroidx/compose/ui/node/NodeKind;->constructor-impl(I)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    or-int/2addr v1, v2

    .line 14
    invoke-interface {p1}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v2}, Landroidx/compose/ui/Modifier$Node;->isAttached()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    const-string v2, "visitLocalDescendants called on an unattached node"

    .line 25
    .line 26
    invoke-static {v2}, Landroidx/compose/ui/internal/InlineClassHelperKt;->throwIllegalStateException(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    invoke-interface {p1}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Landroidx/compose/ui/Modifier$Node;->getAggregateChildKindSet$ui_release()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    and-int/2addr v2, v1

    .line 38
    const/4 v3, 0x0

    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    invoke-virtual {p1}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    :goto_0
    if-eqz p1, :cond_3

    .line 46
    .line 47
    invoke-virtual {p1}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    and-int/2addr v2, v1

    .line 52
    if-eqz v2, :cond_2

    .line 53
    .line 54
    invoke-static {v0}, Landroidx/compose/ui/node/NodeKind;->constructor-impl(I)I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    invoke-virtual {p1}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    and-int/2addr v2, v4

    .line 63
    if-eqz v2, :cond_1

    .line 64
    .line 65
    return-object v3

    .line 66
    :cond_1
    move-object v3, p1

    .line 67
    :cond_2
    invoke-virtual {p1}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    goto :goto_0

    .line 72
    :cond_3
    return-object v3
.end method

.method private final nearestAncestorIncludingSelf-64DMado(Landroidx/compose/ui/node/DelegatableNode;I)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/ui/node/DelegatableNode;",
            "I)TT;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/Modifier$Node;->isAttached()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const-string v0, "visitAncestors called on an unattached node"

    .line 12
    .line 13
    invoke-static {v0}, Landroidx/compose/ui/internal/InlineClassHelperKt;->throwIllegalStateException(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-interface {p1}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {p1}, Landroidx/compose/ui/node/DelegatableNodeKt;->requireLayoutNode(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/node/LayoutNode;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    :goto_0
    const/4 v1, 0x0

    .line 25
    if-eqz p1, :cond_4

    .line 26
    .line 27
    invoke-static {p1}, Landroidx/compose/foundation/b;->i(Landroidx/compose/ui/node/LayoutNode;)I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    and-int/2addr v2, p2

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    :goto_1
    if-eqz v0, :cond_2

    .line 35
    .line 36
    invoke-virtual {v0}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    and-int/2addr v2, p2

    .line 41
    if-nez v2, :cond_1

    .line 42
    .line 43
    invoke-virtual {v0}, Landroidx/compose/ui/Modifier$Node;->getParent$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    invoke-static {}, Lkotlin/jvm/internal/s;->n()V

    .line 49
    .line 50
    .line 51
    throw v1

    .line 52
    :cond_2
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->getParent$ui_release()Landroidx/compose/ui/node/LayoutNode;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-eqz p1, :cond_3

    .line 57
    .line 58
    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->getNodes$ui_release()Landroidx/compose/ui/node/NodeChain;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-eqz v0, :cond_3

    .line 63
    .line 64
    invoke-virtual {v0}, Landroidx/compose/ui/node/NodeChain;->getTail$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    goto :goto_0

    .line 69
    :cond_3
    move-object v0, v1

    .line 70
    goto :goto_0

    .line 71
    :cond_4
    return-object v1
.end method

.method private final traverseAncestorsIncludingSelf-QFhIj7k(Landroidx/compose/ui/node/DelegatableNode;ILs9/c;Ls9/a;Ls9/c;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Landroidx/compose/ui/node/DelegatableNode;",
            ">(",
            "Landroidx/compose/ui/node/DelegatableNode;",
            "I",
            "Ls9/c;",
            "Ls9/a;",
            "Ls9/c;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-virtual {p3}, Landroidx/compose/ui/Modifier$Node;->isAttached()Z

    .line 6
    .line 7
    .line 8
    move-result p3

    .line 9
    if-nez p3, :cond_0

    .line 10
    .line 11
    const-string p3, "visitAncestors called on an unattached node"

    .line 12
    .line 13
    invoke-static {p3}, Landroidx/compose/ui/internal/InlineClassHelperKt;->throwIllegalStateException(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-interface {p1}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    invoke-virtual {p3}, Landroidx/compose/ui/Modifier$Node;->getParent$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    invoke-static {p1}, Landroidx/compose/ui/node/DelegatableNodeKt;->requireLayoutNode(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/node/LayoutNode;

    .line 25
    .line 26
    .line 27
    move-result-object p5

    .line 28
    :goto_0
    const/4 v0, 0x0

    .line 29
    if-eqz p5, :cond_4

    .line 30
    .line 31
    invoke-static {p5}, Landroidx/compose/foundation/b;->i(Landroidx/compose/ui/node/LayoutNode;)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    and-int/2addr v1, p2

    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    :goto_1
    if-eqz p3, :cond_2

    .line 39
    .line 40
    invoke-virtual {p3}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    and-int/2addr v1, p2

    .line 45
    if-nez v1, :cond_1

    .line 46
    .line 47
    invoke-virtual {p3}, Landroidx/compose/ui/Modifier$Node;->getParent$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 48
    .line 49
    .line 50
    move-result-object p3

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    invoke-static {}, Lkotlin/jvm/internal/s;->n()V

    .line 53
    .line 54
    .line 55
    throw v0

    .line 56
    :cond_2
    invoke-virtual {p5}, Landroidx/compose/ui/node/LayoutNode;->getParent$ui_release()Landroidx/compose/ui/node/LayoutNode;

    .line 57
    .line 58
    .line 59
    move-result-object p5

    .line 60
    if-eqz p5, :cond_3

    .line 61
    .line 62
    invoke-virtual {p5}, Landroidx/compose/ui/node/LayoutNode;->getNodes$ui_release()Landroidx/compose/ui/node/NodeChain;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    if-eqz p3, :cond_3

    .line 67
    .line 68
    invoke-virtual {p3}, Landroidx/compose/ui/node/NodeChain;->getTail$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 69
    .line 70
    .line 71
    move-result-object p3

    .line 72
    goto :goto_0

    .line 73
    :cond_3
    move-object p3, v0

    .line 74
    goto :goto_0

    .line 75
    :cond_4
    invoke-interface {p1}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    if-nez p2, :cond_6

    .line 80
    .line 81
    invoke-interface {p4}, Ls9/a;->invoke()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    invoke-interface {p1}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    if-nez p1, :cond_5

    .line 89
    .line 90
    return-void

    .line 91
    :cond_5
    invoke-static {}, Lkotlin/jvm/internal/s;->n()V

    .line 92
    .line 93
    .line 94
    throw v0

    .line 95
    :cond_6
    invoke-static {}, Lkotlin/jvm/internal/s;->n()V

    .line 96
    .line 97
    .line 98
    throw v0
.end method

.method private final validateKeyEvent-ZmokQxo(Landroid/view/KeyEvent;)Z
    .locals 5

    .line 1
    invoke-static {p1}, Landroidx/compose/ui/input/key/KeyEvent_androidKt;->getKey-ZmokQxo(Landroid/view/KeyEvent;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {p1}, Landroidx/compose/ui/input/key/KeyEvent_androidKt;->getType-ZmokQxo(Landroid/view/KeyEvent;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    sget-object v2, Landroidx/compose/ui/input/key/KeyEventType;->Companion:Landroidx/compose/ui/input/key/KeyEventType$Companion;

    .line 10
    .line 11
    invoke-virtual {v2}, Landroidx/compose/ui/input/key/KeyEventType$Companion;->getKeyDown-CS__XNY()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    invoke-static {p1, v3}, Landroidx/compose/ui/input/key/KeyEventType;->equals-impl0(II)Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const/4 v4, 0x1

    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    iget-object p1, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->keysCurrentlyDown:Landroidx/collection/MutableLongSet;

    .line 23
    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    new-instance p1, Landroidx/collection/MutableLongSet;

    .line 27
    .line 28
    const/4 v2, 0x3

    .line 29
    invoke-direct {p1, v2}, Landroidx/collection/MutableLongSet;-><init>(I)V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->keysCurrentlyDown:Landroidx/collection/MutableLongSet;

    .line 33
    .line 34
    :cond_0
    invoke-virtual {p1, v0, v1}, Landroidx/collection/MutableLongSet;->plusAssign(J)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-virtual {v2}, Landroidx/compose/ui/input/key/KeyEventType$Companion;->getKeyUp-CS__XNY()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    invoke-static {p1, v2}, Landroidx/compose/ui/input/key/KeyEventType;->equals-impl0(II)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_3

    .line 47
    .line 48
    iget-object p1, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->keysCurrentlyDown:Landroidx/collection/MutableLongSet;

    .line 49
    .line 50
    if-eqz p1, :cond_2

    .line 51
    .line 52
    invoke-virtual {p1, v0, v1}, Landroidx/collection/LongSet;->contains(J)Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-ne p1, v4, :cond_2

    .line 57
    .line 58
    iget-object p1, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->keysCurrentlyDown:Landroidx/collection/MutableLongSet;

    .line 59
    .line 60
    if-eqz p1, :cond_3

    .line 61
    .line 62
    invoke-virtual {p1, v0, v1}, Landroidx/collection/MutableLongSet;->remove(J)Z

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    const/4 p1, 0x0

    .line 67
    return p1

    .line 68
    :cond_3
    :goto_0
    return v4
.end method


# virtual methods
.method public clearFocus(Z)V
    .locals 2

    .line 1
    sget-object v0, Landroidx/compose/ui/focus/FocusDirection;->Companion:Landroidx/compose/ui/focus/FocusDirection$Companion;

    invoke-virtual {v0}, Landroidx/compose/ui/focus/FocusDirection$Companion;->getExit-dhqQ-8s()I

    move-result v0

    const/4 v1, 0x1

    invoke-virtual {p0, p1, v1, v1, v0}, Landroidx/compose/ui/focus/FocusOwnerImpl;->clearFocus-I7lrPNg(ZZZI)Z

    return-void
.end method

.method public clearFocus-I7lrPNg(ZZZI)Z
    .locals 1

    .line 1
    if-nez p1, :cond_2

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->rootFocusNode:Landroidx/compose/ui/focus/FocusTargetNode;

    .line 4
    .line 5
    invoke-static {v0, p4}, Landroidx/compose/ui/focus/FocusTransactionsKt;->performCustomClearFocus-Mxy_nc0(Landroidx/compose/ui/focus/FocusTargetNode;I)Landroidx/compose/ui/focus/CustomDestinationResult;

    .line 6
    .line 7
    .line 8
    move-result-object p4

    .line 9
    sget-object v0, Landroidx/compose/ui/focus/FocusOwnerImpl$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 10
    .line 11
    invoke-virtual {p4}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result p4

    .line 15
    aget p4, v0, p4

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    if-eq p4, v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    if-eq p4, v0, :cond_1

    .line 22
    .line 23
    const/4 v0, 0x3

    .line 24
    if-eq p4, v0, :cond_1

    .line 25
    .line 26
    const/4 v0, 0x4

    .line 27
    if-ne p4, v0, :cond_0

    .line 28
    .line 29
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/focus/FocusOwnerImpl;->clearFocus(ZZ)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    new-instance p1, Ld9/o;

    .line 35
    .line 36
    invoke-direct {p1}, Ld9/o;-><init>()V

    .line 37
    .line 38
    .line 39
    throw p1

    .line 40
    :cond_1
    const/4 p1, 0x0

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/focus/FocusOwnerImpl;->clearFocus(ZZ)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    :goto_0
    if-eqz p1, :cond_3

    .line 47
    .line 48
    if-eqz p3, :cond_3

    .line 49
    .line 50
    invoke-virtual {p0}, Landroidx/compose/ui/focus/FocusOwnerImpl;->clearOwnerFocus()V

    .line 51
    .line 52
    .line 53
    :cond_3
    return p1
.end method

.method public clearOwnerFocus()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->platformFocusOwner:Landroidx/compose/ui/focus/PlatformFocusOwner;

    .line 2
    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/focus/PlatformFocusOwner;->clearOwnerFocus()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public dispatchIndirectTouchEvent(Landroidx/compose/ui/input/indirect/IndirectTouchEvent;Ls9/a;)Z
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/indirect/IndirectTouchEvent;",
            "Ls9/a;",
            ")Z"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    iget-object v2, v1, Landroidx/compose/ui/focus/FocusOwnerImpl;->focusInvalidationManager:Landroidx/compose/ui/focus/FocusInvalidationManager;

    .line 6
    .line 7
    invoke-virtual {v2}, Landroidx/compose/ui/focus/FocusInvalidationManager;->hasPendingInvalidation()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    const-string v0, "FocusRelatedWarning: Dispatching indirect touch event while the focus system is invalidated."

    .line 15
    .line 16
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 17
    .line 18
    invoke-virtual {v2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return v3

    .line 22
    :cond_0
    invoke-direct {v1}, Landroidx/compose/ui/focus/FocusOwnerImpl;->findFocusTargetNode()Landroidx/compose/ui/focus/FocusTargetNode;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-string v4, "visitAncestors called on an unattached node"

    .line 27
    .line 28
    const/high16 v5, 0x200000

    .line 29
    .line 30
    const/16 v6, 0x10

    .line 31
    .line 32
    const/4 v7, 0x0

    .line 33
    const/4 v8, 0x1

    .line 34
    if-eqz v2, :cond_d

    .line 35
    .line 36
    invoke-static {v5}, Landroidx/compose/ui/node/NodeKind;->constructor-impl(I)I

    .line 37
    .line 38
    .line 39
    move-result v9

    .line 40
    invoke-interface {v2}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 41
    .line 42
    .line 43
    move-result-object v10

    .line 44
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->isAttached()Z

    .line 45
    .line 46
    .line 47
    move-result v10

    .line 48
    if-nez v10, :cond_1

    .line 49
    .line 50
    invoke-static {v4}, Landroidx/compose/ui/internal/InlineClassHelperKt;->throwIllegalStateException(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    invoke-interface {v2}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 54
    .line 55
    .line 56
    move-result-object v10

    .line 57
    invoke-static {v2}, Landroidx/compose/ui/node/DelegatableNodeKt;->requireLayoutNode(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/node/LayoutNode;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    :goto_0
    if-eqz v2, :cond_c

    .line 62
    .line 63
    invoke-static {v2}, Landroidx/compose/foundation/b;->i(Landroidx/compose/ui/node/LayoutNode;)I

    .line 64
    .line 65
    .line 66
    move-result v11

    .line 67
    and-int/2addr v11, v9

    .line 68
    if-eqz v11, :cond_a

    .line 69
    .line 70
    :goto_1
    if-eqz v10, :cond_a

    .line 71
    .line 72
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 73
    .line 74
    .line 75
    move-result v11

    .line 76
    and-int/2addr v11, v9

    .line 77
    if-eqz v11, :cond_9

    .line 78
    .line 79
    move-object v12, v7

    .line 80
    move-object v11, v10

    .line 81
    :goto_2
    if-eqz v11, :cond_9

    .line 82
    .line 83
    instance-of v13, v11, Landroidx/compose/ui/input/indirect/IndirectTouchInputModifierNode;

    .line 84
    .line 85
    if-eqz v13, :cond_2

    .line 86
    .line 87
    goto :goto_5

    .line 88
    :cond_2
    invoke-virtual {v11}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 89
    .line 90
    .line 91
    move-result v13

    .line 92
    and-int/2addr v13, v9

    .line 93
    if-eqz v13, :cond_8

    .line 94
    .line 95
    instance-of v13, v11, Landroidx/compose/ui/node/DelegatingNode;

    .line 96
    .line 97
    if-eqz v13, :cond_8

    .line 98
    .line 99
    move-object v13, v11

    .line 100
    check-cast v13, Landroidx/compose/ui/node/DelegatingNode;

    .line 101
    .line 102
    invoke-virtual {v13}, Landroidx/compose/ui/node/DelegatingNode;->getDelegate$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 103
    .line 104
    .line 105
    move-result-object v13

    .line 106
    move v14, v3

    .line 107
    :goto_3
    if-eqz v13, :cond_7

    .line 108
    .line 109
    invoke-virtual {v13}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 110
    .line 111
    .line 112
    move-result v15

    .line 113
    and-int/2addr v15, v9

    .line 114
    if-eqz v15, :cond_6

    .line 115
    .line 116
    add-int/lit8 v14, v14, 0x1

    .line 117
    .line 118
    if-ne v14, v8, :cond_3

    .line 119
    .line 120
    move-object v11, v13

    .line 121
    goto :goto_4

    .line 122
    :cond_3
    if-nez v12, :cond_4

    .line 123
    .line 124
    new-instance v12, Landroidx/compose/runtime/collection/MutableVector;

    .line 125
    .line 126
    new-array v15, v6, [Landroidx/compose/ui/Modifier$Node;

    .line 127
    .line 128
    invoke-direct {v12, v15, v3}, Landroidx/compose/runtime/collection/MutableVector;-><init>([Ljava/lang/Object;I)V

    .line 129
    .line 130
    .line 131
    :cond_4
    if-eqz v11, :cond_5

    .line 132
    .line 133
    invoke-virtual {v12, v11}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-object v11, v7

    .line 137
    :cond_5
    invoke-virtual {v12, v13}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    :cond_6
    :goto_4
    invoke-virtual {v13}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 141
    .line 142
    .line 143
    move-result-object v13

    .line 144
    goto :goto_3

    .line 145
    :cond_7
    if-ne v14, v8, :cond_8

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_8
    invoke-static {v12}, Landroidx/compose/ui/node/DelegatableNodeKt;->access$pop(Landroidx/compose/runtime/collection/MutableVector;)Landroidx/compose/ui/Modifier$Node;

    .line 149
    .line 150
    .line 151
    move-result-object v11

    .line 152
    goto :goto_2

    .line 153
    :cond_9
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->getParent$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 154
    .line 155
    .line 156
    move-result-object v10

    .line 157
    goto :goto_1

    .line 158
    :cond_a
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->getParent$ui_release()Landroidx/compose/ui/node/LayoutNode;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    if-eqz v2, :cond_b

    .line 163
    .line 164
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->getNodes$ui_release()Landroidx/compose/ui/node/NodeChain;

    .line 165
    .line 166
    .line 167
    move-result-object v10

    .line 168
    if-eqz v10, :cond_b

    .line 169
    .line 170
    invoke-virtual {v10}, Landroidx/compose/ui/node/NodeChain;->getTail$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 171
    .line 172
    .line 173
    move-result-object v10

    .line 174
    goto :goto_0

    .line 175
    :cond_b
    move-object v10, v7

    .line 176
    goto :goto_0

    .line 177
    :cond_c
    move-object v11, v7

    .line 178
    :goto_5
    check-cast v11, Landroidx/compose/ui/input/indirect/IndirectTouchInputModifierNode;

    .line 179
    .line 180
    goto :goto_6

    .line 181
    :cond_d
    move-object v11, v7

    .line 182
    :goto_6
    if-eqz v11, :cond_30

    .line 183
    .line 184
    invoke-static {v5}, Landroidx/compose/ui/node/NodeKind;->constructor-impl(I)I

    .line 185
    .line 186
    .line 187
    move-result v2

    .line 188
    invoke-interface {v11}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 189
    .line 190
    .line 191
    move-result-object v5

    .line 192
    invoke-virtual {v5}, Landroidx/compose/ui/Modifier$Node;->isAttached()Z

    .line 193
    .line 194
    .line 195
    move-result v5

    .line 196
    if-nez v5, :cond_e

    .line 197
    .line 198
    invoke-static {v4}, Landroidx/compose/ui/internal/InlineClassHelperKt;->throwIllegalStateException(Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    :cond_e
    invoke-interface {v11}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    invoke-virtual {v4}, Landroidx/compose/ui/Modifier$Node;->getParent$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 206
    .line 207
    .line 208
    move-result-object v4

    .line 209
    invoke-static {v11}, Landroidx/compose/ui/node/DelegatableNodeKt;->requireLayoutNode(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/node/LayoutNode;

    .line 210
    .line 211
    .line 212
    move-result-object v5

    .line 213
    move-object v9, v7

    .line 214
    :goto_7
    if-eqz v5, :cond_1a

    .line 215
    .line 216
    invoke-static {v5}, Landroidx/compose/foundation/b;->i(Landroidx/compose/ui/node/LayoutNode;)I

    .line 217
    .line 218
    .line 219
    move-result v10

    .line 220
    and-int/2addr v10, v2

    .line 221
    if-eqz v10, :cond_18

    .line 222
    .line 223
    :goto_8
    if-eqz v4, :cond_18

    .line 224
    .line 225
    invoke-virtual {v4}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 226
    .line 227
    .line 228
    move-result v10

    .line 229
    and-int/2addr v10, v2

    .line 230
    if-eqz v10, :cond_17

    .line 231
    .line 232
    move-object v10, v4

    .line 233
    move-object v12, v7

    .line 234
    :goto_9
    if-eqz v10, :cond_17

    .line 235
    .line 236
    instance-of v13, v10, Landroidx/compose/ui/input/indirect/IndirectTouchInputModifierNode;

    .line 237
    .line 238
    if-eqz v13, :cond_10

    .line 239
    .line 240
    if-nez v9, :cond_f

    .line 241
    .line 242
    new-instance v9, Ljava/util/ArrayList;

    .line 243
    .line 244
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 245
    .line 246
    .line 247
    :cond_f
    invoke-interface {v9, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    goto :goto_c

    .line 251
    :cond_10
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 252
    .line 253
    .line 254
    move-result v13

    .line 255
    and-int/2addr v13, v2

    .line 256
    if-eqz v13, :cond_16

    .line 257
    .line 258
    instance-of v13, v10, Landroidx/compose/ui/node/DelegatingNode;

    .line 259
    .line 260
    if-eqz v13, :cond_16

    .line 261
    .line 262
    move-object v13, v10

    .line 263
    check-cast v13, Landroidx/compose/ui/node/DelegatingNode;

    .line 264
    .line 265
    invoke-virtual {v13}, Landroidx/compose/ui/node/DelegatingNode;->getDelegate$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 266
    .line 267
    .line 268
    move-result-object v13

    .line 269
    move v14, v3

    .line 270
    :goto_a
    if-eqz v13, :cond_15

    .line 271
    .line 272
    invoke-virtual {v13}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 273
    .line 274
    .line 275
    move-result v15

    .line 276
    and-int/2addr v15, v2

    .line 277
    if-eqz v15, :cond_14

    .line 278
    .line 279
    add-int/lit8 v14, v14, 0x1

    .line 280
    .line 281
    if-ne v14, v8, :cond_11

    .line 282
    .line 283
    move-object v10, v13

    .line 284
    goto :goto_b

    .line 285
    :cond_11
    if-nez v12, :cond_12

    .line 286
    .line 287
    new-instance v12, Landroidx/compose/runtime/collection/MutableVector;

    .line 288
    .line 289
    new-array v15, v6, [Landroidx/compose/ui/Modifier$Node;

    .line 290
    .line 291
    invoke-direct {v12, v15, v3}, Landroidx/compose/runtime/collection/MutableVector;-><init>([Ljava/lang/Object;I)V

    .line 292
    .line 293
    .line 294
    :cond_12
    if-eqz v10, :cond_13

    .line 295
    .line 296
    invoke-virtual {v12, v10}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    move-object v10, v7

    .line 300
    :cond_13
    invoke-virtual {v12, v13}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    :cond_14
    :goto_b
    invoke-virtual {v13}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 304
    .line 305
    .line 306
    move-result-object v13

    .line 307
    goto :goto_a

    .line 308
    :cond_15
    if-ne v14, v8, :cond_16

    .line 309
    .line 310
    goto :goto_9

    .line 311
    :cond_16
    :goto_c
    invoke-static {v12}, Landroidx/compose/ui/node/DelegatableNodeKt;->access$pop(Landroidx/compose/runtime/collection/MutableVector;)Landroidx/compose/ui/Modifier$Node;

    .line 312
    .line 313
    .line 314
    move-result-object v10

    .line 315
    goto :goto_9

    .line 316
    :cond_17
    invoke-virtual {v4}, Landroidx/compose/ui/Modifier$Node;->getParent$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 317
    .line 318
    .line 319
    move-result-object v4

    .line 320
    goto :goto_8

    .line 321
    :cond_18
    invoke-virtual {v5}, Landroidx/compose/ui/node/LayoutNode;->getParent$ui_release()Landroidx/compose/ui/node/LayoutNode;

    .line 322
    .line 323
    .line 324
    move-result-object v5

    .line 325
    if-eqz v5, :cond_19

    .line 326
    .line 327
    invoke-virtual {v5}, Landroidx/compose/ui/node/LayoutNode;->getNodes$ui_release()Landroidx/compose/ui/node/NodeChain;

    .line 328
    .line 329
    .line 330
    move-result-object v4

    .line 331
    if-eqz v4, :cond_19

    .line 332
    .line 333
    invoke-virtual {v4}, Landroidx/compose/ui/node/NodeChain;->getTail$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 334
    .line 335
    .line 336
    move-result-object v4

    .line 337
    goto :goto_7

    .line 338
    :cond_19
    move-object v4, v7

    .line 339
    goto :goto_7

    .line 340
    :cond_1a
    if-eqz v9, :cond_1d

    .line 341
    .line 342
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 343
    .line 344
    .line 345
    move-result v4

    .line 346
    add-int/lit8 v4, v4, -0x1

    .line 347
    .line 348
    if-ltz v4, :cond_1d

    .line 349
    .line 350
    :goto_d
    add-int/lit8 v5, v4, -0x1

    .line 351
    .line 352
    invoke-interface {v9, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v4

    .line 356
    check-cast v4, Landroidx/compose/ui/input/indirect/IndirectTouchInputModifierNode;

    .line 357
    .line 358
    invoke-interface {v4, v0}, Landroidx/compose/ui/input/indirect/IndirectTouchInputModifierNode;->onPreIndirectTouchEvent(Landroidx/compose/ui/input/indirect/IndirectTouchEvent;)Z

    .line 359
    .line 360
    .line 361
    move-result v4

    .line 362
    if-eqz v4, :cond_1b

    .line 363
    .line 364
    return v8

    .line 365
    :cond_1b
    if-gez v5, :cond_1c

    .line 366
    .line 367
    goto :goto_e

    .line 368
    :cond_1c
    move v4, v5

    .line 369
    goto :goto_d

    .line 370
    :cond_1d
    :goto_e
    invoke-interface {v11}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 371
    .line 372
    .line 373
    move-result-object v4

    .line 374
    move-object v5, v7

    .line 375
    :goto_f
    if-eqz v4, :cond_25

    .line 376
    .line 377
    instance-of v10, v4, Landroidx/compose/ui/input/indirect/IndirectTouchInputModifierNode;

    .line 378
    .line 379
    if-eqz v10, :cond_1e

    .line 380
    .line 381
    check-cast v4, Landroidx/compose/ui/input/indirect/IndirectTouchInputModifierNode;

    .line 382
    .line 383
    invoke-interface {v4, v0}, Landroidx/compose/ui/input/indirect/IndirectTouchInputModifierNode;->onPreIndirectTouchEvent(Landroidx/compose/ui/input/indirect/IndirectTouchEvent;)Z

    .line 384
    .line 385
    .line 386
    move-result v4

    .line 387
    if-eqz v4, :cond_24

    .line 388
    .line 389
    return v8

    .line 390
    :cond_1e
    invoke-virtual {v4}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 391
    .line 392
    .line 393
    move-result v10

    .line 394
    and-int/2addr v10, v2

    .line 395
    if-eqz v10, :cond_24

    .line 396
    .line 397
    instance-of v10, v4, Landroidx/compose/ui/node/DelegatingNode;

    .line 398
    .line 399
    if-eqz v10, :cond_24

    .line 400
    .line 401
    move-object v10, v4

    .line 402
    check-cast v10, Landroidx/compose/ui/node/DelegatingNode;

    .line 403
    .line 404
    invoke-virtual {v10}, Landroidx/compose/ui/node/DelegatingNode;->getDelegate$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 405
    .line 406
    .line 407
    move-result-object v10

    .line 408
    move v12, v3

    .line 409
    :goto_10
    if-eqz v10, :cond_23

    .line 410
    .line 411
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 412
    .line 413
    .line 414
    move-result v13

    .line 415
    and-int/2addr v13, v2

    .line 416
    if-eqz v13, :cond_22

    .line 417
    .line 418
    add-int/lit8 v12, v12, 0x1

    .line 419
    .line 420
    if-ne v12, v8, :cond_1f

    .line 421
    .line 422
    move-object v4, v10

    .line 423
    goto :goto_11

    .line 424
    :cond_1f
    if-nez v5, :cond_20

    .line 425
    .line 426
    new-instance v5, Landroidx/compose/runtime/collection/MutableVector;

    .line 427
    .line 428
    new-array v13, v6, [Landroidx/compose/ui/Modifier$Node;

    .line 429
    .line 430
    invoke-direct {v5, v13, v3}, Landroidx/compose/runtime/collection/MutableVector;-><init>([Ljava/lang/Object;I)V

    .line 431
    .line 432
    .line 433
    :cond_20
    if-eqz v4, :cond_21

    .line 434
    .line 435
    invoke-virtual {v5, v4}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 436
    .line 437
    .line 438
    move-object v4, v7

    .line 439
    :cond_21
    invoke-virtual {v5, v10}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 440
    .line 441
    .line 442
    :cond_22
    :goto_11
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 443
    .line 444
    .line 445
    move-result-object v10

    .line 446
    goto :goto_10

    .line 447
    :cond_23
    if-ne v12, v8, :cond_24

    .line 448
    .line 449
    goto :goto_f

    .line 450
    :cond_24
    invoke-static {v5}, Landroidx/compose/ui/node/DelegatableNodeKt;->access$pop(Landroidx/compose/runtime/collection/MutableVector;)Landroidx/compose/ui/Modifier$Node;

    .line 451
    .line 452
    .line 453
    move-result-object v4

    .line 454
    goto :goto_f

    .line 455
    :cond_25
    invoke-interface/range {p2 .. p2}, Ls9/a;->invoke()Ljava/lang/Object;

    .line 456
    .line 457
    .line 458
    move-result-object v4

    .line 459
    check-cast v4, Ljava/lang/Boolean;

    .line 460
    .line 461
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 462
    .line 463
    .line 464
    move-result v4

    .line 465
    if-eqz v4, :cond_26

    .line 466
    .line 467
    return v8

    .line 468
    :cond_26
    invoke-interface {v11}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 469
    .line 470
    .line 471
    move-result-object v4

    .line 472
    move-object v5, v7

    .line 473
    :goto_12
    if-eqz v4, :cond_2e

    .line 474
    .line 475
    instance-of v10, v4, Landroidx/compose/ui/input/indirect/IndirectTouchInputModifierNode;

    .line 476
    .line 477
    if-eqz v10, :cond_27

    .line 478
    .line 479
    check-cast v4, Landroidx/compose/ui/input/indirect/IndirectTouchInputModifierNode;

    .line 480
    .line 481
    invoke-interface {v4, v0}, Landroidx/compose/ui/input/indirect/IndirectTouchInputModifierNode;->onIndirectTouchEvent(Landroidx/compose/ui/input/indirect/IndirectTouchEvent;)Z

    .line 482
    .line 483
    .line 484
    move-result v4

    .line 485
    if-eqz v4, :cond_2d

    .line 486
    .line 487
    return v8

    .line 488
    :cond_27
    invoke-virtual {v4}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 489
    .line 490
    .line 491
    move-result v10

    .line 492
    and-int/2addr v10, v2

    .line 493
    if-eqz v10, :cond_2d

    .line 494
    .line 495
    instance-of v10, v4, Landroidx/compose/ui/node/DelegatingNode;

    .line 496
    .line 497
    if-eqz v10, :cond_2d

    .line 498
    .line 499
    move-object v10, v4

    .line 500
    check-cast v10, Landroidx/compose/ui/node/DelegatingNode;

    .line 501
    .line 502
    invoke-virtual {v10}, Landroidx/compose/ui/node/DelegatingNode;->getDelegate$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 503
    .line 504
    .line 505
    move-result-object v10

    .line 506
    move v11, v3

    .line 507
    :goto_13
    if-eqz v10, :cond_2c

    .line 508
    .line 509
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 510
    .line 511
    .line 512
    move-result v12

    .line 513
    and-int/2addr v12, v2

    .line 514
    if-eqz v12, :cond_2b

    .line 515
    .line 516
    add-int/lit8 v11, v11, 0x1

    .line 517
    .line 518
    if-ne v11, v8, :cond_28

    .line 519
    .line 520
    move-object v4, v10

    .line 521
    goto :goto_14

    .line 522
    :cond_28
    if-nez v5, :cond_29

    .line 523
    .line 524
    new-instance v5, Landroidx/compose/runtime/collection/MutableVector;

    .line 525
    .line 526
    new-array v12, v6, [Landroidx/compose/ui/Modifier$Node;

    .line 527
    .line 528
    invoke-direct {v5, v12, v3}, Landroidx/compose/runtime/collection/MutableVector;-><init>([Ljava/lang/Object;I)V

    .line 529
    .line 530
    .line 531
    :cond_29
    if-eqz v4, :cond_2a

    .line 532
    .line 533
    invoke-virtual {v5, v4}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 534
    .line 535
    .line 536
    move-object v4, v7

    .line 537
    :cond_2a
    invoke-virtual {v5, v10}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 538
    .line 539
    .line 540
    :cond_2b
    :goto_14
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 541
    .line 542
    .line 543
    move-result-object v10

    .line 544
    goto :goto_13

    .line 545
    :cond_2c
    if-ne v11, v8, :cond_2d

    .line 546
    .line 547
    goto :goto_12

    .line 548
    :cond_2d
    invoke-static {v5}, Landroidx/compose/ui/node/DelegatableNodeKt;->access$pop(Landroidx/compose/runtime/collection/MutableVector;)Landroidx/compose/ui/Modifier$Node;

    .line 549
    .line 550
    .line 551
    move-result-object v4

    .line 552
    goto :goto_12

    .line 553
    :cond_2e
    if-eqz v9, :cond_30

    .line 554
    .line 555
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 556
    .line 557
    .line 558
    move-result v2

    .line 559
    move v4, v3

    .line 560
    :goto_15
    if-ge v4, v2, :cond_30

    .line 561
    .line 562
    invoke-interface {v9, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 563
    .line 564
    .line 565
    move-result-object v5

    .line 566
    check-cast v5, Landroidx/compose/ui/input/indirect/IndirectTouchInputModifierNode;

    .line 567
    .line 568
    invoke-interface {v5, v0}, Landroidx/compose/ui/input/indirect/IndirectTouchInputModifierNode;->onIndirectTouchEvent(Landroidx/compose/ui/input/indirect/IndirectTouchEvent;)Z

    .line 569
    .line 570
    .line 571
    move-result v5

    .line 572
    if-eqz v5, :cond_2f

    .line 573
    .line 574
    return v8

    .line 575
    :cond_2f
    add-int/lit8 v4, v4, 0x1

    .line 576
    .line 577
    goto :goto_15

    .line 578
    :cond_30
    return v3
.end method

.method public dispatchInterceptedSoftKeyboardEvent-ZmokQxo(Landroid/view/KeyEvent;)Z
    .locals 14

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->focusInvalidationManager:Landroidx/compose/ui/focus/FocusInvalidationManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/focus/FocusInvalidationManager;->hasPendingInvalidation()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const-string p1, "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated."

    .line 11
    .line 12
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return v1

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->rootFocusNode:Landroidx/compose/ui/focus/FocusTargetNode;

    .line 19
    .line 20
    invoke-static {v0}, Landroidx/compose/ui/focus/FocusTraversalKt;->findActiveFocusNode(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/focus/FocusTargetNode;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v2, "visitAncestors called on an unattached node"

    .line 25
    .line 26
    const/high16 v3, 0x20000

    .line 27
    .line 28
    const/16 v4, 0x10

    .line 29
    .line 30
    const/4 v5, 0x0

    .line 31
    const/4 v6, 0x1

    .line 32
    if-eqz v0, :cond_d

    .line 33
    .line 34
    invoke-static {v3}, Landroidx/compose/ui/node/NodeKind;->constructor-impl(I)I

    .line 35
    .line 36
    .line 37
    move-result v7

    .line 38
    invoke-interface {v0}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 39
    .line 40
    .line 41
    move-result-object v8

    .line 42
    invoke-virtual {v8}, Landroidx/compose/ui/Modifier$Node;->isAttached()Z

    .line 43
    .line 44
    .line 45
    move-result v8

    .line 46
    if-nez v8, :cond_1

    .line 47
    .line 48
    invoke-static {v2}, Landroidx/compose/ui/internal/InlineClassHelperKt;->throwIllegalStateException(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    invoke-interface {v0}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    invoke-static {v0}, Landroidx/compose/ui/node/DelegatableNodeKt;->requireLayoutNode(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/node/LayoutNode;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    :goto_0
    if-eqz v0, :cond_c

    .line 60
    .line 61
    invoke-static {v0}, Landroidx/compose/foundation/b;->i(Landroidx/compose/ui/node/LayoutNode;)I

    .line 62
    .line 63
    .line 64
    move-result v9

    .line 65
    and-int/2addr v9, v7

    .line 66
    if-eqz v9, :cond_a

    .line 67
    .line 68
    :goto_1
    if-eqz v8, :cond_a

    .line 69
    .line 70
    invoke-virtual {v8}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 71
    .line 72
    .line 73
    move-result v9

    .line 74
    and-int/2addr v9, v7

    .line 75
    if-eqz v9, :cond_9

    .line 76
    .line 77
    move-object v10, v5

    .line 78
    move-object v9, v8

    .line 79
    :goto_2
    if-eqz v9, :cond_9

    .line 80
    .line 81
    instance-of v11, v9, Landroidx/compose/ui/input/key/SoftKeyboardInterceptionModifierNode;

    .line 82
    .line 83
    if-eqz v11, :cond_2

    .line 84
    .line 85
    goto :goto_5

    .line 86
    :cond_2
    invoke-virtual {v9}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 87
    .line 88
    .line 89
    move-result v11

    .line 90
    and-int/2addr v11, v7

    .line 91
    if-eqz v11, :cond_8

    .line 92
    .line 93
    instance-of v11, v9, Landroidx/compose/ui/node/DelegatingNode;

    .line 94
    .line 95
    if-eqz v11, :cond_8

    .line 96
    .line 97
    move-object v11, v9

    .line 98
    check-cast v11, Landroidx/compose/ui/node/DelegatingNode;

    .line 99
    .line 100
    invoke-virtual {v11}, Landroidx/compose/ui/node/DelegatingNode;->getDelegate$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 101
    .line 102
    .line 103
    move-result-object v11

    .line 104
    move v12, v1

    .line 105
    :goto_3
    if-eqz v11, :cond_7

    .line 106
    .line 107
    invoke-virtual {v11}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 108
    .line 109
    .line 110
    move-result v13

    .line 111
    and-int/2addr v13, v7

    .line 112
    if-eqz v13, :cond_6

    .line 113
    .line 114
    add-int/lit8 v12, v12, 0x1

    .line 115
    .line 116
    if-ne v12, v6, :cond_3

    .line 117
    .line 118
    move-object v9, v11

    .line 119
    goto :goto_4

    .line 120
    :cond_3
    if-nez v10, :cond_4

    .line 121
    .line 122
    new-instance v10, Landroidx/compose/runtime/collection/MutableVector;

    .line 123
    .line 124
    new-array v13, v4, [Landroidx/compose/ui/Modifier$Node;

    .line 125
    .line 126
    invoke-direct {v10, v13, v1}, Landroidx/compose/runtime/collection/MutableVector;-><init>([Ljava/lang/Object;I)V

    .line 127
    .line 128
    .line 129
    :cond_4
    if-eqz v9, :cond_5

    .line 130
    .line 131
    invoke-virtual {v10, v9}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-object v9, v5

    .line 135
    :cond_5
    invoke-virtual {v10, v11}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    :cond_6
    :goto_4
    invoke-virtual {v11}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 139
    .line 140
    .line 141
    move-result-object v11

    .line 142
    goto :goto_3

    .line 143
    :cond_7
    if-ne v12, v6, :cond_8

    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_8
    invoke-static {v10}, Landroidx/compose/ui/node/DelegatableNodeKt;->access$pop(Landroidx/compose/runtime/collection/MutableVector;)Landroidx/compose/ui/Modifier$Node;

    .line 147
    .line 148
    .line 149
    move-result-object v9

    .line 150
    goto :goto_2

    .line 151
    :cond_9
    invoke-virtual {v8}, Landroidx/compose/ui/Modifier$Node;->getParent$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 152
    .line 153
    .line 154
    move-result-object v8

    .line 155
    goto :goto_1

    .line 156
    :cond_a
    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->getParent$ui_release()Landroidx/compose/ui/node/LayoutNode;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    if-eqz v0, :cond_b

    .line 161
    .line 162
    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->getNodes$ui_release()Landroidx/compose/ui/node/NodeChain;

    .line 163
    .line 164
    .line 165
    move-result-object v8

    .line 166
    if-eqz v8, :cond_b

    .line 167
    .line 168
    invoke-virtual {v8}, Landroidx/compose/ui/node/NodeChain;->getTail$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 169
    .line 170
    .line 171
    move-result-object v8

    .line 172
    goto :goto_0

    .line 173
    :cond_b
    move-object v8, v5

    .line 174
    goto :goto_0

    .line 175
    :cond_c
    move-object v9, v5

    .line 176
    :goto_5
    check-cast v9, Landroidx/compose/ui/input/key/SoftKeyboardInterceptionModifierNode;

    .line 177
    .line 178
    goto :goto_6

    .line 179
    :cond_d
    move-object v9, v5

    .line 180
    :goto_6
    if-eqz v9, :cond_2f

    .line 181
    .line 182
    invoke-static {v3}, Landroidx/compose/ui/node/NodeKind;->constructor-impl(I)I

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    invoke-interface {v9}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    invoke-virtual {v3}, Landroidx/compose/ui/Modifier$Node;->isAttached()Z

    .line 191
    .line 192
    .line 193
    move-result v3

    .line 194
    if-nez v3, :cond_e

    .line 195
    .line 196
    invoke-static {v2}, Landroidx/compose/ui/internal/InlineClassHelperKt;->throwIllegalStateException(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    :cond_e
    invoke-interface {v9}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    invoke-virtual {v2}, Landroidx/compose/ui/Modifier$Node;->getParent$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    invoke-static {v9}, Landroidx/compose/ui/node/DelegatableNodeKt;->requireLayoutNode(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/node/LayoutNode;

    .line 208
    .line 209
    .line 210
    move-result-object v3

    .line 211
    move-object v7, v5

    .line 212
    :goto_7
    if-eqz v3, :cond_1a

    .line 213
    .line 214
    invoke-static {v3}, Landroidx/compose/foundation/b;->i(Landroidx/compose/ui/node/LayoutNode;)I

    .line 215
    .line 216
    .line 217
    move-result v8

    .line 218
    and-int/2addr v8, v0

    .line 219
    if-eqz v8, :cond_18

    .line 220
    .line 221
    :goto_8
    if-eqz v2, :cond_18

    .line 222
    .line 223
    invoke-virtual {v2}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 224
    .line 225
    .line 226
    move-result v8

    .line 227
    and-int/2addr v8, v0

    .line 228
    if-eqz v8, :cond_17

    .line 229
    .line 230
    move-object v8, v2

    .line 231
    move-object v10, v5

    .line 232
    :goto_9
    if-eqz v8, :cond_17

    .line 233
    .line 234
    instance-of v11, v8, Landroidx/compose/ui/input/key/SoftKeyboardInterceptionModifierNode;

    .line 235
    .line 236
    if-eqz v11, :cond_10

    .line 237
    .line 238
    if-nez v7, :cond_f

    .line 239
    .line 240
    new-instance v7, Ljava/util/ArrayList;

    .line 241
    .line 242
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 243
    .line 244
    .line 245
    :cond_f
    invoke-interface {v7, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    goto :goto_c

    .line 249
    :cond_10
    invoke-virtual {v8}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 250
    .line 251
    .line 252
    move-result v11

    .line 253
    and-int/2addr v11, v0

    .line 254
    if-eqz v11, :cond_16

    .line 255
    .line 256
    instance-of v11, v8, Landroidx/compose/ui/node/DelegatingNode;

    .line 257
    .line 258
    if-eqz v11, :cond_16

    .line 259
    .line 260
    move-object v11, v8

    .line 261
    check-cast v11, Landroidx/compose/ui/node/DelegatingNode;

    .line 262
    .line 263
    invoke-virtual {v11}, Landroidx/compose/ui/node/DelegatingNode;->getDelegate$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 264
    .line 265
    .line 266
    move-result-object v11

    .line 267
    move v12, v1

    .line 268
    :goto_a
    if-eqz v11, :cond_15

    .line 269
    .line 270
    invoke-virtual {v11}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 271
    .line 272
    .line 273
    move-result v13

    .line 274
    and-int/2addr v13, v0

    .line 275
    if-eqz v13, :cond_14

    .line 276
    .line 277
    add-int/lit8 v12, v12, 0x1

    .line 278
    .line 279
    if-ne v12, v6, :cond_11

    .line 280
    .line 281
    move-object v8, v11

    .line 282
    goto :goto_b

    .line 283
    :cond_11
    if-nez v10, :cond_12

    .line 284
    .line 285
    new-instance v10, Landroidx/compose/runtime/collection/MutableVector;

    .line 286
    .line 287
    new-array v13, v4, [Landroidx/compose/ui/Modifier$Node;

    .line 288
    .line 289
    invoke-direct {v10, v13, v1}, Landroidx/compose/runtime/collection/MutableVector;-><init>([Ljava/lang/Object;I)V

    .line 290
    .line 291
    .line 292
    :cond_12
    if-eqz v8, :cond_13

    .line 293
    .line 294
    invoke-virtual {v10, v8}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 295
    .line 296
    .line 297
    move-object v8, v5

    .line 298
    :cond_13
    invoke-virtual {v10, v11}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    :cond_14
    :goto_b
    invoke-virtual {v11}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 302
    .line 303
    .line 304
    move-result-object v11

    .line 305
    goto :goto_a

    .line 306
    :cond_15
    if-ne v12, v6, :cond_16

    .line 307
    .line 308
    goto :goto_9

    .line 309
    :cond_16
    :goto_c
    invoke-static {v10}, Landroidx/compose/ui/node/DelegatableNodeKt;->access$pop(Landroidx/compose/runtime/collection/MutableVector;)Landroidx/compose/ui/Modifier$Node;

    .line 310
    .line 311
    .line 312
    move-result-object v8

    .line 313
    goto :goto_9

    .line 314
    :cond_17
    invoke-virtual {v2}, Landroidx/compose/ui/Modifier$Node;->getParent$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 315
    .line 316
    .line 317
    move-result-object v2

    .line 318
    goto :goto_8

    .line 319
    :cond_18
    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->getParent$ui_release()Landroidx/compose/ui/node/LayoutNode;

    .line 320
    .line 321
    .line 322
    move-result-object v3

    .line 323
    if-eqz v3, :cond_19

    .line 324
    .line 325
    invoke-virtual {v3}, Landroidx/compose/ui/node/LayoutNode;->getNodes$ui_release()Landroidx/compose/ui/node/NodeChain;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    if-eqz v2, :cond_19

    .line 330
    .line 331
    invoke-virtual {v2}, Landroidx/compose/ui/node/NodeChain;->getTail$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 332
    .line 333
    .line 334
    move-result-object v2

    .line 335
    goto :goto_7

    .line 336
    :cond_19
    move-object v2, v5

    .line 337
    goto :goto_7

    .line 338
    :cond_1a
    if-eqz v7, :cond_1d

    .line 339
    .line 340
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 341
    .line 342
    .line 343
    move-result v2

    .line 344
    add-int/lit8 v2, v2, -0x1

    .line 345
    .line 346
    if-ltz v2, :cond_1d

    .line 347
    .line 348
    :goto_d
    add-int/lit8 v3, v2, -0x1

    .line 349
    .line 350
    invoke-interface {v7, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v2

    .line 354
    check-cast v2, Landroidx/compose/ui/input/key/SoftKeyboardInterceptionModifierNode;

    .line 355
    .line 356
    invoke-interface {v2, p1}, Landroidx/compose/ui/input/key/SoftKeyboardInterceptionModifierNode;->onPreInterceptKeyBeforeSoftKeyboard-ZmokQxo(Landroid/view/KeyEvent;)Z

    .line 357
    .line 358
    .line 359
    move-result v2

    .line 360
    if-eqz v2, :cond_1b

    .line 361
    .line 362
    return v6

    .line 363
    :cond_1b
    if-gez v3, :cond_1c

    .line 364
    .line 365
    goto :goto_e

    .line 366
    :cond_1c
    move v2, v3

    .line 367
    goto :goto_d

    .line 368
    :cond_1d
    :goto_e
    invoke-interface {v9}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 369
    .line 370
    .line 371
    move-result-object v2

    .line 372
    move-object v3, v5

    .line 373
    :goto_f
    if-eqz v2, :cond_25

    .line 374
    .line 375
    instance-of v8, v2, Landroidx/compose/ui/input/key/SoftKeyboardInterceptionModifierNode;

    .line 376
    .line 377
    if-eqz v8, :cond_1e

    .line 378
    .line 379
    check-cast v2, Landroidx/compose/ui/input/key/SoftKeyboardInterceptionModifierNode;

    .line 380
    .line 381
    invoke-interface {v2, p1}, Landroidx/compose/ui/input/key/SoftKeyboardInterceptionModifierNode;->onPreInterceptKeyBeforeSoftKeyboard-ZmokQxo(Landroid/view/KeyEvent;)Z

    .line 382
    .line 383
    .line 384
    move-result v2

    .line 385
    if-eqz v2, :cond_24

    .line 386
    .line 387
    return v6

    .line 388
    :cond_1e
    invoke-virtual {v2}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 389
    .line 390
    .line 391
    move-result v8

    .line 392
    and-int/2addr v8, v0

    .line 393
    if-eqz v8, :cond_24

    .line 394
    .line 395
    instance-of v8, v2, Landroidx/compose/ui/node/DelegatingNode;

    .line 396
    .line 397
    if-eqz v8, :cond_24

    .line 398
    .line 399
    move-object v8, v2

    .line 400
    check-cast v8, Landroidx/compose/ui/node/DelegatingNode;

    .line 401
    .line 402
    invoke-virtual {v8}, Landroidx/compose/ui/node/DelegatingNode;->getDelegate$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 403
    .line 404
    .line 405
    move-result-object v8

    .line 406
    move v10, v1

    .line 407
    :goto_10
    if-eqz v8, :cond_23

    .line 408
    .line 409
    invoke-virtual {v8}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 410
    .line 411
    .line 412
    move-result v11

    .line 413
    and-int/2addr v11, v0

    .line 414
    if-eqz v11, :cond_22

    .line 415
    .line 416
    add-int/lit8 v10, v10, 0x1

    .line 417
    .line 418
    if-ne v10, v6, :cond_1f

    .line 419
    .line 420
    move-object v2, v8

    .line 421
    goto :goto_11

    .line 422
    :cond_1f
    if-nez v3, :cond_20

    .line 423
    .line 424
    new-instance v3, Landroidx/compose/runtime/collection/MutableVector;

    .line 425
    .line 426
    new-array v11, v4, [Landroidx/compose/ui/Modifier$Node;

    .line 427
    .line 428
    invoke-direct {v3, v11, v1}, Landroidx/compose/runtime/collection/MutableVector;-><init>([Ljava/lang/Object;I)V

    .line 429
    .line 430
    .line 431
    :cond_20
    if-eqz v2, :cond_21

    .line 432
    .line 433
    invoke-virtual {v3, v2}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 434
    .line 435
    .line 436
    move-object v2, v5

    .line 437
    :cond_21
    invoke-virtual {v3, v8}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 438
    .line 439
    .line 440
    :cond_22
    :goto_11
    invoke-virtual {v8}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 441
    .line 442
    .line 443
    move-result-object v8

    .line 444
    goto :goto_10

    .line 445
    :cond_23
    if-ne v10, v6, :cond_24

    .line 446
    .line 447
    goto :goto_f

    .line 448
    :cond_24
    invoke-static {v3}, Landroidx/compose/ui/node/DelegatableNodeKt;->access$pop(Landroidx/compose/runtime/collection/MutableVector;)Landroidx/compose/ui/Modifier$Node;

    .line 449
    .line 450
    .line 451
    move-result-object v2

    .line 452
    goto :goto_f

    .line 453
    :cond_25
    invoke-interface {v9}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 454
    .line 455
    .line 456
    move-result-object v2

    .line 457
    move-object v3, v5

    .line 458
    :goto_12
    if-eqz v2, :cond_2d

    .line 459
    .line 460
    instance-of v8, v2, Landroidx/compose/ui/input/key/SoftKeyboardInterceptionModifierNode;

    .line 461
    .line 462
    if-eqz v8, :cond_26

    .line 463
    .line 464
    check-cast v2, Landroidx/compose/ui/input/key/SoftKeyboardInterceptionModifierNode;

    .line 465
    .line 466
    invoke-interface {v2, p1}, Landroidx/compose/ui/input/key/SoftKeyboardInterceptionModifierNode;->onInterceptKeyBeforeSoftKeyboard-ZmokQxo(Landroid/view/KeyEvent;)Z

    .line 467
    .line 468
    .line 469
    move-result v2

    .line 470
    if-eqz v2, :cond_2c

    .line 471
    .line 472
    return v6

    .line 473
    :cond_26
    invoke-virtual {v2}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 474
    .line 475
    .line 476
    move-result v8

    .line 477
    and-int/2addr v8, v0

    .line 478
    if-eqz v8, :cond_2c

    .line 479
    .line 480
    instance-of v8, v2, Landroidx/compose/ui/node/DelegatingNode;

    .line 481
    .line 482
    if-eqz v8, :cond_2c

    .line 483
    .line 484
    move-object v8, v2

    .line 485
    check-cast v8, Landroidx/compose/ui/node/DelegatingNode;

    .line 486
    .line 487
    invoke-virtual {v8}, Landroidx/compose/ui/node/DelegatingNode;->getDelegate$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 488
    .line 489
    .line 490
    move-result-object v8

    .line 491
    move v9, v1

    .line 492
    :goto_13
    if-eqz v8, :cond_2b

    .line 493
    .line 494
    invoke-virtual {v8}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 495
    .line 496
    .line 497
    move-result v10

    .line 498
    and-int/2addr v10, v0

    .line 499
    if-eqz v10, :cond_2a

    .line 500
    .line 501
    add-int/lit8 v9, v9, 0x1

    .line 502
    .line 503
    if-ne v9, v6, :cond_27

    .line 504
    .line 505
    move-object v2, v8

    .line 506
    goto :goto_14

    .line 507
    :cond_27
    if-nez v3, :cond_28

    .line 508
    .line 509
    new-instance v3, Landroidx/compose/runtime/collection/MutableVector;

    .line 510
    .line 511
    new-array v10, v4, [Landroidx/compose/ui/Modifier$Node;

    .line 512
    .line 513
    invoke-direct {v3, v10, v1}, Landroidx/compose/runtime/collection/MutableVector;-><init>([Ljava/lang/Object;I)V

    .line 514
    .line 515
    .line 516
    :cond_28
    if-eqz v2, :cond_29

    .line 517
    .line 518
    invoke-virtual {v3, v2}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 519
    .line 520
    .line 521
    move-object v2, v5

    .line 522
    :cond_29
    invoke-virtual {v3, v8}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 523
    .line 524
    .line 525
    :cond_2a
    :goto_14
    invoke-virtual {v8}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 526
    .line 527
    .line 528
    move-result-object v8

    .line 529
    goto :goto_13

    .line 530
    :cond_2b
    if-ne v9, v6, :cond_2c

    .line 531
    .line 532
    goto :goto_12

    .line 533
    :cond_2c
    invoke-static {v3}, Landroidx/compose/ui/node/DelegatableNodeKt;->access$pop(Landroidx/compose/runtime/collection/MutableVector;)Landroidx/compose/ui/Modifier$Node;

    .line 534
    .line 535
    .line 536
    move-result-object v2

    .line 537
    goto :goto_12

    .line 538
    :cond_2d
    if-eqz v7, :cond_2f

    .line 539
    .line 540
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 541
    .line 542
    .line 543
    move-result v0

    .line 544
    move v2, v1

    .line 545
    :goto_15
    if-ge v2, v0, :cond_2f

    .line 546
    .line 547
    invoke-interface {v7, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 548
    .line 549
    .line 550
    move-result-object v3

    .line 551
    check-cast v3, Landroidx/compose/ui/input/key/SoftKeyboardInterceptionModifierNode;

    .line 552
    .line 553
    invoke-interface {v3, p1}, Landroidx/compose/ui/input/key/SoftKeyboardInterceptionModifierNode;->onInterceptKeyBeforeSoftKeyboard-ZmokQxo(Landroid/view/KeyEvent;)Z

    .line 554
    .line 555
    .line 556
    move-result v3

    .line 557
    if-eqz v3, :cond_2e

    .line 558
    .line 559
    return v6

    .line 560
    :cond_2e
    add-int/lit8 v2, v2, 0x1

    .line 561
    .line 562
    goto :goto_15

    .line 563
    :cond_2f
    return v1
.end method

.method public dispatchKeyEvent-YhN2O0w(Landroid/view/KeyEvent;Ls9/a;)Z
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/KeyEvent;",
            "Ls9/a;",
            ")Z"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const-string v2, "FocusOwnerImpl:dispatchKeyEvent"

    .line 6
    .line 7
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :try_start_0
    iget-object v2, v1, Landroidx/compose/ui/focus/FocusOwnerImpl;->focusInvalidationManager:Landroidx/compose/ui/focus/FocusInvalidationManager;

    .line 11
    .line 12
    invoke-virtual {v2}, Landroidx/compose/ui/focus/FocusInvalidationManager;->hasPendingInvalidation()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x0

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    const-string v0, "FocusRelatedWarning: Dispatching key event while focus system is invalidated."

    .line 20
    .line 21
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 22
    .line 23
    invoke-virtual {v2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 27
    .line 28
    .line 29
    return v3

    .line 30
    :catchall_0
    move-exception v0

    .line 31
    goto/16 :goto_1c

    .line 32
    .line 33
    :cond_0
    :try_start_1
    invoke-direct/range {p0 .. p1}, Landroidx/compose/ui/focus/FocusOwnerImpl;->validateKeyEvent-ZmokQxo(Landroid/view/KeyEvent;)Z

    .line 34
    .line 35
    .line 36
    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    if-nez v2, :cond_1

    .line 38
    .line 39
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 40
    .line 41
    .line 42
    return v3

    .line 43
    :cond_1
    :try_start_2
    invoke-direct {v1}, Landroidx/compose/ui/focus/FocusOwnerImpl;->findFocusTargetNode()Landroidx/compose/ui/focus/FocusTargetNode;

    .line 44
    .line 45
    .line 46
    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 47
    const-string v4, "visitAncestors called on an unattached node"

    .line 48
    .line 49
    const/16 v5, 0x2000

    .line 50
    .line 51
    const/16 v6, 0x10

    .line 52
    .line 53
    const/4 v7, 0x0

    .line 54
    const/4 v8, 0x1

    .line 55
    if-eqz v2, :cond_2

    .line 56
    .line 57
    :try_start_3
    invoke-direct {v1, v2}, Landroidx/compose/ui/focus/FocusOwnerImpl;->lastLocalKeyInputNode(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/Modifier$Node;

    .line 58
    .line 59
    .line 60
    move-result-object v9

    .line 61
    if-nez v9, :cond_1d

    .line 62
    .line 63
    :cond_2
    if-eqz v2, :cond_f

    .line 64
    .line 65
    invoke-static {v5}, Landroidx/compose/ui/node/NodeKind;->constructor-impl(I)I

    .line 66
    .line 67
    .line 68
    move-result v9

    .line 69
    invoke-interface {v2}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 70
    .line 71
    .line 72
    move-result-object v10

    .line 73
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->isAttached()Z

    .line 74
    .line 75
    .line 76
    move-result v10

    .line 77
    if-nez v10, :cond_3

    .line 78
    .line 79
    invoke-static {v4}, Landroidx/compose/ui/internal/InlineClassHelperKt;->throwIllegalStateException(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    :cond_3
    invoke-interface {v2}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 83
    .line 84
    .line 85
    move-result-object v10

    .line 86
    invoke-static {v2}, Landroidx/compose/ui/node/DelegatableNodeKt;->requireLayoutNode(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/node/LayoutNode;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    :goto_0
    if-eqz v2, :cond_e

    .line 91
    .line 92
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->getNodes$ui_release()Landroidx/compose/ui/node/NodeChain;

    .line 93
    .line 94
    .line 95
    move-result-object v11

    .line 96
    invoke-virtual {v11}, Landroidx/compose/ui/node/NodeChain;->getHead$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 97
    .line 98
    .line 99
    move-result-object v11

    .line 100
    invoke-virtual {v11}, Landroidx/compose/ui/Modifier$Node;->getAggregateChildKindSet$ui_release()I

    .line 101
    .line 102
    .line 103
    move-result v11

    .line 104
    and-int/2addr v11, v9

    .line 105
    if-eqz v11, :cond_c

    .line 106
    .line 107
    :goto_1
    if-eqz v10, :cond_c

    .line 108
    .line 109
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 110
    .line 111
    .line 112
    move-result v11

    .line 113
    and-int/2addr v11, v9

    .line 114
    if-eqz v11, :cond_b

    .line 115
    .line 116
    move-object v12, v7

    .line 117
    move-object v11, v10

    .line 118
    :goto_2
    if-eqz v11, :cond_b

    .line 119
    .line 120
    instance-of v13, v11, Landroidx/compose/ui/input/key/KeyInputModifierNode;

    .line 121
    .line 122
    if-eqz v13, :cond_4

    .line 123
    .line 124
    goto :goto_5

    .line 125
    :cond_4
    invoke-virtual {v11}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 126
    .line 127
    .line 128
    move-result v13

    .line 129
    and-int/2addr v13, v9

    .line 130
    if-eqz v13, :cond_a

    .line 131
    .line 132
    instance-of v13, v11, Landroidx/compose/ui/node/DelegatingNode;

    .line 133
    .line 134
    if-eqz v13, :cond_a

    .line 135
    .line 136
    move-object v13, v11

    .line 137
    check-cast v13, Landroidx/compose/ui/node/DelegatingNode;

    .line 138
    .line 139
    invoke-virtual {v13}, Landroidx/compose/ui/node/DelegatingNode;->getDelegate$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 140
    .line 141
    .line 142
    move-result-object v13

    .line 143
    move v14, v3

    .line 144
    :goto_3
    if-eqz v13, :cond_9

    .line 145
    .line 146
    invoke-virtual {v13}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 147
    .line 148
    .line 149
    move-result v15

    .line 150
    and-int/2addr v15, v9

    .line 151
    if-eqz v15, :cond_8

    .line 152
    .line 153
    add-int/lit8 v14, v14, 0x1

    .line 154
    .line 155
    if-ne v14, v8, :cond_5

    .line 156
    .line 157
    move-object v11, v13

    .line 158
    goto :goto_4

    .line 159
    :cond_5
    if-nez v12, :cond_6

    .line 160
    .line 161
    new-instance v12, Landroidx/compose/runtime/collection/MutableVector;

    .line 162
    .line 163
    new-array v15, v6, [Landroidx/compose/ui/Modifier$Node;

    .line 164
    .line 165
    invoke-direct {v12, v15, v3}, Landroidx/compose/runtime/collection/MutableVector;-><init>([Ljava/lang/Object;I)V

    .line 166
    .line 167
    .line 168
    :cond_6
    if-eqz v11, :cond_7

    .line 169
    .line 170
    invoke-virtual {v12, v11}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-object v11, v7

    .line 174
    :cond_7
    invoke-virtual {v12, v13}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    :cond_8
    :goto_4
    invoke-virtual {v13}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 178
    .line 179
    .line 180
    move-result-object v13

    .line 181
    goto :goto_3

    .line 182
    :cond_9
    if-ne v14, v8, :cond_a

    .line 183
    .line 184
    goto :goto_2

    .line 185
    :cond_a
    invoke-static {v12}, Landroidx/compose/ui/node/DelegatableNodeKt;->access$pop(Landroidx/compose/runtime/collection/MutableVector;)Landroidx/compose/ui/Modifier$Node;

    .line 186
    .line 187
    .line 188
    move-result-object v11

    .line 189
    goto :goto_2

    .line 190
    :cond_b
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->getParent$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 191
    .line 192
    .line 193
    move-result-object v10

    .line 194
    goto :goto_1

    .line 195
    :cond_c
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->getParent$ui_release()Landroidx/compose/ui/node/LayoutNode;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    if-eqz v2, :cond_d

    .line 200
    .line 201
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->getNodes$ui_release()Landroidx/compose/ui/node/NodeChain;

    .line 202
    .line 203
    .line 204
    move-result-object v10

    .line 205
    if-eqz v10, :cond_d

    .line 206
    .line 207
    invoke-virtual {v10}, Landroidx/compose/ui/node/NodeChain;->getTail$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 208
    .line 209
    .line 210
    move-result-object v10

    .line 211
    goto :goto_0

    .line 212
    :cond_d
    move-object v10, v7

    .line 213
    goto :goto_0

    .line 214
    :cond_e
    move-object v11, v7

    .line 215
    :goto_5
    check-cast v11, Landroidx/compose/ui/input/key/KeyInputModifierNode;

    .line 216
    .line 217
    if-eqz v11, :cond_f

    .line 218
    .line 219
    invoke-interface {v11}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 220
    .line 221
    .line 222
    move-result-object v9

    .line 223
    goto/16 :goto_c

    .line 224
    .line 225
    :cond_f
    iget-object v2, v1, Landroidx/compose/ui/focus/FocusOwnerImpl;->rootFocusNode:Landroidx/compose/ui/focus/FocusTargetNode;

    .line 226
    .line 227
    invoke-static {v5}, Landroidx/compose/ui/node/NodeKind;->constructor-impl(I)I

    .line 228
    .line 229
    .line 230
    move-result v9

    .line 231
    invoke-interface {v2}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 232
    .line 233
    .line 234
    move-result-object v10

    .line 235
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->isAttached()Z

    .line 236
    .line 237
    .line 238
    move-result v10

    .line 239
    if-nez v10, :cond_10

    .line 240
    .line 241
    invoke-static {v4}, Landroidx/compose/ui/internal/InlineClassHelperKt;->throwIllegalStateException(Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    :cond_10
    invoke-interface {v2}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 245
    .line 246
    .line 247
    move-result-object v10

    .line 248
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->getParent$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 249
    .line 250
    .line 251
    move-result-object v10

    .line 252
    invoke-static {v2}, Landroidx/compose/ui/node/DelegatableNodeKt;->requireLayoutNode(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/node/LayoutNode;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    :goto_6
    if-eqz v2, :cond_1b

    .line 257
    .line 258
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->getNodes$ui_release()Landroidx/compose/ui/node/NodeChain;

    .line 259
    .line 260
    .line 261
    move-result-object v11

    .line 262
    invoke-virtual {v11}, Landroidx/compose/ui/node/NodeChain;->getHead$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 263
    .line 264
    .line 265
    move-result-object v11

    .line 266
    invoke-virtual {v11}, Landroidx/compose/ui/Modifier$Node;->getAggregateChildKindSet$ui_release()I

    .line 267
    .line 268
    .line 269
    move-result v11

    .line 270
    and-int/2addr v11, v9

    .line 271
    if-eqz v11, :cond_19

    .line 272
    .line 273
    :goto_7
    if-eqz v10, :cond_19

    .line 274
    .line 275
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 276
    .line 277
    .line 278
    move-result v11

    .line 279
    and-int/2addr v11, v9

    .line 280
    if-eqz v11, :cond_18

    .line 281
    .line 282
    move-object v12, v7

    .line 283
    move-object v11, v10

    .line 284
    :goto_8
    if-eqz v11, :cond_18

    .line 285
    .line 286
    instance-of v13, v11, Landroidx/compose/ui/input/key/KeyInputModifierNode;

    .line 287
    .line 288
    if-eqz v13, :cond_11

    .line 289
    .line 290
    goto :goto_b

    .line 291
    :cond_11
    invoke-virtual {v11}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 292
    .line 293
    .line 294
    move-result v13

    .line 295
    and-int/2addr v13, v9

    .line 296
    if-eqz v13, :cond_17

    .line 297
    .line 298
    instance-of v13, v11, Landroidx/compose/ui/node/DelegatingNode;

    .line 299
    .line 300
    if-eqz v13, :cond_17

    .line 301
    .line 302
    move-object v13, v11

    .line 303
    check-cast v13, Landroidx/compose/ui/node/DelegatingNode;

    .line 304
    .line 305
    invoke-virtual {v13}, Landroidx/compose/ui/node/DelegatingNode;->getDelegate$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 306
    .line 307
    .line 308
    move-result-object v13

    .line 309
    move v14, v3

    .line 310
    :goto_9
    if-eqz v13, :cond_16

    .line 311
    .line 312
    invoke-virtual {v13}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 313
    .line 314
    .line 315
    move-result v15

    .line 316
    and-int/2addr v15, v9

    .line 317
    if-eqz v15, :cond_15

    .line 318
    .line 319
    add-int/lit8 v14, v14, 0x1

    .line 320
    .line 321
    if-ne v14, v8, :cond_12

    .line 322
    .line 323
    move-object v11, v13

    .line 324
    goto :goto_a

    .line 325
    :cond_12
    if-nez v12, :cond_13

    .line 326
    .line 327
    new-instance v12, Landroidx/compose/runtime/collection/MutableVector;

    .line 328
    .line 329
    new-array v15, v6, [Landroidx/compose/ui/Modifier$Node;

    .line 330
    .line 331
    invoke-direct {v12, v15, v3}, Landroidx/compose/runtime/collection/MutableVector;-><init>([Ljava/lang/Object;I)V

    .line 332
    .line 333
    .line 334
    :cond_13
    if-eqz v11, :cond_14

    .line 335
    .line 336
    invoke-virtual {v12, v11}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    move-object v11, v7

    .line 340
    :cond_14
    invoke-virtual {v12, v13}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    :cond_15
    :goto_a
    invoke-virtual {v13}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 344
    .line 345
    .line 346
    move-result-object v13

    .line 347
    goto :goto_9

    .line 348
    :cond_16
    if-ne v14, v8, :cond_17

    .line 349
    .line 350
    goto :goto_8

    .line 351
    :cond_17
    invoke-static {v12}, Landroidx/compose/ui/node/DelegatableNodeKt;->access$pop(Landroidx/compose/runtime/collection/MutableVector;)Landroidx/compose/ui/Modifier$Node;

    .line 352
    .line 353
    .line 354
    move-result-object v11

    .line 355
    goto :goto_8

    .line 356
    :cond_18
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->getParent$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 357
    .line 358
    .line 359
    move-result-object v10

    .line 360
    goto :goto_7

    .line 361
    :cond_19
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->getParent$ui_release()Landroidx/compose/ui/node/LayoutNode;

    .line 362
    .line 363
    .line 364
    move-result-object v2

    .line 365
    if-eqz v2, :cond_1a

    .line 366
    .line 367
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->getNodes$ui_release()Landroidx/compose/ui/node/NodeChain;

    .line 368
    .line 369
    .line 370
    move-result-object v10

    .line 371
    if-eqz v10, :cond_1a

    .line 372
    .line 373
    invoke-virtual {v10}, Landroidx/compose/ui/node/NodeChain;->getTail$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 374
    .line 375
    .line 376
    move-result-object v10

    .line 377
    goto :goto_6

    .line 378
    :cond_1a
    move-object v10, v7

    .line 379
    goto :goto_6

    .line 380
    :cond_1b
    move-object v11, v7

    .line 381
    :goto_b
    check-cast v11, Landroidx/compose/ui/input/key/KeyInputModifierNode;

    .line 382
    .line 383
    if-eqz v11, :cond_1c

    .line 384
    .line 385
    invoke-interface {v11}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 386
    .line 387
    .line 388
    move-result-object v9

    .line 389
    goto :goto_c

    .line 390
    :cond_1c
    move-object v9, v7

    .line 391
    :cond_1d
    :goto_c
    if-eqz v9, :cond_40

    .line 392
    .line 393
    invoke-static {v5}, Landroidx/compose/ui/node/NodeKind;->constructor-impl(I)I

    .line 394
    .line 395
    .line 396
    move-result v2

    .line 397
    invoke-interface {v9}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 398
    .line 399
    .line 400
    move-result-object v5

    .line 401
    invoke-virtual {v5}, Landroidx/compose/ui/Modifier$Node;->isAttached()Z

    .line 402
    .line 403
    .line 404
    move-result v5

    .line 405
    if-nez v5, :cond_1e

    .line 406
    .line 407
    invoke-static {v4}, Landroidx/compose/ui/internal/InlineClassHelperKt;->throwIllegalStateException(Ljava/lang/String;)V

    .line 408
    .line 409
    .line 410
    :cond_1e
    invoke-interface {v9}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 411
    .line 412
    .line 413
    move-result-object v4

    .line 414
    invoke-virtual {v4}, Landroidx/compose/ui/Modifier$Node;->getParent$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 415
    .line 416
    .line 417
    move-result-object v4

    .line 418
    invoke-static {v9}, Landroidx/compose/ui/node/DelegatableNodeKt;->requireLayoutNode(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/node/LayoutNode;

    .line 419
    .line 420
    .line 421
    move-result-object v5

    .line 422
    move-object v10, v7

    .line 423
    :goto_d
    if-eqz v5, :cond_2a

    .line 424
    .line 425
    invoke-virtual {v5}, Landroidx/compose/ui/node/LayoutNode;->getNodes$ui_release()Landroidx/compose/ui/node/NodeChain;

    .line 426
    .line 427
    .line 428
    move-result-object v11

    .line 429
    invoke-virtual {v11}, Landroidx/compose/ui/node/NodeChain;->getHead$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 430
    .line 431
    .line 432
    move-result-object v11

    .line 433
    invoke-virtual {v11}, Landroidx/compose/ui/Modifier$Node;->getAggregateChildKindSet$ui_release()I

    .line 434
    .line 435
    .line 436
    move-result v11

    .line 437
    and-int/2addr v11, v2

    .line 438
    if-eqz v11, :cond_28

    .line 439
    .line 440
    :goto_e
    if-eqz v4, :cond_28

    .line 441
    .line 442
    invoke-virtual {v4}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 443
    .line 444
    .line 445
    move-result v11

    .line 446
    and-int/2addr v11, v2

    .line 447
    if-eqz v11, :cond_27

    .line 448
    .line 449
    move-object v11, v4

    .line 450
    move-object v12, v7

    .line 451
    :goto_f
    if-eqz v11, :cond_27

    .line 452
    .line 453
    instance-of v13, v11, Landroidx/compose/ui/input/key/KeyInputModifierNode;

    .line 454
    .line 455
    if-eqz v13, :cond_20

    .line 456
    .line 457
    if-nez v10, :cond_1f

    .line 458
    .line 459
    new-instance v10, Ljava/util/ArrayList;

    .line 460
    .line 461
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 462
    .line 463
    .line 464
    :cond_1f
    invoke-interface {v10, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 465
    .line 466
    .line 467
    goto :goto_12

    .line 468
    :cond_20
    invoke-virtual {v11}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 469
    .line 470
    .line 471
    move-result v13

    .line 472
    and-int/2addr v13, v2

    .line 473
    if-eqz v13, :cond_26

    .line 474
    .line 475
    instance-of v13, v11, Landroidx/compose/ui/node/DelegatingNode;

    .line 476
    .line 477
    if-eqz v13, :cond_26

    .line 478
    .line 479
    move-object v13, v11

    .line 480
    check-cast v13, Landroidx/compose/ui/node/DelegatingNode;

    .line 481
    .line 482
    invoke-virtual {v13}, Landroidx/compose/ui/node/DelegatingNode;->getDelegate$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 483
    .line 484
    .line 485
    move-result-object v13

    .line 486
    move v14, v3

    .line 487
    :goto_10
    if-eqz v13, :cond_25

    .line 488
    .line 489
    invoke-virtual {v13}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 490
    .line 491
    .line 492
    move-result v15

    .line 493
    and-int/2addr v15, v2

    .line 494
    if-eqz v15, :cond_24

    .line 495
    .line 496
    add-int/lit8 v14, v14, 0x1

    .line 497
    .line 498
    if-ne v14, v8, :cond_21

    .line 499
    .line 500
    move-object v11, v13

    .line 501
    goto :goto_11

    .line 502
    :cond_21
    if-nez v12, :cond_22

    .line 503
    .line 504
    new-instance v12, Landroidx/compose/runtime/collection/MutableVector;

    .line 505
    .line 506
    new-array v15, v6, [Landroidx/compose/ui/Modifier$Node;

    .line 507
    .line 508
    invoke-direct {v12, v15, v3}, Landroidx/compose/runtime/collection/MutableVector;-><init>([Ljava/lang/Object;I)V

    .line 509
    .line 510
    .line 511
    :cond_22
    if-eqz v11, :cond_23

    .line 512
    .line 513
    invoke-virtual {v12, v11}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 514
    .line 515
    .line 516
    move-object v11, v7

    .line 517
    :cond_23
    invoke-virtual {v12, v13}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 518
    .line 519
    .line 520
    :cond_24
    :goto_11
    invoke-virtual {v13}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 521
    .line 522
    .line 523
    move-result-object v13

    .line 524
    goto :goto_10

    .line 525
    :cond_25
    if-ne v14, v8, :cond_26

    .line 526
    .line 527
    goto :goto_f

    .line 528
    :cond_26
    :goto_12
    invoke-static {v12}, Landroidx/compose/ui/node/DelegatableNodeKt;->access$pop(Landroidx/compose/runtime/collection/MutableVector;)Landroidx/compose/ui/Modifier$Node;

    .line 529
    .line 530
    .line 531
    move-result-object v11

    .line 532
    goto :goto_f

    .line 533
    :cond_27
    invoke-virtual {v4}, Landroidx/compose/ui/Modifier$Node;->getParent$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 534
    .line 535
    .line 536
    move-result-object v4

    .line 537
    goto :goto_e

    .line 538
    :cond_28
    invoke-virtual {v5}, Landroidx/compose/ui/node/LayoutNode;->getParent$ui_release()Landroidx/compose/ui/node/LayoutNode;

    .line 539
    .line 540
    .line 541
    move-result-object v5

    .line 542
    if-eqz v5, :cond_29

    .line 543
    .line 544
    invoke-virtual {v5}, Landroidx/compose/ui/node/LayoutNode;->getNodes$ui_release()Landroidx/compose/ui/node/NodeChain;

    .line 545
    .line 546
    .line 547
    move-result-object v4

    .line 548
    if-eqz v4, :cond_29

    .line 549
    .line 550
    invoke-virtual {v4}, Landroidx/compose/ui/node/NodeChain;->getTail$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 551
    .line 552
    .line 553
    move-result-object v4

    .line 554
    goto/16 :goto_d

    .line 555
    .line 556
    :cond_29
    move-object v4, v7

    .line 557
    goto/16 :goto_d

    .line 558
    .line 559
    :cond_2a
    if-eqz v10, :cond_2d

    .line 560
    .line 561
    invoke-interface {v10}, Ljava/util/Collection;->size()I

    .line 562
    .line 563
    .line 564
    move-result v4

    .line 565
    add-int/lit8 v4, v4, -0x1

    .line 566
    .line 567
    if-ltz v4, :cond_2d

    .line 568
    .line 569
    :goto_13
    add-int/lit8 v5, v4, -0x1

    .line 570
    .line 571
    invoke-interface {v10, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 572
    .line 573
    .line 574
    move-result-object v4

    .line 575
    check-cast v4, Landroidx/compose/ui/input/key/KeyInputModifierNode;

    .line 576
    .line 577
    invoke-interface {v4, v0}, Landroidx/compose/ui/input/key/KeyInputModifierNode;->onPreKeyEvent-ZmokQxo(Landroid/view/KeyEvent;)Z

    .line 578
    .line 579
    .line 580
    move-result v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 581
    if-eqz v4, :cond_2b

    .line 582
    .line 583
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 584
    .line 585
    .line 586
    return v8

    .line 587
    :cond_2b
    if-gez v5, :cond_2c

    .line 588
    .line 589
    goto :goto_14

    .line 590
    :cond_2c
    move v4, v5

    .line 591
    goto :goto_13

    .line 592
    :cond_2d
    :goto_14
    :try_start_4
    invoke-interface {v9}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 593
    .line 594
    .line 595
    move-result-object v4

    .line 596
    new-instance v5, Lkotlin/jvm/internal/l0;

    .line 597
    .line 598
    invoke-direct {v5}, Lkotlin/jvm/internal/l0;-><init>()V

    .line 599
    .line 600
    .line 601
    new-instance v11, Lkotlin/jvm/internal/l0;

    .line 602
    .line 603
    invoke-direct {v11}, Lkotlin/jvm/internal/l0;-><init>()V

    .line 604
    .line 605
    .line 606
    iput-object v4, v11, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 607
    .line 608
    :goto_15
    iget-object v4, v11, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 609
    .line 610
    if-eqz v4, :cond_35

    .line 611
    .line 612
    instance-of v12, v4, Landroidx/compose/ui/input/key/KeyInputModifierNode;

    .line 613
    .line 614
    if-eqz v12, :cond_2e

    .line 615
    .line 616
    check-cast v4, Landroidx/compose/ui/input/key/KeyInputModifierNode;

    .line 617
    .line 618
    invoke-interface {v4, v0}, Landroidx/compose/ui/input/key/KeyInputModifierNode;->onPreKeyEvent-ZmokQxo(Landroid/view/KeyEvent;)Z

    .line 619
    .line 620
    .line 621
    move-result v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 622
    if-eqz v4, :cond_34

    .line 623
    .line 624
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 625
    .line 626
    .line 627
    return v8

    .line 628
    :cond_2e
    :try_start_5
    check-cast v4, Landroidx/compose/ui/Modifier$Node;

    .line 629
    .line 630
    invoke-virtual {v4}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 631
    .line 632
    .line 633
    move-result v4

    .line 634
    and-int/2addr v4, v2

    .line 635
    if-eqz v4, :cond_34

    .line 636
    .line 637
    iget-object v4, v11, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 638
    .line 639
    instance-of v12, v4, Landroidx/compose/ui/node/DelegatingNode;

    .line 640
    .line 641
    if-eqz v12, :cond_34

    .line 642
    .line 643
    check-cast v4, Landroidx/compose/ui/node/DelegatingNode;

    .line 644
    .line 645
    invoke-virtual {v4}, Landroidx/compose/ui/node/DelegatingNode;->getDelegate$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 646
    .line 647
    .line 648
    move-result-object v4

    .line 649
    move v12, v3

    .line 650
    :goto_16
    if-eqz v4, :cond_33

    .line 651
    .line 652
    invoke-virtual {v4}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 653
    .line 654
    .line 655
    move-result v13

    .line 656
    and-int/2addr v13, v2

    .line 657
    if-eqz v13, :cond_32

    .line 658
    .line 659
    add-int/lit8 v12, v12, 0x1

    .line 660
    .line 661
    if-ne v12, v8, :cond_2f

    .line 662
    .line 663
    iput-object v4, v11, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 664
    .line 665
    goto :goto_17

    .line 666
    :cond_2f
    iget-object v13, v5, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 667
    .line 668
    check-cast v13, Landroidx/compose/runtime/collection/MutableVector;

    .line 669
    .line 670
    if-nez v13, :cond_30

    .line 671
    .line 672
    new-instance v13, Landroidx/compose/runtime/collection/MutableVector;

    .line 673
    .line 674
    new-array v14, v6, [Landroidx/compose/ui/Modifier$Node;

    .line 675
    .line 676
    invoke-direct {v13, v14, v3}, Landroidx/compose/runtime/collection/MutableVector;-><init>([Ljava/lang/Object;I)V

    .line 677
    .line 678
    .line 679
    :cond_30
    iput-object v13, v5, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 680
    .line 681
    iget-object v14, v11, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 682
    .line 683
    check-cast v14, Landroidx/compose/ui/Modifier$Node;

    .line 684
    .line 685
    if-eqz v14, :cond_31

    .line 686
    .line 687
    invoke-virtual {v13, v14}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 688
    .line 689
    .line 690
    iput-object v7, v11, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 691
    .line 692
    :cond_31
    iget-object v13, v5, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 693
    .line 694
    check-cast v13, Landroidx/compose/runtime/collection/MutableVector;

    .line 695
    .line 696
    if-eqz v13, :cond_32

    .line 697
    .line 698
    invoke-virtual {v13, v4}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 699
    .line 700
    .line 701
    :cond_32
    :goto_17
    invoke-virtual {v4}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 702
    .line 703
    .line 704
    move-result-object v4

    .line 705
    goto :goto_16

    .line 706
    :cond_33
    if-ne v12, v8, :cond_34

    .line 707
    .line 708
    goto :goto_15

    .line 709
    :cond_34
    iget-object v4, v5, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 710
    .line 711
    check-cast v4, Landroidx/compose/runtime/collection/MutableVector;

    .line 712
    .line 713
    invoke-static {v4}, Landroidx/compose/ui/node/DelegatableNodeKt;->access$pop(Landroidx/compose/runtime/collection/MutableVector;)Landroidx/compose/ui/Modifier$Node;

    .line 714
    .line 715
    .line 716
    move-result-object v4

    .line 717
    iput-object v4, v11, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 718
    .line 719
    goto :goto_15

    .line 720
    :cond_35
    invoke-interface/range {p2 .. p2}, Ls9/a;->invoke()Ljava/lang/Object;

    .line 721
    .line 722
    .line 723
    move-result-object v4

    .line 724
    check-cast v4, Ljava/lang/Boolean;

    .line 725
    .line 726
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 727
    .line 728
    .line 729
    move-result v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 730
    if-eqz v4, :cond_36

    .line 731
    .line 732
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 733
    .line 734
    .line 735
    return v8

    .line 736
    :cond_36
    :try_start_6
    invoke-interface {v9}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 737
    .line 738
    .line 739
    move-result-object v4

    .line 740
    new-instance v5, Lkotlin/jvm/internal/l0;

    .line 741
    .line 742
    invoke-direct {v5}, Lkotlin/jvm/internal/l0;-><init>()V

    .line 743
    .line 744
    .line 745
    new-instance v9, Lkotlin/jvm/internal/l0;

    .line 746
    .line 747
    invoke-direct {v9}, Lkotlin/jvm/internal/l0;-><init>()V

    .line 748
    .line 749
    .line 750
    iput-object v4, v9, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 751
    .line 752
    :goto_18
    iget-object v4, v9, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 753
    .line 754
    if-eqz v4, :cond_3e

    .line 755
    .line 756
    instance-of v11, v4, Landroidx/compose/ui/input/key/KeyInputModifierNode;

    .line 757
    .line 758
    if-eqz v11, :cond_37

    .line 759
    .line 760
    check-cast v4, Landroidx/compose/ui/input/key/KeyInputModifierNode;

    .line 761
    .line 762
    invoke-interface {v4, v0}, Landroidx/compose/ui/input/key/KeyInputModifierNode;->onKeyEvent-ZmokQxo(Landroid/view/KeyEvent;)Z

    .line 763
    .line 764
    .line 765
    move-result v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 766
    if-eqz v4, :cond_3d

    .line 767
    .line 768
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 769
    .line 770
    .line 771
    return v8

    .line 772
    :cond_37
    :try_start_7
    check-cast v4, Landroidx/compose/ui/Modifier$Node;

    .line 773
    .line 774
    invoke-virtual {v4}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 775
    .line 776
    .line 777
    move-result v4

    .line 778
    and-int/2addr v4, v2

    .line 779
    if-eqz v4, :cond_3d

    .line 780
    .line 781
    iget-object v4, v9, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 782
    .line 783
    instance-of v11, v4, Landroidx/compose/ui/node/DelegatingNode;

    .line 784
    .line 785
    if-eqz v11, :cond_3d

    .line 786
    .line 787
    check-cast v4, Landroidx/compose/ui/node/DelegatingNode;

    .line 788
    .line 789
    invoke-virtual {v4}, Landroidx/compose/ui/node/DelegatingNode;->getDelegate$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 790
    .line 791
    .line 792
    move-result-object v4

    .line 793
    move v11, v3

    .line 794
    :goto_19
    if-eqz v4, :cond_3c

    .line 795
    .line 796
    invoke-virtual {v4}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 797
    .line 798
    .line 799
    move-result v12

    .line 800
    and-int/2addr v12, v2

    .line 801
    if-eqz v12, :cond_3b

    .line 802
    .line 803
    add-int/lit8 v11, v11, 0x1

    .line 804
    .line 805
    if-ne v11, v8, :cond_38

    .line 806
    .line 807
    iput-object v4, v9, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 808
    .line 809
    goto :goto_1a

    .line 810
    :cond_38
    iget-object v12, v5, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 811
    .line 812
    check-cast v12, Landroidx/compose/runtime/collection/MutableVector;

    .line 813
    .line 814
    if-nez v12, :cond_39

    .line 815
    .line 816
    new-instance v12, Landroidx/compose/runtime/collection/MutableVector;

    .line 817
    .line 818
    new-array v13, v6, [Landroidx/compose/ui/Modifier$Node;

    .line 819
    .line 820
    invoke-direct {v12, v13, v3}, Landroidx/compose/runtime/collection/MutableVector;-><init>([Ljava/lang/Object;I)V

    .line 821
    .line 822
    .line 823
    :cond_39
    iput-object v12, v5, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 824
    .line 825
    iget-object v13, v9, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 826
    .line 827
    check-cast v13, Landroidx/compose/ui/Modifier$Node;

    .line 828
    .line 829
    if-eqz v13, :cond_3a

    .line 830
    .line 831
    invoke-virtual {v12, v13}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 832
    .line 833
    .line 834
    iput-object v7, v9, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 835
    .line 836
    :cond_3a
    iget-object v12, v5, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 837
    .line 838
    check-cast v12, Landroidx/compose/runtime/collection/MutableVector;

    .line 839
    .line 840
    if-eqz v12, :cond_3b

    .line 841
    .line 842
    invoke-virtual {v12, v4}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 843
    .line 844
    .line 845
    :cond_3b
    :goto_1a
    invoke-virtual {v4}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 846
    .line 847
    .line 848
    move-result-object v4

    .line 849
    goto :goto_19

    .line 850
    :cond_3c
    if-ne v11, v8, :cond_3d

    .line 851
    .line 852
    goto :goto_18

    .line 853
    :cond_3d
    iget-object v4, v5, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 854
    .line 855
    check-cast v4, Landroidx/compose/runtime/collection/MutableVector;

    .line 856
    .line 857
    invoke-static {v4}, Landroidx/compose/ui/node/DelegatableNodeKt;->access$pop(Landroidx/compose/runtime/collection/MutableVector;)Landroidx/compose/ui/Modifier$Node;

    .line 858
    .line 859
    .line 860
    move-result-object v4

    .line 861
    iput-object v4, v9, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 862
    .line 863
    goto :goto_18

    .line 864
    :cond_3e
    if-eqz v10, :cond_40

    .line 865
    .line 866
    invoke-interface {v10}, Ljava/util/Collection;->size()I

    .line 867
    .line 868
    .line 869
    move-result v2

    .line 870
    move v4, v3

    .line 871
    :goto_1b
    if-ge v4, v2, :cond_40

    .line 872
    .line 873
    invoke-interface {v10, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 874
    .line 875
    .line 876
    move-result-object v5

    .line 877
    check-cast v5, Landroidx/compose/ui/input/key/KeyInputModifierNode;

    .line 878
    .line 879
    invoke-interface {v5, v0}, Landroidx/compose/ui/input/key/KeyInputModifierNode;->onKeyEvent-ZmokQxo(Landroid/view/KeyEvent;)Z

    .line 880
    .line 881
    .line 882
    move-result v5
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 883
    if-eqz v5, :cond_3f

    .line 884
    .line 885
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 886
    .line 887
    .line 888
    return v8

    .line 889
    :cond_3f
    add-int/lit8 v4, v4, 0x1

    .line 890
    .line 891
    goto :goto_1b

    .line 892
    :cond_40
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 893
    .line 894
    .line 895
    return v3

    .line 896
    :goto_1c
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 897
    .line 898
    .line 899
    throw v0
.end method

.method public dispatchRotaryEvent(Landroidx/compose/ui/input/rotary/RotaryScrollEvent;Ls9/a;)Z
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/rotary/RotaryScrollEvent;",
            "Ls9/a;",
            ")Z"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    iget-object v2, v1, Landroidx/compose/ui/focus/FocusOwnerImpl;->focusInvalidationManager:Landroidx/compose/ui/focus/FocusInvalidationManager;

    .line 6
    .line 7
    invoke-virtual {v2}, Landroidx/compose/ui/focus/FocusInvalidationManager;->hasPendingInvalidation()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    const-string v0, "FocusRelatedWarning: Dispatching rotary event while the focus system is invalidated."

    .line 15
    .line 16
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 17
    .line 18
    invoke-virtual {v2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return v3

    .line 22
    :cond_0
    invoke-direct {v1}, Landroidx/compose/ui/focus/FocusOwnerImpl;->findFocusTargetNode()Landroidx/compose/ui/focus/FocusTargetNode;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-string v4, "visitAncestors called on an unattached node"

    .line 27
    .line 28
    const/16 v5, 0x4000

    .line 29
    .line 30
    const/16 v6, 0x10

    .line 31
    .line 32
    const/4 v7, 0x0

    .line 33
    const/4 v8, 0x1

    .line 34
    if-eqz v2, :cond_d

    .line 35
    .line 36
    invoke-static {v5}, Landroidx/compose/ui/node/NodeKind;->constructor-impl(I)I

    .line 37
    .line 38
    .line 39
    move-result v9

    .line 40
    invoke-interface {v2}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 41
    .line 42
    .line 43
    move-result-object v10

    .line 44
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->isAttached()Z

    .line 45
    .line 46
    .line 47
    move-result v10

    .line 48
    if-nez v10, :cond_1

    .line 49
    .line 50
    invoke-static {v4}, Landroidx/compose/ui/internal/InlineClassHelperKt;->throwIllegalStateException(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    invoke-interface {v2}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 54
    .line 55
    .line 56
    move-result-object v10

    .line 57
    invoke-static {v2}, Landroidx/compose/ui/node/DelegatableNodeKt;->requireLayoutNode(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/node/LayoutNode;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    :goto_0
    if-eqz v2, :cond_c

    .line 62
    .line 63
    invoke-static {v2}, Landroidx/compose/foundation/b;->i(Landroidx/compose/ui/node/LayoutNode;)I

    .line 64
    .line 65
    .line 66
    move-result v11

    .line 67
    and-int/2addr v11, v9

    .line 68
    if-eqz v11, :cond_a

    .line 69
    .line 70
    :goto_1
    if-eqz v10, :cond_a

    .line 71
    .line 72
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 73
    .line 74
    .line 75
    move-result v11

    .line 76
    and-int/2addr v11, v9

    .line 77
    if-eqz v11, :cond_9

    .line 78
    .line 79
    move-object v12, v7

    .line 80
    move-object v11, v10

    .line 81
    :goto_2
    if-eqz v11, :cond_9

    .line 82
    .line 83
    instance-of v13, v11, Landroidx/compose/ui/input/rotary/RotaryInputModifierNode;

    .line 84
    .line 85
    if-eqz v13, :cond_2

    .line 86
    .line 87
    goto :goto_5

    .line 88
    :cond_2
    invoke-virtual {v11}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 89
    .line 90
    .line 91
    move-result v13

    .line 92
    and-int/2addr v13, v9

    .line 93
    if-eqz v13, :cond_8

    .line 94
    .line 95
    instance-of v13, v11, Landroidx/compose/ui/node/DelegatingNode;

    .line 96
    .line 97
    if-eqz v13, :cond_8

    .line 98
    .line 99
    move-object v13, v11

    .line 100
    check-cast v13, Landroidx/compose/ui/node/DelegatingNode;

    .line 101
    .line 102
    invoke-virtual {v13}, Landroidx/compose/ui/node/DelegatingNode;->getDelegate$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 103
    .line 104
    .line 105
    move-result-object v13

    .line 106
    move v14, v3

    .line 107
    :goto_3
    if-eqz v13, :cond_7

    .line 108
    .line 109
    invoke-virtual {v13}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 110
    .line 111
    .line 112
    move-result v15

    .line 113
    and-int/2addr v15, v9

    .line 114
    if-eqz v15, :cond_6

    .line 115
    .line 116
    add-int/lit8 v14, v14, 0x1

    .line 117
    .line 118
    if-ne v14, v8, :cond_3

    .line 119
    .line 120
    move-object v11, v13

    .line 121
    goto :goto_4

    .line 122
    :cond_3
    if-nez v12, :cond_4

    .line 123
    .line 124
    new-instance v12, Landroidx/compose/runtime/collection/MutableVector;

    .line 125
    .line 126
    new-array v15, v6, [Landroidx/compose/ui/Modifier$Node;

    .line 127
    .line 128
    invoke-direct {v12, v15, v3}, Landroidx/compose/runtime/collection/MutableVector;-><init>([Ljava/lang/Object;I)V

    .line 129
    .line 130
    .line 131
    :cond_4
    if-eqz v11, :cond_5

    .line 132
    .line 133
    invoke-virtual {v12, v11}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-object v11, v7

    .line 137
    :cond_5
    invoke-virtual {v12, v13}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    :cond_6
    :goto_4
    invoke-virtual {v13}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 141
    .line 142
    .line 143
    move-result-object v13

    .line 144
    goto :goto_3

    .line 145
    :cond_7
    if-ne v14, v8, :cond_8

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_8
    invoke-static {v12}, Landroidx/compose/ui/node/DelegatableNodeKt;->access$pop(Landroidx/compose/runtime/collection/MutableVector;)Landroidx/compose/ui/Modifier$Node;

    .line 149
    .line 150
    .line 151
    move-result-object v11

    .line 152
    goto :goto_2

    .line 153
    :cond_9
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->getParent$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 154
    .line 155
    .line 156
    move-result-object v10

    .line 157
    goto :goto_1

    .line 158
    :cond_a
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->getParent$ui_release()Landroidx/compose/ui/node/LayoutNode;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    if-eqz v2, :cond_b

    .line 163
    .line 164
    invoke-virtual {v2}, Landroidx/compose/ui/node/LayoutNode;->getNodes$ui_release()Landroidx/compose/ui/node/NodeChain;

    .line 165
    .line 166
    .line 167
    move-result-object v10

    .line 168
    if-eqz v10, :cond_b

    .line 169
    .line 170
    invoke-virtual {v10}, Landroidx/compose/ui/node/NodeChain;->getTail$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 171
    .line 172
    .line 173
    move-result-object v10

    .line 174
    goto :goto_0

    .line 175
    :cond_b
    move-object v10, v7

    .line 176
    goto :goto_0

    .line 177
    :cond_c
    move-object v11, v7

    .line 178
    :goto_5
    check-cast v11, Landroidx/compose/ui/input/rotary/RotaryInputModifierNode;

    .line 179
    .line 180
    goto :goto_6

    .line 181
    :cond_d
    move-object v11, v7

    .line 182
    :goto_6
    if-eqz v11, :cond_30

    .line 183
    .line 184
    invoke-static {v5}, Landroidx/compose/ui/node/NodeKind;->constructor-impl(I)I

    .line 185
    .line 186
    .line 187
    move-result v2

    .line 188
    invoke-interface {v11}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 189
    .line 190
    .line 191
    move-result-object v5

    .line 192
    invoke-virtual {v5}, Landroidx/compose/ui/Modifier$Node;->isAttached()Z

    .line 193
    .line 194
    .line 195
    move-result v5

    .line 196
    if-nez v5, :cond_e

    .line 197
    .line 198
    invoke-static {v4}, Landroidx/compose/ui/internal/InlineClassHelperKt;->throwIllegalStateException(Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    :cond_e
    invoke-interface {v11}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    invoke-virtual {v4}, Landroidx/compose/ui/Modifier$Node;->getParent$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 206
    .line 207
    .line 208
    move-result-object v4

    .line 209
    invoke-static {v11}, Landroidx/compose/ui/node/DelegatableNodeKt;->requireLayoutNode(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/ui/node/LayoutNode;

    .line 210
    .line 211
    .line 212
    move-result-object v5

    .line 213
    move-object v9, v7

    .line 214
    :goto_7
    if-eqz v5, :cond_1a

    .line 215
    .line 216
    invoke-static {v5}, Landroidx/compose/foundation/b;->i(Landroidx/compose/ui/node/LayoutNode;)I

    .line 217
    .line 218
    .line 219
    move-result v10

    .line 220
    and-int/2addr v10, v2

    .line 221
    if-eqz v10, :cond_18

    .line 222
    .line 223
    :goto_8
    if-eqz v4, :cond_18

    .line 224
    .line 225
    invoke-virtual {v4}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 226
    .line 227
    .line 228
    move-result v10

    .line 229
    and-int/2addr v10, v2

    .line 230
    if-eqz v10, :cond_17

    .line 231
    .line 232
    move-object v10, v4

    .line 233
    move-object v12, v7

    .line 234
    :goto_9
    if-eqz v10, :cond_17

    .line 235
    .line 236
    instance-of v13, v10, Landroidx/compose/ui/input/rotary/RotaryInputModifierNode;

    .line 237
    .line 238
    if-eqz v13, :cond_10

    .line 239
    .line 240
    if-nez v9, :cond_f

    .line 241
    .line 242
    new-instance v9, Ljava/util/ArrayList;

    .line 243
    .line 244
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 245
    .line 246
    .line 247
    :cond_f
    invoke-interface {v9, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    goto :goto_c

    .line 251
    :cond_10
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 252
    .line 253
    .line 254
    move-result v13

    .line 255
    and-int/2addr v13, v2

    .line 256
    if-eqz v13, :cond_16

    .line 257
    .line 258
    instance-of v13, v10, Landroidx/compose/ui/node/DelegatingNode;

    .line 259
    .line 260
    if-eqz v13, :cond_16

    .line 261
    .line 262
    move-object v13, v10

    .line 263
    check-cast v13, Landroidx/compose/ui/node/DelegatingNode;

    .line 264
    .line 265
    invoke-virtual {v13}, Landroidx/compose/ui/node/DelegatingNode;->getDelegate$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 266
    .line 267
    .line 268
    move-result-object v13

    .line 269
    move v14, v3

    .line 270
    :goto_a
    if-eqz v13, :cond_15

    .line 271
    .line 272
    invoke-virtual {v13}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 273
    .line 274
    .line 275
    move-result v15

    .line 276
    and-int/2addr v15, v2

    .line 277
    if-eqz v15, :cond_14

    .line 278
    .line 279
    add-int/lit8 v14, v14, 0x1

    .line 280
    .line 281
    if-ne v14, v8, :cond_11

    .line 282
    .line 283
    move-object v10, v13

    .line 284
    goto :goto_b

    .line 285
    :cond_11
    if-nez v12, :cond_12

    .line 286
    .line 287
    new-instance v12, Landroidx/compose/runtime/collection/MutableVector;

    .line 288
    .line 289
    new-array v15, v6, [Landroidx/compose/ui/Modifier$Node;

    .line 290
    .line 291
    invoke-direct {v12, v15, v3}, Landroidx/compose/runtime/collection/MutableVector;-><init>([Ljava/lang/Object;I)V

    .line 292
    .line 293
    .line 294
    :cond_12
    if-eqz v10, :cond_13

    .line 295
    .line 296
    invoke-virtual {v12, v10}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    move-object v10, v7

    .line 300
    :cond_13
    invoke-virtual {v12, v13}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    :cond_14
    :goto_b
    invoke-virtual {v13}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 304
    .line 305
    .line 306
    move-result-object v13

    .line 307
    goto :goto_a

    .line 308
    :cond_15
    if-ne v14, v8, :cond_16

    .line 309
    .line 310
    goto :goto_9

    .line 311
    :cond_16
    :goto_c
    invoke-static {v12}, Landroidx/compose/ui/node/DelegatableNodeKt;->access$pop(Landroidx/compose/runtime/collection/MutableVector;)Landroidx/compose/ui/Modifier$Node;

    .line 312
    .line 313
    .line 314
    move-result-object v10

    .line 315
    goto :goto_9

    .line 316
    :cond_17
    invoke-virtual {v4}, Landroidx/compose/ui/Modifier$Node;->getParent$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 317
    .line 318
    .line 319
    move-result-object v4

    .line 320
    goto :goto_8

    .line 321
    :cond_18
    invoke-virtual {v5}, Landroidx/compose/ui/node/LayoutNode;->getParent$ui_release()Landroidx/compose/ui/node/LayoutNode;

    .line 322
    .line 323
    .line 324
    move-result-object v5

    .line 325
    if-eqz v5, :cond_19

    .line 326
    .line 327
    invoke-virtual {v5}, Landroidx/compose/ui/node/LayoutNode;->getNodes$ui_release()Landroidx/compose/ui/node/NodeChain;

    .line 328
    .line 329
    .line 330
    move-result-object v4

    .line 331
    if-eqz v4, :cond_19

    .line 332
    .line 333
    invoke-virtual {v4}, Landroidx/compose/ui/node/NodeChain;->getTail$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 334
    .line 335
    .line 336
    move-result-object v4

    .line 337
    goto :goto_7

    .line 338
    :cond_19
    move-object v4, v7

    .line 339
    goto :goto_7

    .line 340
    :cond_1a
    if-eqz v9, :cond_1d

    .line 341
    .line 342
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 343
    .line 344
    .line 345
    move-result v4

    .line 346
    add-int/lit8 v4, v4, -0x1

    .line 347
    .line 348
    if-ltz v4, :cond_1d

    .line 349
    .line 350
    :goto_d
    add-int/lit8 v5, v4, -0x1

    .line 351
    .line 352
    invoke-interface {v9, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v4

    .line 356
    check-cast v4, Landroidx/compose/ui/input/rotary/RotaryInputModifierNode;

    .line 357
    .line 358
    invoke-interface {v4, v0}, Landroidx/compose/ui/input/rotary/RotaryInputModifierNode;->onPreRotaryScrollEvent(Landroidx/compose/ui/input/rotary/RotaryScrollEvent;)Z

    .line 359
    .line 360
    .line 361
    move-result v4

    .line 362
    if-eqz v4, :cond_1b

    .line 363
    .line 364
    return v8

    .line 365
    :cond_1b
    if-gez v5, :cond_1c

    .line 366
    .line 367
    goto :goto_e

    .line 368
    :cond_1c
    move v4, v5

    .line 369
    goto :goto_d

    .line 370
    :cond_1d
    :goto_e
    invoke-interface {v11}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 371
    .line 372
    .line 373
    move-result-object v4

    .line 374
    move-object v5, v7

    .line 375
    :goto_f
    if-eqz v4, :cond_25

    .line 376
    .line 377
    instance-of v10, v4, Landroidx/compose/ui/input/rotary/RotaryInputModifierNode;

    .line 378
    .line 379
    if-eqz v10, :cond_1e

    .line 380
    .line 381
    check-cast v4, Landroidx/compose/ui/input/rotary/RotaryInputModifierNode;

    .line 382
    .line 383
    invoke-interface {v4, v0}, Landroidx/compose/ui/input/rotary/RotaryInputModifierNode;->onPreRotaryScrollEvent(Landroidx/compose/ui/input/rotary/RotaryScrollEvent;)Z

    .line 384
    .line 385
    .line 386
    move-result v4

    .line 387
    if-eqz v4, :cond_24

    .line 388
    .line 389
    return v8

    .line 390
    :cond_1e
    invoke-virtual {v4}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 391
    .line 392
    .line 393
    move-result v10

    .line 394
    and-int/2addr v10, v2

    .line 395
    if-eqz v10, :cond_24

    .line 396
    .line 397
    instance-of v10, v4, Landroidx/compose/ui/node/DelegatingNode;

    .line 398
    .line 399
    if-eqz v10, :cond_24

    .line 400
    .line 401
    move-object v10, v4

    .line 402
    check-cast v10, Landroidx/compose/ui/node/DelegatingNode;

    .line 403
    .line 404
    invoke-virtual {v10}, Landroidx/compose/ui/node/DelegatingNode;->getDelegate$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 405
    .line 406
    .line 407
    move-result-object v10

    .line 408
    move v12, v3

    .line 409
    :goto_10
    if-eqz v10, :cond_23

    .line 410
    .line 411
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 412
    .line 413
    .line 414
    move-result v13

    .line 415
    and-int/2addr v13, v2

    .line 416
    if-eqz v13, :cond_22

    .line 417
    .line 418
    add-int/lit8 v12, v12, 0x1

    .line 419
    .line 420
    if-ne v12, v8, :cond_1f

    .line 421
    .line 422
    move-object v4, v10

    .line 423
    goto :goto_11

    .line 424
    :cond_1f
    if-nez v5, :cond_20

    .line 425
    .line 426
    new-instance v5, Landroidx/compose/runtime/collection/MutableVector;

    .line 427
    .line 428
    new-array v13, v6, [Landroidx/compose/ui/Modifier$Node;

    .line 429
    .line 430
    invoke-direct {v5, v13, v3}, Landroidx/compose/runtime/collection/MutableVector;-><init>([Ljava/lang/Object;I)V

    .line 431
    .line 432
    .line 433
    :cond_20
    if-eqz v4, :cond_21

    .line 434
    .line 435
    invoke-virtual {v5, v4}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 436
    .line 437
    .line 438
    move-object v4, v7

    .line 439
    :cond_21
    invoke-virtual {v5, v10}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 440
    .line 441
    .line 442
    :cond_22
    :goto_11
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 443
    .line 444
    .line 445
    move-result-object v10

    .line 446
    goto :goto_10

    .line 447
    :cond_23
    if-ne v12, v8, :cond_24

    .line 448
    .line 449
    goto :goto_f

    .line 450
    :cond_24
    invoke-static {v5}, Landroidx/compose/ui/node/DelegatableNodeKt;->access$pop(Landroidx/compose/runtime/collection/MutableVector;)Landroidx/compose/ui/Modifier$Node;

    .line 451
    .line 452
    .line 453
    move-result-object v4

    .line 454
    goto :goto_f

    .line 455
    :cond_25
    invoke-interface/range {p2 .. p2}, Ls9/a;->invoke()Ljava/lang/Object;

    .line 456
    .line 457
    .line 458
    move-result-object v4

    .line 459
    check-cast v4, Ljava/lang/Boolean;

    .line 460
    .line 461
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 462
    .line 463
    .line 464
    move-result v4

    .line 465
    if-eqz v4, :cond_26

    .line 466
    .line 467
    return v8

    .line 468
    :cond_26
    invoke-interface {v11}, Landroidx/compose/ui/node/DelegatableNode;->getNode()Landroidx/compose/ui/Modifier$Node;

    .line 469
    .line 470
    .line 471
    move-result-object v4

    .line 472
    move-object v5, v7

    .line 473
    :goto_12
    if-eqz v4, :cond_2e

    .line 474
    .line 475
    instance-of v10, v4, Landroidx/compose/ui/input/rotary/RotaryInputModifierNode;

    .line 476
    .line 477
    if-eqz v10, :cond_27

    .line 478
    .line 479
    check-cast v4, Landroidx/compose/ui/input/rotary/RotaryInputModifierNode;

    .line 480
    .line 481
    invoke-interface {v4, v0}, Landroidx/compose/ui/input/rotary/RotaryInputModifierNode;->onRotaryScrollEvent(Landroidx/compose/ui/input/rotary/RotaryScrollEvent;)Z

    .line 482
    .line 483
    .line 484
    move-result v4

    .line 485
    if-eqz v4, :cond_2d

    .line 486
    .line 487
    return v8

    .line 488
    :cond_27
    invoke-virtual {v4}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 489
    .line 490
    .line 491
    move-result v10

    .line 492
    and-int/2addr v10, v2

    .line 493
    if-eqz v10, :cond_2d

    .line 494
    .line 495
    instance-of v10, v4, Landroidx/compose/ui/node/DelegatingNode;

    .line 496
    .line 497
    if-eqz v10, :cond_2d

    .line 498
    .line 499
    move-object v10, v4

    .line 500
    check-cast v10, Landroidx/compose/ui/node/DelegatingNode;

    .line 501
    .line 502
    invoke-virtual {v10}, Landroidx/compose/ui/node/DelegatingNode;->getDelegate$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 503
    .line 504
    .line 505
    move-result-object v10

    .line 506
    move v11, v3

    .line 507
    :goto_13
    if-eqz v10, :cond_2c

    .line 508
    .line 509
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->getKindSet$ui_release()I

    .line 510
    .line 511
    .line 512
    move-result v12

    .line 513
    and-int/2addr v12, v2

    .line 514
    if-eqz v12, :cond_2b

    .line 515
    .line 516
    add-int/lit8 v11, v11, 0x1

    .line 517
    .line 518
    if-ne v11, v8, :cond_28

    .line 519
    .line 520
    move-object v4, v10

    .line 521
    goto :goto_14

    .line 522
    :cond_28
    if-nez v5, :cond_29

    .line 523
    .line 524
    new-instance v5, Landroidx/compose/runtime/collection/MutableVector;

    .line 525
    .line 526
    new-array v12, v6, [Landroidx/compose/ui/Modifier$Node;

    .line 527
    .line 528
    invoke-direct {v5, v12, v3}, Landroidx/compose/runtime/collection/MutableVector;-><init>([Ljava/lang/Object;I)V

    .line 529
    .line 530
    .line 531
    :cond_29
    if-eqz v4, :cond_2a

    .line 532
    .line 533
    invoke-virtual {v5, v4}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 534
    .line 535
    .line 536
    move-object v4, v7

    .line 537
    :cond_2a
    invoke-virtual {v5, v10}, Landroidx/compose/runtime/collection/MutableVector;->add(Ljava/lang/Object;)Z

    .line 538
    .line 539
    .line 540
    :cond_2b
    :goto_14
    invoke-virtual {v10}, Landroidx/compose/ui/Modifier$Node;->getChild$ui_release()Landroidx/compose/ui/Modifier$Node;

    .line 541
    .line 542
    .line 543
    move-result-object v10

    .line 544
    goto :goto_13

    .line 545
    :cond_2c
    if-ne v11, v8, :cond_2d

    .line 546
    .line 547
    goto :goto_12

    .line 548
    :cond_2d
    invoke-static {v5}, Landroidx/compose/ui/node/DelegatableNodeKt;->access$pop(Landroidx/compose/runtime/collection/MutableVector;)Landroidx/compose/ui/Modifier$Node;

    .line 549
    .line 550
    .line 551
    move-result-object v4

    .line 552
    goto :goto_12

    .line 553
    :cond_2e
    if-eqz v9, :cond_30

    .line 554
    .line 555
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 556
    .line 557
    .line 558
    move-result v2

    .line 559
    move v4, v3

    .line 560
    :goto_15
    if-ge v4, v2, :cond_30

    .line 561
    .line 562
    invoke-interface {v9, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 563
    .line 564
    .line 565
    move-result-object v5

    .line 566
    check-cast v5, Landroidx/compose/ui/input/rotary/RotaryInputModifierNode;

    .line 567
    .line 568
    invoke-interface {v5, v0}, Landroidx/compose/ui/input/rotary/RotaryInputModifierNode;->onRotaryScrollEvent(Landroidx/compose/ui/input/rotary/RotaryScrollEvent;)Z

    .line 569
    .line 570
    .line 571
    move-result v5

    .line 572
    if-eqz v5, :cond_2f

    .line 573
    .line 574
    return v8

    .line 575
    :cond_2f
    add-int/lit8 v4, v4, 0x1

    .line 576
    .line 577
    goto :goto_15

    .line 578
    :cond_30
    return v3
.end method

.method public focusSearch-ULY8qGw(ILandroidx/compose/ui/geometry/Rect;Ls9/c;)Ljava/lang/Boolean;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/compose/ui/geometry/Rect;",
            "Ls9/c;",
            ")",
            "Ljava/lang/Boolean;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/focus/FocusOwnerImpl;->findFocusTargetNode()Landroidx/compose/ui/focus/FocusTargetNode;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    iget-object v2, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->owner:Landroidx/compose/ui/node/Owner;

    .line 9
    .line 10
    invoke-interface {v2}, Landroidx/compose/ui/node/Owner;->getLayoutDirection()Landroidx/compose/ui/unit/LayoutDirection;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-static {v0, p1, v2}, Landroidx/compose/ui/focus/FocusTraversalKt;->customFocusSearch--OM-vw8(Landroidx/compose/ui/focus/FocusTargetNode;ILandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/focus/FocusRequester;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    sget-object v3, Landroidx/compose/ui/focus/FocusRequester;->Companion:Landroidx/compose/ui/focus/FocusRequester$Companion;

    .line 19
    .line 20
    invoke-virtual {v3}, Landroidx/compose/ui/focus/FocusRequester$Companion;->getCancel()Landroidx/compose/ui/focus/FocusRequester;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    invoke-static {v2, v4}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_0

    .line 29
    .line 30
    return-object v1

    .line 31
    :cond_0
    invoke-virtual {v3}, Landroidx/compose/ui/focus/FocusRequester$Companion;->getRedirect$ui_release()Landroidx/compose/ui/focus/FocusRequester;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-static {v2, v4}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_2

    .line 40
    .line 41
    invoke-direct {p0}, Landroidx/compose/ui/focus/FocusOwnerImpl;->findFocusTargetNode()Landroidx/compose/ui/focus/FocusTargetNode;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-eqz p1, :cond_1

    .line 46
    .line 47
    invoke-interface {p3, p1}, Ls9/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Ljava/lang/Boolean;

    .line 52
    .line 53
    return-object p1

    .line 54
    :cond_1
    return-object v1

    .line 55
    :cond_2
    invoke-virtual {v3}, Landroidx/compose/ui/focus/FocusRequester$Companion;->getDefault()Landroidx/compose/ui/focus/FocusRequester;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-static {v2, v1}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-nez v1, :cond_4

    .line 64
    .line 65
    invoke-virtual {v2, p3}, Landroidx/compose/ui/focus/FocusRequester;->findFocusTargetNode$ui_release(Ls9/c;)Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    return-object p1

    .line 74
    :cond_3
    move-object v0, v1

    .line 75
    :cond_4
    iget-object v1, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->rootFocusNode:Landroidx/compose/ui/focus/FocusTargetNode;

    .line 76
    .line 77
    iget-object v2, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->owner:Landroidx/compose/ui/node/Owner;

    .line 78
    .line 79
    invoke-interface {v2}, Landroidx/compose/ui/node/Owner;->getLayoutDirection()Landroidx/compose/ui/unit/LayoutDirection;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    new-instance v3, Landroidx/compose/ui/focus/FocusOwnerImpl$focusSearch$1;

    .line 84
    .line 85
    invoke-direct {v3, v0, p0, p3}, Landroidx/compose/ui/focus/FocusOwnerImpl$focusSearch$1;-><init>(Landroidx/compose/ui/focus/FocusTargetNode;Landroidx/compose/ui/focus/FocusOwnerImpl;Ls9/c;)V

    .line 86
    .line 87
    .line 88
    invoke-static {v1, p1, v2, p2, v3}, Landroidx/compose/ui/focus/FocusTraversalKt;->focusSearch-0X8WOeE(Landroidx/compose/ui/focus/FocusTargetNode;ILandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/geometry/Rect;Ls9/c;)Ljava/lang/Boolean;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    return-object p1
.end method

.method public getActiveFocusTargetNode()Landroidx/compose/ui/focus/FocusTargetNode;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->activeFocusTargetNode:Landroidx/compose/ui/focus/FocusTargetNode;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFocusRect()Landroidx/compose/ui/geometry/Rect;
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/focus/FocusOwnerImpl;->findFocusTargetNode()Landroidx/compose/ui/focus/FocusTargetNode;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {v0}, Landroidx/compose/ui/focus/FocusTraversalKt;->focusRect(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/geometry/Rect;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public getListeners()Landroidx/collection/MutableObjectList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/MutableObjectList<",
            "Landroidx/compose/ui/focus/FocusListener;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->listeners:Landroidx/collection/MutableObjectList;

    .line 2
    .line 3
    return-object v0
.end method

.method public getModifier()Landroidx/compose/ui/Modifier;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->modifier:Landroidx/compose/ui/Modifier;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getRootFocusNode$ui_release()Landroidx/compose/ui/focus/FocusTargetNode;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->rootFocusNode:Landroidx/compose/ui/focus/FocusTargetNode;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRootState()Landroidx/compose/ui/focus/FocusState;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->rootFocusNode:Landroidx/compose/ui/focus/FocusTargetNode;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/focus/FocusTargetNode;->getFocusState()Landroidx/compose/ui/focus/FocusStateImpl;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public isFocusCaptured()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->isFocusCaptured:Z

    .line 2
    .line 3
    return v0
.end method

.method public moveFocus-3ESFkO8(I)Z
    .locals 5

    .line 1
    sget-boolean v0, Landroidx/compose/ui/ComposeUiFlags;->isViewFocusFixEnabled:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->platformFocusOwner:Landroidx/compose/ui/focus/PlatformFocusOwner;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Landroidx/compose/ui/focus/PlatformFocusOwner;->moveFocusInChildren-3ESFkO8(I)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    return v1

    .line 15
    :cond_0
    new-instance v0, Lkotlin/jvm/internal/l0;

    .line 16
    .line 17
    invoke-direct {v0}, Lkotlin/jvm/internal/l0;-><init>()V

    .line 18
    .line 19
    .line 20
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 21
    .line 22
    iput-object v2, v0, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/compose/ui/focus/FocusOwnerImpl;->getActiveFocusTargetNode()Landroidx/compose/ui/focus/FocusTargetNode;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    iget-object v3, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->platformFocusOwner:Landroidx/compose/ui/focus/PlatformFocusOwner;

    .line 29
    .line 30
    invoke-interface {v3}, Landroidx/compose/ui/focus/PlatformFocusOwner;->getEmbeddedViewFocusRect()Landroidx/compose/ui/geometry/Rect;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    new-instance v4, Landroidx/compose/ui/focus/FocusOwnerImpl$moveFocus$focusSearchSuccess$1;

    .line 35
    .line 36
    invoke-direct {v4, v0, p1}, Landroidx/compose/ui/focus/FocusOwnerImpl$moveFocus$focusSearchSuccess$1;-><init>(Lkotlin/jvm/internal/l0;I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p1, v3, v4}, Landroidx/compose/ui/focus/FocusOwnerImpl;->focusSearch-ULY8qGw(ILandroidx/compose/ui/geometry/Rect;Ls9/c;)Ljava/lang/Boolean;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 44
    .line 45
    invoke-static {v3, v4}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_1

    .line 50
    .line 51
    invoke-virtual {p0}, Landroidx/compose/ui/focus/FocusOwnerImpl;->getActiveFocusTargetNode()Landroidx/compose/ui/focus/FocusTargetNode;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    if-eq v2, v4, :cond_1

    .line 56
    .line 57
    return v1

    .line 58
    :cond_1
    const/4 v2, 0x0

    .line 59
    if-eqz v3, :cond_6

    .line 60
    .line 61
    iget-object v4, v0, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 62
    .line 63
    if-nez v4, :cond_2

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-eqz v3, :cond_3

    .line 71
    .line 72
    iget-object v0, v0, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v0, Ljava/lang/Boolean;

    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-eqz v0, :cond_3

    .line 81
    .line 82
    return v1

    .line 83
    :cond_3
    invoke-static {p1}, Landroidx/compose/ui/focus/FocusOwnerImplKt;->is1dFocusSearch-3ESFkO8(I)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_5

    .line 88
    .line 89
    invoke-virtual {p0, v2, v1, v2, p1}, Landroidx/compose/ui/focus/FocusOwnerImpl;->clearFocus-I7lrPNg(ZZZI)Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    if-eqz v0, :cond_4

    .line 94
    .line 95
    const/4 v0, 0x0

    .line 96
    invoke-virtual {p0, p1, v0}, Landroidx/compose/ui/focus/FocusOwnerImpl;->takeFocus-aToIllA(ILandroidx/compose/ui/geometry/Rect;)Z

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    if-eqz p1, :cond_4

    .line 101
    .line 102
    return v1

    .line 103
    :cond_4
    return v2

    .line 104
    :cond_5
    sget-boolean v0, Landroidx/compose/ui/ComposeUiFlags;->isViewFocusFixEnabled:Z

    .line 105
    .line 106
    if-nez v0, :cond_6

    .line 107
    .line 108
    iget-object v0, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->platformFocusOwner:Landroidx/compose/ui/focus/PlatformFocusOwner;

    .line 109
    .line 110
    invoke-interface {v0, p1}, Landroidx/compose/ui/focus/PlatformFocusOwner;->moveFocusInChildren-3ESFkO8(I)Z

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    if-eqz p1, :cond_6

    .line 115
    .line 116
    return v1

    .line 117
    :cond_6
    :goto_0
    return v2
.end method

.method public releaseFocus()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->rootFocusNode:Landroidx/compose/ui/focus/FocusTargetNode;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1, v1}, Landroidx/compose/ui/focus/FocusTransactionsKt;->clearFocus(Landroidx/compose/ui/focus/FocusTargetNode;ZZ)Z

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public requestOwnerFocus-7o62pno(Landroidx/compose/ui/focus/FocusDirection;Landroidx/compose/ui/geometry/Rect;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->platformFocusOwner:Landroidx/compose/ui/focus/PlatformFocusOwner;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/ui/focus/PlatformFocusOwner;->requestOwnerFocus-7o62pno(Landroidx/compose/ui/focus/FocusDirection;Landroidx/compose/ui/geometry/Rect;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public scheduleInvalidation(Landroidx/compose/ui/focus/FocusEventModifierNode;)V
    .locals 1

    .line 2
    iget-object v0, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->focusInvalidationManager:Landroidx/compose/ui/focus/FocusInvalidationManager;

    invoke-virtual {v0, p1}, Landroidx/compose/ui/focus/FocusInvalidationManager;->scheduleInvalidation(Landroidx/compose/ui/focus/FocusEventModifierNode;)V

    return-void
.end method

.method public scheduleInvalidation(Landroidx/compose/ui/focus/FocusTargetNode;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->focusInvalidationManager:Landroidx/compose/ui/focus/FocusInvalidationManager;

    invoke-virtual {v0, p1}, Landroidx/compose/ui/focus/FocusInvalidationManager;->scheduleInvalidation(Landroidx/compose/ui/focus/FocusTargetNode;)V

    return-void
.end method

.method public scheduleInvalidationForOwner()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->focusInvalidationManager:Landroidx/compose/ui/focus/FocusInvalidationManager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/focus/FocusInvalidationManager;->scheduleInvalidation()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setActiveFocusTargetNode(Landroidx/compose/ui/focus/FocusTargetNode;)V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->activeFocusTargetNode:Landroidx/compose/ui/focus/FocusTargetNode;

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->activeFocusTargetNode:Landroidx/compose/ui/focus/FocusTargetNode;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    if-eq v0, p1, :cond_1

    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0, v1}, Landroidx/compose/ui/focus/FocusOwnerImpl;->setFocusCaptured(Z)V

    .line 11
    .line 12
    .line 13
    :cond_1
    sget-boolean v2, Landroidx/compose/ui/ComposeUiFlags;->isSemanticAutofillEnabled:Z

    .line 14
    .line 15
    if-eqz v2, :cond_2

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/compose/ui/focus/FocusOwnerImpl;->getListeners()Landroidx/collection/MutableObjectList;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iget-object v3, v2, Landroidx/collection/ObjectList;->content:[Ljava/lang/Object;

    .line 22
    .line 23
    iget v2, v2, Landroidx/collection/ObjectList;->_size:I

    .line 24
    .line 25
    :goto_0
    if-ge v1, v2, :cond_2

    .line 26
    .line 27
    aget-object v4, v3, v1

    .line 28
    .line 29
    check-cast v4, Landroidx/compose/ui/focus/FocusListener;

    .line 30
    .line 31
    invoke-interface {v4, v0, p1}, Landroidx/compose/ui/focus/FocusListener;->onFocusChanged(Landroidx/compose/ui/focus/FocusTargetModifierNode;Landroidx/compose/ui/focus/FocusTargetModifierNode;)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    return-void
.end method

.method public setFocusCaptured(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/focus/FocusOwnerImpl;->getActiveFocusTargetNode()Landroidx/compose/ui/focus/FocusTargetNode;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 13
    :goto_1
    if-nez v0, :cond_2

    .line 14
    .line 15
    const-string v0, "Cannot capture focus when the active focus target node is unset"

    .line 16
    .line 17
    invoke-static {v0}, Landroidx/compose/ui/internal/InlineClassHelperKt;->throwIllegalArgumentException(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_2
    iput-boolean p1, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->isFocusCaptured:Z

    .line 21
    .line 22
    return-void
.end method

.method public final setRootFocusNode$ui_release(Landroidx/compose/ui/focus/FocusTargetNode;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/focus/FocusOwnerImpl;->rootFocusNode:Landroidx/compose/ui/focus/FocusTargetNode;

    .line 2
    .line 3
    return-void
.end method

.method public takeFocus-aToIllA(ILandroidx/compose/ui/geometry/Rect;)Z
    .locals 1

    .line 1
    new-instance v0, Landroidx/compose/ui/focus/FocusOwnerImpl$takeFocus$1;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/ui/focus/FocusOwnerImpl$takeFocus$1;-><init>(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, p2, v0}, Landroidx/compose/ui/focus/FocusOwnerImpl;->focusSearch-ULY8qGw(ILandroidx/compose/ui/geometry/Rect;Ls9/c;)Ljava/lang/Boolean;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    return p1
.end method
