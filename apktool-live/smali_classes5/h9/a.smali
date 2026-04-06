.class public final Lh9/a;
.super Ljava/lang/Thread;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic j:Lkotlin/jvm/internal/t;


# direct methods
.method public constructor <init>(Ls9/a;)V
    .locals 0

    .line 1
    check-cast p1, Lkotlin/jvm/internal/t;

    .line 2
    .line 3
    iput-object p1, p0, Lh9/a;->j:Lkotlin/jvm/internal/t;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lh9/a;->j:Lkotlin/jvm/internal/t;

    .line 2
    .line 3
    invoke-interface {v0}, Ls9/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method
