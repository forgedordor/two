package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.chromium.net.NetError;

/* compiled from: PG */
/* loaded from: classes.dex */
public class ue extends ViewGroup {
    private static final String ACCESSIBILITY_CLASS_NAME = "android.support.v7.widget.LinearLayoutCompat";
    public static final int HORIZONTAL = 0;
    private static final int INDEX_BOTTOM = 2;
    private static final int INDEX_CENTER_VERTICAL = 0;
    private static final int INDEX_FILL = 3;
    private static final int INDEX_TOP = 1;
    public static final int SHOW_DIVIDER_BEGINNING = 1;
    public static final int SHOW_DIVIDER_END = 4;
    public static final int SHOW_DIVIDER_MIDDLE = 2;
    public static final int SHOW_DIVIDER_NONE = 0;
    public static final int VERTICAL = 1;
    private static final int VERTICAL_GRAVITY_COUNT = 4;
    private boolean mBaselineAligned;
    private int mBaselineAlignedChildIndex;
    private int mBaselineChildTop;
    private Drawable mDivider;
    private int mDividerHeight;
    private int mDividerPadding;
    private int mDividerWidth;
    private int mGravity;
    private int[] mMaxAscent;
    private int[] mMaxDescent;
    private int mOrientation;
    private int mShowDividers;
    private int mTotalLength;
    private boolean mUseLargestChild;
    private float mWeightSum;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ue(Context context) {
        this(context, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void forceUniformHeight(int i, int i2) {
        int i3;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        int i4 = 0;
        while (i4 < i) {
            View virtualChildAt = getVirtualChildAt(i4);
            if (virtualChildAt.getVisibility() != 8) {
                ud udVar = (ud) virtualChildAt.getLayoutParams();
                if (udVar.height == -1) {
                    int i5 = udVar.width;
                    udVar.width = virtualChildAt.getMeasuredWidth();
                    i3 = i2;
                    measureChildWithMargins(virtualChildAt, i3, 0, iMakeMeasureSpec, 0);
                    udVar.width = i5;
                } else {
                    i3 = i2;
                }
            }
            i4++;
            i2 = i3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void forceUniformWidth(int i, int i2) {
        int i3;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int i4 = 0;
        while (i4 < i) {
            View virtualChildAt = getVirtualChildAt(i4);
            if (virtualChildAt.getVisibility() != 8) {
                ud udVar = (ud) virtualChildAt.getLayoutParams();
                if (udVar.width == -1) {
                    int i5 = udVar.height;
                    udVar.height = virtualChildAt.getMeasuredHeight();
                    i3 = i2;
                    measureChildWithMargins(virtualChildAt, iMakeMeasureSpec, 0, i3, 0);
                    udVar.height = i5;
                } else {
                    i3 = i2;
                }
            }
            i4++;
            i2 = i3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void setChildFrame(View view, int i, int i2, int i3, int i4) {
        view.layout(i, i2, i3 + i, i4 + i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ud;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void drawDividersHorizontal(Canvas canvas) {
        int right;
        int left;
        int i;
        int virtualChildCount = getVirtualChildCount();
        boolean zA = zy.a(this);
        for (int i2 = 0; i2 < virtualChildCount; i2++) {
            View virtualChildAt = getVirtualChildAt(i2);
            if (virtualChildAt != null && virtualChildAt.getVisibility() != 8 && hasDividerBeforeChildAt(i2)) {
                ud udVar = (ud) virtualChildAt.getLayoutParams();
                drawVerticalDivider(canvas, zA ? virtualChildAt.getRight() + udVar.rightMargin : (virtualChildAt.getLeft() - udVar.leftMargin) - this.mDividerWidth);
            }
        }
        if (hasDividerBeforeChildAt(virtualChildCount)) {
            View virtualChildAt2 = getVirtualChildAt(virtualChildCount - 1);
            if (virtualChildAt2 != null) {
                ud udVar2 = (ud) virtualChildAt2.getLayoutParams();
                if (zA) {
                    left = virtualChildAt2.getLeft() - udVar2.leftMargin;
                    i = this.mDividerWidth;
                    right = left - i;
                } else {
                    right = virtualChildAt2.getRight() + udVar2.rightMargin;
                }
            } else if (zA) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i = this.mDividerWidth;
                right = left - i;
            }
            drawVerticalDivider(canvas, right);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void drawDividersVertical(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i = 0; i < virtualChildCount; i++) {
            View virtualChildAt = getVirtualChildAt(i);
            if (virtualChildAt != null && virtualChildAt.getVisibility() != 8 && hasDividerBeforeChildAt(i)) {
                drawHorizontalDivider(canvas, (virtualChildAt.getTop() - ((ud) virtualChildAt.getLayoutParams()).topMargin) - this.mDividerHeight);
            }
        }
        if (hasDividerBeforeChildAt(virtualChildCount)) {
            View virtualChildAt2 = getVirtualChildAt(virtualChildCount - 1);
            drawHorizontalDivider(canvas, virtualChildAt2 == null ? (getHeight() - getPaddingBottom()) - this.mDividerHeight : virtualChildAt2.getBottom() + ((ud) virtualChildAt2.getLayoutParams()).bottomMargin);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void drawHorizontalDivider(Canvas canvas, int i) {
        this.mDivider.setBounds(getPaddingLeft() + this.mDividerPadding, i, (getWidth() - getPaddingRight()) - this.mDividerPadding, this.mDividerHeight + i);
        this.mDivider.draw(canvas);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void drawVerticalDivider(Canvas canvas, int i) {
        this.mDivider.setBounds(i, getPaddingTop() + this.mDividerPadding, this.mDividerWidth + i, (getHeight() - getPaddingBottom()) - this.mDividerPadding);
        this.mDivider.draw(canvas);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams; */
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public ud generateDefaultLayoutParams() {
        int i = this.mOrientation;
        if (i == 0) {
            return new ud(-2);
        }
        if (i == 1) {
            return new ud(-1);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams; */
    @Override // android.view.ViewGroup
    public ud generateLayoutParams(AttributeSet attributeSet) {
        return new ud(getContext(), attributeSet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.mBaselineAlignedChildIndex < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.mBaselineAlignedChildIndex;
        if (childCount <= i2) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i2);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.mBaselineAlignedChildIndex == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.mBaselineChildTop;
        if (this.mOrientation == 1 && (i = this.mGravity & 112) != 48) {
            if (i == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.mTotalLength) / 2;
            } else if (i == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.mTotalLength;
            }
        }
        return bottom + ((ud) childAt.getLayoutParams()).topMargin + baseline;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getBaselineAlignedChildIndex() {
        return this.mBaselineAlignedChildIndex;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getChildrenSkipCount(View view, int i) {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Drawable getDividerDrawable() {
        return this.mDivider;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getDividerPadding() {
        return this.mDividerPadding;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getDividerWidth() {
        return this.mDividerWidth;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getGravity() {
        return this.mGravity;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getLocationOffset(View view) {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getNextLocationOffset(View view) {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getOrientation() {
        return this.mOrientation;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getShowDividers() {
        return this.mShowDividers;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public View getVirtualChildAt(int i) {
        return getChildAt(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getVirtualChildCount() {
        return getChildCount();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public float getWeightSum() {
        return this.mWeightSum;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected boolean hasDividerBeforeChildAt(int i) {
        if (i == 0) {
            return (this.mShowDividers & 1) != 0;
        }
        if (i == getChildCount()) {
            return (this.mShowDividers & 4) != 0;
        }
        if ((this.mShowDividers & 2) != 0) {
            do {
                i--;
                if (i >= 0) {
                }
            } while (getChildAt(i).getVisibility() == 8);
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean isBaselineAligned() {
        return this.mBaselineAligned;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean isMeasureWithLargestChildEnabled() {
        return this.mUseLargestChild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void layoutHorizontal(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        char c;
        boolean z;
        int i7;
        int childrenSkipCount;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int measuredHeight;
        boolean zA = zy.a(this);
        int i13 = i4 - i2;
        int paddingTop = getPaddingTop();
        int paddingBottom = i13 - getPaddingBottom();
        int paddingBottom2 = (i13 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        int i14 = this.mGravity;
        int i15 = i14 & 112;
        boolean z2 = this.mBaselineAligned;
        int[] iArr = this.mMaxAscent;
        int[] iArr2 = this.mMaxDescent;
        int absoluteGravity = Gravity.getAbsoluteGravity(8388615 & i14, getLayoutDirection());
        char c2 = 2;
        boolean z3 = true;
        int paddingLeft = absoluteGravity != 1 ? absoluteGravity != 5 ? getPaddingLeft() : ((getPaddingLeft() + i3) - i) - this.mTotalLength : getPaddingLeft() + (((i3 - i) - this.mTotalLength) / 2);
        if (zA) {
            i5 = virtualChildCount - 1;
            i6 = -1;
        } else {
            i5 = 0;
            i6 = 1;
        }
        int i16 = 0;
        while (i16 < virtualChildCount) {
            int i17 = i5 + (i6 * i16);
            int i18 = i16;
            View virtualChildAt = getVirtualChildAt(i17);
            if (virtualChildAt == null) {
                paddingLeft += measureNullChild(i17);
                childrenSkipCount = i18;
                i7 = paddingTop;
                c = c2;
                z = z3;
            } else {
                c = c2;
                z = z3;
                if (virtualChildAt.getVisibility() != 8) {
                    int measuredWidth = virtualChildAt.getMeasuredWidth();
                    int measuredHeight2 = virtualChildAt.getMeasuredHeight();
                    ud udVar = (ud) virtualChildAt.getLayoutParams();
                    if (z2) {
                        i8 = paddingLeft;
                        i9 = measuredHeight2;
                        int baseline = udVar.height != -1 ? virtualChildAt.getBaseline() : -1;
                        i10 = udVar.gravity;
                        if (i10 < 0) {
                            i10 = i15;
                        }
                        i11 = i10 & 112;
                        i7 = paddingTop;
                        if (i11 == 16) {
                            if (i11 == 48) {
                                i12 = i7 + udVar.topMargin;
                                if (baseline != -1) {
                                    i12 += iArr[z ? 1 : 0] - baseline;
                                }
                            } else if (i11 != 80) {
                                i12 = i7;
                            } else {
                                i12 = (paddingBottom - i9) - udVar.bottomMargin;
                                if (baseline != -1) {
                                    measuredHeight = iArr2[c] - (virtualChildAt.getMeasuredHeight() - baseline);
                                }
                            }
                            int i19 = udVar.leftMargin + (hasDividerBeforeChildAt(i17) ? i8 + this.mDividerWidth : i8);
                            setChildFrame(virtualChildAt, getLocationOffset(virtualChildAt) + i19, i12, measuredWidth, i9);
                            int nextLocationOffset = udVar.rightMargin + measuredWidth + getNextLocationOffset(virtualChildAt);
                            childrenSkipCount = getChildrenSkipCount(virtualChildAt, i17) + i18;
                            paddingLeft = i19 + nextLocationOffset;
                        } else {
                            i12 = i7 + ((paddingBottom2 - i9) / 2) + udVar.topMargin;
                            measuredHeight = udVar.bottomMargin;
                        }
                        i12 -= measuredHeight;
                        int i192 = udVar.leftMargin + (hasDividerBeforeChildAt(i17) ? i8 + this.mDividerWidth : i8);
                        setChildFrame(virtualChildAt, getLocationOffset(virtualChildAt) + i192, i12, measuredWidth, i9);
                        int nextLocationOffset2 = udVar.rightMargin + measuredWidth + getNextLocationOffset(virtualChildAt);
                        childrenSkipCount = getChildrenSkipCount(virtualChildAt, i17) + i18;
                        paddingLeft = i192 + nextLocationOffset2;
                    } else {
                        i8 = paddingLeft;
                        i9 = measuredHeight2;
                    }
                    i10 = udVar.gravity;
                    if (i10 < 0) {
                    }
                    i11 = i10 & 112;
                    i7 = paddingTop;
                    if (i11 == 16) {
                    }
                    i12 -= measuredHeight;
                    int i1922 = udVar.leftMargin + (hasDividerBeforeChildAt(i17) ? i8 + this.mDividerWidth : i8);
                    setChildFrame(virtualChildAt, getLocationOffset(virtualChildAt) + i1922, i12, measuredWidth, i9);
                    int nextLocationOffset22 = udVar.rightMargin + measuredWidth + getNextLocationOffset(virtualChildAt);
                    childrenSkipCount = getChildrenSkipCount(virtualChildAt, i17) + i18;
                    paddingLeft = i1922 + nextLocationOffset22;
                } else {
                    i7 = paddingTop;
                    childrenSkipCount = i18;
                }
            }
            i16 = childrenSkipCount + 1;
            c2 = c;
            z3 = z;
            paddingTop = i7;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void layoutVertical(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8 = i3 - i;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i8 - getPaddingRight();
        int paddingRight2 = (i8 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i9 = this.mGravity;
        int i10 = i9 & 112;
        int i11 = i9 & 8388615;
        int paddingTop = i10 != 16 ? i10 != 80 ? getPaddingTop() : ((getPaddingTop() + i4) - i2) - this.mTotalLength : getPaddingTop() + (((i4 - i2) - this.mTotalLength) / 2);
        int childrenSkipCount = 0;
        while (childrenSkipCount < virtualChildCount) {
            View virtualChildAt = getVirtualChildAt(childrenSkipCount);
            if (virtualChildAt == null) {
                paddingTop += measureNullChild(childrenSkipCount);
            } else {
                if (virtualChildAt.getVisibility() != 8) {
                    int measuredWidth = virtualChildAt.getMeasuredWidth();
                    int measuredHeight = virtualChildAt.getMeasuredHeight();
                    ud udVar = (ud) virtualChildAt.getLayoutParams();
                    int i12 = udVar.gravity;
                    if (i12 < 0) {
                        i12 = i11;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i12, getLayoutDirection()) & 7;
                    if (absoluteGravity == 1) {
                        i5 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + udVar.leftMargin;
                        i6 = udVar.rightMargin;
                    } else if (absoluteGravity != 5) {
                        i7 = udVar.leftMargin + paddingLeft;
                        int i13 = i7;
                        if (hasDividerBeforeChildAt(childrenSkipCount)) {
                            paddingTop += this.mDividerHeight;
                        }
                        int i14 = paddingTop + udVar.topMargin;
                        setChildFrame(virtualChildAt, i13, i14 + getLocationOffset(virtualChildAt), measuredWidth, measuredHeight);
                        int nextLocationOffset = measuredHeight + udVar.bottomMargin + getNextLocationOffset(virtualChildAt);
                        childrenSkipCount += getChildrenSkipCount(virtualChildAt, childrenSkipCount);
                        paddingTop = i14 + nextLocationOffset;
                    } else {
                        i5 = paddingRight - measuredWidth;
                        i6 = udVar.rightMargin;
                    }
                    i7 = i5 - i6;
                    int i132 = i7;
                    if (hasDividerBeforeChildAt(childrenSkipCount)) {
                    }
                    int i142 = paddingTop + udVar.topMargin;
                    setChildFrame(virtualChildAt, i132, i142 + getLocationOffset(virtualChildAt), measuredWidth, measuredHeight);
                    int nextLocationOffset2 = measuredHeight + udVar.bottomMargin + getNextLocationOffset(virtualChildAt);
                    childrenSkipCount += getChildrenSkipCount(virtualChildAt, childrenSkipCount);
                    paddingTop = i142 + nextLocationOffset2;
                }
                childrenSkipCount++;
            }
            childrenSkipCount++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void measureChildBeforeLayout(View view, int i, int i2, int i3, int i4, int i5) {
        measureChildWithMargins(view, i2, i3, i4, i5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void measureHorizontal(int i, int i2) {
        int i3;
        int i4;
        int iMax;
        int i5;
        int i6;
        int i7;
        boolean z;
        int iMax2;
        int i8;
        int i9;
        int i10;
        int iMax3;
        float f;
        int i11;
        int i12;
        int i13;
        int i14;
        int baseline;
        int i15;
        int i16;
        int i17;
        int i18;
        char c;
        boolean z2;
        int i19;
        boolean z3;
        int i20;
        int[] iArr;
        int i21;
        int i22;
        ud udVar;
        int i23;
        boolean z4;
        int i24;
        int[] iArr2;
        View view;
        int i25;
        boolean z5;
        boolean z6;
        int measuredHeight;
        int childrenSkipCount;
        int baseline2;
        this.mTotalLength = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (this.mMaxAscent == null || this.mMaxDescent == null) {
            this.mMaxAscent = new int[4];
            this.mMaxDescent = new int[4];
        }
        int[] iArr3 = this.mMaxAscent;
        int[] iArr4 = this.mMaxDescent;
        iArr3[3] = -1;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        iArr4[3] = -1;
        iArr4[2] = -1;
        iArr4[1] = -1;
        iArr4[0] = -1;
        boolean z7 = this.mBaselineAligned;
        boolean z8 = this.mUseLargestChild;
        boolean z9 = true;
        boolean z10 = z7;
        int childrenSkipCount2 = 0;
        int i26 = 0;
        int iMax4 = 0;
        boolean z11 = false;
        int iCombineMeasuredStates = 0;
        boolean z12 = false;
        float f2 = 0.0f;
        int iMax5 = 0;
        int iMax6 = 0;
        while (true) {
            i3 = i26;
            if (childrenSkipCount2 >= virtualChildCount) {
                break;
            }
            View virtualChildAt = getVirtualChildAt(childrenSkipCount2);
            if (virtualChildAt == null) {
                this.mTotalLength += measureNullChild(childrenSkipCount2);
            } else if (virtualChildAt.getVisibility() == 8) {
                childrenSkipCount2 += getChildrenSkipCount(virtualChildAt, childrenSkipCount2);
            } else {
                if (hasDividerBeforeChildAt(childrenSkipCount2)) {
                    this.mTotalLength += this.mDividerWidth;
                }
                ud udVar2 = (ud) virtualChildAt.getLayoutParams();
                float f3 = f2 + udVar2.weight;
                if (mode != 1073741824) {
                    i17 = childrenSkipCount2;
                    i18 = mode;
                } else if (udVar2.width != 0 || udVar2.weight <= 0.0f) {
                    i17 = childrenSkipCount2;
                    i18 = 1073741824;
                } else {
                    int i27 = childrenSkipCount2;
                    this.mTotalLength += udVar2.leftMargin + udVar2.rightMargin;
                    if (z10) {
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                        virtualChildAt.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        z4 = z10;
                        view = virtualChildAt;
                        i23 = i3;
                        z3 = z8;
                        i20 = virtualChildCount;
                        i24 = mode;
                        iArr = iArr3;
                        i21 = iMax5;
                        z5 = true;
                        i22 = 1073741824;
                    } else {
                        z4 = z10;
                        view = virtualChildAt;
                        i23 = i3;
                        z3 = z8;
                        i20 = virtualChildCount;
                        i24 = mode;
                        iArr = iArr3;
                        i21 = iMax5;
                        z5 = false;
                        i22 = 1073741824;
                        z11 = true;
                    }
                    udVar = udVar2;
                    i25 = i27;
                    iArr2 = iArr4;
                    if (mode2 == i22 && udVar.height == -1) {
                        z6 = true;
                        z12 = true;
                    } else {
                        z6 = false;
                    }
                    int i28 = udVar.topMargin + udVar.bottomMargin;
                    measuredHeight = view.getMeasuredHeight() + i28;
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    if (z5 && (baseline2 = view.getBaseline()) != -1) {
                        int i29 = ((udVar.gravity >= 0 ? this.mGravity : udVar.gravity) & 112) >> 5;
                        iArr[i29] = Math.max(iArr[i29], baseline2);
                        iArr2[i29] = Math.max(iArr2[i29], measuredHeight - baseline2);
                    }
                    int iMax7 = Math.max(i23, measuredHeight);
                    boolean z13 = !z9 && udVar.height == -1;
                    if (true != z6) {
                        i28 = measuredHeight;
                    }
                    if (udVar.weight <= 0.0f) {
                        iMax6 = Math.max(iMax6, i28);
                        iMax5 = i21;
                    } else {
                        iMax5 = Math.max(i21, i28);
                    }
                    childrenSkipCount = i25 + getChildrenSkipCount(view, i25);
                    i26 = iMax7;
                    z9 = z13;
                    f2 = f3;
                    childrenSkipCount2 = childrenSkipCount + 1;
                    z10 = z4;
                    z8 = z3;
                    iArr3 = iArr;
                    iArr4 = iArr2;
                    mode = i24;
                    virtualChildCount = i20;
                }
                if (udVar2.width != 0 || udVar2.weight <= 0.0f) {
                    c = 0;
                } else {
                    udVar2.width = -2;
                    c = 0;
                }
                if (f3 == 0.0f) {
                    z2 = z10;
                    i19 = this.mTotalLength;
                } else {
                    z2 = z10;
                    i19 = 0;
                }
                z3 = z8;
                i20 = virtualChildCount;
                iArr = iArr3;
                i21 = iMax5;
                i22 = 1073741824;
                udVar = udVar2;
                i23 = i3;
                z4 = z2;
                i24 = mode;
                int i30 = i18;
                int i31 = i17;
                iArr2 = iArr4;
                char c2 = c;
                measureChildBeforeLayout(virtualChildAt, i31, i, i19, i2, 0);
                view = virtualChildAt;
                i25 = i31;
                if (c2 != 0) {
                    udVar.width = 0;
                }
                int measuredWidth = view.getMeasuredWidth();
                if (i30 == 1073741824) {
                    this.mTotalLength += udVar.leftMargin + measuredWidth + udVar.rightMargin + getNextLocationOffset(view);
                } else {
                    int i32 = this.mTotalLength;
                    this.mTotalLength = Math.max(i32, i32 + measuredWidth + udVar.leftMargin + udVar.rightMargin + getNextLocationOffset(view));
                }
                if (z3) {
                    iMax4 = Math.max(measuredWidth, iMax4);
                }
                z5 = z4;
                if (mode2 == i22) {
                    z6 = false;
                    int i282 = udVar.topMargin + udVar.bottomMargin;
                    measuredHeight = view.getMeasuredHeight() + i282;
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    if (z5) {
                        int i292 = ((udVar.gravity >= 0 ? this.mGravity : udVar.gravity) & 112) >> 5;
                        iArr[i292] = Math.max(iArr[i292], baseline2);
                        iArr2[i292] = Math.max(iArr2[i292], measuredHeight - baseline2);
                    }
                    int iMax72 = Math.max(i23, measuredHeight);
                    if (z9) {
                        if (true != z6) {
                        }
                        if (udVar.weight <= 0.0f) {
                        }
                        childrenSkipCount = i25 + getChildrenSkipCount(view, i25);
                        i26 = iMax72;
                        z9 = z13;
                        f2 = f3;
                    }
                }
                childrenSkipCount2 = childrenSkipCount + 1;
                z10 = z4;
                z8 = z3;
                iArr3 = iArr;
                iArr4 = iArr2;
                mode = i24;
                virtualChildCount = i20;
            }
            childrenSkipCount = childrenSkipCount2;
            z3 = z8;
            i20 = virtualChildCount;
            i24 = mode;
            iArr = iArr3;
            iArr2 = iArr4;
            i26 = i3;
            z4 = z10;
            childrenSkipCount2 = childrenSkipCount + 1;
            z10 = z4;
            z8 = z3;
            iArr3 = iArr;
            iArr4 = iArr2;
            mode = i24;
            virtualChildCount = i20;
        }
        boolean z14 = z8;
        int i33 = virtualChildCount;
        int i34 = mode;
        int[] iArr5 = iArr3;
        int[] iArr6 = iArr4;
        int i35 = iMax5;
        boolean z15 = z10;
        if (this.mTotalLength > 0) {
            i4 = i33;
            if (hasDividerBeforeChildAt(i4)) {
                this.mTotalLength += this.mDividerWidth;
            }
        } else {
            i4 = i33;
        }
        int i36 = iArr5[1];
        if (i36 != -1) {
            iMax = Math.max(i3, Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i36, iArr5[2]))) + Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[2]))));
        } else if (iArr5[0] == -1 && iArr5[2] == -1 && iArr5[3] == -1) {
            iMax = i3;
        } else {
            i36 = -1;
            iMax = Math.max(i3, Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i36, iArr5[2]))) + Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[2]))));
        }
        if (z14) {
            i5 = i34;
            if (i5 == Integer.MIN_VALUE) {
                i7 = i5;
            } else if (i5 == 0) {
                i5 = 0;
                i7 = 0;
            } else {
                i6 = iMax;
                i7 = i5;
                z = true;
            }
            this.mTotalLength = 0;
            int childrenSkipCount3 = 0;
            while (childrenSkipCount3 < i4) {
                View virtualChildAt2 = getVirtualChildAt(childrenSkipCount3);
                if (virtualChildAt2 == null) {
                    this.mTotalLength += measureNullChild(childrenSkipCount3);
                } else if (virtualChildAt2.getVisibility() == 8) {
                    childrenSkipCount3 += getChildrenSkipCount(virtualChildAt2, childrenSkipCount3);
                } else {
                    ud udVar3 = (ud) virtualChildAt2.getLayoutParams();
                    int i37 = this.mTotalLength;
                    i16 = iMax;
                    this.mTotalLength = Math.max(i37, i37 + iMax4 + udVar3.leftMargin + udVar3.rightMargin + getNextLocationOffset(virtualChildAt2));
                    childrenSkipCount3++;
                    iMax = i16;
                }
                i16 = iMax;
                childrenSkipCount3++;
                iMax = i16;
            }
            i6 = iMax;
            z = true;
        } else {
            i5 = i34;
            i6 = iMax;
            i7 = i5;
            z = false;
        }
        int paddingLeft = this.mTotalLength + getPaddingLeft() + getPaddingRight();
        this.mTotalLength = paddingLeft;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, 0);
        int i38 = (16777215 & iResolveSizeAndState) - this.mTotalLength;
        if (z11 || (i38 != 0 && f2 > 0.0f)) {
            float f4 = this.mWeightSum;
            if (f4 > 0.0f) {
                f2 = f4;
            }
            iArr5[3] = -1;
            iArr5[2] = -1;
            iArr5[1] = -1;
            iArr5[0] = -1;
            iArr6[3] = -1;
            iArr6[2] = -1;
            iArr6[1] = -1;
            iArr6[0] = -1;
            this.mTotalLength = 0;
            int i39 = i35;
            int iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = -1;
            int i40 = 0;
            while (i40 < i4) {
                View virtualChildAt3 = getVirtualChildAt(i40);
                if (virtualChildAt3 != null) {
                    f = f2;
                    if (virtualChildAt3.getVisibility() != 8) {
                        ud udVar4 = (ud) virtualChildAt3.getLayoutParams();
                        float f5 = udVar4.weight;
                        if (f5 > 0.0f) {
                            float f6 = (i38 * f5) / f;
                            f -= f5;
                            int i41 = (int) f6;
                            i38 -= i41;
                            i11 = iResolveSizeAndState;
                            int childMeasureSpec = getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + udVar4.topMargin + udVar4.bottomMargin, udVar4.height);
                            if (udVar4.width == 0) {
                                i13 = 1073741824;
                                if (i7 == 1073741824) {
                                    if (i41 > 0) {
                                        i12 = i7;
                                        i15 = i41;
                                    } else {
                                        i12 = i7;
                                        i15 = 0;
                                    }
                                    virtualChildAt3.measure(View.MeasureSpec.makeMeasureSpec(i15, 1073741824), childMeasureSpec);
                                }
                                iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, virtualChildAt3.getMeasuredState() & (-16777216));
                            } else {
                                i13 = 1073741824;
                            }
                            i12 = i7;
                            int measuredWidth2 = virtualChildAt3.getMeasuredWidth() + i41;
                            if (measuredWidth2 < 0) {
                                measuredWidth2 = 0;
                            }
                            virtualChildAt3.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, i13), childMeasureSpec);
                            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, virtualChildAt3.getMeasuredState() & (-16777216));
                        } else {
                            i11 = iResolveSizeAndState;
                            i12 = i7;
                            i13 = 1073741824;
                        }
                        float f7 = f;
                        if (i5 == i13) {
                            f = f7;
                            this.mTotalLength += virtualChildAt3.getMeasuredWidth() + udVar4.leftMargin + udVar4.rightMargin + getNextLocationOffset(virtualChildAt3);
                        } else {
                            f = f7;
                            int i42 = this.mTotalLength;
                            this.mTotalLength = Math.max(i42, virtualChildAt3.getMeasuredWidth() + i42 + udVar4.leftMargin + udVar4.rightMargin + getNextLocationOffset(virtualChildAt3));
                        }
                        boolean z16 = mode2 != 1073741824 && udVar4.height == -1;
                        int i43 = udVar4.topMargin + udVar4.bottomMargin;
                        int measuredHeight2 = virtualChildAt3.getMeasuredHeight() + i43;
                        int iMax8 = Math.max(iMax2, measuredHeight2);
                        if (true != z16) {
                            i43 = measuredHeight2;
                        }
                        int iMax9 = Math.max(i39, i43);
                        if (z9) {
                            i14 = -1;
                            boolean z17 = udVar4.height == -1;
                            if (z15 && (baseline = virtualChildAt3.getBaseline()) != i14) {
                                int i44 = ((udVar4.gravity >= 0 ? this.mGravity : udVar4.gravity) & 112) >> 5;
                                iArr5[i44] = Math.max(iArr5[i44], baseline);
                                iArr6[i44] = Math.max(iArr6[i44], measuredHeight2 - baseline);
                            }
                            i39 = iMax9;
                            z9 = z17;
                            iMax2 = iMax8;
                        } else {
                            i14 = -1;
                        }
                        if (z15) {
                            int i442 = ((udVar4.gravity >= 0 ? this.mGravity : udVar4.gravity) & 112) >> 5;
                            iArr5[i442] = Math.max(iArr5[i442], baseline);
                            iArr6[i442] = Math.max(iArr6[i442], measuredHeight2 - baseline);
                        }
                        i39 = iMax9;
                        z9 = z17;
                        iMax2 = iMax8;
                    }
                    f2 = f;
                    i40++;
                    iResolveSizeAndState = i11;
                    i7 = i12;
                } else {
                    f = f2;
                }
                i11 = iResolveSizeAndState;
                i12 = i7;
                f2 = f;
                i40++;
                iResolveSizeAndState = i11;
                i7 = i12;
            }
            i8 = iResolveSizeAndState;
            i9 = -16777216;
            this.mTotalLength += getPaddingLeft() + getPaddingRight();
            int i45 = iArr5[1];
            if (i45 == -1) {
                if (iArr5[0] != -1 || iArr5[2] != -1 || iArr5[3] != -1) {
                    i10 = -1;
                }
                iCombineMeasuredStates = iCombineMeasuredStates2;
                iMax3 = i39;
            } else {
                i10 = i45;
            }
            iMax2 = Math.max(iMax2, Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i10, iArr5[2]))) + Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[2]))));
            iCombineMeasuredStates = iCombineMeasuredStates2;
            iMax3 = i39;
        } else {
            iMax3 = Math.max(i35, iMax6);
            if (z && i7 != 1073741824) {
                for (int i46 = 0; i46 < i4; i46++) {
                    View virtualChildAt4 = getVirtualChildAt(i46);
                    if (virtualChildAt4 != null && virtualChildAt4.getVisibility() != 8 && ((ud) virtualChildAt4.getLayoutParams()).weight > 0.0f) {
                        virtualChildAt4.measure(View.MeasureSpec.makeMeasureSpec(iMax4, 1073741824), View.MeasureSpec.makeMeasureSpec(virtualChildAt4.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i8 = iResolveSizeAndState;
            iMax2 = i6;
            i9 = -16777216;
        }
        if (!z9 && mode2 != 1073741824) {
            iMax2 = iMax3;
        }
        setMeasuredDimension(i8 | (iCombineMeasuredStates & i9), View.resolveSizeAndState(Math.max(iMax2 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, iCombineMeasuredStates << 16));
        if (z12) {
            forceUniformHeight(i4, i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int measureNullChild(int i) {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void measureVertical(int i, int i2) {
        int i3;
        int i4;
        boolean z;
        boolean z2;
        int iMax;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int childrenSkipCount;
        char c;
        int i10;
        int i11;
        float f;
        int i12;
        boolean z3;
        int i13;
        int i14;
        View view;
        int i15;
        int i16;
        boolean z4;
        int iMax2;
        int i17;
        int i18;
        boolean z5;
        int iMax3;
        this.mTotalLength = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int i19 = this.mBaselineAlignedChildIndex;
        boolean z6 = this.mUseLargestChild;
        int childrenSkipCount2 = 0;
        int i20 = 0;
        int iMax4 = 0;
        int i21 = 0;
        int i22 = 0;
        int iMax5 = 0;
        boolean z7 = false;
        boolean z8 = false;
        float f2 = 0.0f;
        boolean z9 = true;
        while (true) {
            int i23 = 8;
            if (childrenSkipCount2 >= virtualChildCount) {
                float f3 = f2;
                int i24 = iMax4;
                int i25 = virtualChildCount;
                int i26 = mode2;
                boolean z10 = z6;
                int i27 = i20;
                int iMax6 = i21;
                int iCombineMeasuredStates = i22;
                if (this.mTotalLength > 0) {
                    i3 = i25;
                    if (hasDividerBeforeChildAt(i3)) {
                        this.mTotalLength += this.mDividerHeight;
                    }
                } else {
                    i3 = i25;
                }
                if (z10) {
                    i4 = i26;
                    if (i4 == Integer.MIN_VALUE) {
                        this.mTotalLength = 0;
                        childrenSkipCount = 0;
                        while (childrenSkipCount < i3) {
                            View virtualChildAt = getVirtualChildAt(childrenSkipCount);
                            if (virtualChildAt == null) {
                                this.mTotalLength += measureNullChild(childrenSkipCount);
                            } else if (virtualChildAt.getVisibility() == i23) {
                                childrenSkipCount += getChildrenSkipCount(virtualChildAt, childrenSkipCount);
                            } else {
                                ud udVar = (ud) virtualChildAt.getLayoutParams();
                                int i28 = this.mTotalLength;
                                this.mTotalLength = Math.max(i28, i28 + i24 + udVar.topMargin + udVar.bottomMargin + getNextLocationOffset(virtualChildAt));
                            }
                            childrenSkipCount++;
                            i23 = 8;
                        }
                        z = true;
                        z2 = true;
                    } else if (i4 == 0) {
                        i4 = 0;
                        this.mTotalLength = 0;
                        childrenSkipCount = 0;
                        while (childrenSkipCount < i3) {
                        }
                        z = true;
                        z2 = true;
                    } else {
                        z2 = true;
                        z = true;
                    }
                } else {
                    i4 = i26;
                    z = true;
                    z2 = false;
                }
                int paddingTop = this.mTotalLength + getPaddingTop() + getPaddingBottom();
                this.mTotalLength = paddingTop;
                int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, 0);
                int i29 = (16777215 & iResolveSizeAndState) - this.mTotalLength;
                if (z7 || (i29 != 0 && f3 > 0.0f)) {
                    float f4 = this.mWeightSum;
                    if (f4 <= 0.0f) {
                        f4 = f3;
                    }
                    this.mTotalLength = 0;
                    int i30 = i29;
                    float f5 = f4;
                    int i31 = 0;
                    while (i31 < i3) {
                        View virtualChildAt2 = getVirtualChildAt(i31);
                        if (virtualChildAt2.getVisibility() != 8) {
                            ud udVar2 = (ud) virtualChildAt2.getLayoutParams();
                            float f6 = udVar2.weight;
                            if (f6 > 0.0f) {
                                i6 = i31;
                                float f7 = (i30 * f6) / f5;
                                f5 -= f6;
                                int i32 = (int) f7;
                                i30 -= i32;
                                int childMeasureSpec = getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + udVar2.leftMargin + udVar2.rightMargin, udVar2.width);
                                if (udVar2.height == 0) {
                                    i8 = 1073741824;
                                    if (i4 == 1073741824) {
                                        if (i32 > 0) {
                                            i5 = i4;
                                            i9 = i32;
                                        } else {
                                            i5 = i4;
                                            i9 = 0;
                                        }
                                        virtualChildAt2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
                                    }
                                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, virtualChildAt2.getMeasuredState() & (-256));
                                } else {
                                    i8 = 1073741824;
                                }
                                i5 = i4;
                                int measuredHeight = virtualChildAt2.getMeasuredHeight() + i32;
                                if (measuredHeight < 0) {
                                    measuredHeight = 0;
                                }
                                virtualChildAt2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, i8));
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, virtualChildAt2.getMeasuredState() & (-256));
                            } else {
                                i5 = i4;
                                i6 = i31;
                            }
                            int i33 = udVar2.leftMargin + udVar2.rightMargin;
                            int measuredWidth = virtualChildAt2.getMeasuredWidth() + i33;
                            iMax6 = Math.max(iMax6, measuredWidth);
                            if (mode != 1073741824) {
                                i7 = -1;
                                if (udVar2.width == -1) {
                                    measuredWidth = i33;
                                }
                            } else {
                                i7 = -1;
                            }
                            int iMax7 = Math.max(iMax5, measuredWidth);
                            boolean z11 = (z9 && udVar2.width == i7) ? z : false;
                            int i34 = this.mTotalLength;
                            this.mTotalLength = Math.max(i34, i34 + virtualChildAt2.getMeasuredHeight() + udVar2.topMargin + udVar2.bottomMargin + getNextLocationOffset(virtualChildAt2));
                            iMax5 = iMax7;
                            z9 = z11;
                        } else {
                            i5 = i4;
                            i6 = i31;
                        }
                        i31 = i6 + 1;
                        i4 = i5;
                    }
                    this.mTotalLength += getPaddingTop() + getPaddingBottom();
                    iMax = iMax5;
                } else {
                    iMax = Math.max(iMax5, i27);
                    if (z2 && i4 != 1073741824) {
                        for (int i35 = 0; i35 < i3; i35++) {
                            View virtualChildAt3 = getVirtualChildAt(i35);
                            if (virtualChildAt3 != null && virtualChildAt3.getVisibility() != 8 && ((ud) virtualChildAt3.getLayoutParams()).weight > 0.0f) {
                                virtualChildAt3.measure(View.MeasureSpec.makeMeasureSpec(virtualChildAt3.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i24, 1073741824));
                            }
                        }
                    }
                }
                if (!z9 && mode != 1073741824) {
                    iMax6 = iMax;
                }
                setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax6 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, iCombineMeasuredStates), iResolveSizeAndState);
                if (z8) {
                    forceUniformWidth(i3, i2);
                    return;
                }
                return;
            }
            float f8 = f2;
            View virtualChildAt4 = getVirtualChildAt(childrenSkipCount2);
            if (virtualChildAt4 == null) {
                this.mTotalLength += measureNullChild(childrenSkipCount2);
            } else if (virtualChildAt4.getVisibility() == 8) {
                childrenSkipCount2 += getChildrenSkipCount(virtualChildAt4, childrenSkipCount2);
            } else {
                if (hasDividerBeforeChildAt(childrenSkipCount2)) {
                    this.mTotalLength += this.mDividerHeight;
                }
                ud udVar3 = (ud) virtualChildAt4.getLayoutParams();
                float f9 = f8 + udVar3.weight;
                if (mode2 == 1073741824 && udVar3.height == 0 && udVar3.weight > 0.0f) {
                    int i36 = this.mTotalLength;
                    this.mTotalLength = Math.max(i36, udVar3.topMargin + i36 + udVar3.bottomMargin);
                    i12 = virtualChildCount;
                    z3 = z6;
                    f = f9;
                    view = virtualChildAt4;
                    z7 = true;
                    i14 = i20;
                    i13 = i22;
                    i15 = mode2;
                    i16 = i21;
                } else {
                    if (udVar3.height != 0 || udVar3.weight <= 0.0f) {
                        c = 0;
                    } else {
                        udVar3.height = -2;
                        c = 0;
                    }
                    if (f9 == 0.0f) {
                        int i37 = i22;
                        i11 = this.mTotalLength;
                        i10 = i37;
                    } else {
                        i10 = i22;
                        i11 = 0;
                    }
                    int i38 = iMax4;
                    f = f9;
                    i12 = virtualChildCount;
                    z3 = z6;
                    i13 = i10;
                    i14 = i20;
                    view = virtualChildAt4;
                    i15 = mode2;
                    i16 = i21;
                    measureChildBeforeLayout(view, childrenSkipCount2, i, 0, i2, i11);
                    if (c != 0) {
                        udVar3.height = 0;
                    }
                    int measuredHeight2 = view.getMeasuredHeight();
                    int i39 = this.mTotalLength;
                    this.mTotalLength = Math.max(i39, i39 + measuredHeight2 + udVar3.topMargin + udVar3.bottomMargin + getNextLocationOffset(view));
                    iMax4 = z3 ? Math.max(measuredHeight2, i38) : i38;
                }
                if (i19 >= 0 && i19 == childrenSkipCount2 + 1) {
                    this.mBaselineChildTop = this.mTotalLength;
                }
                if (childrenSkipCount2 < i19 && udVar3.weight > 0.0f) {
                    throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                }
                if (mode == 1073741824 || udVar3.width != -1) {
                    z4 = false;
                } else {
                    z4 = true;
                    z8 = true;
                }
                int i40 = udVar3.leftMargin + udVar3.rightMargin;
                int measuredWidth2 = view.getMeasuredWidth() + i40;
                iMax2 = Math.max(i16, measuredWidth2);
                i17 = iMax4;
                int iCombineMeasuredStates2 = View.combineMeasuredStates(i13, view.getMeasuredState());
                if (z9) {
                    i18 = iCombineMeasuredStates2;
                    if (udVar3.width == -1) {
                        z5 = true;
                        z9 = true;
                    }
                    if (z5 != z4) {
                        i40 = measuredWidth2;
                    }
                    if (udVar3.weight <= 0.0f) {
                        iMax3 = Math.max(i14, i40);
                    } else {
                        iMax5 = Math.max(iMax5, i40);
                        iMax3 = i14;
                    }
                    childrenSkipCount2 += getChildrenSkipCount(view, childrenSkipCount2);
                    f2 = f;
                    i22 = i18;
                    childrenSkipCount2++;
                    i20 = iMax3;
                    i21 = iMax2;
                    iMax4 = i17;
                    mode2 = i15;
                    z6 = z3;
                    virtualChildCount = i12;
                } else {
                    i18 = iCombineMeasuredStates2;
                }
                z5 = true;
                z9 = false;
                if (z5 != z4) {
                }
                if (udVar3.weight <= 0.0f) {
                }
                childrenSkipCount2 += getChildrenSkipCount(view, childrenSkipCount2);
                f2 = f;
                i22 = i18;
                childrenSkipCount2++;
                i20 = iMax3;
                i21 = iMax2;
                iMax4 = i17;
                mode2 = i15;
                z6 = z3;
                virtualChildCount = i12;
            }
            i17 = iMax4;
            i12 = virtualChildCount;
            i15 = mode2;
            z3 = z6;
            f2 = f8;
            iMax3 = i20;
            iMax2 = i21;
            childrenSkipCount2++;
            i20 = iMax3;
            i21 = iMax2;
            iMax4 = i17;
            mode2 = i15;
            z6 = z3;
            virtualChildCount = i12;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.mDivider == null) {
            return;
        }
        if (this.mOrientation == 1) {
            drawDividersVertical(canvas);
        } else {
            drawDividersHorizontal(canvas);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(ACCESSIBILITY_CLASS_NAME);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(ACCESSIBILITY_CLASS_NAME);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.mOrientation == 1) {
            layoutVertical(i, i2, i3, i4);
        } else {
            layoutHorizontal(i, i2, i3, i4);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.mOrientation == 1) {
            measureVertical(i, i2);
        } else {
            measureHorizontal(i, i2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setBaselineAligned(boolean z) {
        this.mBaselineAligned = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setBaselineAlignedChildIndex(int i) {
        if (i >= 0 && i < getChildCount()) {
            this.mBaselineAlignedChildIndex = i;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.mDivider) {
            return;
        }
        this.mDivider = drawable;
        if (drawable != null) {
            this.mDividerWidth = drawable.getIntrinsicWidth();
            this.mDividerHeight = drawable.getIntrinsicHeight();
        } else {
            this.mDividerWidth = 0;
            this.mDividerHeight = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setDividerPadding(int i) {
        this.mDividerPadding = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setGravity(int i) {
        if (this.mGravity != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.mGravity = i;
            requestLayout();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setHorizontalGravity(int i) {
        int i2 = this.mGravity;
        int i3 = i & 8388615;
        if ((i2 & 8388615) != i3) {
            this.mGravity = i3 | (i2 & (-8388616));
            requestLayout();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setMeasureWithLargestChildEnabled(boolean z) {
        this.mUseLargestChild = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setOrientation(int i) {
        if (this.mOrientation != i) {
            this.mOrientation = i;
            requestLayout();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setShowDividers(int i) {
        if (i != this.mShowDividers) {
            requestLayout();
        }
        this.mShowDividers = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setVerticalGravity(int i) {
        int i2 = this.mGravity;
        int i3 = i & 112;
        if ((i2 & 112) != i3) {
            this.mGravity = i3 | (i2 & NetError.ERR_SSL_VERSION_OR_CIPHER_MISMATCH);
            requestLayout();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setWeightSum(float f) {
        this.mWeightSum = Math.max(0.0f, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ue(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ue(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mBaselineAligned = true;
        this.mBaselineAlignedChildIndex = -1;
        this.mBaselineChildTop = 0;
        this.mGravity = 8388659;
        int[] iArr = kt.p;
        yx yxVarL = yx.l(context, attributeSet, iArr, i, 0);
        ley.o(this, context, iArr, attributeSet, yxVarL.b, i, 0);
        int iC = yxVarL.c(1, -1);
        if (iC >= 0) {
            setOrientation(iC);
        }
        int iC2 = yxVarL.c(0, -1);
        if (iC2 >= 0) {
            setGravity(iC2);
        }
        if (!yxVarL.p(2, true)) {
            setBaselineAligned(false);
        }
        this.mWeightSum = yxVarL.b.getFloat(4, -1.0f);
        this.mBaselineAlignedChildIndex = yxVarL.c(3, -1);
        this.mUseLargestChild = yxVarL.p(7, false);
        setDividerDrawable(yxVarL.h(5));
        this.mShowDividers = yxVarL.c(8, 0);
        this.mDividerPadding = yxVarL.b(6, 0);
        yxVarL.o();
    }

    /* JADX DEBUG: Method merged with bridge method: generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams; */
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public ud generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ud) {
            return new ud((ViewGroup.MarginLayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new ud((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new ud(layoutParams);
    }
}
