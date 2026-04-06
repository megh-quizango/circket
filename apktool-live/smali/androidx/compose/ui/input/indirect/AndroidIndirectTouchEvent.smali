.class public final Landroidx/compose/ui/input/indirect/AndroidIndirectTouchEvent;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroidx/compose/ui/input/indirect/PlatformIndirectTouchEvent;


# annotations
.annotation build Landroidx/compose/runtime/internal/StabilityInferred;
    parameters = 0x0
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final nativeEvent:Landroid/view/MotionEvent;

.field private final position:J

.field private final type:I

.field private final uptimeMillis:J


# direct methods
.method private constructor <init>(JJILandroid/view/MotionEvent;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Landroidx/compose/ui/input/indirect/AndroidIndirectTouchEvent;->position:J

    .line 4
    iput-wide p3, p0, Landroidx/compose/ui/input/indirect/AndroidIndirectTouchEvent;->uptimeMillis:J

    .line 5
    iput p5, p0, Landroidx/compose/ui/input/indirect/AndroidIndirectTouchEvent;->type:I

    .line 6
    iput-object p6, p0, Landroidx/compose/ui/input/indirect/AndroidIndirectTouchEvent;->nativeEvent:Landroid/view/MotionEvent;

    return-void
.end method

.method public synthetic constructor <init>(JJILandroid/view/MotionEvent;Lkotlin/jvm/internal/k;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Landroidx/compose/ui/input/indirect/AndroidIndirectTouchEvent;-><init>(JJILandroid/view/MotionEvent;)V

    return-void
.end method


# virtual methods
.method public final getNativeEvent$ui_release()Landroid/view/MotionEvent;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/input/indirect/AndroidIndirectTouchEvent;->nativeEvent:Landroid/view/MotionEvent;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPosition-F1C5BW0()J
    .locals 2

    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/indirect/AndroidIndirectTouchEvent;->position:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getType-LxEHWp8()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/compose/ui/input/indirect/AndroidIndirectTouchEvent;->type:I

    .line 2
    .line 3
    return v0
.end method

.method public getUptimeMillis()J
    .locals 2

    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/input/indirect/AndroidIndirectTouchEvent;->uptimeMillis:J

    .line 2
    .line 3
    return-wide v0
.end method
