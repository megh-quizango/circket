.class public final Ll0/q;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg1/c;


# instance fields
.field public final synthetic j:Ll0/r;


# direct methods
.method public constructor <init>(Ll0/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll0/q;->j:Ll0/r;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c()Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, Ll0/m;

    .line 2
    .line 3
    iget-object v1, p0, Ll0/q;->j:Ll0/r;

    .line 4
    .line 5
    iget-object v2, v1, Ll0/r;->a:Lf1/i;

    .line 6
    .line 7
    iget-object v1, v1, Ll0/r;->b:Lg1/d;

    .line 8
    .line 9
    invoke-direct {v0, v2, v1}, Ll0/m;-><init>(Lf1/i;Lg1/d;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method
