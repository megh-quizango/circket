.class public final Landroidx/savedstate/serialization/SavedStateCodecUtilsKt;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field private static final booleanArrayDescriptor:Lra/p;

.field private static final charArrayDescriptor:Lra/p;

.field private static final doubleArrayDescriptor:Lra/p;

.field private static final floatArrayDescriptor:Lra/p;

.field private static final intArrayDescriptor:Lra/p;

.field private static final intListDescriptor:Lra/p;

.field private static final longArrayDescriptor:Lra/p;

.field private static final stringArrayDescriptor:Lra/p;

.field private static final stringListDescriptor:Lra/p;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lta/e0;->a:Lta/e0;

    .line 2
    .line 3
    invoke-static {v0}, Lqa/a;->b(Lpa/b;)Lta/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v0, v0, Lta/e;->b:Lta/d;

    .line 8
    .line 9
    sput-object v0, Landroidx/savedstate/serialization/SavedStateCodecUtilsKt;->intListDescriptor:Lra/p;

    .line 10
    .line 11
    sget-object v0, Lta/i1;->a:Lta/i1;

    .line 12
    .line 13
    invoke-static {v0}, Lqa/a;->b(Lpa/b;)Lta/e;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object v1, v1, Lta/e;->b:Lta/d;

    .line 18
    .line 19
    sput-object v1, Landroidx/savedstate/serialization/SavedStateCodecUtilsKt;->stringListDescriptor:Lra/p;

    .line 20
    .line 21
    sget-object v1, Lta/g;->c:Lta/g;

    .line 22
    .line 23
    iget-object v1, v1, Lta/z0;->b:Lta/y0;

    .line 24
    .line 25
    sput-object v1, Landroidx/savedstate/serialization/SavedStateCodecUtilsKt;->booleanArrayDescriptor:Lra/p;

    .line 26
    .line 27
    sget-object v1, Lta/n;->c:Lta/n;

    .line 28
    .line 29
    iget-object v1, v1, Lta/z0;->b:Lta/y0;

    .line 30
    .line 31
    sput-object v1, Landroidx/savedstate/serialization/SavedStateCodecUtilsKt;->charArrayDescriptor:Lra/p;

    .line 32
    .line 33
    sget-object v1, Lta/s;->c:Lta/s;

    .line 34
    .line 35
    iget-object v1, v1, Lta/z0;->b:Lta/y0;

    .line 36
    .line 37
    sput-object v1, Landroidx/savedstate/serialization/SavedStateCodecUtilsKt;->doubleArrayDescriptor:Lra/p;

    .line 38
    .line 39
    sget-object v1, Lta/x;->c:Lta/x;

    .line 40
    .line 41
    iget-object v1, v1, Lta/z0;->b:Lta/y0;

    .line 42
    .line 43
    sput-object v1, Landroidx/savedstate/serialization/SavedStateCodecUtilsKt;->floatArrayDescriptor:Lra/p;

    .line 44
    .line 45
    sget-object v1, Lta/d0;->c:Lta/d0;

    .line 46
    .line 47
    iget-object v1, v1, Lta/z0;->b:Lta/y0;

    .line 48
    .line 49
    sput-object v1, Landroidx/savedstate/serialization/SavedStateCodecUtilsKt;->intArrayDescriptor:Lra/p;

    .line 50
    .line 51
    sget-object v1, Lta/j0;->c:Lta/j0;

    .line 52
    .line 53
    iget-object v1, v1, Lta/z0;->b:Lta/y0;

    .line 54
    .line 55
    sput-object v1, Landroidx/savedstate/serialization/SavedStateCodecUtilsKt;->longArrayDescriptor:Lra/p;

    .line 56
    .line 57
    const-class v1, Ljava/lang/String;

    .line 58
    .line 59
    invoke-static {v1}, Lkotlin/jvm/internal/m0;->a(Ljava/lang/Class;)Lkotlin/jvm/internal/j;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-static {v1, v0}, Lqa/a;->a(Lz9/c;Lpa/b;)Lta/c1;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    iget-object v0, v0, Lta/c1;->c:Lta/c;

    .line 68
    .line 69
    sput-object v0, Landroidx/savedstate/serialization/SavedStateCodecUtilsKt;->stringArrayDescriptor:Lra/p;

    .line 70
    .line 71
    return-void
.end method

.method public static final getBooleanArrayDescriptor()Lra/p;
    .locals 1

    .line 1
    sget-object v0, Landroidx/savedstate/serialization/SavedStateCodecUtilsKt;->booleanArrayDescriptor:Lra/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getCharArrayDescriptor()Lra/p;
    .locals 1

    .line 1
    sget-object v0, Landroidx/savedstate/serialization/SavedStateCodecUtilsKt;->charArrayDescriptor:Lra/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getDoubleArrayDescriptor()Lra/p;
    .locals 1

    .line 1
    sget-object v0, Landroidx/savedstate/serialization/SavedStateCodecUtilsKt;->doubleArrayDescriptor:Lra/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getFloatArrayDescriptor()Lra/p;
    .locals 1

    .line 1
    sget-object v0, Landroidx/savedstate/serialization/SavedStateCodecUtilsKt;->floatArrayDescriptor:Lra/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getIntArrayDescriptor()Lra/p;
    .locals 1

    .line 1
    sget-object v0, Landroidx/savedstate/serialization/SavedStateCodecUtilsKt;->intArrayDescriptor:Lra/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getIntListDescriptor()Lra/p;
    .locals 1

    .line 1
    sget-object v0, Landroidx/savedstate/serialization/SavedStateCodecUtilsKt;->intListDescriptor:Lra/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getLongArrayDescriptor()Lra/p;
    .locals 1

    .line 1
    sget-object v0, Landroidx/savedstate/serialization/SavedStateCodecUtilsKt;->longArrayDescriptor:Lra/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final getStringArrayDescriptor()Lra/p;
    .locals 1

    .line 1
    sget-object v0, Landroidx/savedstate/serialization/SavedStateCodecUtilsKt;->stringArrayDescriptor:Lra/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic getStringArrayDescriptor$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final getStringListDescriptor()Lra/p;
    .locals 1

    .line 1
    sget-object v0, Landroidx/savedstate/serialization/SavedStateCodecUtilsKt;->stringListDescriptor:Lra/p;

    .line 2
    .line 3
    return-object v0
.end method
