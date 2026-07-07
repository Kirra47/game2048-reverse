.class public final Ld4/b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc4/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld4/b$e;,
        Ld4/b$b;,
        Ld4/b$a;,
        Ld4/b$d;,
        Ld4/b$c;,
        Ld4/b$f;
    }
.end annotation


# instance fields
.field public a:I

.field public final b:Ld4/a;

.field public c:Lx3/r;

.field public final d:Lx3/v;

.field public final e:Lb4/i;

.field public final f:Lj4/g;

.field public final g:Lj4/f;


# direct methods
.method public constructor <init>(Lx3/v;Lb4/i;Lj4/g;Lj4/f;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld4/b;->d:Lx3/v;

    iput-object p2, p0, Ld4/b;->e:Lb4/i;

    iput-object p3, p0, Ld4/b;->f:Lj4/g;

    iput-object p4, p0, Ld4/b;->g:Lj4/f;

    new-instance p1, Ld4/a;

    invoke-direct {p1, p3}, Ld4/a;-><init>(Lj4/g;)V

    iput-object p1, p0, Ld4/b;->b:Ld4/a;

    return-void
.end method

.method public static final i(Ld4/b;Lj4/k;)V
    .locals 1

    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1
    iget-object p0, p1, Lj4/k;->e:Lj4/z;

    .line 2
    sget-object v0, Lj4/z;->d:Lj4/z;

    .line 3
    iput-object v0, p1, Lj4/k;->e:Lj4/z;

    .line 4
    invoke-virtual {p0}, Lj4/z;->a()Lj4/z;

    invoke-virtual {p0}, Lj4/z;->b()Lj4/z;

    return-void
.end method


# virtual methods
.method public a(Lx3/y;)Lj4/y;
    .locals 9

    invoke-static {p1}, Lc4/e;->a(Lx3/y;)Z

    move-result v0

    if-nez v0, :cond_0

    const-wide/16 v0, 0x0

    invoke-virtual {p0, v0, v1}, Ld4/b;->j(J)Lj4/y;

    move-result-object p1

    goto :goto_2

    :cond_0
    const/4 v0, 0x0

    const/4 v1, 0x2

    const-string v2, "Transfer-Encoding"

    .line 1
    invoke-static {p1, v2, v0, v1}, Lx3/y;->y(Lx3/y;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    const-string v2, "chunked"

    invoke-static {v2, v0, v1}, Lw3/g;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    const/4 v2, 0x5

    const-string v3, "state: "

    const/4 v4, 0x4

    if-eqz v0, :cond_3

    .line 2
    iget-object p1, p1, Lx3/y;->f:Lx3/x;

    .line 3
    iget-object p1, p1, Lx3/x;->b:Lx3/s;

    .line 4
    iget v0, p0, Ld4/b;->a:I

    if-ne v0, v4, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_2

    iput v2, p0, Ld4/b;->a:I

    new-instance v0, Ld4/b$c;

    invoke-direct {v0, p0, p1}, Ld4/b$c;-><init>(Ld4/b;Lx3/s;)V

    move-object p1, v0

    goto :goto_2

    :cond_2
    invoke-static {v3}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget v0, p0, Ld4/b;->a:I

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 5
    :cond_3
    invoke-static {p1}, Ly3/c;->k(Lx3/y;)J

    move-result-wide v5

    const-wide/16 v7, -0x1

    cmp-long p1, v5, v7

    if-eqz p1, :cond_4

    invoke-virtual {p0, v5, v6}, Ld4/b;->j(J)Lj4/y;

    move-result-object p1

    goto :goto_2

    .line 6
    :cond_4
    iget p1, p0, Ld4/b;->a:I

    if-ne p1, v4, :cond_5

    goto :goto_1

    :cond_5
    const/4 v1, 0x0

    :goto_1
    if-eqz v1, :cond_6

    iput v2, p0, Ld4/b;->a:I

    .line 7
    iget-object p1, p0, Ld4/b;->e:Lb4/i;

    .line 8
    invoke-virtual {p1}, Lb4/i;->l()V

    new-instance p1, Ld4/b$f;

    invoke-direct {p1, p0}, Ld4/b$f;-><init>(Ld4/b;)V

    :goto_2
    return-object p1

    :cond_6
    invoke-static {v3}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget v0, p0, Ld4/b;->a:I

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public b(Lx3/y;)J
    .locals 3

    invoke-static {p1}, Lc4/e;->a(Lx3/y;)Z

    move-result v0

    if-nez v0, :cond_0

    const-wide/16 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    const/4 v1, 0x2

    const-string v2, "Transfer-Encoding"

    .line 1
    invoke-static {p1, v2, v0, v1}, Lx3/y;->y(Lx3/y;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    const-string v2, "chunked"

    invoke-static {v2, v0, v1}, Lw3/g;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    const-wide/16 v0, -0x1

    goto :goto_0

    .line 2
    :cond_1
    invoke-static {p1}, Ly3/c;->k(Lx3/y;)J

    move-result-wide v0

    :goto_0
    return-wide v0
.end method

.method public c(Lx3/x;)V
    .locals 4

    .line 1
    iget-object v0, p0, Ld4/b;->e:Lb4/i;

    .line 2
    iget-object v0, v0, Lb4/i;->q:Lx3/b0;

    .line 3
    iget-object v0, v0, Lx3/b0;->b:Ljava/net/Proxy;

    .line 4
    invoke-virtual {v0}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    move-result-object v0

    const-string v1, "connection.route().proxy.type()"

    invoke-static {v0, v1}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    iget-object v2, p1, Lx3/x;->c:Ljava/lang/String;

    .line 7
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v2, 0x20

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 8
    iget-object v2, p1, Lx3/x;->b:Lx3/s;

    .line 9
    iget-boolean v3, v2, Lx3/s;->a:Z

    if-nez v3, :cond_0

    .line 10
    sget-object v3, Ljava/net/Proxy$Type;->HTTP:Ljava/net/Proxy$Type;

    if-ne v0, v3, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    .line 11
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    goto :goto_1

    .line 12
    :cond_1
    invoke-virtual {v2}, Lx3/s;->b()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2}, Lx3/s;->d()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v0, 0x3f

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 13
    :cond_2
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_1
    const-string v0, " HTTP/1.1"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "StringBuilder().apply(builderAction).toString()"

    invoke-static {v0, v1}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    iget-object p1, p1, Lx3/x;->d:Lx3/r;

    .line 15
    invoke-virtual {p0, p1, v0}, Ld4/b;->k(Lx3/r;Ljava/lang/String;)V

    return-void
.end method

.method public cancel()V
    .locals 1

    .line 1
    iget-object v0, p0, Ld4/b;->e:Lb4/i;

    .line 2
    iget-object v0, v0, Lb4/i;->b:Ljava/net/Socket;

    if-eqz v0, :cond_0

    invoke-static {v0}, Ly3/c;->e(Ljava/net/Socket;)V

    :cond_0
    return-void
.end method

.method public d()V
    .locals 1

    iget-object v0, p0, Ld4/b;->g:Lj4/f;

    invoke-interface {v0}, Lj4/f;->flush()V

    return-void
.end method

.method public e(Lx3/x;J)Lj4/w;
    .locals 5

    .line 1
    iget-object p1, p1, Lx3/x;->d:Lx3/r;

    const-string v0, "Transfer-Encoding"

    invoke-virtual {p1, v0}, Lx3/r;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x1

    const-string v1, "chunked"

    .line 2
    invoke-static {v1, p1, v0}, Lw3/g;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result p1

    const/4 v1, 0x2

    const-string v2, "state: "

    if-eqz p1, :cond_2

    .line 3
    iget p1, p0, Ld4/b;->a:I

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    iput v1, p0, Ld4/b;->a:I

    new-instance p1, Ld4/b$b;

    invoke-direct {p1, p0}, Ld4/b$b;-><init>(Ld4/b;)V

    goto :goto_2

    :cond_1
    invoke-static {v2}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget p2, p0, Ld4/b;->a:I

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_2
    const-wide/16 v3, -0x1

    cmp-long p1, p2, v3

    if-eqz p1, :cond_5

    .line 4
    iget p1, p0, Ld4/b;->a:I

    if-ne p1, v0, :cond_3

    goto :goto_1

    :cond_3
    const/4 v0, 0x0

    :goto_1
    if-eqz v0, :cond_4

    iput v1, p0, Ld4/b;->a:I

    new-instance p1, Ld4/b$e;

    invoke-direct {p1, p0}, Ld4/b$e;-><init>(Ld4/b;)V

    :goto_2
    return-object p1

    :cond_4
    invoke-static {v2}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget p2, p0, Ld4/b;->a:I

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 5
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Cannot stream a request body without chunked encoding or a known content length!"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public f()V
    .locals 1

    iget-object v0, p0, Ld4/b;->g:Lj4/f;

    invoke-interface {v0}, Lj4/f;->flush()V

    return-void
.end method

.method public g(Z)Lx3/y$a;
    .locals 4

    iget v0, p0, Ld4/b;->a:I

    const/4 v1, 0x3

    const/4 v2, 0x1

    if-eq v0, v2, :cond_1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :cond_1
    :goto_0
    if-eqz v2, :cond_4

    :try_start_0
    iget-object v0, p0, Ld4/b;->b:Ld4/a;

    invoke-virtual {v0}, Ld4/a;->b()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lc4/i;->a(Ljava/lang/String;)Lc4/i;

    move-result-object v0

    new-instance v2, Lx3/y$a;

    invoke-direct {v2}, Lx3/y$a;-><init>()V

    iget-object v3, v0, Lc4/i;->a:Lx3/w;

    invoke-virtual {v2, v3}, Lx3/y$a;->f(Lx3/w;)Lx3/y$a;

    iget v3, v0, Lc4/i;->b:I

    .line 1
    iput v3, v2, Lx3/y$a;->c:I

    .line 2
    iget-object v3, v0, Lc4/i;->c:Ljava/lang/String;

    invoke-virtual {v2, v3}, Lx3/y$a;->e(Ljava/lang/String;)Lx3/y$a;

    iget-object v3, p0, Ld4/b;->b:Ld4/a;

    invoke-virtual {v3}, Ld4/a;->a()Lx3/r;

    move-result-object v3

    invoke-virtual {v2, v3}, Lx3/y$a;->d(Lx3/r;)Lx3/y$a;

    const/16 v3, 0x64

    if-eqz p1, :cond_2

    iget p1, v0, Lc4/i;->b:I

    if-ne p1, v3, :cond_2

    const/4 v2, 0x0

    goto :goto_1

    :cond_2
    iget p1, v0, Lc4/i;->b:I

    if-ne p1, v3, :cond_3

    iput v1, p0, Ld4/b;->a:I

    goto :goto_1

    :cond_3
    const/4 p1, 0x4

    iput p1, p0, Ld4/b;->a:I
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    :goto_1
    return-object v2

    :catch_0
    move-exception p1

    .line 3
    iget-object v0, p0, Ld4/b;->e:Lb4/i;

    .line 4
    iget-object v0, v0, Lb4/i;->q:Lx3/b0;

    .line 5
    iget-object v0, v0, Lx3/b0;->a:Lx3/a;

    .line 6
    iget-object v0, v0, Lx3/a;->a:Lx3/s;

    .line 7
    invoke-virtual {v0}, Lx3/s;->f()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/io/IOException;

    const-string v2, "unexpected end of stream on "

    invoke-static {v2, v0}, Landroidx/activity/result/a;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    :cond_4
    const-string p1, "state: "

    invoke-static {p1}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget v0, p0, Ld4/b;->a:I

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public h()Lb4/i;
    .locals 1

    iget-object v0, p0, Ld4/b;->e:Lb4/i;

    return-object v0
.end method

.method public final j(J)Lj4/y;
    .locals 2

    iget v0, p0, Ld4/b;->a:I

    const/4 v1, 0x4

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    const/4 v0, 0x5

    iput v0, p0, Ld4/b;->a:I

    new-instance v0, Ld4/b$d;

    invoke-direct {v0, p0, p1, p2}, Ld4/b$d;-><init>(Ld4/b;J)V

    return-object v0

    :cond_1
    const-string p1, "state: "

    invoke-static {p1}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget p2, p0, Ld4/b;->a:I

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final k(Lx3/r;Ljava/lang/String;)V
    .locals 5

    const-string v0, "headers"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "requestLine"

    invoke-static {p2, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, Ld4/b;->a:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    iget-object v0, p0, Ld4/b;->g:Lj4/f;

    invoke-interface {v0, p2}, Lj4/f;->q(Ljava/lang/String;)Lj4/f;

    move-result-object p2

    const-string v0, "\r\n"

    invoke-interface {p2, v0}, Lj4/f;->q(Ljava/lang/String;)Lj4/f;

    invoke-virtual {p1}, Lx3/r;->size()I

    move-result p2

    :goto_1
    if-ge v1, p2, :cond_1

    iget-object v3, p0, Ld4/b;->g:Lj4/f;

    invoke-virtual {p1, v1}, Lx3/r;->b(I)Ljava/lang/String;

    move-result-object v4

    invoke-interface {v3, v4}, Lj4/f;->q(Ljava/lang/String;)Lj4/f;

    move-result-object v3

    const-string v4, ": "

    invoke-interface {v3, v4}, Lj4/f;->q(Ljava/lang/String;)Lj4/f;

    move-result-object v3

    invoke-virtual {p1, v1}, Lx3/r;->d(I)Ljava/lang/String;

    move-result-object v4

    invoke-interface {v3, v4}, Lj4/f;->q(Ljava/lang/String;)Lj4/f;

    move-result-object v3

    invoke-interface {v3, v0}, Lj4/f;->q(Ljava/lang/String;)Lj4/f;

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    iget-object p1, p0, Ld4/b;->g:Lj4/f;

    invoke-interface {p1, v0}, Lj4/f;->q(Ljava/lang/String;)Lj4/f;

    iput v2, p0, Ld4/b;->a:I

    return-void

    :cond_2
    const-string p1, "state: "

    invoke-static {p1}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    iget p2, p0, Ld4/b;->a:I

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2
.end method
