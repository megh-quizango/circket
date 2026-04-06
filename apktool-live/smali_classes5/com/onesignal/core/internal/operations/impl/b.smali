.class public final Lcom/onesignal/core/internal/operations/impl/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ll5/f;
.implements Lp5/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/onesignal/core/internal/operations/impl/b$a;,
        Lcom/onesignal/core/internal/operations/impl/b$b;
    }
.end annotation


# instance fields
.field private final _configModelStore:Lcom/onesignal/core/internal/config/b;

.field private final _newRecordState:Ly7/a;

.field private final _operationModelStore:Lcom/onesignal/core/internal/operations/impl/a;

.field private final _time:Lq5/a;

.field private coroutineScope:Lea/c0;

.field private enqueueIntoBucket:I

.field private final executorsMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ll5/d;",
            ">;"
        }
    .end annotation
.end field

.field private final initialized:Lea/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lea/r;"
        }
    .end annotation
.end field

.field private paused:Z

.field private final queue:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/onesignal/core/internal/operations/impl/b$b;",
            ">;"
        }
    .end annotation
.end field

.field private final retryWaiter:Lcom/onesignal/common/threading/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/onesignal/common/threading/d;"
        }
    .end annotation
.end field

.field private final waiter:Lcom/onesignal/common/threading/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/onesignal/common/threading/d;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;Lcom/onesignal/core/internal/operations/impl/a;Lcom/onesignal/core/internal/config/b;Lq5/a;Ly7/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Ll5/d;",
            ">;",
            "Lcom/onesignal/core/internal/operations/impl/a;",
            "Lcom/onesignal/core/internal/config/b;",
            "Lq5/a;",
            "Ly7/a;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "executors"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "_operationModelStore"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "_configModelStore"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "_time"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "_newRecordState"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p2, p0, Lcom/onesignal/core/internal/operations/impl/b;->_operationModelStore:Lcom/onesignal/core/internal/operations/impl/a;

    .line 30
    .line 31
    iput-object p3, p0, Lcom/onesignal/core/internal/operations/impl/b;->_configModelStore:Lcom/onesignal/core/internal/config/b;

    .line 32
    .line 33
    iput-object p4, p0, Lcom/onesignal/core/internal/operations/impl/b;->_time:Lq5/a;

    .line 34
    .line 35
    iput-object p5, p0, Lcom/onesignal/core/internal/operations/impl/b;->_newRecordState:Ly7/a;

    .line 36
    .line 37
    new-instance p2, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object p2, p0, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 43
    .line 44
    new-instance p2, Lcom/onesignal/common/threading/d;

    .line 45
    .line 46
    invoke-direct {p2}, Lcom/onesignal/common/threading/d;-><init>()V

    .line 47
    .line 48
    .line 49
    iput-object p2, p0, Lcom/onesignal/core/internal/operations/impl/b;->waiter:Lcom/onesignal/common/threading/d;

    .line 50
    .line 51
    new-instance p2, Lcom/onesignal/common/threading/d;

    .line 52
    .line 53
    invoke-direct {p2}, Lcom/onesignal/common/threading/d;-><init>()V

    .line 54
    .line 55
    .line 56
    iput-object p2, p0, Lcom/onesignal/core/internal/operations/impl/b;->retryWaiter:Lcom/onesignal/common/threading/d;

    .line 57
    .line 58
    const-string p2, "OpRepo"

    .line 59
    .line 60
    invoke-static {p2}, Lea/f0;->L(Ljava/lang/String;)Lea/a1;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    invoke-static {p2}, Lcom/bumptech/glide/d;->b(Li9/j;)Lja/c;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    iput-object p2, p0, Lcom/onesignal/core/internal/operations/impl/b;->coroutineScope:Lea/c0;

    .line 69
    .line 70
    invoke-static {}, Lea/f0;->b()Lea/s;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    iput-object p2, p0, Lcom/onesignal/core/internal/operations/impl/b;->initialized:Lea/r;

    .line 75
    .line 76
    new-instance p2, Ljava/util/LinkedHashMap;

    .line 77
    .line 78
    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 79
    .line 80
    .line 81
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 86
    .line 87
    .line 88
    move-result p3

    .line 89
    if-eqz p3, :cond_1

    .line 90
    .line 91
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p3

    .line 95
    check-cast p3, Ll5/d;

    .line 96
    .line 97
    invoke-interface {p3}, Ll5/d;->getOperations()Ljava/util/List;

    .line 98
    .line 99
    .line 100
    move-result-object p4

    .line 101
    invoke-interface {p4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 102
    .line 103
    .line 104
    move-result-object p4

    .line 105
    :goto_0
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    .line 106
    .line 107
    .line 108
    move-result p5

    .line 109
    if-eqz p5, :cond_0

    .line 110
    .line 111
    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p5

    .line 115
    check-cast p5, Ljava/lang/String;

    .line 116
    .line 117
    invoke-interface {p2, p5, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_1
    iput-object p2, p0, Lcom/onesignal/core/internal/operations/impl/b;->executorsMap:Ljava/util/Map;

    .line 122
    .line 123
    return-void
.end method

.method public static final synthetic access$getEnqueueIntoBucket$p(Lcom/onesignal/core/internal/operations/impl/b;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/onesignal/core/internal/operations/impl/b;->enqueueIntoBucket:I

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic access$getRetryWaiter$p(Lcom/onesignal/core/internal/operations/impl/b;)Lcom/onesignal/common/threading/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/onesignal/core/internal/operations/impl/b;->retryWaiter:Lcom/onesignal/common/threading/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getWaiter$p(Lcom/onesignal/core/internal/operations/impl/b;)Lcom/onesignal/common/threading/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/onesignal/core/internal/operations/impl/b;->waiter:Lcom/onesignal/common/threading/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$processQueueForever(Lcom/onesignal/core/internal/operations/impl/b;Li9/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/onesignal/core/internal/operations/impl/b;->processQueueForever(Li9/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$waitForNewOperationAndExecutionInterval(Lcom/onesignal/core/internal/operations/impl/b;Li9/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/onesignal/core/internal/operations/impl/b;->waitForNewOperationAndExecutionInterval(Li9/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getExecuteBucket()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/onesignal/core/internal/operations/impl/b;->enqueueIntoBucket:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 8
    .line 9
    return v0
.end method

.method private final getGroupableOperations(Lcom/onesignal/core/internal/operations/impl/b$b;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/onesignal/core/internal/operations/impl/b$b;",
            ")",
            "Ljava/util/List<",
            "Lcom/onesignal/core/internal/operations/impl/b$b;",
            ">;"
        }
    .end annotation

    .line 1
    filled-new-array {p1}, [Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Le9/d0;->j([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ll5/g;->getGroupComparisonType()Ll5/c;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v2, Ll5/c;->NONE:Ll5/c;

    .line 18
    .line 19
    if-ne v1, v2, :cond_0

    .line 20
    .line 21
    goto/16 :goto_4

    .line 22
    .line 23
    :cond_0
    invoke-virtual {p1}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Ll5/g;->getGroupComparisonType()Ll5/c;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    sget-object v2, Ll5/c;->CREATE:Ll5/c;

    .line 32
    .line 33
    if-ne v1, v2, :cond_1

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1}, Ll5/g;->getCreateComparisonKey()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-virtual {p1}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v1}, Ll5/g;->getModifyComparisonKey()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    :goto_0
    iget-object v2, p0, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 53
    .line 54
    invoke-static {v2}, Le9/m0;->S(Ljava/lang/Iterable;)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    :cond_2
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-eqz v3, :cond_7

    .line 67
    .line 68
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    check-cast v3, Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-virtual {v4}, Ll5/g;->getGroupComparisonType()Ll5/c;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    sget-object v5, Ll5/c;->CREATE:Ll5/c;

    .line 83
    .line 84
    if-ne v4, v5, :cond_3

    .line 85
    .line 86
    invoke-virtual {v3}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    invoke-virtual {v4}, Ll5/g;->getCreateComparisonKey()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    goto :goto_2

    .line 95
    :cond_3
    invoke-virtual {v3}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    invoke-virtual {v4}, Ll5/g;->getModifyComparisonKey()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    :goto_2
    const-string v5, ""

    .line 104
    .line 105
    invoke-static {v4, v5}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v6

    .line 109
    if-eqz v6, :cond_5

    .line 110
    .line 111
    invoke-static {v1, v5}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    if-nez v5, :cond_4

    .line 116
    .line 117
    goto :goto_3

    .line 118
    :cond_4
    new-instance p1, Ljava/lang/Exception;

    .line 119
    .line 120
    const-string v0, "Both comparison keys can not be blank!"

    .line 121
    .line 122
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    throw p1

    .line 126
    :cond_5
    :goto_3
    iget-object v5, p0, Lcom/onesignal/core/internal/operations/impl/b;->_newRecordState:Ly7/a;

    .line 127
    .line 128
    invoke-virtual {v3}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 129
    .line 130
    .line 131
    move-result-object v6

    .line 132
    invoke-virtual {v6}, Ll5/g;->getApplyToRecordId()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    invoke-virtual {v5, v6}, Ly7/a;->canAccess(Ljava/lang/String;)Z

    .line 137
    .line 138
    .line 139
    move-result v5

    .line 140
    if-nez v5, :cond_6

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_6
    invoke-static {v4, v1}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v4

    .line 147
    if-eqz v4, :cond_2

    .line 148
    .line 149
    iget-object v4, p0, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 150
    .line 151
    invoke-interface {v4, v3}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    goto :goto_1

    .line 158
    :cond_7
    :goto_4
    return-object v0
.end method

.method private final internalEnqueue(Lcom/onesignal/core/internal/operations/impl/b$b;ZZLjava/lang/Integer;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    if-eqz v4, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_2

    .line 19
    :cond_0
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-eqz v4, :cond_2

    .line 28
    .line 29
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    check-cast v4, Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 34
    .line 35
    invoke-virtual {v4}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v4}, Lcom/onesignal/common/modeling/i;->getId()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    invoke-virtual {p1}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    invoke-virtual {v5}, Lcom/onesignal/common/modeling/i;->getId()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-static {v4, v5}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    if-eqz v4, :cond_1

    .line 56
    .line 57
    new-instance p2, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 60
    .line 61
    .line 62
    const-string p3, "OperationRepo: internalEnqueue - operation.id: "

    .line 63
    .line 64
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1}, Lcom/onesignal/common/modeling/i;->getId()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string p1, " already exists in the queue."

    .line 79
    .line 80
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-static {p1, v3, v2, v3}, Lcom/onesignal/debug/internal/logging/b;->debug$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 88
    .line 89
    .line 90
    monitor-exit v0

    .line 91
    return-void

    .line 92
    :cond_2
    :goto_0
    if-eqz p4, :cond_3

    .line 93
    .line 94
    :try_start_1
    iget-object v1, p0, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 95
    .line 96
    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    .line 97
    .line 98
    .line 99
    move-result p4

    .line 100
    invoke-interface {v1, p4, p1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_3
    iget-object p4, p0, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 105
    .line 106
    invoke-interface {p4, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 107
    .line 108
    .line 109
    :goto_1
    monitor-exit v0

    .line 110
    if-eqz p3, :cond_4

    .line 111
    .line 112
    iget-object p3, p0, Lcom/onesignal/core/internal/operations/impl/b;->_operationModelStore:Lcom/onesignal/core/internal/operations/impl/a;

    .line 113
    .line 114
    invoke-virtual {p1}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-static {p3, p1, v3, v2, v3}, Lcom/onesignal/common/modeling/b;->add$default(Lcom/onesignal/common/modeling/c;Lcom/onesignal/common/modeling/i;Ljava/lang/String;ILjava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    :cond_4
    iget-object p1, p0, Lcom/onesignal/core/internal/operations/impl/b;->waiter:Lcom/onesignal/common/threading/d;

    .line 122
    .line 123
    new-instance p3, Lcom/onesignal/core/internal/operations/impl/b$a;

    .line 124
    .line 125
    const-wide/16 v0, 0x0

    .line 126
    .line 127
    invoke-direct {p3, p2, v0, v1}, Lcom/onesignal/core/internal/operations/impl/b$a;-><init>(ZJ)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1, p3}, Lcom/onesignal/common/threading/d;->wake(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :goto_2
    monitor-exit v0

    .line 135
    throw p1
.end method

.method public static synthetic internalEnqueue$default(Lcom/onesignal/core/internal/operations/impl/b;Lcom/onesignal/core/internal/operations/impl/b$b;ZZLjava/lang/Integer;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p5, p5, 0x8

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/onesignal/core/internal/operations/impl/b;->internalEnqueue(Lcom/onesignal/core/internal/operations/impl/b$b;ZZLjava/lang/Integer;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private final processQueueForever(Li9/e;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li9/e<",
            "-",
            "Ld9/r0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/onesignal/core/internal/operations/impl/b$g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/onesignal/core/internal/operations/impl/b$g;

    .line 7
    .line 8
    iget v1, v0, Lcom/onesignal/core/internal/operations/impl/b$g;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/onesignal/core/internal/operations/impl/b$g;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/onesignal/core/internal/operations/impl/b$g;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/onesignal/core/internal/operations/impl/b$g;-><init>(Lcom/onesignal/core/internal/operations/impl/b;Li9/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/onesignal/core/internal/operations/impl/b$g;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lj9/a;->j:Lj9/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/onesignal/core/internal/operations/impl/b$g;->label:I

    .line 30
    .line 31
    const/4 v3, 0x4

    .line 32
    const/4 v4, 0x3

    .line 33
    const/4 v5, 0x2

    .line 34
    const/4 v6, 0x1

    .line 35
    if-eqz v2, :cond_5

    .line 36
    .line 37
    if-eq v2, v6, :cond_4

    .line 38
    .line 39
    if-eq v2, v5, :cond_3

    .line 40
    .line 41
    if-eq v2, v4, :cond_2

    .line 42
    .line 43
    if-ne v2, v3, :cond_1

    .line 44
    .line 45
    iget-object v2, v0, Lcom/onesignal/core/internal/operations/impl/b$g;->L$0:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v2, Lcom/onesignal/core/internal/operations/impl/b;

    .line 48
    .line 49
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    goto/16 :goto_5

    .line 53
    .line 54
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 55
    .line 56
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    .line 58
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p1

    .line 62
    :cond_2
    iget-object v2, v0, Lcom/onesignal/core/internal/operations/impl/b$g;->L$0:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v2, Lcom/onesignal/core/internal/operations/impl/b;

    .line 65
    .line 66
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_3
    iget-object v2, v0, Lcom/onesignal/core/internal/operations/impl/b$g;->L$0:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v2, Lcom/onesignal/core/internal/operations/impl/b;

    .line 73
    .line 74
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    goto :goto_3

    .line 78
    :cond_4
    iget-object v2, v0, Lcom/onesignal/core/internal/operations/impl/b$g;->L$0:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v2, Lcom/onesignal/core/internal/operations/impl/b;

    .line 81
    .line 82
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_5
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iput-object p0, v0, Lcom/onesignal/core/internal/operations/impl/b$g;->L$0:Ljava/lang/Object;

    .line 90
    .line 91
    iput v6, v0, Lcom/onesignal/core/internal/operations/impl/b$g;->label:I

    .line 92
    .line 93
    invoke-direct {p0, v0}, Lcom/onesignal/core/internal/operations/impl/b;->waitForNewOperationAndExecutionInterval(Li9/e;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    if-ne p1, v1, :cond_6

    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_6
    move-object v2, p0

    .line 101
    :goto_1
    iget p1, v2, Lcom/onesignal/core/internal/operations/impl/b;->enqueueIntoBucket:I

    .line 102
    .line 103
    add-int/2addr p1, v6

    .line 104
    iput p1, v2, Lcom/onesignal/core/internal/operations/impl/b;->enqueueIntoBucket:I

    .line 105
    .line 106
    :cond_7
    :goto_2
    iget-boolean p1, v2, Lcom/onesignal/core/internal/operations/impl/b;->paused:Z

    .line 107
    .line 108
    const/4 v7, 0x0

    .line 109
    if-eqz p1, :cond_8

    .line 110
    .line 111
    const-string p1, "OperationRepo is paused"

    .line 112
    .line 113
    invoke-static {p1, v7, v5, v7}, Lcom/onesignal/debug/internal/logging/b;->debug$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 117
    .line 118
    return-object p1

    .line 119
    :cond_8
    invoke-direct {v2}, Lcom/onesignal/core/internal/operations/impl/b;->getExecuteBucket()I

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    invoke-virtual {v2, p1}, Lcom/onesignal/core/internal/operations/impl/b;->getNextOps$com_onesignal_core(I)Ljava/util/List;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    new-instance v8, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    const-string v9, "processQueueForever:ops:\n"

    .line 130
    .line 131
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v8, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v8

    .line 141
    invoke-static {v8, v7, v5, v7}, Lcom/onesignal/debug/internal/logging/b;->debug$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    if-eqz p1, :cond_a

    .line 145
    .line 146
    iput-object v2, v0, Lcom/onesignal/core/internal/operations/impl/b$g;->L$0:Ljava/lang/Object;

    .line 147
    .line 148
    iput v5, v0, Lcom/onesignal/core/internal/operations/impl/b$g;->label:I

    .line 149
    .line 150
    invoke-virtual {v2, p1, v0}, Lcom/onesignal/core/internal/operations/impl/b;->executeOperations$com_onesignal_core(Ljava/util/List;Li9/e;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    if-ne p1, v1, :cond_9

    .line 155
    .line 156
    goto :goto_4

    .line 157
    :cond_9
    :goto_3
    iget-object p1, v2, Lcom/onesignal/core/internal/operations/impl/b;->_configModelStore:Lcom/onesignal/core/internal/config/b;

    .line 158
    .line 159
    invoke-virtual {p1}, Lcom/onesignal/common/modeling/m;->getModel()Lcom/onesignal/common/modeling/i;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    check-cast p1, Lcom/onesignal/core/internal/config/a;

    .line 164
    .line 165
    invoke-virtual {p1}, Lcom/onesignal/core/internal/config/a;->getOpRepoPostWakeDelay()J

    .line 166
    .line 167
    .line 168
    move-result-wide v7

    .line 169
    iput-object v2, v0, Lcom/onesignal/core/internal/operations/impl/b$g;->L$0:Ljava/lang/Object;

    .line 170
    .line 171
    iput v4, v0, Lcom/onesignal/core/internal/operations/impl/b$g;->label:I

    .line 172
    .line 173
    invoke-static {v7, v8, v0}, Lea/f0;->o(JLi9/e;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    if-ne p1, v1, :cond_7

    .line 178
    .line 179
    goto :goto_4

    .line 180
    :cond_a
    iput-object v2, v0, Lcom/onesignal/core/internal/operations/impl/b$g;->L$0:Ljava/lang/Object;

    .line 181
    .line 182
    iput v3, v0, Lcom/onesignal/core/internal/operations/impl/b$g;->label:I

    .line 183
    .line 184
    invoke-direct {v2, v0}, Lcom/onesignal/core/internal/operations/impl/b;->waitForNewOperationAndExecutionInterval(Li9/e;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    if-ne p1, v1, :cond_b

    .line 189
    .line 190
    :goto_4
    return-object v1

    .line 191
    :cond_b
    :goto_5
    iget p1, v2, Lcom/onesignal/core/internal/operations/impl/b;->enqueueIntoBucket:I

    .line 192
    .line 193
    add-int/2addr p1, v6

    .line 194
    iput p1, v2, Lcom/onesignal/core/internal/operations/impl/b;->enqueueIntoBucket:I

    .line 195
    .line 196
    goto :goto_2
.end method

.method private final waitForNewOperationAndExecutionInterval(Li9/e;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li9/e<",
            "-",
            "Ld9/r0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/onesignal/core/internal/operations/impl/b$i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/onesignal/core/internal/operations/impl/b$i;

    .line 7
    .line 8
    iget v1, v0, Lcom/onesignal/core/internal/operations/impl/b$i;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/onesignal/core/internal/operations/impl/b$i;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/onesignal/core/internal/operations/impl/b$i;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/onesignal/core/internal/operations/impl/b$i;-><init>(Lcom/onesignal/core/internal/operations/impl/b;Li9/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/onesignal/core/internal/operations/impl/b$i;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lj9/a;->j:Lj9/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/onesignal/core/internal/operations/impl/b$i;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object v2, v0, Lcom/onesignal/core/internal/operations/impl/b$i;->L$1:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v2, Lkotlin/jvm/internal/l0;

    .line 42
    .line 43
    iget-object v4, v0, Lcom/onesignal/core/internal/operations/impl/b$i;->L$0:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v4, Lcom/onesignal/core/internal/operations/impl/b;

    .line 46
    .line 47
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto :goto_4

    .line 51
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p1

    .line 59
    :cond_2
    iget-object v2, v0, Lcom/onesignal/core/internal/operations/impl/b$i;->L$2:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v2, Lkotlin/jvm/internal/l0;

    .line 62
    .line 63
    iget-object v4, v0, Lcom/onesignal/core/internal/operations/impl/b$i;->L$1:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v4, Lkotlin/jvm/internal/l0;

    .line 66
    .line 67
    iget-object v5, v0, Lcom/onesignal/core/internal/operations/impl/b$i;->L$0:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v5, Lcom/onesignal/core/internal/operations/impl/b;

    .line 70
    .line 71
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    invoke-static {p1}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    new-instance v2, Lkotlin/jvm/internal/l0;

    .line 79
    .line 80
    invoke-direct {v2}, Lkotlin/jvm/internal/l0;-><init>()V

    .line 81
    .line 82
    .line 83
    iget-object p1, p0, Lcom/onesignal/core/internal/operations/impl/b;->waiter:Lcom/onesignal/common/threading/d;

    .line 84
    .line 85
    iput-object p0, v0, Lcom/onesignal/core/internal/operations/impl/b$i;->L$0:Ljava/lang/Object;

    .line 86
    .line 87
    iput-object v2, v0, Lcom/onesignal/core/internal/operations/impl/b$i;->L$1:Ljava/lang/Object;

    .line 88
    .line 89
    iput-object v2, v0, Lcom/onesignal/core/internal/operations/impl/b$i;->L$2:Ljava/lang/Object;

    .line 90
    .line 91
    iput v4, v0, Lcom/onesignal/core/internal/operations/impl/b$i;->label:I

    .line 92
    .line 93
    invoke-virtual {p1, v0}, Lcom/onesignal/common/threading/d;->waitForWake(Li9/e;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    if-ne p1, v1, :cond_4

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_4
    move-object v5, p0

    .line 101
    move-object v4, v2

    .line 102
    :goto_1
    iput-object p1, v2, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 103
    .line 104
    iget-object p1, v5, Lcom/onesignal/core/internal/operations/impl/b;->_configModelStore:Lcom/onesignal/core/internal/config/b;

    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/onesignal/common/modeling/m;->getModel()Lcom/onesignal/common/modeling/i;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    check-cast p1, Lcom/onesignal/core/internal/config/a;

    .line 111
    .line 112
    invoke-virtual {p1}, Lcom/onesignal/core/internal/config/a;->getOpRepoExecutionInterval()J

    .line 113
    .line 114
    .line 115
    move-result-wide v6

    .line 116
    iget-object p1, v4, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast p1, Lcom/onesignal/core/internal/operations/impl/b$a;

    .line 119
    .line 120
    invoke-virtual {p1}, Lcom/onesignal/core/internal/operations/impl/b$a;->getPreviousWaitedTime()J

    .line 121
    .line 122
    .line 123
    move-result-wide v8

    .line 124
    sub-long/2addr v6, v8

    .line 125
    move-object v2, v4

    .line 126
    move-object v4, v5

    .line 127
    :goto_2
    iget-object p1, v2, Lkotlin/jvm/internal/l0;->j:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast p1, Lcom/onesignal/core/internal/operations/impl/b$a;

    .line 130
    .line 131
    invoke-virtual {p1}, Lcom/onesignal/core/internal/operations/impl/b$a;->getForce()Z

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    if-nez p1, :cond_7

    .line 136
    .line 137
    new-instance p1, Lcom/onesignal/core/internal/operations/impl/b$j;

    .line 138
    .line 139
    const/4 v5, 0x0

    .line 140
    invoke-direct {p1, v2, v4, v5}, Lcom/onesignal/core/internal/operations/impl/b$j;-><init>(Lkotlin/jvm/internal/l0;Lcom/onesignal/core/internal/operations/impl/b;Li9/e;)V

    .line 141
    .line 142
    .line 143
    iput-object v4, v0, Lcom/onesignal/core/internal/operations/impl/b$i;->L$0:Ljava/lang/Object;

    .line 144
    .line 145
    iput-object v2, v0, Lcom/onesignal/core/internal/operations/impl/b$i;->L$1:Ljava/lang/Object;

    .line 146
    .line 147
    iput-object v5, v0, Lcom/onesignal/core/internal/operations/impl/b$i;->L$2:Ljava/lang/Object;

    .line 148
    .line 149
    iput v3, v0, Lcom/onesignal/core/internal/operations/impl/b$i;->label:I

    .line 150
    .line 151
    invoke-static {v6, v7, p1, v0}, Lcom/bumptech/glide/d;->x0(JLs9/e;Li9/e;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    if-ne p1, v1, :cond_5

    .line 156
    .line 157
    :goto_3
    return-object v1

    .line 158
    :cond_5
    :goto_4
    if-nez p1, :cond_6

    .line 159
    .line 160
    goto :goto_5

    .line 161
    :cond_6
    iget-object p1, v4, Lcom/onesignal/core/internal/operations/impl/b;->_configModelStore:Lcom/onesignal/core/internal/config/b;

    .line 162
    .line 163
    invoke-virtual {p1}, Lcom/onesignal/common/modeling/m;->getModel()Lcom/onesignal/common/modeling/i;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    check-cast p1, Lcom/onesignal/core/internal/config/a;

    .line 168
    .line 169
    invoke-virtual {p1}, Lcom/onesignal/core/internal/config/a;->getOpRepoExecutionInterval()J

    .line 170
    .line 171
    .line 172
    move-result-wide v6

    .line 173
    goto :goto_2

    .line 174
    :cond_7
    :goto_5
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 175
    .line 176
    return-object p1
.end method


# virtual methods
.method public awaitInitialized(Li9/e;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li9/e<",
            "-",
            "Ld9/r0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/onesignal/core/internal/operations/impl/b;->initialized:Lea/r;

    .line 2
    .line 3
    check-cast v0, Lea/s;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lea/s;->a0(Li9/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    sget-object v0, Lj9/a;->j:Lj9/a;

    .line 10
    .line 11
    if-ne p1, v0, :cond_0

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 15
    .line 16
    return-object p1
.end method

.method public containsInstanceOf(Lz9/c;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ll5/g;",
            ">(",
            "Lz9/c;",
            ")Z"
        }
    .end annotation

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object v1, p0, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_2

    .line 32
    .line 33
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 38
    .line 39
    invoke-virtual {v3}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    move-object v4, p1

    .line 44
    check-cast v4, Lkotlin/jvm/internal/j;

    .line 45
    .line 46
    invoke-virtual {v4, v3}, Lkotlin/jvm/internal/j;->d(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    if-eqz v3, :cond_1

    .line 51
    .line 52
    const/4 v2, 0x1

    .line 53
    :cond_2
    :goto_0
    monitor-exit v0

    .line 54
    return v2

    .line 55
    :goto_1
    monitor-exit v0

    .line 56
    throw p1
.end method

.method public final delayBeforeNextExecution(ILjava/lang/Integer;Li9/e;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Integer;",
            "Li9/e<",
            "-",
            "Ld9/r0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "retryAfterSeconds: "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-static {v0, v1, v2, v1}, Lcom/onesignal/debug/internal/logging/b;->debug$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    int-to-long v3, p2

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const-wide/16 v3, 0x0

    .line 29
    .line 30
    :goto_0
    int-to-long p1, p1

    .line 31
    iget-object v0, p0, Lcom/onesignal/core/internal/operations/impl/b;->_configModelStore:Lcom/onesignal/core/internal/config/b;

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/onesignal/common/modeling/m;->getModel()Lcom/onesignal/common/modeling/i;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Lcom/onesignal/core/internal/config/a;

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/onesignal/core/internal/config/a;->getOpRepoDefaultFailRetryBackoff()J

    .line 40
    .line 41
    .line 42
    move-result-wide v5

    .line 43
    mul-long/2addr v5, p1

    .line 44
    const/16 p1, 0x3e8

    .line 45
    .line 46
    int-to-long p1, p1

    .line 47
    mul-long/2addr v3, p1

    .line 48
    invoke-static {v5, v6, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 49
    .line 50
    .line 51
    move-result-wide p1

    .line 52
    const-wide/16 v3, 0x1

    .line 53
    .line 54
    cmp-long v0, p1, v3

    .line 55
    .line 56
    sget-object v3, Ld9/r0;->a:Ld9/r0;

    .line 57
    .line 58
    if-gez v0, :cond_1

    .line 59
    .line 60
    return-object v3

    .line 61
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    const-string v4, "Operations being delay for: "

    .line 64
    .line 65
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string v4, " ms"

    .line 72
    .line 73
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-static {v0, v1, v2, v1}, Lcom/onesignal/debug/internal/logging/b;->error$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    new-instance v0, Lcom/onesignal/core/internal/operations/impl/b$c;

    .line 84
    .line 85
    invoke-direct {v0, p0, v1}, Lcom/onesignal/core/internal/operations/impl/b$c;-><init>(Lcom/onesignal/core/internal/operations/impl/b;Li9/e;)V

    .line 86
    .line 87
    .line 88
    invoke-static {p1, p2, v0, p3}, Lcom/bumptech/glide/d;->x0(JLs9/e;Li9/e;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    sget-object p2, Lj9/a;->j:Lj9/a;

    .line 93
    .line 94
    if-ne p1, p2, :cond_2

    .line 95
    .line 96
    return-object p1

    .line 97
    :cond_2
    return-object v3
.end method

.method public final delayForPostCreate(JLi9/e;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Li9/e<",
            "-",
            "Ld9/r0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/onesignal/core/internal/operations/impl/b$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/onesignal/core/internal/operations/impl/b$d;

    .line 7
    .line 8
    iget v1, v0, Lcom/onesignal/core/internal/operations/impl/b$d;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/onesignal/core/internal/operations/impl/b$d;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/onesignal/core/internal/operations/impl/b$d;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/onesignal/core/internal/operations/impl/b$d;-><init>(Lcom/onesignal/core/internal/operations/impl/b;Li9/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/onesignal/core/internal/operations/impl/b$d;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lj9/a;->j:Lj9/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/onesignal/core/internal/operations/impl/b$d;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-wide p1, v0, Lcom/onesignal/core/internal/operations/impl/b$d;->J$0:J

    .line 37
    .line 38
    iget-object v0, v0, Lcom/onesignal/core/internal/operations/impl/b$d;->L$0:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Lcom/onesignal/core/internal/operations/impl/b;

    .line 41
    .line 42
    invoke-static {p3}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p1

    .line 54
    :cond_2
    invoke-static {p3}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iput-object p0, v0, Lcom/onesignal/core/internal/operations/impl/b$d;->L$0:Ljava/lang/Object;

    .line 58
    .line 59
    iput-wide p1, v0, Lcom/onesignal/core/internal/operations/impl/b$d;->J$0:J

    .line 60
    .line 61
    iput v3, v0, Lcom/onesignal/core/internal/operations/impl/b$d;->label:I

    .line 62
    .line 63
    invoke-static {p1, p2, v0}, Lea/f0;->o(JLi9/e;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p3

    .line 67
    if-ne p3, v1, :cond_3

    .line 68
    .line 69
    return-object v1

    .line 70
    :cond_3
    move-object v0, p0

    .line 71
    :goto_1
    iget-object p3, v0, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 72
    .line 73
    monitor-enter p3

    .line 74
    :try_start_0
    iget-object v1, v0, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 75
    .line 76
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    if-nez v1, :cond_4

    .line 81
    .line 82
    iget-object v0, v0, Lcom/onesignal/core/internal/operations/impl/b;->waiter:Lcom/onesignal/common/threading/d;

    .line 83
    .line 84
    new-instance v1, Lcom/onesignal/core/internal/operations/impl/b$a;

    .line 85
    .line 86
    const/4 v2, 0x0

    .line 87
    invoke-direct {v1, v2, p1, p2}, Lcom/onesignal/core/internal/operations/impl/b$a;-><init>(ZJ)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v1}, Lcom/onesignal/common/threading/d;->wake(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 91
    .line 92
    .line 93
    goto :goto_2

    .line 94
    :catchall_0
    move-exception p1

    .line 95
    goto :goto_3

    .line 96
    :cond_4
    :goto_2
    monitor-exit p3

    .line 97
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 98
    .line 99
    return-object p1

    .line 100
    :goto_3
    monitor-exit p3

    .line 101
    throw p1
.end method

.method public enqueue(Ll5/g;Z)V
    .locals 3

    .line 1
    const-string v0, "operation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Ls5/c;->DEBUG:Ls5/c;

    .line 7
    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    const-string v2, "OperationRepo.enqueue(operation: "

    .line 11
    .line 12
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v2, ", flush: "

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const/16 v2, 0x29

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-static {v0, v1}, Lcom/onesignal/debug/internal/logging/b;->log(Ls5/c;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const-string v1, "toString(...)"

    .line 47
    .line 48
    invoke-static {v0, v1}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, v0}, Lcom/onesignal/common/modeling/i;->setId(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    sget-object v0, Lcom/onesignal/common/threading/a;->INSTANCE:Lcom/onesignal/common/threading/a;

    .line 55
    .line 56
    new-instance v1, Lcom/onesignal/core/internal/operations/impl/b$e;

    .line 57
    .line 58
    const/4 v2, 0x0

    .line 59
    invoke-direct {v1, p0, p1, p2, v2}, Lcom/onesignal/core/internal/operations/impl/b$e;-><init>(Lcom/onesignal/core/internal/operations/impl/b;Ll5/g;ZLi9/e;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1}, Lcom/onesignal/common/threading/a;->execute(Ls9/c;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public enqueueAndWait(Ll5/g;ZLi9/e;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ll5/g;",
            "Z",
            "Li9/e<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Ls5/c;->DEBUG:Ls5/c;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v2, "OperationRepo.enqueueAndWait(operation: "

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v2, ", force: "

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const/16 v2, 0x29

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {v0, v1}, Lcom/onesignal/debug/internal/logging/b;->log(Ls5/c;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const-string v1, "toString(...)"

    .line 42
    .line 43
    invoke-static {v0, v1}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v0}, Lcom/onesignal/common/modeling/i;->setId(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    new-instance v4, Lcom/onesignal/common/threading/d;

    .line 50
    .line 51
    invoke-direct {v4}, Lcom/onesignal/common/threading/d;-><init>()V

    .line 52
    .line 53
    .line 54
    new-instance v2, Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 55
    .line 56
    iget v5, p0, Lcom/onesignal/core/internal/operations/impl/b;->enqueueIntoBucket:I

    .line 57
    .line 58
    const/16 v7, 0x8

    .line 59
    .line 60
    const/4 v8, 0x0

    .line 61
    const/4 v6, 0x0

    .line 62
    move-object v3, p1

    .line 63
    invoke-direct/range {v2 .. v8}, Lcom/onesignal/core/internal/operations/impl/b$b;-><init>(Ll5/g;Lcom/onesignal/common/threading/d;IIILkotlin/jvm/internal/k;)V

    .line 64
    .line 65
    .line 66
    const/16 v10, 0x8

    .line 67
    .line 68
    const/4 v11, 0x0

    .line 69
    const/4 v8, 0x1

    .line 70
    const/4 v9, 0x0

    .line 71
    move-object v5, p0

    .line 72
    move v7, p2

    .line 73
    move-object v6, v2

    .line 74
    invoke-static/range {v5 .. v11}, Lcom/onesignal/core/internal/operations/impl/b;->internalEnqueue$default(Lcom/onesignal/core/internal/operations/impl/b;Lcom/onesignal/core/internal/operations/impl/b$b;ZZLjava/lang/Integer;ILjava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v4, p3}, Lcom/onesignal/common/threading/d;->waitForWake(Li9/e;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    return-object p1
.end method

.method public final executeOperations$com_onesignal_core(Ljava/util/List;Li9/e;)Ljava/lang/Object;
    .locals 23
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/onesignal/core/internal/operations/impl/b$b;",
            ">;",
            "Li9/e<",
            "-",
            "Ld9/r0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    const-string v3, "Could not find executor for operation "

    .line 8
    .line 9
    instance-of v4, v0, Lcom/onesignal/core/internal/operations/impl/b$f;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v0

    .line 14
    check-cast v4, Lcom/onesignal/core/internal/operations/impl/b$f;

    .line 15
    .line 16
    iget v5, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->label:I

    .line 17
    .line 18
    const/high16 v6, -0x80000000

    .line 19
    .line 20
    and-int v7, v5, v6

    .line 21
    .line 22
    if-eqz v7, :cond_0

    .line 23
    .line 24
    sub-int/2addr v5, v6

    .line 25
    iput v5, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->label:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v4, Lcom/onesignal/core/internal/operations/impl/b$f;

    .line 29
    .line 30
    invoke-direct {v4, v1, v0}, Lcom/onesignal/core/internal/operations/impl/b$f;-><init>(Lcom/onesignal/core/internal/operations/impl/b;Li9/e;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v0, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->result:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v5, Lj9/a;->j:Lj9/a;

    .line 36
    .line 37
    iget v6, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->label:I

    .line 38
    .line 39
    const/4 v7, 0x3

    .line 40
    const/4 v8, 0x1

    .line 41
    const/4 v9, 0x2

    .line 42
    const/4 v10, 0x0

    .line 43
    if-eqz v6, :cond_4

    .line 44
    .line 45
    if-eq v6, v8, :cond_3

    .line 46
    .line 47
    if-eq v6, v9, :cond_2

    .line 48
    .line 49
    if-ne v6, v7, :cond_1

    .line 50
    .line 51
    iget-object v2, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->L$1:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v2, Ljava/util/List;

    .line 54
    .line 55
    iget-object v3, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->L$0:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v3, Lcom/onesignal/core/internal/operations/impl/b;

    .line 58
    .line 59
    :try_start_0
    invoke-static {v0}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    .line 61
    .line 62
    goto/16 :goto_1d

    .line 63
    .line 64
    :catchall_0
    move-exception v0

    .line 65
    goto/16 :goto_1a

    .line 66
    .line 67
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 68
    .line 69
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 70
    .line 71
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw v0

    .line 75
    :cond_2
    iget-object v2, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->L$2:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v2, Ll5/a;

    .line 78
    .line 79
    iget-object v3, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->L$1:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v3, Ljava/util/List;

    .line 82
    .line 83
    iget-object v6, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->L$0:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v6, Lcom/onesignal/core/internal/operations/impl/b;

    .line 86
    .line 87
    :try_start_1
    invoke-static {v0}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 88
    .line 89
    .line 90
    move-object v0, v2

    .line 91
    move-object v2, v3

    .line 92
    move-object v3, v6

    .line 93
    goto/16 :goto_18

    .line 94
    .line 95
    :catchall_1
    move-exception v0

    .line 96
    move-object v2, v3

    .line 97
    move-object v3, v6

    .line 98
    goto/16 :goto_1a

    .line 99
    .line 100
    :cond_3
    iget-object v2, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->L$3:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v2, Ljava/util/List;

    .line 103
    .line 104
    iget-object v3, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->L$2:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v3, Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 107
    .line 108
    iget-object v6, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->L$1:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v6, Ljava/util/List;

    .line 111
    .line 112
    iget-object v11, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->L$0:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v11, Lcom/onesignal/core/internal/operations/impl/b;

    .line 115
    .line 116
    :try_start_2
    invoke-static {v0}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 117
    .line 118
    .line 119
    move-object/from16 v22, v3

    .line 120
    .line 121
    move-object v3, v2

    .line 122
    move-object v2, v6

    .line 123
    move-object/from16 v6, v22

    .line 124
    .line 125
    goto :goto_3

    .line 126
    :catchall_2
    move-exception v0

    .line 127
    move-object v2, v6

    .line 128
    :goto_1
    move-object v3, v11

    .line 129
    goto/16 :goto_1a

    .line 130
    .line 131
    :cond_4
    invoke-static {v0}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    :try_start_3
    invoke-static {v2}, Le9/m0;->B(Ljava/util/List;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    check-cast v0, Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 139
    .line 140
    iget-object v6, v1, Lcom/onesignal/core/internal/operations/impl/b;->executorsMap:Ljava/util/Map;

    .line 141
    .line 142
    invoke-virtual {v0}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 143
    .line 144
    .line 145
    move-result-object v11

    .line 146
    invoke-virtual {v11}, Ll5/g;->getName()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v11

    .line 150
    invoke-interface {v6, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v6

    .line 154
    check-cast v6, Ll5/d;

    .line 155
    .line 156
    if-eqz v6, :cond_19

    .line 157
    .line 158
    new-instance v3, Ljava/util/ArrayList;

    .line 159
    .line 160
    const/16 v11, 0xa

    .line 161
    .line 162
    invoke-static {v2, v11}, Le9/e0;->n(Ljava/lang/Iterable;I)I

    .line 163
    .line 164
    .line 165
    move-result v11

    .line 166
    invoke-direct {v3, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 167
    .line 168
    .line 169
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 170
    .line 171
    .line 172
    move-result-object v11

    .line 173
    :goto_2
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 174
    .line 175
    .line 176
    move-result v12

    .line 177
    if-eqz v12, :cond_5

    .line 178
    .line 179
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v12

    .line 183
    check-cast v12, Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 184
    .line 185
    invoke-virtual {v12}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 186
    .line 187
    .line 188
    move-result-object v12

    .line 189
    invoke-interface {v3, v12}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    goto :goto_2

    .line 193
    :catchall_3
    move-exception v0

    .line 194
    move-object v3, v1

    .line 195
    goto/16 :goto_1a

    .line 196
    .line 197
    :cond_5
    iput-object v1, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->L$0:Ljava/lang/Object;

    .line 198
    .line 199
    iput-object v2, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->L$1:Ljava/lang/Object;

    .line 200
    .line 201
    iput-object v0, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->L$2:Ljava/lang/Object;

    .line 202
    .line 203
    iput-object v3, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->L$3:Ljava/lang/Object;

    .line 204
    .line 205
    iput v8, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->label:I

    .line 206
    .line 207
    invoke-interface {v6, v3, v4}, Ll5/d;->execute(Ljava/util/List;Li9/e;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 211
    if-ne v6, v5, :cond_6

    .line 212
    .line 213
    goto/16 :goto_19

    .line 214
    .line 215
    :cond_6
    move-object v11, v6

    .line 216
    move-object v6, v0

    .line 217
    move-object v0, v11

    .line 218
    move-object v11, v1

    .line 219
    :goto_3
    :try_start_4
    check-cast v0, Ll5/a;

    .line 220
    .line 221
    new-instance v12, Ljava/lang/StringBuilder;

    .line 222
    .line 223
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 224
    .line 225
    .line 226
    const-string v13, "OperationRepo: execute response = "

    .line 227
    .line 228
    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v0}, Ll5/a;->getResult()Ll5/b;

    .line 232
    .line 233
    .line 234
    move-result-object v13

    .line 235
    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v12

    .line 242
    invoke-static {v12, v10, v9, v10}, Lcom/onesignal/debug/internal/logging/b;->debug$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v0}, Ll5/a;->getIdTranslations()Ljava/util/Map;

    .line 246
    .line 247
    .line 248
    move-result-object v12

    .line 249
    if-eqz v12, :cond_9

    .line 250
    .line 251
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 252
    .line 253
    .line 254
    move-result-object v12

    .line 255
    :goto_4
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 256
    .line 257
    .line 258
    move-result v13

    .line 259
    if-eqz v13, :cond_7

    .line 260
    .line 261
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v13

    .line 265
    check-cast v13, Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 266
    .line 267
    invoke-virtual {v13}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 268
    .line 269
    .line 270
    move-result-object v13

    .line 271
    invoke-virtual {v0}, Ll5/a;->getIdTranslations()Ljava/util/Map;

    .line 272
    .line 273
    .line 274
    move-result-object v14

    .line 275
    invoke-virtual {v13, v14}, Ll5/g;->translateIds(Ljava/util/Map;)V

    .line 276
    .line 277
    .line 278
    goto :goto_4

    .line 279
    :catchall_4
    move-exception v0

    .line 280
    goto/16 :goto_1

    .line 281
    .line 282
    :cond_7
    iget-object v12, v11, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 283
    .line 284
    monitor-enter v12
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 285
    :try_start_5
    iget-object v13, v11, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 286
    .line 287
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 288
    .line 289
    .line 290
    move-result-object v13

    .line 291
    :goto_5
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 292
    .line 293
    .line 294
    move-result v14

    .line 295
    if-eqz v14, :cond_8

    .line 296
    .line 297
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v14

    .line 301
    check-cast v14, Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 302
    .line 303
    invoke-virtual {v14}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 304
    .line 305
    .line 306
    move-result-object v14

    .line 307
    invoke-virtual {v0}, Ll5/a;->getIdTranslations()Ljava/util/Map;

    .line 308
    .line 309
    .line 310
    move-result-object v15

    .line 311
    invoke-virtual {v14, v15}, Ll5/g;->translateIds(Ljava/util/Map;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 312
    .line 313
    .line 314
    goto :goto_5

    .line 315
    :catchall_5
    move-exception v0

    .line 316
    goto :goto_7

    .line 317
    :cond_8
    :try_start_6
    monitor-exit v12

    .line 318
    invoke-virtual {v0}, Ll5/a;->getIdTranslations()Ljava/util/Map;

    .line 319
    .line 320
    .line 321
    move-result-object v12

    .line 322
    invoke-interface {v12}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 323
    .line 324
    .line 325
    move-result-object v12

    .line 326
    check-cast v12, Ljava/lang/Iterable;

    .line 327
    .line 328
    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 329
    .line 330
    .line 331
    move-result-object v12

    .line 332
    :goto_6
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 333
    .line 334
    .line 335
    move-result v13

    .line 336
    if-eqz v13, :cond_9

    .line 337
    .line 338
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v13

    .line 342
    check-cast v13, Ljava/lang/String;

    .line 343
    .line 344
    iget-object v14, v11, Lcom/onesignal/core/internal/operations/impl/b;->_newRecordState:Ly7/a;

    .line 345
    .line 346
    invoke-virtual {v14, v13}, Ly7/a;->add(Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    goto :goto_6

    .line 350
    :goto_7
    monitor-exit v12

    .line 351
    throw v0

    .line 352
    :cond_9
    new-instance v12, Lkotlin/jvm/internal/j0;

    .line 353
    .line 354
    invoke-direct {v12}, Lkotlin/jvm/internal/j0;-><init>()V

    .line 355
    .line 356
    .line 357
    invoke-virtual {v0}, Ll5/a;->getResult()Ll5/b;

    .line 358
    .line 359
    .line 360
    move-result-object v13

    .line 361
    sget-object v14, Lcom/onesignal/core/internal/operations/impl/c;->$EnumSwitchMapping$0:[I

    .line 362
    .line 363
    invoke-virtual {v13}, Ljava/lang/Enum;->ordinal()I

    .line 364
    .line 365
    .line 366
    move-result v13

    .line 367
    aget v13, v14, v13

    .line 368
    .line 369
    const/4 v14, 0x0

    .line 370
    packed-switch v13, :pswitch_data_0

    .line 371
    .line 372
    .line 373
    goto/16 :goto_14

    .line 374
    .line 375
    :pswitch_0
    new-instance v6, Ljava/lang/StringBuilder;

    .line 376
    .line 377
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 378
    .line 379
    .line 380
    const-string v13, "Operation execution failed with eventual retry, pausing the operation repo: "

    .line 381
    .line 382
    invoke-virtual {v6, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 383
    .line 384
    .line 385
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 386
    .line 387
    .line 388
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 389
    .line 390
    .line 391
    move-result-object v3

    .line 392
    invoke-static {v3, v10, v9, v10}, Lcom/onesignal/debug/internal/logging/b;->error$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 393
    .line 394
    .line 395
    iput-boolean v8, v11, Lcom/onesignal/core/internal/operations/impl/b;->paused:Z

    .line 396
    .line 397
    iget-object v3, v11, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 398
    .line 399
    monitor-enter v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 400
    :try_start_7
    invoke-static {v2}, Le9/m0;->M(Ljava/lang/Iterable;)Ljava/util/List;

    .line 401
    .line 402
    .line 403
    move-result-object v6

    .line 404
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 405
    .line 406
    .line 407
    move-result-object v6

    .line 408
    :goto_8
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 409
    .line 410
    .line 411
    move-result v8

    .line 412
    if-eqz v8, :cond_a

    .line 413
    .line 414
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v8

    .line 418
    check-cast v8, Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 419
    .line 420
    iget-object v13, v11, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 421
    .line 422
    invoke-interface {v13, v14, v8}, Ljava/util/List;->add(ILjava/lang/Object;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    .line 423
    .line 424
    .line 425
    goto :goto_8

    .line 426
    :catchall_6
    move-exception v0

    .line 427
    goto :goto_9

    .line 428
    :cond_a
    :try_start_8
    monitor-exit v3

    .line 429
    goto/16 :goto_14

    .line 430
    .line 431
    :goto_9
    monitor-exit v3

    .line 432
    throw v0

    .line 433
    :pswitch_1
    new-instance v6, Ljava/lang/StringBuilder;

    .line 434
    .line 435
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 436
    .line 437
    .line 438
    const-string v13, "Operation execution failed, retrying: "

    .line 439
    .line 440
    invoke-virtual {v6, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 441
    .line 442
    .line 443
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 444
    .line 445
    .line 446
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 447
    .line 448
    .line 449
    move-result-object v3

    .line 450
    invoke-static {v3, v10, v9, v10}, Lcom/onesignal/debug/internal/logging/b;->error$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 451
    .line 452
    .line 453
    iget-object v3, v11, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 454
    .line 455
    monitor-enter v3
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 456
    :try_start_9
    invoke-static {v2}, Le9/m0;->M(Ljava/lang/Iterable;)Ljava/util/List;

    .line 457
    .line 458
    .line 459
    move-result-object v6

    .line 460
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 461
    .line 462
    .line 463
    move-result-object v6

    .line 464
    :goto_a
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 465
    .line 466
    .line 467
    move-result v13

    .line 468
    if-eqz v13, :cond_c

    .line 469
    .line 470
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 471
    .line 472
    .line 473
    move-result-object v13

    .line 474
    check-cast v13, Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 475
    .line 476
    invoke-virtual {v13}, Lcom/onesignal/core/internal/operations/impl/b$b;->getRetries()I

    .line 477
    .line 478
    .line 479
    move-result v15

    .line 480
    add-int/2addr v15, v8

    .line 481
    invoke-virtual {v13, v15}, Lcom/onesignal/core/internal/operations/impl/b$b;->setRetries(I)V

    .line 482
    .line 483
    .line 484
    invoke-virtual {v13}, Lcom/onesignal/core/internal/operations/impl/b$b;->getRetries()I

    .line 485
    .line 486
    .line 487
    move-result v15

    .line 488
    iget v8, v12, Lkotlin/jvm/internal/j0;->j:I

    .line 489
    .line 490
    if-le v15, v8, :cond_b

    .line 491
    .line 492
    invoke-virtual {v13}, Lcom/onesignal/core/internal/operations/impl/b$b;->getRetries()I

    .line 493
    .line 494
    .line 495
    move-result v8

    .line 496
    iput v8, v12, Lkotlin/jvm/internal/j0;->j:I

    .line 497
    .line 498
    goto :goto_b

    .line 499
    :catchall_7
    move-exception v0

    .line 500
    goto :goto_c

    .line 501
    :cond_b
    :goto_b
    iget-object v8, v11, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 502
    .line 503
    invoke-interface {v8, v14, v13}, Ljava/util/List;->add(ILjava/lang/Object;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    .line 504
    .line 505
    .line 506
    const/4 v8, 0x1

    .line 507
    goto :goto_a

    .line 508
    :cond_c
    :try_start_a
    monitor-exit v3

    .line 509
    goto/16 :goto_14

    .line 510
    .line 511
    :goto_c
    monitor-exit v3

    .line 512
    throw v0

    .line 513
    :pswitch_2
    iget-object v3, v11, Lcom/onesignal/core/internal/operations/impl/b;->_operationModelStore:Lcom/onesignal/core/internal/operations/impl/a;

    .line 514
    .line 515
    invoke-virtual {v6}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 516
    .line 517
    .line 518
    move-result-object v8

    .line 519
    invoke-virtual {v8}, Lcom/onesignal/common/modeling/i;->getId()Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object v8

    .line 523
    invoke-static {v3, v8, v10, v9, v10}, Lcom/onesignal/common/modeling/b;->remove$default(Lcom/onesignal/common/modeling/c;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 524
    .line 525
    .line 526
    invoke-virtual {v6}, Lcom/onesignal/core/internal/operations/impl/b$b;->getWaiter()Lcom/onesignal/common/threading/d;

    .line 527
    .line 528
    .line 529
    move-result-object v3

    .line 530
    if-eqz v3, :cond_d

    .line 531
    .line 532
    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 533
    .line 534
    invoke-virtual {v3, v8}, Lcom/onesignal/common/threading/d;->wake(Ljava/lang/Object;)V

    .line 535
    .line 536
    .line 537
    :cond_d
    iget-object v3, v11, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 538
    .line 539
    monitor-enter v3
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 540
    :try_start_b
    new-instance v8, Ljava/util/ArrayList;

    .line 541
    .line 542
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 543
    .line 544
    .line 545
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 546
    .line 547
    .line 548
    move-result-object v13

    .line 549
    :goto_d
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    .line 550
    .line 551
    .line 552
    move-result v15

    .line 553
    if-eqz v15, :cond_f

    .line 554
    .line 555
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 556
    .line 557
    .line 558
    move-result-object v15

    .line 559
    move-object v7, v15

    .line 560
    check-cast v7, Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 561
    .line 562
    invoke-static {v7, v6}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 563
    .line 564
    .line 565
    move-result v7

    .line 566
    if-nez v7, :cond_e

    .line 567
    .line 568
    invoke-interface {v8, v15}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 569
    .line 570
    .line 571
    :cond_e
    const/4 v7, 0x3

    .line 572
    goto :goto_d

    .line 573
    :catchall_8
    move-exception v0

    .line 574
    goto :goto_f

    .line 575
    :cond_f
    invoke-static {v8}, Le9/m0;->M(Ljava/lang/Iterable;)Ljava/util/List;

    .line 576
    .line 577
    .line 578
    move-result-object v6

    .line 579
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 580
    .line 581
    .line 582
    move-result-object v6

    .line 583
    :goto_e
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 584
    .line 585
    .line 586
    move-result v7

    .line 587
    if-eqz v7, :cond_10

    .line 588
    .line 589
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 590
    .line 591
    .line 592
    move-result-object v7

    .line 593
    check-cast v7, Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 594
    .line 595
    iget-object v8, v11, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 596
    .line 597
    invoke-interface {v8, v14, v7}, Ljava/util/List;->add(ILjava/lang/Object;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_8

    .line 598
    .line 599
    .line 600
    goto :goto_e

    .line 601
    :cond_10
    :try_start_c
    monitor-exit v3

    .line 602
    goto/16 :goto_14

    .line 603
    .line 604
    :goto_f
    monitor-exit v3

    .line 605
    throw v0

    .line 606
    :pswitch_3
    new-instance v6, Ljava/lang/StringBuilder;

    .line 607
    .line 608
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 609
    .line 610
    .line 611
    const-string v7, "Operation execution failed without retry: "

    .line 612
    .line 613
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 614
    .line 615
    .line 616
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 617
    .line 618
    .line 619
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 620
    .line 621
    .line 622
    move-result-object v3

    .line 623
    invoke-static {v3, v10, v9, v10}, Lcom/onesignal/debug/internal/logging/b;->error$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 624
    .line 625
    .line 626
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 627
    .line 628
    .line 629
    move-result-object v3

    .line 630
    :goto_10
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 631
    .line 632
    .line 633
    move-result v6

    .line 634
    if-eqz v6, :cond_11

    .line 635
    .line 636
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 637
    .line 638
    .line 639
    move-result-object v6

    .line 640
    check-cast v6, Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 641
    .line 642
    iget-object v7, v11, Lcom/onesignal/core/internal/operations/impl/b;->_operationModelStore:Lcom/onesignal/core/internal/operations/impl/a;

    .line 643
    .line 644
    invoke-virtual {v6}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 645
    .line 646
    .line 647
    move-result-object v6

    .line 648
    invoke-virtual {v6}, Lcom/onesignal/common/modeling/i;->getId()Ljava/lang/String;

    .line 649
    .line 650
    .line 651
    move-result-object v6

    .line 652
    invoke-static {v7, v6, v10, v9, v10}, Lcom/onesignal/common/modeling/b;->remove$default(Lcom/onesignal/common/modeling/c;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 653
    .line 654
    .line 655
    goto :goto_10

    .line 656
    :cond_11
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 657
    .line 658
    .line 659
    move-result-object v3

    .line 660
    :cond_12
    :goto_11
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 661
    .line 662
    .line 663
    move-result v6

    .line 664
    if-eqz v6, :cond_15

    .line 665
    .line 666
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 667
    .line 668
    .line 669
    move-result-object v6

    .line 670
    check-cast v6, Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 671
    .line 672
    invoke-virtual {v6}, Lcom/onesignal/core/internal/operations/impl/b$b;->getWaiter()Lcom/onesignal/common/threading/d;

    .line 673
    .line 674
    .line 675
    move-result-object v6

    .line 676
    if-eqz v6, :cond_12

    .line 677
    .line 678
    sget-object v7, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 679
    .line 680
    invoke-virtual {v6, v7}, Lcom/onesignal/common/threading/d;->wake(Ljava/lang/Object;)V

    .line 681
    .line 682
    .line 683
    goto :goto_11

    .line 684
    :pswitch_4
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 685
    .line 686
    .line 687
    move-result-object v3

    .line 688
    :goto_12
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 689
    .line 690
    .line 691
    move-result v6

    .line 692
    if-eqz v6, :cond_13

    .line 693
    .line 694
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 695
    .line 696
    .line 697
    move-result-object v6

    .line 698
    check-cast v6, Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 699
    .line 700
    iget-object v7, v11, Lcom/onesignal/core/internal/operations/impl/b;->_operationModelStore:Lcom/onesignal/core/internal/operations/impl/a;

    .line 701
    .line 702
    invoke-virtual {v6}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 703
    .line 704
    .line 705
    move-result-object v6

    .line 706
    invoke-virtual {v6}, Lcom/onesignal/common/modeling/i;->getId()Ljava/lang/String;

    .line 707
    .line 708
    .line 709
    move-result-object v6

    .line 710
    invoke-static {v7, v6, v10, v9, v10}, Lcom/onesignal/common/modeling/b;->remove$default(Lcom/onesignal/common/modeling/c;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 711
    .line 712
    .line 713
    goto :goto_12

    .line 714
    :cond_13
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 715
    .line 716
    .line 717
    move-result-object v3

    .line 718
    :cond_14
    :goto_13
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 719
    .line 720
    .line 721
    move-result v6

    .line 722
    if-eqz v6, :cond_15

    .line 723
    .line 724
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 725
    .line 726
    .line 727
    move-result-object v6

    .line 728
    check-cast v6, Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 729
    .line 730
    invoke-virtual {v6}, Lcom/onesignal/core/internal/operations/impl/b$b;->getWaiter()Lcom/onesignal/common/threading/d;

    .line 731
    .line 732
    .line 733
    move-result-object v6

    .line 734
    if-eqz v6, :cond_14

    .line 735
    .line 736
    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 737
    .line 738
    invoke-virtual {v6, v7}, Lcom/onesignal/common/threading/d;->wake(Ljava/lang/Object;)V

    .line 739
    .line 740
    .line 741
    goto :goto_13

    .line 742
    :cond_15
    :goto_14
    invoke-virtual {v0}, Ll5/a;->getOperations()Ljava/util/List;

    .line 743
    .line 744
    .line 745
    move-result-object v3

    .line 746
    if-eqz v3, :cond_17

    .line 747
    .line 748
    iget-object v3, v11, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 749
    .line 750
    monitor-enter v3
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 751
    :try_start_d
    invoke-virtual {v0}, Ll5/a;->getOperations()Ljava/util/List;

    .line 752
    .line 753
    .line 754
    move-result-object v6

    .line 755
    invoke-static {v6}, Le9/m0;->M(Ljava/lang/Iterable;)Ljava/util/List;

    .line 756
    .line 757
    .line 758
    move-result-object v6

    .line 759
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 760
    .line 761
    .line 762
    move-result-object v6

    .line 763
    :goto_15
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 764
    .line 765
    .line 766
    move-result v7

    .line 767
    if-eqz v7, :cond_16

    .line 768
    .line 769
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 770
    .line 771
    .line 772
    move-result-object v7

    .line 773
    check-cast v7, Ll5/g;

    .line 774
    .line 775
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 776
    .line 777
    .line 778
    move-result-object v8

    .line 779
    invoke-virtual {v8}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 780
    .line 781
    .line 782
    move-result-object v8

    .line 783
    const-string v13, "toString(...)"

    .line 784
    .line 785
    invoke-static {v8, v13}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 786
    .line 787
    .line 788
    invoke-virtual {v7, v8}, Lcom/onesignal/common/modeling/i;->setId(Ljava/lang/String;)V

    .line 789
    .line 790
    .line 791
    new-instance v15, Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 792
    .line 793
    const/16 v20, 0xa

    .line 794
    .line 795
    const/16 v21, 0x0

    .line 796
    .line 797
    const/16 v17, 0x0

    .line 798
    .line 799
    const/16 v18, 0x0

    .line 800
    .line 801
    const/16 v19, 0x0

    .line 802
    .line 803
    move-object/from16 v16, v7

    .line 804
    .line 805
    invoke-direct/range {v15 .. v21}, Lcom/onesignal/core/internal/operations/impl/b$b;-><init>(Ll5/g;Lcom/onesignal/common/threading/d;IIILkotlin/jvm/internal/k;)V

    .line 806
    .line 807
    .line 808
    iget-object v7, v11, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 809
    .line 810
    invoke-interface {v7, v14, v15}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 811
    .line 812
    .line 813
    iget-object v7, v11, Lcom/onesignal/core/internal/operations/impl/b;->_operationModelStore:Lcom/onesignal/core/internal/operations/impl/a;

    .line 814
    .line 815
    invoke-virtual {v15}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 816
    .line 817
    .line 818
    move-result-object v18

    .line 819
    const/16 v20, 0x4

    .line 820
    .line 821
    const/16 v21, 0x0

    .line 822
    .line 823
    const/16 v17, 0x0

    .line 824
    .line 825
    const/16 v19, 0x0

    .line 826
    .line 827
    move-object/from16 v16, v7

    .line 828
    .line 829
    invoke-static/range {v16 .. v21}, Lcom/onesignal/common/modeling/b;->add$default(Lcom/onesignal/common/modeling/c;ILcom/onesignal/common/modeling/i;Ljava/lang/String;ILjava/lang/Object;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_9

    .line 830
    .line 831
    .line 832
    goto :goto_15

    .line 833
    :catchall_9
    move-exception v0

    .line 834
    goto :goto_16

    .line 835
    :cond_16
    :try_start_e
    monitor-exit v3

    .line 836
    goto :goto_17

    .line 837
    :goto_16
    monitor-exit v3

    .line 838
    throw v0

    .line 839
    :cond_17
    :goto_17
    iget v3, v12, Lkotlin/jvm/internal/j0;->j:I

    .line 840
    .line 841
    invoke-virtual {v0}, Ll5/a;->getRetryAfterSeconds()Ljava/lang/Integer;

    .line 842
    .line 843
    .line 844
    move-result-object v6

    .line 845
    iput-object v11, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->L$0:Ljava/lang/Object;

    .line 846
    .line 847
    iput-object v2, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->L$1:Ljava/lang/Object;

    .line 848
    .line 849
    iput-object v0, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->L$2:Ljava/lang/Object;

    .line 850
    .line 851
    iput-object v10, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->L$3:Ljava/lang/Object;

    .line 852
    .line 853
    iput v9, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->label:I

    .line 854
    .line 855
    invoke-virtual {v11, v3, v6, v4}, Lcom/onesignal/core/internal/operations/impl/b;->delayBeforeNextExecution(ILjava/lang/Integer;Li9/e;)Ljava/lang/Object;

    .line 856
    .line 857
    .line 858
    move-result-object v3
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_4

    .line 859
    if-ne v3, v5, :cond_18

    .line 860
    .line 861
    goto :goto_19

    .line 862
    :cond_18
    move-object v3, v11

    .line 863
    :goto_18
    :try_start_f
    invoke-virtual {v0}, Ll5/a;->getIdTranslations()Ljava/util/Map;

    .line 864
    .line 865
    .line 866
    move-result-object v0

    .line 867
    if-eqz v0, :cond_1c

    .line 868
    .line 869
    iget-object v0, v3, Lcom/onesignal/core/internal/operations/impl/b;->_configModelStore:Lcom/onesignal/core/internal/config/b;

    .line 870
    .line 871
    invoke-virtual {v0}, Lcom/onesignal/common/modeling/m;->getModel()Lcom/onesignal/common/modeling/i;

    .line 872
    .line 873
    .line 874
    move-result-object v0

    .line 875
    check-cast v0, Lcom/onesignal/core/internal/config/a;

    .line 876
    .line 877
    invoke-virtual {v0}, Lcom/onesignal/core/internal/config/a;->getOpRepoPostCreateDelay()J

    .line 878
    .line 879
    .line 880
    move-result-wide v6

    .line 881
    iput-object v3, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->L$0:Ljava/lang/Object;

    .line 882
    .line 883
    iput-object v2, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->L$1:Ljava/lang/Object;

    .line 884
    .line 885
    iput-object v10, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->L$2:Ljava/lang/Object;

    .line 886
    .line 887
    const/4 v0, 0x3

    .line 888
    iput v0, v4, Lcom/onesignal/core/internal/operations/impl/b$f;->label:I

    .line 889
    .line 890
    invoke-virtual {v3, v6, v7, v4}, Lcom/onesignal/core/internal/operations/impl/b;->delayForPostCreate(JLi9/e;)Ljava/lang/Object;

    .line 891
    .line 892
    .line 893
    move-result-object v0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_0

    .line 894
    if-ne v0, v5, :cond_1c

    .line 895
    .line 896
    :goto_19
    return-object v5

    .line 897
    :cond_19
    :try_start_10
    new-instance v4, Ljava/lang/Exception;

    .line 898
    .line 899
    new-instance v5, Ljava/lang/StringBuilder;

    .line 900
    .line 901
    invoke-direct {v5, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 902
    .line 903
    .line 904
    invoke-virtual {v0}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 905
    .line 906
    .line 907
    move-result-object v0

    .line 908
    invoke-virtual {v0}, Ll5/g;->getName()Ljava/lang/String;

    .line 909
    .line 910
    .line 911
    move-result-object v0

    .line 912
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 913
    .line 914
    .line 915
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 916
    .line 917
    .line 918
    move-result-object v0

    .line 919
    invoke-direct {v4, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 920
    .line 921
    .line 922
    throw v4
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_3

    .line 923
    :goto_1a
    sget-object v4, Ls5/c;->ERROR:Ls5/c;

    .line 924
    .line 925
    new-instance v5, Ljava/lang/StringBuilder;

    .line 926
    .line 927
    const-string v6, "Error attempting to execute operation: "

    .line 928
    .line 929
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 930
    .line 931
    .line 932
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 933
    .line 934
    .line 935
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 936
    .line 937
    .line 938
    move-result-object v5

    .line 939
    invoke-static {v4, v5, v0}, Lcom/onesignal/debug/internal/logging/b;->log(Ls5/c;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 940
    .line 941
    .line 942
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 943
    .line 944
    .line 945
    move-result-object v0

    .line 946
    :goto_1b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 947
    .line 948
    .line 949
    move-result v4

    .line 950
    if-eqz v4, :cond_1a

    .line 951
    .line 952
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 953
    .line 954
    .line 955
    move-result-object v4

    .line 956
    check-cast v4, Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 957
    .line 958
    iget-object v5, v3, Lcom/onesignal/core/internal/operations/impl/b;->_operationModelStore:Lcom/onesignal/core/internal/operations/impl/a;

    .line 959
    .line 960
    invoke-virtual {v4}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 961
    .line 962
    .line 963
    move-result-object v4

    .line 964
    invoke-virtual {v4}, Lcom/onesignal/common/modeling/i;->getId()Ljava/lang/String;

    .line 965
    .line 966
    .line 967
    move-result-object v4

    .line 968
    invoke-static {v5, v4, v10, v9, v10}, Lcom/onesignal/common/modeling/b;->remove$default(Lcom/onesignal/common/modeling/c;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 969
    .line 970
    .line 971
    goto :goto_1b

    .line 972
    :cond_1a
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 973
    .line 974
    .line 975
    move-result-object v0

    .line 976
    :cond_1b
    :goto_1c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 977
    .line 978
    .line 979
    move-result v2

    .line 980
    if-eqz v2, :cond_1c

    .line 981
    .line 982
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 983
    .line 984
    .line 985
    move-result-object v2

    .line 986
    check-cast v2, Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 987
    .line 988
    invoke-virtual {v2}, Lcom/onesignal/core/internal/operations/impl/b$b;->getWaiter()Lcom/onesignal/common/threading/d;

    .line 989
    .line 990
    .line 991
    move-result-object v2

    .line 992
    if-eqz v2, :cond_1b

    .line 993
    .line 994
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 995
    .line 996
    invoke-virtual {v2, v3}, Lcom/onesignal/common/threading/d;->wake(Ljava/lang/Object;)V

    .line 997
    .line 998
    .line 999
    goto :goto_1c

    .line 1000
    :cond_1c
    :goto_1d
    sget-object v0, Ld9/r0;->a:Ld9/r0;

    .line 1001
    .line 1002
    return-object v0

    .line 1003
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public forceExecuteOperations()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/onesignal/core/internal/operations/impl/b;->retryWaiter:Lcom/onesignal/common/threading/d;

    .line 2
    .line 3
    new-instance v1, Lcom/onesignal/core/internal/operations/impl/b$a;

    .line 4
    .line 5
    const/4 v5, 0x2

    .line 6
    const/4 v6, 0x0

    .line 7
    const/4 v2, 0x1

    .line 8
    const-wide/16 v3, 0x0

    .line 9
    .line 10
    invoke-direct/range {v1 .. v6}, Lcom/onesignal/core/internal/operations/impl/b$a;-><init>(ZJILkotlin/jvm/internal/k;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lcom/onesignal/common/threading/d;->wake(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/onesignal/core/internal/operations/impl/b;->waiter:Lcom/onesignal/common/threading/d;

    .line 17
    .line 18
    new-instance v1, Lcom/onesignal/core/internal/operations/impl/b$a;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-direct/range {v1 .. v6}, Lcom/onesignal/core/internal/operations/impl/b$a;-><init>(ZJILkotlin/jvm/internal/k;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lcom/onesignal/common/threading/d;->wake(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final getNextOps$com_onesignal_core(I)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/onesignal/core/internal/operations/impl/b$b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    const/4 v3, 0x0

    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    move-object v4, v2

    .line 22
    check-cast v4, Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 23
    .line 24
    invoke-virtual {v4}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    invoke-virtual {v5}, Ll5/g;->getCanStartExecute()Z

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    if-eqz v5, :cond_0

    .line 33
    .line 34
    iget-object v5, p0, Lcom/onesignal/core/internal/operations/impl/b;->_newRecordState:Ly7/a;

    .line 35
    .line 36
    invoke-virtual {v4}, Lcom/onesignal/core/internal/operations/impl/b$b;->getOperation()Ll5/g;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    invoke-virtual {v6}, Ll5/g;->getApplyToRecordId()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    invoke-virtual {v5, v6}, Ly7/a;->canAccess(Ljava/lang/String;)Z

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    if-eqz v5, :cond_0

    .line 49
    .line 50
    invoke-virtual {v4}, Lcom/onesignal/core/internal/operations/impl/b$b;->getBucket()I

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-gt v4, p1, :cond_0

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception p1

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    move-object v2, v3

    .line 60
    :goto_0
    check-cast v2, Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 61
    .line 62
    if-eqz v2, :cond_2

    .line 63
    .line 64
    iget-object p1, p0, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 65
    .line 66
    invoke-interface {p1, v2}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    invoke-direct {p0, v2}, Lcom/onesignal/core/internal/operations/impl/b;->getGroupableOperations(Lcom/onesignal/core/internal/operations/impl/b$b;)Ljava/util/List;

    .line 70
    .line 71
    .line 72
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    :cond_2
    monitor-exit v0

    .line 74
    return-object v3

    .line 75
    :goto_1
    monitor-exit v0

    .line 76
    throw p1
.end method

.method public final getQueue$com_onesignal_core()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/onesignal/core/internal/operations/impl/b$b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/onesignal/core/internal/operations/impl/b;->queue:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public final loadSavedOperations$com_onesignal_core()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/onesignal/core/internal/operations/impl/b;->_operationModelStore:Lcom/onesignal/core/internal/operations/impl/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/onesignal/core/internal/operations/impl/a;->loadOperations()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/onesignal/core/internal/operations/impl/b;->_operationModelStore:Lcom/onesignal/core/internal/operations/impl/a;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/onesignal/common/modeling/k;->list()Ljava/util/Collection;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/Iterable;

    .line 13
    .line 14
    invoke-static {v0}, Le9/m0;->M(Ljava/lang/Iterable;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    move-object v3, v1

    .line 33
    check-cast v3, Ll5/g;

    .line 34
    .line 35
    new-instance v2, Lcom/onesignal/core/internal/operations/impl/b$b;

    .line 36
    .line 37
    iget v5, p0, Lcom/onesignal/core/internal/operations/impl/b;->enqueueIntoBucket:I

    .line 38
    .line 39
    const/16 v7, 0xa

    .line 40
    .line 41
    const/4 v8, 0x0

    .line 42
    const/4 v4, 0x0

    .line 43
    const/4 v6, 0x0

    .line 44
    invoke-direct/range {v2 .. v8}, Lcom/onesignal/core/internal/operations/impl/b$b;-><init>(Ll5/g;Lcom/onesignal/common/threading/d;IIILkotlin/jvm/internal/k;)V

    .line 45
    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-direct {p0, v2, v1, v1, v3}, Lcom/onesignal/core/internal/operations/impl/b;->internalEnqueue(Lcom/onesignal/core/internal/operations/impl/b$b;ZZLjava/lang/Integer;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    iget-object v0, p0, Lcom/onesignal/core/internal/operations/impl/b;->initialized:Lea/r;

    .line 57
    .line 58
    sget-object v1, Ld9/r0;->a:Ld9/r0;

    .line 59
    .line 60
    check-cast v0, Lea/s;

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Lea/n1;->N(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public start()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/onesignal/core/internal/operations/impl/b;->paused:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/onesignal/core/internal/operations/impl/b;->coroutineScope:Lea/c0;

    .line 5
    .line 6
    new-instance v1, Lcom/onesignal/core/internal/operations/impl/b$h;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, p0, v2}, Lcom/onesignal/core/internal/operations/impl/b$h;-><init>(Lcom/onesignal/core/internal/operations/impl/b;Li9/e;)V

    .line 10
    .line 11
    .line 12
    const/4 v3, 0x3

    .line 13
    invoke-static {v0, v2, v1, v3}, Lea/f0;->J(Lea/c0;Li9/j;Ls9/e;I)Lea/a2;

    .line 14
    .line 15
    .line 16
    return-void
.end method
