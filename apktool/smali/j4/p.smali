.class public final Lj4/p;
.super Ln3/b;
.source ""

# interfaces
.implements Ljava/util/RandomAccess;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lj4/p$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ln3/b<",
        "Lj4/h;",
        ">;",
        "Ljava/util/RandomAccess;"
    }
.end annotation


# static fields
.field public static final h:Lj4/p$a;


# instance fields
.field public final f:[Lj4/h;

.field public final g:[I


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lj4/p$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lj4/p$a;-><init>(Lv2/e;)V

    sput-object v0, Lj4/p;->h:Lj4/p$a;

    return-void
.end method

.method public constructor <init>([Lj4/h;[ILv2/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ln3/b;-><init>()V

    iput-object p1, p0, Lj4/p;->f:[Lj4/h;

    iput-object p2, p0, Lj4/p;->g:[I

    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    iget-object v0, p0, Lj4/p;->f:[Lj4/h;

    array-length v0, v0

    return v0
.end method

.method public final bridge contains(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, Lj4/h;

    if-eqz v0, :cond_0

    check-cast p1, Lj4/h;

    .line 1
    invoke-super {p0, p1}, Ln3/a;->contains(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public get(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lj4/p;->f:[Lj4/h;

    aget-object p1, v0, p1

    return-object p1
.end method

.method public final bridge indexOf(Ljava/lang/Object;)I
    .locals 1

    instance-of v0, p1, Lj4/h;

    if-eqz v0, :cond_0

    check-cast p1, Lj4/h;

    .line 1
    invoke-super {p0, p1}, Ln3/b;->indexOf(Ljava/lang/Object;)I

    move-result p1

    return p1

    :cond_0
    const/4 p1, -0x1

    return p1
.end method

.method public final bridge lastIndexOf(Ljava/lang/Object;)I
    .locals 1

    instance-of v0, p1, Lj4/h;

    if-eqz v0, :cond_0

    check-cast p1, Lj4/h;

    .line 1
    invoke-super {p0, p1}, Ln3/b;->lastIndexOf(Ljava/lang/Object;)I

    move-result p1

    return p1

    :cond_0
    const/4 p1, -0x1

    return p1
.end method
