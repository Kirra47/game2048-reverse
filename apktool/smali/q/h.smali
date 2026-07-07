.class public Lq/h;
.super Lq/d;
.source ""

# interfaces
.implements Lq/g;


# instance fields
.field public l0:[Lq/d;

.field public m0:I


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lq/d;-><init>()V

    const/4 v0, 0x4

    new-array v0, v0, [Lq/d;

    iput-object v0, p0, Lq/h;->l0:[Lq/d;

    const/4 v0, 0x0

    iput v0, p0, Lq/h;->m0:I

    return-void
.end method


# virtual methods
.method public P(Ljava/util/ArrayList;ILr/o;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lr/o;",
            ">;I",
            "Lr/o;",
            ")V"
        }
    .end annotation

    const/4 v0, 0x0

    const/4 v1, 0x0

    :goto_0
    iget v2, p0, Lq/h;->m0:I

    if-ge v1, v2, :cond_0

    iget-object v2, p0, Lq/h;->l0:[Lq/d;

    aget-object v2, v2, v1

    invoke-virtual {p3, v2}, Lr/o;->a(Lq/d;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    :goto_1
    iget v1, p0, Lq/h;->m0:I

    if-ge v0, v1, :cond_1

    iget-object v1, p0, Lq/h;->l0:[Lq/d;

    aget-object v1, v1, v0

    invoke-static {v1, p2, p1, p3}, Lr/i;->a(Lq/d;ILjava/util/ArrayList;Lr/o;)Lr/o;

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_1
    return-void
.end method

.method public a(Lq/e;)V
    .locals 0

    return-void
.end method
