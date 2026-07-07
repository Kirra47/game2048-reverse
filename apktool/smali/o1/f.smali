.class public final Lo1/f;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final a:La1/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La1/i<",
            "La1/b;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:La1/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La1/i<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    sget-object v0, La1/b;->g:La1/b;

    const-string v1, "com.bumptech.glide.load.resource.gif.GifOptions.DecodeFormat"

    invoke-static {v1, v0}, La1/i;->a(Ljava/lang/String;Ljava/lang/Object;)La1/i;

    move-result-object v0

    sput-object v0, Lo1/f;->a:La1/i;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v1, "com.bumptech.glide.load.resource.gif.GifOptions.DisableAnimation"

    invoke-static {v1, v0}, La1/i;->a(Ljava/lang/String;Ljava/lang/Object;)La1/i;

    move-result-object v0

    sput-object v0, Lo1/f;->b:La1/i;

    return-void
.end method
