.class public final synthetic Lb3/t;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# static fields
.field public static final synthetic b:Lb3/t;

.field public static final synthetic c:Lb3/t;

.field public static final synthetic d:Lb3/t;


# instance fields
.field public final synthetic a:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, Lb3/t;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lb3/t;-><init>(I)V

    sput-object v0, Lb3/t;->b:Lb3/t;

    new-instance v0, Lb3/t;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lb3/t;-><init>(I)V

    sput-object v0, Lb3/t;->c:Lb3/t;

    new-instance v0, Lb3/t;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Lb3/t;-><init>(I)V

    sput-object v0, Lb3/t;->d:Lb3/t;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lb3/t;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 1

    iget p1, p0, Lb3/t;->a:I

    packed-switch p1, :pswitch_data_0

    goto :goto_0

    :pswitch_0
    sget p1, Lcom/magicalstory/game2048/settingActivity;->u:I

    .line 1
    invoke-static {}, Lcom/tencent/mmkv/MMKV;->b()Lcom/tencent/mmkv/MMKV;

    move-result-object p1

    const-string v0, "music"

    invoke-virtual {p1, v0, p2}, Lcom/tencent/mmkv/MMKV;->c(Ljava/lang/String;Z)Z

    return-void

    .line 2
    :pswitch_1
    sget p1, Lcom/magicalstory/game2048/settingActivity;->u:I

    .line 3
    invoke-static {}, Lcom/tencent/mmkv/MMKV;->b()Lcom/tencent/mmkv/MMKV;

    move-result-object p1

    const-string v0, "music_kit"

    invoke-virtual {p1, v0, p2}, Lcom/tencent/mmkv/MMKV;->c(Ljava/lang/String;Z)Z

    return-void

    .line 4
    :goto_0
    sget p1, Lcom/magicalstory/game2048/settingActivity;->u:I

    .line 5
    invoke-static {}, Lcom/tencent/mmkv/MMKV;->b()Lcom/tencent/mmkv/MMKV;

    move-result-object p1

    const-string v0, "vibrator"

    invoke-virtual {p1, v0, p2}, Lcom/tencent/mmkv/MMKV;->c(Ljava/lang/String;Z)Z

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
