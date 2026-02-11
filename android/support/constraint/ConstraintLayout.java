package android.support.constraint;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.car.app.model.Alert;
import defpackage.au;
import defpackage.aw;
import defpackage.ax;
import defpackage.bh;
import defpackage.bi;
import defpackage.bj;
import defpackage.bm;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: PG */
/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    final SparseArray a;
    final bi b;
    public aw c;
    private final ArrayList d;
    private int e;
    private int f;
    private int g;
    private int h;
    private boolean i;
    private int j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ConstraintLayout(Context context) throws XmlPullParserException, Resources.NotFoundException, IOException {
        super(context);
        this.a = new SparseArray();
        this.d = new ArrayList(100);
        this.b = new bi();
        this.e = 0;
        this.f = 0;
        this.g = Alert.DURATION_SHOW_INDEFINITELY;
        this.h = Alert.DURATION_SHOW_INDEFINITELY;
        this.i = true;
        this.j = 2;
        this.c = null;
        d(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final bh b(int i) {
        View view;
        if (i == 0 || (view = (View) this.a.get(i)) == this) {
            return this.b;
        }
        if (view == null) {
            return null;
        }
        return ((au) view.getLayoutParams()).Y;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final bh c(View view) {
        if (view == this) {
            return this.b;
        }
        if (view == null) {
            return null;
        }
        return ((au) view.getLayoutParams()).Y;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void d(AttributeSet attributeSet) throws XmlPullParserException, Resources.NotFoundException, IOException {
        bi biVar = this.b;
        biVar.J = this;
        this.a.put(getId(), this);
        this.c = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, ax.a);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 16) {
                    this.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(16, this.e);
                } else if (index == 17) {
                    this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(17, this.f);
                } else if (index == 14) {
                    this.g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(14, this.g);
                } else if (index == 15) {
                    this.h = typedArrayObtainStyledAttributes.getDimensionPixelOffset(15, this.h);
                } else if (index == 113) {
                    this.j = typedArrayObtainStyledAttributes.getInt(113, this.j);
                } else if (index == 34) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(34, 0);
                    aw awVar = new aw();
                    this.c = awVar;
                    awVar.g(getContext(), resourceId);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        biVar.ai = this.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    protected final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof au;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void gZ() {
        this.b.D();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    protected /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new au(-2, -2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new au(getContext(), attributeSet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            au auVar = (au) childAt.getLayoutParams();
            if (childAt.getVisibility() != 8 || auVar.Q || zIsInEditMode) {
                bh bhVar = auVar.Y;
                int iB = bhVar.b();
                int iC = bhVar.c();
                childAt.layout(iB, iC, bhVar.h() + iB, bhVar.d() + iC);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x05b3  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onMeasure(int i, int i2) throws NumberFormatException {
        int i3;
        int i4;
        int i5;
        int i6;
        ArrayList arrayList;
        int i7;
        Object obj;
        boolean z;
        int baseline;
        int i8;
        boolean z2;
        int i9;
        int childMeasureSpec;
        boolean z3;
        int childMeasureSpec2;
        boolean z4;
        int measuredWidth;
        int baseline2;
        bi biVar;
        int i10;
        bh bhVar;
        bh bhVarB;
        bh bhVarB2;
        bh bhVarB3;
        bh bhVarB4;
        float f;
        int i11;
        int i12;
        float fAbs;
        bi biVar2 = this.b;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        biVar2.w = paddingLeft;
        biVar2.x = paddingTop;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingTop2 = getPaddingTop() + getPaddingBottom();
        int paddingLeft2 = getPaddingLeft() + getPaddingRight();
        getLayoutParams();
        int i13 = 0;
        if (mode == Integer.MIN_VALUE) {
            i3 = 2;
        } else if (mode != 0) {
            size = mode != 1073741824 ? 0 : Math.min(this.g, size) - paddingLeft2;
            i3 = 1;
        } else {
            size = 0;
            i3 = 2;
        }
        if (mode2 == Integer.MIN_VALUE) {
            i4 = 2;
        } else if (mode2 != 0) {
            size2 = mode2 != 1073741824 ? 0 : Math.min(this.h, size2) - paddingTop2;
            i4 = 1;
        } else {
            size2 = 0;
            i4 = 2;
        }
        biVar2.n(0);
        biVar2.m(0);
        biVar2.w(i3);
        biVar2.q(size);
        biVar2.x(i4);
        biVar2.k(size2);
        biVar2.n((this.e - getPaddingLeft()) - getPaddingRight());
        biVar2.m((this.f - getPaddingTop()) - getPaddingBottom());
        int i14 = -1;
        if (this.i) {
            this.i = false;
            int childCount = getChildCount();
            int i15 = 0;
            while (true) {
                if (i15 >= childCount) {
                    break;
                }
                if (getChildAt(i15).isLayoutRequested()) {
                    ArrayList arrayList2 = this.d;
                    arrayList2.clear();
                    aw awVar = this.c;
                    if (awVar != null) {
                        awVar.c(this);
                    }
                    int childCount2 = getChildCount();
                    ArrayList arrayList3 = biVar2.al;
                    arrayList3.clear();
                    int i16 = 0;
                    while (i16 < childCount2) {
                        View childAt = getChildAt(i16);
                        bh bhVarC = c(childAt);
                        if (bhVarC == null) {
                            biVar = biVar2;
                            i10 = paddingLeft;
                            i13 = 0;
                        } else {
                            au auVar = (au) childAt.getLayoutParams();
                            bhVarC.i();
                            bhVarC.K = childAt.getVisibility();
                            bhVarC.J = childAt;
                            arrayList3.add(bhVarC);
                            bh bhVar2 = bhVarC.r;
                            if (bhVar2 != null) {
                                ((bm) bhVar2).F(bhVarC);
                            }
                            bhVarC.r = biVar2;
                            if (!auVar.O || !auVar.N) {
                                arrayList2.add(bhVarC);
                            }
                            if (auVar.Q) {
                                bj bjVar = (bj) bhVarC;
                                int i17 = auVar.a;
                                if (i17 != i14 && i17 >= 0) {
                                    bjVar.af = -1.0f;
                                    bjVar.ag = i17;
                                    bjVar.ah = i14;
                                }
                                int i18 = auVar.b;
                                if (i18 != i14 && i18 >= 0) {
                                    bjVar.af = -1.0f;
                                    bjVar.ag = i14;
                                    bjVar.ah = i18;
                                }
                                float f2 = auVar.c;
                                if (f2 != -1.0f && f2 > -1.0f) {
                                    bjVar.af = f2;
                                    bjVar.ag = i14;
                                    bjVar.ah = i14;
                                }
                            } else if (auVar.R != i14 || auVar.S != i14 || auVar.T != i14 || auVar.U != i14 || auVar.h != i14 || auVar.i != i14 || auVar.j != i14 || auVar.k != i14 || auVar.l != i14 || auVar.K != i14 || auVar.L != i14 || auVar.width == i14 || auVar.height == i14) {
                                int i19 = auVar.R;
                                int i20 = auVar.S;
                                int i21 = auVar.T;
                                int i22 = auVar.U;
                                biVar = biVar2;
                                int i23 = auVar.V;
                                int i24 = auVar.W;
                                float f3 = auVar.X;
                                i10 = paddingLeft;
                                if (i19 != -1) {
                                    bh bhVarB5 = b(i19);
                                    if (bhVarB5 != null) {
                                        bhVar = bhVarC;
                                        bhVar.v(2, bhVarB5, 2, auVar.leftMargin, i23);
                                    } else {
                                        bhVar = bhVarC;
                                    }
                                } else {
                                    bhVar = bhVarC;
                                    if (i20 != -1 && (bhVarB = b(i20)) != null) {
                                        bhVar.v(2, bhVarB, 4, auVar.leftMargin, i23);
                                    }
                                }
                                if (i21 != -1) {
                                    bh bhVarB6 = b(i21);
                                    if (bhVarB6 != null) {
                                        bhVar.v(4, bhVarB6, 2, auVar.rightMargin, i24);
                                    }
                                } else if (i22 != -1 && (bhVarB2 = b(i22)) != null) {
                                    bhVar.v(4, bhVarB2, 4, auVar.rightMargin, i24);
                                }
                                int i25 = auVar.h;
                                if (i25 != -1) {
                                    bh bhVarB7 = b(i25);
                                    if (bhVarB7 != null) {
                                        bhVar.v(3, bhVarB7, 3, auVar.topMargin, auVar.r);
                                    }
                                } else {
                                    int i26 = auVar.i;
                                    if (i26 != -1 && (bhVarB3 = b(i26)) != null) {
                                        bhVar.v(3, bhVarB3, 5, auVar.topMargin, auVar.r);
                                    }
                                }
                                int i27 = auVar.j;
                                if (i27 != -1) {
                                    bh bhVarB8 = b(i27);
                                    if (bhVarB8 != null) {
                                        bhVar.v(5, bhVarB8, 3, auVar.bottomMargin, auVar.t);
                                    }
                                } else {
                                    int i28 = auVar.k;
                                    if (i28 != -1 && (bhVarB4 = b(i28)) != null) {
                                        bhVar.v(5, bhVarB4, 5, auVar.bottomMargin, auVar.t);
                                    }
                                }
                                bh bhVar3 = bhVar;
                                int i29 = auVar.l;
                                if (i29 != -1) {
                                    View view = (View) this.a.get(i29);
                                    bh bhVarB9 = b(auVar.l);
                                    if (bhVarB9 != null && view != null && (view.getLayoutParams() instanceof au)) {
                                        au auVar2 = (au) view.getLayoutParams();
                                        auVar.P = true;
                                        auVar2.P = true;
                                        bhVar3.u(6).d(bhVarB9.u(6), 0, -1, 2, 0, true);
                                        bhVar3.u(3).b();
                                        bhVar3.u(5).b();
                                    }
                                }
                                if (f3 >= 0.0f && f3 != 0.5f) {
                                    bhVar3.H = f3;
                                }
                                float f4 = auVar.x;
                                if (f4 >= 0.0f && f4 != 0.5f) {
                                    bhVar3.I = f4;
                                }
                                if (isInEditMode()) {
                                    int i30 = auVar.K;
                                    if (i30 != -1) {
                                        int i31 = auVar.L;
                                        bhVar3.w = i30;
                                        bhVar3.x = i31;
                                    } else if (auVar.L != -1) {
                                        i30 = -1;
                                        int i312 = auVar.L;
                                        bhVar3.w = i30;
                                        bhVar3.x = i312;
                                    }
                                }
                                if (auVar.N) {
                                    bhVar3.w(1);
                                    bhVar3.q(auVar.width);
                                } else if (auVar.width == -1) {
                                    bhVar3.w(4);
                                    bhVar3.u(2).c = auVar.leftMargin;
                                    bhVar3.u(4).c = auVar.rightMargin;
                                } else {
                                    bhVar3.w(3);
                                    bhVar3.q(0);
                                }
                                if (auVar.O) {
                                    bhVar3.x(1);
                                    bhVar3.k(auVar.height);
                                } else if (auVar.height == -1) {
                                    bhVar3.x(4);
                                    bhVar3.u(3).c = auVar.topMargin;
                                    bhVar3.u(5).c = auVar.bottomMargin;
                                } else {
                                    bhVar3.x(3);
                                    bhVar3.k(0);
                                }
                                String str = auVar.y;
                                if (str == null) {
                                    i13 = 0;
                                    bhVar3.Z = auVar.A;
                                    bhVar3.aa = auVar.B;
                                    bhVar3.V = auVar.C;
                                    bhVar3.W = auVar.D;
                                    int i32 = auVar.E;
                                    int i33 = auVar.G;
                                    int i34 = auVar.I;
                                    bhVar3.c = i32;
                                    bhVar3.e = i33;
                                    bhVar3.f = i34;
                                    int i35 = auVar.F;
                                    int i36 = auVar.H;
                                    int i37 = auVar.J;
                                    bhVar3.d = i35;
                                    bhVar3.g = i36;
                                    bhVar3.h = i37;
                                } else if (str.length() == 0) {
                                    bhVar3.u = 0.0f;
                                    i13 = 0;
                                    bhVar3.Z = auVar.A;
                                    bhVar3.aa = auVar.B;
                                    bhVar3.V = auVar.C;
                                    bhVar3.W = auVar.D;
                                    int i322 = auVar.E;
                                    int i332 = auVar.G;
                                    int i342 = auVar.I;
                                    bhVar3.c = i322;
                                    bhVar3.e = i332;
                                    bhVar3.f = i342;
                                    int i352 = auVar.F;
                                    int i362 = auVar.H;
                                    int i372 = auVar.J;
                                    bhVar3.d = i352;
                                    bhVar3.g = i362;
                                    bhVar3.h = i372;
                                } else {
                                    int length = str.length();
                                    int iIndexOf = str.indexOf(44);
                                    if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                                        f = 0.0f;
                                        i13 = 0;
                                        i11 = 0;
                                        i12 = -1;
                                    } else {
                                        i13 = 0;
                                        String strSubstring = str.substring(0, iIndexOf);
                                        f = 0.0f;
                                        i12 = strSubstring.equalsIgnoreCase("W") ? 0 : strSubstring.equalsIgnoreCase("H") ? 1 : -1;
                                        i11 = iIndexOf + 1;
                                    }
                                    int iIndexOf2 = str.indexOf(58);
                                    if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                                        String strSubstring2 = str.substring(i11);
                                        fAbs = strSubstring2.length() > 0 ? Float.parseFloat(strSubstring2) : f;
                                        if (fAbs > f) {
                                            bhVar3.u = fAbs;
                                            bhVar3.v = i12;
                                        }
                                        bhVar3.Z = auVar.A;
                                        bhVar3.aa = auVar.B;
                                        bhVar3.V = auVar.C;
                                        bhVar3.W = auVar.D;
                                        int i3222 = auVar.E;
                                        int i3322 = auVar.G;
                                        int i3422 = auVar.I;
                                        bhVar3.c = i3222;
                                        bhVar3.e = i3322;
                                        bhVar3.f = i3422;
                                        int i3522 = auVar.F;
                                        int i3622 = auVar.H;
                                        int i3722 = auVar.J;
                                        bhVar3.d = i3522;
                                        bhVar3.g = i3622;
                                        bhVar3.h = i3722;
                                    } else {
                                        String strSubstring3 = str.substring(i11, iIndexOf2);
                                        String strSubstring4 = str.substring(iIndexOf2 + 1);
                                        if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                                            try {
                                                float f5 = Float.parseFloat(strSubstring3);
                                                float f6 = Float.parseFloat(strSubstring4);
                                                if (f5 > f && f6 > f) {
                                                    fAbs = i12 == 1 ? Math.abs(f6 / f5) : Math.abs(f5 / f6);
                                                }
                                            } catch (NumberFormatException unused) {
                                            }
                                            if (fAbs > f) {
                                            }
                                            bhVar3.Z = auVar.A;
                                            bhVar3.aa = auVar.B;
                                            bhVar3.V = auVar.C;
                                            bhVar3.W = auVar.D;
                                            int i32222 = auVar.E;
                                            int i33222 = auVar.G;
                                            int i34222 = auVar.I;
                                            bhVar3.c = i32222;
                                            bhVar3.e = i33222;
                                            bhVar3.f = i34222;
                                            int i35222 = auVar.F;
                                            int i36222 = auVar.H;
                                            int i37222 = auVar.J;
                                            bhVar3.d = i35222;
                                            bhVar3.g = i36222;
                                            bhVar3.h = i37222;
                                        }
                                    }
                                }
                            }
                            biVar = biVar2;
                            i10 = paddingLeft;
                            i13 = 0;
                        }
                        i16++;
                        biVar2 = biVar;
                        paddingLeft = i10;
                        i14 = -1;
                    }
                } else {
                    i15++;
                    i14 = -1;
                }
            }
        }
        int i38 = paddingLeft;
        int paddingTop3 = getPaddingTop() + getPaddingBottom();
        int paddingLeft3 = getPaddingLeft() + getPaddingRight();
        int childCount3 = getChildCount();
        int i39 = i13;
        while (true) {
            i5 = 8;
            if (i39 >= childCount3) {
                break;
            }
            View childAt2 = getChildAt(i39);
            if (childAt2.getVisibility() != 8) {
                au auVar3 = (au) childAt2.getLayoutParams();
                bh bhVar4 = auVar3.Y;
                if (!auVar3.Q) {
                    int i40 = auVar3.width;
                    int measuredHeight = auVar3.height;
                    if (auVar3.N || auVar3.O) {
                        i8 = -1;
                        z2 = true;
                    } else {
                        z2 = true;
                        if (auVar3.E != 1) {
                            i8 = -1;
                            if (auVar3.width != -1 && (auVar3.O || (auVar3.F != 1 && auVar3.height != -1))) {
                                measuredWidth = i40;
                                z4 = false;
                                z3 = false;
                            }
                            bhVar4.q(measuredWidth);
                            bhVar4.k(measuredHeight);
                            if (z3) {
                                bhVar4.F = measuredWidth;
                            }
                            if (z4) {
                                bhVar4.G = measuredHeight;
                            }
                            if (!auVar3.P && (baseline2 = childAt2.getBaseline()) != -1) {
                                bhVar4.C = baseline2;
                            }
                        } else {
                            i8 = -1;
                        }
                    }
                    if (i40 == 0 || i40 == i8) {
                        i9 = -2;
                        childMeasureSpec = getChildMeasureSpec(i, paddingLeft3, -2);
                        z3 = z2;
                    } else {
                        childMeasureSpec = getChildMeasureSpec(i, paddingLeft3, i40);
                        i9 = -2;
                        z3 = false;
                    }
                    if (measuredHeight == 0 || measuredHeight == i8) {
                        childMeasureSpec2 = getChildMeasureSpec(i2, paddingTop3, i9);
                        z4 = z2;
                    } else {
                        childMeasureSpec2 = getChildMeasureSpec(i2, paddingTop3, measuredHeight);
                        z4 = false;
                    }
                    childAt2.measure(childMeasureSpec, childMeasureSpec2);
                    measuredWidth = childAt2.getMeasuredWidth();
                    measuredHeight = childAt2.getMeasuredHeight();
                    bhVar4.q(measuredWidth);
                    bhVar4.k(measuredHeight);
                    if (z3) {
                    }
                    if (z4) {
                    }
                    if (!auVar3.P) {
                    }
                }
            }
            i39++;
        }
        if (getChildCount() > 0) {
            gZ();
        }
        ArrayList arrayList4 = this.d;
        int size3 = arrayList4.size();
        int paddingBottom = paddingTop + getPaddingBottom();
        int paddingRight = i38 + getPaddingRight();
        if (size3 > 0) {
            bi biVar3 = this.b;
            int i41 = biVar3.ad;
            int i42 = biVar3.ae;
            int i43 = 0;
            int iCombineMeasuredStates = 0;
            boolean z5 = false;
            while (i43 < size3) {
                bh bhVar5 = (bh) arrayList4.get(i43);
                if ((bhVar5 instanceof bj) || (obj = bhVar5.J) == null) {
                    arrayList = arrayList4;
                    i7 = size3;
                } else {
                    View view2 = (View) obj;
                    if (view2.getVisibility() != i5) {
                        au auVar4 = (au) view2.getLayoutParams();
                        arrayList = arrayList4;
                        i7 = size3;
                        view2.measure(auVar4.width == -2 ? getChildMeasureSpec(i, paddingRight, auVar4.width) : View.MeasureSpec.makeMeasureSpec(bhVar5.h(), 1073741824), auVar4.height == -2 ? getChildMeasureSpec(i2, paddingBottom, auVar4.height) : View.MeasureSpec.makeMeasureSpec(bhVar5.d(), 1073741824));
                        int measuredWidth2 = view2.getMeasuredWidth();
                        int measuredHeight2 = view2.getMeasuredHeight();
                        if (measuredWidth2 != bhVar5.h()) {
                            bhVar5.q(measuredWidth2);
                            if (i41 == 2 && bhVar5.g() > biVar3.h()) {
                                biVar3.q(Math.max(this.e, bhVar5.g() + bhVar5.u(4).a()));
                            }
                            z5 = true;
                        }
                        if (measuredHeight2 != bhVar5.d()) {
                            bhVar5.k(measuredHeight2);
                            if (i42 == 2 && bhVar5.a() > biVar3.d()) {
                                biVar3.k(Math.max(this.f, bhVar5.a() + bhVar5.u(5).a()));
                            }
                            z5 = true;
                        }
                        if (!auVar4.P || (baseline = view2.getBaseline()) == -1 || baseline == bhVar5.C) {
                            z = z5;
                        } else {
                            bhVar5.C = baseline;
                            z = true;
                        }
                        iCombineMeasuredStates = combineMeasuredStates(iCombineMeasuredStates, view2.getMeasuredState());
                        z5 = z;
                    }
                }
                i43++;
                arrayList4 = arrayList;
                size3 = i7;
                i5 = 8;
            }
            if (z5) {
                gZ();
            }
            i6 = iCombineMeasuredStates;
        } else {
            i6 = 0;
        }
        bi biVar4 = this.b;
        int iH = biVar4.h() + paddingRight;
        int iD = biVar4.d() + paddingBottom;
        int iResolveSizeAndState = resolveSizeAndState(iH, i, i6);
        int iResolveSizeAndState2 = resolveSizeAndState(iD, i2, i6 << 16);
        int iMin = Math.min(this.g, iResolveSizeAndState) & 16777215;
        int iMin2 = Math.min(this.h, iResolveSizeAndState2) & 16777215;
        if (biVar4.aj) {
            iMin |= 16777216;
        }
        if (biVar4.ak) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        boolean z = view instanceof Guideline;
        bh bhVarC = c(view);
        if (z && !(bhVarC instanceof bj)) {
            au auVar = (au) view.getLayoutParams();
            auVar.Y = new bj();
            auVar.Q = true;
            ((bj) auVar.Y).A(auVar.M);
            bh bhVar = auVar.Y;
        }
        this.a.put(view.getId(), view);
        this.i = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.a.remove(view.getId());
        this.b.F(c(view));
        this.i = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        this.i = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void setId(int i) {
        SparseArray sparseArray = this.a;
        sparseArray.remove(getId());
        super.setId(i);
        sparseArray.put(getId(), this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.ViewGroup
    protected final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new au(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) throws XmlPullParserException, Resources.NotFoundException, IOException {
        super(context, attributeSet);
        this.a = new SparseArray();
        this.d = new ArrayList(100);
        this.b = new bi();
        this.e = 0;
        this.f = 0;
        this.g = Alert.DURATION_SHOW_INDEFINITELY;
        this.h = Alert.DURATION_SHOW_INDEFINITELY;
        this.i = true;
        this.j = 2;
        this.c = null;
        d(attributeSet);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) throws XmlPullParserException, Resources.NotFoundException, IOException {
        super(context, attributeSet, i);
        this.a = new SparseArray();
        this.d = new ArrayList(100);
        this.b = new bi();
        this.e = 0;
        this.f = 0;
        this.g = Alert.DURATION_SHOW_INDEFINITELY;
        this.h = Alert.DURATION_SHOW_INDEFINITELY;
        this.i = true;
        this.j = 2;
        this.c = null;
        d(attributeSet);
    }
}
