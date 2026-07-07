.class public final Lb3/v;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final a:Lb3/n;

.field public final b:Landroid/widget/NumberPicker;


# direct methods
.method public constructor <init>(Lb3/n;Landroid/widget/NumberPicker;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb3/v;->a:Lb3/n;

    iput-object p2, p0, Lb3/v;->b:Landroid/widget/NumberPicker;

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 2

    iget-object v0, p0, Lb3/v;->b:Landroid/widget/NumberPicker;

    invoke-virtual {v0}, Landroid/widget/NumberPicker;->getValue()I

    move-result v0

    const/4 v1, 0x1

    shl-int/2addr v1, v0

    iget-object v0, p0, Lb3/v;->a:Lb3/n;

    invoke-virtual {v0, v1}, Lb3/n;->startDiyPlace(I)V

    return-void
.end method
