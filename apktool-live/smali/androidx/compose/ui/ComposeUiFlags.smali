.class public final Landroidx/compose/ui/ComposeUiFlags;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation build Landroidx/compose/runtime/internal/StabilityInferred;
    parameters = 0x0
.end annotation

.annotation build Landroidx/compose/ui/ExperimentalComposeUiApi;
.end annotation


# static fields
.field public static final $stable:I

.field public static final INSTANCE:Landroidx/compose/ui/ComposeUiFlags;

.field public static areWindowInsetsRulersEnabled:Z

.field public static isAdaptiveRefreshRateEnabled:Z

.field public static isClearFocusOnResetEnabled:Z

.field public static isFocusActionExitsTouchModeEnabled:Z

.field public static isNestedScrollDispatcherNodeFixEnabled:Z

.field public static isNestedScrollInteropPostFlingFixEnabled:Z

.field public static isNoPinningInFocusRestorationEnabled:Z

.field public static isOutOfFrameDeactivationEnabled:Z

.field public static isPointerInteropFilterDispatchingFixEnabled:Z

.field public static isRectTrackingEnabled:Z

.field public static isRemoveFocusedViewFixEnabled:Z

.field public static isSemanticAutofillEnabled:Z

.field public static isViewFocusFixEnabled:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Landroidx/compose/ui/ComposeUiFlags;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/compose/ui/ComposeUiFlags;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Landroidx/compose/ui/ComposeUiFlags;->INSTANCE:Landroidx/compose/ui/ComposeUiFlags;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    sput-boolean v0, Landroidx/compose/ui/ComposeUiFlags;->isRectTrackingEnabled:Z

    .line 10
    .line 11
    sput-boolean v0, Landroidx/compose/ui/ComposeUiFlags;->isSemanticAutofillEnabled:Z

    .line 12
    .line 13
    sput-boolean v0, Landroidx/compose/ui/ComposeUiFlags;->areWindowInsetsRulersEnabled:Z

    .line 14
    .line 15
    sput-boolean v0, Landroidx/compose/ui/ComposeUiFlags;->isFocusActionExitsTouchModeEnabled:Z

    .line 16
    .line 17
    sput-boolean v0, Landroidx/compose/ui/ComposeUiFlags;->isNoPinningInFocusRestorationEnabled:Z

    .line 18
    .line 19
    sput-boolean v0, Landroidx/compose/ui/ComposeUiFlags;->isOutOfFrameDeactivationEnabled:Z

    .line 20
    .line 21
    sput-boolean v0, Landroidx/compose/ui/ComposeUiFlags;->isClearFocusOnResetEnabled:Z

    .line 22
    .line 23
    sput-boolean v0, Landroidx/compose/ui/ComposeUiFlags;->isAdaptiveRefreshRateEnabled:Z

    .line 24
    .line 25
    sput-boolean v0, Landroidx/compose/ui/ComposeUiFlags;->isPointerInteropFilterDispatchingFixEnabled:Z

    .line 26
    .line 27
    sput-boolean v0, Landroidx/compose/ui/ComposeUiFlags;->isNestedScrollInteropPostFlingFixEnabled:Z

    .line 28
    .line 29
    sput-boolean v0, Landroidx/compose/ui/ComposeUiFlags;->isNestedScrollDispatcherNodeFixEnabled:Z

    .line 30
    .line 31
    const/16 v0, 0x8

    .line 32
    .line 33
    sput v0, Landroidx/compose/ui/ComposeUiFlags;->$stable:I

    .line 34
    .line 35
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic getAreWindowInsetsRulersEnabled$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic isAdaptiveRefreshRateEnabled$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic isClearFocusOnResetEnabled$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic isFocusActionExitsTouchModeEnabled$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic isNestedScrollDispatcherNodeFixEnabled$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic isNestedScrollInteropPostFlingFixEnabled$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic isNoPinningInFocusRestorationEnabled$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic isOutOfFrameDeactivationEnabled$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic isPointerInteropFilterDispatchingFixEnabled$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic isRectTrackingEnabled$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic isRemoveFocusedViewFixEnabled$annotations()V
    .locals 0
    .annotation runtime Ld9/e;
    .end annotation

    .line 1
    return-void
.end method

.method public static synthetic isSemanticAutofillEnabled$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic isViewFocusFixEnabled$annotations()V
    .locals 0

    .line 1
    return-void
.end method
