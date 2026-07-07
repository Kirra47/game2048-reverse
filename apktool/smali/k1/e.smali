.class public Lk1/e;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements La1/k;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lk1/e;->a:I

    iput-object p1, p0, Lk1/e;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;IILa1/j;)Ld1/t;
    .locals 7

    iget v0, p0, Lk1/e;->a:I

    packed-switch v0, :pswitch_data_0

    goto :goto_0

    .line 1
    :pswitch_0
    check-cast p1, Ljava/nio/ByteBuffer;

    .line 2
    sget v0, Lx1/a;->a:I

    .line 3
    new-instance v2, Lx1/a$a;

    invoke-direct {v2, p1}, Lx1/a$a;-><init>(Ljava/nio/ByteBuffer;)V

    .line 4
    iget-object p1, p0, Lk1/e;->b:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lk1/j;

    .line 5
    sget-object v6, Lk1/j;->k:Lk1/j$b;

    move v3, p2

    move v4, p3

    move-object v5, p4

    invoke-virtual/range {v1 .. v6}, Lk1/j;->a(Ljava/io/InputStream;IILa1/j;Lk1/j$b;)Ld1/t;

    move-result-object p1

    return-object p1

    .line 6
    :goto_0
    check-cast p1, Lz0/a;

    .line 7
    invoke-interface {p1}, Lz0/a;->c()Landroid/graphics/Bitmap;

    move-result-object p1

    iget-object p2, p0, Lk1/e;->b:Ljava/lang/Object;

    check-cast p2, Le1/d;

    invoke-static {p1, p2}, Lk1/c;->g(Landroid/graphics/Bitmap;Le1/d;)Lk1/c;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public b(Ljava/lang/Object;La1/j;)Z
    .locals 1

    iget p2, p0, Lk1/e;->a:I

    const/4 v0, 0x1

    packed-switch p2, :pswitch_data_0

    goto :goto_0

    .line 1
    :pswitch_0
    check-cast p1, Ljava/nio/ByteBuffer;

    .line 2
    iget-object p1, p0, Lk1/e;->b:Ljava/lang/Object;

    check-cast p1, Lk1/j;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return v0

    .line 3
    :goto_0
    check-cast p1, Lz0/a;

    return v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
