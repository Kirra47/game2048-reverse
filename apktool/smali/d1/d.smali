.class public final Ld1/d;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements La1/h;


# instance fields
.field public final b:La1/h;

.field public final c:La1/h;


# direct methods
.method public constructor <init>(La1/h;La1/h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld1/d;->b:La1/h;

    iput-object p2, p0, Ld1/d;->c:La1/h;

    return-void
.end method


# virtual methods
.method public a(Ljava/security/MessageDigest;)V
    .locals 1

    iget-object v0, p0, Ld1/d;->b:La1/h;

    invoke-interface {v0, p1}, La1/h;->a(Ljava/security/MessageDigest;)V

    iget-object v0, p0, Ld1/d;->c:La1/h;

    invoke-interface {v0, p1}, La1/h;->a(Ljava/security/MessageDigest;)V

    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    instance-of v0, p1, Ld1/d;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Ld1/d;

    iget-object v0, p0, Ld1/d;->b:La1/h;

    iget-object v2, p1, Ld1/d;->b:La1/h;

    invoke-interface {v0, v2}, La1/h;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ld1/d;->c:La1/h;

    iget-object p1, p1, Ld1/d;->c:La1/h;

    invoke-interface {v0, p1}, La1/h;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 v1, 0x1

    :cond_0
    return v1
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Ld1/d;->b:La1/h;

    invoke-interface {v0}, La1/h;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Ld1/d;->c:La1/h;

    invoke-interface {v1}, La1/h;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    const-string v0, "DataCacheKey{sourceKey="

    invoke-static {v0}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Ld1/d;->b:La1/h;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", signature="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Ld1/d;->c:La1/h;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
