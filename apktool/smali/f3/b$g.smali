.class public final Lf3/b$g;
.super Ls3/c;
.source ""

# interfaces
.implements Lr3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf3/b;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ls3/c;",
        "Lr3/a<",
        "Lk3/c;",
        ">;"
    }
.end annotation


# static fields
.field public static final g:Lf3/b$g;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lf3/b$g;

    invoke-direct {v0}, Lf3/b$g;-><init>()V

    sput-object v0, Lf3/b$g;->g:Lf3/b$g;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Ls3/c;-><init>(I)V

    return-void
.end method


# virtual methods
.method public b()Ljava/lang/Object;
    .locals 2

    const-string v0, "ro.miui.ui.version.name"

    .line 1
    invoke-static {v0}, Ls/d;->L(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, Lk3/b;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Lk3/b;-><init>(I)V

    goto :goto_0

    :cond_0
    const-string v0, "ro.build.version.emui"

    invoke-static {v0}, Ls/d;->L(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    new-instance v0, Lk3/b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lk3/b;-><init>(I)V

    goto :goto_0

    :cond_1
    const-string v0, "ro.vivo.os.version"

    invoke-static {v0}, Ls/d;->L(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_2

    new-instance v0, Lk3/b;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lk3/b;-><init>(I)V

    goto :goto_0

    :cond_2
    new-instance v0, Lk3/b;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Lk3/b;-><init>(I)V

    :goto_0
    return-object v0
.end method
