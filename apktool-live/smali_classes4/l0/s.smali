.class public final Ll0/s;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg1/c;


# instance fields
.field public final synthetic j:Ll0/t;


# direct methods
.method public constructor <init>(Ll0/t;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll0/s;->j:Ll0/t;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c()Ljava/lang/Object;
    .locals 8

    .line 1
    new-instance v0, Ll0/y;

    .line 2
    .line 3
    iget-object v1, p0, Ll0/s;->j:Ll0/t;

    .line 4
    .line 5
    move-object v2, v1

    .line 6
    iget-object v1, v2, Ll0/t;->a:Lo0/e;

    .line 7
    .line 8
    move-object v3, v2

    .line 9
    iget-object v2, v3, Ll0/t;->b:Lo0/e;

    .line 10
    .line 11
    move-object v4, v3

    .line 12
    iget-object v3, v4, Ll0/t;->c:Lo0/e;

    .line 13
    .line 14
    move-object v5, v4

    .line 15
    iget-object v4, v5, Ll0/t;->d:Lo0/e;

    .line 16
    .line 17
    move-object v6, v5

    .line 18
    iget-object v5, v6, Ll0/t;->e:Ll0/u;

    .line 19
    .line 20
    move-object v7, v6

    .line 21
    iget-object v6, v7, Ll0/t;->f:Ll0/u;

    .line 22
    .line 23
    iget-object v7, v7, Ll0/t;->g:Lg1/d;

    .line 24
    .line 25
    invoke-direct/range {v0 .. v7}, Ll0/y;-><init>(Lo0/e;Lo0/e;Lo0/e;Lo0/e;Ll0/u;Ll0/u;Lg1/d;)V

    .line 26
    .line 27
    .line 28
    return-object v0
.end method
