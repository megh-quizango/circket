.class public final Lfa/c;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:Lea/i;

.field public final synthetic k:Lfa/d;


# direct methods
.method public constructor <init>(Lea/i;Lfa/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lfa/c;->j:Lea/i;

    .line 2
    .line 3
    iput-object p2, p0, Lfa/c;->k:Lfa/d;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lfa/c;->j:Lea/i;

    .line 2
    .line 3
    iget-object v1, p0, Lfa/c;->k:Lfa/d;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lea/i;->m(Lea/y;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
