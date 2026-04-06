.class public final Landroidx/datastore/core/DataStoreInMemoryCache;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private final cachedValue:Lha/v0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lha/v0;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Landroidx/datastore/core/UnInitialized;->INSTANCE:Landroidx/datastore/core/UnInitialized;

    .line 5
    .line 6
    const-string v1, "null cannot be cast to non-null type androidx.datastore.core.State<T of androidx.datastore.core.DataStoreInMemoryCache>"

    .line 7
    .line 8
    invoke-static {v0, v1}, Lkotlin/jvm/internal/s;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, Lha/o1;->a(Ljava/lang/Object;)Lha/n1;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Landroidx/datastore/core/DataStoreInMemoryCache;->cachedValue:Lha/v0;

    .line 16
    .line 17
    return-void
.end method

.method private static synthetic getCachedValue$annotations()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final getCurrentState()Landroidx/datastore/core/State;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/datastore/core/State<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/datastore/core/DataStoreInMemoryCache;->cachedValue:Lha/v0;

    .line 2
    .line 3
    check-cast v0, Lha/n1;

    .line 4
    .line 5
    invoke-virtual {v0}, Lha/n1;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroidx/datastore/core/State;

    .line 10
    .line 11
    return-object v0
.end method

.method public final getFlow()Lha/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lha/j;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/datastore/core/DataStoreInMemoryCache;->cachedValue:Lha/v0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final tryUpdate(Landroidx/datastore/core/State;)Landroidx/datastore/core/State;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/datastore/core/State<",
            "TT;>;)",
            "Landroidx/datastore/core/State<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "newState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/datastore/core/DataStoreInMemoryCache;->cachedValue:Lha/v0;

    .line 7
    .line 8
    :cond_0
    move-object v1, v0

    .line 9
    check-cast v1, Lha/n1;

    .line 10
    .line 11
    invoke-virtual {v1}, Lha/n1;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    move-object v3, v2

    .line 16
    check-cast v3, Landroidx/datastore/core/State;

    .line 17
    .line 18
    instance-of v4, v3, Landroidx/datastore/core/ReadException;

    .line 19
    .line 20
    if-eqz v4, :cond_1

    .line 21
    .line 22
    const/4 v4, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    sget-object v4, Landroidx/datastore/core/UnInitialized;->INSTANCE:Landroidx/datastore/core/UnInitialized;

    .line 25
    .line 26
    invoke-static {v3, v4}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    :goto_0
    if-eqz v4, :cond_2

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    instance-of v4, v3, Landroidx/datastore/core/Data;

    .line 34
    .line 35
    if-eqz v4, :cond_3

    .line 36
    .line 37
    invoke-virtual {p1}, Landroidx/datastore/core/State;->getVersion()I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    invoke-virtual {v3}, Landroidx/datastore/core/State;->getVersion()I

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-le v4, v5, :cond_4

    .line 46
    .line 47
    :goto_1
    move-object v3, p1

    .line 48
    goto :goto_2

    .line 49
    :cond_3
    instance-of v4, v3, Landroidx/datastore/core/Final;

    .line 50
    .line 51
    if-eqz v4, :cond_7

    .line 52
    .line 53
    :cond_4
    :goto_2
    if-nez v2, :cond_5

    .line 54
    .line 55
    sget-object v2, Lia/r;->a:Lja/x;

    .line 56
    .line 57
    :cond_5
    if-nez v3, :cond_6

    .line 58
    .line 59
    sget-object v4, Lia/r;->a:Lja/x;

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_6
    move-object v4, v3

    .line 63
    :goto_3
    invoke-virtual {v1, v2, v4}, Lha/n1;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_0

    .line 68
    .line 69
    return-object v3

    .line 70
    :cond_7
    new-instance p1, Ld9/o;

    .line 71
    .line 72
    invoke-direct {p1}, Ld9/o;-><init>()V

    .line 73
    .line 74
    .line 75
    throw p1
.end method
