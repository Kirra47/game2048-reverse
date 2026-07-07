package com.magicalstory.game2048;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.media.SoundPool;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.NumberPicker;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.h0;
import b3.d;
import b3.j;
import b3.n;
import b3.o;
import b3.p;
import b3.q;
import b3.v;
import b3.w;
import b3.x;
import d.h;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends h {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public o f2264s;
    public boolean t = false;

    @Override // android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // androidx.fragment.app.p, androidx.activity.ComponentActivity, w.e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f2264s = new o(this);
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this);
        o oVar = this.f2264s;
        defaultSharedPreferences.getBoolean("save_state", false);
        Objects.requireNonNull(oVar);
        if (bundle != null && bundle.getBoolean("hasState")) {
            s();
        }
        setContentView(R.layout.activity_main);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.frame);
        p.a(this, getResources().getColor(R.color.background));
        HashMap<Integer, Integer> map = d.f1572a;
        SoundPool soundPool = d.f1573b;
        map.put(0, Integer.valueOf(soundPool.load(this, R.raw.wl_completion_sound, 1)));
        d.f1572a.put(1, Integer.valueOf(soundPool.load(this, R.raw.delete_todo, 1)));
        d.f1572a.put(2, Integer.valueOf(soundPool.load(this, R.raw.wl_completion_sound, 1)));
        d.f1572a.put(3, Integer.valueOf(soundPool.load(this, R.raw.over, 1)));
        d.f1572a.put(4, Integer.valueOf(soundPool.load(this, R.raw.hit, 1)));
        d.f1572a.put(5, Integer.valueOf(soundPool.load(this, R.raw.move, 1)));
        d.f1572a.put(6, Integer.valueOf(d.f1573b.load(this, getResources().getIdentifier("ratchet", "raw", getPackageName()), 1)));
        frameLayout.addView(this.f2264s, 0);
        ((TextView) findViewById(R.id.copyright)).setTypeface(Typeface.createFromAsset(getResources().getAssets(), "ClearSans-Bold.ttf"));
        b.b().a("https://www.9292922.cn/app/AppVersion/2048Version.txt", new a(this, new Handler()));
        refreshItems();
    }

    @Override // d.h, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i3, KeyEvent keyEvent) {
        if (i3 == 82) {
            return true;
        }
        if (i3 == 20) {
            this.f2264s.g.h(2);
            return true;
        }
        int i5 = 0;
        if (i3 == 19) {
            this.f2264s.g.h(0);
            return true;
        }
        if (i3 == 21) {
            this.f2264s.g.h(3);
            return true;
        }
        if (i3 == 22) {
            this.f2264s.g.h(1);
            return true;
        }
        if (i3 != 4) {
            return super.onKeyDown(i3, keyEvent);
        }
        if (this.t) {
            finish();
        } else {
            Toast.makeText(this, "再按一次退出游戏并自动保存", 0).show();
            this.t = true;
            new Handler().postDelayed(new j(this, i5), 1500L);
        }
        return true;
    }

    @Override // androidx.fragment.app.p, android.app.Activity
    public void onPause() {
        super.onPause();
        t();
    }

    @Override // androidx.fragment.app.p, android.app.Activity
    public void onResume() {
        super.onResume();
        s();
    }

    @Override // androidx.activity.ComponentActivity, w.e, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("hasState", true);
        t();
    }

    public void refreshItems() {
        Resources resources = getResources();
        String packageName = getPackageName();
        Button button = (Button) findViewById(resources.getIdentifier("item_clear", "id", packageName));
        if (button != null) {
            button.setText("清除 ×" + this.f2264s.g.f1611s);
        }
        Button button2 = (Button) findViewById(resources.getIdentifier("item_diy", "id", packageName));
        if (button2 != null) {
            button2.setText("DIY ×" + this.f2264s.g.f1610r);
        }
    }

    public final void s() {
        this.f2264s.g.g.a();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this);
        int i3 = 0;
        while (true) {
            n nVar = this.f2264s.g;
            if (i3 >= ((q[][]) nVar.f1601f.f951f).length) {
                nVar.f1603i = defaultSharedPreferences.getLong("score", nVar.f1603i);
                n nVar2 = this.f2264s.g;
                nVar2.f1604j = defaultSharedPreferences.getLong("high score temp", nVar2.f1604j);
                n nVar3 = this.f2264s.g;
                nVar3.f1605k = defaultSharedPreferences.getLong("undo score", nVar3.f1605k);
                n nVar4 = this.f2264s.g;
                nVar4.f1602h = defaultSharedPreferences.getBoolean("can undo", nVar4.f1602h);
                n nVar5 = this.f2264s.g;
                nVar5.f1597a = defaultSharedPreferences.getInt("game state", nVar5.f1597a);
                n nVar6 = this.f2264s.g;
                nVar6.f1598b = defaultSharedPreferences.getInt("undo game state", nVar6.f1598b);
                return;
            }
            for (int i5 = 0; i5 < ((q[][]) this.f2264s.g.f1601f.f951f)[0].length; i5++) {
                int i6 = defaultSharedPreferences.getInt(i3 + " " + i5, -1);
                q qVar = null;
                if (i6 > 0) {
                    ((q[][]) this.f2264s.g.f1601f.f951f)[i3][i5] = new q(i3, i5, i6);
                } else if (i6 == 0) {
                    ((q[][]) this.f2264s.g.f1601f.f951f)[i3][i5] = null;
                }
                q qVar2 = ((q[][]) this.f2264s.g.f1601f.f951f)[i3][i5];
                if (qVar2 != null) {
                    qVar2.f1632e = defaultSharedPreferences.getBoolean("diy" + i3 + " " + i5, false);
                    qVar = null;
                }
                int i7 = defaultSharedPreferences.getInt("undo" + i3 + " " + i5, -1);
                if (i7 > 0) {
                    ((q[][]) this.f2264s.g.f1601f.g)[i3][i5] = new q(i3, i5, i7);
                } else if (i6 == 0) {
                    ((q[][]) this.f2264s.g.f1601f.g)[i3][i5] = qVar;
                }
            }
            i3++;
        }
    }

    public final void t() {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this).edit();
        h0 h0Var = this.f2264s.g.f1601f;
        q[][] qVarArr = (q[][]) h0Var.f951f;
        q[][] qVarArr2 = (q[][]) h0Var.g;
        editorEdit.putInt("width", qVarArr.length);
        editorEdit.putInt("height", qVarArr.length);
        for (int i3 = 0; i3 < qVarArr.length; i3++) {
            for (int i5 = 0; i5 < qVarArr[0].length; i5++) {
                if (qVarArr[i3][i5] != null) {
                    editorEdit.putInt(i3 + " " + i5, qVarArr[i3][i5].c);
                } else {
                    editorEdit.putInt(i3 + " " + i5, 0);
                }
                String str = "diy" + i3 + " " + i5;
                q qVar = qVarArr[i3][i5];
                editorEdit.putBoolean(str, qVar != null ? qVar.f1632e : false);
                if (qVarArr2[i3][i5] != null) {
                    editorEdit.putInt("undo" + i3 + " " + i5, qVarArr2[i3][i5].c);
                } else {
                    editorEdit.putInt("undo" + i3 + " " + i5, 0);
                }
            }
        }
        editorEdit.putLong("score", this.f2264s.g.f1603i);
        editorEdit.putLong("high score temp", this.f2264s.g.f1604j);
        editorEdit.putLong("undo score", this.f2264s.g.f1605k);
        editorEdit.putBoolean("can undo", this.f2264s.g.f1602h);
        editorEdit.putInt("game state", this.f2264s.g.f1597a);
        editorEdit.putInt("undo game state", this.f2264s.g.f1598b);
        editorEdit.apply();
    }

    public void useClear(View view) {
        n nVar = this.f2264s.g;
        if (nVar.f1611s > 0) {
            nVar.o();
        } else {
            Toast.makeText(this, "暂无清除道具：每合成一个 512 可获得一次", 0).show();
        }
    }

    public void useDiy(View view) {
        String str;
        n nVar = this.f2264s.g;
        if (nVar.f1610r <= 0) {
            str = "暂无 DIY 道具：连续 20 次移动且每次都合并可获得一次";
        } else {
            if (!nVar.f1601f.k().isEmpty()) {
                NumberPicker numberPicker = new NumberPicker(this);
                numberPicker.setMinValue(1);
                numberPicker.setMaxValue(29);
                numberPicker.setValue(7);
                numberPicker.setWrapSelectorWheel(true);
                numberPicker.setFormatter(new x());
                numberPicker.setOnValueChangedListener(new w());
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setTitle("选择 DIY 方块（不立即计分）");
                builder.setView(numberPicker);
                builder.setPositiveButton("生成", new v(nVar, numberPicker));
                builder.setNegativeButton("取消", (DialogInterface.OnClickListener) null);
                builder.show();
                return;
            }
            str = "棋盘没有空位，暂时无法生成 DIY 方块";
        }
        Toast.makeText(this, str, 0).show();
    }
}
