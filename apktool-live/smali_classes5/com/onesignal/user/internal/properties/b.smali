.class public Lcom/onesignal/user/internal/properties/b;
.super Lcom/onesignal/common/modeling/m;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public constructor <init>(Lo5/b;)V
    .locals 3

    .line 1
    const-string v0, "prefs"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/onesignal/common/modeling/l;

    .line 7
    .line 8
    sget-object v1, Lcom/onesignal/user/internal/properties/b$a;->INSTANCE:Lcom/onesignal/user/internal/properties/b$a;

    .line 9
    .line 10
    const-string v2, "properties"

    .line 11
    .line 12
    invoke-direct {v0, v1, v2, p1}, Lcom/onesignal/common/modeling/l;-><init>(Ls9/a;Ljava/lang/String;Lo5/b;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0, v0}, Lcom/onesignal/common/modeling/m;-><init>(Lcom/onesignal/common/modeling/k;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
