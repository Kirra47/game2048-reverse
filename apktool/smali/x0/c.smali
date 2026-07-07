.class public Lx0/c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/content/ComponentCallbacks2;


# static fields
.field public static volatile n:Lx0/c;

.field public static volatile o:Z


# instance fields
.field public final f:Le1/d;

.field public final g:Lf1/i;

.field public final h:Lx0/e;

.field public final i:Lx0/g;

.field public final j:Le1/b;

.field public final k:Lq1/j;

.field public final l:Lq1/c;

.field public final m:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lx0/i;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Ld1/k;Lf1/i;Le1/d;Le1/b;Lq1/j;Lq1/c;ILt1/d;Ljava/util/Map;)V
    .locals 25
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ld1/k;",
            "Lf1/i;",
            "Le1/d;",
            "Le1/b;",
            "Lq1/j;",
            "Lq1/c;",
            "I",
            "Lt1/d;",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Lx0/j<",
            "**>;>;)V"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p4

    move-object/from16 v4, p5

    const-class v3, Lz0/a;

    const-class v5, Ljava/lang/String;

    const-class v6, Ljava/lang/Integer;

    const-class v7, [B

    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    iput-object v8, v1, Lx0/c;->m:Ljava/util/List;

    iput-object v2, v1, Lx0/c;->f:Le1/d;

    iput-object v4, v1, Lx0/c;->j:Le1/b;

    move-object/from16 v8, p3

    iput-object v8, v1, Lx0/c;->g:Lf1/i;

    move-object/from16 v8, p6

    iput-object v8, v1, Lx0/c;->k:Lq1/j;

    move-object/from16 v8, p7

    iput-object v8, v1, Lx0/c;->l:Lq1/c;

    move-object/from16 v8, p9

    .line 1
    iget-object v9, v8, Lt1/d;->v:La1/j;

    .line 2
    sget-object v10, Lk1/j;->f:La1/i;

    invoke-virtual {v9, v10}, La1/j;->c(La1/i;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, La1/b;

    .line 3
    new-instance v9, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v10

    invoke-direct {v9, v10}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 4
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v9

    new-instance v10, Lx0/g;

    invoke-direct {v10}, Lx0/g;-><init>()V

    iput-object v10, v1, Lx0/c;->i:Lx0/g;

    new-instance v11, Lk1/h;

    invoke-direct {v11}, Lk1/h;-><init>()V

    .line 5
    iget-object v12, v10, Lx0/g;->g:Ld/r;

    .line 6
    monitor-enter v12

    :try_start_0
    iget-object v13, v12, Ld/r;->g:Ljava/lang/Object;

    check-cast v13, Ljava/util/List;

    invoke-interface {v13, v11}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v12

    .line 7
    new-instance v11, Lk1/j;

    invoke-virtual {v10}, Lx0/g;->e()Ljava/util/List;

    move-result-object v12

    invoke-virtual {v9}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v13

    invoke-direct {v11, v12, v13, v2, v4}, Lk1/j;-><init>(Ljava/util/List;Landroid/util/DisplayMetrics;Le1/d;Le1/b;)V

    new-instance v12, Lo1/a;

    invoke-virtual {v10}, Lx0/g;->e()Ljava/util/List;

    move-result-object v13

    invoke-direct {v12, v0, v13, v2, v4}, Lo1/a;-><init>(Landroid/content/Context;Ljava/util/List;Le1/d;Le1/b;)V

    .line 8
    new-instance v13, Lk1/t;

    new-instance v14, Lk1/t$f;

    invoke-direct {v14}, Lk1/t$f;-><init>()V

    invoke-direct {v13, v2, v14}, Lk1/t;-><init>(Le1/d;Lk1/t$e;)V

    .line 9
    new-instance v14, Lk1/e;

    const/4 v15, 0x0

    invoke-direct {v14, v11, v15}, Lk1/e;-><init>(Ljava/lang/Object;I)V

    new-instance v15, Lk1/q;

    invoke-direct {v15, v11, v4}, Lk1/q;-><init>(Lk1/j;Le1/b;)V

    new-instance v11, Lm1/d;

    invoke-direct {v11, v0}, Lm1/d;-><init>(Landroid/content/Context;)V

    new-instance v8, Lh1/r$c;

    invoke-direct {v8, v9}, Lh1/r$c;-><init>(Landroid/content/res/Resources;)V

    new-instance v1, Lh1/r$d;

    invoke-direct {v1, v9}, Lh1/r$d;-><init>(Landroid/content/res/Resources;)V

    move-object/from16 v16, v7

    new-instance v7, Lh1/r$b;

    invoke-direct {v7, v9}, Lh1/r$b;-><init>(Landroid/content/res/Resources;)V

    new-instance v0, Lh1/r$a;

    invoke-direct {v0, v9}, Lh1/r$a;-><init>(Landroid/content/res/Resources;)V

    move-object/from16 v17, v5

    new-instance v5, Lk1/b;

    invoke-direct {v5}, Lk1/b;-><init>()V

    move-object/from16 p6, v0

    new-instance v0, Lp1/a;

    invoke-direct {v0}, Lp1/a;-><init>()V

    move-object/from16 p7, v0

    new-instance v0, Lv2/e;

    invoke-direct {v0}, Lv2/e;-><init>()V

    move-object/from16 v18, v0

    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    move-object/from16 v19, v0

    const-class v0, Ljava/nio/ByteBuffer;

    move-object/from16 v20, v1

    new-instance v1, Lv2/e;

    invoke-direct {v1}, Lv2/e;-><init>()V

    invoke-virtual {v10, v0, v1}, Lx0/g;->a(Ljava/lang/Class;La1/d;)Lx0/g;

    const-class v0, Ljava/io/InputStream;

    new-instance v1, Ld/r;

    invoke-direct {v1, v4}, Ld/r;-><init>(Le1/b;)V

    invoke-virtual {v10, v0, v1}, Lx0/g;->a(Ljava/lang/Class;La1/d;)Lx0/g;

    const-string v0, "Bitmap"

    const-class v1, Ljava/nio/ByteBuffer;

    move-object/from16 v21, v6

    const-class v6, Landroid/graphics/Bitmap;

    invoke-virtual {v10, v0, v1, v6, v14}, Lx0/g;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;La1/k;)Lx0/g;

    const-string v0, "Bitmap"

    const-class v1, Ljava/io/InputStream;

    const-class v6, Landroid/graphics/Bitmap;

    invoke-virtual {v10, v0, v1, v6, v15}, Lx0/g;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;La1/k;)Lx0/g;

    const-string v0, "Bitmap"

    const-class v1, Landroid/os/ParcelFileDescriptor;

    const-class v6, Landroid/graphics/Bitmap;

    invoke-virtual {v10, v0, v1, v6, v13}, Lx0/g;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;La1/k;)Lx0/g;

    const-string v0, "Bitmap"

    const-class v1, Landroid/content/res/AssetFileDescriptor;

    const-class v6, Landroid/graphics/Bitmap;

    move-object/from16 v22, v7

    .line 10
    new-instance v7, Lk1/t;

    move-object/from16 v23, v8

    new-instance v8, Lk1/t$c;

    move-object/from16 v24, v11

    const/4 v11, 0x0

    invoke-direct {v8, v11}, Lk1/t$c;-><init>(Lk1/t$a;)V

    invoke-direct {v7, v2, v8}, Lk1/t;-><init>(Le1/d;Lk1/t$e;)V

    .line 11
    invoke-virtual {v10, v0, v1, v6, v7}, Lx0/g;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;La1/k;)Lx0/g;

    const-class v0, Landroid/graphics/Bitmap;

    const-class v1, Landroid/graphics/Bitmap;

    sget-object v6, Lh1/t$a;->a:Lh1/t$a;

    invoke-virtual {v10, v0, v1, v6}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-string v0, "Bitmap"

    const-class v1, Landroid/graphics/Bitmap;

    const-class v7, Landroid/graphics/Bitmap;

    new-instance v8, Lk1/s;

    invoke-direct {v8}, Lk1/s;-><init>()V

    invoke-virtual {v10, v0, v1, v7, v8}, Lx0/g;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;La1/k;)Lx0/g;

    const-class v0, Landroid/graphics/Bitmap;

    invoke-virtual {v10, v0, v5}, Lx0/g;->b(Ljava/lang/Class;La1/l;)Lx0/g;

    const-string v0, "BitmapDrawable"

    const-class v1, Ljava/nio/ByteBuffer;

    const-class v7, Landroid/graphics/drawable/BitmapDrawable;

    new-instance v8, Lk1/a;

    invoke-direct {v8, v9, v14}, Lk1/a;-><init>(Landroid/content/res/Resources;La1/k;)V

    invoke-virtual {v10, v0, v1, v7, v8}, Lx0/g;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;La1/k;)Lx0/g;

    const-string v0, "BitmapDrawable"

    const-class v1, Ljava/io/InputStream;

    const-class v7, Landroid/graphics/drawable/BitmapDrawable;

    new-instance v8, Lk1/a;

    invoke-direct {v8, v9, v15}, Lk1/a;-><init>(Landroid/content/res/Resources;La1/k;)V

    invoke-virtual {v10, v0, v1, v7, v8}, Lx0/g;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;La1/k;)Lx0/g;

    const-string v0, "BitmapDrawable"

    const-class v1, Landroid/os/ParcelFileDescriptor;

    const-class v7, Landroid/graphics/drawable/BitmapDrawable;

    new-instance v8, Lk1/a;

    invoke-direct {v8, v9, v13}, Lk1/a;-><init>(Landroid/content/res/Resources;La1/k;)V

    invoke-virtual {v10, v0, v1, v7, v8}, Lx0/g;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;La1/k;)Lx0/g;

    const-class v0, Landroid/graphics/drawable/BitmapDrawable;

    new-instance v1, Landroidx/appcompat/widget/y;

    invoke-direct {v1, v2, v5}, Landroidx/appcompat/widget/y;-><init>(Le1/d;La1/l;)V

    invoke-virtual {v10, v0, v1}, Lx0/g;->b(Ljava/lang/Class;La1/l;)Lx0/g;

    const-string v0, "Gif"

    const-class v1, Ljava/io/InputStream;

    const-class v5, Lo1/c;

    new-instance v7, Lo1/g;

    invoke-virtual {v10}, Lx0/g;->e()Ljava/util/List;

    move-result-object v8

    invoke-direct {v7, v8, v12, v4}, Lo1/g;-><init>(Ljava/util/List;La1/k;Le1/b;)V

    invoke-virtual {v10, v0, v1, v5, v7}, Lx0/g;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;La1/k;)Lx0/g;

    const-string v0, "Gif"

    const-class v1, Ljava/nio/ByteBuffer;

    const-class v5, Lo1/c;

    invoke-virtual {v10, v0, v1, v5, v12}, Lx0/g;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;La1/k;)Lx0/g;

    const-class v0, Lo1/c;

    new-instance v1, Ls/d;

    invoke-direct {v1}, Ls/d;-><init>()V

    invoke-virtual {v10, v0, v1}, Lx0/g;->b(Ljava/lang/Class;La1/l;)Lx0/g;

    invoke-virtual {v10, v3, v3, v6}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-string v0, "Bitmap"

    const-class v1, Landroid/graphics/Bitmap;

    new-instance v5, Lk1/e;

    const/4 v7, 0x1

    invoke-direct {v5, v2, v7}, Lk1/e;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v10, v0, v3, v1, v5}, Lx0/g;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;La1/k;)Lx0/g;

    const-class v0, Landroid/net/Uri;

    const-class v1, Landroid/graphics/drawable/Drawable;

    const-string v3, "legacy_append"

    move-object/from16 v5, v24

    .line 12
    invoke-virtual {v10, v3, v0, v1, v5}, Lx0/g;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;La1/k;)Lx0/g;

    .line 13
    const-class v0, Landroid/net/Uri;

    const-class v1, Landroid/graphics/Bitmap;

    new-instance v3, Lk1/a;

    invoke-direct {v3, v5, v2}, Lk1/a;-><init>(Lm1/d;Le1/d;)V

    const-string v5, "legacy_append"

    .line 14
    invoke-virtual {v10, v5, v0, v1, v3}, Lx0/g;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;La1/k;)Lx0/g;

    .line 15
    new-instance v0, Ll1/a$a;

    invoke-direct {v0}, Ll1/a$a;-><init>()V

    invoke-virtual {v10, v0}, Lx0/g;->g(Lb1/d$a;)Lx0/g;

    const-class v0, Ljava/io/File;

    const-class v1, Ljava/nio/ByteBuffer;

    new-instance v3, Lh1/c$b;

    invoke-direct {v3}, Lh1/c$b;-><init>()V

    invoke-virtual {v10, v0, v1, v3}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Ljava/io/File;

    const-class v1, Ljava/io/InputStream;

    new-instance v3, Lh1/e$e;

    invoke-direct {v3}, Lh1/e$e;-><init>()V

    invoke-virtual {v10, v0, v1, v3}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Ljava/io/File;

    const-class v1, Ljava/io/File;

    new-instance v3, Lm1/e;

    invoke-direct {v3, v7}, Lm1/e;-><init>(I)V

    const-string v5, "legacy_append"

    .line 16
    invoke-virtual {v10, v5, v0, v1, v3}, Lx0/g;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;La1/k;)Lx0/g;

    .line 17
    const-class v0, Ljava/io/File;

    const-class v1, Landroid/os/ParcelFileDescriptor;

    new-instance v3, Lh1/e$b;

    invoke-direct {v3}, Lh1/e$b;-><init>()V

    invoke-virtual {v10, v0, v1, v3}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Ljava/io/File;

    const-class v1, Ljava/io/File;

    invoke-virtual {v10, v0, v1, v6}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    new-instance v0, Lb1/i$a;

    invoke-direct {v0, v4}, Lb1/i$a;-><init>(Le1/b;)V

    invoke-virtual {v10, v0}, Lx0/g;->g(Lb1/d$a;)Lx0/g;

    sget-object v0, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const-class v1, Ljava/io/InputStream;

    move-object/from16 v3, v23

    invoke-virtual {v10, v0, v1, v3}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v1, Landroid/os/ParcelFileDescriptor;

    move-object/from16 v5, v22

    invoke-virtual {v10, v0, v1, v5}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v1, Ljava/io/InputStream;

    move-object/from16 v7, v21

    invoke-virtual {v10, v7, v1, v3}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v1, Landroid/os/ParcelFileDescriptor;

    invoke-virtual {v10, v7, v1, v5}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v1, Landroid/net/Uri;

    move-object/from16 v3, v20

    invoke-virtual {v10, v7, v1, v3}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v1, Landroid/content/res/AssetFileDescriptor;

    move-object/from16 v5, p6

    invoke-virtual {v10, v0, v1, v5}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v1, Landroid/content/res/AssetFileDescriptor;

    invoke-virtual {v10, v7, v1, v5}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v1, Landroid/net/Uri;

    invoke-virtual {v10, v0, v1, v3}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Ljava/io/InputStream;

    new-instance v1, Lh1/d$c;

    invoke-direct {v1}, Lh1/d$c;-><init>()V

    move-object/from16 v3, v17

    invoke-virtual {v10, v3, v0, v1}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Ljava/io/InputStream;

    new-instance v1, Lh1/s$c;

    invoke-direct {v1}, Lh1/s$c;-><init>()V

    invoke-virtual {v10, v3, v0, v1}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Landroid/os/ParcelFileDescriptor;

    new-instance v1, Lh1/s$b;

    invoke-direct {v1}, Lh1/s$b;-><init>()V

    invoke-virtual {v10, v3, v0, v1}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Landroid/content/res/AssetFileDescriptor;

    new-instance v1, Lh1/s$a;

    invoke-direct {v1}, Lh1/s$a;-><init>()V

    invoke-virtual {v10, v3, v0, v1}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Landroid/net/Uri;

    const-class v1, Ljava/io/InputStream;

    new-instance v3, Li1/b$a;

    invoke-direct {v3}, Li1/b$a;-><init>()V

    invoke-virtual {v10, v0, v1, v3}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Landroid/net/Uri;

    const-class v1, Ljava/io/InputStream;

    new-instance v3, Lh1/a$c;

    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v5

    invoke-direct {v3, v5}, Lh1/a$c;-><init>(Landroid/content/res/AssetManager;)V

    invoke-virtual {v10, v0, v1, v3}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Landroid/net/Uri;

    const-class v1, Landroid/os/ParcelFileDescriptor;

    new-instance v3, Lh1/a$b;

    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v5

    invoke-direct {v3, v5}, Lh1/a$b;-><init>(Landroid/content/res/AssetManager;)V

    invoke-virtual {v10, v0, v1, v3}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Landroid/net/Uri;

    const-class v1, Ljava/io/InputStream;

    new-instance v3, Li1/c$a;

    move-object/from16 v5, p1

    invoke-direct {v3, v5}, Li1/c$a;-><init>(Landroid/content/Context;)V

    invoke-virtual {v10, v0, v1, v3}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Landroid/net/Uri;

    const-class v1, Ljava/io/InputStream;

    new-instance v3, Li1/d$a;

    invoke-direct {v3, v5}, Li1/d$a;-><init>(Landroid/content/Context;)V

    invoke-virtual {v10, v0, v1, v3}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Landroid/net/Uri;

    const-class v1, Ljava/io/InputStream;

    new-instance v3, Lh1/u$d;

    move-object/from16 v7, v19

    invoke-direct {v3, v7}, Lh1/u$d;-><init>(Landroid/content/ContentResolver;)V

    invoke-virtual {v10, v0, v1, v3}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Landroid/net/Uri;

    const-class v1, Landroid/os/ParcelFileDescriptor;

    new-instance v3, Lh1/u$b;

    invoke-direct {v3, v7}, Lh1/u$b;-><init>(Landroid/content/ContentResolver;)V

    invoke-virtual {v10, v0, v1, v3}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Landroid/net/Uri;

    const-class v1, Landroid/content/res/AssetFileDescriptor;

    new-instance v3, Lh1/u$a;

    invoke-direct {v3, v7}, Lh1/u$a;-><init>(Landroid/content/ContentResolver;)V

    invoke-virtual {v10, v0, v1, v3}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Landroid/net/Uri;

    const-class v1, Ljava/io/InputStream;

    new-instance v3, Lh1/v$a;

    invoke-direct {v3}, Lh1/v$a;-><init>()V

    invoke-virtual {v10, v0, v1, v3}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Ljava/net/URL;

    const-class v1, Ljava/io/InputStream;

    new-instance v3, Li1/e$a;

    invoke-direct {v3}, Li1/e$a;-><init>()V

    invoke-virtual {v10, v0, v1, v3}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Landroid/net/Uri;

    const-class v1, Ljava/io/File;

    new-instance v3, Lh1/j$a;

    invoke-direct {v3, v5}, Lh1/j$a;-><init>(Landroid/content/Context;)V

    invoke-virtual {v10, v0, v1, v3}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Lh1/f;

    const-class v1, Ljava/io/InputStream;

    new-instance v3, Li1/a$a;

    invoke-direct {v3}, Li1/a$a;-><init>()V

    invoke-virtual {v10, v0, v1, v3}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Ljava/nio/ByteBuffer;

    new-instance v1, Lh1/b$a;

    invoke-direct {v1}, Lh1/b$a;-><init>()V

    move-object/from16 v3, v16

    invoke-virtual {v10, v3, v0, v1}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Ljava/io/InputStream;

    new-instance v1, Lh1/b$d;

    invoke-direct {v1}, Lh1/b$d;-><init>()V

    invoke-virtual {v10, v3, v0, v1}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Landroid/net/Uri;

    const-class v1, Landroid/net/Uri;

    invoke-virtual {v10, v0, v1, v6}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Landroid/graphics/drawable/Drawable;

    const-class v1, Landroid/graphics/drawable/Drawable;

    invoke-virtual {v10, v0, v1, v6}, Lx0/g;->c(Ljava/lang/Class;Ljava/lang/Class;Lh1/n;)Lx0/g;

    const-class v0, Landroid/graphics/drawable/Drawable;

    const-class v1, Landroid/graphics/drawable/Drawable;

    new-instance v6, Lm1/e;

    const/4 v7, 0x0

    invoke-direct {v6, v7}, Lm1/e;-><init>(I)V

    const-string v7, "legacy_append"

    .line 18
    invoke-virtual {v10, v7, v0, v1, v6}, Lx0/g;->d(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;La1/k;)Lx0/g;

    .line 19
    const-class v0, Landroid/graphics/Bitmap;

    const-class v1, Landroid/graphics/drawable/BitmapDrawable;

    new-instance v6, Ld/r;

    invoke-direct {v6, v9}, Ld/r;-><init>(Landroid/content/res/Resources;)V

    invoke-virtual {v10, v0, v1, v6}, Lx0/g;->h(Ljava/lang/Class;Ljava/lang/Class;Lp1/b;)Lx0/g;

    const-class v0, Landroid/graphics/Bitmap;

    move-object/from16 v1, p7

    invoke-virtual {v10, v0, v3, v1}, Lx0/g;->h(Ljava/lang/Class;Ljava/lang/Class;Lp1/b;)Lx0/g;

    const-class v0, Landroid/graphics/drawable/Drawable;

    new-instance v6, Landroidx/fragment/app/h0;

    move-object/from16 v7, v18

    invoke-direct {v6, v2, v1, v7}, Landroidx/fragment/app/h0;-><init>(Le1/d;Lp1/b;Lp1/b;)V

    invoke-virtual {v10, v0, v3, v6}, Lx0/g;->h(Ljava/lang/Class;Ljava/lang/Class;Lp1/b;)Lx0/g;

    const-class v0, Lo1/c;

    invoke-virtual {v10, v0, v3, v7}, Lx0/g;->h(Ljava/lang/Class;Ljava/lang/Class;Lp1/b;)Lx0/g;

    new-instance v6, Ls/d;

    invoke-direct {v6}, Ls/d;-><init>()V

    new-instance v0, Lx0/e;

    move-object v2, v0

    move-object/from16 v3, p1

    move-object/from16 v4, p5

    move-object v5, v10

    move-object/from16 v7, p9

    move-object/from16 v8, p10

    move-object/from16 v9, p2

    move/from16 v10, p8

    invoke-direct/range {v2 .. v10}, Lx0/e;-><init>(Landroid/content/Context;Le1/b;Lx0/g;Ls/d;Lt1/d;Ljava/util/Map;Ld1/k;I)V

    move-object/from16 v1, p0

    iput-object v0, v1, Lx0/c;->h:Lx0/e;

    return-void

    :catchall_0
    move-exception v0

    .line 20
    monitor-exit v12

    throw v0
