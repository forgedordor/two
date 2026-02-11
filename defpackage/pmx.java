package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class pmx implements Cloneable {
    private static final Animator[] v = new Animator[0];
    private static final int[] w = {2, 1, 3, 4};
    private static final pmg x = new pmi();
    private static final ThreadLocal y = new ThreadLocal();
    private pmq[] B;
    public ArrayList j;
    public ArrayList k;
    public pmm q;
    long s;
    public pmo t;
    long u;
    private final String z = getClass().getName();
    public long a = -1;
    public long b = -1;
    public TimeInterpolator c = null;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    private ArrayList A = null;
    public pni f = new pni();
    public pni g = new pni();
    pnf h = null;
    public final int[] i = w;
    final ArrayList l = new ArrayList();
    private Animator[] C = v;
    int m = 0;
    private boolean D = false;
    boolean n = false;
    public pmx o = null;
    private ArrayList E = null;
    public ArrayList p = new ArrayList();
    public pmg r = x;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean O(pnh pnhVar, pnh pnhVar2, String str) {
        Map map = pnhVar2.a;
        Object obj = pnhVar.a.get(str);
        Object obj2 = map.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void f(pni pniVar, View view, pnh pnhVar) {
        pniVar.a.put(view, pnhVar);
        int id = view.getId();
        if (id >= 0) {
            SparseArray sparseArray = pniVar.b;
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        int[] iArr = ley.a;
        String strF = len.f(view);
        if (strF != null) {
            csq csqVar = pniVar.d;
            if (csqVar.containsKey(strF)) {
                csqVar.put(strF, null);
            } else {
                csqVar.put(strF, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                ctz ctzVar = pniVar.c;
                if (ctzVar.a(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    ctzVar.h(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) ctzVar.d(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    ctzVar.h(itemIdAtPosition, null);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.getId();
        ArrayList arrayList = this.A;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((Class) this.A.get(i)).isInstance(view)) {
                    return;
                }
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            pnh pnhVar = new pnh(view);
            if (z) {
                c(pnhVar);
            } else {
                b(pnhVar);
            }
            pnhVar.c.add(this);
            o(pnhVar);
            if (z) {
                f(this.f, view, pnhVar);
            } else {
                f(this.g, view, pnhVar);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), z);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static csq h() {
        ThreadLocal threadLocal = y;
        csq csqVar = (csq) threadLocal.get();
        if (csqVar != null) {
            return csqVar;
        }
        csq csqVar2 = new csq();
        threadLocal.set(csqVar2);
        return csqVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void A(pmg pmgVar) {
        if (pmgVar == null) {
            this.r = x;
        } else {
            this.r = pmgVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void B() {
        if (this.m == 0) {
            t(this, pmw.a, false);
            this.n = false;
        }
        this.m++;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean C() {
        return !this.l.isEmpty();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean D(pnh pnhVar, pnh pnhVar2) {
        if (pnhVar != null && pnhVar2 != null) {
            String[] strArrE = e();
            if (strArrE != null) {
                for (String str : strArrE) {
                    if (O(pnhVar, pnhVar2, str)) {
                        return true;
                    }
                }
                return false;
            }
            Iterator it = pnhVar.a.keySet().iterator();
            while (it.hasNext()) {
                if (O(pnhVar, pnhVar2, (String) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean E(View view) {
        int id = view.getId();
        ArrayList arrayList = this.A;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((Class) this.A.get(i)).isInstance(view)) {
                    return false;
                }
            }
        }
        ArrayList arrayList2 = this.d;
        return (arrayList2.size() == 0 && this.e.size() == 0) || arrayList2.contains(Integer.valueOf(id)) || this.e.contains(view);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void F(pmq pmqVar) {
        if (this.E == null) {
            this.E = new ArrayList();
        }
        this.E.add(pmqVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void G(View view) {
        this.e.add(view);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void H(Class cls) {
        ArrayList arrayList = this.A;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (!arrayList.contains(cls)) {
            arrayList.add(cls);
        }
        this.A = arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void I(pmq pmqVar) {
        pmx pmxVar;
        ArrayList arrayList = this.E;
        if (arrayList == null) {
            return;
        }
        if (!arrayList.remove(pmqVar) && (pmxVar = this.o) != null) {
            pmxVar.I(pmqVar);
        }
        if (this.E.size() == 0) {
            this.E = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void J(View view) {
        this.e.remove(view);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void K(long j) {
        this.b = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void L(TimeInterpolator timeInterpolator) {
        this.c = timeInterpolator;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void N(long j) {
        this.a = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Animator a(ViewGroup viewGroup, pnh pnhVar, pnh pnhVar2) {
        return null;
    }

    public abstract void b(pnh pnhVar);

    public abstract void c(pnh pnhVar);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean d() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String[] e() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    @Override // 
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public pmx clone() {
        try {
            pmx pmxVar = (pmx) super.clone();
            pmxVar.p = new ArrayList();
            pmxVar.f = new pni();
            pmxVar.g = new pni();
            pmxVar.j = null;
            pmxVar.k = null;
            pmxVar.t = null;
            pmxVar.o = this;
            pmxVar.E = null;
            return pmxVar;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final pmx j() {
        pnf pnfVar = this.h;
        return pnfVar != null ? pnfVar.j() : this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002d, code lost:
    
        if (r3 < 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x002f, code lost:
    
        if (r7 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0031, code lost:
    
        r6 = r5.k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0034, code lost:
    
        r6 = r5.j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003c, code lost:
    
        return (defpackage.pnh) r6.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x003d, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final pnh k(View view, boolean z) {
        pnf pnfVar = this.h;
        if (pnfVar != null) {
            return pnfVar.k(view, z);
        }
        ArrayList arrayList = z ? this.j : this.k;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            pnh pnhVar = (pnh) arrayList.get(i);
            if (pnhVar == null) {
                return null;
            }
            if (pnhVar.b == view) {
                break;
            }
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final pnh l(View view, boolean z) {
        pnf pnfVar = this.h;
        if (pnfVar != null) {
            return pnfVar.l(view, z);
        }
        return (pnh) (z ? this.f : this.g).a.get(view);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String m(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.b != -1) {
            sb.append("dur(");
            sb.append(this.b);
            sb.append(") ");
        }
        if (this.a != -1) {
            sb.append("dly(");
            sb.append(this.a);
            sb.append(") ");
        }
        if (this.c != null) {
            sb.append("interp(");
            sb.append(this.c);
            sb.append(") ");
        }
        ArrayList arrayList = this.d;
        if (arrayList.size() > 0 || this.e.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i));
                }
            }
            ArrayList arrayList2 = this.e;
            if (arrayList2.size() > 0) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i2));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void n() {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.C);
        this.C = v;
        while (true) {
            size--;
            if (size < 0) {
                this.C = animatorArr;
                t(this, pmw.c, false);
                return;
            } else {
                Animator animator = animatorArr[size];
                animatorArr[size] = null;
                animator.cancel();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void p(ViewGroup viewGroup, boolean z) {
        boolean z2;
        q(z);
        ArrayList arrayList = this.d;
        if (arrayList.size() <= 0 && this.e.size() <= 0) {
            g(viewGroup, z);
            return;
        }
        int i = 0;
        while (true) {
            boolean z3 = true;
            if (i >= arrayList.size()) {
                break;
            }
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i)).intValue());
            if (viewFindViewById != null) {
                pnh pnhVar = new pnh(viewFindViewById);
                if (z) {
                    c(pnhVar);
                } else {
                    b(pnhVar);
                    z3 = false;
                }
                pnhVar.c.add(this);
                o(pnhVar);
                if (z3) {
                    f(this.f, viewFindViewById, pnhVar);
                } else {
                    f(this.g, viewFindViewById, pnhVar);
                }
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i2 >= arrayList2.size()) {
                return;
            }
            View view = (View) arrayList2.get(i2);
            pnh pnhVar2 = new pnh(view);
            if (z) {
                c(pnhVar2);
                z2 = true;
            } else {
                b(pnhVar2);
                z2 = false;
            }
            pnhVar2.c.add(this);
            o(pnhVar2);
            if (z2) {
                f(this.f, view, pnhVar2);
            } else {
                f(this.g, view, pnhVar2);
            }
            i2++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void q(boolean z) {
        if (z) {
            this.f.a.clear();
            this.f.b.clear();
            this.f.c.g();
        } else {
            this.g.a.clear();
            this.g.b.clear();
            this.g.c.g();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void r(ViewGroup viewGroup, pni pniVar, pni pniVar2, ArrayList arrayList, ArrayList arrayList2) {
        Animator animator;
        View view;
        pnh pnhVar;
        pnh pnhVar2;
        csq csqVarH = h();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        pmo pmoVar = j().t;
        for (int i = 0; i < size; i++) {
            pnh pnhVar3 = (pnh) arrayList.get(i);
            pnh pnhVar4 = (pnh) arrayList2.get(i);
            if (pnhVar3 != null && !pnhVar3.c.contains(this)) {
                pnhVar3 = null;
            }
            if (pnhVar4 != null && !pnhVar4.c.contains(this)) {
                pnhVar4 = null;
            }
            if ((pnhVar3 != null || pnhVar4 != null) && (pnhVar3 == null || pnhVar4 == null || D(pnhVar3, pnhVar4))) {
                Animator animatorA = a(viewGroup, pnhVar3, pnhVar4);
                if (animatorA != null) {
                    if (pnhVar4 != null) {
                        view = pnhVar4.b;
                        String[] strArrE = e();
                        if (strArrE != null) {
                            pnh pnhVar5 = new pnh(view);
                            pnh pnhVar6 = (pnh) pniVar2.a.get(view);
                            animator = animatorA;
                            if (pnhVar6 != null) {
                                int i2 = 0;
                                while (i2 < strArrE.length) {
                                    Map map = pnhVar5.a;
                                    String[] strArr = strArrE;
                                    String str = strArr[i2];
                                    map.put(str, pnhVar6.a.get(str));
                                    i2++;
                                    strArrE = strArr;
                                }
                            }
                            int i3 = csqVarH.d;
                            int i4 = 0;
                            while (true) {
                                if (i4 >= i3) {
                                    pnhVar2 = pnhVar5;
                                    break;
                                }
                                pml pmlVar = (pml) csqVarH.get((Animator) csqVarH.d(i4));
                                pnh pnhVar7 = pmlVar.c;
                                if (pnhVar7 != null && pmlVar.a == view && pmlVar.b.equals(this.z) && pnhVar7.equals(pnhVar5)) {
                                    pnhVar2 = pnhVar5;
                                    animator = null;
                                    break;
                                }
                                i4++;
                            }
                        } else {
                            animator = animatorA;
                            pnhVar2 = null;
                        }
                        pnhVar = pnhVar2;
                    } else {
                        animator = animatorA;
                        view = pnhVar3.b;
                        pnhVar = null;
                    }
                    View view2 = view;
                    Animator animator2 = animator;
                    if (animator2 != null) {
                        pml pmlVar2 = new pml(view2, this.z, this, viewGroup.getWindowId(), pnhVar, animator2);
                        if (pmoVar != null) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.play(animator2);
                            animator2 = animatorSet;
                        }
                        csqVarH.put(animator2, pmlVar2);
                        this.p.add(animator2);
                    }
                }
            }
        }
        if (sparseIntArray.size() != 0) {
            for (int i5 = 0; i5 < sparseIntArray.size(); i5++) {
                pml pmlVar3 = (pml) csqVarH.get((Animator) this.p.get(sparseIntArray.keyAt(i5)));
                long jValueAt = sparseIntArray.valueAt(i5);
                Animator animator3 = pmlVar3.f;
                animator3.setStartDelay((jValueAt - Long.MAX_VALUE) + animator3.getStartDelay());
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void s() {
        int i = this.m - 1;
        this.m = i;
        if (i == 0) {
            t(this, pmw.b, false);
            for (int i2 = 0; i2 < this.f.c.b(); i2++) {
                View view = (View) this.f.c.e(i2);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i3 = 0; i3 < this.g.c.b(); i3++) {
                View view2 = (View) this.g.c.e(i3);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.n = true;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void t(pmx pmxVar, pmw pmwVar, boolean z) {
        pmx pmxVar2 = this.o;
        if (pmxVar2 != null) {
            pmxVar2.t(pmxVar, pmwVar, z);
        }
        ArrayList arrayList = this.E;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.E.size();
        pmq[] pmqVarArr = this.B;
        if (pmqVarArr == null) {
            pmqVarArr = new pmq[size];
        }
        this.B = null;
        pmq[] pmqVarArr2 = (pmq[]) this.E.toArray(pmqVarArr);
        for (int i = 0; i < size; i++) {
            pmwVar.a(pmqVarArr2[i], pmxVar);
            pmqVarArr2[i] = null;
        }
        this.B = pmqVarArr2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return m("");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void u(View view) {
        if (this.n) {
            return;
        }
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.C);
        this.C = v;
        while (true) {
            size--;
            if (size < 0) {
                this.C = animatorArr;
                t(this, pmw.d, false);
                this.D = true;
                return;
            } else {
                Animator animator = animatorArr[size];
                animatorArr[size] = null;
                animator.pause();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void v() {
        csq csqVarH = h();
        this.s = 0L;
        for (int i = 0; i < this.p.size(); i++) {
            Animator animator = (Animator) this.p.get(i);
            pml pmlVar = (pml) csqVarH.get(animator);
            if (animator != null && pmlVar != null) {
                long j = this.b;
                if (j >= 0) {
                    pmlVar.f.setDuration(j);
                }
                long j2 = this.a;
                if (j2 >= 0) {
                    Animator animator2 = pmlVar.f;
                    animator2.setStartDelay(j2 + animator2.getStartDelay());
                }
                TimeInterpolator timeInterpolator = this.c;
                if (timeInterpolator != null) {
                    pmlVar.f.setInterpolator(timeInterpolator);
                }
                this.l.add(animator);
                this.s = Math.max(this.s, animator.getTotalDuration());
            }
        }
        this.p.clear();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void w(View view) {
        if (this.D) {
            if (!this.n) {
                ArrayList arrayList = this.l;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.C);
                this.C = v;
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    Animator animator = animatorArr[size];
                    animatorArr[size] = null;
                    animator.resume();
                }
                this.C = animatorArr;
                t(this, pmw.e, false);
            }
            this.D = false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void x() {
        B();
        csq csqVarH = h();
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Animator animator = (Animator) arrayList.get(i);
            if (csqVarH.containsKey(animator)) {
                B();
                if (animator != null) {
                    animator.addListener(new pmj(this, csqVarH));
                    long j = this.b;
                    if (j >= 0) {
                        animator.setDuration(j);
                    }
                    long j2 = this.a;
                    if (j2 >= 0) {
                        animator.setStartDelay(j2 + animator.getStartDelay());
                    }
                    TimeInterpolator timeInterpolator = this.c;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new pmk(this));
                    animator.start();
                }
            }
        }
        this.p.clear();
        s();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void y(long j, long j2) {
        long j3 = this.s;
        boolean z = j < j2;
        if ((j2 < 0 && j >= 0) || (j2 > j3 && j <= j3)) {
            this.n = false;
            t(this, pmw.a, z);
        }
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.C);
        this.C = v;
        for (int i = 0; i < size; i++) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            ((AnimatorSet) animator).setCurrentPlayTime(Math.min(Math.max(0L, j), animator.getTotalDuration()));
        }
        this.C = animatorArr;
        if ((j <= j3 || j2 > j3) && (j >= 0 || j2 < 0)) {
            return;
        }
        if (j > j3) {
            this.n = true;
        }
        t(this, pmw.b, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void z(pmm pmmVar) {
        this.q = pmmVar;
    }

    public void M() {
    }

    public void o(pnh pnhVar) {
    }
}
