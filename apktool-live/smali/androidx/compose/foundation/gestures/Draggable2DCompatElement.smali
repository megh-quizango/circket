.class public final Landroidx/compose/foundation/gestures/Draggable2DCompatElement;
.super Landroidx/compose/ui/node/ModifierNodeElement;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation build Landroidx/compose/runtime/internal/StabilityInferred;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/gestures/Draggable2DCompatElement$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/compose/ui/node/ModifierNodeElement<",
        "Landroidx/compose/foundation/gestures/Draggable2DNode;",
        ">;"
    }
.end annotation


# static fields
.field public static final $stable:I

.field private static final CanDrag:Ls9/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/c;"
        }
    .end annotation
.end field

.field public static final Companion:Landroidx/compose/foundation/gestures/Draggable2DCompatElement$Companion;


# instance fields
.field private final enabled:Z

.field private final interactionSource:Landroidx/compose/foundation/interaction/MutableInteractionSource;

.field private final onDragStarted:Ls9/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/f;"
        }
    .end annotation
.end field

.field private final onDragStopped:Ls9/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/f;"
        }
    .end annotation
.end field

.field private final reverseDirection:Z

.field private final startDragImmediately:Z

.field private final state:Landroidx/compose/foundation/gestures/Draggable2DState;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Landroidx/compose/foundation/gestures/Draggable2DCompatElement$Companion;-><init>(Lkotlin/jvm/internal/k;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->Companion:Landroidx/compose/foundation/gestures/Draggable2DCompatElement$Companion;

    .line 8
    .line 9
    sget-object v0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement$Companion$CanDrag$1;->INSTANCE:Landroidx/compose/foundation/gestures/Draggable2DCompatElement$Companion$CanDrag$1;

    .line 10
    .line 11
    sput-object v0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->CanDrag:Ls9/c;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/gestures/Draggable2DState;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;ZLs9/f;Ls9/f;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/Draggable2DState;",
            "Z",
            "Landroidx/compose/foundation/interaction/MutableInteractionSource;",
            "Z",
            "Ls9/f;",
            "Ls9/f;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/ModifierNodeElement;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->state:Landroidx/compose/foundation/gestures/Draggable2DState;

    .line 5
    .line 6
    iput-boolean p2, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->enabled:Z

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->interactionSource:Landroidx/compose/foundation/interaction/MutableInteractionSource;

    .line 9
    .line 10
    iput-boolean p4, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->startDragImmediately:Z

    .line 11
    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->onDragStarted:Ls9/f;

    .line 13
    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->onDragStopped:Ls9/f;

    .line 15
    .line 16
    iput-boolean p7, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->reverseDirection:Z

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic access$getCanDrag$cp()Ls9/c;
    .locals 1

    .line 1
    sget-object v0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->CanDrag:Ls9/c;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public create()Landroidx/compose/foundation/gestures/Draggable2DNode;
    .locals 13

    .line 2
    new-instance v0, Landroidx/compose/foundation/gestures/Draggable2DNode;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->state:Landroidx/compose/foundation/gestures/Draggable2DState;

    .line 4
    sget-object v2, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->CanDrag:Ls9/c;

    .line 5
    iget-boolean v3, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->enabled:Z

    .line 6
    iget-object v4, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->interactionSource:Landroidx/compose/foundation/interaction/MutableInteractionSource;

    .line 7
    iget-boolean v5, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->startDragImmediately:Z

    .line 8
    iget-boolean v6, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->reverseDirection:Z

    .line 9
    iget-object v7, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->onDragStarted:Ls9/f;

    .line 10
    iget-object v9, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->onDragStopped:Ls9/f;

    const/16 v11, 0x280

    const/4 v12, 0x0

    const/4 v8, 0x0

    const/4 v10, 0x0

    .line 11
    invoke-direct/range {v0 .. v12}, Landroidx/compose/foundation/gestures/Draggable2DNode;-><init>(Landroidx/compose/foundation/gestures/Draggable2DState;Ls9/c;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;ZZLs9/f;Ls9/c;Ls9/f;Ls9/c;ILkotlin/jvm/internal/k;)V

    return-object v0
.end method

.method public bridge synthetic create()Landroidx/compose/ui/Modifier$Node;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->create()Landroidx/compose/foundation/gestures/Draggable2DNode;

    move-result-object v0

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    return v1

    .line 9
    :cond_1
    const-class v2, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    if-eq v2, v3, :cond_2

    .line 16
    .line 17
    return v1

    .line 18
    :cond_2
    check-cast p1, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;

    .line 19
    .line 20
    iget-object v2, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->state:Landroidx/compose/foundation/gestures/Draggable2DState;

    .line 21
    .line 22
    iget-object v3, p1, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->state:Landroidx/compose/foundation/gestures/Draggable2DState;

    .line 23
    .line 24
    invoke-static {v2, v3}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-nez v2, :cond_3

    .line 29
    .line 30
    return v1

    .line 31
    :cond_3
    iget-boolean v2, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->enabled:Z

    .line 32
    .line 33
    iget-boolean v3, p1, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->enabled:Z

    .line 34
    .line 35
    if-eq v2, v3, :cond_4

    .line 36
    .line 37
    return v1

    .line 38
    :cond_4
    iget-object v2, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->interactionSource:Landroidx/compose/foundation/interaction/MutableInteractionSource;

    .line 39
    .line 40
    iget-object v3, p1, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->interactionSource:Landroidx/compose/foundation/interaction/MutableInteractionSource;

    .line 41
    .line 42
    invoke-static {v2, v3}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-nez v2, :cond_5

    .line 47
    .line 48
    return v1

    .line 49
    :cond_5
    iget-boolean v2, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->startDragImmediately:Z

    .line 50
    .line 51
    iget-boolean v3, p1, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->startDragImmediately:Z

    .line 52
    .line 53
    if-eq v2, v3, :cond_6

    .line 54
    .line 55
    return v1

    .line 56
    :cond_6
    iget-object v2, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->onDragStarted:Ls9/f;

    .line 57
    .line 58
    iget-object v3, p1, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->onDragStarted:Ls9/f;

    .line 59
    .line 60
    if-eq v2, v3, :cond_7

    .line 61
    .line 62
    return v1

    .line 63
    :cond_7
    iget-object v2, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->onDragStopped:Ls9/f;

    .line 64
    .line 65
    iget-object v3, p1, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->onDragStopped:Ls9/f;

    .line 66
    .line 67
    if-eq v2, v3, :cond_8

    .line 68
    .line 69
    return v1

    .line 70
    :cond_8
    iget-boolean v2, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->reverseDirection:Z

    .line 71
    .line 72
    iget-boolean p1, p1, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->reverseDirection:Z

    .line 73
    .line 74
    if-eq v2, p1, :cond_9

    .line 75
    .line 76
    return v1

    .line 77
    :cond_9
    return v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->state:Landroidx/compose/foundation/gestures/Draggable2DState;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-boolean v2, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->enabled:Z

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, La5/a;->d(IIZ)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v2, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->interactionSource:Landroidx/compose/foundation/interaction/MutableInteractionSource;

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v2, 0x0

    .line 26
    :goto_0
    add-int/2addr v0, v2

    .line 27
    mul-int/2addr v0, v1

    .line 28
    iget-boolean v2, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->startDragImmediately:Z

    .line 29
    .line 30
    invoke-static {v0, v1, v2}, La5/a;->d(IIZ)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget-object v2, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->onDragStarted:Ls9/f;

    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    add-int/2addr v2, v0

    .line 41
    mul-int/2addr v2, v1

    .line 42
    iget-object v0, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->onDragStopped:Ls9/f;

    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    add-int/2addr v0, v2

    .line 49
    mul-int/2addr v0, v1

    .line 50
    iget-boolean v1, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->reverseDirection:Z

    .line 51
    .line 52
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    add-int/2addr v1, v0

    .line 57
    return v1
.end method

.method public inspectableProperties(Landroidx/compose/ui/platform/InspectorInfo;)V
    .locals 3

    .line 1
    const-string v0, "draggable2D"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroidx/compose/ui/platform/InspectorInfo;->setName(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroidx/compose/ui/platform/InspectorInfo;->getProperties()Landroidx/compose/ui/platform/ValueElementSequence;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "enabled"

    .line 11
    .line 12
    iget-boolean v2, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->enabled:Z

    .line 13
    .line 14
    invoke-static {v2, v0, v1, p1}, La5/a;->f(ZLandroidx/compose/ui/platform/ValueElementSequence;Ljava/lang/String;Landroidx/compose/ui/platform/InspectorInfo;)Landroidx/compose/ui/platform/ValueElementSequence;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "interactionSource"

    .line 19
    .line 20
    iget-object v2, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->interactionSource:Landroidx/compose/foundation/interaction/MutableInteractionSource;

    .line 21
    .line 22
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/ValueElementSequence;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Landroidx/compose/ui/platform/InspectorInfo;->getProperties()Landroidx/compose/ui/platform/ValueElementSequence;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "startDragImmediately"

    .line 30
    .line 31
    iget-boolean v2, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->startDragImmediately:Z

    .line 32
    .line 33
    invoke-static {v2, v0, v1, p1}, La5/a;->f(ZLandroidx/compose/ui/platform/ValueElementSequence;Ljava/lang/String;Landroidx/compose/ui/platform/InspectorInfo;)Landroidx/compose/ui/platform/ValueElementSequence;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const-string v1, "onDragStarted"

    .line 38
    .line 39
    iget-object v2, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->onDragStarted:Ls9/f;

    .line 40
    .line 41
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/ValueElementSequence;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1}, Landroidx/compose/ui/platform/InspectorInfo;->getProperties()Landroidx/compose/ui/platform/ValueElementSequence;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const-string v1, "onDragStopped"

    .line 49
    .line 50
    iget-object v2, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->onDragStopped:Ls9/f;

    .line 51
    .line 52
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/ValueElementSequence;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Landroidx/compose/ui/platform/InspectorInfo;->getProperties()Landroidx/compose/ui/platform/ValueElementSequence;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const-string v1, "reverseDirection"

    .line 60
    .line 61
    iget-boolean v2, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->reverseDirection:Z

    .line 62
    .line 63
    invoke-static {v2, v0, v1, p1}, La5/a;->f(ZLandroidx/compose/ui/platform/ValueElementSequence;Ljava/lang/String;Landroidx/compose/ui/platform/InspectorInfo;)Landroidx/compose/ui/platform/ValueElementSequence;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const-string v0, "state"

    .line 68
    .line 69
    iget-object v1, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->state:Landroidx/compose/foundation/gestures/Draggable2DState;

    .line 70
    .line 71
    invoke-virtual {p1, v0, v1}, Landroidx/compose/ui/platform/ValueElementSequence;->set(Ljava/lang/String;Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public update(Landroidx/compose/foundation/gestures/Draggable2DNode;)V
    .locals 13

    .line 2
    iget-object v1, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->state:Landroidx/compose/foundation/gestures/Draggable2DState;

    .line 3
    sget-object v2, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->CanDrag:Ls9/c;

    .line 4
    iget-boolean v3, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->enabled:Z

    .line 5
    iget-object v4, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->interactionSource:Landroidx/compose/foundation/interaction/MutableInteractionSource;

    .line 6
    iget-boolean v5, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->startDragImmediately:Z

    .line 7
    iget-boolean v6, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->reverseDirection:Z

    .line 8
    iget-object v7, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->onDragStarted:Ls9/f;

    .line 9
    iget-object v8, p0, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->onDragStopped:Ls9/f;

    const/16 v11, 0x300

    const/4 v12, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v0, p1

    .line 10
    invoke-static/range {v0 .. v12}, Landroidx/compose/foundation/gestures/Draggable2DNode;->update$default(Landroidx/compose/foundation/gestures/Draggable2DNode;Landroidx/compose/foundation/gestures/Draggable2DState;Ls9/c;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;ZZLs9/f;Ls9/f;Ls9/c;Ls9/c;ILjava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic update(Landroidx/compose/ui/Modifier$Node;)V
    .locals 0

    .line 1
    check-cast p1, Landroidx/compose/foundation/gestures/Draggable2DNode;

    invoke-virtual {p0, p1}, Landroidx/compose/foundation/gestures/Draggable2DCompatElement;->update(Landroidx/compose/foundation/gestures/Draggable2DNode;)V

    return-void
.end method
