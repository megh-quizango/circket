.class public final Lcom/onesignal/notifications/internal/registration/impl/g;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Li7/b;
.implements Lcom/onesignal/notifications/internal/registration/impl/b;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public fireCallback(Ljava/lang/String;Li9/e;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Li9/e<",
            "-",
            "Ld9/r0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 2
    .line 3
    return-object p1
.end method

.method public registerForPush(Li9/e;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li9/e<",
            "-",
            "Li7/a;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance p1, Li7/a;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    sget-object v1, La8/f;->ERROR:La8/f;

    .line 5
    .line 6
    invoke-direct {p1, v0, v1}, Li7/a;-><init>(Ljava/lang/String;La8/f;)V

    .line 7
    .line 8
    .line 9
    return-object p1
.end method
