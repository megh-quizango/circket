.class public final Landroidx/activity/ActivityFlags;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation build Landroidx/activity/ExperimentalActivityApi;
.end annotation


# static fields
.field public static final INSTANCE:Landroidx/activity/ActivityFlags;

.field public static isOnBackPressedLifecycleOrderMaintained:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Landroidx/activity/ActivityFlags;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/activity/ActivityFlags;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Landroidx/activity/ActivityFlags;->INSTANCE:Landroidx/activity/ActivityFlags;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    sput-boolean v0, Landroidx/activity/ActivityFlags;->isOnBackPressedLifecycleOrderMaintained:Z

    .line 10
    .line 11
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

.method public static synthetic isOnBackPressedLifecycleOrderMaintained$annotations()V
    .locals 0

    .line 1
    return-void
.end method
