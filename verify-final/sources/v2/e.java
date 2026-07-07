package v2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.cardview.widget.CardView;
import com.magicalstory.game2048.R;
import d1.t;
import g0.o;
import g0.q;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.IDN;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.WeakHashMap;
import p.b;
import v2.f;
import x1.a;
import x3.b0;
import x3.n;
import x3.x;
import x3.y;

/* JADX INFO: loaded from: classes.dex */
public class e implements a1.d, p1.b, q1.k, m.b, x3.b, n {
    public static Method P;
    public static boolean Q;
    public static Field R;
    public static boolean S;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f4098f = {R.attr.background, R.attr.backgroundSplit, R.attr.backgroundStacked, R.attr.contentInsetEnd, R.attr.contentInsetEndWithActions, R.attr.contentInsetLeft, R.attr.contentInsetRight, R.attr.contentInsetStart, R.attr.contentInsetStartWithNavigation, R.attr.customNavigationLayout, R.attr.displayOptions, R.attr.divider, R.attr.elevation, R.attr.height, R.attr.hideOnContentScroll, R.attr.homeAsUpIndicator, R.attr.homeLayout, R.attr.icon, R.attr.indeterminateProgressStyle, R.attr.itemPadding, R.attr.logo, R.attr.navigationMode, R.attr.popupTheme, R.attr.progressBarPadding, R.attr.progressBarStyle, R.attr.subtitle, R.attr.subtitleTextStyle, R.attr.title, R.attr.titleTextStyle};
    public static final int[] g = {android.R.attr.layout_gravity};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f4099h = {android.R.attr.minWidth};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f4100i = {R.attr.background, R.attr.backgroundSplit, R.attr.closeItemLayout, R.attr.height, R.attr.subtitleTextStyle, R.attr.titleTextStyle};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f4101j = {android.R.attr.layout, R.attr.buttonIconDimen, R.attr.buttonPanelSideLayout, R.attr.listItemLayout, R.attr.listLayout, R.attr.multiChoiceItemLayout, R.attr.showTitle, R.attr.singleChoiceItemLayout};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f4102k = {android.R.attr.src, R.attr.srcCompat, R.attr.tint, R.attr.tintMode};
    public static final int[] l = {android.R.attr.thumb, R.attr.tickMark, R.attr.tickMarkTint, R.attr.tickMarkTintMode};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f4103m = {android.R.attr.textAppearance, android.R.attr.drawableTop, android.R.attr.drawableBottom, android.R.attr.drawableLeft, android.R.attr.drawableRight, android.R.attr.drawableStart, android.R.attr.drawableEnd};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f4104n = {android.R.attr.textAppearance, R.attr.autoSizeMaxTextSize, R.attr.autoSizeMinTextSize, R.attr.autoSizePresetSizes, R.attr.autoSizeStepGranularity, R.attr.autoSizeTextType, R.attr.drawableBottomCompat, R.attr.drawableEndCompat, R.attr.drawableLeftCompat, R.attr.drawableRightCompat, R.attr.drawableStartCompat, R.attr.drawableTint, R.attr.drawableTintMode, R.attr.drawableTopCompat, R.attr.firstBaselineToTopHeight, R.attr.fontFamily, R.attr.fontVariationSettings, R.attr.lastBaselineToBottomHeight, R.attr.lineHeight, R.attr.textAllCaps, R.attr.textLocale};
    public static final int[] o = {android.R.attr.windowIsFloating, android.R.attr.windowAnimationStyle, R.attr.actionBarDivider, R.attr.actionBarItemBackground, R.attr.actionBarPopupTheme, R.attr.actionBarSize, R.attr.actionBarSplitStyle, R.attr.actionBarStyle, R.attr.actionBarTabBarStyle, R.attr.actionBarTabStyle, R.attr.actionBarTabTextStyle, R.attr.actionBarTheme, R.attr.actionBarWidgetTheme, R.attr.actionButtonStyle, R.attr.actionDropDownStyle, R.attr.actionMenuTextAppearance, R.attr.actionMenuTextColor, R.attr.actionModeBackground, R.attr.actionModeCloseButtonStyle, R.attr.actionModeCloseContentDescription, R.attr.actionModeCloseDrawable, R.attr.actionModeCopyDrawable, R.attr.actionModeCutDrawable, R.attr.actionModeFindDrawable, R.attr.actionModePasteDrawable, R.attr.actionModePopupWindowStyle, R.attr.actionModeSelectAllDrawable, R.attr.actionModeShareDrawable, R.attr.actionModeSplitBackground, R.attr.actionModeStyle, R.attr.actionModeTheme, R.attr.actionModeWebSearchDrawable, R.attr.actionOverflowButtonStyle, R.attr.actionOverflowMenuStyle, R.attr.activityChooserViewStyle, R.attr.alertDialogButtonGroupStyle, R.attr.alertDialogCenterButtons, R.attr.alertDialogStyle, R.attr.alertDialogTheme, R.attr.autoCompleteTextViewStyle, R.attr.borderlessButtonStyle, R.attr.buttonBarButtonStyle, R.attr.buttonBarNegativeButtonStyle, R.attr.buttonBarNeutralButtonStyle, R.attr.buttonBarPositiveButtonStyle, R.attr.buttonBarStyle, R.attr.buttonStyle, R.attr.buttonStyleSmall, R.attr.checkboxStyle, R.attr.checkedTextViewStyle, R.attr.colorAccent, R.attr.colorBackgroundFloating, R.attr.colorButtonNormal, R.attr.colorControlActivated, R.attr.colorControlHighlight, R.attr.colorControlNormal, R.attr.colorError, R.attr.colorPrimary, R.attr.colorPrimaryDark, R.attr.colorSwitchThumbNormal, R.attr.controlBackground, R.attr.dialogCornerRadius, R.attr.dialogPreferredPadding, R.attr.dialogTheme, R.attr.dividerHorizontal, R.attr.dividerVertical, R.attr.dropDownListViewStyle, R.attr.dropdownListPreferredItemHeight, R.attr.editTextBackground, R.attr.editTextColor, R.attr.editTextStyle, R.attr.homeAsUpIndicator, R.attr.imageButtonStyle, R.attr.listChoiceBackgroundIndicator, R.attr.listChoiceIndicatorMultipleAnimated, R.attr.listChoiceIndicatorSingleAnimated, R.attr.listDividerAlertDialog, R.attr.listMenuViewStyle, R.attr.listPopupWindowStyle, R.attr.listPreferredItemHeight, R.attr.listPreferredItemHeightLarge, R.attr.listPreferredItemHeightSmall, R.attr.listPreferredItemPaddingEnd, R.attr.listPreferredItemPaddingLeft, R.attr.listPreferredItemPaddingRight, R.attr.listPreferredItemPaddingStart, R.attr.panelBackground, R.attr.panelMenuListTheme, R.attr.panelMenuListWidth, R.attr.popupMenuStyle, R.attr.popupWindowStyle, R.attr.radioButtonStyle, R.attr.ratingBarStyle, R.attr.ratingBarStyleIndicator, R.attr.ratingBarStyleSmall, R.attr.searchViewStyle, R.attr.seekBarStyle, R.attr.selectableItemBackground, R.attr.selectableItemBackgroundBorderless, R.attr.spinnerDropDownItemStyle, R.attr.spinnerStyle, R.attr.switchStyle, R.attr.textAppearanceLargePopupMenu, R.attr.textAppearanceListItem, R.attr.textAppearanceListItemSecondary, R.attr.textAppearanceListItemSmall, R.attr.textAppearancePopupMenuHeader, R.attr.textAppearanceSearchResultSubtitle, R.attr.textAppearanceSearchResultTitle, R.attr.textAppearanceSmallPopupMenu, R.attr.textColorAlertDialogListItem, R.attr.textColorSearchUrl, R.attr.toolbarNavigationButtonStyle, R.attr.toolbarStyle, R.attr.tooltipForegroundColor, R.attr.tooltipFrameBackground, R.attr.viewInflaterClass, R.attr.windowActionBar, R.attr.windowActionBarOverlay, R.attr.windowActionModeOverlay, R.attr.windowFixedHeightMajor, R.attr.windowFixedHeightMinor, R.attr.windowFixedWidthMajor, R.attr.windowFixedWidthMinor, R.attr.windowMinWidthMajor, R.attr.windowMinWidthMinor, R.attr.windowNoTitle};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f4105p = {R.attr.allowStacking};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f4106q = {android.R.attr.button, R.attr.buttonCompat, R.attr.buttonTint, R.attr.buttonTintMode};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f4107r = {android.R.attr.gravity, android.R.attr.orientation, android.R.attr.baselineAligned, android.R.attr.baselineAlignedChildIndex, android.R.attr.weightSum, R.attr.divider, R.attr.dividerPadding, R.attr.measureWithLargestChild, R.attr.showDividers};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int[] f4108s = {android.R.attr.dropDownHorizontalOffset, android.R.attr.dropDownVerticalOffset};
    public static final int[] t = {android.R.attr.enabled, android.R.attr.id, android.R.attr.visible, android.R.attr.menuCategory, android.R.attr.orderInCategory, android.R.attr.checkableBehavior};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f4109u = {android.R.attr.icon, android.R.attr.enabled, android.R.attr.id, android.R.attr.checked, android.R.attr.visible, android.R.attr.menuCategory, android.R.attr.orderInCategory, android.R.attr.title, android.R.attr.titleCondensed, android.R.attr.alphabeticShortcut, android.R.attr.numericShortcut, android.R.attr.checkable, android.R.attr.onClick, R.attr.actionLayout, R.attr.actionProviderClass, R.attr.actionViewClass, R.attr.alphabeticModifiers, R.attr.contentDescription, R.attr.iconTint, R.attr.iconTintMode, R.attr.numericModifiers, R.attr.showAsAction, R.attr.tooltipText};
    public static final int[] v = {android.R.attr.windowAnimationStyle, android.R.attr.itemTextAppearance, android.R.attr.horizontalDivider, android.R.attr.verticalDivider, android.R.attr.headerBackground, android.R.attr.itemBackground, android.R.attr.itemIconDisabledAlpha, R.attr.preserveIconSpacing, R.attr.subMenuArrow};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int[] f4110w = {android.R.attr.popupBackground, android.R.attr.popupAnimationStyle, R.attr.overlapAnchor};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f4111x = {R.attr.paddingBottomNoButtons, R.attr.paddingTopNoTitle};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f4112y = {android.R.attr.focusable, android.R.attr.maxWidth, android.R.attr.inputType, android.R.attr.imeOptions, R.attr.closeIcon, R.attr.commitIcon, R.attr.defaultQueryHint, R.attr.goIcon, R.attr.iconifiedByDefault, R.attr.layout, R.attr.queryBackground, R.attr.queryHint, R.attr.searchHintIcon, R.attr.searchIcon, R.attr.submitBackground, R.attr.suggestionRowLayout, R.attr.voiceIcon};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f4113z = {android.R.attr.entries, android.R.attr.popupBackground, android.R.attr.prompt, android.R.attr.dropDownWidth, R.attr.popupTheme};
    public static final int[] A = {android.R.attr.textSize, android.R.attr.typeface, android.R.attr.textStyle, android.R.attr.textColor, android.R.attr.textColorHint, android.R.attr.textColorLink, android.R.attr.shadowColor, android.R.attr.shadowDx, android.R.attr.shadowDy, android.R.attr.shadowRadius, android.R.attr.fontFamily, android.R.attr.textFontWeight, R.attr.fontFamily, R.attr.fontVariationSettings, R.attr.textAllCaps, R.attr.textLocale};
    public static final int[] B = {android.R.attr.gravity, android.R.attr.minHeight, R.attr.buttonGravity, R.attr.collapseContentDescription, R.attr.collapseIcon, R.attr.contentInsetEnd, R.attr.contentInsetEndWithActions, R.attr.contentInsetLeft, R.attr.contentInsetRight, R.attr.contentInsetStart, R.attr.contentInsetStartWithNavigation, R.attr.logo, R.attr.logoDescription, R.attr.maxButtonHeight, R.attr.menu, R.attr.navigationContentDescription, R.attr.navigationIcon, R.attr.popupTheme, R.attr.subtitle, R.attr.subtitleTextAppearance, R.attr.subtitleTextColor, R.attr.title, R.attr.titleMargin, R.attr.titleMarginBottom, R.attr.titleMarginEnd, R.attr.titleMarginStart, R.attr.titleMarginTop, R.attr.titleMargins, R.attr.titleTextAppearance, R.attr.titleTextColor};
    public static final int[] C = {android.R.attr.theme, android.R.attr.focusable, R.attr.paddingEnd, R.attr.paddingStart, R.attr.theme};
    public static final int[] D = {android.R.attr.background, R.attr.backgroundTint, R.attr.backgroundTintMode};
    public static final int[] E = {android.R.attr.id, android.R.attr.layout, android.R.attr.inflatedId};
    public static final int[] F = {android.R.attr.dither, android.R.attr.visible, android.R.attr.variablePadding, android.R.attr.constantSize, android.R.attr.enterFadeDuration, android.R.attr.exitFadeDuration};
    public static final int[] G = {android.R.attr.id, android.R.attr.drawable};
    public static final int[] H = {android.R.attr.drawable, android.R.attr.toId, android.R.attr.fromId, android.R.attr.reversible};
    public static final char[] I = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final int[] J = new int[0];
    public static final long[] K = new long[0];
    public static final Object[] L = new Object[0];
    public static String[] M = {"standard", "accelerate", "decelerate", "linear"};
    public static final int[] N = {android.R.attr.orientation, android.R.attr.clipToPadding, android.R.attr.descendantFocusability, R.attr.fastScrollEnabled, R.attr.fastScrollHorizontalThumbDrawable, R.attr.fastScrollHorizontalTrackDrawable, R.attr.fastScrollVerticalThumbDrawable, R.attr.fastScrollVerticalTrackDrawable, R.attr.layoutManager, R.attr.reverseLayout, R.attr.spanCount, R.attr.stackFromEnd};
    public static final Object[] O = new Object[0];

