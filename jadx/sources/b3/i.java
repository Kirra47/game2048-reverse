package b3;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.h0;
import com.magicalstory.game2048.R;
import com.magicalstory.game2048.ourAppsActivity;
import com.magicalstory.game2048.settingActivity;

/* JADX INFO: loaded from: classes.dex */
public class i implements View.OnTouchListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o f1581f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1582h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1583i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1584j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f1585k;
    public float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f1586m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f1587n;
    public int o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1588p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1589q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1590r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Context f1591s;

    public i(o oVar, Context context) {
        this.f1591s = context;
        this.f1581f = oVar;
    }

    public final boolean a(int i3, int i5) {
        return c(1) && b((float) i3, this.g, (float) (i3 + this.f1581f.f1618s)) && b((float) i5, this.f1582h, (float) (i5 + this.f1581f.f1618s));
    }

    public final boolean b(float f5, float f6, float f7) {
        return f5 <= f6 && f6 <= f7;
    }

    public final boolean c(int i3) {
        float fD = d();
        int i5 = this.f1581f.f1618s;
        return fD <= ((float) ((i5 * i5) * i3));
    }

    public final float d() {
        float f5 = this.g;
        float f6 = this.f1586m;
        float f7 = (f5 - f6) * (f5 - f6);
        float f8 = this.f1582h;
        float f9 = this.f1587n;
        return androidx.activity.result.a.d(f8, f9, f8 - f9, f7);
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0185  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        Context context;
        Intent intent;
        boolean z4;
        int action = motionEvent.getAction();
        z = false;
        boolean z5 = false;
        if (action == 0) {
            this.g = motionEvent.getX();
            float y4 = motionEvent.getY();
            this.f1582h = y4;
            float f5 = this.g;
            this.f1586m = f5;
            this.f1587n = y4;
            this.f1585k = f5;
            this.l = y4;
            this.f1583i = 0.0f;
            this.f1584j = 0.0f;
            this.f1589q = false;
            o oVar = this.f1581f;
            if (!a(oVar.o, oVar.f1614n)) {
                o oVar2 = this.f1581f;
                z = a(oVar2.f1615p, oVar2.f1614n);
            }
            this.f1590r = z;
            return true;
        }
        if (action == 1) {
            this.g = motionEvent.getX();
            this.f1582h = motionEvent.getY();
            this.o = 1;
            this.f1588p = 1;
            if (!this.f1589q) {
                o oVar3 = this.f1581f;
                if (!a(oVar3.o, oVar3.f1614n)) {
                    o oVar4 = this.f1581f;
                    if (a(oVar4.f1615p, oVar4.f1614n)) {
                        n nVar = this.f1581f.g;
                        if (nVar.f1602h) {
                            nVar.f1602h = false;
                            nVar.g.a();
                            h0 h0Var = nVar.f1601f;
                            for (int i3 = 0; i3 < ((q[][]) h0Var.g).length; i3++) {
                                int i5 = 0;
                                while (true) {
                                    q[][] qVarArr = (q[][]) h0Var.g;
                                    if (i5 < qVarArr[0].length) {
                                        if (qVarArr[i3][i5] == null) {
                                            ((q[][]) h0Var.f951f)[i3][i5] = null;
                                        } else {
                                            ((q[][]) h0Var.f951f)[i3][i5] = new q(i3, i5, qVarArr[i3][i5].c);
                                        }
                                        i5++;
                                    }
                                }
                            }
                            nVar.f1603i = nVar.f1605k;
                            nVar.f1597a = nVar.f1598b;
                            o oVar5 = nVar.f1600e;
                            oVar5.t = true;
                            oVar5.invalidate();
                        }
                    } else {
                        o oVar6 = this.f1581f;
                        if (a(oVar6.f1616q, oVar6.f1614n)) {
                            context = this.f1591s;
                            intent = new Intent(this.f1591s, (Class<?>) settingActivity.class);
                        } else {
                            o oVar7 = this.f1581f;
                            if (a(oVar7.f1617r, oVar7.f1614n)) {
                                context = this.f1591s;
                                intent = new Intent(this.f1591s, (Class<?>) ourAppsActivity.class);
                            } else if (c(2)) {
                                o oVar8 = this.f1581f;
                                if (b(oVar8.f1611j, this.g, oVar8.l)) {
                                    o oVar9 = this.f1581f;
                                    if (b(oVar9.f1612k, this.f1582h, oVar9.f1613m)) {
                                        o oVar10 = this.f1581f;
                                        if (oVar10.f1610i) {
                                            n nVar2 = oVar10.g;
                                            nVar2.f1597a = 2;
                                            nVar2.f1600e.invalidate();
                                            nVar2.f1600e.t = true;
                                        }
                                    }
                                }
                            }
                        }
                        context.startActivity(intent);
                    }
                } else if (this.f1581f.g.d()) {
                    this.f1581f.g.i();
                } else {
                    new AlertDialog.Builder(this.f1581f.getContext()).setPositiveButton(R.string.reset, new h(this, z ? 1 : 0)).setNegativeButton(R.string.continue_game, (DialogInterface.OnClickListener) null).setTitle(R.string.reset_dialog_title).setMessage(R.string.reset_dialog_message).show();
                }
            }
        } else if (action == 2) {
            this.g = motionEvent.getX();
            this.f1582h = motionEvent.getY();
            if (this.f1581f.g.g() && !this.f1590r) {
                float f6 = this.g - this.f1585k;
                if (Math.abs(this.f1583i + f6) < Math.abs(f6) + Math.abs(this.f1583i) && Math.abs(f6) > 10.0f && Math.abs(this.g - this.f1586m) > 0.0f) {
                    this.f1586m = this.g;
                    this.f1587n = this.f1582h;
                    this.f1583i = f6;
                    this.o = this.f1588p;
                }
                if (this.f1583i == 0.0f) {
                    this.f1583i = f6;
                }
                float f7 = this.f1582h - this.l;
                if (Math.abs(this.f1584j + f7) < Math.abs(f7) + Math.abs(this.f1584j) && Math.abs(f7) > 10.0f && Math.abs(this.f1582h - this.f1587n) > 0.0f) {
                    this.f1586m = this.g;
                    this.f1587n = this.f1582h;
                    this.f1584j = f7;
                    this.o = this.f1588p;
                }
                if (this.f1584j == 0.0f) {
                    this.f1584j = f7;
                }
                if (d() > 0.0f && !this.f1589q) {
                    if ((f7 < 25.0f || Math.abs(f7) < Math.abs(f6)) && this.f1582h - this.f1587n < 250.0f) {
                        if ((f7 <= -25.0f && Math.abs(f7) >= Math.abs(f6)) || this.f1582h - this.f1587n <= -250.0f) {
                            int i6 = this.o;
                            if (i6 % 3 != 0) {
                                this.o = i6 * 3;
                                this.f1588p = 3;
                                this.f1581f.g.h(0);
                                z5 = true;
                            }
                        }
                        if ((f6 < 25.0f && Math.abs(f6) >= Math.abs(f7)) || this.g - this.f1586m >= 250.0f) {
                            int i7 = this.o;
                            if (i7 % 5 != 0) {
                                this.o = i7 * 5;
                                this.f1588p = 5;
                                this.f1581f.g.h(1);
                            }
                            z4 = true;
                            if (z4) {
                            }
                        } else if (f6 > -25.0f || Math.abs(f6) < Math.abs(f7)) {
                            z4 = z5;
                            if (this.g - this.f1586m <= -250.0f) {
                                int i8 = this.o;
                                z4 = z5;
                                if (i8 % 7 != 0) {
                                    this.o = i8 * 7;
                                    this.f1588p = 7;
                                    this.f1581f.g.h(3);
                                    z4 = true;
                                }
                            }
                            if (z4) {
                                this.f1589q = true;
                                this.f1586m = this.g;
                                this.f1587n = this.f1582h;
                            }
                        }
                    } else {
                        int i9 = this.o;
                        if (i9 % 2 != 0) {
                            this.o = i9 * 2;
                            this.f1588p = 2;
                            this.f1581f.g.h(2);
                        }
                        z5 = true;
                        if (f6 < 25.0f) {
                            if (f6 > -25.0f) {
                                z4 = z5;
                                if (this.g - this.f1586m <= -250.0f) {
                                }
                                if (z4) {
                                }
                            }
                        } else if (f6 > -25.0f) {
                        }
                    }
                }
            }
            this.f1585k = this.g;
            this.l = this.f1582h;
            return true;
        }
        return true;
    }
}
