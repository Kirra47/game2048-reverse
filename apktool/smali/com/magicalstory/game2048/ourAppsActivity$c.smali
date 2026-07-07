.class public Lcom/magicalstory/game2048/ourAppsActivity$c;
.super Lw0/a;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/magicalstory/game2048/ourAppsActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lcom/magicalstory/game2048/ourAppsActivity;


# direct methods
.method public constructor <init>(Lcom/magicalstory/game2048/ourAppsActivity;)V
    .locals 0

    iput-object p1, p0, Lcom/magicalstory/game2048/ourAppsActivity$c;->b:Lcom/magicalstory/game2048/ourAppsActivity;

    invoke-direct {p0}, Lw0/a;-><init>()V

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/magicalstory/game2048/ourAppsActivity$c;->a:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    iget-object v0, p0, Lcom/magicalstory/game2048/ourAppsActivity$c;->b:Lcom/magicalstory/game2048/ourAppsActivity;

    iget-object v0, v0, Lcom/magicalstory/game2048/ourAppsActivity;->u:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    return v0
.end method
