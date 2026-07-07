.class public Lcom/magicalstory/game2048/application;
.super Landroid/app/Application;
.source ""


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    return-void
.end method


# virtual methods
.method public onCreate()V
    .locals 0

    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    invoke-static {p0}, Lcom/tencent/mmkv/MMKV;->d(Landroid/content/Context;)Ljava/lang/String;

    return-void
.end method
