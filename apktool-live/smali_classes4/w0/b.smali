.class public final Lw0/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Li0/a;


# instance fields
.field public final a:Lm0/d;

.field public final b:Lm0/b;


# direct methods
.method public constructor <init>(Lm0/d;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lw0/b;-><init>(Lm0/d;Lm0/b;)V

    return-void
.end method

.method public constructor <init>(Lm0/d;Lm0/b;)V
    .locals 0
    .param p2    # Lm0/b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lw0/b;->a:Lm0/d;

    .line 4
    iput-object p2, p0, Lw0/b;->b:Lm0/b;

    return-void
.end method
