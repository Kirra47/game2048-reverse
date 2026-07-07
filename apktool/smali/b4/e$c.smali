.class public final Lb4/e$c;
.super Lj4/b;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb4/e;-><init>(Lx3/v;Lx3/x;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic l:Lb4/e;


# direct methods
.method public constructor <init>(Lb4/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lb4/e$c;->l:Lb4/e;

    invoke-direct {p0}, Lj4/b;-><init>()V

    return-void
.end method


# virtual methods
.method public k()V
    .locals 1

    iget-object v0, p0, Lb4/e$c;->l:Lb4/e;

    invoke-virtual {v0}, Lb4/e;->d()V

    return-void
.end method
