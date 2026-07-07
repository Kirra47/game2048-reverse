.class public final Lj4/e;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lj4/g;
.implements Lj4/f;
.implements Ljava/lang/Cloneable;
.implements Ljava/nio/channels/ByteChannel;


# instance fields
.field public f:Lj4/t;

.field public g:J


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public A(BJJ)J
    .locals 9

    const-wide/16 v0, 0x0

    cmp-long v2, v0, p2

    if-lez v2, :cond_0

    goto :goto_0

    :cond_0
    cmp-long v2, p4, p2

    if-ltz v2, :cond_1

    const/4 v2, 0x1

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v2, 0x0

    :goto_1
    if-eqz v2, :cond_c

    .line 1
    iget-wide v2, p0, Lj4/e;->g:J

    cmp-long v4, p4, v2

    if-lez v4, :cond_2

    move-wide p4, v2

    :cond_2
    cmp-long v4, p2, p4

    if-nez v4, :cond_3

    goto/16 :goto_8

    .line 2
    :cond_3
    iget-object v4, p0, Lj4/e;->f:Lj4/t;

    if-eqz v4, :cond_b

    sub-long v5, v2, p2

    cmp-long v7, v5, p2

    if-gez v7, :cond_7

    :goto_2
    cmp-long v0, v2, p2

    if-lez v0, :cond_4

    iget-object v4, v4, Lj4/t;->g:Lj4/t;

    invoke-static {v4}, Ls/d;->x(Ljava/lang/Object;)V

    iget v0, v4, Lj4/t;->c:I

    iget v1, v4, Lj4/t;->b:I

    sub-int/2addr v0, v1

    int-to-long v0, v0

    sub-long/2addr v2, v0

    goto :goto_2

    :cond_4
    :goto_3
    cmp-long v0, v2, p4

    if-gez v0, :cond_b

    iget-object v0, v4, Lj4/t;->a:[B

    iget v1, v4, Lj4/t;->c:I

    int-to-long v5, v1

    iget v1, v4, Lj4/t;->b:I

    int-to-long v7, v1

    add-long/2addr v7, p4

    sub-long/2addr v7, v2

    invoke-static {v5, v6, v7, v8}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v5

    long-to-int v1, v5

    iget v5, v4, Lj4/t;->b:I

    int-to-long v5, v5

    add-long/2addr v5, p2

    sub-long/2addr v5, v2

    long-to-int p2, v5

    :goto_4
    if-ge p2, v1, :cond_6

    aget-byte p3, v0, p2

    if-ne p3, p1, :cond_5

    iget p1, v4, Lj4/t;->b:I

    sub-int/2addr p2, p1

    int-to-long p1, p2

    add-long/2addr p1, v2

    goto :goto_9

    :cond_5
    add-int/lit8 p2, p2, 0x1

    goto :goto_4

    :cond_6
    iget p2, v4, Lj4/t;->c:I

    iget p3, v4, Lj4/t;->b:I

    sub-int/2addr p2, p3

    int-to-long p2, p2

    add-long/2addr v2, p2

    iget-object v4, v4, Lj4/t;->f:Lj4/t;

    invoke-static {v4}, Ls/d;->x(Ljava/lang/Object;)V

    move-wide p2, v2

    goto :goto_3

    :cond_7
    :goto_5
    iget v2, v4, Lj4/t;->c:I

    iget v3, v4, Lj4/t;->b:I

    sub-int/2addr v2, v3

    int-to-long v2, v2

    add-long/2addr v2, v0

    cmp-long v5, v2, p2

    if-lez v5, :cond_a

    :goto_6
    cmp-long v2, v0, p4

    if-gez v2, :cond_b

    iget-object v2, v4, Lj4/t;->a:[B

    iget v3, v4, Lj4/t;->c:I

    int-to-long v5, v3

    iget v3, v4, Lj4/t;->b:I

    int-to-long v7, v3

    add-long/2addr v7, p4

    sub-long/2addr v7, v0

    invoke-static {v5, v6, v7, v8}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v5

    long-to-int v3, v5

    iget v5, v4, Lj4/t;->b:I

    int-to-long v5, v5

    add-long/2addr v5, p2

    sub-long/2addr v5, v0

    long-to-int p2, v5

    :goto_7
    if-ge p2, v3, :cond_9

    aget-byte p3, v2, p2

    if-ne p3, p1, :cond_8

    iget p1, v4, Lj4/t;->b:I

    sub-int/2addr p2, p1

    int-to-long p1, p2

    add-long/2addr p1, v0

    goto :goto_9

    :cond_8
    add-int/lit8 p2, p2, 0x1

    goto :goto_7

    :cond_9
    iget p2, v4, Lj4/t;->c:I

    iget p3, v4, Lj4/t;->b:I

    sub-int/2addr p2, p3

    int-to-long p2, p2

    add-long/2addr v0, p2

    iget-object v4, v4, Lj4/t;->f:Lj4/t;

    invoke-static {v4}, Ls/d;->x(Ljava/lang/Object;)V

    move-wide p2, v0

    goto :goto_6

    :cond_a
    iget-object v4, v4, Lj4/t;->f:Lj4/t;

    invoke-static {v4}, Ls/d;->x(Ljava/lang/Object;)V

    move-wide v0, v2

    goto :goto_5

    :cond_b
    :goto_8
    const-wide/16 p1, -0x1

    :goto_9
    return-wide p1

    :cond_c
    const-string p1, "size="

    invoke-static {p1}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    .line 3
    iget-wide v0, p0, Lj4/e;->g:J

    .line 4
    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, " fromIndex="

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p2, " toIndex="

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p4, p5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public B()Lj4/h;
    .locals 2

    .line 1
    iget-wide v0, p0, Lj4/e;->g:J

    .line 2
    invoke-virtual {p0, v0, v1}, Lj4/e;->f(J)Lj4/h;

    move-result-object v0

    return-object v0
.end method

.method public C()S
    .locals 2

    invoke-virtual {p0}, Lj4/e;->i()S

    move-result v0

    const v1, 0xffff

    and-int/2addr v0, v1

    const v1, 0xff00

    and-int/2addr v1, v0

    ushr-int/lit8 v1, v1, 0x8

    and-int/lit16 v0, v0, 0xff

    shl-int/lit8 v0, v0, 0x8

    or-int/2addr v0, v1

    int-to-short v0, v0

    return v0
.end method

.method public D(JLjava/nio/charset/Charset;)Ljava/lang/String;
    .locals 7

    const-string v0, "charset"

    invoke-static {p3, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-ltz v2, :cond_0

    const v0, 0x7fffffff

    int-to-long v0, v0

    cmp-long v3, p1, v0

    if-gtz v3, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_5

    iget-wide v0, p0, Lj4/e;->g:J

    cmp-long v3, v0, p1

    if-ltz v3, :cond_4

    if-nez v2, :cond_1

    const-string p1, ""

    return-object p1

    :cond_1
    iget-object v0, p0, Lj4/e;->f:Lj4/t;

    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    iget v1, v0, Lj4/t;->b:I

    int-to-long v2, v1

    add-long/2addr v2, p1

    iget v4, v0, Lj4/t;->c:I

    int-to-long v4, v4

    cmp-long v6, v2, v4

    if-lez v6, :cond_2

    invoke-virtual {p0, p1, p2}, Lj4/e;->t(J)[B

    move-result-object p1

    new-instance p2, Ljava/lang/String;

    invoke-direct {p2, p1, p3}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    return-object p2

    :cond_2
    iget-object v2, v0, Lj4/t;->a:[B

    long-to-int v3, p1

    new-instance v4, Ljava/lang/String;

    invoke-direct {v4, v2, v1, v3, p3}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    iget p3, v0, Lj4/t;->b:I

    add-int/2addr p3, v3

    iput p3, v0, Lj4/t;->b:I

    iget-wide v1, p0, Lj4/e;->g:J

    sub-long/2addr v1, p1

    iput-wide v1, p0, Lj4/e;->g:J

    iget p1, v0, Lj4/t;->c:I

    if-ne p3, p1, :cond_3

    invoke-virtual {v0}, Lj4/t;->a()Lj4/t;

    move-result-object p1

    iput-object p1, p0, Lj4/e;->f:Lj4/t;

    invoke-static {v0}, Lj4/u;->b(Lj4/t;)V

    :cond_3
    return-object v4

    :cond_4
    new-instance p1, Ljava/io/EOFException;

    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    throw p1

    :cond_5
    const-string p3, "byteCount: "

    invoke-static {p3, p1, p2}, Landroidx/activity/result/a;->g(Ljava/lang/String;J)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public E()Ljava/lang/String;
    .locals 3

    iget-wide v0, p0, Lj4/e;->g:J

    sget-object v2, Lw3/a;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p0, v0, v1, v2}, Lj4/e;->D(JLjava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public F(J)Ljava/lang/String;
    .locals 1

    sget-object v0, Lw3/a;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p0, p1, p2, v0}, Lj4/e;->D(JLjava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final G(I)Lj4/h;
    .locals 8

    if-nez p1, :cond_0

    sget-object p1, Lj4/h;->i:Lj4/h;

    goto :goto_2

    .line 1
    :cond_0
    iget-wide v0, p0, Lj4/e;->g:J

    const-wide/16 v2, 0x0

    int-to-long v4, p1

    .line 2
    invoke-static/range {v0 .. v5}, Lv2/e;->n(JJJ)V

    iget-object v0, p0, Lj4/e;->f:Lj4/t;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_0
    if-ge v2, p1, :cond_2

    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    iget v4, v0, Lj4/t;->c:I

    iget v5, v0, Lj4/t;->b:I

    if-eq v4, v5, :cond_1

    sub-int/2addr v4, v5

    add-int/2addr v2, v4

    add-int/lit8 v3, v3, 0x1

    iget-object v0, v0, Lj4/t;->f:Lj4/t;

    goto :goto_0

    :cond_1
    new-instance p1, Ljava/lang/AssertionError;

    const-string v0, "s.limit == s.pos"

    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw p1

    :cond_2
    new-array v0, v3, [[B

    mul-int/lit8 v2, v3, 0x2

    new-array v2, v2, [I

    iget-object v4, p0, Lj4/e;->f:Lj4/t;

    move-object v5, v4

    const/4 v4, 0x0

    :goto_1
    if-ge v1, p1, :cond_3

    invoke-static {v5}, Ls/d;->x(Ljava/lang/Object;)V

    iget-object v6, v5, Lj4/t;->a:[B

    aput-object v6, v0, v4

    iget v6, v5, Lj4/t;->c:I

    iget v7, v5, Lj4/t;->b:I

    sub-int/2addr v6, v7

    add-int/2addr v1, v6

    invoke-static {v1, p1}, Ljava/lang/Math;->min(II)I

    move-result v6

    aput v6, v2, v4

    add-int v6, v4, v3

    iget v7, v5, Lj4/t;->b:I

    aput v7, v2, v6

    const/4 v6, 0x1

    iput-boolean v6, v5, Lj4/t;->d:Z

    add-int/2addr v4, v6

    iget-object v5, v5, Lj4/t;->f:Lj4/t;

    goto :goto_1

    :cond_3
    new-instance p1, Lj4/v;

    invoke-direct {p1, v0, v2}, Lj4/v;-><init>([[B[I)V

    :goto_2
    return-object p1
.end method

.method public final H(I)Lj4/t;
    .locals 3

    const/16 v0, 0x2000

    const/4 v1, 0x1

    if-lt p1, v1, :cond_0

    if-gt p1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_4

    iget-object v1, p0, Lj4/e;->f:Lj4/t;

    if-nez v1, :cond_1

    invoke-static {}, Lj4/u;->c()Lj4/t;

    move-result-object p1

    iput-object p1, p0, Lj4/e;->f:Lj4/t;

    iput-object p1, p1, Lj4/t;->g:Lj4/t;

    iput-object p1, p1, Lj4/t;->f:Lj4/t;

    goto :goto_2

    :cond_1
    invoke-static {v1}, Ls/d;->x(Ljava/lang/Object;)V

    iget-object v1, v1, Lj4/t;->g:Lj4/t;

    invoke-static {v1}, Ls/d;->x(Ljava/lang/Object;)V

    iget v2, v1, Lj4/t;->c:I

    add-int/2addr v2, p1

    if-gt v2, v0, :cond_3

    iget-boolean p1, v1, Lj4/t;->e:Z

    if-nez p1, :cond_2

    goto :goto_1

    :cond_2
    move-object p1, v1

    goto :goto_2

    :cond_3
    :goto_1
    invoke-static {}, Lj4/u;->c()Lj4/t;

    move-result-object p1

    invoke-virtual {v1, p1}, Lj4/t;->b(Lj4/t;)Lj4/t;

    :goto_2
    return-object p1

    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "unexpected capacity"

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public I(Lj4/h;)Lj4/e;
    .locals 2

    const-string v0, "byteString"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Lj4/h;->c()I

    move-result v0

    const/4 v1, 0x0

    .line 2
    invoke-virtual {p1, p0, v1, v0}, Lj4/h;->k(Lj4/e;II)V

    return-object p0
.end method

.method public J([B)Lj4/e;
    .locals 2

    const-string v0, "source"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lj4/e;->K([BII)Lj4/e;

    return-object p0
.end method

.method public K([BII)Lj4/e;
    .locals 9

    const-string v0, "source"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v0, p1

    int-to-long v1, v0

    int-to-long v3, p2

    int-to-long v7, p3

    move-wide v5, v7

    invoke-static/range {v1 .. v6}, Lv2/e;->n(JJJ)V

    add-int/2addr p3, p2

    :goto_0
    if-ge p2, p3, :cond_0

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lj4/e;->H(I)Lj4/t;

    move-result-object v0

    sub-int v1, p3, p2

    iget v2, v0, Lj4/t;->c:I

    rsub-int v2, v2, 0x2000

    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    move-result v1

    iget-object v2, v0, Lj4/t;->a:[B

    iget v3, v0, Lj4/t;->c:I

    add-int v4, p2, v1

    invoke-static {p1, v2, v3, p2, v4}, Ln3/d;->i0([B[BIII)[B

    iget p2, v0, Lj4/t;->c:I

    add-int/2addr p2, v1

    iput p2, v0, Lj4/t;->c:I

    move p2, v4

    goto :goto_0

    .line 1
    :cond_0
    iget-wide p1, p0, Lj4/e;->g:J

    add-long/2addr p1, v7

    .line 2
    iput-wide p1, p0, Lj4/e;->g:J

    return-object p0
.end method

.method public L(Lj4/y;)J
    .locals 7

    const-string v0, "source"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-wide/16 v0, 0x0

    :goto_0
    const/16 v2, 0x2000

    int-to-long v2, v2

    invoke-interface {p1, p0, v2, v3}, Lj4/y;->g(Lj4/e;J)J

    move-result-wide v2

    const-wide/16 v4, -0x1

    cmp-long v6, v2, v4

    if-nez v6, :cond_0

    return-wide v0

    :cond_0
    add-long/2addr v0, v2

    goto :goto_0
.end method

.method public M(I)Lj4/e;
    .locals 4

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lj4/e;->H(I)Lj4/t;

    move-result-object v0

    iget-object v1, v0, Lj4/t;->a:[B

    iget v2, v0, Lj4/t;->c:I

    add-int/lit8 v3, v2, 0x1

    iput v3, v0, Lj4/t;->c:I

    int-to-byte p1, p1

    aput-byte p1, v1, v2

    .line 1
    iget-wide v0, p0, Lj4/e;->g:J

    const-wide/16 v2, 0x1

    add-long/2addr v0, v2

    .line 2
    iput-wide v0, p0, Lj4/e;->g:J

    return-object p0
.end method

.method public N(J)Lj4/e;
    .locals 12

    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-nez v2, :cond_0

    const/16 p1, 0x30

    invoke-virtual {p0, p1}, Lj4/e;->M(I)Lj4/e;

    goto :goto_1

    :cond_0
    const/4 v0, 0x1

    ushr-long v1, p1, v0

    or-long/2addr v1, p1

    const/4 v3, 0x2

    ushr-long v4, v1, v3

    or-long/2addr v1, v4

    const/4 v4, 0x4

    ushr-long v5, v1, v4

    or-long/2addr v1, v5

    const/16 v5, 0x8

    ushr-long v6, v1, v5

    or-long/2addr v1, v6

    const/16 v6, 0x10

    ushr-long v7, v1, v6

    or-long/2addr v1, v7

    const/16 v7, 0x20

    ushr-long v8, v1, v7

    or-long/2addr v1, v8

    ushr-long v8, v1, v0

    const-wide v10, 0x5555555555555555L    # 1.1945305291614955E103

    and-long/2addr v8, v10

    sub-long/2addr v1, v8

    ushr-long v8, v1, v3

    const-wide v10, 0x3333333333333333L    # 4.667261458395856E-62

    and-long/2addr v8, v10

    and-long/2addr v1, v10

    add-long/2addr v8, v1

    ushr-long v1, v8, v4

    add-long/2addr v1, v8

    const-wide v8, 0xf0f0f0f0f0f0f0fL    # 3.815736827118017E-236

    and-long/2addr v1, v8

    ushr-long v8, v1, v5

    add-long/2addr v1, v8

    ushr-long v5, v1, v6

    add-long/2addr v1, v5

    const-wide/16 v5, 0x3f

    and-long v8, v1, v5

    ushr-long/2addr v1, v7

    and-long/2addr v1, v5

    add-long/2addr v8, v1

    const/4 v1, 0x3

    int-to-long v1, v1

    add-long/2addr v8, v1

    int-to-long v1, v4

    div-long/2addr v8, v1

    long-to-int v1, v8

    invoke-virtual {p0, v1}, Lj4/e;->H(I)Lj4/t;

    move-result-object v2

    iget-object v3, v2, Lj4/t;->a:[B

    iget v5, v2, Lj4/t;->c:I

    add-int v6, v5, v1

    sub-int/2addr v6, v0

    :goto_0
    if-lt v6, v5, :cond_1

    .line 1
    sget-object v0, Lk4/a;->a:[B

    const-wide/16 v7, 0xf

    and-long/2addr v7, p1

    long-to-int v8, v7

    .line 2
    aget-byte v0, v0, v8

    aput-byte v0, v3, v6

    ushr-long/2addr p1, v4

    add-int/lit8 v6, v6, -0x1

    goto :goto_0

    :cond_1
    iget p1, v2, Lj4/t;->c:I

    add-int/2addr p1, v1

    iput p1, v2, Lj4/t;->c:I

    .line 3
    iget-wide p1, p0, Lj4/e;->g:J

    int-to-long v0, v1

    add-long/2addr p1, v0

    .line 4
    iput-wide p1, p0, Lj4/e;->g:J

    :goto_1
    return-object p0
.end method

.method public O(I)Lj4/e;
    .locals 5

    const/4 v0, 0x4

    invoke-virtual {p0, v0}, Lj4/e;->H(I)Lj4/t;

    move-result-object v0

    iget-object v1, v0, Lj4/t;->a:[B

    iget v2, v0, Lj4/t;->c:I

    add-int/lit8 v3, v2, 0x1

    ushr-int/lit8 v4, p1, 0x18

    and-int/lit16 v4, v4, 0xff

    int-to-byte v4, v4

    aput-byte v4, v1, v2

    add-int/lit8 v2, v3, 0x1

    ushr-int/lit8 v4, p1, 0x10

    and-int/lit16 v4, v4, 0xff

    int-to-byte v4, v4

    aput-byte v4, v1, v3

    add-int/lit8 v3, v2, 0x1

    ushr-int/lit8 v4, p1, 0x8

    and-int/lit16 v4, v4, 0xff

    int-to-byte v4, v4

    aput-byte v4, v1, v2

    add-int/lit8 v2, v3, 0x1

    and-int/lit16 p1, p1, 0xff

    int-to-byte p1, p1

    aput-byte p1, v1, v3

    iput v2, v0, Lj4/t;->c:I

    .line 1
    iget-wide v0, p0, Lj4/e;->g:J

    const-wide/16 v2, 0x4

    add-long/2addr v0, v2

    .line 2
    iput-wide v0, p0, Lj4/e;->g:J

    return-object p0
.end method

.method public P(I)Lj4/e;
    .locals 5

    const/4 v0, 0x2

    invoke-virtual {p0, v0}, Lj4/e;->H(I)Lj4/t;

    move-result-object v0

    iget-object v1, v0, Lj4/t;->a:[B

    iget v2, v0, Lj4/t;->c:I

    add-int/lit8 v3, v2, 0x1

    ushr-int/lit8 v4, p1, 0x8

    and-int/lit16 v4, v4, 0xff

    int-to-byte v4, v4

    aput-byte v4, v1, v2

    add-int/lit8 v2, v3, 0x1

    and-int/lit16 p1, p1, 0xff

    int-to-byte p1, p1

    aput-byte p1, v1, v3

    iput v2, v0, Lj4/t;->c:I

    .line 1
    iget-wide v0, p0, Lj4/e;->g:J

    const-wide/16 v2, 0x2

    add-long/2addr v0, v2

    .line 2
    iput-wide v0, p0, Lj4/e;->g:J

    return-object p0
.end method

.method public Q(Ljava/lang/String;)Lj4/e;
    .locals 2

    const-string v0, "string"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, Lj4/e;->R(Ljava/lang/String;II)Lj4/e;

    return-object p0
.end method

.method public R(Ljava/lang/String;II)Lj4/e;
    .locals 10

    const/4 v0, 0x1

    if-ltz p2, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_f

    if-lt p3, p2, :cond_1

    const/4 v1, 0x1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :goto_1
    if-eqz v1, :cond_e

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    if-gt p3, v1, :cond_2

    const/4 v1, 0x1

    goto :goto_2

    :cond_2
    const/4 v1, 0x0

    :goto_2
    if-eqz v1, :cond_d

    :goto_3
    if-ge p2, p3, :cond_c

    invoke-virtual {p1, p2}, Ljava/lang/String;->charAt(I)C

    move-result v1

    const/16 v2, 0x80

    if-ge v1, v2, :cond_5

    invoke-virtual {p0, v0}, Lj4/e;->H(I)Lj4/t;

    move-result-object v3

    iget-object v4, v3, Lj4/t;->a:[B

    iget v5, v3, Lj4/t;->c:I

    sub-int/2addr v5, p2

    rsub-int v6, v5, 0x2000

    invoke-static {p3, v6}, Ljava/lang/Math;->min(II)I

    move-result v6

    add-int/lit8 v7, p2, 0x1

    add-int/2addr p2, v5

    int-to-byte v1, v1

    aput-byte v1, v4, p2

    :goto_4
    move p2, v7

    if-ge p2, v6, :cond_4

    invoke-virtual {p1, p2}, Ljava/lang/String;->charAt(I)C

    move-result v1

    if-lt v1, v2, :cond_3

    goto :goto_5

    :cond_3
    add-int/lit8 v7, p2, 0x1

    add-int/2addr p2, v5

    int-to-byte v1, v1

    aput-byte v1, v4, p2

    goto :goto_4

    :cond_4
    :goto_5
    add-int/2addr v5, p2

    iget v1, v3, Lj4/t;->c:I

    sub-int/2addr v5, v1

    add-int/2addr v1, v5

    iput v1, v3, Lj4/t;->c:I

    .line 1
    iget-wide v1, p0, Lj4/e;->g:J

    int-to-long v3, v5

    add-long/2addr v1, v3

    .line 2
    iput-wide v1, p0, Lj4/e;->g:J

    goto :goto_3

    :cond_5
    const/16 v3, 0x800

    if-ge v1, v3, :cond_6

    const/4 v3, 0x2

    .line 3
    invoke-virtual {p0, v3}, Lj4/e;->H(I)Lj4/t;

    move-result-object v4

    iget-object v5, v4, Lj4/t;->a:[B

    iget v6, v4, Lj4/t;->c:I

    shr-int/lit8 v7, v1, 0x6

    or-int/lit16 v7, v7, 0xc0

    int-to-byte v7, v7

    aput-byte v7, v5, v6

    add-int/lit8 v7, v6, 0x1

    and-int/lit8 v1, v1, 0x3f

    or-int/2addr v1, v2

    int-to-byte v1, v1

    aput-byte v1, v5, v7

    add-int/2addr v6, v3

    iput v6, v4, Lj4/t;->c:I

    .line 4
    iget-wide v1, p0, Lj4/e;->g:J

    const-wide/16 v3, 0x2

    goto/16 :goto_9

    :cond_6
    const v3, 0xd800

    const/16 v4, 0x3f

    if-lt v1, v3, :cond_b

    const v3, 0xdfff

    if-le v1, v3, :cond_7

    goto :goto_8

    :cond_7
    add-int/lit8 v5, p2, 0x1

    if-ge v5, p3, :cond_8

    .line 5
    invoke-virtual {p1, v5}, Ljava/lang/String;->charAt(I)C

    move-result v6

    goto :goto_6

    :cond_8
    const/4 v6, 0x0

    :goto_6
    const v7, 0xdbff

    if-gt v1, v7, :cond_a

    const v7, 0xdc00

    if-gt v7, v6, :cond_a

    if-ge v3, v6, :cond_9

    goto :goto_7

    :cond_9
    const/high16 v3, 0x10000

    and-int/lit16 v1, v1, 0x3ff

    shl-int/lit8 v1, v1, 0xa

    and-int/lit16 v5, v6, 0x3ff

    or-int/2addr v1, v5

    add-int/2addr v1, v3

    const/4 v3, 0x4

    invoke-virtual {p0, v3}, Lj4/e;->H(I)Lj4/t;

    move-result-object v5

    iget-object v6, v5, Lj4/t;->a:[B

    iget v7, v5, Lj4/t;->c:I

    shr-int/lit8 v8, v1, 0x12

    or-int/lit16 v8, v8, 0xf0

    int-to-byte v8, v8

    aput-byte v8, v6, v7

    add-int/lit8 v8, v7, 0x1

    shr-int/lit8 v9, v1, 0xc

    and-int/2addr v9, v4

    or-int/2addr v9, v2

    int-to-byte v9, v9

    aput-byte v9, v6, v8

    add-int/lit8 v8, v7, 0x2

    shr-int/lit8 v9, v1, 0x6

    and-int/2addr v9, v4

    or-int/2addr v9, v2

    int-to-byte v9, v9

    aput-byte v9, v6, v8

    add-int/lit8 v8, v7, 0x3

    and-int/2addr v1, v4

    or-int/2addr v1, v2

    int-to-byte v1, v1

    aput-byte v1, v6, v8

    add-int/2addr v7, v3

    iput v7, v5, Lj4/t;->c:I

    .line 6
    iget-wide v1, p0, Lj4/e;->g:J

    const-wide/16 v3, 0x4

    add-long/2addr v1, v3

    .line 7
    iput-wide v1, p0, Lj4/e;->g:J

    add-int/lit8 p2, p2, 0x2

    goto/16 :goto_3

    .line 8
    :cond_a
    :goto_7
    invoke-virtual {p0, v4}, Lj4/e;->M(I)Lj4/e;

    move p2, v5

    goto/16 :goto_3

    :cond_b
    :goto_8
    const/4 v3, 0x3

    invoke-virtual {p0, v3}, Lj4/e;->H(I)Lj4/t;

    move-result-object v5

    iget-object v6, v5, Lj4/t;->a:[B

    iget v7, v5, Lj4/t;->c:I

    shr-int/lit8 v8, v1, 0xc

    or-int/lit16 v8, v8, 0xe0

    int-to-byte v8, v8

    aput-byte v8, v6, v7

    add-int/lit8 v8, v7, 0x1

    shr-int/lit8 v9, v1, 0x6

    and-int/2addr v4, v9

    or-int/2addr v4, v2

    int-to-byte v4, v4

    aput-byte v4, v6, v8

    add-int/lit8 v4, v7, 0x2

    and-int/lit8 v1, v1, 0x3f

    or-int/2addr v1, v2

    int-to-byte v1, v1

    aput-byte v1, v6, v4

    add-int/2addr v7, v3

    iput v7, v5, Lj4/t;->c:I

    .line 9
    iget-wide v1, p0, Lj4/e;->g:J

    const-wide/16 v3, 0x3

    :goto_9
    add-long/2addr v1, v3

    .line 10
    iput-wide v1, p0, Lj4/e;->g:J

    add-int/lit8 p2, p2, 0x1

    goto/16 :goto_3

    :cond_c
    return-object p0

    .line 11
    :cond_d
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "endIndex > string.length: "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p3, " > "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_e
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "endIndex < beginIndex: "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p3, " < "

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_f
    const-string p1, "beginIndex < 0: "

    invoke-static {p1, p2}, Landroidx/activity/result/a;->f(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public S(I)Lj4/e;
    .locals 11

    const/16 v0, 0x80

    if-ge p1, v0, :cond_0

    invoke-virtual {p0, p1}, Lj4/e;->M(I)Lj4/e;

    goto/16 :goto_2

    :cond_0
    const/16 v1, 0x800

    const/4 v2, 0x2

    const/16 v3, 0x3f

    if-ge p1, v1, :cond_1

    invoke-virtual {p0, v2}, Lj4/e;->H(I)Lj4/t;

    move-result-object v1

    iget-object v4, v1, Lj4/t;->a:[B

    iget v5, v1, Lj4/t;->c:I

    shr-int/lit8 v6, p1, 0x6

    or-int/lit16 v6, v6, 0xc0

    int-to-byte v6, v6

    aput-byte v6, v4, v5

    add-int/lit8 v6, v5, 0x1

    and-int/2addr p1, v3

    or-int/2addr p1, v0

    int-to-byte p1, p1

    aput-byte p1, v4, v6

    add-int/2addr v5, v2

    iput v5, v1, Lj4/t;->c:I

    .line 1
    iget-wide v0, p0, Lj4/e;->g:J

    const-wide/16 v2, 0x2

    goto :goto_1

    :cond_1
    const v1, 0xdfff

    const v4, 0xd800

    if-le v4, p1, :cond_2

    goto :goto_0

    :cond_2
    if-lt v1, p1, :cond_3

    .line 2
    invoke-virtual {p0, v3}, Lj4/e;->M(I)Lj4/e;

    goto :goto_2

    :cond_3
    :goto_0
    const/high16 v1, 0x10000

    const/4 v4, 0x3

    if-ge p1, v1, :cond_4

    invoke-virtual {p0, v4}, Lj4/e;->H(I)Lj4/t;

    move-result-object v1

    iget-object v2, v1, Lj4/t;->a:[B

    iget v5, v1, Lj4/t;->c:I

    shr-int/lit8 v6, p1, 0xc

    or-int/lit16 v6, v6, 0xe0

    int-to-byte v6, v6

    aput-byte v6, v2, v5

    add-int/lit8 v6, v5, 0x1

    shr-int/lit8 v7, p1, 0x6

    and-int/2addr v7, v3

    or-int/2addr v7, v0

    int-to-byte v7, v7

    aput-byte v7, v2, v6

    add-int/lit8 v6, v5, 0x2

    and-int/2addr p1, v3

    or-int/2addr p1, v0

    int-to-byte p1, p1

    aput-byte p1, v2, v6

    add-int/2addr v5, v4

    iput v5, v1, Lj4/t;->c:I

    .line 3
    iget-wide v0, p0, Lj4/e;->g:J

    const-wide/16 v2, 0x3

    goto :goto_1

    :cond_4
    const v1, 0x10ffff

    const/4 v5, 0x4

    if-gt p1, v1, :cond_5

    .line 4
    invoke-virtual {p0, v5}, Lj4/e;->H(I)Lj4/t;

    move-result-object v1

    iget-object v2, v1, Lj4/t;->a:[B

    iget v4, v1, Lj4/t;->c:I

    shr-int/lit8 v6, p1, 0x12

    or-int/lit16 v6, v6, 0xf0

    int-to-byte v6, v6

    aput-byte v6, v2, v4

    add-int/lit8 v6, v4, 0x1

    shr-int/lit8 v7, p1, 0xc

    and-int/2addr v7, v3

    or-int/2addr v7, v0

    int-to-byte v7, v7

    aput-byte v7, v2, v6

    add-int/lit8 v6, v4, 0x2

    shr-int/lit8 v7, p1, 0x6

    and-int/2addr v7, v3

    or-int/2addr v7, v0

    int-to-byte v7, v7

    aput-byte v7, v2, v6

    add-int/lit8 v6, v4, 0x3

    and-int/2addr p1, v3

    or-int/2addr p1, v0

    int-to-byte p1, p1

    aput-byte p1, v2, v6

    add-int/2addr v4, v5

    iput v4, v1, Lj4/t;->c:I

    .line 5
    iget-wide v0, p0, Lj4/e;->g:J

    const-wide/16 v2, 0x4

    :goto_1
    add-long/2addr v0, v2

    .line 6
    iput-wide v0, p0, Lj4/e;->g:J

    :goto_2
    return-object p0

    .line 7
    :cond_5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Unexpected code point: 0x"

    invoke-static {v1}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    if-eqz p1, :cond_7

    const/16 v3, 0x8

    new-array v6, v3, [C

    .line 8
    sget-object v7, Lv2/e;->I:[C

    shr-int/lit8 v8, p1, 0x1c

    and-int/lit8 v8, v8, 0xf

    aget-char v8, v7, v8

    const/4 v9, 0x0

    aput-char v8, v6, v9

    shr-int/lit8 v8, p1, 0x18

    and-int/lit8 v8, v8, 0xf

    aget-char v8, v7, v8

    const/4 v10, 0x1

    aput-char v8, v6, v10

    shr-int/lit8 v8, p1, 0x14

    and-int/lit8 v8, v8, 0xf

    aget-char v8, v7, v8

    aput-char v8, v6, v2

    shr-int/lit8 v2, p1, 0x10

    and-int/lit8 v2, v2, 0xf

    aget-char v2, v7, v2

    aput-char v2, v6, v4

    shr-int/lit8 v2, p1, 0xc

    and-int/lit8 v2, v2, 0xf

    aget-char v2, v7, v2

    aput-char v2, v6, v5

    const/4 v2, 0x5

    shr-int/lit8 v4, p1, 0x8

    and-int/lit8 v4, v4, 0xf

    aget-char v4, v7, v4

    aput-char v4, v6, v2

    shr-int/lit8 v2, p1, 0x4

    and-int/lit8 v2, v2, 0xf

    aget-char v2, v7, v2

    const/4 v4, 0x6

    aput-char v2, v6, v4

    const/4 v2, 0x7

    and-int/lit8 p1, p1, 0xf

    aget-char p1, v7, p1

    aput-char p1, v6, v2

    :goto_3
    if-ge v9, v3, :cond_6

    aget-char p1, v6, v9

    const/16 v2, 0x30

    if-ne p1, v2, :cond_6

    add-int/lit8 v9, v9, 0x1

    goto :goto_3

    :cond_6
    rsub-int/lit8 p1, v9, 0x8

    new-instance v2, Ljava/lang/String;

    invoke-direct {v2, v6, v9, p1}, Ljava/lang/String;-><init>([CII)V

    goto :goto_4

    :cond_7
    const-string v2, "0"

    .line 9
    :goto_4
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public a(J)V
    .locals 7

    :cond_0
    :goto_0
    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-lez v2, :cond_2

    iget-object v0, p0, Lj4/e;->f:Lj4/t;

    if-eqz v0, :cond_1

    iget v1, v0, Lj4/t;->c:I

    iget v2, v0, Lj4/t;->b:I

    sub-int/2addr v1, v2

    int-to-long v1, v1

    invoke-static {p1, p2, v1, v2}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v1

    long-to-int v2, v1

    .line 1
    iget-wide v3, p0, Lj4/e;->g:J

    int-to-long v5, v2

    sub-long/2addr v3, v5

    .line 2
    iput-wide v3, p0, Lj4/e;->g:J

    sub-long/2addr p1, v5

    .line 3
    iget v1, v0, Lj4/t;->b:I

    add-int/2addr v1, v2

    iput v1, v0, Lj4/t;->b:I

    iget v2, v0, Lj4/t;->c:I

    if-ne v1, v2, :cond_0

    invoke-virtual {v0}, Lj4/t;->a()Lj4/t;

    move-result-object v1

    iput-object v1, p0, Lj4/e;->f:Lj4/t;

    invoke-static {v0}, Lj4/u;->b(Lj4/t;)V

    goto :goto_0

    :cond_1
    new-instance p1, Ljava/io/EOFException;

    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    throw p1

    :cond_2
    return-void
.end method

.method public b()Lj4/e;
    .locals 0

    return-object p0
.end method

.method public c()Lj4/z;
    .locals 1

    sget-object v0, Lj4/z;->d:Lj4/z;

    return-object v0
.end method

.method public clone()Ljava/lang/Object;
    .locals 6

    .line 1
    new-instance v0, Lj4/e;

    invoke-direct {v0}, Lj4/e;-><init>()V

    .line 2
    iget-wide v1, p0, Lj4/e;->g:J

    const-wide/16 v3, 0x0

    cmp-long v5, v1, v3

    if-nez v5, :cond_0

    goto :goto_1

    .line 3
    :cond_0
    iget-object v1, p0, Lj4/e;->f:Lj4/t;

    invoke-static {v1}, Ls/d;->x(Ljava/lang/Object;)V

    invoke-virtual {v1}, Lj4/t;->c()Lj4/t;

    move-result-object v2

    iput-object v2, v0, Lj4/e;->f:Lj4/t;

    iput-object v2, v2, Lj4/t;->g:Lj4/t;

    iput-object v2, v2, Lj4/t;->f:Lj4/t;

    iget-object v3, v1, Lj4/t;->f:Lj4/t;

    :goto_0
    if-eq v3, v1, :cond_1

    iget-object v4, v2, Lj4/t;->g:Lj4/t;

    invoke-static {v4}, Ls/d;->x(Ljava/lang/Object;)V

    invoke-static {v3}, Ls/d;->x(Ljava/lang/Object;)V

    invoke-virtual {v3}, Lj4/t;->c()Lj4/t;

    move-result-object v5

    invoke-virtual {v4, v5}, Lj4/t;->b(Lj4/t;)Lj4/t;

    iget-object v3, v3, Lj4/t;->f:Lj4/t;

    goto :goto_0

    .line 4
    :cond_1
    iget-wide v1, p0, Lj4/e;->g:J

    .line 5
    iput-wide v1, v0, Lj4/e;->g:J

    :goto_1
    return-object v0
.end method

.method public close()V
    .locals 0

    return-void
.end method

.method public bridge synthetic d([B)Lj4/f;
    .locals 0

    invoke-virtual {p0, p1}, Lj4/e;->J([B)Lj4/e;

    return-object p0
.end method

.method public bridge synthetic e(J)Lj4/f;
    .locals 0

    invoke-virtual {p0, p1, p2}, Lj4/e;->N(J)Lj4/e;

    move-result-object p1

    return-object p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-ne v0, v1, :cond_1

    :cond_0
    :goto_0
    const/4 v2, 0x1

    goto/16 :goto_3

    :cond_1
    instance-of v4, v1, Lj4/e;

    if-nez v4, :cond_2

    goto/16 :goto_3

    .line 1
    :cond_2
    iget-wide v4, v0, Lj4/e;->g:J

    .line 2
    check-cast v1, Lj4/e;

    .line 3
    iget-wide v6, v1, Lj4/e;->g:J

    cmp-long v8, v4, v6

    if-eqz v8, :cond_3

    goto :goto_3

    :cond_3
    const-wide/16 v6, 0x0

    cmp-long v8, v4, v6

    if-nez v8, :cond_4

    goto :goto_0

    .line 4
    :cond_4
    iget-object v4, v0, Lj4/e;->f:Lj4/t;

    invoke-static {v4}, Ls/d;->x(Ljava/lang/Object;)V

    iget-object v1, v1, Lj4/e;->f:Lj4/t;

    invoke-static {v1}, Ls/d;->x(Ljava/lang/Object;)V

    iget v5, v4, Lj4/t;->b:I

    iget v8, v1, Lj4/t;->b:I

    move-wide v9, v6

    .line 5
    :goto_1
    iget-wide v11, v0, Lj4/e;->g:J

    cmp-long v13, v9, v11

    if-gez v13, :cond_0

    .line 6
    iget v11, v4, Lj4/t;->c:I

    sub-int/2addr v11, v5

    iget v12, v1, Lj4/t;->c:I

    sub-int/2addr v12, v8

    invoke-static {v11, v12}, Ljava/lang/Math;->min(II)I

    move-result v11

    int-to-long v11, v11

    move-wide v13, v6

    :goto_2
    cmp-long v15, v13, v11

    if-gez v15, :cond_6

    iget-object v15, v4, Lj4/t;->a:[B

    add-int/lit8 v16, v5, 0x1

    aget-byte v5, v15, v5

    iget-object v15, v1, Lj4/t;->a:[B

    add-int/lit8 v17, v8, 0x1

    aget-byte v8, v15, v8

    if-eq v5, v8, :cond_5

    goto :goto_3

    :cond_5
    const-wide/16 v18, 0x1

    add-long v13, v13, v18

    move/from16 v5, v16

    move/from16 v8, v17

    goto :goto_2

    :cond_6
    iget v13, v4, Lj4/t;->c:I

    if-ne v5, v13, :cond_7

    iget-object v4, v4, Lj4/t;->f:Lj4/t;

    invoke-static {v4}, Ls/d;->x(Ljava/lang/Object;)V

    iget v5, v4, Lj4/t;->b:I

    :cond_7
    iget v13, v1, Lj4/t;->c:I

    if-ne v8, v13, :cond_8

    iget-object v1, v1, Lj4/t;->f:Lj4/t;

    invoke-static {v1}, Ls/d;->x(Ljava/lang/Object;)V

    iget v8, v1, Lj4/t;->b:I

    :cond_8
    add-long/2addr v9, v11

    goto :goto_1

    :goto_3
    return v2
.end method

.method public f(J)Lj4/h;
    .locals 3

    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-ltz v2, :cond_0

    const v0, 0x7fffffff

    int-to-long v0, v0

    cmp-long v2, p1, v0

    if-gtz v2, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_3

    .line 1
    iget-wide v0, p0, Lj4/e;->g:J

    cmp-long v2, v0, p1

    if-ltz v2, :cond_2

    const/16 v0, 0x1000

    int-to-long v0, v0

    cmp-long v2, p1, v0

    if-ltz v2, :cond_1

    long-to-int v0, p1

    .line 2
    invoke-virtual {p0, v0}, Lj4/e;->G(I)Lj4/h;

    move-result-object v0

    invoke-virtual {p0, p1, p2}, Lj4/e;->a(J)V

    goto :goto_1

    :cond_1
    new-instance v0, Lj4/h;

    invoke-virtual {p0, p1, p2}, Lj4/e;->t(J)[B

    move-result-object p1

    invoke-direct {v0, p1}, Lj4/h;-><init>([B)V

    :goto_1
    return-object v0

    :cond_2
    new-instance p1, Ljava/io/EOFException;

    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    throw p1

    :cond_3
    const-string v0, "byteCount: "

    invoke-static {v0, p1, p2}, Landroidx/activity/result/a;->g(Ljava/lang/String;J)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public flush()V
    .locals 0

    return-void
.end method

.method public g(Lj4/e;J)J
    .locals 5

    const-string v0, "sink"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-wide/16 v0, 0x0

    cmp-long v2, p2, v0

    if-ltz v2, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    if-eqz v2, :cond_3

    .line 1
    iget-wide v2, p0, Lj4/e;->g:J

    cmp-long v4, v2, v0

    if-nez v4, :cond_1

    const-wide/16 p1, -0x1

    goto :goto_1

    :cond_1
    cmp-long v0, p2, v2

    if-lez v0, :cond_2

    move-wide p2, v2

    .line 2
    :cond_2
    invoke-virtual {p1, p0, p2, p3}, Lj4/e;->w(Lj4/e;J)V

    move-wide p1, p2

    :goto_1
    return-wide p1

    :cond_3
    const-string p1, "byteCount < 0: "

    invoke-static {p1, p2, p3}, Landroidx/activity/result/a;->g(Ljava/lang/String;J)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public h(J)Ljava/lang/String;
    .locals 11

    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-ltz v2, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_4

    const-wide/16 v0, 0x1

    const-wide v2, 0x7fffffffffffffffL

    cmp-long v4, p1, v2

    if-nez v4, :cond_1

    goto :goto_1

    :cond_1
    add-long v2, p1, v0

    :goto_1
    const/16 v4, 0xa

    int-to-byte v10, v4

    const-wide/16 v6, 0x0

    move-object v4, p0

    move v5, v10

    move-wide v8, v2

    invoke-virtual/range {v4 .. v9}, Lj4/e;->A(BJJ)J

    move-result-wide v4

    const-wide/16 v6, -0x1

    cmp-long v8, v4, v6

    if-eqz v8, :cond_2

    invoke-static {p0, v4, v5}, Lk4/a;->a(Lj4/e;J)Ljava/lang/String;

    move-result-object p1

    goto :goto_2

    .line 1
    :cond_2
    iget-wide v4, p0, Lj4/e;->g:J

    cmp-long v6, v2, v4

    if-gez v6, :cond_3

    sub-long v0, v2, v0

    .line 2
    invoke-virtual {p0, v0, v1}, Lj4/e;->z(J)B

    move-result v0

    const/16 v1, 0xd

    int-to-byte v1, v1

    if-ne v0, v1, :cond_3

    invoke-virtual {p0, v2, v3}, Lj4/e;->z(J)B

    move-result v0

    if-ne v0, v10, :cond_3

    invoke-static {p0, v2, v3}, Lk4/a;->a(Lj4/e;J)Ljava/lang/String;

    move-result-object p1

    :goto_2
    return-object p1

    :cond_3
    new-instance v6, Lj4/e;

    invoke-direct {v6}, Lj4/e;-><init>()V

    const-wide/16 v2, 0x0

    const/16 v0, 0x20

    .line 3
    iget-wide v4, p0, Lj4/e;->g:J

    int-to-long v0, v0

    .line 4
    invoke-static {v0, v1, v4, v5}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v4

    move-object v0, p0

    move-object v1, v6

    invoke-virtual/range {v0 .. v5}, Lj4/e;->y(Lj4/e;JJ)Lj4/e;

    new-instance v0, Ljava/io/EOFException;

    const-string v1, "\\n not found: limit="

    invoke-static {v1}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    .line 5
    iget-wide v2, p0, Lj4/e;->g:J

    .line 6
    invoke-static {v2, v3, p1, p2}, Ljava/lang/Math;->min(JJ)J

    move-result-wide p1

    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p1, " content="

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Lj4/e;->B()Lj4/h;

    move-result-object p1

    invoke-virtual {p1}, Lj4/h;->d()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p1, 0x2026

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    const-string v0, "limit < 0: "

    invoke-static {v0, p1, p2}, Landroidx/activity/result/a;->g(Ljava/lang/String;J)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public hashCode()I
    .locals 5

    iget-object v0, p0, Lj4/e;->f:Lj4/t;

    if-eqz v0, :cond_2

    const/4 v1, 0x1

    :cond_0
    iget v2, v0, Lj4/t;->b:I

    iget v3, v0, Lj4/t;->c:I

    :goto_0
    if-ge v2, v3, :cond_1

    mul-int/lit8 v1, v1, 0x1f

    iget-object v4, v0, Lj4/t;->a:[B

    aget-byte v4, v4, v2

    add-int/2addr v1, v4

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    iget-object v0, v0, Lj4/t;->f:Lj4/t;

    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    iget-object v2, p0, Lj4/e;->f:Lj4/t;

    if-ne v0, v2, :cond_0

    goto :goto_1

    :cond_2
    const/4 v1, 0x0

    :goto_1
    return v1
.end method

.method public i()S
    .locals 8

    .line 1
    iget-wide v0, p0, Lj4/e;->g:J

    const-wide/16 v2, 0x2

    cmp-long v4, v0, v2

    if-ltz v4, :cond_2

    .line 2
    iget-object v0, p0, Lj4/e;->f:Lj4/t;

    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    iget v1, v0, Lj4/t;->b:I

    iget v4, v0, Lj4/t;->c:I

    sub-int v5, v4, v1

    const/4 v6, 0x2

    if-ge v5, v6, :cond_0

    invoke-virtual {p0}, Lj4/e;->x()B

    move-result v0

    and-int/lit16 v0, v0, 0xff

    shl-int/lit8 v0, v0, 0x8

    invoke-virtual {p0}, Lj4/e;->x()B

    move-result v1

    and-int/lit16 v1, v1, 0xff

    or-int/2addr v0, v1

    int-to-short v0, v0

    goto :goto_1

    :cond_0
    iget-object v5, v0, Lj4/t;->a:[B

    add-int/lit8 v6, v1, 0x1

    aget-byte v1, v5, v1

    and-int/lit16 v1, v1, 0xff

    shl-int/lit8 v1, v1, 0x8

    add-int/lit8 v7, v6, 0x1

    aget-byte v5, v5, v6

    and-int/lit16 v5, v5, 0xff

    or-int/2addr v1, v5

    .line 3
    iget-wide v5, p0, Lj4/e;->g:J

    sub-long/2addr v5, v2

    .line 4
    iput-wide v5, p0, Lj4/e;->g:J

    if-ne v7, v4, :cond_1

    .line 5
    invoke-virtual {v0}, Lj4/t;->a()Lj4/t;

    move-result-object v2

    iput-object v2, p0, Lj4/e;->f:Lj4/t;

    invoke-static {v0}, Lj4/u;->b(Lj4/t;)V

    goto :goto_0

    :cond_1
    iput v7, v0, Lj4/t;->b:I

    :goto_0
    int-to-short v0, v1

    :goto_1
    return v0

    :cond_2
    new-instance v0, Ljava/io/EOFException;

    invoke-direct {v0}, Ljava/io/EOFException;-><init>()V

    throw v0
.end method

.method public isOpen()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public bridge synthetic j(I)Lj4/f;
    .locals 0

    invoke-virtual {p0, p1}, Lj4/e;->P(I)Lj4/e;

    return-object p0
.end method

.method public k()I
    .locals 8

    .line 1
    iget-wide v0, p0, Lj4/e;->g:J

    const-wide/16 v2, 0x4

    cmp-long v4, v0, v2

    if-ltz v4, :cond_2

    .line 2
    iget-object v0, p0, Lj4/e;->f:Lj4/t;

    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    iget v1, v0, Lj4/t;->b:I

    iget v4, v0, Lj4/t;->c:I

    sub-int v5, v4, v1

    int-to-long v5, v5

    cmp-long v7, v5, v2

    if-gez v7, :cond_0

    invoke-virtual {p0}, Lj4/e;->x()B

    move-result v0

    and-int/lit16 v0, v0, 0xff

    shl-int/lit8 v0, v0, 0x18

    invoke-virtual {p0}, Lj4/e;->x()B

    move-result v1

    and-int/lit16 v1, v1, 0xff

    shl-int/lit8 v1, v1, 0x10

    or-int/2addr v0, v1

    invoke-virtual {p0}, Lj4/e;->x()B

    move-result v1

    and-int/lit16 v1, v1, 0xff

    shl-int/lit8 v1, v1, 0x8

    or-int/2addr v0, v1

    invoke-virtual {p0}, Lj4/e;->x()B

    move-result v1

    and-int/lit16 v1, v1, 0xff

    or-int/2addr v0, v1

    goto :goto_1

    :cond_0
    iget-object v5, v0, Lj4/t;->a:[B

    add-int/lit8 v6, v1, 0x1

    aget-byte v1, v5, v1

    and-int/lit16 v1, v1, 0xff

    shl-int/lit8 v1, v1, 0x18

    add-int/lit8 v7, v6, 0x1

    aget-byte v6, v5, v6

    and-int/lit16 v6, v6, 0xff

    shl-int/lit8 v6, v6, 0x10

    or-int/2addr v1, v6

    add-int/lit8 v6, v7, 0x1

    aget-byte v7, v5, v7

    and-int/lit16 v7, v7, 0xff

    shl-int/lit8 v7, v7, 0x8

    or-int/2addr v1, v7

    add-int/lit8 v7, v6, 0x1

    aget-byte v5, v5, v6

    and-int/lit16 v5, v5, 0xff

    or-int/2addr v1, v5

    .line 3
    iget-wide v5, p0, Lj4/e;->g:J

    sub-long/2addr v5, v2

    .line 4
    iput-wide v5, p0, Lj4/e;->g:J

    if-ne v7, v4, :cond_1

    .line 5
    invoke-virtual {v0}, Lj4/t;->a()Lj4/t;

    move-result-object v2

    iput-object v2, p0, Lj4/e;->f:Lj4/t;

    invoke-static {v0}, Lj4/u;->b(Lj4/t;)V

    goto :goto_0

    :cond_1
    iput v7, v0, Lj4/t;->b:I

    :goto_0
    move v0, v1

    :goto_1
    return v0

    :cond_2
    new-instance v0, Ljava/io/EOFException;

    invoke-direct {v0}, Ljava/io/EOFException;-><init>()V

    throw v0
.end method

.method public bridge synthetic l(I)Lj4/f;
    .locals 0

    invoke-virtual {p0, p1}, Lj4/e;->O(I)Lj4/e;

    return-object p0
.end method

.method public m(Lj4/p;)I
    .locals 3

    const-string v0, "options"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 1
    invoke-static {p0, p1, v0}, Lk4/a;->b(Lj4/e;Lj4/p;Z)I

    move-result v0

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    const/4 v0, -0x1

    goto :goto_0

    .line 2
    :cond_0
    iget-object p1, p1, Lj4/p;->f:[Lj4/h;

    .line 3
    aget-object p1, p1, v0

    .line 4
    invoke-virtual {p1}, Lj4/h;->c()I

    move-result p1

    int-to-long v1, p1

    .line 5
    invoke-virtual {p0, v1, v2}, Lj4/e;->a(J)V

    :goto_0
    return v0
.end method

.method public bridge synthetic n(Lj4/h;)Lj4/f;
    .locals 0

    invoke-virtual {p0, p1}, Lj4/e;->I(Lj4/h;)Lj4/e;

    return-object p0
.end method

.method public o()Ljava/lang/String;
    .locals 2

    const-wide v0, 0x7fffffffffffffffL

    invoke-virtual {p0, v0, v1}, Lj4/e;->h(J)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public p(J)V
    .locals 3

    iget-wide v0, p0, Lj4/e;->g:J

    cmp-long v2, v0, p1

    if-ltz v2, :cond_0

    return-void

    :cond_0
    new-instance p1, Ljava/io/EOFException;

    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    throw p1
.end method

.method public bridge synthetic q(Ljava/lang/String;)Lj4/f;
    .locals 0

    invoke-virtual {p0, p1}, Lj4/e;->Q(Ljava/lang/String;)Lj4/e;

    return-object p0
.end method

.method public r()Z
    .locals 5

    iget-wide v0, p0, Lj4/e;->g:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-nez v4, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public read(Ljava/nio/ByteBuffer;)I
    .locals 6

    const-string v0, "sink"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lj4/e;->f:Lj4/t;

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v1

    iget v2, v0, Lj4/t;->c:I

    iget v3, v0, Lj4/t;->b:I

    sub-int/2addr v2, v3

    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    move-result v1

    iget-object v2, v0, Lj4/t;->a:[B

    iget v3, v0, Lj4/t;->b:I

    invoke-virtual {p1, v2, v3, v1}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;

    iget p1, v0, Lj4/t;->b:I

    add-int/2addr p1, v1

    iput p1, v0, Lj4/t;->b:I

    iget-wide v2, p0, Lj4/e;->g:J

    int-to-long v4, v1

    sub-long/2addr v2, v4

    iput-wide v2, p0, Lj4/e;->g:J

    iget v2, v0, Lj4/t;->c:I

    if-ne p1, v2, :cond_0

    invoke-virtual {v0}, Lj4/t;->a()Lj4/t;

    move-result-object p1

    iput-object p1, p0, Lj4/e;->f:Lj4/t;

    invoke-static {v0}, Lj4/u;->b(Lj4/t;)V

    :cond_0
    return v1

    :cond_1
    const/4 p1, -0x1

    return p1
.end method

.method public bridge synthetic s(I)Lj4/f;
    .locals 0

    invoke-virtual {p0, p1}, Lj4/e;->M(I)Lj4/e;

    return-object p0
.end method

.method public t(J)[B
    .locals 9

    const/4 v0, 0x0

    const-wide/16 v1, 0x0

    cmp-long v3, p1, v1

    if-ltz v3, :cond_0

    const v1, 0x7fffffff

    int-to-long v1, v1

    cmp-long v3, p1, v1

    if-gtz v3, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_6

    .line 1
    iget-wide v1, p0, Lj4/e;->g:J

    cmp-long v3, v1, p1

    if-ltz v3, :cond_5

    long-to-int p2, p1

    .line 2
    new-array p1, p2, [B

    :goto_1
    if-ge v0, p2, :cond_4

    sub-int v1, p2, v0

    int-to-long v2, p2

    int-to-long v4, v0

    int-to-long v6, v1

    .line 3
    invoke-static/range {v2 .. v7}, Lv2/e;->n(JJJ)V

    iget-object v2, p0, Lj4/e;->f:Lj4/t;

    const/4 v3, -0x1

    if-eqz v2, :cond_1

    iget v4, v2, Lj4/t;->c:I

    iget v5, v2, Lj4/t;->b:I

    sub-int/2addr v4, v5

    invoke-static {v1, v4}, Ljava/lang/Math;->min(II)I

    move-result v1

    iget-object v4, v2, Lj4/t;->a:[B

    iget v5, v2, Lj4/t;->b:I

    add-int v6, v5, v1

    invoke-static {v4, p1, v0, v5, v6}, Ln3/d;->i0([B[BIII)[B

    iget v4, v2, Lj4/t;->b:I

    add-int/2addr v4, v1

    iput v4, v2, Lj4/t;->b:I

    .line 4
    iget-wide v5, p0, Lj4/e;->g:J

    int-to-long v7, v1

    sub-long/2addr v5, v7

    .line 5
    iput-wide v5, p0, Lj4/e;->g:J

    .line 6
    iget v5, v2, Lj4/t;->c:I

    if-ne v4, v5, :cond_2

    invoke-virtual {v2}, Lj4/t;->a()Lj4/t;

    move-result-object v4

    iput-object v4, p0, Lj4/e;->f:Lj4/t;

    invoke-static {v2}, Lj4/u;->b(Lj4/t;)V

    goto :goto_2

    :cond_1
    const/4 v1, -0x1

    :cond_2
    :goto_2
    if-eq v1, v3, :cond_3

    add-int/2addr v0, v1

    goto :goto_1

    .line 7
    :cond_3
    new-instance p1, Ljava/io/EOFException;

    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    throw p1

    :cond_4
    return-object p1

    .line 8
    :cond_5
    new-instance p1, Ljava/io/EOFException;

    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    throw p1

    :cond_6
    const-string v0, "byteCount: "

    invoke-static {v0, p1, p2}, Landroidx/activity/result/a;->g(Ljava/lang/String;J)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget-wide v0, p0, Lj4/e;->g:J

    const v2, 0x7fffffff

    int-to-long v2, v2

    cmp-long v4, v0, v2

    if-gtz v4, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    if-eqz v2, :cond_1

    long-to-int v1, v0

    .line 2
    invoke-virtual {p0, v1}, Lj4/e;->G(I)Lj4/h;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Lj4/h;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_1
    const-string v0, "size > Int.MAX_VALUE: "

    .line 4
    invoke-static {v0}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    .line 5
    iget-wide v1, p0, Lj4/e;->g:J

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public u()J
    .locals 17

    move-object/from16 v0, p0

    .line 1
    iget-wide v1, v0, Lj4/e;->g:J

    const-wide/16 v3, 0x0

    cmp-long v5, v1, v3

    if-eqz v5, :cond_9

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v5, 0x0

    move-wide v6, v3

    .line 2
    :cond_0
    iget-object v8, v0, Lj4/e;->f:Lj4/t;

    invoke-static {v8}, Ls/d;->x(Ljava/lang/Object;)V

    iget-object v9, v8, Lj4/t;->a:[B

    iget v10, v8, Lj4/t;->b:I

    iget v11, v8, Lj4/t;->c:I

    :goto_0
    const/4 v12, 0x1

    if-ge v10, v11, :cond_6

    aget-byte v13, v9, v10

    const/16 v14, 0x30

    int-to-byte v14, v14

    if-lt v13, v14, :cond_1

    const/16 v15, 0x39

    int-to-byte v15, v15

    if-gt v13, v15, :cond_1

    sub-int v12, v13, v14

    goto :goto_2

    :cond_1
    const/16 v14, 0x61

    int-to-byte v14, v14

    if-lt v13, v14, :cond_2

    const/16 v15, 0x66

    int-to-byte v15, v15

    if-gt v13, v15, :cond_2

    goto :goto_1

    :cond_2
    const/16 v14, 0x41

    int-to-byte v14, v14

    if-lt v13, v14, :cond_4

    const/16 v15, 0x46

    int-to-byte v15, v15

    if-gt v13, v15, :cond_4

    :goto_1
    sub-int v12, v13, v14

    add-int/lit8 v12, v12, 0xa

    :goto_2
    const-wide/high16 v14, -0x1000000000000000L    # -3.105036184601418E231

    and-long/2addr v14, v6

    cmp-long v16, v14, v3

    if-nez v16, :cond_3

    const/4 v13, 0x4

    shl-long/2addr v6, v13

    int-to-long v12, v12

    or-long/2addr v6, v12

    add-int/lit8 v10, v10, 0x1

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    new-instance v1, Lj4/e;

    invoke-direct {v1}, Lj4/e;-><init>()V

    invoke-virtual {v1, v6, v7}, Lj4/e;->N(J)Lj4/e;

    move-result-object v1

    invoke-virtual {v1, v13}, Lj4/e;->M(I)Lj4/e;

    new-instance v2, Ljava/lang/NumberFormatException;

    const-string v3, "Number too large: "

    invoke-static {v3}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v1}, Lj4/e;->E()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_4
    if-eqz v2, :cond_5

    const/4 v5, 0x1

    goto :goto_3

    :cond_5
    new-instance v2, Ljava/lang/NumberFormatException;

    const-string v3, "Expected leading [0-9a-fA-F] character but was 0x"

    invoke-static {v3}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const/4 v4, 0x2

    new-array v4, v4, [C

    .line 3
    sget-object v5, Lv2/e;->I:[C

    shr-int/lit8 v6, v13, 0x4

    and-int/lit8 v6, v6, 0xf

    aget-char v6, v5, v6

    aput-char v6, v4, v1

    and-int/lit8 v1, v13, 0xf

    aget-char v1, v5, v1

    aput-char v1, v4, v12

    new-instance v1, Ljava/lang/String;

    invoke-direct {v1, v4}, Ljava/lang/String;-><init>([C)V

    .line 4
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/NumberFormatException;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_6
    :goto_3
    if-ne v10, v11, :cond_7

    invoke-virtual {v8}, Lj4/t;->a()Lj4/t;

    move-result-object v9

    iput-object v9, v0, Lj4/e;->f:Lj4/t;

    invoke-static {v8}, Lj4/u;->b(Lj4/t;)V

    goto :goto_4

    :cond_7
    iput v10, v8, Lj4/t;->b:I

    :goto_4
    if-nez v5, :cond_8

    iget-object v8, v0, Lj4/e;->f:Lj4/t;

    if-nez v8, :cond_0

    .line 5
    :cond_8
    iget-wide v3, v0, Lj4/e;->g:J

    int-to-long v1, v2

    sub-long/2addr v3, v1

    .line 6
    iput-wide v3, v0, Lj4/e;->g:J

    return-wide v6

    .line 7
    :cond_9
    new-instance v1, Ljava/io/EOFException;

    invoke-direct {v1}, Ljava/io/EOFException;-><init>()V

    throw v1
.end method

.method public v(Ljava/nio/charset/Charset;)Ljava/lang/String;
    .locals 2

    iget-wide v0, p0, Lj4/e;->g:J

    invoke-virtual {p0, v0, v1, p1}, Lj4/e;->D(JLjava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public w(Lj4/e;J)V
    .locals 12

    const-string v0, "source"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-eq p1, p0, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    if-eqz v2, :cond_f

    .line 1
    iget-wide v3, p1, Lj4/e;->g:J

    const-wide/16 v5, 0x0

    move-wide v7, p2

    .line 2
    invoke-static/range {v3 .. v8}, Lv2/e;->n(JJJ)V

    :goto_1
    const-wide/16 v2, 0x0

    cmp-long v4, p2, v2

    if-lez v4, :cond_e

    iget-object v2, p1, Lj4/e;->f:Lj4/t;

    invoke-static {v2}, Ls/d;->x(Ljava/lang/Object;)V

    iget v2, v2, Lj4/t;->c:I

    iget-object v3, p1, Lj4/e;->f:Lj4/t;

    invoke-static {v3}, Ls/d;->x(Ljava/lang/Object;)V

    iget v3, v3, Lj4/t;->b:I

    sub-int/2addr v2, v3

    int-to-long v2, v2

    const/16 v4, 0x2000

    cmp-long v5, p2, v2

    if-gez v5, :cond_7

    iget-object v2, p0, Lj4/e;->f:Lj4/t;

    if-eqz v2, :cond_1

    invoke-static {v2}, Ls/d;->x(Ljava/lang/Object;)V

    iget-object v2, v2, Lj4/t;->g:Lj4/t;

    goto :goto_2

    :cond_1
    const/4 v2, 0x0

    :goto_2
    if-eqz v2, :cond_3

    iget-boolean v3, v2, Lj4/t;->e:Z

    if-eqz v3, :cond_3

    iget v3, v2, Lj4/t;->c:I

    int-to-long v5, v3

    add-long/2addr v5, p2

    iget-boolean v3, v2, Lj4/t;->d:Z

    if-eqz v3, :cond_2

    const/4 v3, 0x0

    goto :goto_3

    :cond_2
    iget v3, v2, Lj4/t;->b:I

    :goto_3
    int-to-long v7, v3

    sub-long/2addr v5, v7

    int-to-long v7, v4

    cmp-long v3, v5, v7

    if-gtz v3, :cond_3

    iget-object v0, p1, Lj4/e;->f:Lj4/t;

    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    long-to-int v1, p2

    invoke-virtual {v0, v2, v1}, Lj4/t;->d(Lj4/t;I)V

    .line 3
    iget-wide v0, p1, Lj4/e;->g:J

    sub-long/2addr v0, p2

    .line 4
    iput-wide v0, p1, Lj4/e;->g:J

    .line 5
    iget-wide v0, p0, Lj4/e;->g:J

    add-long/2addr v0, p2

    .line 6
    iput-wide v0, p0, Lj4/e;->g:J

    goto/16 :goto_a

    .line 7
    :cond_3
    iget-object v2, p1, Lj4/e;->f:Lj4/t;

    invoke-static {v2}, Ls/d;->x(Ljava/lang/Object;)V

    long-to-int v3, p2

    if-lez v3, :cond_4

    .line 8
    iget v5, v2, Lj4/t;->c:I

    iget v6, v2, Lj4/t;->b:I

    sub-int/2addr v5, v6

    if-gt v3, v5, :cond_4

    const/4 v5, 0x1

    goto :goto_4

    :cond_4
    const/4 v5, 0x0

    :goto_4
    if-eqz v5, :cond_6

    const/16 v5, 0x400

    if-lt v3, v5, :cond_5

    invoke-virtual {v2}, Lj4/t;->c()Lj4/t;

    move-result-object v5

    goto :goto_5

    :cond_5
    invoke-static {}, Lj4/u;->c()Lj4/t;

    move-result-object v5

    iget-object v6, v2, Lj4/t;->a:[B

    iget-object v7, v5, Lj4/t;->a:[B

    const/4 v8, 0x0

    iget v9, v2, Lj4/t;->b:I

    add-int v10, v9, v3

    const/4 v11, 0x2

    invoke-static/range {v6 .. v11}, Ln3/d;->j0([B[BIIII)[B

    :goto_5
    iget v6, v5, Lj4/t;->b:I

    add-int/2addr v6, v3

    iput v6, v5, Lj4/t;->c:I

    iget v6, v2, Lj4/t;->b:I

    add-int/2addr v6, v3

    iput v6, v2, Lj4/t;->b:I

    iget-object v2, v2, Lj4/t;->g:Lj4/t;

    invoke-static {v2}, Ls/d;->x(Ljava/lang/Object;)V

    invoke-virtual {v2, v5}, Lj4/t;->b(Lj4/t;)Lj4/t;

    .line 9
    iput-object v5, p1, Lj4/e;->f:Lj4/t;

    goto :goto_6

    .line 10
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "byteCount out of range"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 11
    :cond_7
    :goto_6
    iget-object v2, p1, Lj4/e;->f:Lj4/t;

    invoke-static {v2}, Ls/d;->x(Ljava/lang/Object;)V

    iget v3, v2, Lj4/t;->c:I

    iget v5, v2, Lj4/t;->b:I

    sub-int/2addr v3, v5

    int-to-long v5, v3

    invoke-virtual {v2}, Lj4/t;->a()Lj4/t;

    move-result-object v3

    iput-object v3, p1, Lj4/e;->f:Lj4/t;

    iget-object v3, p0, Lj4/e;->f:Lj4/t;

    if-nez v3, :cond_8

    iput-object v2, p0, Lj4/e;->f:Lj4/t;

    iput-object v2, v2, Lj4/t;->g:Lj4/t;

    iput-object v2, v2, Lj4/t;->f:Lj4/t;

    goto :goto_9

    :cond_8
    invoke-static {v3}, Ls/d;->x(Ljava/lang/Object;)V

    iget-object v3, v3, Lj4/t;->g:Lj4/t;

    invoke-static {v3}, Ls/d;->x(Ljava/lang/Object;)V

    invoke-virtual {v3, v2}, Lj4/t;->b(Lj4/t;)Lj4/t;

    .line 12
    iget-object v3, v2, Lj4/t;->g:Lj4/t;

    if-eq v3, v2, :cond_9

    const/4 v7, 0x1

    goto :goto_7

    :cond_9
    const/4 v7, 0x0

    :goto_7
    if-eqz v7, :cond_d

    invoke-static {v3}, Ls/d;->x(Ljava/lang/Object;)V

    iget-boolean v3, v3, Lj4/t;->e:Z

    if-nez v3, :cond_a

    goto :goto_9

    :cond_a
    iget v3, v2, Lj4/t;->c:I

    iget v7, v2, Lj4/t;->b:I

    sub-int/2addr v3, v7

    iget-object v7, v2, Lj4/t;->g:Lj4/t;

    invoke-static {v7}, Ls/d;->x(Ljava/lang/Object;)V

    iget v7, v7, Lj4/t;->c:I

    sub-int/2addr v4, v7

    iget-object v7, v2, Lj4/t;->g:Lj4/t;

    invoke-static {v7}, Ls/d;->x(Ljava/lang/Object;)V

    iget-boolean v7, v7, Lj4/t;->d:Z

    if-eqz v7, :cond_b

    const/4 v7, 0x0

    goto :goto_8

    :cond_b
    iget-object v7, v2, Lj4/t;->g:Lj4/t;

    invoke-static {v7}, Ls/d;->x(Ljava/lang/Object;)V

    iget v7, v7, Lj4/t;->b:I

    :goto_8
    add-int/2addr v4, v7

    if-le v3, v4, :cond_c

    goto :goto_9

    :cond_c
    iget-object v4, v2, Lj4/t;->g:Lj4/t;

    invoke-static {v4}, Ls/d;->x(Ljava/lang/Object;)V

    invoke-virtual {v2, v4, v3}, Lj4/t;->d(Lj4/t;I)V

    invoke-virtual {v2}, Lj4/t;->a()Lj4/t;

    invoke-static {v2}, Lj4/u;->b(Lj4/t;)V

    .line 13
    :goto_9
    iget-wide v2, p1, Lj4/e;->g:J

    sub-long/2addr v2, v5

    .line 14
    iput-wide v2, p1, Lj4/e;->g:J

    .line 15
    iget-wide v2, p0, Lj4/e;->g:J

    add-long/2addr v2, v5

    .line 16
    iput-wide v2, p0, Lj4/e;->g:J

    sub-long/2addr p2, v5

    goto/16 :goto_1

    .line 17
    :cond_d
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "cannot compact"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_e
    :goto_a
    return-void

    .line 18
    :cond_f
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "source == this"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public write(Ljava/nio/ByteBuffer;)I
    .locals 6

    const-string v0, "source"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v0

    move v1, v0

    :goto_0
    if-lez v1, :cond_0

    const/4 v2, 0x1

    invoke-virtual {p0, v2}, Lj4/e;->H(I)Lj4/t;

    move-result-object v2

    iget v3, v2, Lj4/t;->c:I

    rsub-int v3, v3, 0x2000

    invoke-static {v1, v3}, Ljava/lang/Math;->min(II)I

    move-result v3

    iget-object v4, v2, Lj4/t;->a:[B

    iget v5, v2, Lj4/t;->c:I

    invoke-virtual {p1, v4, v5, v3}, Ljava/nio/ByteBuffer;->get([BII)Ljava/nio/ByteBuffer;

    sub-int/2addr v1, v3

    iget v4, v2, Lj4/t;->c:I

    add-int/2addr v4, v3

    iput v4, v2, Lj4/t;->c:I

    goto :goto_0

    :cond_0
    iget-wide v1, p0, Lj4/e;->g:J

    int-to-long v3, v0

    add-long/2addr v1, v3

    iput-wide v1, p0, Lj4/e;->g:J

    return v0
.end method

.method public x()B
    .locals 9

    .line 1
    iget-wide v0, p0, Lj4/e;->g:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-eqz v4, :cond_1

    .line 2
    iget-object v0, p0, Lj4/e;->f:Lj4/t;

    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    iget v1, v0, Lj4/t;->b:I

    iget v2, v0, Lj4/t;->c:I

    iget-object v3, v0, Lj4/t;->a:[B

    add-int/lit8 v4, v1, 0x1

    aget-byte v1, v3, v1

    .line 3
    iget-wide v5, p0, Lj4/e;->g:J

    const-wide/16 v7, 0x1

    sub-long/2addr v5, v7

    .line 4
    iput-wide v5, p0, Lj4/e;->g:J

    if-ne v4, v2, :cond_0

    .line 5
    invoke-virtual {v0}, Lj4/t;->a()Lj4/t;

    move-result-object v2

    iput-object v2, p0, Lj4/e;->f:Lj4/t;

    invoke-static {v0}, Lj4/u;->b(Lj4/t;)V

    goto :goto_0

    :cond_0
    iput v4, v0, Lj4/t;->b:I

    :goto_0
    return v1

    :cond_1
    new-instance v0, Ljava/io/EOFException;

    invoke-direct {v0}, Ljava/io/EOFException;-><init>()V

    throw v0
.end method

.method public final y(Lj4/e;JJ)Lj4/e;
    .locals 8

    const-string v0, "out"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-wide v1, p0, Lj4/e;->g:J

    move-wide v3, p2

    move-wide v5, p4

    .line 2
    invoke-static/range {v1 .. v6}, Lv2/e;->n(JJJ)V

    const-wide/16 v0, 0x0

    cmp-long v2, p4, v0

    if-nez v2, :cond_0

    goto :goto_3

    .line 3
    :cond_0
    iget-wide v2, p1, Lj4/e;->g:J

    add-long/2addr v2, p4

    .line 4
    iput-wide v2, p1, Lj4/e;->g:J

    .line 5
    iget-object v2, p0, Lj4/e;->f:Lj4/t;

    :goto_0
    invoke-static {v2}, Ls/d;->x(Ljava/lang/Object;)V

    iget v3, v2, Lj4/t;->c:I

    iget v4, v2, Lj4/t;->b:I

    sub-int v5, v3, v4

    int-to-long v5, v5

    cmp-long v7, p2, v5

    if-ltz v7, :cond_1

    sub-int/2addr v3, v4

    int-to-long v3, v3

    sub-long/2addr p2, v3

    iget-object v2, v2, Lj4/t;->f:Lj4/t;

    goto :goto_0

    :cond_1
    :goto_1
    cmp-long v3, p4, v0

    if-lez v3, :cond_3

    invoke-static {v2}, Ls/d;->x(Ljava/lang/Object;)V

    invoke-virtual {v2}, Lj4/t;->c()Lj4/t;

    move-result-object v3

    iget v4, v3, Lj4/t;->b:I

    long-to-int p3, p2

    add-int/2addr v4, p3

    iput v4, v3, Lj4/t;->b:I

    long-to-int p2, p4

    add-int/2addr v4, p2

    iget p2, v3, Lj4/t;->c:I

    invoke-static {v4, p2}, Ljava/lang/Math;->min(II)I

    move-result p2

    iput p2, v3, Lj4/t;->c:I

    iget-object p2, p1, Lj4/e;->f:Lj4/t;

    if-nez p2, :cond_2

    iput-object v3, v3, Lj4/t;->g:Lj4/t;

    iput-object v3, v3, Lj4/t;->f:Lj4/t;

    iput-object v3, p1, Lj4/e;->f:Lj4/t;

    goto :goto_2

    :cond_2
    invoke-static {p2}, Ls/d;->x(Ljava/lang/Object;)V

    iget-object p2, p2, Lj4/t;->g:Lj4/t;

    invoke-static {p2}, Ls/d;->x(Ljava/lang/Object;)V

    invoke-virtual {p2, v3}, Lj4/t;->b(Lj4/t;)Lj4/t;

    :goto_2
    iget p2, v3, Lj4/t;->c:I

    iget p3, v3, Lj4/t;->b:I

    sub-int/2addr p2, p3

    int-to-long p2, p2

    sub-long/2addr p4, p2

    iget-object v2, v2, Lj4/t;->f:Lj4/t;

    move-wide p2, v0

    goto :goto_1

    :cond_3
    :goto_3
    return-object p0
.end method

.method public final z(J)B
    .locals 7

    .line 1
    iget-wide v0, p0, Lj4/e;->g:J

    const-wide/16 v4, 0x1

    move-wide v2, p1

    .line 2
    invoke-static/range {v0 .. v5}, Lv2/e;->n(JJJ)V

    iget-object v0, p0, Lj4/e;->f:Lj4/t;

    if-eqz v0, :cond_3

    .line 3
    iget-wide v1, p0, Lj4/e;->g:J

    sub-long v3, v1, p1

    cmp-long v5, v3, p1

    if-gez v5, :cond_1

    :goto_0
    cmp-long v3, v1, p1

    if-lez v3, :cond_0

    .line 4
    iget-object v0, v0, Lj4/t;->g:Lj4/t;

    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    iget v3, v0, Lj4/t;->c:I

    iget v4, v0, Lj4/t;->b:I

    sub-int/2addr v3, v4

    int-to-long v3, v3

    sub-long/2addr v1, v3

    goto :goto_0

    :cond_0
    iget-object v3, v0, Lj4/t;->a:[B

    iget v0, v0, Lj4/t;->b:I

    int-to-long v4, v0

    add-long/2addr v4, p1

    sub-long/2addr v4, v1

    long-to-int p1, v4

    aget-byte p1, v3, p1

    goto :goto_2

    :cond_1
    const-wide/16 v1, 0x0

    :goto_1
    iget v3, v0, Lj4/t;->c:I

    iget v4, v0, Lj4/t;->b:I

    sub-int/2addr v3, v4

    int-to-long v5, v3

    add-long/2addr v5, v1

    cmp-long v3, v5, p1

    if-lez v3, :cond_2

    iget-object v0, v0, Lj4/t;->a:[B

    int-to-long v3, v4

    add-long/2addr v3, p1

    sub-long/2addr v3, v1

    long-to-int p1, v3

    aget-byte p1, v0, p1

    :goto_2
    return p1

    :cond_2
    iget-object v0, v0, Lj4/t;->f:Lj4/t;

    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    move-wide v1, v5

    goto :goto_1

    :cond_3
    const/4 p1, 0x0

    invoke-static {p1}, Ls/d;->x(Ljava/lang/Object;)V

    throw p1
.end method
