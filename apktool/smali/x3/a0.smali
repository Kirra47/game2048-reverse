.class public abstract Lx3/a0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/io/Closeable;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract A()Lx3/u;
.end method

.method public abstract B()Lj4/g;
.end method

.method public final C()Ljava/lang/String;
    .locals 3

    invoke-virtual {p0}, Lx3/a0;->B()Lj4/g;

    move-result-object v0

    :try_start_0
    invoke-virtual {p0}, Lx3/a0;->y()Ljava/nio/charset/Charset;

    move-result-object v1

    invoke-static {v0, v1}, Ly3/c;->r(Lj4/g;Ljava/nio/charset/Charset;)Ljava/nio/charset/Charset;

    move-result-object v1

    invoke-interface {v0, v1}, Lj4/g;->v(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v2, 0x0

    invoke-static {v0, v2}, Lv2/e;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    return-object v1

    :catchall_0
    move-exception v1

    :try_start_1
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v2

    invoke-static {v0, v1}, Lv2/e;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v2
.end method

.method public close()V
    .locals 1

    invoke-virtual {p0}, Lx3/a0;->B()Lj4/g;

    move-result-object v0

    invoke-static {v0}, Ly3/c;->d(Ljava/io/Closeable;)V

    return-void
.end method

.method public final y()Ljava/nio/charset/Charset;
    .locals 8

    invoke-virtual {p0}, Lx3/a0;->A()Lx3/u;

    move-result-object v0

    if-eqz v0, :cond_4

    sget-object v1, Lw3/a;->a:Ljava/nio/charset/Charset;

    .line 1
    iget-object v2, v0, Lx3/u;->b:[Ljava/lang/String;

    const-string v3, "$this$indices"

    .line 2
    invoke-static {v2, v3}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, Lu3/c;

    .line 3
    array-length v2, v2

    add-int/lit8 v2, v2, -0x1

    const/4 v4, 0x0

    .line 4
    invoke-direct {v3, v4, v2}, Lu3/c;-><init>(II)V

    const/4 v2, 0x2

    .line 5
    invoke-static {v3, v2}, Lv2/e;->V(Lu3/a;I)Lu3/a;

    move-result-object v2

    .line 6
    iget v3, v2, Lu3/a;->f:I

    .line 7
    iget v4, v2, Lu3/a;->g:I

    .line 8
    iget v2, v2, Lu3/a;->h:I

    if-ltz v2, :cond_0

    if-gt v3, v4, :cond_2

    goto :goto_0

    :cond_0
    if-lt v3, v4, :cond_2

    .line 9
    :goto_0
    iget-object v5, v0, Lx3/u;->b:[Ljava/lang/String;

    aget-object v5, v5, v3

    const/4 v6, 0x1

    const-string v7, "charset"

    invoke-static {v5, v7, v6}, Lw3/g;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v5

    if-eqz v5, :cond_1

    iget-object v0, v0, Lx3/u;->b:[Ljava/lang/String;

    add-int/2addr v3, v6

    aget-object v0, v0, v3

    goto :goto_1

    :cond_1
    if-eq v3, v4, :cond_2

    add-int/2addr v3, v2

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    :goto_1
    if-eqz v0, :cond_3

    .line 10
    :try_start_0
    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_3
    if-eqz v1, :cond_4

    goto :goto_2

    .line 11
    :cond_4
    sget-object v1, Lw3/a;->a:Ljava/nio/charset/Charset;

    :goto_2
    return-object v1
.end method

.method public abstract z()J
.end method
