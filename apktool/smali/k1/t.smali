.class public Lk1/t;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements La1/k;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk1/t$f;,
        Lk1/t$c;,
        Lk1/t$e;,
        Lk1/t$d;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "La1/k<",
        "TT;",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# static fields
.field public static final d:La1/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La1/i<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public static final e:La1/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La1/i<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final f:Lk1/t$d;


# instance fields
.field public final a:Lk1/t$e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk1/t$e<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Le1/d;

.field public final c:Lk1/t$d;


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    const-wide/16 v0, -0x1

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    new-instance v1, Lk1/t$a;

    invoke-direct {v1}, Lk1/t$a;-><init>()V

    .line 1
    new-instance v2, La1/i;

    const-string v3, "com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame"

    invoke-direct {v2, v3, v0, v1}, La1/i;-><init>(Ljava/lang/String;Ljava/lang/Object;La1/i$b;)V

    .line 2
    sput-object v2, Lk1/t;->d:La1/i;

    const/4 v0, 0x2

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v1, Lk1/t$b;

    invoke-direct {v1}, Lk1/t$b;-><init>()V

    .line 3
    new-instance v2, La1/i;

    const-string v3, "com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption"

    invoke-direct {v2, v3, v0, v1}, La1/i;-><init>(Ljava/lang/String;Ljava/lang/Object;La1/i$b;)V

    .line 4
    sput-object v2, Lk1/t;->e:La1/i;

    new-instance v0, Lk1/t$d;

    invoke-direct {v0}, Lk1/t$d;-><init>()V

    sput-object v0, Lk1/t;->f:Lk1/t$d;

    return-void
.end method

.method public constructor <init>(Le1/d;Lk1/t$e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Le1/d;",
            "Lk1/t$e<",
            "TT;>;)V"
        }
    .end annotation

    sget-object v0, Lk1/t;->f:Lk1/t$d;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lk1/t;->b:Le1/d;

    iput-object p2, p0, Lk1/t;->a:Lk1/t$e;

    iput-object v0, p0, Lk1/t;->c:Lk1/t$d;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;IILa1/j;)Ld1/t;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;II",
            "La1/j;",
            ")",
            "Ld1/t<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    sget-object v0, Lk1/t;->d:La1/i;

    invoke-virtual {p4, v0}, La1/j;->c(La1/i;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    const-wide/16 v0, 0x0

    cmp-long v4, v2, v0

    if-gez v4, :cond_1

    const-wide/16 v0, -0x1

    cmp-long v4, v2, v0

    if-nez v4, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Requested frame must be non-negative, or DEFAULT_FRAME, given: "

    invoke-static {p2, v2, v3}, Landroidx/activity/result/a;->g(Ljava/lang/String;J)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    sget-object v0, Lk1/t;->e:La1/i;

    invoke-virtual {p4, v0}, La1/j;->c(La1/i;)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Ljava/lang/Integer;

    if-nez p4, :cond_2

    const/4 p4, 0x2

    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    :cond_2
    iget-object v0, p0, Lk1/t;->c:Lk1/t$d;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1
    new-instance v0, Landroid/media/MediaMetadataRetriever;

    invoke-direct {v0}, Landroid/media/MediaMetadataRetriever;-><init>()V

    .line 2
    :try_start_0
    iget-object v1, p0, Lk1/t;->a:Lk1/t$e;

    invoke-interface {v1, v0, p1}, Lk1/t$e;->a(Landroid/media/MediaMetadataRetriever;Ljava/lang/Object;)V

    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    .line 3
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p4, 0x1b

    if-lt p1, p4, :cond_3

    const/high16 p1, -0x80000000

    if-eq p2, p1, :cond_3

    if-eq p3, p1, :cond_3

    move-object v1, v0

    move v5, p2

    move v6, p3

    invoke-virtual/range {v1 .. v6}, Landroid/media/MediaMetadataRetriever;->getScaledFrameAtTime(JIII)Landroid/graphics/Bitmap;

    move-result-object p1

    goto :goto_1

    :cond_3
    invoke-virtual {v0, v2, v3, v4}, Landroid/media/MediaMetadataRetriever;->getFrameAtTime(JI)Landroid/graphics/Bitmap;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    :goto_1
    invoke-virtual {v0}, Landroid/media/MediaMetadataRetriever;->release()V

    iget-object p2, p0, Lk1/t;->b:Le1/d;

    invoke-static {p1, p2}, Lk1/c;->g(Landroid/graphics/Bitmap;Le1/d;)Lk1/c;

    move-result-object p1

    return-object p1

    :catchall_0
    move-exception p1

    goto :goto_2

    :catch_0
    move-exception p1

    :try_start_1
    new-instance p2, Ljava/io/IOException;

    invoke-direct {p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_2
    invoke-virtual {v0}, Landroid/media/MediaMetadataRetriever;->release()V

    throw p1
.end method

.method public b(Ljava/lang/Object;La1/j;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "La1/j;",
            ")Z"
        }
    .end annotation

    const/4 p1, 0x1

    return p1
.end method
