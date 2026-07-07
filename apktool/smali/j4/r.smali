.class public final Lj4/r;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lj4/f;


# instance fields
.field public final f:Lj4/e;

.field public g:Z

.field public final h:Lj4/w;


# direct methods
.method public constructor <init>(Lj4/w;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj4/r;->h:Lj4/w;

    new-instance p1, Lj4/e;

    invoke-direct {p1}, Lj4/e;-><init>()V

    iput-object p1, p0, Lj4/r;->f:Lj4/e;

    return-void
.end method


# virtual methods
.method public b()Lj4/e;
    .locals 1

    iget-object v0, p0, Lj4/r;->f:Lj4/e;

    return-object v0
.end method

.method public c()Lj4/z;
    .locals 1

    iget-object v0, p0, Lj4/r;->h:Lj4/w;

    invoke-interface {v0}, Lj4/w;->c()Lj4/z;

    move-result-object v0

    return-object v0
.end method

.method public close()V
    .locals 7

    iget-boolean v0, p0, Lj4/r;->g:Z

    if-eqz v0, :cond_0

    goto :goto_2

    :cond_0
    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, Lj4/r;->f:Lj4/e;

    .line 1
    iget-wide v2, v1, Lj4/e;->g:J

    const-wide/16 v4, 0x0

    cmp-long v6, v2, v4

    if-lez v6, :cond_1

    .line 2
    iget-object v4, p0, Lj4/r;->h:Lj4/w;

    invoke-interface {v4, v1, v2, v3}, Lj4/w;->w(Lj4/e;J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    :cond_1
    :goto_0
    :try_start_1
    iget-object v1, p0, Lj4/r;->h:Lj4/w;

    invoke-interface {v1}, Lj4/w;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v1

    if-nez v0, :cond_2

    move-object v0, v1

    :cond_2
    :goto_1
    const/4 v1, 0x1

    iput-boolean v1, p0, Lj4/r;->g:Z

    if-nez v0, :cond_3

    :goto_2
    return-void

    :cond_3
    throw v0
.end method

.method public d([B)Lj4/f;
    .locals 1

    iget-boolean v0, p0, Lj4/r;->g:Z

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_0

    iget-object v0, p0, Lj4/r;->f:Lj4/e;

    invoke-virtual {v0, p1}, Lj4/e;->J([B)Lj4/e;

    invoke-virtual {p0}, Lj4/r;->y()Lj4/f;

    return-object p0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "closed"

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public e(J)Lj4/f;
    .locals 1

    iget-boolean v0, p0, Lj4/r;->g:Z

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_0

    iget-object v0, p0, Lj4/r;->f:Lj4/e;

    invoke-virtual {v0, p1, p2}, Lj4/e;->N(J)Lj4/e;

    invoke-virtual {p0}, Lj4/r;->y()Lj4/f;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "closed"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public flush()V
    .locals 6

    iget-boolean v0, p0, Lj4/r;->g:Z

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_1

    iget-object v0, p0, Lj4/r;->f:Lj4/e;

    .line 1
    iget-wide v1, v0, Lj4/e;->g:J

    const-wide/16 v3, 0x0

    cmp-long v5, v1, v3

    if-lez v5, :cond_0

    .line 2
    iget-object v3, p0, Lj4/r;->h:Lj4/w;

    invoke-interface {v3, v0, v1, v2}, Lj4/w;->w(Lj4/e;J)V

    :cond_0
    iget-object v0, p0, Lj4/r;->h:Lj4/w;

    invoke-interface {v0}, Lj4/w;->flush()V

    return-void

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "closed"

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public isOpen()Z
    .locals 1

    iget-boolean v0, p0, Lj4/r;->g:Z

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public j(I)Lj4/f;
    .locals 1

    iget-boolean v0, p0, Lj4/r;->g:Z

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_0

    iget-object v0, p0, Lj4/r;->f:Lj4/e;

    invoke-virtual {v0, p1}, Lj4/e;->P(I)Lj4/e;

    invoke-virtual {p0}, Lj4/r;->y()Lj4/f;

    return-object p0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "closed"

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public l(I)Lj4/f;
    .locals 1

    iget-boolean v0, p0, Lj4/r;->g:Z

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_0

    iget-object v0, p0, Lj4/r;->f:Lj4/e;

    invoke-virtual {v0, p1}, Lj4/e;->O(I)Lj4/e;

    invoke-virtual {p0}, Lj4/r;->y()Lj4/f;

    return-object p0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "closed"

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public n(Lj4/h;)Lj4/f;
    .locals 1

    const-string v0, "byteString"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, Lj4/r;->g:Z

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_0

    iget-object v0, p0, Lj4/r;->f:Lj4/e;

    invoke-virtual {v0, p1}, Lj4/e;->I(Lj4/h;)Lj4/e;

    invoke-virtual {p0}, Lj4/r;->y()Lj4/f;

    return-object p0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "closed"

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public q(Ljava/lang/String;)Lj4/f;
    .locals 1

    const-string v0, "string"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, Lj4/r;->g:Z

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_0

    iget-object v0, p0, Lj4/r;->f:Lj4/e;

    invoke-virtual {v0, p1}, Lj4/e;->Q(Ljava/lang/String;)Lj4/e;

    invoke-virtual {p0}, Lj4/r;->y()Lj4/f;

    return-object p0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "closed"

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public s(I)Lj4/f;
    .locals 1

    iget-boolean v0, p0, Lj4/r;->g:Z

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_0

    iget-object v0, p0, Lj4/r;->f:Lj4/e;

    invoke-virtual {v0, p1}, Lj4/e;->M(I)Lj4/e;

    invoke-virtual {p0}, Lj4/r;->y()Lj4/f;

    return-object p0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "closed"

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    const-string v0, "buffer("

    invoke-static {v0}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Lj4/r;->h:Lj4/w;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public w(Lj4/e;J)V
    .locals 1

    const-string v0, "source"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, Lj4/r;->g:Z

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_0

    iget-object v0, p0, Lj4/r;->f:Lj4/e;

    invoke-virtual {v0, p1, p2, p3}, Lj4/e;->w(Lj4/e;J)V

    invoke-virtual {p0}, Lj4/r;->y()Lj4/f;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "closed"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public write(Ljava/nio/ByteBuffer;)I
    .locals 1

    const-string v0, "source"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, Lj4/r;->g:Z

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_0

    iget-object v0, p0, Lj4/r;->f:Lj4/e;

    invoke-virtual {v0, p1}, Lj4/e;->write(Ljava/nio/ByteBuffer;)I

    move-result p1

    invoke-virtual {p0}, Lj4/r;->y()Lj4/f;

    return p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "closed"

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public y()Lj4/f;
    .locals 7

    iget-boolean v0, p0, Lj4/r;->g:Z

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_3

    iget-object v0, p0, Lj4/r;->f:Lj4/e;

    .line 1
    iget-wide v1, v0, Lj4/e;->g:J

    const-wide/16 v3, 0x0

    cmp-long v5, v1, v3

    if-nez v5, :cond_0

    move-wide v1, v3

    goto :goto_0

    .line 2
    :cond_0
    iget-object v0, v0, Lj4/e;->f:Lj4/t;

    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    iget-object v0, v0, Lj4/t;->g:Lj4/t;

    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    iget v5, v0, Lj4/t;->c:I

    const/16 v6, 0x2000

    if-ge v5, v6, :cond_1

    iget-boolean v6, v0, Lj4/t;->e:Z

    if-eqz v6, :cond_1

    iget v0, v0, Lj4/t;->b:I

    sub-int/2addr v5, v0

    int-to-long v5, v5

    sub-long/2addr v1, v5

    :cond_1
    :goto_0
    cmp-long v0, v1, v3

    if-lez v0, :cond_2

    .line 3
    iget-object v0, p0, Lj4/r;->h:Lj4/w;

    iget-object v3, p0, Lj4/r;->f:Lj4/e;

    invoke-interface {v0, v3, v1, v2}, Lj4/w;->w(Lj4/e;J)V

    :cond_2
    return-object p0

    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "closed"

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
