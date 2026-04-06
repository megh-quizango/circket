.class public final Lu/g;
.super Lf0/c;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic c:Lf0/c;


# direct methods
.method public constructor <init>(Lf0/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu/g;->c:Lf0/c;

    .line 2
    .line 3
    invoke-direct {p0}, Lf0/c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lf0/b;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object p1, p0, Lu/g;->c:Lf0/c;

    .line 2
    .line 3
    iget-object p1, p1, Lf0/c;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Float;

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return-object p1

    .line 11
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const v0, 0x40233333    # 2.55f

    .line 16
    .line 17
    .line 18
    mul-float/2addr p1, v0

    .line 19
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method