    public static int A(View view, int i3) {
        return s2.b.c(view.getContext(), i3, view.getClass().getCanonicalName());
    }

    public static final int C(int i3) {
        Resources system = Resources.getSystem();
        s.d.y(system, "Resources.getSystem()");
        return (int) TypedValue.applyDimension(1, i3, system.getDisplayMetrics());
    }

    public static final boolean E(Context context) {
        s.d.A(context, "$this$landscape");
        Resources resources = context.getResources();
        s.d.v(resources, "resources");
        return resources.getConfiguration().orientation == 2;
    }

    public static String H(String str, String str2, String str3) {
        int iIndexOf;
        int length = (!str2.isEmpty() && (iIndexOf = str.indexOf(str2)) > -1) ? str2.length() + iIndexOf : 0;
        int iIndexOf2 = str.indexOf(str3, length);
        if (iIndexOf2 < 0 || str3.isEmpty()) {
            iIndexOf2 = str.length();
        }
        return str.substring(length, iIndexOf2);
    }

    public static int J(int i3) {
        for (int i5 = 4; i5 < 32; i5++) {
            int i6 = (1 << i5) - 12;
            if (i3 <= i6) {
                return i6;
            }
        }
        return i3;
    }

    public static int K(int i3) {
        return J(i3 * 4) / 4;
    }

