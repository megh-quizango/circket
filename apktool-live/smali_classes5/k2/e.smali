.class public final Lk2/e;
.super Landroid/util/Property;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final a:Lk2/e;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lk2/e;

    .line 2
    .line 3
    const-string v1, "circularReveal"

    .line 4
    .line 5
    const-class v2, Lk2/g;

    .line 6
    .line 7
    invoke-direct {v0, v2, v1}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lk2/e;->a:Lk2/e;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lk2/h;

    .line 2
    .line 3
    invoke-interface {p1}, Lk2/h;->getRevealInfo()Lk2/g;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final set(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lk2/h;

    .line 2
    .line 3
    check-cast p2, Lk2/g;

    .line 4
    .line 5
    invoke-interface {p1, p2}, Lk2/h;->setRevealInfo(Lk2/g;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
