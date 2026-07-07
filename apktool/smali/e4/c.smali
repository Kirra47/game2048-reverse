.class public final Le4/c;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final d:Lj4/h;

.field public static final e:Lj4/h;

.field public static final f:Lj4/h;

.field public static final g:Lj4/h;

.field public static final h:Lj4/h;

.field public static final i:Lj4/h;


# instance fields
.field public final a:I

.field public final b:Lj4/h;

.field public final c:Lj4/h;


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    sget-object v0, Lj4/h;->j:Lj4/h$a;

    const-string v1, ":"

    invoke-virtual {v0, v1}, Lj4/h$a;->b(Ljava/lang/String;)Lj4/h;

    move-result-object v1

    sput-object v1, Le4/c;->d:Lj4/h;

    const-string v1, ":status"

    invoke-virtual {v0, v1}, Lj4/h$a;->b(Ljava/lang/String;)Lj4/h;

    move-result-object v1

    sput-object v1, Le4/c;->e:Lj4/h;

    const-string v1, ":method"

    invoke-virtual {v0, v1}, Lj4/h$a;->b(Ljava/lang/String;)Lj4/h;

    move-result-object v1

    sput-object v1, Le4/c;->f:Lj4/h;

    const-string v1, ":path"

    invoke-virtual {v0, v1}, Lj4/h$a;->b(Ljava/lang/String;)Lj4/h;

    move-result-object v1

    sput-object v1, Le4/c;->g:Lj4/h;

    const-string v1, ":scheme"

    invoke-virtual {v0, v1}, Lj4/h$a;->b(Ljava/lang/String;)Lj4/h;

    move-result-object v1

    sput-object v1, Le4/c;->h:Lj4/h;

    const-string v1, ":authority"

    invoke-virtual {v0, v1}, Lj4/h$a;->b(Ljava/lang/String;)Lj4/h;

    move-result-object v0

    sput-object v0, Le4/c;->i:Lj4/h;

    return-void
.end method

.method public constructor <init>(Lj4/h;Lj4/h;)V
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le4/c;->b:Lj4/h;

    iput-object p2, p0, Le4/c;->c:Lj4/h;

    .line 1
    invoke-virtual {p1}, Lj4/h;->c()I

    move-result p1

    add-int/lit8 p1, p1, 0x20

    invoke-virtual {p2}, Lj4/h;->c()I

    move-result p2

    add-int/2addr p1, p2

    .line 2
    iput p1, p0, Le4/c;->a:I

    return-void
.end method

.method public constructor <init>(Lj4/h;Ljava/lang/String;)V
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lj4/h;->j:Lj4/h$a;

    invoke-virtual {v0, p2}, Lj4/h$a;->b(Ljava/lang/String;)Lj4/h;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Le4/c;-><init>(Lj4/h;Lj4/h;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lj4/h;->j:Lj4/h$a;

    invoke-virtual {v0, p1}, Lj4/h$a;->b(Ljava/lang/String;)Lj4/h;

    move-result-object p1

    invoke-virtual {v0, p2}, Lj4/h$a;->b(Ljava/lang/String;)Lj4/h;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Le4/c;-><init>(Lj4/h;Lj4/h;)V

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 2

    if-eq p0, p1, :cond_1

    instance-of v0, p1, Le4/c;

    if-eqz v0, :cond_0

    check-cast p1, Le4/c;

    iget-object v0, p0, Le4/c;->b:Lj4/h;

    iget-object v1, p1, Le4/c;->b:Lj4/h;

    invoke-static {v0, v1}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Le4/c;->c:Lj4/h;

    iget-object p1, p1, Le4/c;->c:Lj4/h;

    invoke-static {v0, p1}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    return p1
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Le4/c;->b:Lj4/h;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lj4/h;->hashCode()I

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Le4/c;->c:Lj4/h;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Lj4/h;->hashCode()I

    move-result v1

    :cond_1
    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Le4/c;->b:Lj4/h;

    invoke-virtual {v1}, Lj4/h;->j()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ": "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Le4/c;->c:Lj4/h;

    invoke-virtual {v1}, Lj4/h;->j()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
