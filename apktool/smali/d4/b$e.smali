.class public final Ld4/b$e;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lj4/w;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld4/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "e"
.end annotation


# instance fields
.field public final f:Lj4/k;

.field public g:Z

.field public final synthetic h:Ld4/b;


# direct methods
.method public constructor <init>(Ld4/b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Ld4/b$e;->h:Ld4/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lj4/k;

    .line 1
    iget-object p1, p1, Ld4/b;->g:Lj4/f;

    .line 2
    invoke-interface {p1}, Lj4/w;->c()Lj4/z;

    move-result-object p1

    invoke-direct {v0, p1}, Lj4/k;-><init>(Lj4/z;)V

    iput-object v0, p0, Ld4/b$e;->f:Lj4/k;

    return-void
.end method


# virtual methods
.method public c()Lj4/z;
    .locals 1

    iget-object v0, p0, Ld4/b$e;->f:Lj4/k;

    return-object v0
.end method

.method public close()V
    .locals 2

    iget-boolean v0, p0, Ld4/b$e;->g:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Ld4/b$e;->g:Z

    iget-object v0, p0, Ld4/b$e;->h:Ld4/b;

    iget-object v1, p0, Ld4/b$e;->f:Lj4/k;

    invoke-static {v0, v1}, Ld4/b;->i(Ld4/b;Lj4/k;)V

    iget-object v0, p0, Ld4/b$e;->h:Ld4/b;

    const/4 v1, 0x3

    .line 1
    iput v1, v0, Ld4/b;->a:I

    return-void
.end method

.method public flush()V
    .locals 1

    iget-boolean v0, p0, Ld4/b$e;->g:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Ld4/b$e;->h:Ld4/b;

    .line 1
    iget-object v0, v0, Ld4/b;->g:Lj4/f;

    .line 2
    invoke-interface {v0}, Lj4/f;->flush()V

    return-void
.end method

.method public w(Lj4/e;J)V
    .locals 7

    const-string v0, "source"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, Ld4/b$e;->g:Z

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_0

    .line 1
    iget-wide v1, p1, Lj4/e;->g:J

    const-wide/16 v3, 0x0

    move-wide v5, p2

    .line 2
    invoke-static/range {v1 .. v6}, Ly3/c;->c(JJJ)V

    iget-object v0, p0, Ld4/b$e;->h:Ld4/b;

    .line 3
    iget-object v0, v0, Ld4/b;->g:Lj4/f;

    .line 4
    invoke-interface {v0, p1, p2, p3}, Lj4/w;->w(Lj4/e;J)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "closed"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
