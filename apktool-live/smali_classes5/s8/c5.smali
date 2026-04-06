.class public final Ls8/c5;
.super Lg8/l;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final j:Ls8/c5;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ls8/c5;

    .line 2
    .line 3
    invoke-direct {v0}, Lg8/l;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ls8/c5;->j:Ls8/c5;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 1

    .line 1
    sget-object v0, Ll8/d;->k:Ll8/d;

    .line 2
    .line 3
    invoke-interface {p1, v0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
