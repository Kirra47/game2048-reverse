package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class t0 extends k0.c implements View.OnClickListener {
    public static final /* synthetic */ int D = 0;
    public int A;
    public int B;
    public int C;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final SearchView f591q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final SearchableInfo f592r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Context f593s;
    public final WeakHashMap<String, Drawable.ConstantState> t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f594u;
    public int v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ColorStateList f595w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f596x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f597y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f598z;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextView f600b;
        public final ImageView c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ImageView f601d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ImageView f602e;

        public a(View view) {
            this.f599a = (TextView) view.findViewById(R.id.text1);
            this.f600b = (TextView) view.findViewById(R.id.text2);
            this.c = (ImageView) view.findViewById(R.id.icon1);
            this.f601d = (ImageView) view.findViewById(R.id.icon2);
            this.f602e = (ImageView) view.findViewById(com.magicalstory.game2048.R.id.edit_query);
        }
    }

    public t0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.v = 1;
        this.f596x = -1;
        this.f597y = -1;
        this.f598z = -1;
        this.A = -1;
        this.B = -1;
        this.C = -1;
        this.f591q = searchView;
        this.f592r = searchableInfo;
        this.f594u = searchView.getSuggestionCommitIconResId();
        this.f593s = context;
        this.t = weakHashMap;
    }

    public static String h(Cursor cursor, int i3) {
        if (i3 == -1) {
            return null;
        }
        try {
            return cursor.getString(i3);
        } catch (Exception e5) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e5);
            return null;
        }
    }

    @Override // k0.a
    public void a(View view, Context context, Cursor cursor) throws FileNotFoundException {
        Drawable drawableF;
        String string;
        Drawable drawable;
        ActivityInfo activityInfo;
        int iconResource;
        CharSequence charSequenceH;
        a aVar = (a) view.getTag();
        int i3 = this.C;
        int i5 = i3 != -1 ? cursor.getInt(i3) : 0;
        if (aVar.f599a != null) {
            String strH = h(cursor, this.f596x);
            TextView textView = aVar.f599a;
            textView.setText(strH);
            textView.setVisibility(TextUtils.isEmpty(strH) ? 8 : 0);
        }
        if (aVar.f600b != null) {
            String strH2 = h(cursor, this.f598z);
            if (strH2 != null) {
                if (this.f595w == null) {
                    TypedValue typedValue = new TypedValue();
                    this.f593s.getTheme().resolveAttribute(com.magicalstory.game2048.R.attr.textColorSearchUrl, typedValue, true);
                    this.f595w = this.f593s.getResources().getColorStateList(typedValue.resourceId);
                }
                SpannableString spannableString = new SpannableString(strH2);
                spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f595w, null), 0, strH2.length(), 33);
                charSequenceH = spannableString;
            } else {
                charSequenceH = h(cursor, this.f597y);
            }
            if (TextUtils.isEmpty(charSequenceH)) {
                TextView textView2 = aVar.f599a;
                if (textView2 != null) {
                    textView2.setSingleLine(false);
                    aVar.f599a.setMaxLines(2);
                }
            } else {
                TextView textView3 = aVar.f599a;
                if (textView3 != null) {
                    textView3.setSingleLine(true);
                    aVar.f599a.setMaxLines(1);
                }
            }
            TextView textView4 = aVar.f600b;
            textView4.setText(charSequenceH);
            textView4.setVisibility(TextUtils.isEmpty(charSequenceH) ? 8 : 0);
        }
        ImageView imageView = aVar.c;
        if (imageView != null) {
            int i6 = this.A;
            if (i6 == -1) {
                drawableF = null;
            } else {
                drawableF = f(cursor.getString(i6));
                if (drawableF == null) {
                    ComponentName searchActivity = this.f592r.getSearchActivity();
                    String strFlattenToShortString = searchActivity.flattenToShortString();
                    if (this.t.containsKey(strFlattenToShortString)) {
                        Drawable.ConstantState constantState = this.t.get(strFlattenToShortString);
                        drawableF = constantState == null ? null : constantState.newDrawable(this.f593s.getResources());
                    } else {
                        PackageManager packageManager = this.f593s.getPackageManager();
                        try {
                            activityInfo = packageManager.getActivityInfo(searchActivity, 128);
                            iconResource = activityInfo.getIconResource();
                        } catch (PackageManager.NameNotFoundException e5) {
                            string = e5.toString();
                        }
                        if (iconResource != 0) {
                            drawable = packageManager.getDrawable(searchActivity.getPackageName(), iconResource, activityInfo.applicationInfo);
                            if (drawable == null) {
                                string = "Invalid icon resource " + iconResource + " for " + searchActivity.flattenToShortString();
                                Log.w("SuggestionsAdapter", string);
                                drawable = null;
                            }
                        } else {
                            drawable = null;
                        }
                        this.t.put(strFlattenToShortString, drawable == null ? null : drawable.getConstantState());
                        drawableF = drawable;
                    }
                    if (drawableF == null) {
                        drawableF = this.f593s.getPackageManager().getDefaultActivityIcon();
                    }
                }
            }
            imageView.setImageDrawable(drawableF);
            if (drawableF == null) {
                imageView.setVisibility(4);
            } else {
                imageView.setVisibility(0);
                drawableF.setVisible(false, false);
                drawableF.setVisible(true, false);
            }
        }
        ImageView imageView2 = aVar.f601d;
        if (imageView2 != null) {
            int i7 = this.B;
            Drawable drawableF2 = i7 != -1 ? f(cursor.getString(i7)) : null;
            imageView2.setImageDrawable(drawableF2);
            if (drawableF2 == null) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                drawableF2.setVisible(false, false);
                drawableF2.setVisible(true, false);
            }
        }
        int i8 = this.v;
        if (i8 != 2 && (i8 != 1 || (i5 & 1) == 0)) {
            aVar.f602e.setVisibility(8);
            return;
        }
        aVar.f602e.setVisibility(0);
        aVar.f602e.setTag(aVar.f599a.getText());
        aVar.f602e.setOnClickListener(this);
    }

    @Override // k0.a
    public void b(Cursor cursor) {
        try {
            super.b(cursor);
            if (cursor != null) {
                this.f596x = cursor.getColumnIndex("suggest_text_1");
                this.f597y = cursor.getColumnIndex("suggest_text_2");
                this.f598z = cursor.getColumnIndex("suggest_text_2_url");
                this.A = cursor.getColumnIndex("suggest_icon_1");
                this.B = cursor.getColumnIndex("suggest_icon_2");
                this.C = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e5) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e5);
        }
    }

    @Override // k0.a
    public CharSequence c(Cursor cursor) {
        String strH;
        String strH2;
        if (cursor == null) {
            return null;
        }
        String strH3 = h(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (strH3 != null) {
            return strH3;
        }
        if (this.f592r.shouldRewriteQueryFromData() && (strH2 = h(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return strH2;
        }
        if (!this.f592r.shouldRewriteQueryFromText() || (strH = h(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return strH;
    }

    @Override // k0.a
    public View d(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewInflate = this.f3318p.inflate(this.f3317n, viewGroup, false);
        viewInflate.setTag(new a(viewInflate));
        ((ImageView) viewInflate.findViewById(com.magicalstory.game2048.R.id.edit_query)).setImageResource(this.f594u);
        return viewInflate;
    }

    public Drawable e(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f593s.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    public final Drawable f(String str) throws FileNotFoundException {
        Drawable drawableE = null;
        if (str != null && !str.isEmpty() && !"0".equals(str)) {
            try {
                int i3 = Integer.parseInt(str);
                String str2 = "android.resource://" + this.f593s.getPackageName() + "/" + i3;
                Drawable.ConstantState constantState = this.t.get(str2);
                Drawable drawableNewDrawable = constantState == null ? null : constantState.newDrawable();
                if (drawableNewDrawable != null) {
                    return drawableNewDrawable;
                }
                Context context = this.f593s;
                Object obj = x.a.f4239a;
                Drawable drawable = context.getDrawable(i3);
                if (drawable != null) {
                    this.t.put(str2, drawable.getConstantState());
                }
                return drawable;
            } catch (Resources.NotFoundException unused) {
                Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
                return null;
            } catch (NumberFormatException unused2) {
                Drawable.ConstantState constantState2 = this.t.get(str);
                Drawable drawableNewDrawable2 = constantState2 == null ? null : constantState2.newDrawable();
                if (drawableNewDrawable2 != null) {
                    return drawableNewDrawable2;
                }
                Uri uri = Uri.parse(str);
                try {
                    if ("android.resource".equals(uri.getScheme())) {
                        try {
                            drawableE = e(uri);
                        } catch (Resources.NotFoundException unused3) {
                            throw new FileNotFoundException("Resource does not exist: " + uri);
                        }
                    } else {
                        InputStream inputStreamOpenInputStream = this.f593s.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream == null) {
                            throw new FileNotFoundException("Failed to open " + uri);
                        }
                        try {
                            Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e5) {
                                Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e5);
                            }
                            drawableE = drawableCreateFromStream;
                        } finally {
                        }
                    }
                } catch (FileNotFoundException e6) {
                    Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e6.getMessage());
                }
                if (drawableE != null) {
                    this.t.put(str, drawableE.getConstantState());
                }
            }
        }
        return drawableE;
    }

    public Cursor g(SearchableInfo searchableInfo, String str, int i3) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i3 > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i3));
        }
        return this.f593s.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    @Override // k0.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i3, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i3, view, viewGroup);
        } catch (RuntimeException e5) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e5);
            View viewInflate = this.f3318p.inflate(this.o, viewGroup, false);
            if (viewInflate != null) {
                ((a) viewInflate.getTag()).f599a.setText(e5.toString());
            }
            return viewInflate;
        }
    }

    @Override // k0.a, android.widget.Adapter
    public View getView(int i3, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i3, view, viewGroup);
        } catch (RuntimeException e5) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e5);
            View viewD = d(this.f593s, this.f3309h, viewGroup);
            ((a) viewD.getTag()).f599a.setText(e5.toString());
            return viewD;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        Cursor cursor = this.f3309h;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        Cursor cursor = this.f3309h;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f591q.s((CharSequence) tag);
        }
    }
}
