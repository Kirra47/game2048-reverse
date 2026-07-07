.class public final Lc4/b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lx3/t;


# instance fields
.field public final a:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lc4/b;->a:Z

    return-void
.end method


# virtual methods
.method public a(Lx3/t$a;)Lx3/y;
    .locals 27

    const-string v1, "call"

    move-object/from16 v0, p1

    check-cast v0, Lc4/f;

    .line 1
    iget-object v2, v0, Lc4/f;->e:Lb4/c;

    .line 2
    invoke-static {v2}, Ls/d;->x(Ljava/lang/Object;)V

    .line 3
    iget-object v0, v0, Lc4/f;->f:Lx3/x;

    .line 4
    iget-object v3, v0, Lx3/x;->e:Landroidx/activity/result/d;

    .line 5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    .line 6
    :try_start_0
    iget-object v6, v2, Lb4/c;->d:Lx3/o;

    iget-object v7, v2, Lb4/c;->c:Lb4/e;

    invoke-static {v6}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    invoke-static {v7, v1}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v6, v2, Lb4/c;->f:Lc4/d;

    invoke-interface {v6, v0}, Lc4/d;->c(Lx3/x;)V

    iget-object v6, v2, Lb4/c;->d:Lx3/o;

    iget-object v7, v2, Lb4/c;->c:Lb4/e;

    invoke-static {v6}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    invoke-static {v7, v1}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_3

    .line 10
    iget-object v6, v0, Lx3/x;->c:Ljava/lang/String;

    .line 11
    invoke-static {v6}, Ls/d;->X(Ljava/lang/String;)Z

    move-result v6

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x1

    if-eqz v6, :cond_3

    if-eqz v3, :cond_3

    .line 12
    iget-object v6, v0, Lx3/x;->d:Lx3/r;

    const-string v10, "Expect"

    invoke-virtual {v6, v10}, Lx3/r;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v10, "100-continue"

    .line 13
    invoke-static {v10, v6, v9}, Lw3/g;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v6

    if-eqz v6, :cond_0

    .line 14
    :try_start_1
    iget-object v6, v2, Lb4/c;->f:Lc4/d;

    invoke-interface {v6}, Lc4/d;->f()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 15
    invoke-virtual {v2, v9}, Lb4/c;->c(Z)Lx3/y$a;

    move-result-object v6

    invoke-virtual {v2}, Lb4/c;->d()V

    const/4 v10, 0x0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 16
    iget-object v3, v2, Lb4/c;->d:Lx3/o;

    iget-object v4, v2, Lb4/c;->c:Lb4/e;

    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    invoke-static {v4, v1}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    invoke-virtual {v2, v0}, Lb4/c;->e(Ljava/io/IOException;)V

    throw v0

    :cond_0
    const/4 v10, 0x1

    move-object v6, v7

    :goto_0
    if-nez v6, :cond_1

    .line 19
    invoke-virtual {v2, v0, v8}, Lb4/c;->b(Lx3/x;Z)Lj4/w;

    move-result-object v7

    invoke-static {v7}, Ls/d;->r(Lj4/w;)Lj4/f;

    move-result-object v7

    invoke-virtual {v3, v7}, Landroidx/activity/result/d;->s(Lj4/f;)V

    check-cast v7, Lj4/r;

    invoke-virtual {v7}, Lj4/r;->close()V

    goto :goto_1

    .line 20
    :cond_1
    iget-object v3, v2, Lb4/c;->c:Lb4/e;

    invoke-virtual {v3, v2, v9, v8, v7}, Lb4/e;->g(Lb4/c;ZZLjava/io/IOException;)Ljava/io/IOException;

    .line 21
    iget-object v3, v2, Lb4/c;->b:Lb4/i;

    .line 22
    invoke-virtual {v3}, Lb4/i;->j()Z

    move-result v3

    if-nez v3, :cond_2

    .line 23
    iget-object v3, v2, Lb4/c;->f:Lc4/d;

    invoke-interface {v3}, Lc4/d;->h()Lb4/i;

    move-result-object v3

    invoke-virtual {v3}, Lb4/i;->l()V

    :cond_2
    :goto_1
    move-object v7, v6

    goto :goto_2

    .line 24
    :cond_3
    iget-object v3, v2, Lb4/c;->c:Lb4/e;

    invoke-virtual {v3, v2, v9, v8, v7}, Lb4/e;->g(Lb4/c;ZZLjava/io/IOException;)Ljava/io/IOException;

    const/4 v10, 0x1

    .line 25
    :goto_2
    :try_start_2
    iget-object v3, v2, Lb4/c;->f:Lc4/d;

    invoke-interface {v3}, Lc4/d;->d()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    if-nez v7, :cond_4

    .line 26
    invoke-virtual {v2, v8}, Lb4/c;->c(Z)Lx3/y$a;

    move-result-object v7

    invoke-static {v7}, Ls/d;->x(Ljava/lang/Object;)V

    if-eqz v10, :cond_4

    invoke-virtual {v2}, Lb4/c;->d()V

    const/4 v10, 0x0

    :cond_4
    invoke-virtual {v7, v0}, Lx3/y$a;->g(Lx3/x;)Lx3/y$a;

    .line 27
    iget-object v3, v2, Lb4/c;->b:Lb4/i;

    .line 28
    iget-object v3, v3, Lb4/i;->d:Lx3/q;

    .line 29
    iput-object v3, v7, Lx3/y$a;->e:Lx3/q;

    .line 30
    iput-wide v4, v7, Lx3/y$a;->k:J

    .line 31
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11

    .line 32
    iput-wide v11, v7, Lx3/y$a;->l:J

    .line 33
    invoke-virtual {v7}, Lx3/y$a;->a()Lx3/y;

    move-result-object v3

    .line 34
    iget v6, v3, Lx3/y;->i:I

    const/16 v7, 0x64

    if-ne v6, v7, :cond_6

    .line 35
    invoke-virtual {v2, v8}, Lb4/c;->c(Z)Lx3/y$a;

    move-result-object v3

    invoke-static {v3}, Ls/d;->x(Ljava/lang/Object;)V

    if-eqz v10, :cond_5

    invoke-virtual {v2}, Lb4/c;->d()V

    :cond_5
    invoke-virtual {v3, v0}, Lx3/y$a;->g(Lx3/x;)Lx3/y$a;

    .line 36
    iget-object v0, v2, Lb4/c;->b:Lb4/i;

    .line 37
    iget-object v0, v0, Lb4/i;->d:Lx3/q;

    .line 38
    iput-object v0, v3, Lx3/y$a;->e:Lx3/q;

    .line 39
    iput-wide v4, v3, Lx3/y$a;->k:J

    .line 40
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    .line 41
    iput-wide v4, v3, Lx3/y$a;->l:J

    .line 42
    invoke-virtual {v3}, Lx3/y$a;->a()Lx3/y;

    move-result-object v3

    .line 43
    iget v6, v3, Lx3/y;->i:I

    .line 44
    :cond_6
    iget-object v0, v2, Lb4/c;->d:Lx3/o;

    iget-object v4, v2, Lb4/c;->c:Lb4/e;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    invoke-static {v4, v1}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v4, p0

    .line 46
    iget-boolean v0, v4, Lc4/b;->a:Z

    const-string v5, "message == null"

    const-string v7, "protocol == null"

    const-string v8, "request == null"

    const-string v9, "code < 0: "

    if-eqz v0, :cond_c

    const/16 v0, 0x65

    if-ne v6, v0, :cond_c

    .line 47
    iget-object v11, v3, Lx3/y;->f:Lx3/x;

    .line 48
    iget-object v12, v3, Lx3/y;->g:Lx3/w;

    .line 49
    iget v14, v3, Lx3/y;->i:I

    .line 50
    iget-object v13, v3, Lx3/y;->h:Ljava/lang/String;

    .line 51
    iget-object v15, v3, Lx3/y;->j:Lx3/q;

    .line 52
    iget-object v0, v3, Lx3/y;->k:Lx3/r;

    .line 53
    invoke-virtual {v0}, Lx3/r;->c()Lx3/r$a;

    move-result-object v0

    .line 54
    iget-object v1, v3, Lx3/y;->m:Lx3/y;

    .line 55
    iget-object v10, v3, Lx3/y;->n:Lx3/y;

    .line 56
    iget-object v4, v3, Lx3/y;->o:Lx3/y;

    move-object/from16 p1, v8

    move-object/from16 v16, v9

    .line 57
    iget-wide v8, v3, Lx3/y;->p:J

    move/from16 v26, v6

    move-object/from16 v17, v7

    .line 58
    iget-wide v6, v3, Lx3/y;->q:J

    .line 59
    iget-object v3, v3, Lx3/y;->r:Lb4/c;

    .line 60
    sget-object v18, Ly3/c;->c:Lx3/a0;

    if-ltz v14, :cond_7

    const/16 v19, 0x1

    goto :goto_3

    :cond_7
    const/16 v19, 0x0

    :goto_3
    if-eqz v19, :cond_b

    if-eqz v11, :cond_a

    if-eqz v12, :cond_9

    if-eqz v13, :cond_8

    .line 61
    invoke-virtual {v0}, Lx3/r$a;->b()Lx3/r;

    move-result-object v16

    new-instance v0, Lx3/y;

    move-object v5, v10

    move-object v10, v0

    move-object/from16 v17, v18

    move-object/from16 v18, v1

    move-object/from16 v19, v5

    move-object/from16 v20, v4

    move-wide/from16 v21, v8

    move-wide/from16 v23, v6

    move-object/from16 v25, v3

    invoke-direct/range {v10 .. v25}, Lx3/y;-><init>(Lx3/x;Lx3/w;Ljava/lang/String;ILx3/q;Lx3/r;Lx3/a0;Lx3/y;Lx3/y;Lx3/y;JJLb4/c;)V

    goto/16 :goto_5

    :cond_8
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_9
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_a
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_b
    move-object/from16 v0, v16

    invoke-static {v0, v14}, Landroidx/activity/result/a;->f(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_c
    move/from16 v26, v6

    move-object/from16 v17, v7

    move-object/from16 p1, v8

    move-object v0, v9

    .line 62
    iget-object v4, v3, Lx3/y;->f:Lx3/x;

    .line 63
    iget-object v6, v3, Lx3/y;->g:Lx3/w;

    .line 64
    iget v7, v3, Lx3/y;->i:I

    .line 65
    iget-object v8, v3, Lx3/y;->h:Ljava/lang/String;

    .line 66
    iget-object v9, v3, Lx3/y;->j:Lx3/q;

    .line 67
    iget-object v10, v3, Lx3/y;->k:Lx3/r;

    .line 68
    invoke-virtual {v10}, Lx3/r;->c()Lx3/r$a;

    move-result-object v10

    .line 69
    iget-object v11, v3, Lx3/y;->m:Lx3/y;

    .line 70
    iget-object v12, v3, Lx3/y;->n:Lx3/y;

    .line 71
    iget-object v13, v3, Lx3/y;->o:Lx3/y;

    .line 72
    iget-wide v14, v3, Lx3/y;->p:J

    move-object/from16 v18, v0

    move-object/from16 v16, v1

    .line 73
    iget-wide v0, v3, Lx3/y;->q:J

    move-wide/from16 v19, v0

    .line 74
    iget-object v0, v3, Lx3/y;->r:Lb4/c;

    :try_start_3
    const-string v1, "Content-Type"

    move-object/from16 v21, v5

    const/4 v5, 0x0

    move-object/from16 v22, v0

    const/4 v0, 0x2

    .line 75
    invoke-static {v3, v1, v5, v0}, Lx3/y;->y(Lx3/y;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    iget-object v1, v2, Lb4/c;->f:Lc4/d;

    move-wide/from16 v23, v14

    invoke-interface {v1, v3}, Lc4/d;->b(Lx3/y;)J

    move-result-wide v14

    iget-object v1, v2, Lb4/c;->f:Lc4/d;

    invoke-interface {v1, v3}, Lc4/d;->a(Lx3/y;)Lj4/y;

    move-result-object v1

    new-instance v3, Lb4/c$b;

    invoke-direct {v3, v2, v1, v14, v15}, Lb4/c$b;-><init>(Lb4/c;Lj4/y;J)V

    new-instance v1, Lc4/g;

    .line 76
    new-instance v5, Lj4/s;

    invoke-direct {v5, v3}, Lj4/s;-><init>(Lj4/y;)V

    .line 77
    invoke-direct {v1, v0, v14, v15, v5}, Lc4/g;-><init>(Ljava/lang/String;JLj4/g;)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    if-ltz v7, :cond_d

    const/4 v0, 0x1

    goto :goto_4

    :cond_d
    const/4 v0, 0x0

    :goto_4
    if-eqz v0, :cond_17

    if-eqz v4, :cond_16

    if-eqz v6, :cond_15

    if-eqz v8, :cond_14

    .line 78
    invoke-virtual {v10}, Lx3/r$a;->b()Lx3/r;

    move-result-object v0

    new-instance v21, Lx3/y;

    move-object/from16 v3, v21

    move-object v5, v6

    move-object v6, v8

    move-object v8, v9

    move-object v9, v0

    move-object v10, v1

    move-wide/from16 v14, v23

    move-wide/from16 v16, v19

    move-object/from16 v18, v22

    invoke-direct/range {v3 .. v18}, Lx3/y;-><init>(Lx3/x;Lx3/w;Ljava/lang/String;ILx3/q;Lx3/r;Lx3/a0;Lx3/y;Lx3/y;Lx3/y;JJLb4/c;)V

    move-object/from16 v0, v21

    .line 79
    :goto_5
    iget-object v1, v0, Lx3/y;->f:Lx3/x;

    const-string v3, "Connection"

    .line 80
    iget-object v1, v1, Lx3/x;->d:Lx3/r;

    invoke-virtual {v1, v3}, Lx3/r;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v4, "close"

    const/4 v5, 0x1

    .line 81
    invoke-static {v4, v1, v5}, Lw3/g;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v1

    if-nez v1, :cond_e

    const/4 v1, 0x2

    const/4 v6, 0x0

    invoke-static {v0, v3, v6, v1}, Lx3/y;->y(Lx3/y;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v4, v1, v5}, Lw3/g;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v1

    if-eqz v1, :cond_f

    goto :goto_6

    :cond_e
    const/4 v6, 0x0

    .line 82
    :goto_6
    iget-object v1, v2, Lb4/c;->f:Lc4/d;

    invoke-interface {v1}, Lc4/d;->h()Lb4/i;

    move-result-object v1

    invoke-virtual {v1}, Lb4/i;->l()V

    :cond_f
    const/16 v1, 0xcc

    move/from16 v2, v26

    if-eq v2, v1, :cond_10

    const/16 v1, 0xcd

    if-ne v2, v1, :cond_13

    .line 83
    :cond_10
    iget-object v1, v0, Lx3/y;->l:Lx3/a0;

    if-eqz v1, :cond_11

    .line 84
    invoke-virtual {v1}, Lx3/a0;->z()J

    move-result-wide v3

    goto :goto_7

    :cond_11
    const-wide/16 v3, -0x1

    :goto_7
    const-wide/16 v7, 0x0

    cmp-long v1, v3, v7

    if-lez v1, :cond_13

    new-instance v1, Ljava/net/ProtocolException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "HTTP "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " had non-zero Content-Length: "

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    iget-object v0, v0, Lx3/y;->l:Lx3/a0;

    if-eqz v0, :cond_12

    .line 86
    invoke-virtual {v0}, Lx3/a0;->z()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    :cond_12
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_13
    return-object v0

    .line 87
    :cond_14
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_15
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_16
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_17
    move-object/from16 v0, v18

    invoke-static {v0, v7}, Landroidx/activity/result/a;->f(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :catch_1
    move-exception v0

    .line 88
    iget-object v1, v2, Lb4/c;->d:Lx3/o;

    iget-object v3, v2, Lb4/c;->c:Lb4/e;

    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v1, v16

    .line 89
    invoke-static {v3, v1}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    invoke-virtual {v2, v0}, Lb4/c;->e(Ljava/io/IOException;)V

    throw v0

    :catch_2
    move-exception v0

    .line 91
    iget-object v3, v2, Lb4/c;->d:Lx3/o;

    iget-object v4, v2, Lb4/c;->c:Lb4/e;

    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    invoke-static {v4, v1}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    invoke-virtual {v2, v0}, Lb4/c;->e(Ljava/io/IOException;)V

    throw v0

    :catch_3
    move-exception v0

    .line 94
    iget-object v3, v2, Lb4/c;->d:Lx3/o;

    iget-object v4, v2, Lb4/c;->c:Lb4/e;

    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    invoke-static {v4, v1}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    invoke-virtual {v2, v0}, Lb4/c;->e(Ljava/io/IOException;)V

    throw v0
.end method
