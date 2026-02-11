package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.car.app.model.Alert;
import defpackage.kqe;
import defpackage.krz;
import defpackage.ksa;
import defpackage.ksd;
import defpackage.kse;
import defpackage.ktc;
import defpackage.kte;
import defpackage.ktf;
import defpackage.kti;
import defpackage.ktp;
import defpackage.ktq;
import defpackage.ktr;
import defpackage.ktt;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: PG */
/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    final SparseArray a;
    public final ArrayList b;
    protected final ksa c;
    public int d;
    protected boolean e;
    public int f;
    public ktp g;
    final ktf h;
    private int i;
    private int j;
    private int k;
    private int l;
    private HashMap m;
    private final SparseArray n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ConstraintLayout(Context context) throws XmlPullParserException, IOException, NumberFormatException {
        super(context);
        this.a = new SparseArray();
        this.b = new ArrayList(4);
        this.c = new ksa();
        this.i = 0;
        this.d = 0;
        this.j = Alert.DURATION_SHOW_INDEFINITELY;
        this.k = Alert.DURATION_SHOW_INDEFINITELY;
        this.e = true;
        this.f = 257;
        this.g = null;
        this.l = -1;
        this.m = new HashMap();
        this.n = new SparseArray();
        this.h = new ktf(this, this);
        e(null, 0, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e(AttributeSet attributeSet, int i, int i2) throws XmlPullParserException, IOException, NumberFormatException {
        ksa ksaVar = this.c;
        ksaVar.aq = this;
        ksaVar.af(this.h);
        this.a.put(getId(), this);
        this.g = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, ktt.b, i, i2);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 16) {
                    this.i = typedArrayObtainStyledAttributes.getDimensionPixelOffset(16, this.i);
                } else if (index == 17) {
                    this.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(17, this.d);
                } else if (index == 14) {
                    this.j = typedArrayObtainStyledAttributes.getDimensionPixelOffset(14, this.j);
                } else if (index == 15) {
                    this.k = typedArrayObtainStyledAttributes.getDimensionPixelOffset(15, this.k);
                } else if (index == 113) {
                    this.f = typedArrayObtainStyledAttributes.getInt(113, this.f);
                } else if (index == 56) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(56, 0);
                    if (resourceId != 0) {
                        try {
                            kti.a(getContext(), resourceId, new SparseArray(), new SparseArray());
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(34, 0);
                    try {
                        ktp ktpVar = new ktp();
                        this.g = ktpVar;
                        ktpVar.j(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.g = null;
                    }
                    this.l = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.c.ag(this.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void f() {
        this.e = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g() throws IllegalAccessException, Resources.NotFoundException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i;
        int i2;
        krz krzVar;
        krz krzVar2;
        krz krzVar3;
        krz krzVar4;
        boolean z;
        krz krzVar5;
        ConstraintLayout constraintLayout = this;
        boolean zIsInEditMode = constraintLayout.isInEditMode();
        int childCount = constraintLayout.getChildCount();
        boolean z2 = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            krz krzVarGS = constraintLayout.gS(constraintLayout.getChildAt(i3));
            if (krzVarGS != null) {
                krzVarGS.u();
            }
        }
        if (zIsInEditMode) {
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = constraintLayout.getChildAt(i4);
                try {
                    String resourceName = constraintLayout.getResources().getResourceName(childAt.getId());
                    int id = childAt.getId();
                    Integer numValueOf = Integer.valueOf(id);
                    if (resourceName instanceof String) {
                        if (constraintLayout.m == null) {
                            constraintLayout.m = new HashMap();
                        }
                        int iIndexOf = resourceName.indexOf("/");
                        String strSubstring = iIndexOf != -1 ? resourceName.substring(iIndexOf + 1) : resourceName;
                        numValueOf.getClass();
                        constraintLayout.m.put(strSubstring, Integer.valueOf(id));
                    }
                    int iIndexOf2 = resourceName.indexOf(47);
                    if (iIndexOf2 != -1) {
                        resourceName = resourceName.substring(iIndexOf2 + 1);
                    }
                    int id2 = childAt.getId();
                    if (id2 == 0) {
                        krzVar5 = constraintLayout.c;
                    } else {
                        View viewFindViewById = (View) constraintLayout.a.get(id2);
                        if (viewFindViewById == null && (viewFindViewById = constraintLayout.findViewById(id2)) != null && viewFindViewById != constraintLayout && viewFindViewById.getParent() == constraintLayout) {
                            constraintLayout.onViewAdded(viewFindViewById);
                        }
                        krzVar5 = viewFindViewById == constraintLayout ? constraintLayout.c : viewFindViewById == null ? null : ((kte) viewFindViewById.getLayoutParams()).av;
                    }
                    krzVar5.as = resourceName;
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (constraintLayout.l != -1) {
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt2 = constraintLayout.getChildAt(i5);
                if (childAt2.getId() == constraintLayout.l && (childAt2 instanceof ktq)) {
                    throw null;
                }
            }
        }
        ktp ktpVar = constraintLayout.g;
        if (ktpVar != null) {
            ktpVar.n(constraintLayout);
        }
        ksa ksaVar = constraintLayout.c;
        ksaVar.ao();
        ArrayList arrayList = constraintLayout.b;
        int size = arrayList.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                ktc ktcVar = (ktc) arrayList.get(i6);
                if (ktcVar.isInEditMode()) {
                    ktcVar.h(ktcVar.f);
                }
                kse kseVar = ktcVar.i;
                if (kseVar != null) {
                    kseVar.aM = 0;
                    Arrays.fill(kseVar.aL, (Object) null);
                    for (int i7 = 0; i7 < ktcVar.d; i7++) {
                        int i8 = ktcVar.c[i7];
                        View viewA = constraintLayout.a(i8);
                        if (viewA == null) {
                            HashMap map = ktcVar.h;
                            String str = (String) map.get(Integer.valueOf(i8));
                            int iD = ktcVar.d(constraintLayout, str);
                            if (iD != 0) {
                                ktcVar.c[i7] = iD;
                                map.put(Integer.valueOf(iD), str);
                                viewA = constraintLayout.a(iD);
                            }
                        }
                        if (viewA != null) {
                            ktcVar.i.af(constraintLayout.gS(viewA));
                        }
                    }
                    ktcVar.i.ah();
                }
            }
        }
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt3 = constraintLayout.getChildAt(i9);
            if (childAt3 instanceof ktr) {
                throw null;
            }
        }
        SparseArray sparseArray = constraintLayout.n;
        sparseArray.clear();
        sparseArray.put(0, ksaVar);
        sparseArray.put(constraintLayout.getId(), ksaVar);
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt4 = constraintLayout.getChildAt(i10);
            sparseArray.put(childAt4.getId(), constraintLayout.gS(childAt4));
        }
        int i11 = 0;
        while (i11 < childCount) {
            View childAt5 = constraintLayout.getChildAt(i11);
            krz krzVarGS2 = constraintLayout.gS(childAt5);
            if (krzVarGS2 == null) {
                z = z2;
            } else {
                kte kteVar = (kte) childAt5.getLayoutParams();
                ksaVar.am(krzVarGS2);
                kteVar.a();
                kteVar.aw = z2;
                krzVarGS2.ar = childAt5.getVisibility();
                boolean z3 = kteVar.aj;
                krzVarGS2.aq = childAt5;
                if (childAt5 instanceof ktc) {
                    ((ktc) childAt5).c(krzVarGS2, ksaVar.e);
                }
                if (kteVar.ah) {
                    ksd ksdVar = (ksd) krzVarGS2;
                    int i12 = kteVar.as;
                    int i13 = kteVar.at;
                    float f = kteVar.au;
                    if (f != -1.0f) {
                        ksdVar.af(f);
                    } else if (i12 != -1) {
                        ksdVar.c(i12);
                    } else if (i13 != -1) {
                        ksdVar.ae(i13);
                    }
                    z = z2;
                } else {
                    int i14 = kteVar.al;
                    int i15 = kteVar.am;
                    int i16 = kteVar.an;
                    int i17 = kteVar.ao;
                    int i18 = kteVar.ap;
                    int i19 = kteVar.aq;
                    float f2 = kteVar.ar;
                    int i20 = kteVar.p;
                    if (i20 != -1) {
                        krz krzVar6 = (krz) sparseArray.get(i20);
                        if (krzVar6 != null) {
                            krzVarGS2.r(krzVar6, kteVar.r, kteVar.q);
                        }
                    } else {
                        if (i14 != -1) {
                            krz krzVar7 = (krz) sparseArray.get(i14);
                            if (krzVar7 != null) {
                                i2 = i19;
                                i = i17;
                                krzVarGS2.aa(2, krzVar7, 2, kteVar.leftMargin, i18);
                            } else {
                                i = i17;
                                i2 = i19;
                            }
                        } else {
                            i = i17;
                            i2 = i19;
                            if (i15 != -1 && (krzVar = (krz) sparseArray.get(i15)) != null) {
                                krzVarGS2.aa(2, krzVar, 4, kteVar.leftMargin, i18);
                            }
                        }
                        if (i16 != -1) {
                            krz krzVar8 = (krz) sparseArray.get(i16);
                            if (krzVar8 != null) {
                                krzVarGS2.aa(4, krzVar8, 2, kteVar.rightMargin, i2);
                            }
                        } else {
                            int i21 = i2;
                            if (i != -1 && (krzVar2 = (krz) sparseArray.get(i)) != null) {
                                krzVarGS2.aa(4, krzVar2, 4, kteVar.rightMargin, i21);
                            }
                        }
                        int i22 = kteVar.i;
                        if (i22 != -1) {
                            krz krzVar9 = (krz) sparseArray.get(i22);
                            if (krzVar9 != null) {
                                krzVarGS2.aa(3, krzVar9, 3, kteVar.topMargin, kteVar.x);
                            }
                        } else {
                            int i23 = kteVar.j;
                            if (i23 != -1 && (krzVar3 = (krz) sparseArray.get(i23)) != null) {
                                krzVarGS2.aa(3, krzVar3, 5, kteVar.topMargin, kteVar.x);
                            }
                        }
                        int i24 = kteVar.k;
                        if (i24 != -1) {
                            krz krzVar10 = (krz) sparseArray.get(i24);
                            if (krzVar10 != null) {
                                krzVarGS2.aa(5, krzVar10, 3, kteVar.bottomMargin, kteVar.z);
                            }
                        } else {
                            int i25 = kteVar.l;
                            if (i25 != -1 && (krzVar4 = (krz) sparseArray.get(i25)) != null) {
                                krzVarGS2.aa(5, krzVar4, 5, kteVar.bottomMargin, kteVar.z);
                            }
                        }
                        int i26 = kteVar.m;
                        if (i26 != -1) {
                            h(krzVarGS2, kteVar, sparseArray, i26, 6);
                        } else {
                            int i27 = kteVar.n;
                            if (i27 != -1) {
                                h(krzVarGS2, kteVar, sparseArray, i27, 3);
                            } else {
                                int i28 = kteVar.o;
                                if (i28 != -1) {
                                    h(krzVarGS2, kteVar, sparseArray, i28, 5);
                                }
                            }
                        }
                        if (f2 >= 0.0f) {
                            krzVarGS2.ao = f2;
                        }
                        float f3 = kteVar.H;
                        if (f3 >= 0.0f) {
                            krzVarGS2.ap = f3;
                        }
                    }
                    if (zIsInEditMode) {
                        int i29 = kteVar.X;
                        if (i29 != -1) {
                            int i30 = kteVar.Y;
                            krzVarGS2.aj = i29;
                            krzVarGS2.ak = i30;
                        } else if (kteVar.Y != -1) {
                            i29 = -1;
                            int i302 = kteVar.Y;
                            krzVarGS2.aj = i29;
                            krzVarGS2.ak = i302;
                        }
                    }
                    if (kteVar.ae) {
                        krzVarGS2.ab(1);
                        krzVarGS2.N(kteVar.width);
                        if (kteVar.width == -2) {
                            krzVarGS2.ab(2);
                        }
                    } else if (kteVar.width == -1) {
                        if (kteVar.aa) {
                            krzVarGS2.ab(3);
                        } else {
                            krzVarGS2.ab(4);
                        }
                        krzVarGS2.V(2).f = kteVar.leftMargin;
                        krzVarGS2.V(4).f = kteVar.rightMargin;
                    } else {
                        krzVarGS2.ab(3);
                        krzVarGS2.N(0);
                    }
                    if (kteVar.af) {
                        z = false;
                        krzVarGS2.ac(1);
                        krzVarGS2.C(kteVar.height);
                        if (kteVar.height == -2) {
                            krzVarGS2.ac(2);
                        }
                    } else if (kteVar.height == -1) {
                        if (kteVar.ab) {
                            krzVarGS2.ac(3);
                        } else {
                            krzVarGS2.ac(4);
                        }
                        krzVarGS2.V(3).f = kteVar.topMargin;
                        krzVarGS2.V(5).f = kteVar.bottomMargin;
                        z = false;
                    } else {
                        krzVarGS2.ac(3);
                        z = false;
                        krzVarGS2.C(0);
                    }
                    krzVarGS2.z(kteVar.I);
                    krzVarGS2.E(kteVar.L);
                    krzVarGS2.M(kteVar.M);
                    krzVarGS2.at = kteVar.N;
                    krzVarGS2.au = kteVar.O;
                    int i31 = kteVar.ad;
                    if (i31 >= 0 && i31 <= 3) {
                        krzVarGS2.B = i31;
                    }
                    krzVarGS2.D(kteVar.P, kteVar.R, kteVar.T, kteVar.V);
                    krzVarGS2.L(kteVar.Q, kteVar.S, kteVar.U, kteVar.W);
                }
            }
            i11++;
            z2 = z;
            constraintLayout = this;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(krz krzVar, kte kteVar, SparseArray sparseArray, int i, int i2) {
        View view = (View) this.a.get(i);
        krz krzVar2 = (krz) sparseArray.get(i);
        if (krzVar2 == null || view == null || !(view.getLayoutParams() instanceof kte)) {
            return;
        }
        kteVar.ag = true;
        if (i2 == 6) {
            kte kteVar2 = (kte) view.getLayoutParams();
            kteVar2.ag = true;
            kteVar2.av.P = true;
        }
        krzVar.V(6).n(krzVar2.V(i2), kteVar.D, kteVar.C, true);
        krzVar.P = true;
        krzVar.V(3).e();
        krzVar.V(5).e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final View a(int i) {
        return (View) this.a.get(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final boolean c() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && getLayoutDirection() == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    protected final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof kte;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object d(Object obj) {
        HashMap map;
        if ((obj instanceof String) && (map = this.m) != null && map.containsKey(obj)) {
            return this.m.get(obj);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    protected final void dispatchDraw(Canvas canvas) throws NumberFormatException {
        Object tag;
        int size;
        ArrayList arrayList = this.b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        int i6 = (int) ((i4 / 1920.0f) * height);
                        int i7 = (int) ((i3 / 1080.0f) * width);
                        float f = ((int) ((i5 / 1080.0f) * width)) + i7;
                        float f2 = i7;
                        float f3 = i6;
                        canvas.drawLine(f2, f3, f, f3, paint);
                        float f4 = i6 + ((int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height));
                        canvas.drawLine(f, f3, f, f4, paint);
                        canvas.drawLine(f, f4, f2, f4, paint);
                        canvas.drawLine(f2, f4, f2, f3, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f2, f3, f, f4, paint);
                        canvas.drawLine(f2, f4, f, f3, paint);
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void forceLayout() {
        f();
        super.forceLayout();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final krz gS(View view) {
        if (view == this) {
            return this.c;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof kte) {
            return ((kte) view.getLayoutParams()).av;
        }
        view.setLayoutParams(new kte(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof kte) {
            return ((kte) view.getLayoutParams()).av;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    protected /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new kte();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new kte(getContext(), attributeSet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            kte kteVar = (kte) childAt.getLayoutParams();
            krz krzVar = kteVar.av;
            if (childAt.getVisibility() != 8 || kteVar.ah || kteVar.ai) {
                boolean z2 = kteVar.aj;
                int iK = krzVar.k();
                int iL = krzVar.l();
                childAt.layout(iK, iL, krzVar.j() + iK, krzVar.h() + iL);
                if (childAt instanceof ktr) {
                    throw null;
                }
            } else {
                boolean z3 = kteVar.ak;
                if (!zIsInEditMode) {
                    continue;
                }
            }
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01e7  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onMeasure(int i, int i2) throws IllegalAccessException, Resources.NotFoundException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iMax;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int iMax2;
        int i8;
        int i9;
        boolean z;
        boolean z2;
        if (!this.e) {
            int childCount = getChildCount();
            int i10 = 0;
            while (true) {
                if (i10 >= childCount) {
                    break;
                }
                if (getChildAt(i10).isLayoutRequested()) {
                    this.e = true;
                    break;
                }
                i10++;
            }
        }
        ksa ksaVar = this.c;
        ksaVar.e = c();
        if (this.e) {
            this.e = false;
            int childCount2 = getChildCount();
            int i11 = 0;
            while (true) {
                if (i11 >= childCount2) {
                    break;
                }
                if (getChildAt(i11).isLayoutRequested()) {
                    g();
                    ksaVar.ah();
                    break;
                }
                i11++;
            }
        }
        kqe kqeVar = ksaVar.f;
        int i12 = this.f;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int iMax3 = Math.max(0, getPaddingTop());
        int iMax4 = Math.max(0, getPaddingBottom());
        int i13 = iMax3 + iMax4;
        int iMax5 = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax6 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        if (iMax6 > 0) {
            iMax5 = iMax6;
        }
        ktf ktfVar = this.h;
        ktfVar.b = iMax3;
        ktfVar.c = iMax4;
        ktfVar.d = iMax5;
        ktfVar.e = i13;
        ktfVar.f = i;
        ktfVar.g = i2;
        int iMax7 = Math.max(0, getPaddingStart());
        int iMax8 = Math.max(0, getPaddingEnd());
        if (iMax7 <= 0 && iMax8 <= 0) {
            iMax7 = Math.max(0, getPaddingLeft());
        } else if (c()) {
            iMax7 = iMax8;
        }
        int i14 = size - iMax5;
        int i15 = size2 - i13;
        int i16 = ktfVar.e;
        int i17 = ktfVar.d;
        int childCount3 = getChildCount();
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    i3 = i14;
                    i4 = i16;
                    i5 = 1;
                    iMax = 0;
                } else {
                    iMax = Math.min(this.j - i17, i14);
                    i3 = i14;
                    i4 = i16;
                    i5 = 1;
                }
                i6 = Integer.MIN_VALUE;
                if (mode2 == i6) {
                    if (mode2 != 0) {
                        if (mode2 != 1073741824) {
                            i7 = i12;
                            i8 = 1;
                            iMax2 = 0;
                        } else {
                            iMax2 = Math.min(this.k - i4, i15);
                            i7 = i12;
                            i8 = 1;
                        }
                    } else if (childCount3 == 0) {
                        i7 = i12;
                        iMax2 = Math.max(0, this.d);
                        i8 = 2;
                    } else {
                        iMax2 = 0;
                        i7 = i12;
                        i8 = 2;
                    }
                } else if (childCount3 == 0) {
                    iMax2 = Math.max(0, this.d);
                    i7 = i12;
                    i8 = 2;
                } else {
                    i7 = i12;
                    iMax2 = i15;
                    i8 = 2;
                }
                if (iMax == ksaVar.j() || iMax2 != ksaVar.h()) {
                    i9 = mode;
                    ksaVar.b.c = true;
                } else {
                    i9 = mode;
                }
                ksaVar.aj = 0;
                ksaVar.ak = 0;
                ksaVar.I(this.j - i17);
                ksaVar.H(this.k - i4);
                ksaVar.K(0);
                ksaVar.J(0);
                ksaVar.ab(i5);
                ksaVar.N(iMax);
                ksaVar.ac(i8);
                ksaVar.C(iMax2);
                ksaVar.K(this.i - i17);
                ksaVar.J(this.d - i4);
                ksaVar.ak(i7, i9, i3, mode2, i15, iMax7, iMax3);
                int iJ = ksaVar.j();
                int iH = ksaVar.h();
                z = ksaVar.aD;
                z2 = ksaVar.aE;
                int i18 = ktfVar.e;
                int iResolveSizeAndState = resolveSizeAndState(iJ + ktfVar.d, i, 0) & 16777215;
                int iResolveSizeAndState2 = resolveSizeAndState(iH + i18, i2, 0) & 16777215;
                int iMin = Math.min(this.j, iResolveSizeAndState);
                int iMin2 = Math.min(this.k, iResolveSizeAndState2);
                if (z) {
                    iMin |= 16777216;
                }
                if (z2) {
                    iMin2 |= 16777216;
                }
                setMeasuredDimension(iMin, iMin2);
            }
            if (childCount3 == 0) {
                childCount3 = 0;
                i3 = i14;
                i4 = i16;
                iMax = Math.max(0, this.i);
                i5 = 2;
                i6 = Integer.MIN_VALUE;
                if (mode2 == i6) {
                }
                if (iMax == ksaVar.j()) {
                    i9 = mode;
                    ksaVar.b.c = true;
                }
                ksaVar.aj = 0;
                ksaVar.ak = 0;
                ksaVar.I(this.j - i17);
                ksaVar.H(this.k - i4);
                ksaVar.K(0);
                ksaVar.J(0);
                ksaVar.ab(i5);
                ksaVar.N(iMax);
                ksaVar.ac(i8);
                ksaVar.C(iMax2);
                ksaVar.K(this.i - i17);
                ksaVar.J(this.d - i4);
                ksaVar.ak(i7, i9, i3, mode2, i15, iMax7, iMax3);
                int iJ2 = ksaVar.j();
                int iH2 = ksaVar.h();
                z = ksaVar.aD;
                z2 = ksaVar.aE;
                int i182 = ktfVar.e;
                int iResolveSizeAndState3 = resolveSizeAndState(iJ2 + ktfVar.d, i, 0) & 16777215;
                int iResolveSizeAndState22 = resolveSizeAndState(iH2 + i182, i2, 0) & 16777215;
                int iMin3 = Math.min(this.j, iResolveSizeAndState3);
                int iMin22 = Math.min(this.k, iResolveSizeAndState22);
                if (z) {
                }
                if (z2) {
                }
                setMeasuredDimension(iMin3, iMin22);
            }
            iMax = 0;
            i3 = i14;
        } else {
            if (childCount3 == 0) {
                i3 = i14;
                i4 = i16;
                iMax = Math.max(0, this.i);
                i5 = 2;
                i6 = Integer.MIN_VALUE;
                childCount3 = 0;
                if (mode2 == i6) {
                }
                if (iMax == ksaVar.j()) {
                }
                ksaVar.aj = 0;
                ksaVar.ak = 0;
                ksaVar.I(this.j - i17);
                ksaVar.H(this.k - i4);
                ksaVar.K(0);
                ksaVar.J(0);
                ksaVar.ab(i5);
                ksaVar.N(iMax);
                ksaVar.ac(i8);
                ksaVar.C(iMax2);
                ksaVar.K(this.i - i17);
                ksaVar.J(this.d - i4);
                ksaVar.ak(i7, i9, i3, mode2, i15, iMax7, iMax3);
                int iJ22 = ksaVar.j();
                int iH22 = ksaVar.h();
                z = ksaVar.aD;
                z2 = ksaVar.aE;
                int i1822 = ktfVar.e;
                int iResolveSizeAndState32 = resolveSizeAndState(iJ22 + ktfVar.d, i, 0) & 16777215;
                int iResolveSizeAndState222 = resolveSizeAndState(iH22 + i1822, i2, 0) & 16777215;
                int iMin32 = Math.min(this.j, iResolveSizeAndState32);
                int iMin222 = Math.min(this.k, iResolveSizeAndState222);
                if (z) {
                }
                if (z2) {
                }
                setMeasuredDimension(iMin32, iMin222);
            }
            iMax = i14;
            i3 = iMax;
        }
        i4 = i16;
        i5 = 2;
        i6 = Integer.MIN_VALUE;
        if (mode2 == i6) {
        }
        if (iMax == ksaVar.j()) {
        }
        ksaVar.aj = 0;
        ksaVar.ak = 0;
        ksaVar.I(this.j - i17);
        ksaVar.H(this.k - i4);
        ksaVar.K(0);
        ksaVar.J(0);
        ksaVar.ab(i5);
        ksaVar.N(iMax);
        ksaVar.ac(i8);
        ksaVar.C(iMax2);
        ksaVar.K(this.i - i17);
        ksaVar.J(this.d - i4);
        ksaVar.ak(i7, i9, i3, mode2, i15, iMax7, iMax3);
        int iJ222 = ksaVar.j();
        int iH222 = ksaVar.h();
        z = ksaVar.aD;
        z2 = ksaVar.aE;
        int i18222 = ktfVar.e;
        int iResolveSizeAndState322 = resolveSizeAndState(iJ222 + ktfVar.d, i, 0) & 16777215;
        int iResolveSizeAndState2222 = resolveSizeAndState(iH222 + i18222, i2, 0) & 16777215;
        int iMin322 = Math.min(this.j, iResolveSizeAndState322);
        int iMin2222 = Math.min(this.k, iResolveSizeAndState2222);
        if (z) {
        }
        if (z2) {
        }
        setMeasuredDimension(iMin322, iMin2222);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        boolean z = view instanceof Guideline;
        krz krzVarGS = gS(view);
        if (z && !(krzVarGS instanceof ksd)) {
            kte kteVar = (kte) view.getLayoutParams();
            kteVar.av = new ksd();
            kteVar.ah = true;
            ((ksd) kteVar.av).ag(kteVar.Z);
        }
        if (view instanceof ktc) {
            ktc ktcVar = (ktc) view;
            ktcVar.k();
            ((kte) view.getLayoutParams()).ai = true;
            ArrayList arrayList = this.b;
            if (!arrayList.contains(ktcVar)) {
                arrayList.add(ktcVar);
            }
        }
        this.a.put(view.getId(), view);
        this.e = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.a.remove(view.getId());
        this.c.an(gS(view));
        this.b.remove(view);
        this.e = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        f();
        super.requestLayout();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void setId(int i) {
        SparseArray sparseArray = this.a;
        sparseArray.remove(getId());
        super.setId(i);
        sparseArray.put(getId(), this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.ViewGroup
    protected final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new kte(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) throws XmlPullParserException, IOException, NumberFormatException {
        super(context, attributeSet);
        this.a = new SparseArray();
        this.b = new ArrayList(4);
        this.c = new ksa();
        this.i = 0;
        this.d = 0;
        this.j = Alert.DURATION_SHOW_INDEFINITELY;
        this.k = Alert.DURATION_SHOW_INDEFINITELY;
        this.e = true;
        this.f = 257;
        this.g = null;
        this.l = -1;
        this.m = new HashMap();
        this.n = new SparseArray();
        this.h = new ktf(this, this);
        e(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) throws XmlPullParserException, IOException, NumberFormatException {
        super(context, attributeSet, i);
        this.a = new SparseArray();
        this.b = new ArrayList(4);
        this.c = new ksa();
        this.i = 0;
        this.d = 0;
        this.j = Alert.DURATION_SHOW_INDEFINITELY;
        this.k = Alert.DURATION_SHOW_INDEFINITELY;
        this.e = true;
        this.f = 257;
        this.g = null;
        this.l = -1;
        this.m = new HashMap();
        this.n = new SparseArray();
        this.h = new ktf(this, this);
        e(attributeSet, i, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i, int i2) throws XmlPullParserException, IOException, NumberFormatException {
        super(context, attributeSet, i, i2);
        this.a = new SparseArray();
        this.b = new ArrayList(4);
        this.c = new ksa();
        this.i = 0;
        this.d = 0;
        this.j = Alert.DURATION_SHOW_INDEFINITELY;
        this.k = Alert.DURATION_SHOW_INDEFINITELY;
        this.e = true;
        this.f = 257;
        this.g = null;
        this.l = -1;
        this.m = new HashMap();
        this.n = new SparseArray();
        this.h = new ktf(this, this);
        e(attributeSet, i, i2);
    }
}
