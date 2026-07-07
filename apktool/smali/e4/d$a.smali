.class public final Le4/d$a;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le4/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Le4/c;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lj4/g;

.field public c:[Le4/c;

.field public d:I

.field public e:I

.field public f:I

.field public final g:I

.field public h:I


# direct methods
.method public constructor <init>(Lj4/y;III)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    move p3, p2

    .line 1
    :cond_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p2, p0, Le4/d$a;->g:I

    iput p3, p0, Le4/d$a;->h:I

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, Le4/d$a;->a:Ljava/util/List;

    .line 2
    new-instance p2, Lj4/s;

    invoke-direct {p2, p1}, Lj4/s;-><init>(Lj4/y;)V

    .line 3
    iput-object p2, p0, Le4/d$a;->b:Lj4/g;

    const/16 p1, 0x8

    new-array p1, p1, [Le4/c;

    iput-object p1, p0, Le4/d$a;->c:[Le4/c;

    const/4 p1, 0x7

    iput p1, p0, Le4/d$a;->d:I

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    iget-object v0, p0, Le4/d$a;->c:[Le4/c;

    .line 1
    array-length v1, v0

    const/4 v2, 0x0

    const/4 v3, 0x0

    .line 2
    invoke-static {v0, v2, v1, v3}, Ljava/util/Arrays;->fill([Ljava/lang/Object;IILjava/lang/Object;)V

    .line 3
    iget-object v0, p0, Le4/d$a;->c:[Le4/c;

    array-length v0, v0

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Le4/d$a;->d:I

    iput v2, p0, Le4/d$a;->e:I

    iput v2, p0, Le4/d$a;->f:I

    return-void
.end method

.method public final b(I)I
    .locals 1

    iget v0, p0, Le4/d$a;->d:I

    add-int/lit8 v0, v0, 0x1

    add-int/2addr v0, p1

    return v0
.end method

.method public final c(I)I
    .locals 4

    const/4 v0, 0x0

    if-lez p1, :cond_1

    iget-object v1, p0, Le4/d$a;->c:[Le4/c;

    array-length v1, v1

    add-int/lit8 v1, v1, -0x1

    :goto_0
    iget v2, p0, Le4/d$a;->d:I

    if-lt v1, v2, :cond_0

    if-lez p1, :cond_0

    iget-object v2, p0, Le4/d$a;->c:[Le4/c;

    aget-object v2, v2, v1

    invoke-static {v2}, Ls/d;->x(Ljava/lang/Object;)V

    iget v2, v2, Le4/c;->a:I

    sub-int/2addr p1, v2

    iget v3, p0, Le4/d$a;->f:I

    sub-int/2addr v3, v2

    iput v3, p0, Le4/d$a;->f:I

    iget v2, p0, Le4/d$a;->e:I

    add-int/lit8 v2, v2, -0x1

    iput v2, p0, Le4/d$a;->e:I

    add-int/lit8 v0, v0, 0x1

    add-int/lit8 v1, v1, -0x1

    goto :goto_0

    :cond_0
    iget-object p1, p0, Le4/d$a;->c:[Le4/c;

    add-int/lit8 v1, v2, 0x1

    add-int/lit8 v2, v2, 0x1

    add-int/2addr v2, v0

    iget v3, p0, Le4/d$a;->e:I

    invoke-static {p1, v1, p1, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget p1, p0, Le4/d$a;->d:I

    add-int/2addr p1, v0

    iput p1, p0, Le4/d$a;->d:I

    :cond_1
    return v0
.end method

.method public final d(I)Lj4/h;
    .locals 3

    if-ltz p1, :cond_0

    .line 1
    sget-object v0, Le4/d;->c:Le4/d;

    .line 2
    sget-object v0, Le4/d;->a:[Le4/c;

    .line 3
    array-length v0, v0

    add-int/lit8 v0, v0, -0x1

    if-gt p1, v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    .line 4
    sget-object v0, Le4/d;->c:Le4/d;

    .line 5
    sget-object v0, Le4/d;->a:[Le4/c;

    .line 6
    aget-object p1, v0, p1

    goto :goto_1

    :cond_1
    sget-object v0, Le4/d;->c:Le4/d;

    .line 7
    sget-object v0, Le4/d;->a:[Le4/c;

    .line 8
    array-length v0, v0

    sub-int v0, p1, v0

    invoke-virtual {p0, v0}, Le4/d$a;->b(I)I

    move-result v0

    if-ltz v0, :cond_2

    iget-object v1, p0, Le4/d$a;->c:[Le4/c;

    array-length v2, v1

    if-ge v0, v2, :cond_2

    aget-object p1, v1, v0

    invoke-static {p1}, Ls/d;->x(Ljava/lang/Object;)V

    :goto_1
    iget-object p1, p1, Le4/c;->b:Lj4/h;

    return-object p1

    :cond_2
    new-instance v0, Ljava/io/IOException;

    const-string v1, "Header index too large "

    invoke-static {v1}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    add-int/lit8 p1, p1, 0x1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final e(ILe4/c;)V
    .locals 6

    iget-object v0, p0, Le4/d$a;->a:Ljava/util/List;

    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget v0, p2, Le4/c;->a:I

    const/4 v1, -0x1

    if-eq p1, v1, :cond_0

    iget-object v2, p0, Le4/d$a;->c:[Le4/c;

    .line 1
    iget v3, p0, Le4/d$a;->d:I

    add-int/lit8 v3, v3, 0x1

    add-int/2addr v3, p1

    .line 2
    aget-object v2, v2, v3

    invoke-static {v2}, Ls/d;->x(Ljava/lang/Object;)V

    iget v2, v2, Le4/c;->a:I

    sub-int/2addr v0, v2

    :cond_0
    iget v2, p0, Le4/d$a;->h:I

    if-le v0, v2, :cond_1

    invoke-virtual {p0}, Le4/d$a;->a()V

    return-void

    :cond_1
    iget v3, p0, Le4/d$a;->f:I

    add-int/2addr v3, v0

    sub-int/2addr v3, v2

    invoke-virtual {p0, v3}, Le4/d$a;->c(I)I

    move-result v2

    if-ne p1, v1, :cond_3

    iget p1, p0, Le4/d$a;->e:I

    add-int/lit8 p1, p1, 0x1

    iget-object v2, p0, Le4/d$a;->c:[Le4/c;

    array-length v3, v2

    if-le p1, v3, :cond_2

    array-length p1, v2

    mul-int/lit8 p1, p1, 0x2

    new-array p1, p1, [Le4/c;

    const/4 v3, 0x0

    array-length v4, v2

    array-length v5, v2

    invoke-static {v2, v3, p1, v4, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v2, p0, Le4/d$a;->c:[Le4/c;

    array-length v2, v2

    add-int/2addr v2, v1

    iput v2, p0, Le4/d$a;->d:I

    iput-object p1, p0, Le4/d$a;->c:[Le4/c;

    :cond_2
    iget p1, p0, Le4/d$a;->d:I

    add-int/lit8 v1, p1, -0x1

    iput v1, p0, Le4/d$a;->d:I

    iget-object v1, p0, Le4/d$a;->c:[Le4/c;

    aput-object p2, v1, p1

    iget p1, p0, Le4/d$a;->e:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Le4/d$a;->e:I

    goto :goto_0

    .line 3
    :cond_3
    iget v1, p0, Le4/d$a;->d:I

    add-int/lit8 v1, v1, 0x1

    add-int/2addr v1, p1

    add-int/2addr v1, v2

    add-int/2addr v1, p1

    .line 4
    iget-object p1, p0, Le4/d$a;->c:[Le4/c;

    aput-object p2, p1, v1

    :goto_0
    iget p1, p0, Le4/d$a;->f:I

    add-int/2addr p1, v0

    iput p1, p0, Le4/d$a;->f:I

    return-void
.end method

.method public final f()Lj4/h;
    .locals 11

    .line 1
    iget-object v0, p0, Le4/d$a;->b:Lj4/g;

    invoke-interface {v0}, Lj4/g;->x()B

    move-result v0

    sget-object v1, Ly3/c;->a:[B

    and-int/lit16 v0, v0, 0xff

    and-int/lit16 v1, v0, 0x80

    const/16 v2, 0x80

    const/4 v3, 0x0

    if-ne v1, v2, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    const/16 v2, 0x7f

    .line 2
    invoke-virtual {p0, v0, v2}, Le4/d$a;->g(II)I

    move-result v0

    int-to-long v4, v0

    if-eqz v1, :cond_6

    new-instance v0, Lj4/e;

    invoke-direct {v0}, Lj4/e;-><init>()V

    sget-object v1, Le4/q;->d:Le4/q;

    iget-object v1, p0, Le4/d$a;->b:Lj4/g;

    const-string v2, "source"

    .line 3
    invoke-static {v1, v2}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, Le4/q;->c:Le4/q$a;

    const-wide/16 v6, 0x0

    move-wide v7, v6

    const/4 v6, 0x0

    :goto_1
    cmp-long v9, v7, v4

    if-gez v9, :cond_3

    invoke-interface {v1}, Lj4/g;->x()B

    move-result v9

    sget-object v10, Ly3/c;->a:[B

    and-int/lit16 v9, v9, 0xff

    shl-int/lit8 v3, v3, 0x8

    or-int/2addr v3, v9

    add-int/lit8 v6, v6, 0x8

    :goto_2
    const/16 v9, 0x8

    if-lt v6, v9, :cond_2

    add-int/lit8 v9, v6, -0x8

    ushr-int v10, v3, v9

    and-int/lit16 v10, v10, 0xff

    .line 4
    iget-object v2, v2, Le4/q$a;->a:[Le4/q$a;

    .line 5
    invoke-static {v2}, Ls/d;->x(Ljava/lang/Object;)V

    aget-object v2, v2, v10

    invoke-static {v2}, Ls/d;->x(Ljava/lang/Object;)V

    .line 6
    iget-object v10, v2, Le4/q$a;->a:[Le4/q$a;

    if-nez v10, :cond_1

    .line 7
    iget v9, v2, Le4/q$a;->b:I

    .line 8
    invoke-virtual {v0, v9}, Lj4/e;->M(I)Lj4/e;

    .line 9
    iget v2, v2, Le4/q$a;->c:I

    sub-int/2addr v6, v2

    .line 10
    sget-object v2, Le4/q;->c:Le4/q$a;

    goto :goto_2

    :cond_1
    move v6, v9

    goto :goto_2

    :cond_2
    const-wide/16 v9, 0x1

    add-long/2addr v7, v9

    goto :goto_1

    :cond_3
    :goto_3
    if-lez v6, :cond_5

    rsub-int/lit8 v1, v6, 0x8

    shl-int v1, v3, v1

    and-int/lit16 v1, v1, 0xff

    .line 11
    iget-object v2, v2, Le4/q$a;->a:[Le4/q$a;

    .line 12
    invoke-static {v2}, Ls/d;->x(Ljava/lang/Object;)V

    aget-object v1, v2, v1

    invoke-static {v1}, Ls/d;->x(Ljava/lang/Object;)V

    .line 13
    iget-object v2, v1, Le4/q$a;->a:[Le4/q$a;

    if-nez v2, :cond_5

    .line 14
    iget v2, v1, Le4/q$a;->c:I

    if-le v2, v6, :cond_4

    goto :goto_4

    .line 15
    :cond_4
    iget v2, v1, Le4/q$a;->b:I

    .line 16
    invoke-virtual {v0, v2}, Lj4/e;->M(I)Lj4/e;

    .line 17
    iget v1, v1, Le4/q$a;->c:I

    sub-int/2addr v6, v1

    .line 18
    sget-object v2, Le4/q;->c:Le4/q$a;

    goto :goto_3

    .line 19
    :cond_5
    :goto_4
    invoke-virtual {v0}, Lj4/e;->B()Lj4/h;

    move-result-object v0

    goto :goto_5

    :cond_6
    iget-object v0, p0, Le4/d$a;->b:Lj4/g;

    invoke-interface {v0, v4, v5}, Lj4/g;->f(J)Lj4/h;

    move-result-object v0

    :goto_5
    return-object v0
.end method

.method public final g(II)I
    .locals 2

    and-int/2addr p1, p2

    if-ge p1, p2, :cond_0

    return p1

    :cond_0
    const/4 p1, 0x0

    .line 1
    :goto_0
    iget-object v0, p0, Le4/d$a;->b:Lj4/g;

    invoke-interface {v0}, Lj4/g;->x()B

    move-result v0

    sget-object v1, Ly3/c;->a:[B

    and-int/lit16 v0, v0, 0xff

    and-int/lit16 v1, v0, 0x80

    if-eqz v1, :cond_1

    and-int/lit8 v0, v0, 0x7f

    shl-int/2addr v0, p1

    add-int/2addr p2, v0

    add-int/lit8 p1, p1, 0x7

    goto :goto_0

    :cond_1
    shl-int p1, v0, p1

    add-int/2addr p2, p1

    return p2
.end method
