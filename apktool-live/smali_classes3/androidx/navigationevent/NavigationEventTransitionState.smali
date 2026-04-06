.class public abstract Landroidx/navigationevent/NavigationEventTransitionState;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation build Landroidx/compose/runtime/Immutable;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/navigationevent/NavigationEventTransitionState$Companion;,
        Landroidx/navigationevent/NavigationEventTransitionState$Direction;,
        Landroidx/navigationevent/NavigationEventTransitionState$Idle;,
        Landroidx/navigationevent/NavigationEventTransitionState$InProgress;
    }
.end annotation


# static fields
.field public static final Companion:Landroidx/navigationevent/NavigationEventTransitionState$Companion;

.field public static final TRANSITIONING_BACK:I = -0x1

.field public static final TRANSITIONING_FORWARD:I = 0x1

.field public static final TRANSITIONING_UNKNOWN:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Landroidx/navigationevent/NavigationEventTransitionState$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Landroidx/navigationevent/NavigationEventTransitionState$Companion;-><init>(Lkotlin/jvm/internal/k;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Landroidx/navigationevent/NavigationEventTransitionState;->Companion:Landroidx/navigationevent/NavigationEventTransitionState$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/navigationevent/NavigationEventTransitionState;-><init>()V

    return-void
.end method
