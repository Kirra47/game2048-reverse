.class public final Lz3/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lx3/t;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz3/a$a;
    }
.end annotation


# static fields
.field public static final a:Lz3/a$a;


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lz3/a$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lz3/a$a;-><init>(Lv2/e;)V

    sput-object v0, Lz3/a;->a:Lz3/a$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lx3/t$a;)Lx3/y;
    .locals 17

    move-object/from16 v0, p1

    check-cast v0, Lc4/f;

    .line 1
    iget-object v1, v0, Lc4/f;->b:Lb4/e;

    .line 2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 3
    iget-object v2, v0, Lc4/f;->f:Lx3/x;

    const-string v3, "request"

    .line 4
    invoke-static {v2, v3}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v3, Lz3/b;

    const/4 v4, 0x0

    invoke-direct {v3, v2, v4}, Lz3/b;-><init>(Lx3/x;Lx3/y;)V

    .line 6
    invoke-virtual {v2}, Lx3/x;->a()Lx3/c;

    move-result-object v2

    .line 7
    iget-boolean v2, v2, Lx3/c;->j:Z

    if-eqz v2, :cond_0

    .line 8
    new-instance v3, Lz3/b;

    invoke-direct {v3, v4, v4}, Lz3/b;-><init>(Lx3/x;Lx3/y;)V

    .line 9
    :cond_0
    iget-object v2, v3, Lz3/b;->a:Lx3/x;

    .line 10
    iget-object v3, v3, Lz3/b;->b:Lx3/y;

    .line 11
    instance-of v5, v1, Lb4/e;

    const-string v5, "call"

    if-nez v2, :cond_1

    if-nez v3, :cond_1

    new-instance v2, Lx3/y$a;

    invoke-direct {v2}, Lx3/y$a;-><init>()V

    .line 12
    iget-object v0, v0, Lc4/f;->f:Lx3/x;

    .line 13
    invoke-virtual {v2, v0}, Lx3/y$a;->g(Lx3/x;)Lx3/y$a;

    sget-object v0, Lx3/w;->h:Lx3/w;

    invoke-virtual {v2, v0}, Lx3/y$a;->f(Lx3/w;)Lx3/y$a;

    const/16 v0, 0x1f8

    .line 14
    iput v0, v2, Lx3/y$a;->c:I

    const-string v0, "Unsatisfiable Request (only-if-cached)"

    .line 15
    invoke-virtual {v2, v0}, Lx3/y$a;->e(Ljava/lang/String;)Lx3/y$a;

    sget-object v0, Ly3/c;->c:Lx3/a0;

    .line 16
    iput-object v0, v2, Lx3/y$a;->g:Lx3/a0;

    const-wide/16 v3, -0x1

    .line 17
    iput-wide v3, v2, Lx3/y$a;->k:J

    .line 18
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    .line 19
    iput-wide v3, v2, Lx3/y$a;->l:J

    .line 20
    invoke-virtual {v2}, Lx3/y$a;->a()Lx3/y;

    move-result-object v0

    .line 21
    invoke-static {v1, v5}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    :cond_1
    if-nez v2, :cond_2

    .line 22
    invoke-static {v3}, Ls/d;->x(Ljava/lang/Object;)V

    .line 23
    new-instance v0, Lx3/y$a;

    invoke-direct {v0, v3}, Lx3/y$a;-><init>(Lx3/y;)V

    .line 24
    sget-object v2, Lz3/a;->a:Lz3/a$a;

    invoke-static {v2, v3}, Lz3/a$a;->a(Lz3/a$a;Lx3/y;)Lx3/y;

    move-result-object v2

    invoke-virtual {v0, v2}, Lx3/y$a;->b(Lx3/y;)Lx3/y$a;

    invoke-virtual {v0}, Lx3/y$a;->a()Lx3/y;

    move-result-object v0

    .line 25
    invoke-static {v1, v5}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    :cond_2
    if-eqz v3, :cond_3

    .line 26
    invoke-static {v1, v5}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    :cond_3
    :try_start_0
    move-object/from16 v0, p1

    check-cast v0, Lc4/f;

    invoke-virtual {v0, v2}, Lc4/f;->b(Lx3/x;)Lx3/y;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v1, "networkResponse"

    if-eqz v3, :cond_c

    .line 28
    iget v2, v0, Lx3/y;->i:I

    const/16 v5, 0x130

    if-ne v2, v5, :cond_b

    .line 29
    new-instance v2, Lx3/y$a;

    invoke-direct {v2, v3}, Lx3/y$a;-><init>(Lx3/y;)V

    .line 30
    sget-object v5, Lz3/a;->a:Lz3/a$a;

    .line 31
    iget-object v6, v3, Lx3/y;->k:Lx3/r;

    iget-object v7, v0, Lx3/y;->k:Lx3/r;

    .line 32
    new-instance v8, Ljava/util/ArrayList;

    const/16 v9, 0x14

    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 33
    invoke-virtual {v6}, Lx3/r;->size()I

    move-result v9

    const/4 v11, 0x0

    :goto_0
    const-string v12, "value"

    const-string v13, "name"

    if-ge v11, v9, :cond_8

    invoke-virtual {v6, v11}, Lx3/r;->b(I)Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v6, v11}, Lx3/r;->d(I)Ljava/lang/String;

    move-result-object v15

    const-string v4, "Warning"

    const/4 v10, 0x1

    invoke-static {v4, v14, v10}, Lw3/g;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v4

    if-eqz v4, :cond_4

    const/4 v4, 0x2

    const-string v10, "1"

    move-object/from16 v16, v6

    const/4 v6, 0x0

    invoke-static {v15, v10, v6, v4}, Lw3/g;->v0(Ljava/lang/String;Ljava/lang/String;ZI)Z

    move-result v4

    if-eqz v4, :cond_5

    goto :goto_1

    :cond_4
    move-object/from16 v16, v6

    :cond_5
    invoke-virtual {v5, v14}, Lz3/a$a;->b(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_6

    invoke-virtual {v5, v14}, Lz3/a$a;->c(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-virtual {v7, v14}, Lx3/r;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_7

    .line 34
    :cond_6
    invoke-static {v14, v13}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v15, v12}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v8, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {v15}, Lw3/j;->K0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v8, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_7
    :goto_1
    add-int/lit8 v11, v11, 0x1

    move-object/from16 v6, v16

    const/4 v4, 0x0

    goto :goto_0

    .line 35
    :cond_8
    invoke-virtual {v7}, Lx3/r;->size()I

    move-result v4

    const/4 v6, 0x0

    :goto_2
    if-ge v6, v4, :cond_a

    invoke-virtual {v7, v6}, Lx3/r;->b(I)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v5, v9}, Lz3/a$a;->b(Ljava/lang/String;)Z

    move-result v10

    if-nez v10, :cond_9

    invoke-virtual {v5, v9}, Lz3/a$a;->c(Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_9

    invoke-virtual {v7, v6}, Lx3/r;->d(I)Ljava/lang/String;

    move-result-object v10

    .line 36
    invoke-static {v9, v13}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v10, v12}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {v10}, Lw3/j;->K0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_9
    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    :cond_a
    const/4 v6, 0x0

    new-array v4, v6, [Ljava/lang/String;

    .line 37
    invoke-virtual {v8, v4}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v4

    const-string v5, "null cannot be cast to non-null type kotlin.Array<T>"

    invoke-static {v4, v5}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    check-cast v4, [Ljava/lang/String;

    .line 38
    new-instance v5, Lx3/r$a;

    invoke-direct {v5}, Lx3/r$a;-><init>()V

    .line 39
    iget-object v6, v5, Lx3/r$a;->a:Ljava/util/List;

    const-string v7, "$this$addAll"

    .line 40
    invoke-static {v6, v7}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v4}, Ln3/d;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    invoke-interface {v6, v4}, Ljava/util/Collection;->addAll(Ljava/util/Collection;)Z

    .line 41
    iput-object v5, v2, Lx3/y$a;->f:Lx3/r$a;

    .line 42
    iget-wide v4, v0, Lx3/y;->p:J

    .line 43
    iput-wide v4, v2, Lx3/y$a;->k:J

    .line 44
    iget-wide v4, v0, Lx3/y;->q:J

    .line 45
    iput-wide v4, v2, Lx3/y$a;->l:J

    .line 46
    sget-object v4, Lz3/a;->a:Lz3/a$a;

    invoke-static {v4, v3}, Lz3/a$a;->a(Lz3/a$a;Lx3/y;)Lx3/y;

    move-result-object v3

    invoke-virtual {v2, v3}, Lx3/y$a;->b(Lx3/y;)Lx3/y$a;

    invoke-static {v4, v0}, Lz3/a$a;->a(Lz3/a$a;Lx3/y;)Lx3/y;

    move-result-object v3

    .line 47
    invoke-virtual {v2, v1, v3}, Lx3/y$a;->c(Ljava/lang/String;Lx3/y;)V

    iput-object v3, v2, Lx3/y$a;->h:Lx3/y;

    .line 48
    invoke-virtual {v2}, Lx3/y$a;->a()Lx3/y;

    .line 49
    iget-object v0, v0, Lx3/y;->l:Lx3/a0;

    .line 50
    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lx3/a0;->close()V

    const/4 v0, 0x0

    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    throw v0

    .line 51
    :cond_b
    iget-object v2, v3, Lx3/y;->l:Lx3/a0;

    if-eqz v2, :cond_c

    .line 52
    invoke-static {v2}, Ly3/c;->d(Ljava/io/Closeable;)V

    .line 53
    :cond_c
    new-instance v2, Lx3/y$a;

    invoke-direct {v2, v0}, Lx3/y$a;-><init>(Lx3/y;)V

    .line 54
    sget-object v4, Lz3/a;->a:Lz3/a$a;

    invoke-static {v4, v3}, Lz3/a$a;->a(Lz3/a$a;Lx3/y;)Lx3/y;

    move-result-object v3

    invoke-virtual {v2, v3}, Lx3/y$a;->b(Lx3/y;)Lx3/y$a;

    invoke-static {v4, v0}, Lz3/a$a;->a(Lz3/a$a;Lx3/y;)Lx3/y;

    move-result-object v0

    .line 55
    invoke-virtual {v2, v1, v0}, Lx3/y$a;->c(Ljava/lang/String;Lx3/y;)V

    iput-object v0, v2, Lx3/y$a;->h:Lx3/y;

    .line 56
    invoke-virtual {v2}, Lx3/y$a;->a()Lx3/y;

    move-result-object v0

    return-object v0

    :catchall_0
    move-exception v0

    throw v0
.end method
