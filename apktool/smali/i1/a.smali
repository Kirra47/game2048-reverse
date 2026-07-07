.class public Li1/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lh1/m;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li1/a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lh1/m<",
        "Lh1/f;",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# static fields
.field public static final b:La1/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La1/i<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Lh1/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh1/l<",
            "Lh1/f;",
            "Lh1/f;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    const/16 v0, 0x9c4

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const-string v1, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout"

    invoke-static {v1, v0}, La1/i;->a(Ljava/lang/String;Ljava/lang/Object;)La1/i;

    move-result-object v0

    sput-object v0, Li1/a;->b:La1/i;

    return-void
.end method

.method public constructor <init>(Lh1/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh1/l<",
            "Lh1/f;",
            "Lh1/f;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Li1/a;->a:Lh1/l;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;IILa1/j;)Lh1/m$a;
    .locals 1

    check-cast p1, Lh1/f;

    .line 1
    iget-object p2, p0, Li1/a;->a:Lh1/l;

    if-eqz p2, :cond_1

    const/4 p3, 0x0

    .line 2
    invoke-static {p1, p3, p3}, Lh1/l$b;->a(Ljava/lang/Object;II)Lh1/l$b;

    move-result-object v0

    iget-object p2, p2, Lh1/l;->a:Lx1/e;

    invoke-virtual {p2, v0}, Lx1/e;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {v0}, Lh1/l$b;->b()V

    .line 3
    check-cast p2, Lh1/f;

    if-nez p2, :cond_0

    iget-object p2, p0, Li1/a;->a:Lh1/l;

    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    invoke-static {p1, p3, p3}, Lh1/l$b;->a(Ljava/lang/Object;II)Lh1/l$b;

    move-result-object p3

    iget-object p2, p2, Lh1/l;->a:Lx1/e;

    invoke-virtual {p2, p3, p1}, Lx1/e;->d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    move-object p1, p2

    .line 5
    :cond_1
    :goto_0
    sget-object p2, Li1/a;->b:La1/i;

    invoke-virtual {p4, p2}, La1/j;->c(La1/i;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    new-instance p3, Lh1/m$a;

    new-instance p4, Lb1/h;

    invoke-direct {p4, p1, p2}, Lb1/h;-><init>(Lh1/f;I)V

    invoke-direct {p3, p1, p4}, Lh1/m$a;-><init>(La1/h;Lb1/c;)V

    return-object p3
.end method

.method public bridge synthetic b(Ljava/lang/Object;)Z
    .locals 0

    check-cast p1, Lh1/f;

    const/4 p1, 0x1

    return p1
.end method
