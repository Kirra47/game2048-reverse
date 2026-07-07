.class public abstract Landroidx/fragment/app/x;
.super Landroidx/activity/result/d;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/activity/result/d;"
    }
.end annotation


# instance fields
.field public final f:Landroid/app/Activity;

.field public final g:Landroid/content/Context;

.field public final h:Landroid/os/Handler;

.field public final i:Landroidx/fragment/app/a0;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/p;)V
    .locals 2

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 1
    invoke-direct {p0}, Landroidx/activity/result/d;-><init>()V

    new-instance v1, Landroidx/fragment/app/b0;

    invoke-direct {v1}, Landroidx/fragment/app/b0;-><init>()V

    iput-object v1, p0, Landroidx/fragment/app/x;->i:Landroidx/fragment/app/a0;

    iput-object p1, p0, Landroidx/fragment/app/x;->f:Landroid/app/Activity;

    const-string v1, "context == null"

    invoke-static {p1, v1}, Lv2/e;->m(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, Landroidx/fragment/app/x;->g:Landroid/content/Context;

    iput-object v0, p0, Landroidx/fragment/app/x;->h:Landroid/os/Handler;

    return-void
.end method


# virtual methods
.method public abstract t()Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation
.end method

.method public abstract u()Landroid/view/LayoutInflater;
.end method

.method public abstract v(Landroidx/fragment/app/m;)Z
.end method

.method public abstract w()V
.end method