    public static int L(int i3) {
        return J(i3 * 8) / 8;
    }

    public static final boolean M(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    public static int N(int i3, int i5, float f5) {
        return z.a.a(z.a.c(i5, Math.round(Color.alpha(i5) * f5)), i3);
    }

    public static void P(View view, float f5) {
        Drawable background = view.getBackground();
        if (background instanceof f) {
            f fVar = (f) background;
            f.b bVar = fVar.f4114f;
            if (bVar.o != f5) {
                bVar.o = f5;
                fVar.w();
            }
        }
    }

    public static void S(View view, f fVar) {
        n2.a aVar = fVar.f4114f.f4132b;
        if (aVar != null && aVar.f3473a) {
            float elevation = 0.0f;
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                WeakHashMap<View, q> weakHashMap = o.f2945a;
                elevation += ((View) parent).getElevation();
            }
            f.b bVar = fVar.f4114f;
            if (bVar.f4141n != elevation) {
                bVar.f4141n = elevation;
                fVar.w();
            }
        }
    }

    public static final u3.a V(u3.a aVar, int i3) {
        s.d.z(aVar, "$this$step");
        boolean z4 = i3 > 0;
        Integer numValueOf = Integer.valueOf(i3);
        s.d.z(numValueOf, "step");
        if (z4) {
            int i5 = aVar.f4077f;
            int i6 = aVar.g;
            if (aVar.f4078h <= 0) {
                i3 = -i3;
            }
            return new u3.a(i5, i6, i3);
        }
        throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
    }

