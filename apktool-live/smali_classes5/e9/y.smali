.class public final Le9/y;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Iterable;
.implements Lt9/a;


# instance fields
.field public final synthetic j:[D


# direct methods
.method public constructor <init>([D)V
    .locals 0

    .line 1
    iput-object p1, p0, Le9/y;->j:[D

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 2

    .line 1
    const-string v0, "array"

    .line 2
    .line 3
    iget-object v1, p0, Le9/y;->j:[D

    .line 4
    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lkotlin/jvm/internal/b;

    .line 9
    .line 10
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/b;-><init>([D)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method
