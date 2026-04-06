.class public final Ll0/r;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final a:Lf1/i;

.field public final b:Lg1/d;

.field public c:I


# direct methods
.method public constructor <init>(Lf1/i;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ll0/q;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Ll0/q;-><init>(Ll0/r;)V

    .line 7
    .line 8
    .line 9
    const/16 v1, 0x96

    .line 10
    .line 11
    invoke-static {v1, v0}, Lg1/g;->a(ILg1/c;)Lg1/d;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Ll0/r;->b:Lg1/d;

    .line 16
    .line 17
    iput-object p1, p0, Ll0/r;->a:Lf1/i;

    .line 18
    .line 19
    return-void
.end method
