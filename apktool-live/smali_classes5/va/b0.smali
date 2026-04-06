.class public final Lva/b0;
.super Lk9/c;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public j:Ld9/c;

.field public k:Lva/c0;

.field public l:Ljava/util/LinkedHashMap;

.field public m:Ljava/lang/String;

.field public synthetic n:Ljava/lang/Object;

.field public final synthetic o:Lva/c0;

.field public p:I


# direct methods
.method public constructor <init>(Lva/c0;Lk9/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lva/b0;->o:Lva/c0;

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
    iput-object p1, p0, Lva/b0;->n:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lva/b0;->p:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lva/b0;->p:I

    .line 9
    .line 10
    iget-object p1, p0, Lva/b0;->o:Lva/c0;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0, p0}, Lva/c0;->a(Lva/c0;Ld9/c;Lk9/a;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
