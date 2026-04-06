.class public abstract Lp3/e0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final a:Lp3/c0;

.field public static final b:Lp3/d0;

.field public static final c:Lp3/d0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lp3/c0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lp3/e0;->a:Lp3/c0;

    .line 7
    .line 8
    new-instance v0, Lp3/d0;

    .line 9
    .line 10
    const/4 v1, -0x1

    .line 11
    invoke-direct {v0, v1}, Lp3/d0;-><init>(I)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lp3/e0;->b:Lp3/d0;

    .line 15
    .line 16
    new-instance v0, Lp3/d0;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-direct {v0, v1}, Lp3/d0;-><init>(I)V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lp3/e0;->c:Lp3/d0;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public abstract a(II)Lp3/e0;
.end method

.method public abstract b(JJ)Lp3/e0;
.end method

.method public abstract c(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lp3/e0;
.end method

.method public abstract d(ZZ)Lp3/e0;
.end method

.method public abstract e(ZZ)Lp3/e0;
.end method

.method public abstract f()I
.end method
