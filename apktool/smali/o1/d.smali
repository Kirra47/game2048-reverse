.class public Lo1/d;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements La1/m;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "La1/m<",
        "Lo1/c;",
        ">;"
    }
.end annotation


# instance fields
.field public final b:La1/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La1/m<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(La1/m;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La1/m<",
            "Landroid/graphics/Bitmap;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "Argument must not be null"

    .line 1
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iput-object p1, p0, Lo1/d;->b:La1/m;

    return-void
.end method


# virtual methods
.method public a(Ljava/security/MessageDigest;)V
    .locals 1

    iget-object v0, p0, Lo1/d;->b:La1/m;

    invoke-interface {v0, p1}, La1/h;->a(Ljava/security/MessageDigest;)V

    return-void
.end method

.method public b(Landroid/content/Context;Ld1/t;II)Ld1/t;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ld1/t<",
            "Lo1/c;",
            ">;II)",
            "Ld1/t<",
            "Lo1/c;",
            ">;"
        }
    .end annotation

    invoke-interface {p2}, Ld1/t;->c()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo1/c;

    invoke-static {p1}, Lx0/c;->b(Landroid/content/Context;)Lx0/c;

    move-result-object v1

    .line 1
    iget-object v1, v1, Lx0/c;->f:Le1/d;

    .line 2
    invoke-virtual {v0}, Lo1/c;->b()Landroid/graphics/Bitmap;

    move-result-object v2

    new-instance v3, Lk1/c;

    invoke-direct {v3, v2, v1}, Lk1/c;-><init>(Landroid/graphics/Bitmap;Le1/d;)V

    iget-object v1, p0, Lo1/d;->b:La1/m;

    invoke-interface {v1, p1, v3, p3, p4}, La1/m;->b(Landroid/content/Context;Ld1/t;II)Ld1/t;

    move-result-object p1

    invoke-virtual {v3, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_0

    invoke-virtual {v3}, Lk1/c;->a()V

    :cond_0
    invoke-interface {p1}, Ld1/t;->c()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/graphics/Bitmap;

    iget-object p3, p0, Lo1/d;->b:La1/m;

    .line 3
    iget-object p4, v0, Lo1/c;->f:Lo1/c$a;

    iget-object p4, p4, Lo1/c$a;->a:Lo1/e;

    invoke-virtual {p4, p3, p1}, Lo1/e;->d(La1/m;Landroid/graphics/Bitmap;)V

    return-object p2
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, Lo1/d;

    if-eqz v0, :cond_0

    check-cast p1, Lo1/d;

    iget-object v0, p0, Lo1/d;->b:La1/m;

    iget-object p1, p1, Lo1/d;->b:La1/m;

    invoke-interface {v0, p1}, La1/m;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public hashCode()I
    .locals 1

    iget-object v0, p0, Lo1/d;->b:La1/m;

    invoke-interface {v0}, La1/m;->hashCode()I

    move-result v0

    return v0
.end method
