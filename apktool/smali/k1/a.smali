.class public Lk1/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements La1/k;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/res/Resources;La1/k;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lk1/a;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lk1/a;->c:Ljava/lang/Object;

    iput-object p2, p0, Lk1/a;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lm1/d;Le1/d;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lk1/a;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lk1/a;->b:Ljava/lang/Object;

    iput-object p2, p0, Lk1/a;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;IILa1/j;)Ld1/t;
    .locals 1

    iget v0, p0, Lk1/a;->a:I

    packed-switch v0, :pswitch_data_0

    goto :goto_0

    .line 1
    :pswitch_0
    iget-object v0, p0, Lk1/a;->b:Ljava/lang/Object;

    check-cast v0, La1/k;

    invoke-interface {v0, p1, p2, p3, p4}, La1/k;->a(Ljava/lang/Object;IILa1/j;)Ld1/t;

    move-result-object p1

    iget-object p2, p0, Lk1/a;->c:Ljava/lang/Object;

    check-cast p2, Landroid/content/res/Resources;

    invoke-static {p2, p1}, Lk1/c;->f(Landroid/content/res/Resources;Ld1/t;)Ld1/t;

    move-result-object p1

    return-object p1

    .line 2
    :goto_0
    check-cast p1, Landroid/net/Uri;

    .line 3
    iget-object p4, p0, Lk1/a;->b:Ljava/lang/Object;

    check-cast p4, Lm1/d;

    invoke-virtual {p4, p1}, Lm1/d;->c(Landroid/net/Uri;)Ld1/t;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_1

    :cond_0
    check-cast p1, Lm1/b;

    invoke-virtual {p1}, Lm1/b;->c()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/graphics/drawable/Drawable;

    iget-object p4, p0, Lk1/a;->c:Ljava/lang/Object;

    check-cast p4, Le1/d;

    invoke-static {p4, p1, p2, p3}, Lk1/k;->a(Le1/d;Landroid/graphics/drawable/Drawable;II)Ld1/t;

    move-result-object p1

    :goto_1
    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public b(Ljava/lang/Object;La1/j;)Z
    .locals 1

    iget v0, p0, Lk1/a;->a:I

    packed-switch v0, :pswitch_data_0

    goto :goto_0

    .line 1
    :pswitch_0
    iget-object v0, p0, Lk1/a;->b:Ljava/lang/Object;

    check-cast v0, La1/k;

    invoke-interface {v0, p1, p2}, La1/k;->b(Ljava/lang/Object;La1/j;)Z

    move-result p1

    return p1

    .line 2
    :goto_0
    check-cast p1, Landroid/net/Uri;

    .line 3
    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object p1

    const-string p2, "android.resource"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
