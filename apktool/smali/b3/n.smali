.class public Lb3/n;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static o:I


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public final d:Landroid/content/Context;

.field public diyMode:Z

.field public diySelCol:I

.field public diySelRow:I

.field public diyValue:I

.field public final e:Lb3/o;

.field public f:Landroidx/fragment/app/h0;

.field public g:Lb3/b;

.field public h:Z

.field public i:J

.field public j:J

.field public k:J

.field public l:J

.field public m:Landroid/os/Vibrator;

.field public n:J

.field public p:Ljava/util/ArrayList;

.field public q:I

.field public r:I

.field public s:I

.field public t:Z

.field public u0:I

.field public v0:I

.field public w0:I

.field public x0:I

.field public y0:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Lb3/o;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lb3/n;->a:I

    iput v0, p0, Lb3/n;->b:I

    iput v0, p0, Lb3/n;->c:I

    const/4 v0, 0x0

    iput-object v0, p0, Lb3/n;->f:Landroidx/fragment/app/h0;

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lb3/n;->i:J

    iput-wide v0, p0, Lb3/n;->j:J

    iput-wide v0, p0, Lb3/n;->k:J

    iput-wide v0, p0, Lb3/n;->l:J

    iput-wide v0, p0, Lb3/n;->n:J

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lb3/n;->p:Ljava/util/ArrayList;

    const/4 v0, 0x0

    iput v0, p0, Lb3/n;->q:I

    iput v0, p0, Lb3/n;->r:I

    iput v0, p0, Lb3/n;->s:I

    iput-boolean v0, p0, Lb3/n;->t:Z

    iput v0, p0, Lb3/n;->u0:I

    iput v0, p0, Lb3/n;->v0:I

    iput v0, p0, Lb3/n;->w0:I

    const/4 v1, 0x2

    iput v1, p0, Lb3/n;->x0:I

    iput v0, p0, Lb3/n;->y0:I

    iput-boolean v0, p0, Lb3/n;->diyMode:Z

    const/4 v1, -0x1

    iput v1, p0, Lb3/n;->diySelRow:I

    iput v1, p0, Lb3/n;->diySelCol:I

    iput-object p1, p0, Lb3/n;->d:Landroid/content/Context;

    iput-object p2, p0, Lb3/n;->e:Lb3/o;

    invoke-static {p1}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p2

    const-string v0, "merge streak"

    const/4 v1, 0x0

    invoke-interface {p2, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lb3/n;->q:I

    const-string v0, "diy items"

    invoke-interface {p2, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lb3/n;->r:I

    const-string v0, "clear items"

    invoke-interface {p2, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lb3/n;->s:I

    const-string v0, "undo remaining"

    const/4 v1, 0x5

    invoke-interface {p2, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lb3/n;->x0:I

    const/4 v1, 0x5

    if-le v0, v1, :cond_0

    iput v1, p0, Lb3/n;->x0:I

    :cond_0
    const-string p2, "vibrator"

    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/os/Vibrator;

    iput-object p1, p0, Lb3/n;->m:Landroid/os/Vibrator;

    const/16 p1, 0x14

    int-to-double p1, p1

    const-wide/high16 v0, 0x4000000000000000L    # 2.0

    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->pow(DD)D

    move-result-wide p1

    double-to-int p1, p1

    sput p1, Lb3/n;->o:I

    const/4 v0, 0x0

    iput v0, p0, Lb3/n;->r:I

    invoke-virtual {p0}, Lb3/n;->y()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 8

    iget-object v0, p0, Lb3/n;->f:Landroidx/fragment/app/h0;

    .line 1
    invoke-virtual {v0}, Landroidx/fragment/app/h0;->k()Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x1

    if-lt v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_3

    .line 2
    invoke-static {}, Ljava/lang/Math;->random()D

    move-result-wide v2

    const-wide v4, 0x3feccccccccccccdL    # 0.9

    cmpg-double v0, v2, v4

    if-gez v0, :cond_1

    const/4 v0, 0x2

    goto :goto_1

    :cond_1
    const/4 v0, 0x4

    :goto_1
    new-instance v2, Lb3/q;

    iget-object v3, p0, Lb3/n;->f:Landroidx/fragment/app/h0;

    .line 3
    invoke-virtual {v3}, Landroidx/fragment/app/h0;->k()Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v4

    if-lt v4, v1, :cond_2

    invoke-static {}, Ljava/lang/Math;->random()D

    move-result-wide v4

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v1

    int-to-double v6, v1

    mul-double v4, v4, v6

    invoke-static {v4, v5}, Ljava/lang/Math;->floor(D)D

    move-result-wide v4

    double-to-int v1, v4

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb3/e;

    goto :goto_2

    :cond_2
    const/4 v1, 0x0

    .line 4
    :goto_2
    invoke-direct {v2, v1, v0}, Lb3/q;-><init>(Lb3/e;I)V

    invoke-virtual {p0, v2}, Lb3/n;->m(Lb3/q;)V

    :cond_3
    return-void
.end method

.method public b()Z
    .locals 2

    iget v0, p0, Lb3/n;->a:I

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    const/4 v1, 0x3

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final c()V
    .locals 9

    iget-object v0, p0, Lb3/n;->g:Lb3/b;

    const/4 v1, -0x1

    const/4 v2, -0x1

    const/4 v3, 0x0

    const-wide/32 v4, 0x1dcd6500

    const-wide/32 v6, 0xbebc200

    const/4 v8, 0x0

    invoke-virtual/range {v0 .. v8}, Lb3/b;->c(IIIJJ[I)V

    iget-wide v0, p0, Lb3/n;->i:J

    iget-wide v2, p0, Lb3/n;->j:J

    cmp-long v4, v0, v2

    if-ltz v4, :cond_0

    iput-wide v0, p0, Lb3/n;->j:J

    invoke-virtual {p0}, Lb3/n;->k()V

    :cond_0
    return-void
.end method

.method public cancelDiyPlace()V
    .locals 2

    const/4 v0, 0x0

    iput-boolean v0, p0, Lb3/n;->diyMode:Z

    const/4 v1, -0x1

    iput v1, p0, Lb3/n;->diySelRow:I

    iput v1, p0, Lb3/n;->diySelCol:I

    iget-object v0, p0, Lb3/n;->e:Lb3/o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public d()Z
    .locals 2

    iget v0, p0, Lb3/n;->a:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public e()Z
    .locals 1

    iget v0, p0, Lb3/n;->a:I

    if-lez v0, :cond_0

    rem-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final f(I)Lb3/e;
    .locals 5

    const/4 v0, 0x4

    new-array v0, v0, [Lb3/e;

    new-instance v1, Lb3/e;

    const/4 v2, 0x0

    const/4 v3, -0x1

    invoke-direct {v1, v2, v3}, Lb3/e;-><init>(II)V

    aput-object v1, v0, v2

    new-instance v1, Lb3/e;

    const/4 v4, 0x1

    invoke-direct {v1, v4, v2}, Lb3/e;-><init>(II)V

    aput-object v1, v0, v4

    new-instance v1, Lb3/e;

    invoke-direct {v1, v2, v4}, Lb3/e;-><init>(II)V

    const/4 v4, 0x2

    aput-object v1, v0, v4

    new-instance v1, Lb3/e;

    invoke-direct {v1, v3, v2}, Lb3/e;-><init>(II)V

    const/4 v2, 0x3

    aput-object v1, v0, v2

    aget-object p1, v0, p1

    return-object p1
.end method

.method public g()Z
    .locals 1

    invoke-virtual {p0}, Lb3/n;->e()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lb3/n;->d()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public h(I)V
    .locals 34

    move-object/from16 v0, p0

    iget-object v1, v0, Lb3/n;->g:Lb3/b;

    invoke-virtual {v1}, Lb3/b;->a()V

    const/4 v1, 0x0

    iput-boolean v1, v0, Lb3/n;->t:Z

    invoke-virtual/range {p0 .. p0}, Lb3/n;->g()Z

    move-result v1

    if-nez v1, :cond_0

    return-void

    :cond_0
    iget-boolean v1, v0, Lb3/n;->diyMode:Z

    if-eqz v1, :cond_1

    return-void

    :cond_1
    invoke-virtual/range {p0 .. p0}, Lb3/n;->j()V

    invoke-virtual/range {p0 .. p1}, Lb3/n;->f(I)Lb3/e;

    move-result-object v1

    .line 1
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    const/4 v4, 0x0

    :goto_0
    const/4 v5, 0x4

    if-ge v4, v5, :cond_2

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    .line 2
    :cond_2
    iget v4, v1, Lb3/e;->a:I

    const/4 v6, 0x1

    if-ne v4, v6, :cond_3

    .line 3
    invoke-static {v2}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    .line 4
    :cond_3
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    const/4 v7, 0x0

    :goto_1
    if-ge v7, v5, :cond_4

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    .line 5
    :cond_4
    iget v7, v1, Lb3/e;->b:I

    if-ne v7, v6, :cond_5

    .line 6
    invoke-static {v4}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    .line 7
    :cond_5
    iget-object v7, v0, Lb3/n;->f:Landroidx/fragment/app/h0;

    iget-object v7, v7, Landroidx/fragment/app/h0;->f:Ljava/lang/Object;

    check-cast v7, [[Lb3/q;

    array-length v8, v7

    const/4 v9, 0x0

    :goto_2
    const/4 v10, 0x0

    if-ge v9, v8, :cond_9

    aget-object v11, v7, v9

    array-length v12, v11

    const/4 v13, 0x0

    :goto_3
    if-ge v13, v12, :cond_8

    aget-object v14, v11, v13

    iget-object v15, v0, Lb3/n;->f:Landroidx/fragment/app/h0;

    .line 8
    invoke-virtual {v15, v14}, Landroidx/fragment/app/h0;->l(Lb3/e;)Lb3/q;

    move-result-object v15

    if-eqz v15, :cond_6

    const/4 v15, 0x1

    goto :goto_4

    :cond_6
    const/4 v15, 0x0

    :goto_4
    if-eqz v15, :cond_7

    .line 9
    iput-object v10, v14, Lb3/q;->d:[Lb3/q;

    :cond_7
    add-int/lit8 v13, v13, 0x1

    goto :goto_3

    :cond_8
    add-int/lit8 v9, v9, 0x1

    goto :goto_2

    .line 10
    :cond_9
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const/4 v7, 0x0

    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_15

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Integer;

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_6
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_14

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Integer;

    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    move-result v11

    new-instance v12, Lb3/e;

    invoke-direct {v12, v8, v11}, Lb3/e;-><init>(II)V

    iget-object v13, v0, Lb3/n;->f:Landroidx/fragment/app/h0;

    invoke-virtual {v13, v12}, Landroidx/fragment/app/h0;->l(Lb3/e;)Lb3/q;

    move-result-object v13

    if-eqz v13, :cond_12

    .line 11
    new-instance v14, Lb3/e;

    .line 12
    iget v15, v12, Lb3/e;->a:I

    .line 13
    iget v5, v12, Lb3/e;->b:I

    .line 14
    invoke-direct {v14, v15, v5}, Lb3/e;-><init>(II)V

    :goto_7
    new-instance v5, Lb3/e;

    .line 15
    iget v15, v14, Lb3/e;->a:I

    iget v10, v1, Lb3/e;->a:I

    add-int/2addr v15, v10

    .line 16
    iget v10, v14, Lb3/e;->b:I

    iget v3, v1, Lb3/e;->b:I

    add-int/2addr v10, v3

    .line 17
    invoke-direct {v5, v15, v10}, Lb3/e;-><init>(II)V

    iget-object v3, v0, Lb3/n;->f:Landroidx/fragment/app/h0;

    invoke-virtual {v3, v5}, Landroidx/fragment/app/h0;->p(Lb3/e;)Z

    move-result v3

    if-eqz v3, :cond_c

    iget-object v3, v0, Lb3/n;->f:Landroidx/fragment/app/h0;

    .line 18
    invoke-virtual {v3, v5}, Landroidx/fragment/app/h0;->l(Lb3/e;)Lb3/q;

    move-result-object v3

    if-eqz v3, :cond_a

    const/4 v3, 0x1

    goto :goto_8

    :cond_a
    const/4 v3, 0x0

    :goto_8
    xor-int/2addr v3, v6

    if-nez v3, :cond_b

    goto :goto_9

    :cond_b
    move-object v14, v5

    const/4 v10, 0x0

    goto :goto_7

    :cond_c
    :goto_9
    const/4 v3, 0x2

    new-array v10, v3, [Lb3/e;

    const/4 v15, 0x0

    aput-object v14, v10, v15

    aput-object v5, v10, v6

    .line 19
    iget-object v5, v0, Lb3/n;->f:Landroidx/fragment/app/h0;

    aget-object v14, v10, v6

    invoke-virtual {v5, v14}, Landroidx/fragment/app/h0;->l(Lb3/e;)Lb3/q;

    move-result-object v5

    if-eqz v5, :cond_10

    .line 20
    iget v14, v5, Lb3/q;->c:I

    iget v15, v13, Lb3/q;->c:I

    if-ne v14, v15, :cond_10

    const/high16 v14, 0x40000000    # 2.0f

    if-ge v15, v14, :cond_10

    .line 21
    iget-object v14, v5, Lb3/q;->d:[Lb3/q;

    if-nez v14, :cond_10

    .line 22
    new-instance v14, Lb3/q;

    aget-object v3, v10, v6

    mul-int/lit8 v15, v15, 0x2

    invoke-direct {v14, v3, v15}, Lb3/q;-><init>(Lb3/e;I)V

    move-object/from16 v16, v1

    const/4 v3, 0x2

    new-array v1, v3, [Lb3/q;

    const/4 v3, 0x0

    aput-object v13, v1, v3

    aput-object v5, v1, v6

    .line 23
    iput-object v1, v14, Lb3/q;->d:[Lb3/q;

    invoke-virtual {v0, v14, v13, v5}, Lb3/n;->u(Lb3/q;Lb3/q;Lb3/q;)V

    .line 24
    iget-object v1, v0, Lb3/n;->f:Landroidx/fragment/app/h0;

    .line 25
    iget-object v1, v1, Landroidx/fragment/app/h0;->f:Ljava/lang/Object;

    check-cast v1, [[Lb3/q;

    .line 26
    iget v3, v14, Lb3/e;->a:I

    .line 27
    aget-object v3, v1, v3

    .line 28
    iget v5, v14, Lb3/e;->b:I

    .line 29
    aput-object v14, v3, v5

    .line 30
    iget v3, v13, Lb3/e;->a:I

    .line 31
    aget-object v1, v1, v3

    .line 32
    iget v3, v13, Lb3/e;->b:I

    const/4 v5, 0x0

    .line 33
    aput-object v5, v1, v3

    .line 34
    aget-object v1, v10, v6

    .line 35
    iget v3, v1, Lb3/e;->a:I

    .line 36
    iput v3, v13, Lb3/e;->a:I

    .line 37
    iget v1, v1, Lb3/e;->b:I

    .line 38
    iput v1, v13, Lb3/e;->b:I

    const/4 v1, 0x2

    new-array v1, v1, [I

    const/4 v3, 0x0

    aput v8, v1, v3

    aput v11, v1, v6

    .line 39
    iget-object v3, v0, Lb3/n;->g:Lb3/b;

    .line 40
    iget v5, v14, Lb3/e;->a:I

    .line 41
    iget v10, v14, Lb3/e;->b:I

    const/16 v20, 0x0

    const-wide/32 v21, 0x5f5e100

    const-wide/16 v23, 0x0

    move-object/from16 v17, v3

    move/from16 v18, v5

    move/from16 v19, v10

    move-object/from16 v25, v1

    .line 42
    invoke-virtual/range {v17 .. v25}, Lb3/b;->c(IIIJJ[I)V

    iget-object v1, v0, Lb3/n;->g:Lb3/b;

    .line 43
    iget v3, v14, Lb3/e;->a:I

    .line 44
    iget v5, v14, Lb3/e;->b:I

    const/16 v28, 0x1

    const-wide/32 v29, 0x5f5e100

    const-wide/32 v31, 0x5f5e100

    const/16 v33, 0x0

    move-object/from16 v25, v1

    move/from16 v26, v3

    move/from16 v27, v5

    .line 45
    invoke-virtual/range {v25 .. v33}, Lb3/b;->c(IIIJJ[I)V

    move v3, v7

    iget-boolean v1, v14, Lb3/q;->e:Z

    if-nez v1, :cond_d

    iget-wide v10, v0, Lb3/n;->i:J

    int-to-long v6, v15

    add-long/2addr v10, v6

    iput-wide v10, v0, Lb3/n;->i:J

    iget-wide v5, v0, Lb3/n;->j:J

    invoke-static {v10, v11, v5, v6}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v5

    iput-wide v5, v0, Lb3/n;->j:J

    iget-wide v10, v0, Lb3/n;->i:J

    cmp-long v7, v10, v5

    if-ltz v7, :cond_d

    iput-wide v10, v0, Lb3/n;->j:J

    invoke-virtual/range {p0 .. p0}, Lb3/n;->k()V

    .line 46
    :cond_d
    invoke-virtual/range {p0 .. p0}, Lb3/n;->b()Z

    move-result v5

    if-nez v5, :cond_e

    sget v5, Lb3/n;->o:I

    goto :goto_a

    :cond_e
    const/16 v5, 0x800

    :goto_a
    if-lt v15, v5, :cond_f

    .line 47
    invoke-virtual/range {p0 .. p0}, Lb3/n;->e()Z

    move-result v5

    if-nez v5, :cond_f

    iget v5, v0, Lb3/n;->a:I

    const/4 v1, 0x1

    add-int/2addr v5, v1

    iput v5, v0, Lb3/n;->a:I

    invoke-virtual/range {p0 .. p0}, Lb3/n;->c()V

    :cond_f
    const/4 v6, 0x0

    const/4 v15, 0x0

    goto :goto_b

    :cond_10
    move-object/from16 v16, v1

    move v3, v7

    const/4 v5, 0x0

    aget-object v6, v10, v5

    .line 48
    iget-object v5, v0, Lb3/n;->f:Landroidx/fragment/app/h0;

    iget-object v5, v5, Landroidx/fragment/app/h0;->f:Ljava/lang/Object;

    check-cast v5, [[Lb3/q;

    .line 49
    iget v7, v13, Lb3/e;->a:I

    .line 50
    aget-object v7, v5, v7

    .line 51
    iget v14, v13, Lb3/e;->b:I

    const/4 v15, 0x0

    .line 52
    aput-object v15, v7, v14

    .line 53
    iget v7, v6, Lb3/e;->a:I

    .line 54
    aget-object v5, v5, v7

    .line 55
    iget v6, v6, Lb3/e;->b:I

    .line 56
    aput-object v13, v5, v6

    .line 57
    iput v7, v13, Lb3/e;->a:I

    .line 58
    iput v6, v13, Lb3/e;->b:I

    const/4 v5, 0x3

    new-array v5, v5, [I

    const/4 v6, 0x0

    aput v8, v5, v6

    const/4 v1, 0x1

    aput v11, v5, v1

    const/4 v7, 0x2

    aput v6, v5, v7

    .line 59
    iget-object v7, v0, Lb3/n;->g:Lb3/b;

    aget-object v11, v10, v6

    .line 60
    iget v11, v11, Lb3/e;->a:I

    .line 61
    aget-object v10, v10, v6

    .line 62
    iget v10, v10, Lb3/e;->b:I

    const/16 v20, 0x0

    const-wide/32 v21, 0x5f5e100

    const-wide/16 v23, 0x0

    move-object/from16 v17, v7

    move/from16 v18, v11

    move/from16 v19, v10

    move-object/from16 v25, v5

    .line 63
    invoke-virtual/range {v17 .. v25}, Lb3/b;->c(IIIJJ[I)V

    .line 64
    :goto_b
    iget v5, v12, Lb3/e;->a:I

    iget v7, v13, Lb3/e;->a:I

    if-ne v5, v7, :cond_11

    .line 65
    iget v5, v12, Lb3/e;->b:I

    iget v7, v13, Lb3/e;->b:I

    if-ne v5, v7, :cond_11

    const/4 v5, 0x1

    goto :goto_c

    :cond_11
    const/4 v5, 0x0

    :goto_c
    if-nez v5, :cond_13

    const/4 v7, 0x1

    goto :goto_d

    :cond_12
    move-object/from16 v16, v1

    move v3, v7

    move-object v15, v10

    const/4 v6, 0x0

    :cond_13
    move v7, v3

    :goto_d
    move-object v10, v15

    move-object/from16 v1, v16

    const/4 v5, 0x4

    const/4 v6, 0x1

    goto/16 :goto_6

    :cond_14
    move-object/from16 v16, v1

    move v3, v7

    const/4 v6, 0x0

    const/4 v6, 0x1

    goto/16 :goto_5

    :cond_15
    const/4 v6, 0x0

    if-eqz v7, :cond_1d

    .line 66
    invoke-virtual/range {p0 .. p0}, Lb3/n;->v()V

    invoke-virtual/range {p0 .. p0}, Lb3/n;->w()V

    invoke-virtual/range {p0 .. p0}, Lb3/n;->l()V

    invoke-virtual/range {p0 .. p0}, Lb3/n;->a()V

    .line 67
    iget-object v2, v0, Lb3/n;->f:Landroidx/fragment/app/h0;

    .line 68
    invoke-virtual {v2}, Landroidx/fragment/app/h0;->k()Ljava/util/ArrayList;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v1, 0x1

    if-lt v2, v1, :cond_16

    const/4 v15, 0x1

    goto :goto_e

    :cond_16
    const/4 v15, 0x0

    :goto_e
    const/4 v2, 0x4

    if-nez v15, :cond_1c

    const/4 v15, 0x0

    :goto_f
    if-ge v15, v2, :cond_1a

    const/4 v3, 0x0

    :goto_10
    if-ge v3, v2, :cond_19

    .line 69
    iget-object v4, v0, Lb3/n;->f:Landroidx/fragment/app/h0;

    new-instance v5, Lb3/e;

    invoke-direct {v5, v15, v3}, Lb3/e;-><init>(II)V

    invoke-virtual {v4, v5}, Landroidx/fragment/app/h0;->l(Lb3/e;)Lb3/q;

    move-result-object v4

    if-eqz v4, :cond_18

    const/4 v5, 0x0

    :goto_11
    if-ge v5, v2, :cond_18

    invoke-virtual {v0, v5}, Lb3/n;->f(I)Lb3/e;

    move-result-object v7

    new-instance v8, Lb3/e;

    .line 70
    iget v9, v7, Lb3/e;->a:I

    add-int/2addr v9, v15

    .line 71
    iget v7, v7, Lb3/e;->b:I

    add-int/2addr v7, v3

    .line 72
    invoke-direct {v8, v9, v7}, Lb3/e;-><init>(II)V

    iget-object v7, v0, Lb3/n;->f:Landroidx/fragment/app/h0;

    invoke-virtual {v7, v8}, Landroidx/fragment/app/h0;->l(Lb3/e;)Lb3/q;

    move-result-object v7

    if-eqz v7, :cond_17

    .line 73
    iget v7, v7, Lb3/q;->c:I

    iget v8, v4, Lb3/q;->c:I

    if-ne v7, v8, :cond_17

    const/4 v15, 0x1

    goto :goto_12

    :cond_17
    add-int/lit8 v5, v5, 0x1

    goto :goto_11

    :cond_18
    add-int/lit8 v3, v3, 0x1

    goto :goto_10

    :cond_19
    add-int/lit8 v15, v15, 0x1

    goto :goto_f

    :cond_1a
    const/4 v15, 0x0

    :goto_12
    if-eqz v15, :cond_1b

    goto :goto_13

    :cond_1b
    const/4 v3, 0x0

    goto :goto_14

    :cond_1c
    :goto_13
    const/4 v3, 0x1

    :goto_14
    if-nez v3, :cond_1e

    .line 74
    invoke-virtual/range {p0 .. p0}, Lb3/n;->e()Z

    move-result v3

    if-nez v3, :cond_1e

    const/4 v3, -0x1

    iput v3, v0, Lb3/n;->a:I

    invoke-virtual/range {p0 .. p0}, Lb3/n;->c()V

    goto :goto_15

    :cond_1d
    const/4 v2, 0x4

    .line 75
    :cond_1e
    :goto_15
    iget-object v3, v0, Lb3/n;->e:Lb3/o;

    invoke-virtual {v3}, Lb3/o;->d()V

    iget-object v3, v0, Lb3/n;->e:Lb3/o;

    invoke-virtual {v3}, Landroid/view/View;->invalidate()V

    invoke-static {}, Lcom/tencent/mmkv/MMKV;->b()Lcom/tencent/mmkv/MMKV;

    move-result-object v3

    const-string v4, "vibrator"

    const/4 v1, 0x1

    invoke-virtual {v3, v4, v1}, Lcom/tencent/mmkv/MMKV;->a(Ljava/lang/String;Z)Z

    move-result v1

    if-eqz v1, :cond_1f

    iget-object v1, v0, Lb3/n;->m:Landroid/os/Vibrator;

    const-wide/16 v3, 0xa

    invoke-virtual {v1, v3, v4}, Landroid/os/Vibrator;->vibrate(J)V

    :cond_1f
    iget-wide v3, v0, Lb3/n;->i:J

    iget-wide v5, v0, Lb3/n;->n:J

    cmp-long v1, v3, v5

    if-eqz v1, :cond_20

    iput-wide v3, v0, Lb3/n;->n:J

    const/4 v5, 0x5

    goto :goto_16

    :cond_20
    const/4 v5, 0x4

    :goto_16
    invoke-static {v5}, Lb3/d;->a(I)V

    return-void
.end method

.method public handleDiyTap(II)Z
    .locals 4

    iget-boolean v0, p0, Lb3/n;->diyMode:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    invoke-virtual {p0, p1, p2}, Lb3/n;->isCellEmpty(II)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1, p2}, Lb3/n;->placeDiyAt(II)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lb3/n;->cancelDiyPlace()V

    :goto_0
    return v1

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public i()V
    .locals 6

    iget-object v0, p0, Lb3/n;->f:Landroidx/fragment/app/h0;

    const/4 v1, 0x4

    if-nez v0, :cond_0

    new-instance v0, Landroidx/fragment/app/h0;

    invoke-direct {v0, v1, v1}, Landroidx/fragment/app/h0;-><init>(II)V

    iput-object v0, p0, Lb3/n;->f:Landroidx/fragment/app/h0;

    goto :goto_0

    :cond_0
    const/4 v5, 0x2

    iput v5, p0, Lb3/n;->x0:I

    const/4 v5, 0x0

    iput v5, p0, Lb3/n;->y0:I

    invoke-virtual {p0}, Lb3/n;->j()V

    invoke-virtual {p0}, Lb3/n;->l()V

    iget-object v0, p0, Lb3/n;->f:Landroidx/fragment/app/h0;

    invoke-virtual {v0}, Landroidx/fragment/app/h0;->c()V

    :goto_0
    new-instance v0, Lb3/b;

    invoke-direct {v0, v1, v1}, Lb3/b;-><init>(II)V

    iput-object v0, p0, Lb3/n;->g:Lb3/b;

    .line 1
    iget-object v0, p0, Lb3/n;->d:Landroid/content/Context;

    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-wide/16 v1, -0x1

    const-string v3, "high score"

    invoke-interface {v0, v3, v1, v2}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v0

    .line 2
    iput-wide v0, p0, Lb3/n;->j:J

    iget-wide v2, p0, Lb3/n;->i:J

    cmp-long v4, v2, v0

    if-ltz v4, :cond_1

    iput-wide v2, p0, Lb3/n;->j:J

    invoke-virtual {p0}, Lb3/n;->k()V

    :cond_1
    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lb3/n;->i:J

    const/4 v0, 0x0

    iput v0, p0, Lb3/n;->a:I

    iget-object v3, p0, Lb3/n;->p:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    iput-boolean v0, p0, Lb3/n;->h:Z

    const/4 v1, 0x2

    const/4 v2, 0x0

    :goto_1
    if-ge v2, v1, :cond_2

    .line 3
    invoke-virtual {p0}, Lb3/n;->a()V

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    .line 4
    :cond_2
    iget-object v1, p0, Lb3/n;->e:Lb3/o;

    .line 5
    iget-object v2, p0, Lb3/n;->d:Landroid/content/Context;

    invoke-static {v2}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    const-string v3, "first run"

    const/4 v4, 0x1

    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    invoke-interface {v2, v3, v0}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V

    const/4 v0, 0x1

    .line 6
    :cond_3
    iput-boolean v0, v1, Lb3/o;->u:Z

    iget-object v0, p0, Lb3/n;->e:Lb3/o;

    iput-boolean v4, v0, Lb3/o;->t:Z

    invoke-virtual {v0}, Lb3/o;->d()V

    iget-object v0, p0, Lb3/n;->e:Lb3/o;

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    invoke-virtual {p0}, Lb3/n;->y()V

    return-void
.end method

.method public isCellEmpty(II)Z
    .locals 2

    iget-object v0, p0, Lb3/n;->f:Landroidx/fragment/app/h0;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    iget-object v0, v0, Landroidx/fragment/app/h0;->f:Ljava/lang/Object;

    check-cast v0, [[Lb3/q;

    aget-object v0, v0, p1

    aget-object p1, v0, p2

    if-eqz p1, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    const/4 p1, 0x1

    return p1
.end method

.method public final j()V
    .locals 7

    iget-object v0, p0, Lb3/n;->f:Landroidx/fragment/app/h0;

    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 1
    :goto_0
    iget-object v3, v0, Landroidx/fragment/app/h0;->f:Ljava/lang/Object;

    check-cast v3, [[Lb3/q;

    array-length v3, v3

    if-ge v2, v3, :cond_2

    const/4 v3, 0x0

    :goto_1
    iget-object v4, v0, Landroidx/fragment/app/h0;->f:Ljava/lang/Object;

    check-cast v4, [[Lb3/q;

    aget-object v5, v4, v1

    array-length v5, v5

    if-ge v3, v5, :cond_1

    aget-object v5, v4, v2

    aget-object v5, v5, v3

    if-nez v5, :cond_0

    iget-object v4, v0, Landroidx/fragment/app/h0;->h:Ljava/lang/Object;

    check-cast v4, [[Lb3/q;

    aget-object v4, v4, v2

    const/4 v5, 0x0

    aput-object v5, v4, v3

    goto :goto_2

    :cond_0
    iget-object v5, v0, Landroidx/fragment/app/h0;->h:Ljava/lang/Object;

    check-cast v5, [[Lb3/q;

    aget-object v5, v5, v2

    new-instance v6, Lb3/q;

    aget-object v4, v4, v2

    aget-object v4, v4, v3

    .line 2
    iget v4, v4, Lb3/q;->c:I

    .line 3
    invoke-direct {v6, v2, v3, v4}, Lb3/q;-><init>(III)V

    iget-object v4, v0, Landroidx/fragment/app/h0;->f:Ljava/lang/Object;

    check-cast v4, [[Lb3/q;

    aget-object v4, v4, v2

    aget-object v4, v4, v3

    iget-boolean v4, v4, Lb3/q;->e:Z

    iput-boolean v4, v6, Lb3/q;->e:Z

    aput-object v6, v5, v3

    :goto_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 4
    :cond_2
    iget-wide v0, p0, Lb3/n;->i:J

    iput-wide v0, p0, Lb3/n;->l:J

    iget v0, p0, Lb3/n;->a:I

    iput v0, p0, Lb3/n;->c:I

    iget v0, p0, Lb3/n;->q:I

    iput v0, p0, Lb3/n;->u0:I

    iget v0, p0, Lb3/n;->r:I

    iput v0, p0, Lb3/n;->v0:I

    iget v0, p0, Lb3/n;->s:I

    iput v0, p0, Lb3/n;->w0:I

    return-void
.end method

.method public final k()V
    .locals 4

    iget-object v0, p0, Lb3/n;->d:Landroid/content/Context;

    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    iget-wide v1, p0, Lb3/n;->j:J

    const-string v3, "high score"

    invoke-interface {v0, v3, v1, v2}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method public final l()V
    .locals 8

    iget-object v0, p0, Lb3/n;->f:Landroidx/fragment/app/h0;

    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 1
    :goto_0
    iget-object v3, v0, Landroidx/fragment/app/h0;->h:Ljava/lang/Object;

    check-cast v3, [[Lb3/q;

    array-length v3, v3

    if-ge v2, v3, :cond_2

    const/4 v3, 0x0

    :goto_1
    iget-object v4, v0, Landroidx/fragment/app/h0;->h:Ljava/lang/Object;

    check-cast v4, [[Lb3/q;

    aget-object v5, v4, v1

    array-length v5, v5

    if-ge v3, v5, :cond_1

    aget-object v5, v4, v2

    aget-object v5, v5, v3

    if-nez v5, :cond_0

    iget-object v4, v0, Landroidx/fragment/app/h0;->g:Ljava/lang/Object;

    check-cast v4, [[Lb3/q;

    aget-object v4, v4, v2

    const/4 v5, 0x0

    aput-object v5, v4, v3

    goto :goto_2

    :cond_0
    iget-object v5, v0, Landroidx/fragment/app/h0;->g:Ljava/lang/Object;

    check-cast v5, [[Lb3/q;

    aget-object v5, v5, v2

    new-instance v6, Lb3/q;

    aget-object v4, v4, v2

    aget-object v4, v4, v3

    .line 2
    iget v4, v4, Lb3/q;->c:I

    .line 3
    invoke-direct {v6, v2, v3, v4}, Lb3/q;-><init>(III)V

    iget-object v4, v0, Landroidx/fragment/app/h0;->h:Ljava/lang/Object;

    check-cast v4, [[Lb3/q;

    aget-object v4, v4, v2

    aget-object v4, v4, v3

    iget-boolean v4, v4, Lb3/q;->e:Z

    iput-boolean v4, v6, Lb3/q;->e:Z

    aput-object v6, v5, v3

    :goto_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lb3/n;->h:Z

    iget-wide v0, p0, Lb3/n;->l:J

    iput-wide v0, p0, Lb3/n;->k:J

    iget v0, p0, Lb3/n;->c:I

    iput v0, p0, Lb3/n;->b:I

    new-instance v0, Lb3/y;

    iget-object v1, p0, Lb3/n;->f:Landroidx/fragment/app/h0;

    iget-object v1, v1, Landroidx/fragment/app/h0;->h:Ljava/lang/Object;

    check-cast v1, [[Lb3/q;

    iget-wide v2, p0, Lb3/n;->l:J

    iget v4, p0, Lb3/n;->c:I

    iget v5, p0, Lb3/n;->u0:I

    iget v6, p0, Lb3/n;->v0:I

    iget v7, p0, Lb3/n;->w0:I

    invoke-direct/range {v0 .. v7}, Lb3/y;-><init>([[Lb3/q;JIIII)V

    iget-object v1, p0, Lb3/n;->p:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v2, 0x5

    if-le v0, v2, :cond_3

    const/4 v0, 0x0

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    :cond_3
    const/4 v0, 0x1

    iput-boolean v0, p0, Lb3/n;->h:Z

    return-void
.end method

.method public final m(Lb3/q;)V
    .locals 10

    iget-object v0, p0, Lb3/n;->f:Landroidx/fragment/app/h0;

    .line 1
    iget-object v0, v0, Landroidx/fragment/app/h0;->f:Ljava/lang/Object;

    check-cast v0, [[Lb3/q;

    .line 2
    iget v2, p1, Lb3/e;->a:I

    .line 3
    aget-object v0, v0, v2

    .line 4
    iget v3, p1, Lb3/e;->b:I

    .line 5
    aput-object p1, v0, v3

    .line 6
    iget-object v1, p0, Lb3/n;->g:Lb3/b;

    const/4 v4, -0x1

    const-wide/32 v5, 0x5f5e100

    const-wide/32 v7, 0x5f5e100

    const/4 v9, 0x0

    invoke-virtual/range {v1 .. v9}, Lb3/b;->c(IIIJJ[I)V

    return-void
.end method

.method public n()V
    .locals 9

    iget v2, p0, Lb3/n;->x0:I

    if-lez v2, :cond_3

    iget-object v0, p0, Lb3/n;->p:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-lez v1, :cond_3

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb3/y;

    add-int/lit8 v2, v2, -0x1

    iput v2, p0, Lb3/n;->x0:I

    iget-object v2, p0, Lb3/n;->g:Lb3/b;

    invoke-virtual {v2}, Lb3/b;->a()V

    iget-object v2, p0, Lb3/n;->f:Landroidx/fragment/app/h0;

    iget-object v2, v2, Landroidx/fragment/app/h0;->f:Ljava/lang/Object;

    check-cast v2, [[Lb3/q;

    iget-object v3, v1, Lb3/y;->a:[[Lb3/q;

    const/4 v4, 0x0

    :goto_0
    array-length v5, v3

    if-ge v4, v5, :cond_2

    const/4 v5, 0x0

    :goto_1
    aget-object v6, v3, v4

    array-length v7, v6

    if-ge v5, v7, :cond_1

    aget-object v7, v6, v5

    aget-object v8, v2, v4

    if-eqz v7, :cond_0

    new-instance v6, Lb3/q;

    iget v7, v7, Lb3/q;->c:I

    invoke-direct {v6, v4, v5, v7}, Lb3/q;-><init>(III)V

    aget-object v7, v3, v4

    aget-object v7, v7, v5

    iget-boolean v7, v7, Lb3/q;->e:Z

    iput-boolean v7, v6, Lb3/q;->e:Z

    aput-object v6, v8, v5

    goto :goto_2

    :cond_0
    const/4 v6, 0x0

    aput-object v6, v8, v5

    :goto_2
    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    :cond_1
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_2
    iget-wide v2, v1, Lb3/y;->b:J

    iput-wide v2, p0, Lb3/n;->i:J

    iget v2, v1, Lb3/y;->c:I

    iput v2, p0, Lb3/n;->a:I

    iget v2, v1, Lb3/y;->d:I

    iput v2, p0, Lb3/n;->q:I

    iget v2, v1, Lb3/y;->e:I

    iput v2, p0, Lb3/n;->r:I

    iget v2, v1, Lb3/y;->f:I

    iput v2, p0, Lb3/n;->s:I

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    iput-boolean v0, p0, Lb3/n;->h:Z

    iget-object v0, p0, Lb3/n;->e:Lb3/o;

    const/4 v1, 0x1

    iput-boolean v1, v0, Lb3/o;->t:Z

    invoke-virtual {v0}, Lb3/o;->d()V

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    invoke-virtual {p0}, Lb3/n;->y()V

    :cond_3
    return-void
.end method

.method public o()V
    .locals 7

    iget v0, p0, Lb3/n;->s:I

    if-lez v0, :cond_4

    invoke-virtual {p0}, Lb3/n;->j()V

    iget-object v0, p0, Lb3/n;->f:Landroidx/fragment/app/h0;

    iget-object v0, v0, Landroidx/fragment/app/h0;->f:Ljava/lang/Object;

    check-cast v0, [[Lb3/q;

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    array-length v3, v0

    if-ge v2, v3, :cond_2

    const/4 v3, 0x0

    :goto_1
    aget-object v4, v0, v2

    array-length v5, v4

    if-ge v3, v5, :cond_1

    aget-object v5, v4, v3

    if-eqz v5, :cond_0

    iget v5, v5, Lb3/q;->c:I

    const/16 v6, 0x80

    if-ge v5, v6, :cond_0

    const/4 v5, 0x0

    aput-object v5, v4, v3

    const/4 v1, 0x1

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    if-eqz v1, :cond_4

    iget v2, p0, Lb3/n;->s:I

    add-int/lit8 v2, v2, -0x1

    iput v2, p0, Lb3/n;->s:I

    invoke-virtual {p0}, Lb3/n;->l()V

    const/4 v0, 0x0

    iput v0, p0, Lb3/n;->a:I

    iget-object v0, p0, Lb3/n;->g:Lb3/b;

    invoke-virtual {v0}, Lb3/b;->a()V

    iget-object v0, p0, Lb3/n;->f:Landroidx/fragment/app/h0;

    invoke-virtual {v0}, Landroidx/fragment/app/h0;->k()Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/16 v1, 0x10

    if-ne v0, v1, :cond_3

    invoke-virtual {p0}, Lb3/n;->a()V

    :cond_3
    iget-object v0, p0, Lb3/n;->e:Lb3/o;

    const/4 v1, 0x1

    iput-boolean v1, v0, Lb3/o;->t:Z

    invoke-virtual {v0}, Lb3/o;->d()V

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    invoke-virtual {p0}, Lb3/n;->y()V

    :cond_4
    return-void
.end method

.method public p(I)V
    .locals 7

    iget v0, p0, Lb3/n;->r:I

    if-lez v0, :cond_0

    iget-object v1, p0, Lb3/n;->f:Landroidx/fragment/app/h0;

    invoke-virtual {v1}, Landroidx/fragment/app/h0;->k()Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-lez v2, :cond_0

    invoke-virtual {p0}, Lb3/n;->j()V

    invoke-virtual {p0}, Lb3/n;->l()V

    invoke-static {}, Ljava/lang/Math;->random()D

    move-result-wide v3

    int-to-double v5, v2

    mul-double/2addr v3, v5

    double-to-int v2, v3

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb3/e;

    new-instance v2, Lb3/q;

    invoke-direct {v2, v1, p1}, Lb3/q;-><init>(Lb3/e;I)V

    const/4 v1, 0x1

    iput-boolean v1, v2, Lb3/q;->e:Z

    invoke-virtual {p0, v2}, Lb3/n;->m(Lb3/q;)V

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Lb3/n;->r:I

    iget-object v0, p0, Lb3/n;->e:Lb3/o;

    iput-boolean v1, v0, Lb3/o;->t:Z

    invoke-virtual {v0}, Lb3/o;->d()V

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    invoke-virtual {p0}, Lb3/n;->y()V

    :cond_0
    return-void
.end method

.method public placeDiyAt(II)V
    .locals 4

    invoke-virtual {p0}, Lb3/n;->j()V

    invoke-virtual {p0}, Lb3/n;->l()V

    new-instance v0, Lb3/e;

    invoke-direct {v0, p1, p2}, Lb3/e;-><init>(II)V

    new-instance v1, Lb3/q;

    iget v2, p0, Lb3/n;->diyValue:I

    invoke-direct {v1, v0, v2}, Lb3/q;-><init>(Lb3/e;I)V

    const/4 v0, 0x1

    iput-boolean v0, v1, Lb3/q;->e:Z

    invoke-virtual {p0, v1}, Lb3/n;->m(Lb3/q;)V

    iget v1, p0, Lb3/n;->r:I

    sub-int/2addr v1, v0

    iput v1, p0, Lb3/n;->r:I

    const/4 v1, 0x0

    iput-boolean v1, p0, Lb3/n;->diyMode:Z

    const/4 v2, -0x1

    iput v2, p0, Lb3/n;->diySelRow:I

    iput v2, p0, Lb3/n;->diySelCol:I

    iget-object v2, p0, Lb3/n;->e:Lb3/o;

    iput-boolean v0, v2, Lb3/o;->t:Z

    invoke-virtual {v2}, Lb3/o;->d()V

    invoke-virtual {v2}, Landroid/view/View;->invalidate()V

    invoke-virtual {p0}, Lb3/n;->y()V

    return-void
.end method

.method public startDiyPlace(I)V
    .locals 2

    iget v0, p0, Lb3/n;->r:I

    if-lez v0, :cond_0

    iget-object v0, p0, Lb3/n;->f:Landroidx/fragment/app/h0;

    invoke-virtual {v0}, Landroidx/fragment/app/h0;->k()Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, Lb3/n;->diyMode:Z

    iput p1, p0, Lb3/n;->diyValue:I

    const/4 p1, -0x1

    iput p1, p0, Lb3/n;->diySelRow:I

    iput p1, p0, Lb3/n;->diySelCol:I

    iget-object p1, p0, Lb3/n;->e:Lb3/o;

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    const-wide/16 v0, 0x10

    invoke-virtual {p1, v0, v1}, Landroid/view/View;->postInvalidateDelayed(J)V

    :cond_0
    return-void
.end method

.method public u(Lb3/q;Lb3/q;Lb3/q;)V
    .locals 6

    const/4 v0, 0x1

    iput-boolean v0, p0, Lb3/n;->t:Z

    iget-boolean v1, p2, Lb3/q;->e:Z

    iget-boolean v2, p3, Lb3/q;->e:Z

    and-int/2addr v1, v2

    iput-boolean v1, p1, Lb3/q;->e:Z

    iget v1, p1, Lb3/q;->c:I

    const/16 v2, 0x200

    if-ne v1, v2, :cond_0

    iget v1, p0, Lb3/n;->s:I

    add-int/2addr v1, v0

    iput v1, p0, Lb3/n;->s:I

    invoke-virtual {p0}, Lb3/n;->y()V

    :cond_0
    iget v1, p1, Lb3/q;->c:I

    const/16 v2, 0x400

    if-ne v1, v2, :cond_1

    iget v1, p0, Lb3/n;->r:I

    add-int/2addr v1, v0

    iput v1, p0, Lb3/n;->r:I

    invoke-virtual {p0}, Lb3/n;->y()V

    :cond_1
    iget-object v0, p0, Lb3/n;->e:Lb3/o;

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    return-void
.end method

.method public v()V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lb3/n;->t:Z

    return-void
.end method

.method public w()V
    .locals 2

    const/4 v0, 0x2

    iput v0, p0, Lb3/n;->x0:I

    invoke-virtual {p0}, Lb3/n;->y()V

    return-void
.end method

.method public applyExperienceGift()V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lb3/n;->r:I

    iput v0, p0, Lb3/n;->s:I

    invoke-virtual {p0}, Lb3/n;->y()V

    return-void
.end method

.method public y()V
    .locals 4

    iget-object v0, p0, Lb3/n;->d:Landroid/content/Context;

    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    const-string v2, "merge streak"

    iget v3, p0, Lb3/n;->q:I

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    const-string v2, "diy items"

    iget v3, p0, Lb3/n;->r:I

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    const-string v2, "clear items"

    iget v3, p0, Lb3/n;->s:I

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    const-string v2, "undo remaining"

    iget v3, p0, Lb3/n;->x0:I

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    instance-of v1, v0, Lcom/magicalstory/game2048/MainActivity;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/magicalstory/game2048/MainActivity;

    iget-object v1, v0, Lcom/magicalstory/game2048/MainActivity;->s:Lb3/o;

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Lcom/magicalstory/game2048/MainActivity;->refreshItems()V

    :cond_0
    return-void
.end method
