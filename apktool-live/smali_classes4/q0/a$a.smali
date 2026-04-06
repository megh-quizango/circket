.class public Lq0/a$a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lp0/e0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final j:Lp0/b0;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lp0/b0;

    .line 5
    .line 6
    const-wide/16 v1, 0x1f4

    .line 7
    .line 8
    invoke-direct {v0, v1, v2}, Lp0/b0;-><init>(J)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lq0/a$a;->j:Lp0/b0;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final b(Lp0/k0;)Lp0/d0;
    .locals 1

    .line 1
    new-instance p1, Lq0/a;

    .line 2
    .line 3
    iget-object v0, p0, Lq0/a$a;->j:Lp0/b0;

    .line 4
    .line 5
    invoke-direct {p1, v0}, Lq0/a;-><init>(Lp0/b0;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method
