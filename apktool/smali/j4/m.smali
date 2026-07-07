.class public final Lj4/m;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lj4/y;


# instance fields
.field public f:I

.field public g:Z

.field public final h:Lj4/g;

.field public final i:Ljava/util/zip/Inflater;


# direct methods
.method public constructor <init>(Lj4/g;Ljava/util/zip/Inflater;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj4/m;->h:Lj4/g;

    iput-object p2, p0, Lj4/m;->i:Ljava/util/zip/Inflater;

    return-void
.end method


# virtual methods
.method public c()Lj4/z;
    .locals 1

    iget-object v0, p0, Lj4/m;->h:Lj4/g;

    invoke-interface {v0}, Lj4/y;->c()Lj4/z;

    move-result-object v0

    return-object v0
.end method

.method public close()V
    .locals 1

    iget-boolean v0, p0, Lj4/m;->g:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lj4/m;->i:Ljava/util/zip/Inflater;

    invoke-virtual {v0}, Ljava/util/zip/Inflater;->end()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lj4/m;->g:Z

    iget-object v0, p0, Lj4/m;->h:Lj4/g;

    invoke-interface {v0}, Lj4/y;->close()V

    return-void
.end method

.method public g(Lj4/e;J)J
    .locals 8

    const-string v0, "sink"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    const-wide/16 v0, 0x0

    const/4 v2, 0x1

    cmp-long v3, p2, v0

    if-ltz v3, :cond_0

    const/4 v4, 0x1

    goto :goto_1

    :cond_0
    const/4 v4, 0x0

    :goto_1
    if-eqz v4, :cond_c

    .line 1
    iget-boolean v4, p0, Lj4/m;->g:Z

    xor-int/2addr v4, v2

    if-eqz v4, :cond_b

    if-nez v3, :cond_1

    goto/16 :goto_4

    :cond_1
    :try_start_0
    invoke-virtual {p1, v2}, Lj4/e;->H(I)Lj4/t;

    move-result-object v2

    iget v3, v2, Lj4/t;->c:I

    rsub-int v3, v3, 0x2000

    int-to-long v3, v3

    invoke-static {p2, p3, v3, v4}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v3

    long-to-int v4, v3

    .line 2
    iget-object v3, p0, Lj4/m;->i:Ljava/util/zip/Inflater;

    invoke-virtual {v3}, Ljava/util/zip/Inflater;->needsInput()Z

    move-result v3

    if-nez v3, :cond_2

    goto :goto_2

    :cond_2
    iget-object v3, p0, Lj4/m;->h:Lj4/g;

    invoke-interface {v3}, Lj4/g;->r()Z

    move-result v3

    if-eqz v3, :cond_3

    goto :goto_2

    :cond_3
    iget-object v3, p0, Lj4/m;->h:Lj4/g;

    invoke-interface {v3}, Lj4/g;->b()Lj4/e;

    move-result-object v3

    iget-object v3, v3, Lj4/e;->f:Lj4/t;

    invoke-static {v3}, Ls/d;->x(Ljava/lang/Object;)V

    iget v5, v3, Lj4/t;->c:I

    iget v6, v3, Lj4/t;->b:I

    sub-int/2addr v5, v6

    iput v5, p0, Lj4/m;->f:I

    iget-object v7, p0, Lj4/m;->i:Ljava/util/zip/Inflater;

    iget-object v3, v3, Lj4/t;->a:[B

    invoke-virtual {v7, v3, v6, v5}, Ljava/util/zip/Inflater;->setInput([BII)V

    .line 3
    :goto_2
    iget-object v3, p0, Lj4/m;->i:Ljava/util/zip/Inflater;

    iget-object v5, v2, Lj4/t;->a:[B

    iget v6, v2, Lj4/t;->c:I

    invoke-virtual {v3, v5, v6, v4}, Ljava/util/zip/Inflater;->inflate([BII)I

    move-result v3

    .line 4
    iget v4, p0, Lj4/m;->f:I

    if-nez v4, :cond_4

    goto :goto_3

    :cond_4
    iget-object v5, p0, Lj4/m;->i:Ljava/util/zip/Inflater;

    invoke-virtual {v5}, Ljava/util/zip/Inflater;->getRemaining()I

    move-result v5

    sub-int/2addr v4, v5

    iget v5, p0, Lj4/m;->f:I

    sub-int/2addr v5, v4

    iput v5, p0, Lj4/m;->f:I

    iget-object v5, p0, Lj4/m;->h:Lj4/g;

    int-to-long v6, v4

    invoke-interface {v5, v6, v7}, Lj4/g;->a(J)V

    :goto_3
    if-lez v3, :cond_5

    .line 5
    iget v4, v2, Lj4/t;->c:I

    add-int/2addr v4, v3

    iput v4, v2, Lj4/t;->c:I

    .line 6
    iget-wide v4, p1, Lj4/e;->g:J

    int-to-long v2, v3

    add-long/2addr v4, v2

    .line 7
    iput-wide v4, p1, Lj4/e;->g:J

    goto :goto_5

    .line 8
    :cond_5
    iget v3, v2, Lj4/t;->b:I

    iget v4, v2, Lj4/t;->c:I

    if-ne v3, v4, :cond_6

    invoke-virtual {v2}, Lj4/t;->a()Lj4/t;

    move-result-object v3

    iput-object v3, p1, Lj4/e;->f:Lj4/t;

    invoke-static {v2}, Lj4/u;->b(Lj4/t;)V
    :try_end_0
    .catch Ljava/util/zip/DataFormatException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_6
    :goto_4
    move-wide v2, v0

    :goto_5
    cmp-long v4, v2, v0

    if-lez v4, :cond_7

    return-wide v2

    .line 9
    :cond_7
    iget-object v0, p0, Lj4/m;->i:Ljava/util/zip/Inflater;

    invoke-virtual {v0}, Ljava/util/zip/Inflater;->finished()Z

    move-result v0

    if-nez v0, :cond_a

    iget-object v0, p0, Lj4/m;->i:Ljava/util/zip/Inflater;

    invoke-virtual {v0}, Ljava/util/zip/Inflater;->needsDictionary()Z

    move-result v0

    if-eqz v0, :cond_8

    goto :goto_6

    :cond_8
    iget-object v0, p0, Lj4/m;->h:Lj4/g;

    invoke-interface {v0}, Lj4/g;->r()Z

    move-result v0

    if-nez v0, :cond_9

    goto/16 :goto_0

    :cond_9
    new-instance p1, Ljava/io/EOFException;

    const-string p2, "source exhausted prematurely"

    invoke-direct {p1, p2}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_a
    :goto_6
    const-wide/16 p1, -0x1

    return-wide p1

    :catch_0
    move-exception p1

    .line 10
    new-instance p2, Ljava/io/IOException;

    invoke-direct {p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    throw p2

    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "closed"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_c
    const-string p1, "byteCount < 0: "

    invoke-static {p1, p2, p3}, Landroidx/activity/result/a;->g(Ljava/lang/String;J)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method