    public static final Object[] W(Collection collection) {
        int size = collection.size();
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                Object[] objArrCopyOf = new Object[size];
                int i3 = 0;
                while (true) {
                    int i5 = i3 + 1;
                    objArrCopyOf[i3] = it.next();
                    if (i5 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i6 = ((i5 * 3) + 1) >>> 1;
                        if (i6 <= i5) {
                            if (i5 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                            i6 = 2147483645;
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i6);
                        s.d.y(objArrCopyOf, "Arrays.copyOf(result, newSize)");
                    } else if (!it.hasNext()) {
                        Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i5);
                        s.d.y(objArrCopyOf2, "Arrays.copyOf(result, size)");
                        return objArrCopyOf2;
                    }
                    i3 = i5;
                }
            }
        }
        return O;
    }

    public static final Object[] X(Collection collection, Object[] objArr) {
        Object[] objArrCopyOf;
        Objects.requireNonNull(objArr);
        int size = collection.size();
        int i3 = 0;
        if (size == 0) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        if (size <= objArr.length) {
            objArrCopyOf = objArr;
        } else {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
            Objects.requireNonNull(objNewInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf = (Object[]) objNewInstance;
        }
        while (true) {
            int i5 = i3 + 1;
            objArrCopyOf[i3] = it.next();
            if (i5 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i6 = ((i5 * 3) + 1) >>> 1;
                if (i6 <= i5) {
                    if (i5 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                    i6 = 2147483645;
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i6);
                s.d.y(objArrCopyOf, "Arrays.copyOf(result, newSize)");
            } else if (!it.hasNext()) {
                if (objArrCopyOf == objArr) {
                    objArr[i5] = null;
                    return objArr;
                }
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i5);
                s.d.y(objArrCopyOf2, "Arrays.copyOf(result, size)");
                return objArrCopyOf2;
            }
            i3 = i5;
        }
    }

    public static final String Y(String str) {
        s.d.z(str, "$this$toCanonicalHost");
        int i3 = 0;
        int i5 = -1;
        if (!w3.j.x0(str, ":", false, 2)) {
            try {
                String ascii = IDN.toASCII(str);
                s.d.y(ascii, "IDN.toASCII(host)");
                Locale locale = Locale.US;
                s.d.y(locale, "Locale.US");
                String lowerCase = ascii.toLowerCase(locale);
                s.d.y(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i6 = 0; i6 < length; i6++) {
                    char cCharAt = lowerCase.charAt(i6);
                    if (s.d.D(cCharAt, 31) > 0 && s.d.D(cCharAt, 127) < 0 && w3.j.C0(" #%/:?@[\\]", cCharAt, 0, false, 6) == -1) {
                    }
                    i3 = 1;
                    break;
                }
                if (i3 != 0) {
                    return null;
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressS = (w3.g.v0(str, "[", false, 2) && w3.g.n0(str, "]", false, 2)) ? s(str, 1, str.length() - 1) : s(str, 0, str.length());
        if (inetAddressS == null) {
            return null;
        }
        byte[] address = inetAddressS.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return inetAddressS.getHostAddress();
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < address.length) {
            int i9 = i7;
            while (i9 < 16 && address[i9] == 0 && address[i9 + 1] == 0) {
                i9 += 2;
            }
            int i10 = i9 - i7;
            if (i10 > i8 && i10 >= 4) {
                i5 = i7;
                i8 = i10;
            }
            i7 = i9 + 2;
        }
        j4.e eVar = new j4.e();
        while (i3 < address.length) {
            if (i3 == i5) {
                eVar.M(58);
                i3 += i8;
                if (i3 == 16) {
                    eVar.M(58);
                }
            } else {
                if (i3 > 0) {
                    eVar.M(58);
                }
                byte b5 = address[i3];
                byte[] bArr = y3.c.f4568a;
                eVar.e(((b5 & 255) << 8) | (address[i3 + 1] & 255));
                i3 += 2;
            }
        }
        return eVar.E();
    }

    public static final u3.c b0(int i3, int i5) {
        if (i5 > Integer.MIN_VALUE) {
            return new u3.c(i3, i5 - 1);
        }
        u3.c cVar = u3.c.f4083j;
        return u3.c.f4082i;
    }

    public static final int c(char c) {
        if ('0' <= c && '9' >= c) {
            return c - '0';
        }
        char c5 = 'a';
        if ('a' > c || 'f' < c) {
            c5 = 'A';
            if ('A' > c || 'F' < c) {
                throw new IllegalArgumentException("Unexpected hex digit: " + c);
            }
        }
        return (c - c5) + 10;
    }

    public static final void d(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        s.d.z(th, "$this$addSuppressed");
        s.d.z(th2, "exception");
        if (th != th2) {
            p3.b.f3588a.a(th, th2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x01e8 A[PHI: r22 r23
      0x01e8: PHI (r22v3 boolean) = (r22v1 boolean), (r22v7 boolean) binds: [B:123:0x01e6, B:114:0x01d0] A[DONT_GENERATE, DONT_INLINE]
      0x01e8: PHI (r23v3 boolean) = (r23v1 boolean), (r23v6 boolean) binds: [B:123:0x01e6, B:114:0x01d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01ea A[PHI: r22 r23
      0x01ea: PHI (r22v5 boolean) = (r22v1 boolean), (r22v7 boolean) binds: [B:123:0x01e6, B:114:0x01d0] A[DONT_GENERATE, DONT_INLINE]
      0x01ea: PHI (r23v5 boolean) = (r23v1 boolean), (r23v6 boolean) binds: [B:123:0x01e6, B:114:0x01d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0645  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x06ec  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x06ef  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x06f5  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x06fc  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x070c  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0712 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0731 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void e(q.e eVar, p.d dVar, ArrayList arrayList, int i3) {
        int i5;
        q.b[] bVarArr;
        int i6;
        boolean z4;
        int i7;
        boolean z5;
        boolean z6;
        int i8;
        q.b[] bVarArr2;
        q.d dVar2;
        q.d dVar3;
        q.d dVar4;
        int i9;
        p.d dVar5;
        int i10;
        q.d dVar6;
        q.c cVar;
        p.h hVar;
        q.c cVar2;
        p.h hVar2;
        q.c cVar3;
        q.c cVar4;
        p.h hVar3;
        q.c cVar5;
        q.d dVar7;
        q.d dVar8;
        q.d dVar9;
        p.h hVar4;
        int size;
        int i11;
        q.b bVar;
        ArrayList<q.d> arrayList2;
        q.d dVar10;
        q.d dVar11;
        b.a aVar;
        p.h hVar5;
        p.h hVar6;
        int i12;
        int i13;
        int i14;
        q.d dVar12;
        q.b[] bVarArr3;
        q.d dVar13;
        int i15;
        int i16;
        q.d dVar14;
        q.e eVar2 = eVar;
        p.d dVar15 = dVar;
        ArrayList arrayList3 = arrayList;
        int i17 = 2;
        if (i3 == 0) {
            i5 = eVar2.f3656t0;
            bVarArr = eVar2.f3659w0;
            i6 = 0;
        } else {
            i5 = eVar2.f3657u0;
            bVarArr = eVar2.f3658v0;
            i6 = 2;
        }
        int i18 = 0;
        while (i18 < i5) {
            q.b bVar2 = bVarArr[i18];
            int i19 = 8;
            int i20 = 1;
            if (!bVar2.t) {
                int i21 = bVar2.o * 2;
                q.d dVar16 = bVar2.f3591a;
                q.d dVar17 = dVar16;
                boolean z7 = false;
                while (!z7) {
                    bVar2.f3597i += i20;
                    q.d[] dVarArr = dVar16.f3635i0;
                    int i22 = bVar2.o;
                    dVarArr[i22] = null;
                    dVar16.f3633h0[i22] = null;
                    if (dVar16.f3624c0 != i19) {
                        bVar2.l += i20;
                        if (dVar16.k(i22) != 3) {
                            int i23 = bVar2.f3600m;
                            int i24 = bVar2.o;
                            bVar2.f3600m = i23 + (i24 == 0 ? dVar16.r() : i24 == i20 ? dVar16.l() : 0);
                        }
                        int iD = dVar16.L[i21].d() + bVar2.f3600m;
                        bVar2.f3600m = iD;
                        int i25 = i21 + 1;
                        bVar2.f3600m = dVar16.L[i25].d() + iD;
                        int iD2 = dVar16.L[i21].d() + bVar2.f3601n;
                        bVar2.f3601n = iD2;
                        bVar2.f3601n = dVar16.L[i25].d() + iD2;
                        if (bVar2.f3592b == null) {
                            bVar2.f3592b = dVar16;
                        }
                        bVar2.f3593d = dVar16;
                        int[] iArr = dVar16.O;
                        int i26 = bVar2.o;
                        if (iArr[i26] == 3) {
                            int[] iArr2 = dVar16.f3641n;
                            if (iArr2[i26] == 0 || iArr2[i26] == 3 || iArr2[i26] == i17) {
                                bVar2.f3598j++;
                                float[] fArr = dVar16.f3631g0;
                                float f5 = fArr[i26];
                                if (f5 > 0.0f) {
                                    bVar2.f3599k += fArr[i26];
                                }
                                if (dVar16.f3624c0 != 8 && iArr[i26] == 3 && (iArr2[i26] == 0 || iArr2[i26] == 3)) {
                                    if (f5 < 0.0f) {
                                        bVar2.f3603q = true;
                                    } else {
                                        bVar2.f3604r = true;
                                    }
                                    if (bVar2.f3596h == null) {
                                        bVar2.f3596h = new ArrayList<>();
                                    }
                                    bVar2.f3596h.add(dVar16);
                                }
                                if (bVar2.f3595f == null) {
                                    bVar2.f3595f = dVar16;
                                }
                                q.d dVar18 = bVar2.g;
                                if (dVar18 != null) {
                                    dVar18.f3633h0[bVar2.o] = dVar16;
                                }
                                bVar2.g = dVar16;
                            }
                        }
                    }
                    if (dVar17 != dVar16) {
                        dVar17.f3635i0[bVar2.o] = dVar16;
                    }
                    q.c cVar6 = dVar16.L[i21 + 1].f3610f;
                    if (cVar6 != null) {
                        dVar14 = cVar6.f3608d;
                        q.c[] cVarArr = dVar14.L;
                        if (cVarArr[i21].f3610f == null || cVarArr[i21].f3610f.f3608d != dVar16) {
                            dVar14 = null;
                        }
                    }
                    if (dVar14 == null) {
                        dVar14 = dVar16;
                        z7 = true;
                    }
                    dVar17 = dVar16;
                    i20 = 1;
                    i19 = 8;
                    i17 = 2;
                    dVar16 = dVar14;
                }
                q.d dVar19 = bVar2.f3592b;
                if (dVar19 != null) {
                    bVar2.f3600m -= dVar19.L[i21].d();
                }
                q.d dVar20 = bVar2.f3593d;
                if (dVar20 != null) {
                    bVar2.f3600m -= dVar20.L[i21 + 1].d();
                }
                bVar2.c = dVar16;
                if (bVar2.o == 0 && bVar2.f3602p) {
                    bVar2.f3594e = dVar16;
                } else {
                    bVar2.f3594e = bVar2.f3591a;
                }
                bVar2.f3605s = bVar2.f3604r && bVar2.f3603q;
            }
            bVar2.t = true;
            if (arrayList3 == null || arrayList3.contains(bVar2.f3591a)) {
                q.d dVar21 = bVar2.f3591a;
                q.d dVar22 = bVar2.c;
                q.d dVar23 = bVar2.f3592b;
                q.d dVar24 = bVar2.f3593d;
                q.d dVar25 = bVar2.f3594e;
                float f6 = bVar2.f3599k;
                boolean z8 = eVar2.O[i3] == 2;
                if (i3 == 0) {
                    int i27 = dVar25.f3628e0;
                    boolean z9 = i27 == 0;
                    if (i27 == 1) {
                        i16 = 2;
                        z5 = true;
                    } else {
                        i16 = 2;
                        z5 = false;
                    }
                    z4 = z9;
                    z6 = i27 == i16;
                } else {
                    int i28 = dVar25.f3630f0;
                    z4 = i28 == 0;
                    if (i28 == 1) {
                        i7 = 2;
                        z5 = true;
                    } else {
                        i7 = 2;
                        z5 = false;
                    }
                    if (i28 == i7) {
                    }
                }
                q.d dVar26 = dVar21;
                boolean z10 = false;
                while (!z10) {
                    q.c cVar7 = dVar26.L[i6];
                    int i29 = z6 ? 1 : 4;
                    int iD3 = cVar7.d();
                    int i30 = i18;
                    boolean z11 = dVar26.O[i3] == 3 && dVar26.f3641n[i3] == 0;
                    q.c cVar8 = cVar7.f3610f;
                    if (cVar8 != null && dVar26 != dVar21) {
                        iD3 = cVar8.d() + iD3;
                    }
                    int i31 = iD3;
                    if (!z6 || dVar26 == dVar21 || dVar26 == dVar23) {
                        i14 = i5;
                    } else {
                        i14 = i5;
                        i29 = 8;
                    }
                    q.c cVar9 = cVar7.f3610f;
                    if (cVar9 != null) {
                        if (dVar26 == dVar23) {
                            bVarArr3 = bVarArr;
                            dVar12 = dVar25;
                            dVar15.f(cVar7.f3612i, cVar9.f3612i, i31, 6);
                        } else {
                            dVar12 = dVar25;
                            bVarArr3 = bVarArr;
                            dVar15.f(cVar7.f3612i, cVar9.f3612i, i31, 8);
                        }
                        dVar15.d(cVar7.f3612i, cVar7.f3610f.f3612i, i31, (!z11 || z6) ? i29 : 5);
                    } else {
                        dVar12 = dVar25;
                        bVarArr3 = bVarArr;
                    }
                    if (z8) {
                        if (dVar26.f3624c0 == 8 || dVar26.O[i3] != 3) {
                            i15 = 0;
                        } else {
                            q.c[] cVarArr2 = dVar26.L;
                            i15 = 0;
                            dVar15.f(cVarArr2[i6 + 1].f3612i, cVarArr2[i6].f3612i, 0, 5);
                        }
                        dVar15.f(dVar26.L[i6].f3612i, eVar2.L[i6].f3612i, i15, 8);
                    }
                    q.c cVar10 = dVar26.L[i6 + 1].f3610f;
                    if (cVar10 != null) {
                        dVar13 = cVar10.f3608d;
                        q.c[] cVarArr3 = dVar13.L;
                        if (cVarArr3[i6].f3610f == null || cVarArr3[i6].f3610f.f3608d != dVar26) {
                            dVar13 = null;
                        }
                    }
                    if (dVar13 != null) {
                        dVar26 = dVar13;
                    } else {
                        z10 = true;
                    }
                    i5 = i14;
                    i18 = i30;
                    bVarArr = bVarArr3;
                    dVar25 = dVar12;
                }
                q.d dVar27 = dVar25;
                int i32 = i18;
                i8 = i5;
                bVarArr2 = bVarArr;
                if (dVar24 != null) {
                    int i33 = i6 + 1;
                    if (dVar22.L[i33].f3610f != null) {
                        q.c cVar11 = dVar24.L[i33];
                        if ((dVar24.O[i3] == 3 && dVar24.f3641n[i3] == 0) && !z6) {
                            q.c cVar12 = cVar11.f3610f;
                            if (cVar12.f3608d == eVar2) {
                                dVar15.d(cVar11.f3612i, cVar12.f3612i, -cVar11.d(), 5);
                            }
                            dVar15.g(cVar11.f3612i, dVar22.L[i33].f3610f.f3612i, -cVar11.d(), 6);
                        } else if (z6) {
                            q.c cVar13 = cVar11.f3610f;
                            if (cVar13.f3608d == eVar2) {
                                dVar15.d(cVar11.f3612i, cVar13.f3612i, -cVar11.d(), 4);
                            }
                            dVar15.g(cVar11.f3612i, dVar22.L[i33].f3610f.f3612i, -cVar11.d(), 6);
                        }
                    }
                    if (z8) {
                        int i34 = i6 + 1;
                        p.h hVar7 = eVar2.L[i34].f3612i;
                        q.c[] cVarArr4 = dVar22.L;
                        dVar15.f(hVar7, cVarArr4[i34].f3612i, cVarArr4[i34].d(), 8);
                    }
                    ArrayList<q.d> arrayList4 = bVar2.f3596h;
                    if (arrayList4 != null && (size = arrayList4.size()) > 1) {
                        float f7 = (!bVar2.f3603q || bVar2.f3605s) ? f6 : bVar2.f3598j;
                        q.d dVar28 = null;
                        float f8 = 0.0f;
                        int i35 = 0;
                        while (i35 < size) {
                            q.d dVar29 = arrayList4.get(i35);
                            float f9 = dVar29.f3631g0[i3];
                            if (f9 >= 0.0f) {
                                if (f9 != 0.0f) {
                                    q.c[] cVarArr5 = dVar29.L;
                                    p.h hVar8 = cVarArr5[i6 + 1].f3612i;
                                    hVar5 = cVarArr5[i6].f3612i;
                                    i11 = size;
                                    hVar6 = hVar8;
                                    i12 = 0;
                                    i13 = 8;
                                    dVar15.d(hVar6, hVar5, i12, i13);
                                    bVar = bVar2;
                                    arrayList2 = arrayList4;
                                    dVar10 = dVar22;
                                } else {
                                    i11 = size;
                                    if (dVar28 != null) {
                                        q.c[] cVarArr6 = dVar28.L;
                                        p.h hVar9 = cVarArr6[i6].f3612i;
                                        int i36 = i6 + 1;
                                        p.h hVar10 = cVarArr6[i36].f3612i;
                                        q.c[] cVarArr7 = dVar29.L;
                                        arrayList2 = arrayList4;
                                        p.h hVar11 = cVarArr7[i6].f3612i;
                                        p.h hVar12 = cVarArr7[i36].f3612i;
                                        dVar11 = dVar29;
                                        p.b bVarM = dVar.m();
                                        bVar = bVar2;
                                        bVarM.f3541b = 0.0f;
                                        dVar10 = dVar22;
                                        float f10 = -1.0f;
                                        if (f7 == 0.0f || f8 == f9) {
                                            bVarM.f3542d.f(hVar9, 1.0f);
                                            bVarM.f3542d.f(hVar10, -1.0f);
                                            bVarM.f3542d.f(hVar12, 1.0f);
                                            aVar = bVarM.f3542d;
                                        } else {
                                            if (f8 == 0.0f) {
                                                bVarM.f3542d.f(hVar9, 1.0f);
                                                bVarM.f3542d.f(hVar10, -1.0f);
                                            } else if (f9 == 0.0f) {
                                                bVarM.f3542d.f(hVar11, 1.0f);
                                                bVarM.f3542d.f(hVar12, -1.0f);
                                            } else {
                                                float f11 = (f8 / f7) / (f9 / f7);
                                                bVarM.f3542d.f(hVar9, 1.0f);
                                                bVarM.f3542d.f(hVar10, -1.0f);
                                                bVarM.f3542d.f(hVar12, f11);
                                                aVar = bVarM.f3542d;
                                                f10 = -f11;
                                            }
                                            dVar15.c(bVarM);
                                        }
                                        aVar.f(hVar11, f10);
                                        dVar15.c(bVarM);
                                    } else {
                                        bVar = bVar2;
                                        arrayList2 = arrayList4;
                                        dVar10 = dVar22;
                                        dVar11 = dVar29;
                                    }
                                    f8 = f9;
                                    dVar28 = dVar11;
                                }
                            } else if (bVar2.f3605s) {
                                q.c[] cVarArr8 = dVar29.L;
                                p.h hVar13 = cVarArr8[i6 + 1].f3612i;
                                hVar5 = cVarArr8[i6].f3612i;
                                i11 = size;
                                hVar6 = hVar13;
                                i12 = 0;
                                i13 = 4;
                                dVar15.d(hVar6, hVar5, i12, i13);
                                bVar = bVar2;
                                arrayList2 = arrayList4;
                                dVar10 = dVar22;
                            } else {
                                f9 = 1.0f;
                                if (f9 != 0.0f) {
                                }
                            }
                            i35++;
                            size = i11;
                            dVar22 = dVar10;
                            arrayList4 = arrayList2;
                            bVar2 = bVar;
                        }
                    }
                    q.b bVar3 = bVar2;
                    q.d dVar30 = dVar22;
                    if (dVar23 == null || !(dVar23 == dVar24 || z6)) {
                        dVar2 = dVar24;
                        dVar3 = dVar23;
                        dVar4 = dVar30;
                        i9 = i32;
                        if (!z4 || dVar3 == null) {
                            if (z5 && dVar3 != null) {
                                int i37 = bVar3.f3598j;
                                boolean z12 = i37 > 0 && bVar3.f3597i == i37;
                                q.d dVar31 = dVar3;
                                q.d dVar32 = dVar31;
                                while (dVar31 != null) {
                                    q.d dVar33 = dVar31.f3635i0[i3];
                                    while (dVar33 != null && dVar33.f3624c0 == 8) {
                                        dVar33 = dVar33.f3635i0[i3];
                                    }
                                    if (dVar31 == dVar3 || dVar31 == dVar2 || dVar33 == null) {
                                        dVar6 = dVar33;
                                    } else {
                                        q.d dVar34 = dVar33 == dVar2 ? null : dVar33;
                                        q.c cVar14 = dVar31.L[i6];
                                        p.h hVar14 = cVar14.f3612i;
                                        int i38 = i6 + 1;
                                        p.h hVar15 = dVar32.L[i38].f3612i;
                                        int iD4 = cVar14.d();
                                        int iD5 = dVar31.L[i38].d();
                                        if (dVar34 != null) {
                                            cVar = dVar34.L[i6];
                                            hVar = cVar.f3612i;
                                            cVar2 = cVar.f3610f;
                                            if (cVar2 == null) {
                                                hVar2 = null;
                                            }
                                            int iD6 = cVar == null ? cVar.d() + iD5 : iD5;
                                            int iD7 = dVar32.L[i38].d() + iD4;
                                            int i39 = !z12 ? 8 : 4;
                                            if (hVar14 == null && hVar15 != null && hVar != null && hVar2 != null) {
                                                dVar.b(hVar14, hVar15, iD7, 0.5f, hVar, hVar2, iD6, i39);
                                            }
                                            dVar6 = dVar34;
                                        } else {
                                            cVar = dVar2.L[i6];
                                            hVar = cVar != null ? cVar.f3612i : null;
                                            cVar2 = dVar31.L[i38];
                                        }
                                        hVar2 = cVar2.f3612i;
                                        if (cVar == null) {
                                        }
                                        int iD72 = dVar32.L[i38].d() + iD4;
                                        if (!z12) {
                                        }
                                        if (hVar14 == null) {
                                            dVar6 = dVar34;
                                        }
                                    }
                                    if (dVar31.f3624c0 != 8) {
                                        dVar32 = dVar31;
                                    }
                                    dVar31 = dVar6;
                                }
                                q.c cVar15 = dVar3.L[i6];
                                q.c cVar16 = dVar21.L[i6].f3610f;
                                int i40 = i6 + 1;
                                q.c cVar17 = dVar2.L[i40];
                                q.c cVar18 = dVar4.L[i40].f3610f;
                                if (cVar16 == null) {
                                    dVar5 = dVar;
                                    i10 = 5;
                                } else if (dVar3 != dVar2) {
                                    dVar5 = dVar;
                                    i10 = 5;
                                    dVar5.d(cVar15.f3612i, cVar16.f3612i, cVar15.d(), 5);
                                } else {
                                    dVar5 = dVar;
                                    i10 = 5;
                                    if (cVar18 != null) {
                                        dVar.b(cVar15.f3612i, cVar16.f3612i, cVar15.d(), 0.5f, cVar17.f3612i, cVar18.f3612i, cVar17.d(), 5);
                                    }
                                }
                                if (cVar18 != null && dVar3 != dVar2) {
                                    dVar5.d(cVar17.f3612i, cVar18.f3612i, -cVar17.d(), i10);
                                }
                            }
                            if ((z4 || z5) && dVar3 != null && dVar3 != dVar2) {
                                q.c[] cVarArr9 = dVar3.L;
                                q.c cVar19 = cVarArr9[i6];
                                int i41 = i6 + 1;
                                q.c cVar20 = dVar2.L[i41];
                                q.c cVar21 = cVar19.f3610f;
                                hVar4 = cVar21 != null ? cVar21.f3612i : null;
                                q.c cVar22 = cVar20.f3610f;
                                p.h hVar16 = cVar22 != null ? cVar22.f3612i : null;
                                if (dVar4 != dVar2) {
                                    q.c cVar23 = dVar4.L[i41].f3610f;
                                    hVar16 = cVar23 != null ? cVar23.f3612i : null;
                                }
                                if (dVar3 == dVar2) {
                                    cVar19 = cVarArr9[i6];
                                    cVar20 = cVarArr9[i41];
                                }
                                if (hVar4 != null && hVar16 != null) {
                                    dVar.b(cVar19.f3612i, hVar4, cVar19.d(), 0.5f, hVar16, cVar20.f3612i, dVar2.L[i41].d(), 5);
                                }
                            }
                        } else {
                            int i42 = bVar3.f3598j;
                            boolean z13 = i42 > 0 && bVar3.f3597i == i42;
                            q.d dVar35 = dVar3;
                            q.d dVar36 = dVar35;
                            while (dVar36 != null) {
                                q.d dVar37 = dVar36.f3635i0[i3];
                                while (dVar37 != null && dVar37.f3624c0 == 8) {
                                    dVar37 = dVar37.f3635i0[i3];
                                }
                                if (dVar37 != null || dVar36 == dVar2) {
                                    q.c cVar24 = dVar36.L[i6];
                                    p.h hVar17 = cVar24.f3612i;
                                    q.c cVar25 = cVar24.f3610f;
                                    p.h hVar18 = cVar25 != null ? cVar25.f3612i : null;
                                    if (dVar35 != dVar36) {
                                        cVar3 = dVar35.L[i6 + 1];
                                    } else {
                                        if (dVar36 == dVar3 && dVar35 == dVar36) {
                                            q.c[] cVarArr10 = dVar21.L;
                                            if (cVarArr10[i6].f3610f != null) {
                                                cVar3 = cVarArr10[i6].f3610f;
                                            } else {
                                                hVar18 = null;
                                            }
                                        }
                                        int iD8 = cVar24.d();
                                        int i43 = i6 + 1;
                                        int iD9 = dVar36.L[i43].d();
                                        if (dVar37 == null) {
                                            cVar4 = dVar37.L[i6];
                                            hVar3 = cVar4.f3612i;
                                            cVar5 = dVar36.L[i43];
                                        } else {
                                            cVar4 = dVar4.L[i43].f3610f;
                                            hVar3 = cVar4 != null ? cVar4.f3612i : null;
                                            cVar5 = dVar36.L[i43];
                                        }
                                        p.h hVar19 = cVar5.f3612i;
                                        if (cVar4 != null) {
                                            iD9 += cVar4.d();
                                        }
                                        if (dVar35 != null) {
                                            iD8 += dVar35.L[i43].d();
                                        }
                                        if (hVar17 != null || hVar18 == null || hVar3 == null || hVar19 == null) {
                                            dVar7 = dVar37;
                                            dVar8 = dVar35;
                                            dVar9 = dVar36;
                                        } else {
                                            if (dVar36 == dVar3) {
                                                iD8 = dVar3.L[i6].d();
                                            }
                                            p.h hVar20 = hVar3;
                                            dVar7 = dVar37;
                                            dVar8 = dVar35;
                                            dVar9 = dVar36;
                                            dVar.b(hVar17, hVar18, iD8, 0.5f, hVar20, hVar19, dVar36 == dVar2 ? dVar2.L[i43].d() : iD9, z13 ? 8 : 5);
                                        }
                                    }
                                    hVar18 = cVar3.f3612i;
                                    int iD82 = cVar24.d();
                                    int i432 = i6 + 1;
                                    int iD92 = dVar36.L[i432].d();
                                    if (dVar37 == null) {
                                    }
                                    p.h hVar192 = cVar5.f3612i;
                                    if (cVar4 != null) {
                                    }
                                    if (dVar35 != null) {
                                    }
                                    if (hVar17 != null) {
                                        dVar7 = dVar37;
                                        dVar8 = dVar35;
                                        dVar9 = dVar36;
                                    }
                                }
                                dVar35 = dVar9.f3624c0 != 8 ? dVar9 : dVar8;
                                dVar36 = dVar7;
                            }
                        }
                    } else {
                        q.c cVar26 = dVar21.L[i6];
                        dVar4 = dVar30;
                        int i44 = i6 + 1;
                        q.c cVar27 = dVar4.L[i44];
                        q.c cVar28 = cVar26.f3610f;
                        p.h hVar21 = cVar28 != null ? cVar28.f3612i : null;
                        q.c cVar29 = cVar27.f3610f;
                        p.h hVar22 = cVar29 != null ? cVar29.f3612i : null;
                        q.c cVar30 = dVar23.L[i6];
                        q.c cVar31 = dVar24.L[i44];
                        if (hVar21 == null || hVar22 == null) {
                            dVar2 = dVar24;
                            dVar3 = dVar23;
                            i9 = i32;
                        } else {
                            float f12 = i3 == 0 ? dVar27.Z : dVar27.f3621a0;
                            int iD10 = cVar30.d();
                            dVar2 = dVar24;
                            dVar3 = dVar23;
                            i9 = i32;
                            dVar.b(cVar30.f3612i, hVar21, iD10, f12, hVar22, cVar31.f3612i, cVar31.d(), 7);
                        }
                    }
                    dVar5 = dVar;
                    if (z4) {
                        q.c[] cVarArr92 = dVar3.L;
                        q.c cVar192 = cVarArr92[i6];
                        int i412 = i6 + 1;
                        q.c cVar202 = dVar2.L[i412];
                        q.c cVar212 = cVar192.f3610f;
                        if (cVar212 != null) {
                        }
                        q.c cVar222 = cVar202.f3610f;
                        if (cVar222 != null) {
                        }
                        if (dVar4 != dVar2) {
                        }
                        if (dVar3 == dVar2) {
                        }
                        if (hVar4 != null) {
                        }
                    } else {
                        q.c[] cVarArr922 = dVar3.L;
                        q.c cVar1922 = cVarArr922[i6];
                        int i4122 = i6 + 1;
                        q.c cVar2022 = dVar2.L[i4122];
                        q.c cVar2122 = cVar1922.f3610f;
                        if (cVar2122 != null) {
                        }
                        q.c cVar2222 = cVar2022.f3610f;
                        if (cVar2222 != null) {
                        }
                        if (dVar4 != dVar2) {
                        }
                        if (dVar3 == dVar2) {
                        }
                        if (hVar4 != null) {
                        }
                    }
                }
            } else {
                i9 = i18;
                dVar5 = dVar15;
                i8 = i5;
                bVarArr2 = bVarArr;
            }
            i18 = i9 + 1;
            eVar2 = eVar;
            arrayList3 = arrayList;
            dVar15 = dVar5;
            i5 = i8;
            bVarArr = bVarArr2;
            i17 = 2;
        }
    }

    public static final boolean h(byte[] bArr, int i3, byte[] bArr2, int i5, int i6) {
        s.d.z(bArr, "a");
        for (int i7 = 0; i7 < i6; i7++) {
            if (bArr[i7 + i3] != bArr2[i7 + i5]) {
                return false;
            }
        }
        return true;
    }

    public static int i(int[] iArr, int i3, int i5) {
        int i6 = i3 - 1;
        int i7 = 0;
        while (i7 <= i6) {
            int i8 = (i7 + i6) >>> 1;
            int i9 = iArr[i8];
            if (i9 < i5) {
                i7 = i8 + 1;
            } else {
                if (i9 <= i5) {
                    return i8;
                }
                i6 = i8 - 1;
            }
        }
        return ~i7;
    }

    public static int j(long[] jArr, int i3, long j3) {
        int i5 = i3 - 1;
        int i6 = 0;
        while (i6 <= i5) {
            int i7 = (i6 + i5) >>> 1;
            long j5 = jArr[i7];
            if (j5 < j3) {
                i6 = i7 + 1;
            } else {
                if (j5 <= j3) {
                    return i7;
                }
                i5 = i7 - 1;
            }
        }
        return ~i6;
    }

    public static int k(int i3) {
        if (i3 >= 0) {
            return i3;
        }
        throw new IllegalArgumentException();
    }

    public static Object m(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(String.valueOf(obj2));
    }

    public static final void n(long j3, long j5, long j6) {
        if ((j5 | j6) < 0 || j5 > j3 || j3 - j5 < j6) {
            throw new ArrayIndexOutOfBoundsException("size=" + j3 + " offset=" + j5 + " byteCount=" + j6);
        }
    }

    public static final int o(int i3) {
        if (2 <= i3 && 36 >= i3) {
            return i3;
        }
        throw new IllegalArgumentException("radix " + i3 + " was not in valid range " + new u3.c(2, 36));
    }

    public static final void q(Closeable closeable, Throwable th) throws IllegalAccessException, IOException, InvocationTargetException {
        if (closeable == null) {
            return;
        }
        if (th == null) {
            closeable.close();
            return;
        }
        try {
            closeable.close();
        } catch (Throwable th2) {
            d(th, th2);
        }
    }

    public static e r(int i3) {
        return i3 != 0 ? i3 != 1 ? new h() : new d() : new h();
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x00d9, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d A[LOOP:2: B:24:0x004a->B:49:0x008d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x009e A[EDGE_INSN: B:90:0x009e->B:53:0x009e BREAK  A[LOOP:2: B:24:0x004a->B:49:0x008d], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InetAddress s(String str, int i3, int i5) {
        boolean z4;
        int i6;
        int i7;
        int i8 = 16;
        byte[] bArr = new byte[16];
        int i9 = -1;
        boolean z5 = false;
        int i10 = i3;
        int i11 = 0;
        int i12 = -1;
        int i13 = -1;
        while (true) {
            if (i10 < i5) {
                if (i11 != i8) {
                    int i14 = i10 + 2;
                    if (i14 <= i5 && w3.g.u0(str, "::", i10, z5, 4)) {
                        if (i12 == i9) {
                            i11 += 2;
                            i12 = i11;
                            if (i14 != i5) {
                                i13 = i14;
                                i10 = i13;
                                int i15 = 0;
                                while (i10 < i5) {
                                }
                                i7 = i10 - i13;
                                if (i7 == 0) {
                                    break;
                                }
                                break;
                                break;
                            }
                            break;
                        }
                        return null;
                    }
                    if (i11 != 0) {
                        if (w3.g.u0(str, ":", i10, z5, 4)) {
                            i10++;
                        } else {
                            if (!w3.g.u0(str, ".", i10, z5, 4)) {
                                return null;
                            }
                            int i16 = i11 - 2;
                            int i17 = i16;
                            loop2: while (true) {
                                if (i13 >= i5) {
                                    z4 = i17 == i16 + 4;
                                } else {
                                    if (i17 == i8) {
                                        break;
                                    }
                                    if (i17 == i16) {
                                        i6 = i13;
                                        int i18 = 0;
                                        while (i6 < i5) {
                                            char cCharAt = str.charAt(i6);
                                            if (s.d.D(cCharAt, 48) >= 0 && s.d.D(cCharAt, 57) <= 0) {
                                                if ((i18 == 0 && i13 != i6) || (i18 = ((i18 * 10) + cCharAt) - 48) > 255) {
                                                    break loop2;
                                                }
                                                i6++;
                                            } else {
                                                break;
                                            }
                                        }
                                        if (i6 - i13 != 0) {
                                            break;
                                        }
                                        bArr[i17] = (byte) i18;
                                        i17++;
                                        i13 = i6;
                                        i8 = 16;
                                    } else {
                                        if (str.charAt(i13) != '.') {
                                            break;
                                        }
                                        i13++;
                                        i6 = i13;
                                        int i182 = 0;
                                        while (i6 < i5) {
                                        }
                                        if (i6 - i13 != 0) {
                                        }
                                    }
                                }
                            }
                            if (!z4) {
                                return null;
                            }
                            i11 += 2;
                        }
                    }
                    i13 = i10;
                    i10 = i13;
                    int i152 = 0;
                    while (i10 < i5) {
                        int iQ = y3.c.q(str.charAt(i10));
                        if (iQ == -1) {
                            break;
                        }
                        i152 = (i152 << 4) + iQ;
                        i10++;
                    }
                    i7 = i10 - i13;
                    if (i7 == 0 || i7 > 4) {
                        break;
                    }
                    int i19 = i11 + 1;
                    bArr[i11] = (byte) ((i152 >>> 8) & 255);
                    i11 = i19 + 1;
                    bArr[i19] = (byte) (i152 & 255);
                    i8 = 16;
                    i9 = -1;
                    z5 = false;
                } else {
                    return null;
                }
            } else {
                break;
            }
        }
        if (i11 != 16) {
            if (i12 == -1) {
                return null;
            }
            int i20 = i11 - i12;
            System.arraycopy(bArr, i12, bArr, 16 - i20, i20);
            Arrays.fill(bArr, i12, (16 - i11) + i12, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }

    public static final u3.a t(int i3, int i5) {
        return new u3.a(i3, i5, -1);
    }

    public static boolean u(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static final boolean v(char c, char c5, boolean z4) {
        if (c == c5) {
            return true;
        }
        if (z4) {
            return Character.toUpperCase(c) == Character.toUpperCase(c5) || Character.toLowerCase(c) == Character.toLowerCase(c5);
        }
        return false;
    }

    public static final int w(Context context, String str) {
        return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier(str, "dimen", "android"));
    }

    public static final List y(View view) {
        s.d.A(view, "$this$children");
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = viewGroup.getChildAt(i3);
                arrayList.add(childAt);
                s.d.v(childAt, "child");
                arrayList.addAll(y(childAt));
            }
        }
        return arrayList;
    }

    public static int z(Context context, int i3, int i5) {
        TypedValue typedValueA = s2.b.a(context, i3);
        return typedValueA != null ? typedValueA.data : i5;
    }

    public void B(l lVar, float f5, float f6, float f7) {
        throw null;
    }

    public void D(float f5, float f6, float f7, l lVar) {
        lVar.d(f5, 0.0f);
    }

    public float F(m.a aVar) {
        return x(aVar).f3387e;
    }

    public float G(m.a aVar) {
        return x(aVar).f3384a;
    }

    public float I(View view) {
        throw null;
    }

    public void O(View view) {
        throw null;
    }

    public void Q(View view, int i3, int i5, int i6, int i7) {
        if (!Q) {
            try {
                Class cls = Integer.TYPE;
                Method declaredMethod = View.class.getDeclaredMethod("setFrame", cls, cls, cls, cls);
                P = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e5) {
                Log.i("ViewUtilsBase", "Failed to retrieve setFrame method", e5);
            }
            Q = true;
        }
        Method method = P;
        if (method != null) {
            try {
                method.invoke(view, Integer.valueOf(i3), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e6) {
                throw new RuntimeException(e6.getCause());
            }
        }
    }

    public void R(m.a aVar, float f5) {
        m.c cVarX = x(aVar);
        CardView.a aVar2 = (CardView.a) aVar;
        boolean useCompatPadding = CardView.this.getUseCompatPadding();
        boolean zA = aVar2.a();
        if (f5 != cVarX.f3387e || cVarX.f3388f != useCompatPadding || cVarX.g != zA) {
            cVarX.f3387e = f5;
            cVarX.f3388f = useCompatPadding;
            cVarX.g = zA;
            cVarX.c(null);
            cVarX.invalidateSelf();
        }
        if (!CardView.this.getUseCompatPadding()) {
            aVar2.b(0, 0, 0, 0);
            return;
        }
        float f6 = x(aVar).f3387e;
        float f7 = x(aVar).f3384a;
        int iCeil = (int) Math.ceil(m.d.a(f6, f7, aVar2.a()));
        int iCeil2 = (int) Math.ceil(m.d.b(f6, f7, aVar2.a()));
        aVar2.b(iCeil, iCeil2, iCeil, iCeil2);
    }

    public void T(View view, float f5) {
        throw null;
    }

    public void U(View view, int i3) {
        if (!S) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                R = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            S = true;
        }
        Field field = R;
        if (field != null) {
            try {
                R.setInt(view, i3 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public void Z(View view, Matrix matrix) {
        throw null;
    }

    @Override // x3.b
    public x a(b0 b0Var, y yVar) {
        return null;
    }

    public void a0(View view, Matrix matrix) {
        throw null;
    }

    @Override // x3.n
    public List b(String str) throws UnknownHostException {
        s.d.z(str, "hostname");
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            s.d.y(allByName, "InetAddress.getAllByName(hostname)");
            int length = allByName.length;
            return length != 0 ? length != 1 ? new ArrayList(new n3.c(allByName, false)) : s.d.S(allByName[0]) : n3.j.f3483f;
        } catch (NullPointerException e5) {
            UnknownHostException unknownHostException = new UnknownHostException(androidx.activity.result.a.i("Broken system behaviour for dns lookup of ", str));
            unknownHostException.initCause(e5);
            throw unknownHostException;
        }
    }

    @Override // p1.b
    public t f(t tVar, a1.j jVar) {
        byte[] bArrArray;
        ByteBuffer byteBufferAsReadOnlyBuffer = ((o1.c) tVar.c()).f3496f.f3503a.f3505a.g().asReadOnlyBuffer();
        int i3 = x1.a.f4296a;
        a.b bVar = (byteBufferAsReadOnlyBuffer.isReadOnly() || !byteBufferAsReadOnlyBuffer.hasArray()) ? null : new a.b(byteBufferAsReadOnlyBuffer.array(), byteBufferAsReadOnlyBuffer.arrayOffset(), byteBufferAsReadOnlyBuffer.limit());
        if (bVar != null && bVar.f4298a == 0 && bVar.f4299b == bVar.c.length) {
            bArrArray = byteBufferAsReadOnlyBuffer.array();
        } else {
            ByteBuffer byteBufferAsReadOnlyBuffer2 = byteBufferAsReadOnlyBuffer.asReadOnlyBuffer();
            byte[] bArr = new byte[byteBufferAsReadOnlyBuffer2.limit()];
            byteBufferAsReadOnlyBuffer2.position(0);
            byteBufferAsReadOnlyBuffer2.get(bArr);
            bArrArray = bArr;
        }
        return new l1.b(bArrArray);
    }

    @Override // a1.d
    public boolean l(Object obj, File file, a1.j jVar) throws Throwable {
        try {
            x1.a.b((ByteBuffer) obj, file);
            return true;
        } catch (IOException e5) {
            if (Log.isLoggable("ByteBufferEncoder", 3)) {
                Log.d("ByteBufferEncoder", "Failed to write data", e5);
            }
            return false;
        }
    }

    public void p(View view) {
        throw null;
    }

    public m.c x(m.a aVar) {
        return (m.c) ((CardView.a) aVar).f658a;
    }
}
