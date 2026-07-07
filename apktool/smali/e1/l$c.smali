.class public Le1/l$c;
.super Le1/c;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le1/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Le1/c<",
        "Le1/l$b;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Le1/c;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Le1/k;
    .locals 1

    .line 1
    new-instance v0, Le1/l$b;

    invoke-direct {v0, p0}, Le1/l$b;-><init>(Le1/l$c;)V

    return-object v0
.end method

.method public d(ILandroid/graphics/Bitmap$Config;)Le1/l$b;
    .locals 1

    invoke-virtual {p0}, Le1/c;->b()Le1/k;

    move-result-object v0

    check-cast v0, Le1/l$b;

    .line 1
    iput p1, v0, Le1/l$b;->b:I

    iput-object p2, v0, Le1/l$b;->c:Landroid/graphics/Bitmap$Config;

    return-object v0
.end method
