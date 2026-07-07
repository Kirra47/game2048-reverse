.class public Lm1/e;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements La1/k;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lm1/e;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;IILa1/j;)Ld1/t;
    .locals 0

    iget p2, p0, Lm1/e;->a:I

    packed-switch p2, :pswitch_data_0

    goto :goto_1

    .line 1
    :pswitch_0
    check-cast p1, Landroid/graphics/drawable/Drawable;

    if-eqz p1, :cond_0

    .line 2
    new-instance p2, Lm1/c;

    const/4 p3, 0x0

    invoke-direct {p2, p1, p3}, Lm1/c;-><init>(Landroid/graphics/drawable/Drawable;I)V

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    return-object p2

    .line 3
    :goto_1
    check-cast p1, Ljava/io/File;

    .line 4
    new-instance p2, Ln1/a;

    invoke-direct {p2, p1}, Ln1/a;-><init>(Ljava/io/File;)V

    return-object p2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public bridge synthetic b(Ljava/lang/Object;La1/j;)Z
    .locals 1

    iget p2, p0, Lm1/e;->a:I

    const/4 v0, 0x1

    packed-switch p2, :pswitch_data_0

    goto :goto_0

    .line 1
    :pswitch_0
    check-cast p1, Landroid/graphics/drawable/Drawable;

    return v0

    .line 2
    :goto_0
    check-cast p1, Ljava/io/File;

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
