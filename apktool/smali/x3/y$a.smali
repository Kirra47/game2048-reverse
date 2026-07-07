.class public Lx3/y$a;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx3/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public a:Lx3/x;

.field public b:Lx3/w;

.field public c:I

.field public d:Ljava/lang/String;

.field public e:Lx3/q;

.field public f:Lx3/r$a;

.field public g:Lx3/a0;

.field public h:Lx3/y;

.field public i:Lx3/y;

.field public j:Lx3/y;

.field public k:J

.field public l:J

.field public m:Lb4/c;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Lx3/y$a;->c:I

    new-instance v0, Lx3/r$a;

    invoke-direct {v0}, Lx3/r$a;-><init>()V

    iput-object v0, p0, Lx3/y$a;->f:Lx3/r$a;

    return-void
.end method

.method public constructor <init>(Lx3/y;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Lx3/y$a;->c:I

    .line 1
    iget-object v0, p1, Lx3/y;->f:Lx3/x;

    .line 2
    iput-object v0, p0, Lx3/y$a;->a:Lx3/x;

    .line 3
    iget-object v0, p1, Lx3/y;->g:Lx3/w;

    .line 4
    iput-object v0, p0, Lx3/y$a;->b:Lx3/w;

    .line 5
    iget v0, p1, Lx3/y;->i:I

    .line 6
    iput v0, p0, Lx3/y$a;->c:I

    .line 7
    iget-object v0, p1, Lx3/y;->h:Ljava/lang/String;

    .line 8
    iput-object v0, p0, Lx3/y$a;->d:Ljava/lang/String;

    .line 9
    iget-object v0, p1, Lx3/y;->j:Lx3/q;

    .line 10
    iput-object v0, p0, Lx3/y$a;->e:Lx3/q;

    .line 11
    iget-object v0, p1, Lx3/y;->k:Lx3/r;

    .line 12
    invoke-virtual {v0}, Lx3/r;->c()Lx3/r$a;

    move-result-object v0

    iput-object v0, p0, Lx3/y$a;->f:Lx3/r$a;

    .line 13
    iget-object v0, p1, Lx3/y;->l:Lx3/a0;

    .line 14
    iput-object v0, p0, Lx3/y$a;->g:Lx3/a0;

    .line 15
    iget-object v0, p1, Lx3/y;->m:Lx3/y;

    .line 16
    iput-object v0, p0, Lx3/y$a;->h:Lx3/y;

    .line 17
    iget-object v0, p1, Lx3/y;->n:Lx3/y;

    .line 18
    iput-object v0, p0, Lx3/y$a;->i:Lx3/y;

    .line 19
    iget-object v0, p1, Lx3/y;->o:Lx3/y;

    .line 20
    iput-object v0, p0, Lx3/y$a;->j:Lx3/y;

    .line 21
    iget-wide v0, p1, Lx3/y;->p:J

    .line 22
    iput-wide v0, p0, Lx3/y$a;->k:J

    .line 23
    iget-wide v0, p1, Lx3/y;->q:J

    .line 24
    iput-wide v0, p0, Lx3/y$a;->l:J

    .line 25
    iget-object p1, p1, Lx3/y;->r:Lb4/c;

    .line 26
    iput-object p1, p0, Lx3/y$a;->m:Lb4/c;

    return-void
.end method


# virtual methods
.method public a()Lx3/y;
    .locals 18

    move-object/from16 v0, p0

    iget v5, v0, Lx3/y$a;->c:I

    if-ltz v5, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_4

    iget-object v2, v0, Lx3/y$a;->a:Lx3/x;

    if-eqz v2, :cond_3

    iget-object v3, v0, Lx3/y$a;->b:Lx3/w;

    if-eqz v3, :cond_2

    iget-object v4, v0, Lx3/y$a;->d:Ljava/lang/String;

    if-eqz v4, :cond_1

    iget-object v6, v0, Lx3/y$a;->e:Lx3/q;

    iget-object v1, v0, Lx3/y$a;->f:Lx3/r$a;

    invoke-virtual {v1}, Lx3/r$a;->b()Lx3/r;

    move-result-object v7

    iget-object v8, v0, Lx3/y$a;->g:Lx3/a0;

    iget-object v9, v0, Lx3/y$a;->h:Lx3/y;

    iget-object v10, v0, Lx3/y$a;->i:Lx3/y;

    iget-object v11, v0, Lx3/y$a;->j:Lx3/y;

    iget-wide v12, v0, Lx3/y$a;->k:J

    iget-wide v14, v0, Lx3/y$a;->l:J

    iget-object v1, v0, Lx3/y$a;->m:Lb4/c;

    new-instance v17, Lx3/y;

    move-object/from16 v16, v1

    move-object/from16 v1, v17

    invoke-direct/range {v1 .. v16}, Lx3/y;-><init>(Lx3/x;Lx3/w;Ljava/lang/String;ILx3/q;Lx3/r;Lx3/a0;Lx3/y;Lx3/y;Lx3/y;JJLb4/c;)V

    return-object v17

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "message == null"

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "protocol == null"

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_3
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "request == null"

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_4
    const-string v1, "code < 0: "

    invoke-static {v1}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget v2, v0, Lx3/y$a;->c:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/IllegalStateException;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2
.end method

.method public b(Lx3/y;)Lx3/y$a;
    .locals 1

    const-string v0, "cacheResponse"

    invoke-virtual {p0, v0, p1}, Lx3/y$a;->c(Ljava/lang/String;Lx3/y;)V

    iput-object p1, p0, Lx3/y$a;->i:Lx3/y;

    return-object p0
.end method

.method public final c(Ljava/lang/String;Lx3/y;)V
    .locals 2

    if-eqz p2, :cond_8

    .line 1
    iget-object v0, p2, Lx3/y;->l:Lx3/a0;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_7

    .line 2
    iget-object v0, p2, Lx3/y;->m:Lx3/y;

    if-nez v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    if-eqz v0, :cond_6

    .line 3
    iget-object v0, p2, Lx3/y;->n:Lx3/y;

    if-nez v0, :cond_2

    const/4 v0, 0x1

    goto :goto_2

    :cond_2
    const/4 v0, 0x0

    :goto_2
    if-eqz v0, :cond_5

    .line 4
    iget-object p2, p2, Lx3/y;->o:Lx3/y;

    if-nez p2, :cond_3

    const/4 v1, 0x1

    :cond_3
    if-eqz v1, :cond_4

    goto :goto_3

    :cond_4
    const-string p2, ".priorResponse != null"

    .line 5
    invoke-static {p1, p2}, Landroidx/activity/result/a;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_5
    const-string p2, ".cacheResponse != null"

    invoke-static {p1, p2}, Landroidx/activity/result/a;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_6
    const-string p2, ".networkResponse != null"

    invoke-static {p1, p2}, Landroidx/activity/result/a;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_7
    const-string p2, ".body != null"

    invoke-static {p1, p2}, Landroidx/activity/result/a;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_8
    :goto_3
    return-void
.end method

.method public d(Lx3/r;)Lx3/y$a;
    .locals 0

    invoke-virtual {p1}, Lx3/r;->c()Lx3/r$a;

    move-result-object p1

    iput-object p1, p0, Lx3/y$a;->f:Lx3/r$a;

    return-object p0
.end method

.method public e(Ljava/lang/String;)Lx3/y$a;
    .locals 1

    const-string v0, "message"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lx3/y$a;->d:Ljava/lang/String;

    return-object p0
.end method

.method public f(Lx3/w;)Lx3/y$a;
    .locals 1

    const-string v0, "protocol"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lx3/y$a;->b:Lx3/w;

    return-object p0
.end method

.method public g(Lx3/x;)Lx3/y$a;
    .locals 1

    const-string v0, "request"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lx3/y$a;->a:Lx3/x;

    return-object p0
.end method
