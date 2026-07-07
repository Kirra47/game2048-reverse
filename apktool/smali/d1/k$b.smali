.class public Ld1/k$b;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld1/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final a:Lg1/a;

.field public final b:Lg1/a;

.field public final c:Lg1/a;

.field public final d:Lg1/a;

.field public final e:Ld1/m;

.field public final f:Lf0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf0/c<",
            "Ld1/l<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lg1/a;Lg1/a;Lg1/a;Lg1/a;Ld1/m;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ld1/k$b$a;

    invoke-direct {v0, p0}, Ld1/k$b$a;-><init>(Ld1/k$b;)V

    const/16 v1, 0x96

    invoke-static {v1, v0}, Ly1/a;->a(ILy1/a$b;)Lf0/c;

    move-result-object v0

    iput-object v0, p0, Ld1/k$b;->f:Lf0/c;

    iput-object p1, p0, Ld1/k$b;->a:Lg1/a;

    iput-object p2, p0, Ld1/k$b;->b:Lg1/a;

    iput-object p3, p0, Ld1/k$b;->c:Lg1/a;

    iput-object p4, p0, Ld1/k$b;->d:Lg1/a;

    iput-object p5, p0, Ld1/k$b;->e:Ld1/m;

    return-void
.end method
