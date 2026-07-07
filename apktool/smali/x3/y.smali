.class public final Lx3/y;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx3/y$a;
    }
.end annotation


# instance fields
.field public final f:Lx3/x;

.field public final g:Lx3/w;

.field public final h:Ljava/lang/String;

.field public final i:I

.field public final j:Lx3/q;

.field public final k:Lx3/r;

.field public final l:Lx3/a0;

.field public final m:Lx3/y;

.field public final n:Lx3/y;

.field public final o:Lx3/y;

.field public final p:J

.field public final q:J

.field public final r:Lb4/c;


# direct methods
.method public constructor <init>(Lx3/x;Lx3/w;Ljava/lang/String;ILx3/q;Lx3/r;Lx3/a0;Lx3/y;Lx3/y;Lx3/y;JJLb4/c;)V
    .locals 6

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p6

    const-string v5, "request"

    invoke-static {p1, v5}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "protocol"

    invoke-static {p2, v5}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "message"

    invoke-static {p3, v5}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "headers"

    invoke-static {p6, v5}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, Lx3/y;->f:Lx3/x;

    iput-object v2, v0, Lx3/y;->g:Lx3/w;

    iput-object v3, v0, Lx3/y;->h:Ljava/lang/String;

    move v1, p4

    iput v1, v0, Lx3/y;->i:I

    move-object v1, p5

    iput-object v1, v0, Lx3/y;->j:Lx3/q;

    iput-object v4, v0, Lx3/y;->k:Lx3/r;

    move-object v1, p7

    iput-object v1, v0, Lx3/y;->l:Lx3/a0;

    move-object v1, p8

    iput-object v1, v0, Lx3/y;->m:Lx3/y;

    move-object v1, p9

    iput-object v1, v0, Lx3/y;->n:Lx3/y;

    move-object/from16 v1, p10

    iput-object v1, v0, Lx3/y;->o:Lx3/y;

    move-wide/from16 v1, p11

    iput-wide v1, v0, Lx3/y;->p:J

    move-wide/from16 v1, p13

    iput-wide v1, v0, Lx3/y;->q:J

    move-object/from16 v1, p15

    iput-object v1, v0, Lx3/y;->r:Lb4/c;

    return-void
.end method

.method public static y(Lx3/y;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;
    .locals 0

    const/4 p2, 0x0

    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1
    iget-object p0, p0, Lx3/y;->k:Lx3/r;

    invoke-virtual {p0, p1}, Lx3/r;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_0

    move-object p2, p0

    :cond_0
    return-object p2
.end method


# virtual methods
.method public close()V
    .locals 2

    iget-object v0, p0, Lx3/y;->l:Lx3/a0;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lx3/a0;->close()V

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "response is not eligible for a body and must not be closed"

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    const-string v0, "Response{protocol="

    invoke-static {v0}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Lx3/y;->g:Lx3/w;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", code="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lx3/y;->i:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", message="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lx3/y;->h:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", url="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lx3/y;->f:Lx3/x;

    .line 1
    iget-object v1, v1, Lx3/x;->b:Lx3/s;

    .line 2
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
