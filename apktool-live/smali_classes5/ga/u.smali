.class public final Lga/u;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/c;


# instance fields
.field public final synthetic j:Lea/k;


# direct methods
.method public constructor <init>(Lea/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lga/u;->j:Lea/k;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    sget p1, Ld9/u;->j:I

    .line 4
    .line 5
    iget-object p1, p0, Lga/u;->j:Lea/k;

    .line 6
    .line 7
    sget-object v0, Ld9/r0;->a:Ld9/r0;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lea/k;->resumeWith(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method
