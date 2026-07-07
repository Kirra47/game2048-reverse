.class public Ld1/k$b$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ly1/a$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld1/k$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ly1/a$b<",
        "Ld1/l<",
        "*>;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ld1/k$b;


# direct methods
.method public constructor <init>(Ld1/k$b;)V
    .locals 0

    iput-object p1, p0, Ld1/k$b$a;->a:Ld1/k$b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 8

    .line 1
    new-instance v7, Ld1/l;

    iget-object v0, p0, Ld1/k$b$a;->a:Ld1/k$b;

    iget-object v1, v0, Ld1/k$b;->a:Lg1/a;

    iget-object v2, v0, Ld1/k$b;->b:Lg1/a;

    iget-object v3, v0, Ld1/k$b;->c:Lg1/a;

    iget-object v4, v0, Ld1/k$b;->d:Lg1/a;

    iget-object v5, v0, Ld1/k$b;->e:Ld1/m;

    iget-object v6, v0, Ld1/k$b;->f:Lf0/c;

    move-object v0, v7

    invoke-direct/range {v0 .. v6}, Ld1/l;-><init>(Lg1/a;Lg1/a;Lg1/a;Lg1/a;Ld1/m;Lf0/c;)V

    return-object v7
.end method
