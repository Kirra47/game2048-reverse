.class public final Ld1/v;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements La1/h;


# static fields
.field public static final j:Lx1/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lx1/e<",
            "Ljava/lang/Class<",
            "*>;[B>;"
        }
    .end annotation
.end field


# instance fields
.field public final b:Le1/b;

.field public final c:La1/h;

.field public final d:La1/h;

.field public final e:I

.field public final f:I

.field public final g:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public final h:La1/j;

.field public final i:La1/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La1/m<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 3

    new-instance v0, Lx1/e;

    const-wide/16 v1, 0x32

    invoke-direct {v0, v1, v2}, Lx1/e;-><init>(J)V

    sput-object v0, Ld1/v;->j:Lx1/e;

    return-void
.end method

.method public constructor <init>(Le1/b;La1/h;La1/h;IILa1/m;Ljava/lang/Class;La1/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Le1/b;",
            "La1/h;",
            "La1/h;",
            "II",
            "La1/m<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;",
            "La1/j;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld1/v;->b:Le1/b;

    iput-object p2, p0, Ld1/v;->c:La1/h;

    iput-object p3, p0, Ld1/v;->d:La1/h;

    iput p4, p0, Ld1/v;->e:I

    iput p5, p0, Ld1/v;->f:I

    iput-object p6, p0, Ld1/v;->i:La1/m;

    iput-object p7, p0, Ld1/v;->g:Ljava/lang/Class;

    iput-object p8, p0, Ld1/v;->h:La1/j;

    return-void
.end method


# virtual methods
.method public a(Ljava/security/MessageDigest;)V
    .locals 4

    iget-object v0, p0, Ld1/v;->b:Le1/b;

    const-class v1, [B

    const/16 v2, 0x8

    invoke-interface {v0, v2, v1}, Le1/b;->c(ILjava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    invoke-static {v0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v1

    iget v2, p0, Ld1/v;->e:I

    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    move-result-object v1

    iget v2, p0, Ld1/v;->f:I

    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->array()[B

    iget-object v1, p0, Ld1/v;->d:La1/h;

    invoke-interface {v1, p1}, La1/h;->a(Ljava/security/MessageDigest;)V

    iget-object v1, p0, Ld1/v;->c:La1/h;

    invoke-interface {v1, p1}, La1/h;->a(Ljava/security/MessageDigest;)V

    invoke-virtual {p1, v0}, Ljava/security/MessageDigest;->update([B)V

    iget-object v1, p0, Ld1/v;->i:La1/m;

    if-eqz v1, :cond_0

    invoke-interface {v1, p1}, La1/h;->a(Ljava/security/MessageDigest;)V

    :cond_0
    iget-object v1, p0, Ld1/v;->h:La1/j;

    invoke-virtual {v1, p1}, La1/j;->a(Ljava/security/MessageDigest;)V

    .line 1
    sget-object v1, Ld1/v;->j:Lx1/e;

    iget-object v2, p0, Ld1/v;->g:Ljava/lang/Class;

    invoke-virtual {v1, v2}, Lx1/e;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [B

    if-nez v2, :cond_1

    iget-object v2, p0, Ld1/v;->g:Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v2

    sget-object v3, La1/h;->a:Ljava/nio/charset/Charset;

    invoke-virtual {v2, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v2

    iget-object v3, p0, Ld1/v;->g:Ljava/lang/Class;

    invoke-virtual {v1, v3, v2}, Lx1/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    :cond_1
    invoke-virtual {p1, v2}, Ljava/security/MessageDigest;->update([B)V

    iget-object p1, p0, Ld1/v;->b:Le1/b;

    invoke-interface {p1, v0}, Le1/b;->d(Ljava/lang/Object;)V

    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    instance-of v0, p1, Ld1/v;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Ld1/v;

    iget v0, p0, Ld1/v;->f:I

    iget v2, p1, Ld1/v;->f:I

    if-ne v0, v2, :cond_0

    iget v0, p0, Ld1/v;->e:I

    iget v2, p1, Ld1/v;->e:I

    if-ne v0, v2, :cond_0

    iget-object v0, p0, Ld1/v;->i:La1/m;

    iget-object v2, p1, Ld1/v;->i:La1/m;

    invoke-static {v0, v2}, Lx1/h;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ld1/v;->g:Ljava/lang/Class;

    iget-object v2, p1, Ld1/v;->g:Ljava/lang/Class;

    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ld1/v;->c:La1/h;

    iget-object v2, p1, Ld1/v;->c:La1/h;

    invoke-interface {v0, v2}, La1/h;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ld1/v;->d:La1/h;

    iget-object v2, p1, Ld1/v;->d:La1/h;

    invoke-interface {v0, v2}, La1/h;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ld1/v;->h:La1/j;

    iget-object p1, p1, Ld1/v;->h:La1/j;

    invoke-virtual {v0, p1}, La1/j;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 v1, 0x1

    :cond_0
    return v1
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Ld1/v;->c:La1/h;

    invoke-interface {v0}, La1/h;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Ld1/v;->d:La1/h;

    invoke-interface {v1}, La1/h;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget v0, p0, Ld1/v;->e:I

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget v0, p0, Ld1/v;->f:I

    add-int/2addr v1, v0

    iget-object v0, p0, Ld1/v;->i:La1/m;

    if-eqz v0, :cond_0

    mul-int/lit8 v1, v1, 0x1f

    invoke-interface {v0}, La1/m;->hashCode()I

    move-result v0

    add-int/2addr v1, v0

    :cond_0
    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, Ld1/v;->g:Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Ld1/v;->h:La1/j;

    invoke-virtual {v1}, La1/j;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    const-string v0, "ResourceCacheKey{sourceKey="

    invoke-static {v0}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Ld1/v;->c:La1/h;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", signature="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Ld1/v;->d:La1/h;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", width="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Ld1/v;->e:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", height="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Ld1/v;->f:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", decodedResourceClass="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Ld1/v;->g:Ljava/lang/Class;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", transformation=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Ld1/v;->i:La1/m;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x27

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string v1, ", options="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Ld1/v;->h:La1/j;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
