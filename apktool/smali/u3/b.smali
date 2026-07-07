.class public final Lu3/b;
.super Ln3/m;
.source ""


# instance fields
.field public final f:I

.field public g:Z

.field public h:I

.field public final i:I


# direct methods
.method public constructor <init>(III)V
    .locals 2

    invoke-direct {p0}, Ln3/m;-><init>()V

    iput p3, p0, Lu3/b;->i:I

    iput p2, p0, Lu3/b;->f:I

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-lez p3, :cond_0

    if-gt p1, p2, :cond_1

    goto :goto_0

    :cond_0
    if-lt p1, p2, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    iput-boolean v0, p0, Lu3/b;->g:Z

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    move p1, p2

    :goto_1
    iput p1, p0, Lu3/b;->h:I

    return-void
.end method


# virtual methods
.method public a()I
    .locals 2

    iget v0, p0, Lu3/b;->h:I

    iget v1, p0, Lu3/b;->f:I

    if-ne v0, v1, :cond_1

    iget-boolean v1, p0, Lu3/b;->g:Z

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    iput-boolean v1, p0, Lu3/b;->g:Z

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :cond_1
    iget v1, p0, Lu3/b;->i:I

    add-int/2addr v1, v0

    iput v1, p0, Lu3/b;->h:I

    :goto_0
    return v0
.end method

.method public hasNext()Z
    .locals 1

    iget-boolean v0, p0, Lu3/b;->g:Z

    return v0
.end method
