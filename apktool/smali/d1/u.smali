.class public Ld1/u;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ld1/f;
.implements Lb1/c$a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ld1/f;",
        "Lb1/c$a<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final f:Ld1/f$a;

.field public final g:Ld1/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld1/g<",
            "*>;"
        }
    .end annotation
.end field

.field public h:I

.field public i:I

.field public j:La1/h;

.field public k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lh1/m<",
            "Ljava/io/File;",
            "*>;>;"
        }
    .end annotation
.end field

.field public l:I

.field public volatile m:Lh1/m$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh1/m$a<",
            "*>;"
        }
    .end annotation
.end field

.field public n:Ljava/io/File;

.field public o:Ld1/v;


# direct methods
.method public constructor <init>(Ld1/g;Ld1/f$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld1/g<",
            "*>;",
            "Ld1/f$a;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Ld1/u;->i:I

    iput-object p1, p0, Ld1/u;->g:Ld1/g;

    iput-object p2, p0, Ld1/u;->f:Ld1/f$a;

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 21

    move-object/from16 v1, p0

    iget-object v0, v1, Ld1/u;->g:Ld1/g;

    invoke-virtual {v0}, Ld1/g;->a()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    return v3

    :cond_0
    iget-object v2, v1, Ld1/u;->g:Ld1/g;

    .line 1
    iget-object v4, v2, Ld1/g;->c:Lx0/e;

    .line 2
    iget-object v4, v4, Lx0/e;->b:Lx0/g;

    .line 3
    iget-object v5, v2, Ld1/g;->d:Ljava/lang/Object;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    iget-object v6, v2, Ld1/g;->g:Ljava/lang/Class;

    iget-object v2, v2, Ld1/g;->k:Ljava/lang/Class;

    .line 4
    iget-object v7, v4, Lx0/g;->h:Landroidx/appcompat/widget/y;

    .line 5
    iget-object v8, v7, Landroidx/appcompat/widget/y;->f:Ljava/lang/Object;

    check-cast v8, Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v9, 0x0

    invoke-virtual {v8, v9}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lx1/g;

    if-nez v8, :cond_1

    new-instance v8, Lx1/g;

    invoke-direct {v8, v5, v6}, Lx1/g;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    goto :goto_0

    .line 6
    :cond_1
    iput-object v5, v8, Lx1/g;->a:Ljava/lang/Class;

    iput-object v6, v8, Lx1/g;->b:Ljava/lang/Class;

    iput-object v9, v8, Lx1/g;->c:Ljava/lang/Class;

    .line 7
    :goto_0
    iget-object v10, v7, Landroidx/appcompat/widget/y;->g:Ljava/lang/Object;

    check-cast v10, Ln/a;

    monitor-enter v10

    :try_start_0
    iget-object v11, v7, Landroidx/appcompat/widget/y;->g:Ljava/lang/Object;

    check-cast v11, Ln/a;

    .line 8
    invoke-virtual {v11, v8, v9}, Ln/g;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    .line 9
    check-cast v11, Ljava/util/List;

    monitor-exit v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    iget-object v7, v7, Landroidx/appcompat/widget/y;->f:Ljava/lang/Object;

    check-cast v7, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v7, v8}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    if-nez v11, :cond_5

    .line 10
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    iget-object v7, v4, Lx0/g;->a:Lh1/o;

    .line 11
    monitor-enter v7

    :try_start_1
    iget-object v8, v7, Lh1/o;->a:Lh1/q;

    invoke-virtual {v8, v5}, Lh1/q;->c(Ljava/lang/Class;)Ljava/util/List;

    move-result-object v8
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit v7

    .line 12
    check-cast v8, Ljava/util/ArrayList;

    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_4

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Class;

    iget-object v10, v4, Lx0/g;->c:Ls1/c;

    invoke-virtual {v10, v8, v6}, Ls1/c;->b(Ljava/lang/Class;Ljava/lang/Class;)Ljava/util/List;

    move-result-object v8

    check-cast v8, Ljava/util/ArrayList;

    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_3
    :goto_1
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_2

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Class;

    iget-object v12, v4, Lx0/g;->f:Lp1/c;

    invoke-virtual {v12, v10, v2}, Lp1/c;->a(Ljava/lang/Class;Ljava/lang/Class;)Ljava/util/List;

    move-result-object v12

    check-cast v12, Ljava/util/ArrayList;

    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v12

    if-nez v12, :cond_3

    invoke-virtual {v11, v10}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_3

    invoke-virtual {v11, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_4
    iget-object v2, v4, Lx0/g;->h:Landroidx/appcompat/widget/y;

    invoke-static {v11}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v4

    .line 13
    iget-object v7, v2, Landroidx/appcompat/widget/y;->g:Ljava/lang/Object;

    move-object v8, v7

    check-cast v8, Ln/a;

    monitor-enter v8

    :try_start_2
    iget-object v2, v2, Landroidx/appcompat/widget/y;->g:Ljava/lang/Object;

    check-cast v2, Ln/a;

    new-instance v7, Lx1/g;

    invoke-direct {v7, v5, v6}, Lx1/g;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    invoke-virtual {v2, v7, v4}, Ln/g;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    monitor-exit v8

    goto :goto_2

    :catchall_0
    move-exception v0

    monitor-exit v8
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0

    :catchall_1
    move-exception v0

    .line 14
    monitor-exit v7

    throw v0

    .line 15
    :cond_5
    :goto_2
    iget-object v2, v1, Ld1/u;->k:Ljava/util/List;

    const/4 v4, 0x1

    if-eqz v2, :cond_b

    .line 16
    iget v5, v1, Ld1/u;->l:I

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v5, v2, :cond_6

    const/4 v2, 0x1

    goto :goto_3

    :cond_6
    const/4 v2, 0x0

    :goto_3
    if-nez v2, :cond_7

    goto :goto_6

    .line 17
    :cond_7
    iput-object v9, v1, Ld1/u;->m:Lh1/m$a;

    const/4 v0, 0x0

    :cond_8
    :goto_4
    if-nez v0, :cond_a

    .line 18
    iget v2, v1, Ld1/u;->l:I

    iget-object v5, v1, Ld1/u;->k:Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    if-ge v2, v5, :cond_9

    const/4 v2, 0x1

    goto :goto_5

    :cond_9
    const/4 v2, 0x0

    :goto_5
    if-eqz v2, :cond_a

    .line 19
    iget-object v2, v1, Ld1/u;->k:Ljava/util/List;

    iget v5, v1, Ld1/u;->l:I

    add-int/lit8 v6, v5, 0x1

    iput v6, v1, Ld1/u;->l:I

    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lh1/m;

    iget-object v5, v1, Ld1/u;->n:Ljava/io/File;

    iget-object v6, v1, Ld1/u;->g:Ld1/g;

    .line 20
    iget v7, v6, Ld1/g;->e:I

    .line 21
    iget v8, v6, Ld1/g;->f:I

    .line 22
    iget-object v6, v6, Ld1/g;->i:La1/j;

    .line 23
    invoke-interface {v2, v5, v7, v8, v6}, Lh1/m;->a(Ljava/lang/Object;IILa1/j;)Lh1/m$a;

    move-result-object v2

    iput-object v2, v1, Ld1/u;->m:Lh1/m$a;

    iget-object v2, v1, Ld1/u;->m:Lh1/m$a;

    if-eqz v2, :cond_8

    iget-object v2, v1, Ld1/u;->g:Ld1/g;

    iget-object v5, v1, Ld1/u;->m:Lh1/m$a;

    iget-object v5, v5, Lh1/m$a;->c:Lb1/c;

    invoke-interface {v5}, Lb1/c;->a()Ljava/lang/Class;

    move-result-object v5

    invoke-virtual {v2, v5}, Ld1/g;->g(Ljava/lang/Class;)Z

    move-result v2

    if-eqz v2, :cond_8

    iget-object v0, v1, Ld1/u;->m:Lh1/m$a;

    iget-object v0, v0, Lh1/m$a;->c:Lb1/c;

    iget-object v2, v1, Ld1/u;->g:Ld1/g;

    .line 24
    iget-object v2, v2, Ld1/g;->o:Lx0/f;

    .line 25
    invoke-interface {v0, v2, v1}, Lb1/c;->c(Lx0/f;Lb1/c$a;)V

    const/4 v0, 0x1

    goto :goto_4

    :cond_a
    return v0

    :cond_b
    :goto_6
    iget v2, v1, Ld1/u;->i:I

    add-int/2addr v2, v4

    iput v2, v1, Ld1/u;->i:I

    invoke-interface {v11}, Ljava/util/List;->size()I

    move-result v5

    if-lt v2, v5, :cond_d

    iget v2, v1, Ld1/u;->h:I

    add-int/2addr v2, v4

    iput v2, v1, Ld1/u;->h:I

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v4

    if-lt v2, v4, :cond_c

    return v3

    :cond_c
    iput v3, v1, Ld1/u;->i:I

    :cond_d
    iget v2, v1, Ld1/u;->h:I

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, La1/h;

    iget v4, v1, Ld1/u;->i:I

    invoke-interface {v11, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Class;

    iget-object v5, v1, Ld1/u;->g:Ld1/g;

    invoke-virtual {v5, v4}, Ld1/g;->f(Ljava/lang/Class;)La1/m;

    move-result-object v18

    new-instance v5, Ld1/v;

    iget-object v6, v1, Ld1/u;->g:Ld1/g;

    .line 26
    iget-object v7, v6, Ld1/g;->c:Lx0/e;

    .line 27
    iget-object v13, v7, Lx0/e;->a:Le1/b;

    .line 28
    iget-object v15, v6, Ld1/g;->n:La1/h;

    .line 29
    iget v7, v6, Ld1/g;->e:I

    .line 30
    iget v8, v6, Ld1/g;->f:I

    .line 31
    iget-object v10, v6, Ld1/g;->i:La1/j;

    move-object v12, v5

    move-object v14, v2

    move/from16 v16, v7

    move/from16 v17, v8

    move-object/from16 v19, v4

    move-object/from16 v20, v10

    .line 32
    invoke-direct/range {v12 .. v20}, Ld1/v;-><init>(Le1/b;La1/h;La1/h;IILa1/m;Ljava/lang/Class;La1/j;)V

    iput-object v5, v1, Ld1/u;->o:Ld1/v;

    invoke-virtual {v6}, Ld1/g;->b()Lf1/a;

    move-result-object v4

    iget-object v5, v1, Ld1/u;->o:Ld1/v;

    invoke-interface {v4, v5}, Lf1/a;->a(La1/h;)Ljava/io/File;

    move-result-object v4

    iput-object v4, v1, Ld1/u;->n:Ljava/io/File;

    if-eqz v4, :cond_5

    iput-object v2, v1, Ld1/u;->j:La1/h;

    iget-object v2, v1, Ld1/u;->g:Ld1/g;

    .line 33
    iget-object v2, v2, Ld1/g;->c:Lx0/e;

    .line 34
    iget-object v2, v2, Lx0/e;->b:Lx0/g;

    .line 35
    invoke-virtual {v2, v4}, Lx0/g;->f(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    .line 36
    iput-object v2, v1, Ld1/u;->k:Ljava/util/List;

    iput v3, v1, Ld1/u;->l:I

    goto/16 :goto_2

    :catchall_2
    move-exception v0

    .line 37
    :try_start_3
    monitor-exit v10
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    throw v0
.end method

.method public cancel()V
    .locals 1

    iget-object v0, p0, Ld1/u;->m:Lh1/m$a;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lh1/m$a;->c:Lb1/c;

    invoke-interface {v0}, Lb1/c;->cancel()V

    :cond_0
    return-void
.end method

.method public e(Ljava/lang/Exception;)V
    .locals 4

    iget-object v0, p0, Ld1/u;->f:Ld1/f$a;

    iget-object v1, p0, Ld1/u;->o:Ld1/v;

    iget-object v2, p0, Ld1/u;->m:Lh1/m$a;

    iget-object v2, v2, Lh1/m$a;->c:Lb1/c;

    sget-object v3, La1/a;->i:La1/a;

    invoke-interface {v0, v1, p1, v2, v3}, Ld1/f$a;->c(La1/h;Ljava/lang/Exception;Lb1/c;La1/a;)V

    return-void
.end method

.method public f(Ljava/lang/Object;)V
    .locals 6

    iget-object v0, p0, Ld1/u;->f:Ld1/f$a;

    iget-object v1, p0, Ld1/u;->j:La1/h;

    iget-object v2, p0, Ld1/u;->m:Lh1/m$a;

    iget-object v3, v2, Lh1/m$a;->c:Lb1/c;

    sget-object v4, La1/a;->i:La1/a;

    iget-object v5, p0, Ld1/u;->o:Ld1/v;

    move-object v2, p1

    invoke-interface/range {v0 .. v5}, Ld1/f$a;->d(La1/h;Ljava/lang/Object;Lb1/c;La1/a;La1/h;)V

    return-void
.end method
