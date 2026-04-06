.class public abstract Lg1/g;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final a:Lb4/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lb4/c;

    .line 2
    .line 3
    const/16 v1, 0xb

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lb4/c;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lg1/g;->a:Lb4/c;

    .line 9
    .line 10
    return-void
.end method

.method public static a(ILg1/c;)Lg1/d;
    .locals 2

    .line 1
    new-instance v0, Landroidx/core/util/Pools$SynchronizedPool;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroidx/core/util/Pools$SynchronizedPool;-><init>(I)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lg1/d;

    .line 7
    .line 8
    sget-object v1, Lg1/g;->a:Lb4/c;

    .line 9
    .line 10
    invoke-direct {p0, v0, p1, v1}, Lg1/d;-><init>(Landroidx/core/util/Pools$SynchronizedPool;Lg1/c;Lg1/f;)V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method
