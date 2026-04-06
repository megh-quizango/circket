.class public final Lpa/j;
.super Lpa/h;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 2
    const-string v0, "An unknown field for index "

    .line 3
    invoke-static {p1, v0}, La5/a;->h(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 4
    invoke-direct {p0, p1}, Lpa/j;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lpa/h;-><init>(Ljava/lang/String;)V

    return-void
.end method
