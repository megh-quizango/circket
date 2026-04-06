.class public final Lha/m1;
.super Lk9/c;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public j:Lha/n1;

.field public k:Lha/k;

.field public l:Lha/p1;

.field public m:Lea/i1;

.field public n:Ljava/lang/Object;

.field public synthetic o:Ljava/lang/Object;

.field public final synthetic p:Lha/n1;

.field public q:I


# direct methods
.method public constructor <init>(Lha/n1;Li9/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lha/m1;->p:Lha/n1;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lk9/c;-><init>(Li9/e;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, Lha/m1;->o:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lha/m1;->q:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lha/m1;->q:I

    .line 9
    .line 10
    iget-object p1, p0, Lha/m1;->p:Lha/n1;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lha/n1;->collect(Lha/k;Li9/e;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    sget-object p1, Lj9/a;->j:Lj9/a;

    .line 17
    .line 18
    return-object p1
.end method
