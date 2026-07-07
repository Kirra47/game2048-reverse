.class public Landroidx/activity/result/e$a;
.super Landroidx/activity/result/d;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/activity/result/e;->b(Ljava/lang/String;Lb/a;Landroidx/activity/result/c;)Landroidx/activity/result/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/activity/result/d;"
    }
.end annotation


# instance fields
.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Landroidx/activity/result/e;


# direct methods
.method public constructor <init>(Landroidx/activity/result/e;Ljava/lang/String;ILb/a;)V
    .locals 0

    iput-object p1, p0, Landroidx/activity/result/e$a;->g:Landroidx/activity/result/e;

    iput-object p2, p0, Landroidx/activity/result/e$a;->f:Ljava/lang/String;

    invoke-direct {p0}, Landroidx/activity/result/d;-><init>()V

    return-void
.end method


# virtual methods
.method public r()V
    .locals 2

    iget-object v0, p0, Landroidx/activity/result/e$a;->g:Landroidx/activity/result/e;

    iget-object v1, p0, Landroidx/activity/result/e$a;->f:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroidx/activity/result/e;->c(Ljava/lang/String;)V

    return-void
.end method
