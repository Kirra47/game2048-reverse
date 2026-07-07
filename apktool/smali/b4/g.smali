.class public final Lb4/g;
.super Ls3/c;
.source ""

# interfaces
.implements Lr3/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ls3/c;",
        "Lr3/a<",
        "Ljava/util/List<",
        "+",
        "Ljava/security/cert/Certificate;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic g:Lx3/f;

.field public final synthetic h:Lx3/q;

.field public final synthetic i:Lx3/a;


# direct methods
.method public constructor <init>(Lx3/f;Lx3/q;Lx3/a;)V
    .locals 0

    iput-object p1, p0, Lb4/g;->g:Lx3/f;

    iput-object p2, p0, Lb4/g;->h:Lx3/q;

    iput-object p3, p0, Lb4/g;->i:Lx3/a;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Ls3/c;-><init>(I)V

    return-void
.end method


# virtual methods
.method public b()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lb4/g;->g:Lx3/f;

    .line 2
    iget-object v0, v0, Lx3/f;->b:Landroidx/activity/result/d;

    .line 3
    invoke-static {v0}, Ls/d;->x(Ljava/lang/Object;)V

    iget-object v1, p0, Lb4/g;->h:Lx3/q;

    invoke-virtual {v1}, Lx3/q;->c()Ljava/util/List;

    move-result-object v1

    iget-object v2, p0, Lb4/g;->i:Lx3/a;

    .line 4
    iget-object v2, v2, Lx3/a;->a:Lx3/s;

    .line 5
    iget-object v2, v2, Lx3/s;->e:Ljava/lang/String;

    .line 6
    invoke-virtual {v0, v1, v2}, Landroidx/activity/result/d;->i(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