.end method

.method public static a(Landroid/content/Context;)V
    .locals 24

    sget-boolean v0, Lx0/c;->o:Z

    if-nez v0, :cond_18

    const/4 v0, 0x1

    sput-boolean v0, Lx0/c;->o:Z

    .line 1
    new-instance v1, Lx0/d;

    invoke-direct {v1}, Lx0/d;-><init>()V

    const-string v2, "Glide"

    .line 2
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v14

    const/4 v15, 0x0

    const/4 v3, 0x0

    :try_start_0
    const-string v4, "com.bumptech.glide.GeneratedAppGlideModuleImpl"

    .line 3
    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    new-array v5, v15, [Ljava/lang/Class;

    invoke-virtual {v4, v5}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v4

    new-array v5, v15, [Ljava/lang/Object;

    invoke-virtual {v4, v5}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lx0/a;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-static {v0}, Lx0/c;->c(Ljava/lang/Exception;)V

    throw v3

    :catch_1
    move-exception v0

    invoke-static {v0}, Lx0/c;->c(Ljava/lang/Exception;)V

    throw v3

    :catch_2
    move-exception v0

    invoke-static {v0}, Lx0/c;->c(Ljava/lang/Exception;)V

    throw v3

    :catch_3
    move-exception v0

    invoke-static {v0}, Lx0/c;->c(Ljava/lang/Exception;)V

    throw v3

    :catch_4
    nop

    const/4 v4, 0x5

    invoke-static {v2, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v4

    if-eqz v4, :cond_0

    const-string v4, "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored"

    invoke-static {v2, v4}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    move-object v4, v3

    .line 4
    :goto_0
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    const-string v5, "ManifestParser"

    const/4 v6, 0x3

    .line 5
    invoke-static {v5, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v7

    if-eqz v7, :cond_1

    const-string v7, "Loading Glide modules"

    invoke-static {v5, v7}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    :try_start_1
    invoke-virtual {v14}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v7

    invoke-virtual {v14}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v8

    const/16 v9, 0x80

    invoke-virtual {v7, v8, v9}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    move-result-object v7

    iget-object v8, v7, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    if-nez v8, :cond_2

    invoke-static {v5, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v7

    if-eqz v7, :cond_6

    const-string v7, "Got null app info metadata"

    invoke-static {v5, v7}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_2

    :cond_2
    const/4 v8, 0x2

    invoke-static {v5, v8}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v8

    if-eqz v8, :cond_3

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "Got app info metadata: "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v9, v7, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v5, v8}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_3
    iget-object v8, v7, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    invoke-virtual {v8}, Landroid/os/Bundle;->keySet()Ljava/util/Set;

    move-result-object v8

    invoke-interface {v8}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_4
    :goto_1
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_5

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    const-string v10, "GlideModule"

    iget-object v11, v7, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    invoke-virtual {v11, v9}, Landroid/os/Bundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v11

    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_4

    invoke-static {v9}, Lr1/c;->a(Ljava/lang/String;)Lr1/b;

    move-result-object v10

    invoke-virtual {v13, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {v5, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v10

    if-eqz v10, :cond_4

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "Loaded Glide module: "

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-static {v5, v9}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_5

    goto :goto_1

    :cond_5
    invoke-static {v5, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v7

    if-eqz v7, :cond_6

    const-string v7, "Finished loading Glide modules"

    invoke-static {v5, v7}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_6
    :goto_2
    if-eqz v4, :cond_9

    .line 6
    invoke-virtual {v4}, Lx0/a;->t()Ljava/util/Set;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Set;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_9

    invoke-virtual {v4}, Lx0/a;->t()Ljava/util/Set;

    move-result-object v4

    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_9

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lr1/b;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v8

    invoke-interface {v4, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_7

    goto :goto_3

    :cond_7
    invoke-static {v2, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v8

    if-eqz v8, :cond_8

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "AppGlideModule excludes manifest GlideModule: "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v2, v7}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_8
    invoke-interface {v5}, Ljava/util/Iterator;->remove()V

    goto :goto_3

    :cond_9
    invoke-static {v2, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v4

    if-eqz v4, :cond_a

    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_a

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lr1/b;

    const-string v6, "Discovered GlideModule from manifest: "

    invoke-static {v6}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v2, v5}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_4

    .line 7
    :cond_a
    iput-object v3, v1, Lx0/d;->l:Lq1/j$b;

    .line 8
    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_b

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lr1/b;

    invoke-interface {v3, v14, v1}, Lr1/a;->e(Landroid/content/Context;Lx0/d;)V

    goto :goto_5

    .line 9
    :cond_b
    iget-object v2, v1, Lx0/d;->f:Lg1/a;

    if-nez v2, :cond_c

    .line 10
    invoke-static {}, Lg1/a;->a()I

    move-result v5

    sget-object v2, Lg1/a$b;->a:Lg1/a$b;

    .line 11
    new-instance v11, Lg1/a;

    new-instance v12, Ljava/util/concurrent/ThreadPoolExecutor;

    sget-object v8, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    new-instance v9, Ljava/util/concurrent/PriorityBlockingQueue;

    invoke-direct {v9}, Ljava/util/concurrent/PriorityBlockingQueue;-><init>()V

    new-instance v10, Lg1/a$a;

    const-string v3, "source"

    invoke-direct {v10, v3, v2, v15}, Lg1/a$a;-><init>(Ljava/lang/String;Lg1/a$b;Z)V

    const-wide/16 v6, 0x0

    move-object v3, v12

    move v4, v5

    invoke-direct/range {v3 .. v10}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    invoke-direct {v11, v12}, Lg1/a;-><init>(Ljava/util/concurrent/ExecutorService;)V

    .line 12
    iput-object v11, v1, Lx0/d;->f:Lg1/a;

    :cond_c
    iget-object v2, v1, Lx0/d;->g:Lg1/a;

    if-nez v2, :cond_d

    .line 13
    sget-object v2, Lg1/a$b;->a:Lg1/a$b;

    .line 14
    new-instance v3, Lg1/a;

    new-instance v12, Ljava/util/concurrent/ThreadPoolExecutor;

    sget-object v9, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    new-instance v10, Ljava/util/concurrent/PriorityBlockingQueue;

    invoke-direct {v10}, Ljava/util/concurrent/PriorityBlockingQueue;-><init>()V

    new-instance v11, Lg1/a$a;

    const-string v4, "disk-cache"

    invoke-direct {v11, v4, v2, v0}, Lg1/a$a;-><init>(Ljava/lang/String;Lg1/a$b;Z)V

    const-wide/16 v7, 0x0

    const/4 v6, 0x1

    move-object v4, v12

    move v5, v6

    invoke-direct/range {v4 .. v11}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    invoke-direct {v3, v12}, Lg1/a;-><init>(Ljava/util/concurrent/ExecutorService;)V

    .line 15
    iput-object v3, v1, Lx0/d;->g:Lg1/a;

    :cond_d
    iget-object v2, v1, Lx0/d;->m:Lg1/a;

    if-nez v2, :cond_e

    invoke-static {}, Lg1/a;->b()Lg1/a;

    move-result-object v2

    iput-object v2, v1, Lx0/d;->m:Lg1/a;

    :cond_e
    iget-object v2, v1, Lx0/d;->i:Lf1/j;

    if-nez v2, :cond_f

    new-instance v2, Lf1/j$a;

    invoke-direct {v2, v14}, Lf1/j$a;-><init>(Landroid/content/Context;)V

    .line 16
    new-instance v3, Lf1/j;

    invoke-direct {v3, v2}, Lf1/j;-><init>(Lf1/j$a;)V

    .line 17
    iput-object v3, v1, Lx0/d;->i:Lf1/j;

    :cond_f
    iget-object v2, v1, Lx0/d;->j:Lq1/c;

    if-nez v2, :cond_10

    new-instance v2, Lq1/e;

    invoke-direct {v2}, Lq1/e;-><init>()V

    iput-object v2, v1, Lx0/d;->j:Lq1/c;

    :cond_10
    iget-object v2, v1, Lx0/d;->c:Le1/d;

    if-nez v2, :cond_12

    iget-object v2, v1, Lx0/d;->i:Lf1/j;

    .line 18
    iget v2, v2, Lf1/j;->a:I

    if-lez v2, :cond_11

    .line 19
    new-instance v3, Le1/i;

    int-to-long v4, v2

    invoke-direct {v3, v4, v5}, Le1/i;-><init>(J)V

    iput-object v3, v1, Lx0/d;->c:Le1/d;

    goto :goto_6

    :cond_11
    new-instance v2, Le1/e;

    invoke-direct {v2}, Le1/e;-><init>()V

    iput-object v2, v1, Lx0/d;->c:Le1/d;

    :cond_12
    :goto_6
    iget-object v2, v1, Lx0/d;->d:Le1/b;

    if-nez v2, :cond_13

    new-instance v2, Le1/h;

    iget-object v3, v1, Lx0/d;->i:Lf1/j;

    .line 20
    iget v3, v3, Lf1/j;->d:I

    .line 21
    invoke-direct {v2, v3}, Le1/h;-><init>(I)V

    iput-object v2, v1, Lx0/d;->d:Le1/b;

    :cond_13
    iget-object v2, v1, Lx0/d;->e:Lf1/i;

    if-nez v2, :cond_14

    new-instance v2, Lf1/h;

    iget-object v3, v1, Lx0/d;->i:Lf1/j;

    .line 22
    iget v3, v3, Lf1/j;->b:I

    int-to-long v3, v3

    .line 23
    invoke-direct {v2, v3, v4}, Lf1/h;-><init>(J)V

    iput-object v2, v1, Lx0/d;->e:Lf1/i;

    :cond_14
    iget-object v2, v1, Lx0/d;->h:Lf1/a$a;

    if-nez v2, :cond_15

    new-instance v2, Lf1/g;

    invoke-direct {v2, v14}, Lf1/g;-><init>(Landroid/content/Context;)V

    iput-object v2, v1, Lx0/d;->h:Lf1/a$a;

    :cond_15
    iget-object v2, v1, Lx0/d;->b:Ld1/k;

    if-nez v2, :cond_16

    new-instance v2, Ld1/k;

    iget-object v4, v1, Lx0/d;->e:Lf1/i;

    iget-object v5, v1, Lx0/d;->h:Lf1/a$a;

    iget-object v6, v1, Lx0/d;->g:Lg1/a;

    iget-object v7, v1, Lx0/d;->f:Lg1/a;

    .line 24
    new-instance v8, Lg1/a;

    new-instance v3, Ljava/util/concurrent/ThreadPoolExecutor;

    sget-wide v19, Lg1/a;->b:J

    sget-object v21, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    new-instance v22, Ljava/util/concurrent/SynchronousQueue;

    invoke-direct/range {v22 .. v22}, Ljava/util/concurrent/SynchronousQueue;-><init>()V

    new-instance v9, Lg1/a$a;

    sget-object v10, Lg1/a$b;->a:Lg1/a$b;

    const-string v11, "source-unlimited"

    invoke-direct {v9, v11, v10, v15}, Lg1/a$a;-><init>(Ljava/lang/String;Lg1/a$b;Z)V

    const/16 v17, 0x0

    const v18, 0x7fffffff

    move-object/from16 v16, v3

    move-object/from16 v23, v9

    invoke-direct/range {v16 .. v23}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    invoke-direct {v8, v3}, Lg1/a;-><init>(Ljava/util/concurrent/ExecutorService;)V

    .line 25
    invoke-static {}, Lg1/a;->b()Lg1/a;

    move-result-object v9

    const/4 v10, 0x0

    move-object v3, v2

    invoke-direct/range {v3 .. v10}, Ld1/k;-><init>(Lf1/i;Lf1/a$a;Lg1/a;Lg1/a;Lg1/a;Lg1/a;Z)V

    iput-object v2, v1, Lx0/d;->b:Ld1/k;

    :cond_16
    new-instance v9, Lq1/j;

    iget-object v2, v1, Lx0/d;->l:Lq1/j$b;

    invoke-direct {v9, v2}, Lq1/j;-><init>(Lq1/j$b;)V

    new-instance v2, Lx0/c;

    iget-object v5, v1, Lx0/d;->b:Ld1/k;

    iget-object v6, v1, Lx0/d;->e:Lf1/i;

    iget-object v7, v1, Lx0/d;->c:Le1/d;

    iget-object v8, v1, Lx0/d;->d:Le1/b;

    iget-object v10, v1, Lx0/d;->j:Lq1/c;

    const/4 v11, 0x4

    iget-object v12, v1, Lx0/d;->k:Lt1/d;

    .line 26
    iput-boolean v0, v12, Lt1/d;->y:Z

    .line 27
    iget-object v0, v1, Lx0/d;->a:Ljava/util/Map;

    move-object v3, v2

    move-object v4, v14

    move-object v1, v13

    move-object v13, v0

    invoke-direct/range {v3 .. v13}, Lx0/c;-><init>(Landroid/content/Context;Ld1/k;Lf1/i;Le1/d;Le1/b;Lq1/j;Lq1/c;ILt1/d;Ljava/util/Map;)V

    .line 28
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_17

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lr1/b;

    iget-object v3, v2, Lx0/c;->i:Lx0/g;

    invoke-interface {v1, v14, v2, v3}, Lr1/d;->f(Landroid/content/Context;Lx0/c;Lx0/g;)V

    goto :goto_7

    :cond_17
    invoke-virtual {v14, v2}, Landroid/content/Context;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    sput-object v2, Lx0/c;->n:Lx0/c;

    .line 29
    sput-boolean v15, Lx0/c;->o:Z

    return-void

    :catch_5
    move-exception v0

    .line 30
    new-instance v1, Ljava/lang/RuntimeException;

    const-string v2, "Unable to find metadata to parse GlideModules"

    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    .line 31
    :cond_18
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static b(Landroid/content/Context;)Lx0/c;
    .locals 2

    sget-object v0, Lx0/c;->n:Lx0/c;

    if-nez v0, :cond_1

    const-class v0, Lx0/c;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lx0/c;->n:Lx0/c;

    if-nez v1, :cond_0

    invoke-static {p0}, Lx0/c;->a(Landroid/content/Context;)V

    :cond_0
    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception p0

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0

    :cond_1
    :goto_0
    sget-object p0, Lx0/c;->n:Lx0/c;

    return-object p0
.end method

.method public static c(Ljava/lang/Exception;)V
    .locals 2

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "GeneratedAppGlideModuleImpl is implemented incorrectly. If you\'ve manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation."

    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method


# virtual methods
.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    return-void
.end method

.method public onLowMemory()V
    .locals 3

    .line 1
    invoke-static {}, Lx1/h;->a()V

    iget-object v0, p0, Lx0/c;->g:Lf1/i;

    check-cast v0, Lx1/e;

    const-wide/16 v1, 0x0

    .line 2
    invoke-virtual {v0, v1, v2}, Lx1/e;->e(J)V

    .line 3
    iget-object v0, p0, Lx0/c;->f:Le1/d;

    invoke-interface {v0}, Le1/d;->b()V

    iget-object v0, p0, Lx0/c;->j:Le1/b;

    invoke-interface {v0}, Le1/b;->b()V

    return-void
.end method

.method public onTrimMemory(I)V
    .locals 5

    .line 1
    invoke-static {}, Lx1/h;->a()V

    iget-object v0, p0, Lx0/c;->g:Lf1/i;

    check-cast v0, Lf1/h;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v1, 0x28

    if-lt p1, v1, :cond_0

    const-wide/16 v1, 0x0

    .line 2
    invoke-virtual {v0, v1, v2}, Lx1/e;->e(J)V

    goto :goto_0

    :cond_0
    const/16 v1, 0x14

    if-lt p1, v1, :cond_1

    .line 3
    monitor-enter v0

    :try_start_0
    iget-wide v1, v0, Lx1/e;->b:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    const-wide/16 v3, 0x2

    .line 4
    div-long/2addr v1, v3

    invoke-virtual {v0, v1, v2}, Lx1/e;->e(J)V

    goto :goto_0

    :catchall_0
    move-exception p1

    .line 5
    monitor-exit v0

    throw p1

    .line 6
    :cond_1
    :goto_0
    iget-object v0, p0, Lx0/c;->f:Le1/d;

    invoke-interface {v0, p1}, Le1/d;->a(I)V

    iget-object v0, p0, Lx0/c;->j:Le1/b;

    invoke-interface {v0, p1}, Le1/b;->a(I)V

    return-void
.end method
