.class public Lk1/q;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements La1/k;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk1/q$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "La1/k<",
        "Ljava/io/InputStream;",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lk1/j;

.field public final b:Le1/b;


# direct methods
.method public constructor <init>(Lk1/j;Le1/b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lk1/q;->a:Lk1/j;

    iput-object p2, p0, Lk1/q;->b:Le1/b;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;IILa1/j;)Ld1/t;
    .locals 9

    check-cast p1, Ljava/io/InputStream;

    .line 1
    instance-of v0, p1, Lk1/o;

    if-eqz v0, :cond_0

    check-cast p1, Lk1/o;

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    new-instance v0, Lk1/o;

    iget-object v1, p0, Lk1/q;->b:Le1/b;

    invoke-direct {v0, p1, v1}, Lk1/o;-><init>(Ljava/io/InputStream;Le1/b;)V

    const/4 p1, 0x1

    move-object p1, v0

    const/4 v0, 0x1

    .line 2
    :goto_0
    sget-object v1, Lx1/c;->h:Ljava/util/Queue;

    monitor-enter v1

    :try_start_0
    move-object v2, v1

    check-cast v2, Ljava/util/ArrayDeque;

    invoke-virtual {v2}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lx1/c;

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-nez v2, :cond_1

    new-instance v2, Lx1/c;

    invoke-direct {v2}, Lx1/c;-><init>()V

    .line 3
    :cond_1
    iput-object p1, v2, Lx1/c;->f:Ljava/io/InputStream;

    .line 4
    new-instance v4, Lx1/f;

    invoke-direct {v4, v2}, Lx1/f;-><init>(Ljava/io/InputStream;)V

    new-instance v8, Lk1/q$a;

    invoke-direct {v8, p1, v2}, Lk1/q$a;-><init>(Lk1/o;Lx1/c;)V

    :try_start_1
    iget-object v3, p0, Lk1/q;->a:Lk1/j;

    move v5, p2

    move v6, p3

    move-object v7, p4

    invoke-virtual/range {v3 .. v8}, Lk1/j;->a(Ljava/io/InputStream;IILa1/j;Lk1/j$b;)Ld1/t;

    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v2}, Lx1/c;->y()V

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Lk1/o;->z()V

    :cond_2
    return-object p2

    :catchall_0
    move-exception p2

    invoke-virtual {v2}, Lx1/c;->y()V

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Lk1/o;->z()V

    :cond_3
    throw p2

    :catchall_1
    move-exception p1

    .line 5
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw p1
.end method

.method public b(Ljava/lang/Object;La1/j;)Z
    .locals 0

    check-cast p1, Ljava/io/InputStream;

    .line 1
    iget-object p1, p0, Lk1/q;->a:Lk1/j;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p1, 0x1

    return p1
.end method
