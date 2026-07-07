.class public final Lc4/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lx3/t;


# instance fields
.field public final a:Lx3/l;


# direct methods
.method public constructor <init>(Lx3/l;)V
    .locals 1

    const-string v0, "cookieJar"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc4/a;->a:Lx3/l;

    return-void
.end method


# virtual methods
.method public a(Lx3/t$a;)Lx3/y;
    .locals 25

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, Lc4/f;

    .line 1
    iget-object v3, v1, Lc4/f;->f:Lx3/x;

    .line 2
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    new-instance v2, Lx3/x$a;

    invoke-direct {v2, v3}, Lx3/x$a;-><init>(Lx3/x;)V

    .line 4
    iget-object v4, v3, Lx3/x;->e:Landroidx/activity/result/d;

    const-string v5, "Content-Type"

    const-wide/16 v6, -0x1

    const-string v8, "Content-Length"

    if-eqz v4, :cond_2

    .line 5
    invoke-virtual {v4}, Landroidx/activity/result/d;->k()Lx3/u;

    move-result-object v9

    if-eqz v9, :cond_0

    .line 6
    iget-object v9, v9, Lx3/u;->a:Ljava/lang/String;

    .line 7
    invoke-virtual {v2, v5, v9}, Lx3/x$a;->b(Ljava/lang/String;Ljava/lang/String;)Lx3/x$a;

    :cond_0
    invoke-virtual {v4}, Landroidx/activity/result/d;->j()J

    move-result-wide v9

    const-string v4, "Transfer-Encoding"

    cmp-long v11, v9, v6

    if-eqz v11, :cond_1

    invoke-static {v9, v10}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v2, v8, v9}, Lx3/x$a;->b(Ljava/lang/String;Ljava/lang/String;)Lx3/x$a;

    .line 8
    iget-object v9, v2, Lx3/x$a;->c:Lx3/r$a;

    invoke-virtual {v9, v4}, Lx3/r$a;->c(Ljava/lang/String;)Lx3/r$a;

    goto :goto_0

    :cond_1
    const-string v9, "chunked"

    .line 9
    invoke-virtual {v2, v4, v9}, Lx3/x$a;->b(Ljava/lang/String;Ljava/lang/String;)Lx3/x$a;

    .line 10
    iget-object v4, v2, Lx3/x$a;->c:Lx3/r$a;

    invoke-virtual {v4, v8}, Lx3/r$a;->c(Ljava/lang/String;)Lx3/r$a;

    :cond_2
    :goto_0
    const-string v4, "Host"

    .line 11
    iget-object v9, v3, Lx3/x;->d:Lx3/r;

    invoke-virtual {v9, v4}, Lx3/r;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const/4 v10, 0x0

    if-nez v9, :cond_3

    .line 12
    iget-object v9, v3, Lx3/x;->b:Lx3/s;

    .line 13
    invoke-static {v9, v10}, Ly3/c;->w(Lx3/s;Z)Ljava/lang/String;

    move-result-object v9

    .line 14
    invoke-virtual {v2, v4, v9}, Lx3/x$a;->b(Ljava/lang/String;Ljava/lang/String;)Lx3/x$a;

    :cond_3
    const-string v4, "Connection"

    .line 15
    iget-object v9, v3, Lx3/x;->d:Lx3/r;

    invoke-virtual {v9, v4}, Lx3/r;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-nez v9, :cond_4

    const-string v9, "Keep-Alive"

    .line 16
    invoke-virtual {v2, v4, v9}, Lx3/x$a;->b(Ljava/lang/String;Ljava/lang/String;)Lx3/x$a;

    :cond_4
    const-string v4, "Accept-Encoding"

    .line 17
    iget-object v9, v3, Lx3/x;->d:Lx3/r;

    invoke-virtual {v9, v4}, Lx3/r;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const-string v11, "gzip"

    const/4 v12, 0x1

    if-nez v9, :cond_5

    iget-object v9, v3, Lx3/x;->d:Lx3/r;

    const-string v13, "Range"

    invoke-virtual {v9, v13}, Lx3/r;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-nez v9, :cond_5

    .line 18
    invoke-virtual {v2, v4, v11}, Lx3/x$a;->b(Ljava/lang/String;Ljava/lang/String;)Lx3/x$a;

    const/4 v4, 0x1

    goto :goto_1

    :cond_5
    const/4 v4, 0x0

    :goto_1
    iget-object v9, v0, Lc4/a;->a:Lx3/l;

    .line 19
    iget-object v13, v3, Lx3/x;->b:Lx3/s;

    .line 20
    invoke-interface {v9, v13}, Lx3/l;->i(Lx3/s;)Ljava/util/List;

    move-result-object v9

    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    move-result v13

    xor-int/2addr v13, v12

    const/4 v14, 0x0

    if-eqz v13, :cond_9

    .line 21
    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    const/4 v15, 0x0

    :goto_2
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_8

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    add-int/lit8 v17, v15, 0x1

    if-ltz v15, :cond_7

    move-object/from16 v10, v16

    check-cast v10, Lx3/k;

    if-lez v15, :cond_6

    const-string v15, "; "

    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    :cond_6
    iget-object v15, v10, Lx3/k;->a:Ljava/lang/String;

    .line 23
    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v15, 0x3d

    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 24
    iget-object v10, v10, Lx3/k;->b:Ljava/lang/String;

    .line 25
    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v15, v17

    const/4 v10, 0x0

    goto :goto_2

    :cond_7
    invoke-static {}, Ls/d;->e0()V

    throw v14

    :cond_8
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    const-string v10, "StringBuilder().apply(builderAction).toString()"

    invoke-static {v9, v10}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "Cookie"

    .line 26
    invoke-virtual {v2, v10, v9}, Lx3/x$a;->b(Ljava/lang/String;Ljava/lang/String;)Lx3/x$a;

    :cond_9
    const-string v9, "User-Agent"

    .line 27
    iget-object v10, v3, Lx3/x;->d:Lx3/r;

    invoke-virtual {v10, v9}, Lx3/r;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    if-nez v10, :cond_a

    const-string v10, "okhttp/4.9.0"

    .line 28
    invoke-virtual {v2, v9, v10}, Lx3/x$a;->b(Ljava/lang/String;Ljava/lang/String;)Lx3/x$a;

    :cond_a
    invoke-virtual {v2}, Lx3/x$a;->a()Lx3/x;

    move-result-object v2

    invoke-virtual {v1, v2}, Lc4/f;->b(Lx3/x;)Lx3/y;

    move-result-object v1

    iget-object v2, v0, Lc4/a;->a:Lx3/l;

    .line 29
    iget-object v9, v3, Lx3/x;->b:Lx3/s;

    .line 30
    iget-object v10, v1, Lx3/y;->k:Lx3/r;

    .line 31
    invoke-static {v2, v9, v10}, Lc4/e;->b(Lx3/l;Lx3/s;Lx3/r;)V

    .line 32
    iget-object v9, v1, Lx3/y;->g:Lx3/w;

    .line 33
    iget v10, v1, Lx3/y;->i:I

    .line 34
    iget-object v13, v1, Lx3/y;->h:Ljava/lang/String;

    .line 35
    iget-object v15, v1, Lx3/y;->j:Lx3/q;

    .line 36
    iget-object v2, v1, Lx3/y;->k:Lx3/r;

    .line 37
    invoke-virtual {v2}, Lx3/r;->c()Lx3/r$a;

    move-result-object v2

    .line 38
    iget-object v6, v1, Lx3/y;->l:Lx3/a0;

    .line 39
    iget-object v7, v1, Lx3/y;->m:Lx3/y;

    .line 40
    iget-object v12, v1, Lx3/y;->n:Lx3/y;

    .line 41
    iget-object v14, v1, Lx3/y;->o:Lx3/y;

    move-object/from16 v19, v14

    move-object/from16 v18, v15

    .line 42
    iget-wide v14, v1, Lx3/y;->p:J

    move-wide/from16 v20, v14

    .line 43
    iget-wide v14, v1, Lx3/y;->q:J

    .line 44
    iget-object v0, v1, Lx3/y;->r:Lb4/c;

    if-eqz v4, :cond_c

    const-string v4, "Content-Encoding"

    move-object/from16 v22, v2

    const/4 v2, 0x2

    move-object/from16 v23, v6

    move-object/from16 v24, v7

    const/4 v6, 0x0

    .line 45
    invoke-static {v1, v4, v6, v2}, Lx3/y;->y(Lx3/y;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v7

    const/4 v6, 0x1

    invoke-static {v11, v7, v6}, Lw3/g;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v7

    if-eqz v7, :cond_b

    invoke-static {v1}, Lc4/e;->a(Lx3/y;)Z

    move-result v7

    if-eqz v7, :cond_b

    .line 46
    iget-object v7, v1, Lx3/y;->l:Lx3/a0;

    if-eqz v7, :cond_b

    .line 47
    new-instance v11, Lj4/l;

    invoke-virtual {v7}, Lx3/a0;->B()Lj4/g;

    move-result-object v7

    invoke-direct {v11, v7}, Lj4/l;-><init>(Lj4/y;)V

    .line 48
    iget-object v7, v1, Lx3/y;->k:Lx3/r;

    .line 49
    invoke-virtual {v7}, Lx3/r;->c()Lx3/r$a;

    move-result-object v7

    invoke-virtual {v7, v4}, Lx3/r$a;->c(Ljava/lang/String;)Lx3/r$a;

    invoke-virtual {v7, v8}, Lx3/r$a;->c(Ljava/lang/String;)Lx3/r$a;

    invoke-virtual {v7}, Lx3/r$a;->b()Lx3/r;

    move-result-object v4

    .line 50
    invoke-virtual {v4}, Lx3/r;->c()Lx3/r$a;

    move-result-object v4

    const/4 v7, 0x0

    .line 51
    invoke-static {v1, v5, v7, v2}, Lx3/y;->y(Lx3/y;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lc4/g;

    .line 52
    new-instance v5, Lj4/s;

    invoke-direct {v5, v11}, Lj4/s;-><init>(Lj4/y;)V

    const-wide/16 v7, -0x1

    .line 53
    invoke-direct {v2, v1, v7, v8, v5}, Lc4/g;-><init>(Ljava/lang/String;JLj4/g;)V

    move-object/from16 v23, v2

    move-object v2, v4

    goto :goto_3

    :cond_b
    move-object/from16 v2, v22

    goto :goto_3

    :cond_c
    move-object/from16 v22, v2

    move-object/from16 v23, v6

    move-object/from16 v24, v7

    const/4 v6, 0x1

    :goto_3
    if-ltz v10, :cond_d

    goto :goto_4

    :cond_d
    const/4 v6, 0x0

    :goto_4
    if-eqz v6, :cond_10

    if-eqz v9, :cond_f

    if-eqz v13, :cond_e

    .line 54
    invoke-virtual {v2}, Lx3/r$a;->b()Lx3/r;

    move-result-object v8

    new-instance v1, Lx3/y;

    move-object v2, v1

    move-object v4, v9

    move-object v5, v13

    move v6, v10

    move-object/from16 v10, v24

    move-object/from16 v7, v18

    move-object/from16 v9, v23

    move-object v11, v12

    move-object/from16 v12, v19

    move-wide v15, v14

    move-wide/from16 v13, v20

    move-object/from16 v17, v0

    invoke-direct/range {v2 .. v17}, Lx3/y;-><init>(Lx3/x;Lx3/w;Ljava/lang/String;ILx3/q;Lx3/r;Lx3/a0;Lx3/y;Lx3/y;Lx3/y;JJLb4/c;)V

    return-object v1

    :cond_e
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "message == null"

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_f
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "protocol == null"

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_10
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "code < 0: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
.end method
