.class public final Lcom/onesignal/user/internal/operations/impl/executors/e;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ll5/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/onesignal/user/internal/operations/impl/executors/e$a;
    }
.end annotation


# static fields
.field public static final Companion:Lcom/onesignal/user/internal/operations/impl/executors/e$a;

.field public static final LOGIN_USER:Ljava/lang/String; = "login-user"


# instance fields
.field private final _application:Lc5/f;

.field private final _configModelStore:Lcom/onesignal/core/internal/config/b;

.field private final _deviceService:Lh5/c;

.field private final _identityModelStore:Lv7/b;

.field private final _identityOperationExecutor:Lcom/onesignal/user/internal/operations/impl/executors/a;

.field private final _languageContext:Lj5/a;

.field private final _propertiesModelStore:Lcom/onesignal/user/internal/properties/b;

.field private final _subscriptionsModelStore:La8/e;

.field private final _userBackend:Ls7/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/onesignal/user/internal/operations/impl/executors/e$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/onesignal/user/internal/operations/impl/executors/e$a;-><init>(Lkotlin/jvm/internal/k;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/onesignal/user/internal/operations/impl/executors/e;->Companion:Lcom/onesignal/user/internal/operations/impl/executors/e$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/onesignal/user/internal/operations/impl/executors/a;Lc5/f;Lh5/c;Ls7/d;Lv7/b;Lcom/onesignal/user/internal/properties/b;La8/e;Lcom/onesignal/core/internal/config/b;Lj5/a;)V
    .locals 1

    .line 1
    const-string v0, "_identityOperationExecutor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "_application"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "_deviceService"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "_userBackend"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "_identityModelStore"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "_propertiesModelStore"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "_subscriptionsModelStore"

    .line 32
    .line 33
    invoke-static {p7, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "_configModelStore"

    .line 37
    .line 38
    invoke-static {p8, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v0, "_languageContext"

    .line 42
    .line 43
    invoke-static {p9, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 47
    .line 48
    .line 49
    iput-object p1, p0, Lcom/onesignal/user/internal/operations/impl/executors/e;->_identityOperationExecutor:Lcom/onesignal/user/internal/operations/impl/executors/a;

    .line 50
    .line 51
    iput-object p2, p0, Lcom/onesignal/user/internal/operations/impl/executors/e;->_application:Lc5/f;

    .line 52
    .line 53
    iput-object p3, p0, Lcom/onesignal/user/internal/operations/impl/executors/e;->_deviceService:Lh5/c;

    .line 54
    .line 55
    iput-object p4, p0, Lcom/onesignal/user/internal/operations/impl/executors/e;->_userBackend:Ls7/d;

    .line 56
    .line 57
    iput-object p5, p0, Lcom/onesignal/user/internal/operations/impl/executors/e;->_identityModelStore:Lv7/b;

    .line 58
    .line 59
    iput-object p6, p0, Lcom/onesignal/user/internal/operations/impl/executors/e;->_propertiesModelStore:Lcom/onesignal/user/internal/properties/b;

    .line 60
    .line 61
    iput-object p7, p0, Lcom/onesignal/user/internal/operations/impl/executors/e;->_subscriptionsModelStore:La8/e;

    .line 62
    .line 63
    iput-object p8, p0, Lcom/onesignal/user/internal/operations/impl/executors/e;->_configModelStore:Lcom/onesignal/core/internal/config/b;

    .line 64
    .line 65
    iput-object p9, p0, Lcom/onesignal/user/internal/operations/impl/executors/e;->_languageContext:Lj5/a;

    .line 66
    .line 67
    return-void
.end method

.method public static final synthetic access$createUser(Lcom/onesignal/user/internal/operations/impl/executors/e;Lw7/f;Ljava/util/List;Li9/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/onesignal/user/internal/operations/impl/executors/e;->createUser(Lw7/f;Ljava/util/List;Li9/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$loginUser(Lcom/onesignal/user/internal/operations/impl/executors/e;Lw7/f;Ljava/util/List;Li9/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/onesignal/user/internal/operations/impl/executors/e;->loginUser(Lw7/f;Ljava/util/List;Li9/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final createSubscriptionsFromOperation(Lw7/a;Ljava/util/Map;)Ljava/util/Map;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw7/a;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ls7/h;",
            ">;)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ls7/h;",
            ">;"
        }
    .end annotation

    move-object/from16 v0, p0

    .line 19
    invoke-static/range {p2 .. p2}, Le9/a1;->l(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v1

    .line 20
    invoke-virtual/range {p1 .. p1}, Lw7/a;->getType()La8/g;

    move-result-object v2

    sget-object v3, Lcom/onesignal/user/internal/operations/impl/executors/f;->$EnumSwitchMapping$2:[I

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget v2, v3, v2

    const/4 v3, 0x1

    if-eq v2, v3, :cond_1

    const/4 v3, 0x2

    if-eq v2, v3, :cond_0

    .line 21
    sget-object v2, Ls7/j;->Companion:Ls7/j$a;

    iget-object v3, v0, Lcom/onesignal/user/internal/operations/impl/executors/e;->_deviceService:Lh5/c;

    invoke-interface {v3}, Lh5/c;->getDeviceType()Lh5/a;

    move-result-object v3

    invoke-virtual {v2, v3}, Ls7/j$a;->fromDeviceType(Lh5/a;)Ls7/j;

    move-result-object v2

    :goto_0
    move-object v5, v2

    goto :goto_1

    .line 22
    :cond_0
    sget-object v2, Ls7/j;->EMAIL:Ls7/j;

    goto :goto_0

    .line 23
    :cond_1
    sget-object v2, Ls7/j;->SMS:Ls7/j;

    goto :goto_0

    .line 24
    :goto_1
    sget-object v2, Lcom/onesignal/common/d;->INSTANCE:Lcom/onesignal/common/d;

    invoke-virtual/range {p1 .. p1}, Lw7/a;->getSubscriptionId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/onesignal/common/d;->isLocalId(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_2

    invoke-virtual/range {p1 .. p1}, Lw7/a;->getSubscriptionId()Ljava/lang/String;

    move-result-object v2

    :goto_2
    move-object v4, v2

    goto :goto_3

    :cond_2
    const/4 v2, 0x0

    goto :goto_2

    .line 25
    :goto_3
    invoke-virtual/range {p1 .. p1}, Lw7/a;->getSubscriptionId()Ljava/lang/String;

    move-result-object v2

    .line 26
    new-instance v3, Ls7/h;

    .line 27
    invoke-virtual/range {p1 .. p1}, Lw7/a;->getAddress()Ljava/lang/String;

    move-result-object v6

    .line 28
    invoke-virtual/range {p1 .. p1}, Lw7/a;->getEnabled()Z

    move-result v7

    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v7

    .line 29
    invoke-virtual/range {p1 .. p1}, Lw7/a;->getStatus()La8/f;

    move-result-object v8

    invoke-virtual {v8}, La8/f;->getValue()I

    move-result v8

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    .line 30
    sget-object v9, Lcom/onesignal/common/h;->INSTANCE:Lcom/onesignal/common/h;

    invoke-virtual {v9}, Lcom/onesignal/common/h;->getSdkVersion()Ljava/lang/String;

    move-result-object v9

    .line 31
    sget-object v10, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 32
    sget-object v11, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 33
    sget-object v12, Lcom/onesignal/common/j;->INSTANCE:Lcom/onesignal/common/j;

    invoke-virtual {v12}, Lcom/onesignal/common/j;->isRooted()Z

    move-result v12

    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v12

    .line 34
    sget-object v13, Lcom/onesignal/common/c;->INSTANCE:Lcom/onesignal/common/c;

    iget-object v14, v0, Lcom/onesignal/user/internal/operations/impl/executors/e;->_application:Lc5/f;

    invoke-interface {v14}, Lc5/f;->getAppContext()Landroid/content/Context;

    move-result-object v14

    invoke-virtual {v13, v14}, Lcom/onesignal/common/c;->getNetType(Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v14

    .line 35
    iget-object v15, v0, Lcom/onesignal/user/internal/operations/impl/executors/e;->_application:Lc5/f;

    invoke-interface {v15}, Lc5/f;->getAppContext()Landroid/content/Context;

    move-result-object v15

    invoke-virtual {v13, v15}, Lcom/onesignal/common/c;->getCarrierName(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v13

    .line 36
    sget-object v15, Lcom/onesignal/common/AndroidUtils;->INSTANCE:Lcom/onesignal/common/AndroidUtils;

    move-object/from16 p2, v3

    iget-object v3, v0, Lcom/onesignal/user/internal/operations/impl/executors/e;->_application:Lc5/f;

    invoke-interface {v3}, Lc5/f;->getAppContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v15, v3}, Lcom/onesignal/common/AndroidUtils;->getAppVersion(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v15

    move-object v3, v14

    move-object v14, v13

    move-object v13, v3

    move-object/from16 v3, p2

    .line 37
    invoke-direct/range {v3 .. v15}, Ls7/h;-><init>(Ljava/lang/String;Ls7/j;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v1
.end method

.method private final createSubscriptionsFromOperation(Lw7/c;Ljava/util/Map;)Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw7/c;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ls7/h;",
            ">;)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ls7/h;",
            ">;"
        }
    .end annotation

    .line 55
    invoke-static {p2}, Le9/a1;->l(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object p2

    .line 56
    invoke-virtual {p1}, Lw7/c;->getSubscriptionId()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method private final createSubscriptionsFromOperation(Lw7/o;Ljava/util/Map;)Ljava/util/Map;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw7/o;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ls7/h;",
            ">;)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ls7/h;",
            ">;"
        }
    .end annotation

    move-object/from16 v0, p2

    .line 1
    invoke-static {v0}, Le9/a1;->l(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v1

    .line 2
    invoke-virtual/range {p1 .. p1}, Lw7/o;->getSubscriptionId()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 3
    invoke-virtual/range {p1 .. p1}, Lw7/o;->getSubscriptionId()Ljava/lang/String;

    move-result-object v2

    .line 4
    new-instance v3, Ls7/h;

    .line 5
    invoke-virtual/range {p1 .. p1}, Lw7/o;->getSubscriptionId()Ljava/lang/String;

    move-result-object v4

    .line 6
    invoke-virtual/range {p1 .. p1}, Lw7/o;->getSubscriptionId()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    check-cast v5, Ls7/h;

    invoke-virtual {v5}, Ls7/h;->getType()Ls7/j;

    move-result-object v5

    .line 7
    invoke-virtual/range {p1 .. p1}, Lw7/o;->getSubscriptionId()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-static {v6}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    check-cast v6, Ls7/h;

    invoke-virtual {v6}, Ls7/h;->getToken()Ljava/lang/String;

    move-result-object v6

    .line 8
    invoke-virtual/range {p1 .. p1}, Lw7/o;->getSubscriptionId()Ljava/lang/String;

    move-result-object v7

    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    invoke-static {v7}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    check-cast v7, Ls7/h;

    invoke-virtual {v7}, Ls7/h;->getEnabled()Ljava/lang/Boolean;

    move-result-object v7

    .line 9
    invoke-virtual/range {p1 .. p1}, Lw7/o;->getSubscriptionId()Ljava/lang/String;

    move-result-object v8

    invoke-interface {v0, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    invoke-static {v8}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    check-cast v8, Ls7/h;

    invoke-virtual {v8}, Ls7/h;->getNotificationTypes()Ljava/lang/Integer;

    move-result-object v8

    .line 10
    invoke-virtual/range {p1 .. p1}, Lw7/o;->getSubscriptionId()Ljava/lang/String;

    move-result-object v9

    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    invoke-static {v9}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    check-cast v9, Ls7/h;

    invoke-virtual {v9}, Ls7/h;->getSdk()Ljava/lang/String;

    move-result-object v9

    .line 11
    invoke-virtual/range {p1 .. p1}, Lw7/o;->getSubscriptionId()Ljava/lang/String;

    move-result-object v10

    invoke-interface {v0, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    invoke-static {v10}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    check-cast v10, Ls7/h;

    invoke-virtual {v10}, Ls7/h;->getDeviceModel()Ljava/lang/String;

    move-result-object v10

    .line 12
    invoke-virtual/range {p1 .. p1}, Lw7/o;->getSubscriptionId()Ljava/lang/String;

    move-result-object v11

    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    invoke-static {v11}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    check-cast v11, Ls7/h;

    invoke-virtual {v11}, Ls7/h;->getDeviceOS()Ljava/lang/String;

    move-result-object v11

    .line 13
    invoke-virtual/range {p1 .. p1}, Lw7/o;->getSubscriptionId()Ljava/lang/String;

    move-result-object v12

    invoke-interface {v0, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    invoke-static {v12}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    check-cast v12, Ls7/h;

    invoke-virtual {v12}, Ls7/h;->getRooted()Ljava/lang/Boolean;

    move-result-object v12

    .line 14
    invoke-virtual/range {p1 .. p1}, Lw7/o;->getSubscriptionId()Ljava/lang/String;

    move-result-object v13

    invoke-interface {v0, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    invoke-static {v13}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    check-cast v13, Ls7/h;

    invoke-virtual {v13}, Ls7/h;->getNetType()Ljava/lang/Integer;

    move-result-object v13

    .line 15
    invoke-virtual/range {p1 .. p1}, Lw7/o;->getSubscriptionId()Ljava/lang/String;

    move-result-object v14

    invoke-interface {v0, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    invoke-static {v14}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    check-cast v14, Ls7/h;

    invoke-virtual {v14}, Ls7/h;->getCarrier()Ljava/lang/String;

    move-result-object v14

    .line 16
    invoke-virtual/range {p1 .. p1}, Lw7/o;->getSubscriptionId()Ljava/lang/String;

    move-result-object v15

    invoke-interface {v0, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    check-cast v0, Ls7/h;

    invoke-virtual {v0}, Ls7/h;->getAppVersion()Ljava/lang/String;

    move-result-object v15

    .line 17
    invoke-direct/range {v3 .. v15}, Ls7/h;-><init>(Ljava/lang/String;Ls7/j;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v1

    .line 18
    :cond_0
    invoke-virtual/range {p1 .. p1}, Lw7/o;->getSubscriptionId()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ls7/h;

    invoke-virtual/range {p1 .. p1}, Lw7/o;->getSubscriptionId()Ljava/lang/String;

    move-result-object v3

    const/16 v15, 0xffe

    const/16 v16, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-direct/range {v2 .. v16}, Ls7/h;-><init>(Ljava/lang/String;Ls7/j;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/k;)V

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v1
.end method

.method private final createSubscriptionsFromOperation(Lw7/p;Ljava/util/Map;)Ljava/util/Map;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw7/p;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ls7/h;",
            ">;)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ls7/h;",
            ">;"
        }
    .end annotation

    move-object/from16 v0, p2

    .line 38
    invoke-static {v0}, Le9/a1;->l(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v1

    .line 39
    invoke-virtual/range {p1 .. p1}, Lw7/p;->getSubscriptionId()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 40
    invoke-virtual/range {p1 .. p1}, Lw7/p;->getSubscriptionId()Ljava/lang/String;

    move-result-object v2

    .line 41
    new-instance v3, Ls7/h;

    .line 42
    invoke-virtual/range {p1 .. p1}, Lw7/p;->getSubscriptionId()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    check-cast v4, Ls7/h;

    invoke-virtual {v4}, Ls7/h;->getId()Ljava/lang/String;

    move-result-object v4

    .line 43
    invoke-virtual/range {p1 .. p1}, Lw7/p;->getSubscriptionId()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v0, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    check-cast v5, Ls7/h;

    invoke-virtual {v5}, Ls7/h;->getType()Ls7/j;

    move-result-object v5

    .line 44
    invoke-virtual/range {p1 .. p1}, Lw7/p;->getAddress()Ljava/lang/String;

    move-result-object v6

    .line 45
    invoke-virtual/range {p1 .. p1}, Lw7/p;->getEnabled()Z

    move-result v7

    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v7

    .line 46
    invoke-virtual/range {p1 .. p1}, Lw7/p;->getStatus()La8/f;

    move-result-object v8

    invoke-virtual {v8}, La8/f;->getValue()I

    move-result v8

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    .line 47
    invoke-virtual/range {p1 .. p1}, Lw7/p;->getSubscriptionId()Ljava/lang/String;

    move-result-object v9

    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    invoke-static {v9}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    check-cast v9, Ls7/h;

    invoke-virtual {v9}, Ls7/h;->getSdk()Ljava/lang/String;

    move-result-object v9

    .line 48
    invoke-virtual/range {p1 .. p1}, Lw7/p;->getSubscriptionId()Ljava/lang/String;

    move-result-object v10

    invoke-interface {v0, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    invoke-static {v10}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    check-cast v10, Ls7/h;

    invoke-virtual {v10}, Ls7/h;->getDeviceModel()Ljava/lang/String;

    move-result-object v10

    .line 49
    invoke-virtual/range {p1 .. p1}, Lw7/p;->getSubscriptionId()Ljava/lang/String;

    move-result-object v11

    invoke-interface {v0, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    invoke-static {v11}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    check-cast v11, Ls7/h;

    invoke-virtual {v11}, Ls7/h;->getDeviceOS()Ljava/lang/String;

    move-result-object v11

    .line 50
    invoke-virtual/range {p1 .. p1}, Lw7/p;->getSubscriptionId()Ljava/lang/String;

    move-result-object v12

    invoke-interface {v0, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    invoke-static {v12}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    check-cast v12, Ls7/h;

    invoke-virtual {v12}, Ls7/h;->getRooted()Ljava/lang/Boolean;

    move-result-object v12

    .line 51
    invoke-virtual/range {p1 .. p1}, Lw7/p;->getSubscriptionId()Ljava/lang/String;

    move-result-object v13

    invoke-interface {v0, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    invoke-static {v13}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    check-cast v13, Ls7/h;

    invoke-virtual {v13}, Ls7/h;->getNetType()Ljava/lang/Integer;

    move-result-object v13

    .line 52
    invoke-virtual/range {p1 .. p1}, Lw7/p;->getSubscriptionId()Ljava/lang/String;

    move-result-object v14

    invoke-interface {v0, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    invoke-static {v14}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    check-cast v14, Ls7/h;

    invoke-virtual {v14}, Ls7/h;->getCarrier()Ljava/lang/String;

    move-result-object v14

    .line 53
    invoke-virtual/range {p1 .. p1}, Lw7/p;->getSubscriptionId()Ljava/lang/String;

    move-result-object v15

    invoke-interface {v0, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    check-cast v0, Ls7/h;

    invoke-virtual {v0}, Ls7/h;->getAppVersion()Ljava/lang/String;

    move-result-object v15

    .line 54
    invoke-direct/range {v3 .. v15}, Ls7/h;-><init>(Ljava/lang/String;Ls7/j;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-object v1
.end method

.method private final createUser(Lw7/f;Ljava/util/List;Li9/e;)Ljava/lang/Object;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw7/f;",
            "Ljava/util/List<",
            "+",
            "Ll5/g;",
            ">;",
            "Li9/e<",
            "-",
            "Ll5/a;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p3

    .line 4
    .line 5
    instance-of v2, v0, Lcom/onesignal/user/internal/operations/impl/executors/e$b;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v0

    .line 10
    check-cast v2, Lcom/onesignal/user/internal/operations/impl/executors/e$b;

    .line 11
    .line 12
    iget v3, v2, Lcom/onesignal/user/internal/operations/impl/executors/e$b;->label:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lcom/onesignal/user/internal/operations/impl/executors/e$b;->label:I

    .line 22
    .line 23
    :goto_0
    move-object v8, v2

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance v2, Lcom/onesignal/user/internal/operations/impl/executors/e$b;

    .line 26
    .line 27
    invoke-direct {v2, v1, v0}, Lcom/onesignal/user/internal/operations/impl/executors/e$b;-><init>(Lcom/onesignal/user/internal/operations/impl/executors/e;Li9/e;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object v0, v8, Lcom/onesignal/user/internal/operations/impl/executors/e$b;->result:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v2, Lj9/a;->j:Lj9/a;

    .line 34
    .line 35
    iget v3, v8, Lcom/onesignal/user/internal/operations/impl/executors/e$b;->label:I

    .line 36
    .line 37
    const/4 v9, 0x2

    .line 38
    const/4 v10, 0x1

    .line 39
    if-eqz v3, :cond_2

    .line 40
    .line 41
    if-ne v3, v10, :cond_1

    .line 42
    .line 43
    iget-object v2, v8, Lcom/onesignal/user/internal/operations/impl/executors/e$b;->L$3:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v2, Ljava/util/List;

    .line 46
    .line 47
    iget-object v3, v8, Lcom/onesignal/user/internal/operations/impl/executors/e$b;->L$2:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v3, Ljava/util/Map;

    .line 50
    .line 51
    iget-object v4, v8, Lcom/onesignal/user/internal/operations/impl/executors/e$b;->L$1:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v4, Lw7/f;

    .line 54
    .line 55
    iget-object v5, v8, Lcom/onesignal/user/internal/operations/impl/executors/e$b;->L$0:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v5, Lcom/onesignal/user/internal/operations/impl/executors/e;

    .line 58
    .line 59
    :try_start_0
    invoke-static {v0}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V
    :try_end_0
    .catch Lx4/a; {:try_start_0 .. :try_end_0} :catch_0

    .line 60
    .line 61
    .line 62
    goto/16 :goto_5

    .line 63
    .line 64
    :catch_0
    move-exception v0

    .line 65
    goto/16 :goto_d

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
    invoke-static {v0}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    new-instance v7, Ljava/util/LinkedHashMap;

    .line 79
    .line 80
    invoke-direct {v7}, Ljava/util/LinkedHashMap;-><init>()V

    .line 81
    .line 82
    .line 83
    sget-object v0, Lcom/onesignal/common/k;->INSTANCE:Lcom/onesignal/common/k;

    .line 84
    .line 85
    invoke-virtual {v0}, Lcom/onesignal/common/k;->getTimeZoneId()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    const-string v3, "timezone_id"

    .line 90
    .line 91
    invoke-interface {v7, v3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    iget-object v0, v1, Lcom/onesignal/user/internal/operations/impl/executors/e;->_languageContext:Lj5/a;

    .line 95
    .line 96
    invoke-interface {v0}, Lj5/a;->getLanguage()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    const-string v3, "language"

    .line 101
    .line 102
    invoke-interface {v7, v3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    invoke-virtual/range {p1 .. p1}, Lw7/f;->getExternalId()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    sget-object v3, Le9/q0;->j:Le9/q0;

    .line 110
    .line 111
    if-eqz v0, :cond_3

    .line 112
    .line 113
    invoke-static {v3}, Le9/a1;->l(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-virtual/range {p1 .. p1}, Lw7/f;->getExternalId()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    invoke-static {v4}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    const-string v5, "external_id"

    .line 125
    .line 126
    invoke-interface {v0, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-object v5, v0

    .line 130
    goto :goto_2

    .line 131
    :cond_3
    move-object v5, v3

    .line 132
    :goto_2
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    if-eqz v4, :cond_8

    .line 141
    .line 142
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    check-cast v4, Ll5/g;

    .line 147
    .line 148
    instance-of v6, v4, Lw7/a;

    .line 149
    .line 150
    if-eqz v6, :cond_4

    .line 151
    .line 152
    check-cast v4, Lw7/a;

    .line 153
    .line 154
    invoke-direct {v1, v4, v3}, Lcom/onesignal/user/internal/operations/impl/executors/e;->createSubscriptionsFromOperation(Lw7/a;Ljava/util/Map;)Ljava/util/Map;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    goto :goto_3

    .line 159
    :cond_4
    instance-of v6, v4, Lw7/o;

    .line 160
    .line 161
    if-eqz v6, :cond_5

    .line 162
    .line 163
    check-cast v4, Lw7/o;

    .line 164
    .line 165
    invoke-direct {v1, v4, v3}, Lcom/onesignal/user/internal/operations/impl/executors/e;->createSubscriptionsFromOperation(Lw7/o;Ljava/util/Map;)Ljava/util/Map;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    goto :goto_3

    .line 170
    :cond_5
    instance-of v6, v4, Lw7/p;

    .line 171
    .line 172
    if-eqz v6, :cond_6

    .line 173
    .line 174
    check-cast v4, Lw7/p;

    .line 175
    .line 176
    invoke-direct {v1, v4, v3}, Lcom/onesignal/user/internal/operations/impl/executors/e;->createSubscriptionsFromOperation(Lw7/p;Ljava/util/Map;)Ljava/util/Map;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    goto :goto_3

    .line 181
    :cond_6
    instance-of v6, v4, Lw7/c;

    .line 182
    .line 183
    if-eqz v6, :cond_7

    .line 184
    .line 185
    check-cast v4, Lw7/c;

    .line 186
    .line 187
    invoke-direct {v1, v4, v3}, Lcom/onesignal/user/internal/operations/impl/executors/e;->createSubscriptionsFromOperation(Lw7/c;Ljava/util/Map;)Ljava/util/Map;

    .line 188
    .line 189
    .line 190
    move-result-object v3

    .line 191
    goto :goto_3

    .line 192
    :cond_7
    new-instance v0, Ljava/lang/Exception;

    .line 193
    .line 194
    new-instance v2, Ljava/lang/StringBuilder;

    .line 195
    .line 196
    const-string v3, "Unrecognized operation: "

    .line 197
    .line 198
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    invoke-direct {v0, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    throw v0

    .line 212
    :cond_8
    :try_start_1
    invoke-static {v3}, Le9/c1;->m(Ljava/util/Map;)Ljava/util/List;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    iget-object v3, v1, Lcom/onesignal/user/internal/operations/impl/executors/e;->_userBackend:Ls7/d;

    .line 217
    .line 218
    invoke-virtual/range {p1 .. p1}, Lw7/f;->getAppId()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v4

    .line 222
    new-instance v6, Ljava/util/ArrayList;

    .line 223
    .line 224
    const/16 v11, 0xa

    .line 225
    .line 226
    invoke-static {v0, v11}, Le9/e0;->n(Ljava/lang/Iterable;I)I

    .line 227
    .line 228
    .line 229
    move-result v11

    .line 230
    invoke-direct {v6, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 231
    .line 232
    .line 233
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 234
    .line 235
    .line 236
    move-result-object v11

    .line 237
    :goto_4
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 238
    .line 239
    .line 240
    move-result v12

    .line 241
    if-eqz v12, :cond_9

    .line 242
    .line 243
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v12

    .line 247
    check-cast v12, Ld9/q;

    .line 248
    .line 249
    iget-object v12, v12, Ld9/q;->k:Ljava/lang/Object;

    .line 250
    .line 251
    check-cast v12, Ls7/h;

    .line 252
    .line 253
    invoke-virtual {v6, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    goto :goto_4

    .line 257
    :cond_9
    iput-object v1, v8, Lcom/onesignal/user/internal/operations/impl/executors/e$b;->L$0:Ljava/lang/Object;

    .line 258
    .line 259
    move-object/from16 v11, p1

    .line 260
    .line 261
    iput-object v11, v8, Lcom/onesignal/user/internal/operations/impl/executors/e$b;->L$1:Ljava/lang/Object;

    .line 262
    .line 263
    iput-object v5, v8, Lcom/onesignal/user/internal/operations/impl/executors/e$b;->L$2:Ljava/lang/Object;

    .line 264
    .line 265
    iput-object v0, v8, Lcom/onesignal/user/internal/operations/impl/executors/e$b;->L$3:Ljava/lang/Object;

    .line 266
    .line 267
    iput v10, v8, Lcom/onesignal/user/internal/operations/impl/executors/e$b;->label:I

    .line 268
    .line 269
    invoke-interface/range {v3 .. v8}, Ls7/d;->createUser(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/util/Map;Li9/e;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v3

    .line 273
    if-ne v3, v2, :cond_a

    .line 274
    .line 275
    return-object v2

    .line 276
    :cond_a
    move-object v2, v0

    .line 277
    move-object v0, v3

    .line 278
    move-object v3, v5

    .line 279
    move-object v4, v11

    .line 280
    move-object v5, v1

    .line 281
    :goto_5
    check-cast v0, Ls7/a;

    .line 282
    .line 283
    new-instance v13, Ljava/util/LinkedHashMap;

    .line 284
    .line 285
    invoke-direct {v13}, Ljava/util/LinkedHashMap;-><init>()V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v0}, Ls7/a;->getIdentities()Ljava/util/Map;

    .line 289
    .line 290
    .line 291
    move-result-object v6

    .line 292
    const-string v7, "onesignal_id"

    .line 293
    .line 294
    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v6

    .line 298
    invoke-static {v6}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 299
    .line 300
    .line 301
    check-cast v6, Ljava/lang/String;

    .line 302
    .line 303
    invoke-virtual {v4}, Lw7/f;->getOnesignalId()Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v7

    .line 307
    invoke-interface {v13, v7, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    iget-object v7, v5, Lcom/onesignal/user/internal/operations/impl/executors/e;->_identityModelStore:Lv7/b;

    .line 311
    .line 312
    invoke-virtual {v7}, Lcom/onesignal/common/modeling/m;->getModel()Lcom/onesignal/common/modeling/i;

    .line 313
    .line 314
    .line 315
    move-result-object v7

    .line 316
    move-object v14, v7

    .line 317
    check-cast v14, Lv7/a;

    .line 318
    .line 319
    iget-object v7, v5, Lcom/onesignal/user/internal/operations/impl/executors/e;->_propertiesModelStore:Lcom/onesignal/user/internal/properties/b;

    .line 320
    .line 321
    invoke-virtual {v7}, Lcom/onesignal/common/modeling/m;->getModel()Lcom/onesignal/common/modeling/i;

    .line 322
    .line 323
    .line 324
    move-result-object v7

    .line 325
    check-cast v7, Lcom/onesignal/user/internal/properties/a;

    .line 326
    .line 327
    invoke-virtual {v14}, Lv7/a;->getOnesignalId()Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v8

    .line 331
    invoke-virtual {v4}, Lw7/f;->getOnesignalId()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v11

    .line 335
    invoke-static {v8, v11}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 336
    .line 337
    .line 338
    move-result v8

    .line 339
    if-eqz v8, :cond_b

    .line 340
    .line 341
    const-string v15, "onesignal_id"

    .line 342
    .line 343
    const-string v17, "HYDRATE"

    .line 344
    .line 345
    const/16 v19, 0x8

    .line 346
    .line 347
    const/16 v20, 0x0

    .line 348
    .line 349
    const/16 v18, 0x0

    .line 350
    .line 351
    move-object/from16 v16, v6

    .line 352
    .line 353
    invoke-static/range {v14 .. v20}, Lcom/onesignal/common/modeling/i;->setStringProperty$default(Lcom/onesignal/common/modeling/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 354
    .line 355
    .line 356
    goto :goto_6

    .line 357
    :cond_b
    move-object/from16 v16, v6

    .line 358
    .line 359
    :goto_6
    invoke-virtual {v7}, Lcom/onesignal/user/internal/properties/a;->getOnesignalId()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v6

    .line 363
    invoke-virtual {v4}, Lw7/f;->getOnesignalId()Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object v8

    .line 367
    invoke-static {v6, v8}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    move-result v6

    .line 371
    if-eqz v6, :cond_c

    .line 372
    .line 373
    const-string v15, "onesignalId"

    .line 374
    .line 375
    const-string v17, "HYDRATE"

    .line 376
    .line 377
    const/16 v19, 0x8

    .line 378
    .line 379
    const/16 v20, 0x0

    .line 380
    .line 381
    const/16 v18, 0x0

    .line 382
    .line 383
    move-object v14, v7

    .line 384
    invoke-static/range {v14 .. v20}, Lcom/onesignal/common/modeling/i;->setStringProperty$default(Lcom/onesignal/common/modeling/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 385
    .line 386
    .line 387
    move-object/from16 v6, v16

    .line 388
    .line 389
    goto :goto_7

    .line 390
    :cond_c
    move-object/from16 v6, v16

    .line 391
    .line 392
    :goto_7
    invoke-virtual {v0}, Ls7/a;->getSubscriptions()Ljava/util/List;

    .line 393
    .line 394
    .line 395
    move-result-object v0

    .line 396
    invoke-static {v0}, Le9/m0;->V(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 397
    .line 398
    .line 399
    move-result-object v0

    .line 400
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 401
    .line 402
    .line 403
    move-result-object v2

    .line 404
    :goto_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 405
    .line 406
    .line 407
    move-result v7

    .line 408
    const/4 v8, 0x0

    .line 409
    if-eqz v7, :cond_19

    .line 410
    .line 411
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 412
    .line 413
    .line 414
    move-result-object v7

    .line 415
    check-cast v7, Ld9/q;

    .line 416
    .line 417
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 418
    .line 419
    .line 420
    move-result-object v11

    .line 421
    :cond_d
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 422
    .line 423
    .line 424
    move-result v12

    .line 425
    if-eqz v12, :cond_e

    .line 426
    .line 427
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 428
    .line 429
    .line 430
    move-result-object v12

    .line 431
    move-object v14, v12

    .line 432
    check-cast v14, Ls7/h;

    .line 433
    .line 434
    invoke-virtual {v14}, Ls7/h;->getId()Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object v14

    .line 438
    iget-object v15, v7, Ld9/q;->j:Ljava/lang/Object;

    .line 439
    .line 440
    invoke-static {v14, v15}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 441
    .line 442
    .line 443
    move-result v14

    .line 444
    if-eqz v14, :cond_d

    .line 445
    .line 446
    goto :goto_9

    .line 447
    :cond_e
    move-object v12, v8

    .line 448
    :goto_9
    check-cast v12, Ls7/h;

    .line 449
    .line 450
    if-nez v12, :cond_12

    .line 451
    .line 452
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 453
    .line 454
    .line 455
    move-result-object v11

    .line 456
    :goto_a
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 457
    .line 458
    .line 459
    move-result v12

    .line 460
    if-eqz v12, :cond_10

    .line 461
    .line 462
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 463
    .line 464
    .line 465
    move-result-object v12

    .line 466
    move-object v14, v12

    .line 467
    check-cast v14, Ls7/h;

    .line 468
    .line 469
    invoke-virtual {v14}, Ls7/h;->getToken()Ljava/lang/String;

    .line 470
    .line 471
    .line 472
    move-result-object v15

    .line 473
    iget-object v10, v7, Ld9/q;->k:Ljava/lang/Object;

    .line 474
    .line 475
    check-cast v10, Ls7/h;

    .line 476
    .line 477
    invoke-virtual {v10}, Ls7/h;->getToken()Ljava/lang/String;

    .line 478
    .line 479
    .line 480
    move-result-object v10

    .line 481
    invoke-static {v15, v10}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 482
    .line 483
    .line 484
    move-result v10

    .line 485
    if-eqz v10, :cond_f

    .line 486
    .line 487
    invoke-virtual {v14}, Ls7/h;->getToken()Ljava/lang/String;

    .line 488
    .line 489
    .line 490
    move-result-object v10

    .line 491
    if-eqz v10, :cond_f

    .line 492
    .line 493
    invoke-static {v10}, Lba/a0;->C(Ljava/lang/CharSequence;)Z

    .line 494
    .line 495
    .line 496
    move-result v10

    .line 497
    if-eqz v10, :cond_11

    .line 498
    .line 499
    :cond_f
    const/4 v10, 0x1

    .line 500
    goto :goto_a

    .line 501
    :cond_10
    move-object v12, v8

    .line 502
    :cond_11
    check-cast v12, Ls7/h;

    .line 503
    .line 504
    :cond_12
    if-nez v12, :cond_15

    .line 505
    .line 506
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 507
    .line 508
    .line 509
    move-result-object v10

    .line 510
    :cond_13
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 511
    .line 512
    .line 513
    move-result v11

    .line 514
    if-eqz v11, :cond_14

    .line 515
    .line 516
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 517
    .line 518
    .line 519
    move-result-object v11

    .line 520
    move-object v12, v11

    .line 521
    check-cast v12, Ls7/h;

    .line 522
    .line 523
    invoke-virtual {v12}, Ls7/h;->getType()Ls7/j;

    .line 524
    .line 525
    .line 526
    move-result-object v12

    .line 527
    iget-object v14, v7, Ld9/q;->k:Ljava/lang/Object;

    .line 528
    .line 529
    check-cast v14, Ls7/h;

    .line 530
    .line 531
    invoke-virtual {v14}, Ls7/h;->getType()Ls7/j;

    .line 532
    .line 533
    .line 534
    move-result-object v14

    .line 535
    if-ne v12, v14, :cond_13

    .line 536
    .line 537
    goto :goto_b

    .line 538
    :cond_14
    move-object v11, v8

    .line 539
    :goto_b
    move-object v12, v11

    .line 540
    check-cast v12, Ls7/h;

    .line 541
    .line 542
    :cond_15
    if-eqz v12, :cond_17

    .line 543
    .line 544
    iget-object v7, v7, Ld9/q;->j:Ljava/lang/Object;

    .line 545
    .line 546
    invoke-virtual {v12}, Ls7/h;->getId()Ljava/lang/String;

    .line 547
    .line 548
    .line 549
    move-result-object v8

    .line 550
    invoke-static {v8}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 551
    .line 552
    .line 553
    invoke-interface {v13, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 554
    .line 555
    .line 556
    iget-object v8, v5, Lcom/onesignal/user/internal/operations/impl/executors/e;->_configModelStore:Lcom/onesignal/core/internal/config/b;

    .line 557
    .line 558
    invoke-virtual {v8}, Lcom/onesignal/common/modeling/m;->getModel()Lcom/onesignal/common/modeling/i;

    .line 559
    .line 560
    .line 561
    move-result-object v8

    .line 562
    check-cast v8, Lcom/onesignal/core/internal/config/a;

    .line 563
    .line 564
    invoke-virtual {v8}, Lcom/onesignal/core/internal/config/a;->getPushSubscriptionId()Ljava/lang/String;

    .line 565
    .line 566
    .line 567
    move-result-object v8

    .line 568
    invoke-static {v8, v7}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 569
    .line 570
    .line 571
    move-result v8

    .line 572
    if-eqz v8, :cond_16

    .line 573
    .line 574
    iget-object v8, v5, Lcom/onesignal/user/internal/operations/impl/executors/e;->_configModelStore:Lcom/onesignal/core/internal/config/b;

    .line 575
    .line 576
    invoke-virtual {v8}, Lcom/onesignal/common/modeling/m;->getModel()Lcom/onesignal/common/modeling/i;

    .line 577
    .line 578
    .line 579
    move-result-object v8

    .line 580
    check-cast v8, Lcom/onesignal/core/internal/config/a;

    .line 581
    .line 582
    invoke-virtual {v12}, Ls7/h;->getId()Ljava/lang/String;

    .line 583
    .line 584
    .line 585
    move-result-object v10

    .line 586
    invoke-virtual {v8, v10}, Lcom/onesignal/core/internal/config/a;->setPushSubscriptionId(Ljava/lang/String;)V

    .line 587
    .line 588
    .line 589
    :cond_16
    iget-object v8, v5, Lcom/onesignal/user/internal/operations/impl/executors/e;->_subscriptionsModelStore:La8/e;

    .line 590
    .line 591
    check-cast v7, Ljava/lang/String;

    .line 592
    .line 593
    invoke-virtual {v8, v7}, Lcom/onesignal/common/modeling/k;->get(Ljava/lang/String;)Lcom/onesignal/common/modeling/i;

    .line 594
    .line 595
    .line 596
    move-result-object v7

    .line 597
    move-object v14, v7

    .line 598
    check-cast v14, La8/d;

    .line 599
    .line 600
    if-eqz v14, :cond_18

    .line 601
    .line 602
    const-string v15, "id"

    .line 603
    .line 604
    invoke-virtual {v12}, Ls7/h;->getId()Ljava/lang/String;

    .line 605
    .line 606
    .line 607
    move-result-object v16

    .line 608
    invoke-static/range {v16 .. v16}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 609
    .line 610
    .line 611
    const-string v17, "HYDRATE"

    .line 612
    .line 613
    const/16 v19, 0x8

    .line 614
    .line 615
    const/16 v20, 0x0

    .line 616
    .line 617
    const/16 v18, 0x0

    .line 618
    .line 619
    invoke-static/range {v14 .. v20}, Lcom/onesignal/common/modeling/i;->setStringProperty$default(Lcom/onesignal/common/modeling/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 620
    .line 621
    .line 622
    goto :goto_c

    .line 623
    :cond_17
    new-instance v10, Ljava/lang/StringBuilder;

    .line 624
    .line 625
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 626
    .line 627
    .line 628
    const-string v11, "LoginUserOperationExecutor.createUser response is missing subscription data for "

    .line 629
    .line 630
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 631
    .line 632
    .line 633
    iget-object v7, v7, Ld9/q;->j:Ljava/lang/Object;

    .line 634
    .line 635
    check-cast v7, Ljava/lang/String;

    .line 636
    .line 637
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 638
    .line 639
    .line 640
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 641
    .line 642
    .line 643
    move-result-object v7

    .line 644
    invoke-static {v7, v8, v9, v8}, Lcom/onesignal/debug/internal/logging/b;->error$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 645
    .line 646
    .line 647
    :cond_18
    :goto_c
    invoke-static {v0}, Lkotlin/jvm/internal/p0;->a(Ljava/lang/Object;)Ljava/util/Collection;

    .line 648
    .line 649
    .line 650
    move-result-object v7

    .line 651
    invoke-interface {v7, v12}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 652
    .line 653
    .line 654
    const/4 v10, 0x1

    .line 655
    goto/16 :goto_8

    .line 656
    .line 657
    :cond_19
    invoke-interface {v3}, Ljava/util/Map;->isEmpty()Z

    .line 658
    .line 659
    .line 660
    move-result v0

    .line 661
    if-nez v0, :cond_1a

    .line 662
    .line 663
    new-instance v0, Lw7/h;

    .line 664
    .line 665
    invoke-virtual {v4}, Lw7/f;->getAppId()Ljava/lang/String;

    .line 666
    .line 667
    .line 668
    move-result-object v2

    .line 669
    invoke-direct {v0, v2, v6}, Lw7/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 670
    .line 671
    .line 672
    invoke-static {v0}, Le9/c0;->c(Ljava/lang/Object;)Ljava/util/List;

    .line 673
    .line 674
    .line 675
    move-result-object v8

    .line 676
    :cond_1a
    move-object v14, v8

    .line 677
    new-instance v11, Ll5/a;

    .line 678
    .line 679
    sget-object v12, Ll5/b;->SUCCESS:Ll5/b;

    .line 680
    .line 681
    const/16 v16, 0x8

    .line 682
    .line 683
    const/16 v17, 0x0

    .line 684
    .line 685
    const/4 v15, 0x0

    .line 686
    invoke-direct/range {v11 .. v17}, Ll5/a;-><init>(Ll5/b;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/k;)V
    :try_end_1
    .catch Lx4/a; {:try_start_1 .. :try_end_1} :catch_0

    .line 687
    .line 688
    .line 689
    return-object v11

    .line 690
    :goto_d
    sget-object v2, Lcom/onesignal/common/g;->INSTANCE:Lcom/onesignal/common/g;

    .line 691
    .line 692
    invoke-virtual {v0}, Lx4/a;->getStatusCode()I

    .line 693
    .line 694
    .line 695
    move-result v3

    .line 696
    invoke-virtual {v2, v3}, Lcom/onesignal/common/g;->getResponseStatusType(I)Lcom/onesignal/common/g$a;

    .line 697
    .line 698
    .line 699
    move-result-object v2

    .line 700
    sget-object v3, Lcom/onesignal/user/internal/operations/impl/executors/f;->$EnumSwitchMapping$1:[I

    .line 701
    .line 702
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 703
    .line 704
    .line 705
    move-result v2

    .line 706
    aget v2, v3, v2

    .line 707
    .line 708
    const/4 v3, 0x1

    .line 709
    if-eq v2, v3, :cond_1c

    .line 710
    .line 711
    if-eq v2, v9, :cond_1b

    .line 712
    .line 713
    new-instance v10, Ll5/a;

    .line 714
    .line 715
    sget-object v11, Ll5/b;->FAIL_PAUSE_OPREPO:Ll5/b;

    .line 716
    .line 717
    const/16 v15, 0xe

    .line 718
    .line 719
    const/16 v16, 0x0

    .line 720
    .line 721
    const/4 v12, 0x0

    .line 722
    const/4 v13, 0x0

    .line 723
    const/4 v14, 0x0

    .line 724
    invoke-direct/range {v10 .. v16}, Ll5/a;-><init>(Ll5/b;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/k;)V

    .line 725
    .line 726
    .line 727
    goto :goto_e

    .line 728
    :cond_1b
    new-instance v2, Ll5/a;

    .line 729
    .line 730
    sget-object v3, Ll5/b;->FAIL_UNAUTHORIZED:Ll5/b;

    .line 731
    .line 732
    invoke-virtual {v0}, Lx4/a;->getRetryAfterSeconds()Ljava/lang/Integer;

    .line 733
    .line 734
    .line 735
    move-result-object v6

    .line 736
    const/4 v7, 0x6

    .line 737
    const/4 v8, 0x0

    .line 738
    const/4 v4, 0x0

    .line 739
    const/4 v5, 0x0

    .line 740
    invoke-direct/range {v2 .. v8}, Ll5/a;-><init>(Ll5/b;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/k;)V

    .line 741
    .line 742
    .line 743
    move-object v10, v2

    .line 744
    goto :goto_e

    .line 745
    :cond_1c
    new-instance v3, Ll5/a;

    .line 746
    .line 747
    sget-object v4, Ll5/b;->FAIL_RETRY:Ll5/b;

    .line 748
    .line 749
    invoke-virtual {v0}, Lx4/a;->getRetryAfterSeconds()Ljava/lang/Integer;

    .line 750
    .line 751
    .line 752
    move-result-object v7

    .line 753
    const/4 v8, 0x6

    .line 754
    const/4 v9, 0x0

    .line 755
    const/4 v5, 0x0

    .line 756
    const/4 v6, 0x0

    .line 757
    invoke-direct/range {v3 .. v9}, Ll5/a;-><init>(Ll5/b;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/k;)V

    .line 758
    .line 759
    .line 760
    move-object v10, v3

    .line 761
    :goto_e
    return-object v10
.end method

.method private final loginUser(Lw7/f;Ljava/util/List;Li9/e;)Ljava/lang/Object;
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw7/f;",
            "Ljava/util/List<",
            "+",
            "Ll5/g;",
            ">;",
            "Li9/e<",
            "-",
            "Ll5/a;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    instance-of v4, v3, Lcom/onesignal/user/internal/operations/impl/executors/e$c;

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    move-object v4, v3

    .line 14
    check-cast v4, Lcom/onesignal/user/internal/operations/impl/executors/e$c;

    .line 15
    .line 16
    iget v5, v4, Lcom/onesignal/user/internal/operations/impl/executors/e$c;->label:I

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
    iput v5, v4, Lcom/onesignal/user/internal/operations/impl/executors/e$c;->label:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v4, Lcom/onesignal/user/internal/operations/impl/executors/e$c;

    .line 29
    .line 30
    invoke-direct {v4, v0, v3}, Lcom/onesignal/user/internal/operations/impl/executors/e$c;-><init>(Lcom/onesignal/user/internal/operations/impl/executors/e;Li9/e;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    iget-object v3, v4, Lcom/onesignal/user/internal/operations/impl/executors/e$c;->result:Ljava/lang/Object;

    .line 34
    .line 35
    sget-object v5, Lj9/a;->j:Lj9/a;

    .line 36
    .line 37
    iget v6, v4, Lcom/onesignal/user/internal/operations/impl/executors/e$c;->label:I

    .line 38
    .line 39
    const/4 v7, 0x4

    .line 40
    const/4 v8, 0x3

    .line 41
    const/4 v9, 0x1

    .line 42
    const/4 v10, 0x2

    .line 43
    if-eqz v6, :cond_5

    .line 44
    .line 45
    if-eq v6, v9, :cond_4

    .line 46
    .line 47
    if-eq v6, v10, :cond_3

    .line 48
    .line 49
    if-eq v6, v8, :cond_2

    .line 50
    .line 51
    if-ne v6, v7, :cond_1

    .line 52
    .line 53
    invoke-static {v3}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    return-object v3

    .line 57
    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    .line 61
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw v1

    .line 65
    :cond_2
    invoke-static {v3}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    return-object v3

    .line 69
    :cond_3
    iget-object v1, v4, Lcom/onesignal/user/internal/operations/impl/executors/e$c;->L$2:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v1, Ljava/util/List;

    .line 72
    .line 73
    iget-object v2, v4, Lcom/onesignal/user/internal/operations/impl/executors/e$c;->L$1:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v2, Lw7/f;

    .line 76
    .line 77
    iget-object v6, v4, Lcom/onesignal/user/internal/operations/impl/executors/e$c;->L$0:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v6, Lcom/onesignal/user/internal/operations/impl/executors/e;

    .line 80
    .line 81
    invoke-static {v3}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    move-object/from16 v20, v2

    .line 85
    .line 86
    move-object v2, v1

    .line 87
    move-object/from16 v1, v20

    .line 88
    .line 89
    goto/16 :goto_3

    .line 90
    .line 91
    :cond_4
    invoke-static {v3}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    return-object v3

    .line 95
    :cond_5
    invoke-static {v3}, Lcom/bumptech/glide/d;->p0(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    if-eqz v2, :cond_6

    .line 99
    .line 100
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    if-eqz v3, :cond_6

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_6
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    :cond_7
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 112
    .line 113
    .line 114
    move-result v6

    .line 115
    if-eqz v6, :cond_8

    .line 116
    .line 117
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v6

    .line 121
    check-cast v6, Ll5/g;

    .line 122
    .line 123
    instance-of v11, v6, Lw7/a;

    .line 124
    .line 125
    if-nez v11, :cond_9

    .line 126
    .line 127
    instance-of v6, v6, Lw7/o;

    .line 128
    .line 129
    if-eqz v6, :cond_7

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_8
    :goto_1
    invoke-virtual {v1}, Lw7/f;->getExternalId()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    if-nez v3, :cond_9

    .line 137
    .line 138
    new-instance v11, Ll5/a;

    .line 139
    .line 140
    sget-object v12, Ll5/b;->FAIL_NORETRY:Ll5/b;

    .line 141
    .line 142
    const/16 v16, 0xe

    .line 143
    .line 144
    const/16 v17, 0x0

    .line 145
    .line 146
    const/4 v13, 0x0

    .line 147
    const/4 v14, 0x0

    .line 148
    const/4 v15, 0x0

    .line 149
    invoke-direct/range {v11 .. v17}, Ll5/a;-><init>(Ll5/b;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/k;)V

    .line 150
    .line 151
    .line 152
    return-object v11

    .line 153
    :cond_9
    :goto_2
    invoke-virtual {v1}, Lw7/f;->getExistingOnesignalId()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    if-eqz v3, :cond_13

    .line 158
    .line 159
    invoke-virtual {v1}, Lw7/f;->getExternalId()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    if-nez v3, :cond_a

    .line 164
    .line 165
    goto/16 :goto_5

    .line 166
    .line 167
    :cond_a
    iget-object v3, v0, Lcom/onesignal/user/internal/operations/impl/executors/e;->_identityOperationExecutor:Lcom/onesignal/user/internal/operations/impl/executors/a;

    .line 168
    .line 169
    new-instance v6, Lw7/i;

    .line 170
    .line 171
    invoke-virtual {v1}, Lw7/f;->getAppId()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v11

    .line 175
    invoke-virtual {v1}, Lw7/f;->getExistingOnesignalId()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v12

    .line 179
    invoke-static {v12}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v1}, Lw7/f;->getExternalId()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v13

    .line 186
    invoke-static {v13}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    const-string v14, "external_id"

    .line 190
    .line 191
    invoke-direct {v6, v11, v12, v14, v13}, Lw7/i;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    invoke-static {v6}, Le9/c0;->c(Ljava/lang/Object;)Ljava/util/List;

    .line 195
    .line 196
    .line 197
    move-result-object v6

    .line 198
    iput-object v0, v4, Lcom/onesignal/user/internal/operations/impl/executors/e$c;->L$0:Ljava/lang/Object;

    .line 199
    .line 200
    iput-object v1, v4, Lcom/onesignal/user/internal/operations/impl/executors/e$c;->L$1:Ljava/lang/Object;

    .line 201
    .line 202
    iput-object v2, v4, Lcom/onesignal/user/internal/operations/impl/executors/e$c;->L$2:Ljava/lang/Object;

    .line 203
    .line 204
    iput v10, v4, Lcom/onesignal/user/internal/operations/impl/executors/e$c;->label:I

    .line 205
    .line 206
    invoke-virtual {v3, v6, v4}, Lcom/onesignal/user/internal/operations/impl/executors/a;->execute(Ljava/util/List;Li9/e;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    if-ne v3, v5, :cond_b

    .line 211
    .line 212
    goto/16 :goto_6

    .line 213
    .line 214
    :cond_b
    move-object v6, v0

    .line 215
    :goto_3
    check-cast v3, Ll5/a;

    .line 216
    .line 217
    invoke-virtual {v3}, Ll5/a;->getResult()Ll5/b;

    .line 218
    .line 219
    .line 220
    move-result-object v11

    .line 221
    sget-object v12, Lcom/onesignal/user/internal/operations/impl/executors/f;->$EnumSwitchMapping$0:[I

    .line 222
    .line 223
    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    .line 224
    .line 225
    .line 226
    move-result v11

    .line 227
    aget v11, v12, v11

    .line 228
    .line 229
    if-eq v11, v9, :cond_10

    .line 230
    .line 231
    const/16 v9, 0x22

    .line 232
    .line 233
    const/4 v12, 0x0

    .line 234
    if-eq v11, v10, :cond_e

    .line 235
    .line 236
    if-eq v11, v8, :cond_c

    .line 237
    .line 238
    new-instance v13, Ll5/a;

    .line 239
    .line 240
    invoke-virtual {v3}, Ll5/a;->getResult()Ll5/b;

    .line 241
    .line 242
    .line 243
    move-result-object v14

    .line 244
    const/16 v18, 0xe

    .line 245
    .line 246
    const/16 v19, 0x0

    .line 247
    .line 248
    const/4 v15, 0x0

    .line 249
    const/16 v16, 0x0

    .line 250
    .line 251
    const/16 v17, 0x0

    .line 252
    .line 253
    invoke-direct/range {v13 .. v19}, Ll5/a;-><init>(Ll5/b;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/k;)V

    .line 254
    .line 255
    .line 256
    return-object v13

    .line 257
    :cond_c
    new-instance v3, Ljava/lang/StringBuilder;

    .line 258
    .line 259
    const-string v8, "LoginUserOperationExecutor encountered error. Attempt to recover by switching to user with \"external_id\": \""

    .line 260
    .line 261
    invoke-direct {v3, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v1}, Lw7/f;->getExternalId()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v8

    .line 268
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    invoke-static {v3, v12, v10, v12}, Lcom/onesignal/debug/internal/logging/b;->error$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 279
    .line 280
    .line 281
    iput-object v12, v4, Lcom/onesignal/user/internal/operations/impl/executors/e$c;->L$0:Ljava/lang/Object;

    .line 282
    .line 283
    iput-object v12, v4, Lcom/onesignal/user/internal/operations/impl/executors/e$c;->L$1:Ljava/lang/Object;

    .line 284
    .line 285
    iput-object v12, v4, Lcom/onesignal/user/internal/operations/impl/executors/e$c;->L$2:Ljava/lang/Object;

    .line 286
    .line 287
    iput v7, v4, Lcom/onesignal/user/internal/operations/impl/executors/e$c;->label:I

    .line 288
    .line 289
    invoke-direct {v6, v1, v2, v4}, Lcom/onesignal/user/internal/operations/impl/executors/e;->createUser(Lw7/f;Ljava/util/List;Li9/e;)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    if-ne v1, v5, :cond_d

    .line 294
    .line 295
    goto/16 :goto_6

    .line 296
    .line 297
    :cond_d
    return-object v1

    .line 298
    :cond_e
    new-instance v3, Ljava/lang/StringBuilder;

    .line 299
    .line 300
    const-string v7, "LoginUserOperationExecutor now handling 409 response with \"code\": \"user-2\" by switching to user with \"external_id\": \""

    .line 301
    .line 302
    invoke-direct {v3, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v1}, Lw7/f;->getExternalId()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v7

    .line 309
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 310
    .line 311
    .line 312
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 313
    .line 314
    .line 315
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v3

    .line 319
    invoke-static {v3, v12, v10, v12}, Lcom/onesignal/debug/internal/logging/b;->debug$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 320
    .line 321
    .line 322
    iput-object v12, v4, Lcom/onesignal/user/internal/operations/impl/executors/e$c;->L$0:Ljava/lang/Object;

    .line 323
    .line 324
    iput-object v12, v4, Lcom/onesignal/user/internal/operations/impl/executors/e$c;->L$1:Ljava/lang/Object;

    .line 325
    .line 326
    iput-object v12, v4, Lcom/onesignal/user/internal/operations/impl/executors/e$c;->L$2:Ljava/lang/Object;

    .line 327
    .line 328
    iput v8, v4, Lcom/onesignal/user/internal/operations/impl/executors/e$c;->label:I

    .line 329
    .line 330
    invoke-direct {v6, v1, v2, v4}, Lcom/onesignal/user/internal/operations/impl/executors/e;->createUser(Lw7/f;Ljava/util/List;Li9/e;)Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v1

    .line 334
    if-ne v1, v5, :cond_f

    .line 335
    .line 336
    goto/16 :goto_6

    .line 337
    .line 338
    :cond_f
    return-object v1

    .line 339
    :cond_10
    invoke-virtual {v1}, Lw7/f;->getExistingOnesignalId()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v8

    .line 343
    invoke-static {v8}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 344
    .line 345
    .line 346
    iget-object v2, v6, Lcom/onesignal/user/internal/operations/impl/executors/e;->_identityModelStore:Lv7/b;

    .line 347
    .line 348
    invoke-virtual {v2}, Lcom/onesignal/common/modeling/m;->getModel()Lcom/onesignal/common/modeling/i;

    .line 349
    .line 350
    .line 351
    move-result-object v2

    .line 352
    check-cast v2, Lv7/a;

    .line 353
    .line 354
    invoke-virtual {v2}, Lv7/a;->getOnesignalId()Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v2

    .line 358
    invoke-virtual {v1}, Lw7/f;->getOnesignalId()Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v3

    .line 362
    invoke-static {v2, v3}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 363
    .line 364
    .line 365
    move-result v2

    .line 366
    if-eqz v2, :cond_11

    .line 367
    .line 368
    iget-object v2, v6, Lcom/onesignal/user/internal/operations/impl/executors/e;->_identityModelStore:Lv7/b;

    .line 369
    .line 370
    invoke-virtual {v2}, Lcom/onesignal/common/modeling/m;->getModel()Lcom/onesignal/common/modeling/i;

    .line 371
    .line 372
    .line 373
    move-result-object v7

    .line 374
    const/16 v12, 0x8

    .line 375
    .line 376
    const/4 v13, 0x0

    .line 377
    move-object v9, v8

    .line 378
    const-string v8, "onesignal_id"

    .line 379
    .line 380
    const-string v10, "HYDRATE"

    .line 381
    .line 382
    const/4 v11, 0x0

    .line 383
    invoke-static/range {v7 .. v13}, Lcom/onesignal/common/modeling/i;->setStringProperty$default(Lcom/onesignal/common/modeling/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 384
    .line 385
    .line 386
    goto :goto_4

    .line 387
    :cond_11
    move-object v9, v8

    .line 388
    :goto_4
    iget-object v2, v6, Lcom/onesignal/user/internal/operations/impl/executors/e;->_propertiesModelStore:Lcom/onesignal/user/internal/properties/b;

    .line 389
    .line 390
    invoke-virtual {v2}, Lcom/onesignal/common/modeling/m;->getModel()Lcom/onesignal/common/modeling/i;

    .line 391
    .line 392
    .line 393
    move-result-object v2

    .line 394
    check-cast v2, Lcom/onesignal/user/internal/properties/a;

    .line 395
    .line 396
    invoke-virtual {v2}, Lcom/onesignal/user/internal/properties/a;->getOnesignalId()Ljava/lang/String;

    .line 397
    .line 398
    .line 399
    move-result-object v2

    .line 400
    invoke-virtual {v1}, Lw7/f;->getOnesignalId()Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v3

    .line 404
    invoke-static {v2, v3}, Lkotlin/jvm/internal/s;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 405
    .line 406
    .line 407
    move-result v2

    .line 408
    if-eqz v2, :cond_12

    .line 409
    .line 410
    iget-object v2, v6, Lcom/onesignal/user/internal/operations/impl/executors/e;->_propertiesModelStore:Lcom/onesignal/user/internal/properties/b;

    .line 411
    .line 412
    invoke-virtual {v2}, Lcom/onesignal/common/modeling/m;->getModel()Lcom/onesignal/common/modeling/i;

    .line 413
    .line 414
    .line 415
    move-result-object v6

    .line 416
    const/16 v11, 0x8

    .line 417
    .line 418
    const/4 v12, 0x0

    .line 419
    const-string v7, "onesignalId"

    .line 420
    .line 421
    move-object v8, v9

    .line 422
    const-string v9, "HYDRATE"

    .line 423
    .line 424
    const/4 v10, 0x0

    .line 425
    invoke-static/range {v6 .. v12}, Lcom/onesignal/common/modeling/i;->setStringProperty$default(Lcom/onesignal/common/modeling/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 426
    .line 427
    .line 428
    move-object v9, v8

    .line 429
    :cond_12
    new-instance v2, Ll5/a;

    .line 430
    .line 431
    sget-object v3, Ll5/b;->SUCCESS_STARTING_ONLY:Ll5/b;

    .line 432
    .line 433
    invoke-virtual {v1}, Lw7/f;->getOnesignalId()Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v1

    .line 437
    new-instance v4, Ld9/q;

    .line 438
    .line 439
    invoke-direct {v4, v1, v9}, Ld9/q;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 440
    .line 441
    .line 442
    invoke-static {v4}, Le9/z0;->b(Ld9/q;)Ljava/util/Map;

    .line 443
    .line 444
    .line 445
    move-result-object v4

    .line 446
    const/16 v7, 0xc

    .line 447
    .line 448
    const/4 v8, 0x0

    .line 449
    const/4 v5, 0x0

    .line 450
    const/4 v6, 0x0

    .line 451
    invoke-direct/range {v2 .. v8}, Ll5/a;-><init>(Ll5/b;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/k;)V

    .line 452
    .line 453
    .line 454
    return-object v2

    .line 455
    :cond_13
    :goto_5
    iput v9, v4, Lcom/onesignal/user/internal/operations/impl/executors/e$c;->label:I

    .line 456
    .line 457
    invoke-direct {v0, v1, v2, v4}, Lcom/onesignal/user/internal/operations/impl/executors/e;->createUser(Lw7/f;Ljava/util/List;Li9/e;)Ljava/lang/Object;

    .line 458
    .line 459
    .line 460
    move-result-object v1

    .line 461
    if-ne v1, v5, :cond_14

    .line 462
    .line 463
    :goto_6
    return-object v5

    .line 464
    :cond_14
    return-object v1
.end method


# virtual methods
.method public execute(Ljava/util/List;Li9/e;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Ll5/g;",
            ">;",
            "Li9/e<",
            "-",
            "Ll5/a;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "LoginUserOperationExecutor(operation: "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const/16 v1, 0x29

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x0

    .line 21
    const/4 v2, 0x2

    .line 22
    invoke-static {v0, v1, v2, v1}, Lcom/onesignal/debug/internal/logging/b;->debug$default(Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-static {p1}, Le9/m0;->B(Ljava/util/List;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Ll5/g;

    .line 30
    .line 31
    instance-of v1, v0, Lw7/f;

    .line 32
    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    check-cast v0, Lw7/f;

    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    invoke-static {p1, v1}, Le9/m0;->A(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-direct {p0, v0, p1, p2}, Lcom/onesignal/user/internal/operations/impl/executors/e;->loginUser(Lw7/f;Ljava/util/List;Li9/e;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    return-object p1

    .line 47
    :cond_0
    new-instance p1, Ljava/lang/Exception;

    .line 48
    .line 49
    new-instance p2, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    const-string v1, "Unrecognized operation: "

    .line 52
    .line 53
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p1
.end method

.method public getOperations()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "login-user"

    .line 2
    .line 3
    invoke-static {v0}, Le9/c0;->c(Ljava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
