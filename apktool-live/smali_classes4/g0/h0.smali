.class public final synthetic Lg0/h0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:Lg0/p0;

.field public final synthetic k:Lg0/p;

.field public final synthetic l:Lg0/l;


# direct methods
.method public synthetic constructor <init>(Lg0/p0;Lg0/p;Lg0/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg0/h0;->j:Lg0/p0;

    .line 5
    .line 6
    iput-object p2, p0, Lg0/h0;->k:Lg0/p;

    .line 7
    .line 8
    iput-object p3, p0, Lg0/h0;->l:Lg0/l;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lg0/h0;->k:Lg0/p;

    .line 2
    .line 3
    iget-object v1, p0, Lg0/h0;->l:Lg0/l;

    .line 4
    .line 5
    iget-object v2, p0, Lg0/h0;->j:Lg0/p0;

    .line 6
    .line 7
    invoke-static {v2, v0, v1}, Lg0/p0;->I(Lg0/p0;Lg0/p;Lg0/l;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
