.class public final Lb3/z;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final a:Lb3/n;


# direct methods
.method public constructor <init>(Lb3/n;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb3/z;->a:Lb3/n;

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 0

    iget-object p1, p0, Lb3/z;->a:Lb3/n;

    invoke-virtual {p1}, Lb3/n;->o()V

    return-void
.end method
