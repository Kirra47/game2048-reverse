package s;

import a1.l;
import a4.d;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.AppOpsManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.appcompat.widget.h1;
import androidx.fragment.app.p;
import d1.t;
import e4.r;
import j4.g;
import j4.n;
import j4.o;
import j4.q;
import j4.s;
import j4.v;
import j4.w;
import j4.x;
import j4.y;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.logging.Logger;
import q1.f;
import w3.j;

/* JADX INFO: loaded from: classes.dex */
public class d implements l, f, r, g0.r, p1.b, x3.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f3812f = {R.attr.minWidth, R.attr.minHeight, com.magicalstory.game2048.R.attr.cardBackgroundColor, com.magicalstory.game2048.R.attr.cardCornerRadius, com.magicalstory.game2048.R.attr.cardElevation, com.magicalstory.game2048.R.attr.cardMaxElevation, com.magicalstory.game2048.R.attr.cardPreventCornerOverlap, com.magicalstory.game2048.R.attr.cardUseCompatPadding, com.magicalstory.game2048.R.attr.contentPadding, com.magicalstory.game2048.R.attr.contentPaddingBottom, com.magicalstory.game2048.R.attr.contentPaddingLeft, com.magicalstory.game2048.R.attr.contentPaddingRight, com.magicalstory.game2048.R.attr.contentPaddingTop};
    public static final d g = new d();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f3813h = {R.attr.name, R.attr.id, R.attr.tag};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f3814i = {R.attr.name, R.attr.tag};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f3815j = new d();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static boolean[] f3816k = new boolean[3];
    public static final int[] l = {R.attr.orientation, R.attr.id, R.attr.visibility, R.attr.layout_width, R.attr.layout_height, R.attr.layout_marginLeft, R.attr.layout_marginTop, R.attr.layout_marginRight, R.attr.layout_marginBottom, R.attr.maxWidth, R.attr.maxHeight, R.attr.minWidth, R.attr.minHeight, R.attr.alpha, R.attr.transformPivotX, R.attr.transformPivotY, R.attr.translationX, R.attr.translationY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.rotationX, R.attr.rotationY, R.attr.layout_marginStart, R.attr.layout_marginEnd, R.attr.translationZ, R.attr.elevation, com.magicalstory.game2048.R.attr.animate_relativeTo, com.magicalstory.game2048.R.attr.barrierAllowsGoneWidgets, com.magicalstory.game2048.R.attr.barrierDirection, com.magicalstory.game2048.R.attr.barrierMargin, com.magicalstory.game2048.R.attr.chainUseRtl, com.magicalstory.game2048.R.attr.constraint_referenced_ids, com.magicalstory.game2048.R.attr.constraint_referenced_tags, com.magicalstory.game2048.R.attr.drawPath, com.magicalstory.game2048.R.attr.flow_firstHorizontalBias, com.magicalstory.game2048.R.attr.flow_firstHorizontalStyle, com.magicalstory.game2048.R.attr.flow_firstVerticalBias, com.magicalstory.game2048.R.attr.flow_firstVerticalStyle, com.magicalstory.game2048.R.attr.flow_horizontalAlign, com.magicalstory.game2048.R.attr.flow_horizontalBias, com.magicalstory.game2048.R.attr.flow_horizontalGap, com.magicalstory.game2048.R.attr.flow_horizontalStyle, com.magicalstory.game2048.R.attr.flow_lastHorizontalBias, com.magicalstory.game2048.R.attr.flow_lastHorizontalStyle, com.magicalstory.game2048.R.attr.flow_lastVerticalBias, com.magicalstory.game2048.R.attr.flow_lastVerticalStyle, com.magicalstory.game2048.R.attr.flow_maxElementsWrap, com.magicalstory.game2048.R.attr.flow_verticalAlign, com.magicalstory.game2048.R.attr.flow_verticalBias, com.magicalstory.game2048.R.attr.flow_verticalGap, com.magicalstory.game2048.R.attr.flow_verticalStyle, com.magicalstory.game2048.R.attr.flow_wrapMode, com.magicalstory.game2048.R.attr.layout_constrainedHeight, com.magicalstory.game2048.R.attr.layout_constrainedWidth, com.magicalstory.game2048.R.attr.layout_constraintBaseline_creator, com.magicalstory.game2048.R.attr.layout_constraintBaseline_toBaselineOf, com.magicalstory.game2048.R.attr.layout_constraintBottom_creator, com.magicalstory.game2048.R.attr.layout_constraintBottom_toBottomOf, com.magicalstory.game2048.R.attr.layout_constraintBottom_toTopOf, com.magicalstory.game2048.R.attr.layout_constraintCircle, com.magicalstory.game2048.R.attr.layout_constraintCircleAngle, com.magicalstory.game2048.R.attr.layout_constraintCircleRadius, com.magicalstory.game2048.R.attr.layout_constraintDimensionRatio, com.magicalstory.game2048.R.attr.layout_constraintEnd_toEndOf, com.magicalstory.game2048.R.attr.layout_constraintEnd_toStartOf, com.magicalstory.game2048.R.attr.layout_constraintGuide_begin, com.magicalstory.game2048.R.attr.layout_constraintGuide_end, com.magicalstory.game2048.R.attr.layout_constraintGuide_percent, com.magicalstory.game2048.R.attr.layout_constraintHeight_default, com.magicalstory.game2048.R.attr.layout_constraintHeight_max, com.magicalstory.game2048.R.attr.layout_constraintHeight_min, com.magicalstory.game2048.R.attr.layout_constraintHeight_percent, com.magicalstory.game2048.R.attr.layout_constraintHorizontal_bias, com.magicalstory.game2048.R.attr.layout_constraintHorizontal_chainStyle, com.magicalstory.game2048.R.attr.layout_constraintHorizontal_weight, com.magicalstory.game2048.R.attr.layout_constraintLeft_creator, com.magicalstory.game2048.R.attr.layout_constraintLeft_toLeftOf, com.magicalstory.game2048.R.attr.layout_constraintLeft_toRightOf, com.magicalstory.game2048.R.attr.layout_constraintRight_creator, com.magicalstory.game2048.R.attr.layout_constraintRight_toLeftOf, com.magicalstory.game2048.R.attr.layout_constraintRight_toRightOf, com.magicalstory.game2048.R.attr.layout_constraintStart_toEndOf, com.magicalstory.game2048.R.attr.layout_constraintStart_toStartOf, com.magicalstory.game2048.R.attr.layout_constraintTag, com.magicalstory.game2048.R.attr.layout_constraintTop_creator, com.magicalstory.game2048.R.attr.layout_constraintTop_toBottomOf, com.magicalstory.game2048.R.attr.layout_constraintTop_toTopOf, com.magicalstory.game2048.R.attr.layout_constraintVertical_bias, com.magicalstory.game2048.R.attr.layout_constraintVertical_chainStyle, com.magicalstory.game2048.R.attr.layout_constraintVertical_weight, com.magicalstory.game2048.R.attr.layout_constraintWidth_default, com.magicalstory.game2048.R.attr.layout_constraintWidth_max, com.magicalstory.game2048.R.attr.layout_constraintWidth_min, com.magicalstory.game2048.R.attr.layout_constraintWidth_percent, com.magicalstory.game2048.R.attr.layout_editor_absoluteX, com.magicalstory.game2048.R.attr.layout_editor_absoluteY, com.magicalstory.game2048.R.attr.layout_goneMarginBottom, com.magicalstory.game2048.R.attr.layout_goneMarginEnd, com.magicalstory.game2048.R.attr.layout_goneMarginLeft, com.magicalstory.game2048.R.attr.layout_goneMarginRight, com.magicalstory.game2048.R.attr.layout_goneMarginStart, com.magicalstory.game2048.R.attr.layout_goneMarginTop, com.magicalstory.game2048.R.attr.motionProgress, com.magicalstory.game2048.R.attr.motionStagger, com.magicalstory.game2048.R.attr.pathMotionArc, com.magicalstory.game2048.R.attr.pivotAnchor, com.magicalstory.game2048.R.attr.transitionEasing, com.magicalstory.game2048.R.attr.transitionPathRotate, com.magicalstory.game2048.R.attr.visibilityMode};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f3817m = {R.attr.orientation, R.attr.padding, R.attr.paddingLeft, R.attr.paddingTop, R.attr.paddingRight, R.attr.paddingBottom, R.attr.visibility, R.attr.maxWidth, R.attr.maxHeight, R.attr.minWidth, R.attr.minHeight, R.attr.paddingStart, R.attr.paddingEnd, R.attr.elevation, com.magicalstory.game2048.R.attr.barrierAllowsGoneWidgets, com.magicalstory.game2048.R.attr.barrierDirection, com.magicalstory.game2048.R.attr.barrierMargin, com.magicalstory.game2048.R.attr.chainUseRtl, com.magicalstory.game2048.R.attr.constraintSet, com.magicalstory.game2048.R.attr.constraint_referenced_ids, com.magicalstory.game2048.R.attr.constraint_referenced_tags, com.magicalstory.game2048.R.attr.flow_firstHorizontalBias, com.magicalstory.game2048.R.attr.flow_firstHorizontalStyle, com.magicalstory.game2048.R.attr.flow_firstVerticalBias, com.magicalstory.game2048.R.attr.flow_firstVerticalStyle, com.magicalstory.game2048.R.attr.flow_horizontalAlign, com.magicalstory.game2048.R.attr.flow_horizontalBias, com.magicalstory.game2048.R.attr.flow_horizontalGap, com.magicalstory.game2048.R.attr.flow_horizontalStyle, com.magicalstory.game2048.R.attr.flow_lastHorizontalBias, com.magicalstory.game2048.R.attr.flow_lastHorizontalStyle, com.magicalstory.game2048.R.attr.flow_lastVerticalBias, com.magicalstory.game2048.R.attr.flow_lastVerticalStyle, com.magicalstory.game2048.R.attr.flow_maxElementsWrap, com.magicalstory.game2048.R.attr.flow_verticalAlign, com.magicalstory.game2048.R.attr.flow_verticalBias, com.magicalstory.game2048.R.attr.flow_verticalGap, com.magicalstory.game2048.R.attr.flow_verticalStyle, com.magicalstory.game2048.R.attr.flow_wrapMode, com.magicalstory.game2048.R.attr.layoutDescription, com.magicalstory.game2048.R.attr.layout_constrainedHeight, com.magicalstory.game2048.R.attr.layout_constrainedWidth, com.magicalstory.game2048.R.attr.layout_constraintBaseline_creator, com.magicalstory.game2048.R.attr.layout_constraintBaseline_toBaselineOf, com.magicalstory.game2048.R.attr.layout_constraintBottom_creator, com.magicalstory.game2048.R.attr.layout_constraintBottom_toBottomOf, com.magicalstory.game2048.R.attr.layout_constraintBottom_toTopOf, com.magicalstory.game2048.R.attr.layout_constraintCircle, com.magicalstory.game2048.R.attr.layout_constraintCircleAngle, com.magicalstory.game2048.R.attr.layout_constraintCircleRadius, com.magicalstory.game2048.R.attr.layout_constraintDimensionRatio, com.magicalstory.game2048.R.attr.layout_constraintEnd_toEndOf, com.magicalstory.game2048.R.attr.layout_constraintEnd_toStartOf, com.magicalstory.game2048.R.attr.layout_constraintGuide_begin, com.magicalstory.game2048.R.attr.layout_constraintGuide_end, com.magicalstory.game2048.R.attr.layout_constraintGuide_percent, com.magicalstory.game2048.R.attr.layout_constraintHeight_default, com.magicalstory.game2048.R.attr.layout_constraintHeight_max, com.magicalstory.game2048.R.attr.layout_constraintHeight_min, com.magicalstory.game2048.R.attr.layout_constraintHeight_percent, com.magicalstory.game2048.R.attr.layout_constraintHorizontal_bias, com.magicalstory.game2048.R.attr.layout_constraintHorizontal_chainStyle, com.magicalstory.game2048.R.attr.layout_constraintHorizontal_weight, com.magicalstory.game2048.R.attr.layout_constraintLeft_creator, com.magicalstory.game2048.R.attr.layout_constraintLeft_toLeftOf, com.magicalstory.game2048.R.attr.layout_constraintLeft_toRightOf, com.magicalstory.game2048.R.attr.layout_constraintRight_creator, com.magicalstory.game2048.R.attr.layout_constraintRight_toLeftOf, com.magicalstory.game2048.R.attr.layout_constraintRight_toRightOf, com.magicalstory.game2048.R.attr.layout_constraintStart_toEndOf, com.magicalstory.game2048.R.attr.layout_constraintStart_toStartOf, com.magicalstory.game2048.R.attr.layout_constraintTag, com.magicalstory.game2048.R.attr.layout_constraintTop_creator, com.magicalstory.game2048.R.attr.layout_constraintTop_toBottomOf, com.magicalstory.game2048.R.attr.layout_constraintTop_toTopOf, com.magicalstory.game2048.R.attr.layout_constraintVertical_bias, com.magicalstory.game2048.R.attr.layout_constraintVertical_chainStyle, com.magicalstory.game2048.R.attr.layout_constraintVertical_weight, com.magicalstory.game2048.R.attr.layout_constraintWidth_default, com.magicalstory.game2048.R.attr.layout_constraintWidth_max, com.magicalstory.game2048.R.attr.layout_constraintWidth_min, com.magicalstory.game2048.R.attr.layout_constraintWidth_percent, com.magicalstory.game2048.R.attr.layout_editor_absoluteX, com.magicalstory.game2048.R.attr.layout_editor_absoluteY, com.magicalstory.game2048.R.attr.layout_goneMarginBottom, com.magicalstory.game2048.R.attr.layout_goneMarginEnd, com.magicalstory.game2048.R.attr.layout_goneMarginLeft, com.magicalstory.game2048.R.attr.layout_goneMarginRight, com.magicalstory.game2048.R.attr.layout_goneMarginStart, com.magicalstory.game2048.R.attr.layout_goneMarginTop, com.magicalstory.game2048.R.attr.layout_optimizationLevel};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f3818n = {R.attr.orientation, R.attr.id, R.attr.visibility, R.attr.layout_width, R.attr.layout_height, R.attr.layout_marginLeft, R.attr.layout_marginTop, R.attr.layout_marginRight, R.attr.layout_marginBottom, R.attr.maxWidth, R.attr.maxHeight, R.attr.minWidth, R.attr.minHeight, R.attr.pivotX, R.attr.pivotY, R.attr.alpha, R.attr.transformPivotX, R.attr.transformPivotY, R.attr.translationX, R.attr.translationY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.rotationX, R.attr.rotationY, R.attr.layout_marginStart, R.attr.layout_marginEnd, R.attr.translationZ, R.attr.elevation, com.magicalstory.game2048.R.attr.animate_relativeTo, com.magicalstory.game2048.R.attr.barrierAllowsGoneWidgets, com.magicalstory.game2048.R.attr.barrierDirection, com.magicalstory.game2048.R.attr.barrierMargin, com.magicalstory.game2048.R.attr.chainUseRtl, com.magicalstory.game2048.R.attr.constraint_referenced_ids, com.magicalstory.game2048.R.attr.constraint_referenced_tags, com.magicalstory.game2048.R.attr.deriveConstraintsFrom, com.magicalstory.game2048.R.attr.drawPath, com.magicalstory.game2048.R.attr.flow_firstHorizontalBias, com.magicalstory.game2048.R.attr.flow_firstHorizontalStyle, com.magicalstory.game2048.R.attr.flow_firstVerticalBias, com.magicalstory.game2048.R.attr.flow_firstVerticalStyle, com.magicalstory.game2048.R.attr.flow_horizontalAlign, com.magicalstory.game2048.R.attr.flow_horizontalBias, com.magicalstory.game2048.R.attr.flow_horizontalGap, com.magicalstory.game2048.R.attr.flow_horizontalStyle, com.magicalstory.game2048.R.attr.flow_lastHorizontalBias, com.magicalstory.game2048.R.attr.flow_lastHorizontalStyle, com.magicalstory.game2048.R.attr.flow_lastVerticalBias, com.magicalstory.game2048.R.attr.flow_lastVerticalStyle, com.magicalstory.game2048.R.attr.flow_maxElementsWrap, com.magicalstory.game2048.R.attr.flow_verticalAlign, com.magicalstory.game2048.R.attr.flow_verticalBias, com.magicalstory.game2048.R.attr.flow_verticalGap, com.magicalstory.game2048.R.attr.flow_verticalStyle, com.magicalstory.game2048.R.attr.flow_wrapMode, com.magicalstory.game2048.R.attr.layout_constrainedHeight, com.magicalstory.game2048.R.attr.layout_constrainedWidth, com.magicalstory.game2048.R.attr.layout_constraintBaseline_creator, com.magicalstory.game2048.R.attr.layout_constraintBaseline_toBaselineOf, com.magicalstory.game2048.R.attr.layout_constraintBottom_creator, com.magicalstory.game2048.R.attr.layout_constraintBottom_toBottomOf, com.magicalstory.game2048.R.attr.layout_constraintBottom_toTopOf, com.magicalstory.game2048.R.attr.layout_constraintCircle, com.magicalstory.game2048.R.attr.layout_constraintCircleAngle, com.magicalstory.game2048.R.attr.layout_constraintCircleRadius, com.magicalstory.game2048.R.attr.layout_constraintDimensionRatio, com.magicalstory.game2048.R.attr.layout_constraintEnd_toEndOf, com.magicalstory.game2048.R.attr.layout_constraintEnd_toStartOf, com.magicalstory.game2048.R.attr.layout_constraintGuide_begin, com.magicalstory.game2048.R.attr.layout_constraintGuide_end, com.magicalstory.game2048.R.attr.layout_constraintGuide_percent, com.magicalstory.game2048.R.attr.layout_constraintHeight_default, com.magicalstory.game2048.R.attr.layout_constraintHeight_max, com.magicalstory.game2048.R.attr.layout_constraintHeight_min, com.magicalstory.game2048.R.attr.layout_constraintHeight_percent, com.magicalstory.game2048.R.attr.layout_constraintHorizontal_bias, com.magicalstory.game2048.R.attr.layout_constraintHorizontal_chainStyle, com.magicalstory.game2048.R.attr.layout_constraintHorizontal_weight, com.magicalstory.game2048.R.attr.layout_constraintLeft_creator, com.magicalstory.game2048.R.attr.layout_constraintLeft_toLeftOf, com.magicalstory.game2048.R.attr.layout_constraintLeft_toRightOf, com.magicalstory.game2048.R.attr.layout_constraintRight_creator, com.magicalstory.game2048.R.attr.layout_constraintRight_toLeftOf, com.magicalstory.game2048.R.attr.layout_constraintRight_toRightOf, com.magicalstory.game2048.R.attr.layout_constraintStart_toEndOf, com.magicalstory.game2048.R.attr.layout_constraintStart_toStartOf, com.magicalstory.game2048.R.attr.layout_constraintTag, com.magicalstory.game2048.R.attr.layout_constraintTop_creator, com.magicalstory.game2048.R.attr.layout_constraintTop_toBottomOf, com.magicalstory.game2048.R.attr.layout_constraintTop_toTopOf, com.magicalstory.game2048.R.attr.layout_constraintVertical_bias, com.magicalstory.game2048.R.attr.layout_constraintVertical_chainStyle, com.magicalstory.game2048.R.attr.layout_constraintVertical_weight, com.magicalstory.game2048.R.attr.layout_constraintWidth_default, com.magicalstory.game2048.R.attr.layout_constraintWidth_max, com.magicalstory.game2048.R.attr.layout_constraintWidth_min, com.magicalstory.game2048.R.attr.layout_constraintWidth_percent, com.magicalstory.game2048.R.attr.layout_editor_absoluteX, com.magicalstory.game2048.R.attr.layout_editor_absoluteY, com.magicalstory.game2048.R.attr.layout_goneMarginBottom, com.magicalstory.game2048.R.attr.layout_goneMarginEnd, com.magicalstory.game2048.R.attr.layout_goneMarginLeft, com.magicalstory.game2048.R.attr.layout_goneMarginRight, com.magicalstory.game2048.R.attr.layout_goneMarginStart, com.magicalstory.game2048.R.attr.layout_goneMarginTop, com.magicalstory.game2048.R.attr.motionProgress, com.magicalstory.game2048.R.attr.motionStagger, com.magicalstory.game2048.R.attr.pathMotionArc, com.magicalstory.game2048.R.attr.pivotAnchor, com.magicalstory.game2048.R.attr.transitionEasing, com.magicalstory.game2048.R.attr.transitionPathRotate};
    public static final int[] o = {com.magicalstory.game2048.R.attr.attributeName, com.magicalstory.game2048.R.attr.customBoolean, com.magicalstory.game2048.R.attr.customColorDrawableValue, com.magicalstory.game2048.R.attr.customColorValue, com.magicalstory.game2048.R.attr.customDimension, com.magicalstory.game2048.R.attr.customFloatValue, com.magicalstory.game2048.R.attr.customIntegerValue, com.magicalstory.game2048.R.attr.customPixelDimension, com.magicalstory.game2048.R.attr.customStringValue};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f3819p = {R.attr.orientation, R.attr.layout_width, R.attr.layout_height, R.attr.layout_marginLeft, R.attr.layout_marginTop, R.attr.layout_marginRight, R.attr.layout_marginBottom, R.attr.layout_marginStart, R.attr.layout_marginEnd, com.magicalstory.game2048.R.attr.barrierAllowsGoneWidgets, com.magicalstory.game2048.R.attr.barrierDirection, com.magicalstory.game2048.R.attr.barrierMargin, com.magicalstory.game2048.R.attr.chainUseRtl, com.magicalstory.game2048.R.attr.constraint_referenced_ids, com.magicalstory.game2048.R.attr.constraint_referenced_tags, com.magicalstory.game2048.R.attr.layout_constrainedHeight, com.magicalstory.game2048.R.attr.layout_constrainedWidth, com.magicalstory.game2048.R.attr.layout_constraintBaseline_creator, com.magicalstory.game2048.R.attr.layout_constraintBaseline_toBaselineOf, com.magicalstory.game2048.R.attr.layout_constraintBottom_creator, com.magicalstory.game2048.R.attr.layout_constraintBottom_toBottomOf, com.magicalstory.game2048.R.attr.layout_constraintBottom_toTopOf, com.magicalstory.game2048.R.attr.layout_constraintCircle, com.magicalstory.game2048.R.attr.layout_constraintCircleAngle, com.magicalstory.game2048.R.attr.layout_constraintCircleRadius, com.magicalstory.game2048.R.attr.layout_constraintDimensionRatio, com.magicalstory.game2048.R.attr.layout_constraintEnd_toEndOf, com.magicalstory.game2048.R.attr.layout_constraintEnd_toStartOf, com.magicalstory.game2048.R.attr.layout_constraintGuide_begin, com.magicalstory.game2048.R.attr.layout_constraintGuide_end, com.magicalstory.game2048.R.attr.layout_constraintGuide_percent, com.magicalstory.game2048.R.attr.layout_constraintHeight_default, com.magicalstory.game2048.R.attr.layout_constraintHeight_max, com.magicalstory.game2048.R.attr.layout_constraintHeight_min, com.magicalstory.game2048.R.attr.layout_constraintHeight_percent, com.magicalstory.game2048.R.attr.layout_constraintHorizontal_bias, com.magicalstory.game2048.R.attr.layout_constraintHorizontal_chainStyle, com.magicalstory.game2048.R.attr.layout_constraintHorizontal_weight, com.magicalstory.game2048.R.attr.layout_constraintLeft_creator, com.magicalstory.game2048.R.attr.layout_constraintLeft_toLeftOf, com.magicalstory.game2048.R.attr.layout_constraintLeft_toRightOf, com.magicalstory.game2048.R.attr.layout_constraintRight_creator, com.magicalstory.game2048.R.attr.layout_constraintRight_toLeftOf, com.magicalstory.game2048.R.attr.layout_constraintRight_toRightOf, com.magicalstory.game2048.R.attr.layout_constraintStart_toEndOf, com.magicalstory.game2048.R.attr.layout_constraintStart_toStartOf, com.magicalstory.game2048.R.attr.layout_constraintTop_creator, com.magicalstory.game2048.R.attr.layout_constraintTop_toBottomOf, com.magicalstory.game2048.R.attr.layout_constraintTop_toTopOf, com.magicalstory.game2048.R.attr.layout_constraintVertical_bias, com.magicalstory.game2048.R.attr.layout_constraintVertical_chainStyle, com.magicalstory.game2048.R.attr.layout_constraintVertical_weight, com.magicalstory.game2048.R.attr.layout_constraintWidth_default, com.magicalstory.game2048.R.attr.layout_constraintWidth_max, com.magicalstory.game2048.R.attr.layout_constraintWidth_min, com.magicalstory.game2048.R.attr.layout_constraintWidth_percent, com.magicalstory.game2048.R.attr.layout_editor_absoluteX, com.magicalstory.game2048.R.attr.layout_editor_absoluteY, com.magicalstory.game2048.R.attr.layout_goneMarginBottom, com.magicalstory.game2048.R.attr.layout_goneMarginEnd, com.magicalstory.game2048.R.attr.layout_goneMarginLeft, com.magicalstory.game2048.R.attr.layout_goneMarginRight, com.magicalstory.game2048.R.attr.layout_goneMarginStart, com.magicalstory.game2048.R.attr.layout_goneMarginTop, com.magicalstory.game2048.R.attr.maxHeight, com.magicalstory.game2048.R.attr.maxWidth, com.magicalstory.game2048.R.attr.minHeight, com.magicalstory.game2048.R.attr.minWidth};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f3820q = {com.magicalstory.game2048.R.attr.animate_relativeTo, com.magicalstory.game2048.R.attr.drawPath, com.magicalstory.game2048.R.attr.motionPathRotate, com.magicalstory.game2048.R.attr.motionStagger, com.magicalstory.game2048.R.attr.pathMotionArc, com.magicalstory.game2048.R.attr.transitionEasing};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f3821r = {R.attr.visibility, R.attr.alpha, com.magicalstory.game2048.R.attr.layout_constraintTag, com.magicalstory.game2048.R.attr.motionProgress, com.magicalstory.game2048.R.attr.visibilityMode};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int[] f3822s = {R.attr.id, com.magicalstory.game2048.R.attr.constraints};
    public static final int[] t = {R.attr.transformPivotX, R.attr.transformPivotY, R.attr.translationX, R.attr.translationY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.rotationX, R.attr.rotationY, R.attr.translationZ, R.attr.elevation};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f3823u = {com.magicalstory.game2048.R.attr.constraints, com.magicalstory.game2048.R.attr.region_heightLessThan, com.magicalstory.game2048.R.attr.region_heightMoreThan, com.magicalstory.game2048.R.attr.region_widthLessThan, com.magicalstory.game2048.R.attr.region_widthMoreThan};
    public static final int[] v = {com.magicalstory.game2048.R.attr.keylines, com.magicalstory.game2048.R.attr.statusBarBackground};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int[] f3824w = {R.attr.layout_gravity, com.magicalstory.game2048.R.attr.layout_anchor, com.magicalstory.game2048.R.attr.layout_anchorGravity, com.magicalstory.game2048.R.attr.layout_behavior, com.magicalstory.game2048.R.attr.layout_dodgeInsetEdges, com.magicalstory.game2048.R.attr.layout_insetEdge, com.magicalstory.game2048.R.attr.layout_keyline};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f3825x = {R.attr.color, R.attr.alpha, com.magicalstory.game2048.R.attr.alpha};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f3826y = {com.magicalstory.game2048.R.attr.fontProviderAuthority, com.magicalstory.game2048.R.attr.fontProviderCerts, com.magicalstory.game2048.R.attr.fontProviderFetchStrategy, com.magicalstory.game2048.R.attr.fontProviderFetchTimeout, com.magicalstory.game2048.R.attr.fontProviderPackage, com.magicalstory.game2048.R.attr.fontProviderQuery, com.magicalstory.game2048.R.attr.fontProviderSystemFontFamily};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f3827z = {R.attr.font, R.attr.fontWeight, R.attr.fontStyle, R.attr.ttcIndex, R.attr.fontVariationSettings, com.magicalstory.game2048.R.attr.font, com.magicalstory.game2048.R.attr.fontStyle, com.magicalstory.game2048.R.attr.fontVariationSettings, com.magicalstory.game2048.R.attr.fontWeight, com.magicalstory.game2048.R.attr.ttcIndex};
    public static final int[] A = {R.attr.startColor, R.attr.endColor, R.attr.type, R.attr.centerX, R.attr.centerY, R.attr.gradientRadius, R.attr.tileMode, R.attr.centerColor, R.attr.startX, R.attr.startY, R.attr.endX, R.attr.endY};
    public static final int[] B = {R.attr.color, R.attr.offset};
    public static final int[] C = {com.magicalstory.game2048.R.attr.layout_scrollFlags, com.magicalstory.game2048.R.attr.layout_scrollInterpolator};
    public static final int[] D = {R.attr.elevation, com.magicalstory.game2048.R.attr.backgroundTint, com.magicalstory.game2048.R.attr.behavior_draggable, com.magicalstory.game2048.R.attr.behavior_expandedOffset, com.magicalstory.game2048.R.attr.behavior_fitToContents, com.magicalstory.game2048.R.attr.behavior_halfExpandedRatio, com.magicalstory.game2048.R.attr.behavior_hideable, com.magicalstory.game2048.R.attr.behavior_peekHeight, com.magicalstory.game2048.R.attr.behavior_saveFlags, com.magicalstory.game2048.R.attr.behavior_skipCollapsed, com.magicalstory.game2048.R.attr.gestureInsetBottomIgnored, com.magicalstory.game2048.R.attr.shapeAppearance, com.magicalstory.game2048.R.attr.shapeAppearanceOverlay};
    public static final int[] E = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.ellipsize, R.attr.maxWidth, R.attr.text, R.attr.checkable, com.magicalstory.game2048.R.attr.checkedIcon, com.magicalstory.game2048.R.attr.checkedIconEnabled, com.magicalstory.game2048.R.attr.checkedIconTint, com.magicalstory.game2048.R.attr.checkedIconVisible, com.magicalstory.game2048.R.attr.chipBackgroundColor, com.magicalstory.game2048.R.attr.chipCornerRadius, com.magicalstory.game2048.R.attr.chipEndPadding, com.magicalstory.game2048.R.attr.chipIcon, com.magicalstory.game2048.R.attr.chipIconEnabled, com.magicalstory.game2048.R.attr.chipIconSize, com.magicalstory.game2048.R.attr.chipIconTint, com.magicalstory.game2048.R.attr.chipIconVisible, com.magicalstory.game2048.R.attr.chipMinHeight, com.magicalstory.game2048.R.attr.chipMinTouchTargetSize, com.magicalstory.game2048.R.attr.chipStartPadding, com.magicalstory.game2048.R.attr.chipStrokeColor, com.magicalstory.game2048.R.attr.chipStrokeWidth, com.magicalstory.game2048.R.attr.chipSurfaceColor, com.magicalstory.game2048.R.attr.closeIcon, com.magicalstory.game2048.R.attr.closeIconEnabled, com.magicalstory.game2048.R.attr.closeIconEndPadding, com.magicalstory.game2048.R.attr.closeIconSize, com.magicalstory.game2048.R.attr.closeIconStartPadding, com.magicalstory.game2048.R.attr.closeIconTint, com.magicalstory.game2048.R.attr.closeIconVisible, com.magicalstory.game2048.R.attr.ensureMinTouchTargetSize, com.magicalstory.game2048.R.attr.hideMotionSpec, com.magicalstory.game2048.R.attr.iconEndPadding, com.magicalstory.game2048.R.attr.iconStartPadding, com.magicalstory.game2048.R.attr.rippleColor, com.magicalstory.game2048.R.attr.shapeAppearance, com.magicalstory.game2048.R.attr.shapeAppearanceOverlay, com.magicalstory.game2048.R.attr.showMotionSpec, com.magicalstory.game2048.R.attr.textEndPadding, com.magicalstory.game2048.R.attr.textStartPadding};
    public static final int[] F = {com.magicalstory.game2048.R.attr.checkedChip, com.magicalstory.game2048.R.attr.chipSpacing, com.magicalstory.game2048.R.attr.chipSpacingHorizontal, com.magicalstory.game2048.R.attr.chipSpacingVertical, com.magicalstory.game2048.R.attr.selectionRequired, com.magicalstory.game2048.R.attr.singleLine, com.magicalstory.game2048.R.attr.singleSelection};
    public static final int[] G = {com.magicalstory.game2048.R.attr.clockFaceBackgroundColor, com.magicalstory.game2048.R.attr.clockNumberTextColor};
    public static final int[] H = {com.magicalstory.game2048.R.attr.clockHandColor, com.magicalstory.game2048.R.attr.materialCircleRadius, com.magicalstory.game2048.R.attr.selectorSize};
    public static final int[] I = {com.magicalstory.game2048.R.attr.behavior_autoHide, com.magicalstory.game2048.R.attr.behavior_autoShrink};
    public static final int[] J = {com.magicalstory.game2048.R.attr.behavior_autoHide};
    public static final int[] K = {com.magicalstory.game2048.R.attr.itemSpacing, com.magicalstory.game2048.R.attr.lineSpacing};
    public static final int[] L = {R.attr.foreground, R.attr.foregroundGravity, com.magicalstory.game2048.R.attr.foregroundInsidePadding};
    public static final int[] M = {R.attr.inputType};
    public static final int[] N = {R.attr.background, R.attr.insetLeft, R.attr.insetRight, R.attr.insetTop, R.attr.insetBottom, R.attr.checkable, com.magicalstory.game2048.R.attr.backgroundTint, com.magicalstory.game2048.R.attr.backgroundTintMode, com.magicalstory.game2048.R.attr.cornerRadius, com.magicalstory.game2048.R.attr.elevation, com.magicalstory.game2048.R.attr.icon, com.magicalstory.game2048.R.attr.iconGravity, com.magicalstory.game2048.R.attr.iconPadding, com.magicalstory.game2048.R.attr.iconSize, com.magicalstory.game2048.R.attr.iconTint, com.magicalstory.game2048.R.attr.iconTintMode, com.magicalstory.game2048.R.attr.rippleColor, com.magicalstory.game2048.R.attr.shapeAppearance, com.magicalstory.game2048.R.attr.shapeAppearanceOverlay, com.magicalstory.game2048.R.attr.strokeColor, com.magicalstory.game2048.R.attr.strokeWidth};
    public static final int[] O = {com.magicalstory.game2048.R.attr.checkedButton, com.magicalstory.game2048.R.attr.selectionRequired, com.magicalstory.game2048.R.attr.singleSelection};
    public static final int[] P = {R.attr.windowFullscreen, com.magicalstory.game2048.R.attr.dayInvalidStyle, com.magicalstory.game2048.R.attr.daySelectedStyle, com.magicalstory.game2048.R.attr.dayStyle, com.magicalstory.game2048.R.attr.dayTodayStyle, com.magicalstory.game2048.R.attr.nestedScrollable, com.magicalstory.game2048.R.attr.rangeFillColor, com.magicalstory.game2048.R.attr.yearSelectedStyle, com.magicalstory.game2048.R.attr.yearStyle, com.magicalstory.game2048.R.attr.yearTodayStyle};
    public static final int[] Q = {R.attr.insetLeft, R.attr.insetRight, R.attr.insetTop, R.attr.insetBottom, com.magicalstory.game2048.R.attr.itemFillColor, com.magicalstory.game2048.R.attr.itemShapeAppearance, com.magicalstory.game2048.R.attr.itemShapeAppearanceOverlay, com.magicalstory.game2048.R.attr.itemStrokeColor, com.magicalstory.game2048.R.attr.itemStrokeWidth, com.magicalstory.game2048.R.attr.itemTextColor};
    public static final int[] R = {com.magicalstory.game2048.R.attr.buttonTint, com.magicalstory.game2048.R.attr.useMaterialThemeColors};
    public static final int[] S = {com.magicalstory.game2048.R.attr.buttonTint, com.magicalstory.game2048.R.attr.useMaterialThemeColors};
    public static final int[] T = {com.magicalstory.game2048.R.attr.shapeAppearance, com.magicalstory.game2048.R.attr.shapeAppearanceOverlay};
    public static final int[] U = {R.attr.letterSpacing, R.attr.lineHeight, com.magicalstory.game2048.R.attr.lineHeight};
    public static final int[] V = {R.attr.textAppearance, R.attr.lineHeight, com.magicalstory.game2048.R.attr.lineHeight};
    public static final int[] W = {com.magicalstory.game2048.R.attr.navigationIconTint};
    public static final int[] X = {com.magicalstory.game2048.R.attr.materialCircleRadius};
    public static final int[] Y = {com.magicalstory.game2048.R.attr.behavior_overlapTop};
    public static final int[] Z = {com.magicalstory.game2048.R.attr.cornerFamily, com.magicalstory.game2048.R.attr.cornerFamilyBottomLeft, com.magicalstory.game2048.R.attr.cornerFamilyBottomRight, com.magicalstory.game2048.R.attr.cornerFamilyTopLeft, com.magicalstory.game2048.R.attr.cornerFamilyTopRight, com.magicalstory.game2048.R.attr.cornerSize, com.magicalstory.game2048.R.attr.cornerSizeBottomLeft, com.magicalstory.game2048.R.attr.cornerSizeBottomRight, com.magicalstory.game2048.R.attr.cornerSizeTopLeft, com.magicalstory.game2048.R.attr.cornerSizeTopRight};

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final int[] f3807a0 = {R.attr.maxWidth, com.magicalstory.game2048.R.attr.actionTextColorAlpha, com.magicalstory.game2048.R.attr.animationMode, com.magicalstory.game2048.R.attr.backgroundOverlayColorAlpha, com.magicalstory.game2048.R.attr.backgroundTint, com.magicalstory.game2048.R.attr.backgroundTintMode, com.magicalstory.game2048.R.attr.elevation, com.magicalstory.game2048.R.attr.maxActionInlineWidth};

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final int[] f3808b0 = {R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor, R.attr.textColorHint, R.attr.textColorLink, R.attr.shadowColor, R.attr.shadowDx, R.attr.shadowDy, R.attr.shadowRadius, R.attr.fontFamily, R.attr.textFontWeight, com.magicalstory.game2048.R.attr.fontFamily, com.magicalstory.game2048.R.attr.fontVariationSettings, com.magicalstory.game2048.R.attr.textAllCaps, com.magicalstory.game2048.R.attr.textLocale};

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final int[] f3809c0 = {com.magicalstory.game2048.R.attr.textInputLayoutFocusedRectEnabled};

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final int[] f3810d0 = {R.attr.enabled, R.attr.textColorHint, R.attr.hint, com.magicalstory.game2048.R.attr.boxBackgroundColor, com.magicalstory.game2048.R.attr.boxBackgroundMode, com.magicalstory.game2048.R.attr.boxCollapsedPaddingTop, com.magicalstory.game2048.R.attr.boxCornerRadiusBottomEnd, com.magicalstory.game2048.R.attr.boxCornerRadiusBottomStart, com.magicalstory.game2048.R.attr.boxCornerRadiusTopEnd, com.magicalstory.game2048.R.attr.boxCornerRadiusTopStart, com.magicalstory.game2048.R.attr.boxStrokeColor, com.magicalstory.game2048.R.attr.boxStrokeErrorColor, com.magicalstory.game2048.R.attr.boxStrokeWidth, com.magicalstory.game2048.R.attr.boxStrokeWidthFocused, com.magicalstory.game2048.R.attr.counterEnabled, com.magicalstory.game2048.R.attr.counterMaxLength, com.magicalstory.game2048.R.attr.counterOverflowTextAppearance, com.magicalstory.game2048.R.attr.counterOverflowTextColor, com.magicalstory.game2048.R.attr.counterTextAppearance, com.magicalstory.game2048.R.attr.counterTextColor, com.magicalstory.game2048.R.attr.endIconCheckable, com.magicalstory.game2048.R.attr.endIconContentDescription, com.magicalstory.game2048.R.attr.endIconDrawable, com.magicalstory.game2048.R.attr.endIconMode, com.magicalstory.game2048.R.attr.endIconTint, com.magicalstory.game2048.R.attr.endIconTintMode, com.magicalstory.game2048.R.attr.errorContentDescription, com.magicalstory.game2048.R.attr.errorEnabled, com.magicalstory.game2048.R.attr.errorIconDrawable, com.magicalstory.game2048.R.attr.errorIconTint, com.magicalstory.game2048.R.attr.errorIconTintMode, com.magicalstory.game2048.R.attr.errorTextAppearance, com.magicalstory.game2048.R.attr.errorTextColor, com.magicalstory.game2048.R.attr.expandedHintEnabled, com.magicalstory.game2048.R.attr.helperText, com.magicalstory.game2048.R.attr.helperTextEnabled, com.magicalstory.game2048.R.attr.helperTextTextAppearance, com.magicalstory.game2048.R.attr.helperTextTextColor, com.magicalstory.game2048.R.attr.hintAnimationEnabled, com.magicalstory.game2048.R.attr.hintEnabled, com.magicalstory.game2048.R.attr.hintTextAppearance, com.magicalstory.game2048.R.attr.hintTextColor, com.magicalstory.game2048.R.attr.passwordToggleContentDescription, com.magicalstory.game2048.R.attr.passwordToggleDrawable, com.magicalstory.game2048.R.attr.passwordToggleEnabled, com.magicalstory.game2048.R.attr.passwordToggleTint, com.magicalstory.game2048.R.attr.passwordToggleTintMode, com.magicalstory.game2048.R.attr.placeholderText, com.magicalstory.game2048.R.attr.placeholderTextAppearance, com.magicalstory.game2048.R.attr.placeholderTextColor, com.magicalstory.game2048.R.attr.prefixText, com.magicalstory.game2048.R.attr.prefixTextAppearance, com.magicalstory.game2048.R.attr.prefixTextColor, com.magicalstory.game2048.R.attr.shapeAppearance, com.magicalstory.game2048.R.attr.shapeAppearanceOverlay, com.magicalstory.game2048.R.attr.startIconCheckable, com.magicalstory.game2048.R.attr.startIconContentDescription, com.magicalstory.game2048.R.attr.startIconDrawable, com.magicalstory.game2048.R.attr.startIconTint, com.magicalstory.game2048.R.attr.startIconTintMode, com.magicalstory.game2048.R.attr.suffixText, com.magicalstory.game2048.R.attr.suffixTextAppearance, com.magicalstory.game2048.R.attr.suffixTextColor};

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final int[] f3811e0 = {R.attr.textAppearance, com.magicalstory.game2048.R.attr.enforceMaterialTheme, com.magicalstory.game2048.R.attr.enforceTextAppearance};

    public /* synthetic */ d() {
    }

    public /* synthetic */ d(int i3, float f5, float f6) {
    }

    public static void A(Object obj, String str) {
        if (obj != null) {
            return;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(E(str));
        Z(illegalArgumentException, d.class.getName());
        throw illegalArgumentException;
    }

    public static int B(Context context, String str) {
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) != -1) {
            int i3 = Build.VERSION.SDK_INT;
            String strPermissionToOp = i3 >= 23 ? AppOpsManager.permissionToOp(str) : null;
            if (strPermissionToOp == null) {
                return 0;
            }
            if (packageName == null) {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                if (packagesForUid != null && packagesForUid.length > 0) {
                    packageName = packagesForUid[0];
                }
            }
            return (i3 >= 23 ? ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(strPermissionToOp, packageName) : 1) != 0 ? -2 : 0;
        }
        return -1;
    }

    public static int C(int i3, int i5, int i6) {
        return i3 < i5 ? i5 : i3 > i6 ? i6 : i3;
    }

    public static int D(int i3, int i5) {
        if (i3 < i5) {
            return -1;
        }
        return i3 == i5 ? 0 : 1;
    }

    public static String E(String str) {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[4];
        return "Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str;
    }

    public static int F(Context context, float f5) {
        return (int) ((f5 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static float G(float f5, float f6, float f7, float f8) {
        return (float) Math.hypot(f7 - f5, f8 - f6);
    }

    public static final boolean H(int i3, int i5) {
        return (i3 & i5) == i5;
    }

    public static View I(View view, int i3) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View viewFindViewById = viewGroup.getChildAt(i5).findViewById(i3);
            if (viewFindViewById != null) {
                return viewFindViewById;
            }
        }
        return null;
    }

    public static final String J(long j3) {
        StringBuilder sb;
        long j5;
        long j6;
        long j7;
        if (j3 > -999500000) {
            if (j3 > -999500) {
                if (j3 <= 0) {
                    sb = new StringBuilder();
                    j7 = j3 - ((long) 500);
                } else if (j3 < 999500) {
                    sb = new StringBuilder();
                    j7 = j3 + ((long) 500);
                } else if (j3 < 999500000) {
                    sb = new StringBuilder();
                    j6 = j3 + ((long) 500000);
                } else {
                    sb = new StringBuilder();
                    j5 = j3 + ((long) 500000000);
                }
                sb.append(j7 / ((long) 1000));
                sb.append(" µs");
                String str = String.format("%6s", Arrays.copyOf(new Object[]{sb.toString()}, 1));
                y(str, "java.lang.String.format(format, *args)");
                return str;
            }
            sb = new StringBuilder();
            j6 = j3 - ((long) 500000);
            sb.append(j6 / ((long) 1000000));
            sb.append(" ms");
            String str2 = String.format("%6s", Arrays.copyOf(new Object[]{sb.toString()}, 1));
            y(str2, "java.lang.String.format(format, *args)");
            return str2;
        }
        sb = new StringBuilder();
        j5 = j3 - ((long) 500000000);
        sb.append(j5 / ((long) 1000000000));
        sb.append(" s ");
        String str22 = String.format("%6s", Arrays.copyOf(new Object[]{sb.toString()}, 1));
        y(str22, "java.lang.String.format(format, *args)");
        return str22;
    }

    public static final ViewGroup K(p pVar) {
        A(pVar, "$this$contentView");
        Window window = pVar.getWindow();
        ViewGroup viewGroup = (ViewGroup) (window != null ? window.getDecorView() : null);
        if (viewGroup != null) {
            return (ViewGroup) viewGroup.findViewById(R.id.content);
        }
        return null;
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0054: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:24:0x0054 */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String L(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        BufferedReader bufferedReader3 = null;
        try {
            try {
                Process processExec = Runtime.getRuntime().exec("getprop " + str);
                v(processExec, "p");
                bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()), 1024);
                try {
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    try {
                        bufferedReader.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                    return line;
                } catch (IOException e6) {
                    e = e6;
                    e.printStackTrace();
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e7) {
                            e7.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                bufferedReader3 = bufferedReader2;
                if (bufferedReader3 != null) {
                    try {
                        bufferedReader3.close();
                    } catch (IOException e8) {
                        e8.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e9) {
            e = e9;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedReader3 != null) {
            }
            throw th;
        }
    }

    public static final View M(p pVar) {
        A(pVar, "$this$rootView");
        ViewGroup viewGroupK = K(pVar);
        if (viewGroupK != null) {
            return viewGroupK.getChildAt(0);
        }
        return null;
    }

    public static final boolean N(AssertionError assertionError) {
        Logger logger = o.f3264a;
        if (assertionError.getCause() == null) {
            return false;
        }
        String message = assertionError.getMessage();
        return message != null ? j.x0(message, "getsockname failed", false, 2) : false;
    }

    public static boolean O(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    public static boolean P(int i3, int i5) {
        return i3 != Integer.MIN_VALUE && i5 != Integer.MIN_VALUE && i3 <= 512 && i5 <= 384;
    }

    public static final m3.b Q(r3.a aVar) {
        return new m3.d(aVar, null, 2);
    }

    public static float R(float f5, float f6, float f7) {
        return (f7 * f6) + ((1.0f - f7) * f5);
    }

    public static final List S(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        y(listSingletonList, "java.util.Collections.singletonList(element)");
        return listSingletonList;
    }

    public static final List T(Object... objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final int U(int i3, int i5) {
        int i6 = i3 % i5;
        return i6 >= 0 ? i6 : i6 + i5;
    }

    public static InputConnection V(InputConnection inputConnection, EditorInfo editorInfo, View view) {
        if (inputConnection != null && editorInfo.hintText == null) {
            ViewParent parent = view.getParent();
            while (true) {
                if (!(parent instanceof View)) {
                    break;
                }
                if (parent instanceof h1) {
                    editorInfo.hintText = ((h1) parent).a();
                    break;
                }
                parent = parent.getParent();
            }
        }
        return inputConnection;
    }

    public static final List W(List list) {
        int size = list.size();
        return size != 0 ? size != 1 ? list : S(list.get(0)) : n3.j.f3469f;
    }

    public static final boolean X(String str) {
        z(str, "method");
        return (q(str, "GET") || q(str, "HEAD")) ? false : true;
    }

    public static void Y(AnimatorSet animatorSet, List list) {
        int size = list.size();
        long jMax = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Animator animator = (Animator) list.get(i3);
            jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        valueAnimatorOfInt.setDuration(jMax);
        list.add(0, valueAnimatorOfInt);
        animatorSet.playTogether(list);
    }

    public static Throwable Z(Throwable th, String str) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        int i3 = -1;
        for (int i5 = 0; i5 < length; i5++) {
            if (str.equals(stackTrace[i5].getClassName())) {
                i3 = i5;
            }
        }
        th.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i3 + 1, length));
        return th;
    }

    public static final int a0(v vVar, int i3) {
        int i5;
        int[] iArr = vVar.l;
        int i6 = i3 + 1;
        int length = vVar.f3280k.length;
        z(iArr, "$this$binarySearch");
        int i7 = length - 1;
        int i8 = 0;
        while (true) {
            if (i8 <= i7) {
                i5 = (i8 + i7) >>> 1;
                int i9 = iArr[i5];
                if (i9 >= i6) {
                    if (i9 <= i6) {
                        break;
                    }
                    i7 = i5 - 1;
                } else {
                    i8 = i5 + 1;
                }
            } else {
                i5 = (-i8) - 1;
                break;
            }
        }
        return i5 >= 0 ? i5 : ~i5;
    }

    public static final void b0(p pVar, boolean z4, boolean z5) {
        View decorView;
        int i3 = Build.VERSION.SDK_INT;
        Window window = pVar.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        if (i3 >= 26) {
            i = z4 ? 9984 : 1792;
            if (z5) {
                i |= 16;
            }
        } else if (i3 < 23 || !z4) {
            i = 1792;
        }
        decorView.setSystemUiVisibility(i);
    }

    public static final w c0(Socket socket) throws IOException {
        Logger logger = o.f3264a;
        x xVar = new x(socket);
        OutputStream outputStream = socket.getOutputStream();
        y(outputStream, "getOutputStream()");
        return new j4.c(xVar, new q(outputStream, xVar));
    }

    public static final y d0(Socket socket) throws IOException {
        Logger logger = o.f3264a;
        x xVar = new x(socket);
        InputStream inputStream = socket.getInputStream();
        y(inputStream, "getInputStream()");
        return new j4.d(xVar, new n(inputStream, xVar));
    }

    public static final void e0() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    public static void f0(String str) {
        m3.f fVar = new m3.f(androidx.activity.result.a.j("lateinit property ", str, " has not been initialized"));
        Z(fVar, d.class.getName());
        throw fVar;
    }

    public static final void o(a4.a aVar, a4.c cVar, String str) {
        d.b bVar = a4.d.f65j;
        Logger logger = a4.d.f64i;
        StringBuilder sb = new StringBuilder();
        sb.append(cVar.f62f);
        sb.append(' ');
        String str2 = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        y(str2, "java.lang.String.format(format, *args)");
        sb.append(str2);
        sb.append(": ");
        sb.append(aVar.c);
        logger.fine(sb.toString());
    }

    public static final void p(Appendable appendable, Object obj, r3.b bVar) throws IOException {
        CharSequence charSequenceValueOf;
        if (bVar == null) {
            if (!(obj != null ? obj instanceof CharSequence : true)) {
                if (obj instanceof Character) {
                    appendable.append(((Character) obj).charValue());
                    return;
                }
                charSequenceValueOf = String.valueOf(obj);
            }
            appendable.append(charSequenceValueOf);
        }
        obj = bVar.m(obj);
        charSequenceValueOf = (CharSequence) obj;
        appendable.append(charSequenceValueOf);
    }

    public static boolean q(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static final j4.f r(w wVar) {
        z(wVar, "$this$buffer");
        return new j4.r(wVar);
    }

    public static final g s(y yVar) {
        return new s(yVar);
    }

    public static void t(Object obj, StringBuilder sb) {
        String hexString;
        int iLastIndexOf;
        if (obj == null) {
            hexString = "null";
        } else {
            String simpleName = obj.getClass().getSimpleName();
            if (simpleName.length() <= 0 && (iLastIndexOf = (simpleName = obj.getClass().getName()).lastIndexOf(46)) > 0) {
                simpleName = simpleName.substring(iLastIndexOf + 1);
            }
            sb.append(simpleName);
            sb.append('{');
            hexString = Integer.toHexString(System.identityHashCode(obj));
        }
        sb.append(hexString);
    }

    public static void u(boolean z4, String str) {
        if (!z4) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void v(Object obj, String str) {
        if (obj != null) {
            return;
        }
        IllegalStateException illegalStateException = new IllegalStateException(androidx.activity.result.a.i(str, " must not be null"));
        Z(illegalStateException, d.class.getName());
        throw illegalStateException;
    }

    public static void w(q.e eVar, p.d dVar, q.d dVar2) {
        dVar2.f3622j = -1;
        dVar2.f3624k = -1;
        if (eVar.O[0] != 2 && dVar2.O[0] == 4) {
            int i3 = dVar2.D.g;
            int iR = eVar.r() - dVar2.F.g;
            q.c cVar = dVar2.D;
            cVar.f3598i = dVar.l(cVar);
            q.c cVar2 = dVar2.F;
            cVar2.f3598i = dVar.l(cVar2);
            dVar.e(dVar2.D.f3598i, i3);
            dVar.e(dVar2.F.f3598i, iR);
            dVar2.f3622j = 2;
            dVar2.U = i3;
            int i5 = iR - i3;
            dVar2.Q = i5;
            int i6 = dVar2.X;
            if (i5 < i6) {
                dVar2.Q = i6;
            }
        }
        if (eVar.O[1] == 2 || dVar2.O[1] != 4) {
            return;
        }
        int i7 = dVar2.E.g;
        int iL = eVar.l() - dVar2.G.g;
        q.c cVar3 = dVar2.E;
        cVar3.f3598i = dVar.l(cVar3);
        q.c cVar4 = dVar2.G;
        cVar4.f3598i = dVar.l(cVar4);
        dVar.e(dVar2.E.f3598i, i7);
        dVar.e(dVar2.G.f3598i, iL);
        if (dVar2.W > 0 || dVar2.f3610c0 == 8) {
            q.c cVar5 = dVar2.H;
            cVar5.f3598i = dVar.l(cVar5);
            dVar.e(dVar2.H.f3598i, dVar2.W + i7);
        }
        dVar2.f3624k = 2;
        dVar2.V = i7;
        int i8 = iL - i7;
        dVar2.R = i8;
        int i9 = dVar2.Y;
        if (i8 < i9) {
            dVar2.R = i9;
        }
    }

    public static void x(Object obj) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException();
        Z(nullPointerException, d.class.getName());
        throw nullPointerException;
    }

    public static void y(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(androidx.activity.result.a.i(str, " must not be null"));
        Z(nullPointerException, d.class.getName());
        throw nullPointerException;
    }

    public static void z(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(E(str));
        Z(nullPointerException, d.class.getName());
        throw nullPointerException;
    }

    @Override // e4.r
    public boolean a(int i3, g gVar, int i5, boolean z4) {
        z(gVar, "source");
        ((j4.e) gVar).a(i5);
        return true;
    }

    @Override // e4.r
    public boolean b(int i3, List list) {
        z(list, "requestHeaders");
        return true;
    }

    @Override // e4.r
    public boolean c(int i3, List list, boolean z4) {
        z(list, "responseHeaders");
        return true;
    }

    @Override // q1.f
    public void d(q1.g gVar) {
        gVar.j();
    }

    @Override // q1.f
    public void e(q1.g gVar) {
    }

    @Override // p1.b
    public t f(t tVar, a1.j jVar) {
        return tVar;
    }

    @Override // a1.l
    public a1.c g(a1.j jVar) {
        return a1.c.SOURCE;
    }

    @Override // x3.l
    public List i(x3.s sVar) {
        z(sVar, "url");
        return n3.j.f3469f;
    }

    @Override // e4.r
    public void j(int i3, e4.b bVar) {
        z(bVar, "errorCode");
    }

    public void k(View view) {
    }

    @Override // a1.d
    public boolean l(Object obj, File file, a1.j jVar) throws Throwable {
        try {
            x1.a.b(((o1.c) ((t) obj).c()).f3482f.f3489a.f3491a.g().asReadOnlyBuffer(), file);
            return true;
        } catch (IOException e5) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e5);
            }
            return false;
        }
    }

    public void m(View view) {
    }

    @Override // x3.l
    public void n(x3.s sVar, List list) {
    }
}
