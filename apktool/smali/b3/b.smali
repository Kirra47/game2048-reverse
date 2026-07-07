.class public Lb3/b;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lb3/a;",
            ">;"
        }
    .end annotation
.end field

.field public final b:[[Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[[",
            "Ljava/util/ArrayList<",
            "Lb3/a;",
            ">;"
        }
    .end annotation
.end field

.field public c:I

.field public d:Z


# direct methods
.method public constructor <init>(II)V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lb3/b;->a:Ljava/util/ArrayList;

    const/4 v0, 0x0

    iput v0, p0, Lb3/b;->c:I

    iput-boolean v0, p0, Lb3/b;->d:Z

    const/4 v1, 0x2

    new-array v1, v1, [I

    const/4 v2, 0x1

    aput p2, v1, v2

    aput p1, v1, v0

    const-class v2, Ljava/util/ArrayList;

    invoke-static {v2, v1}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [[Ljava/util/ArrayList;

    iput-object v1, p0, Lb3/b;->b:[[Ljava/util/ArrayList;

    const/4 v1, 0x0

    :goto_0
    if-ge v1, p1, :cond_1

    const/4 v2, 0x0

    :goto_1
    if-ge v2, p2, :cond_0

    iget-object v3, p0, Lb3/b;->b:[[Ljava/util/ArrayList;

    aget-object v3, v3, v1

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    aput-object v4, v3, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method


# virtual methods
.method public a()V
    .locals 8

    iget-object v0, p0, Lb3/b;->b:[[Ljava/util/ArrayList;

    array-length v1, v0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v1, :cond_1

    aget-object v4, v0, v3

    array-length v5, v4

    const/4 v6, 0x0

    :goto_1
    if-ge v6, v5, :cond_0

    aget-object v7, v4, v6

    invoke-virtual {v7}, Ljava/util/ArrayList;->clear()V

    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lb3/b;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    iput v2, p0, Lb3/b;->c:I

    return-void
.end method

.method public b()Z
    .locals 3

    iget v0, p0, Lb3/b;->c:I

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iput-boolean v1, p0, Lb3/b;->d:Z

    return v1

    :cond_0
    iget-boolean v0, p0, Lb3/b;->d:Z

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    iput-boolean v2, p0, Lb3/b;->d:Z

    return v1

    :cond_1
    return v2
.end method

.method public c(IIIJJ[I)V
    .locals 13

    move-object v0, p0

    move v10, p1

    move v11, p2

    new-instance v12, Lb3/a;

    move-object v1, v12

    move v2, p1

    move v3, p2

    move/from16 v4, p3

    move-wide/from16 v5, p4

    move-wide/from16 v7, p6

    move-object/from16 v9, p8

    invoke-direct/range {v1 .. v9}, Lb3/a;-><init>(IIIJJ[I)V

    const/4 v1, -0x1

    if-ne v10, v1, :cond_0

    if-ne v11, v1, :cond_0

    iget-object v1, v0, Lb3/b;->a:Ljava/util/ArrayList;

    goto :goto_0

    :cond_0
    iget-object v1, v0, Lb3/b;->b:[[Ljava/util/ArrayList;

    aget-object v1, v1, v10

    aget-object v1, v1, v11

    :goto_0
    invoke-virtual {v1, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget v1, v0, Lb3/b;->c:I

    add-int/lit8 v1, v1, 0x1

    iput v1, v0, Lb3/b;->c:I

    return-void
.end method
