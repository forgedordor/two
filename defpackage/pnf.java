package defpackage;

import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes.dex */
public class pnf extends pmx {
    private pmx[] A;
    int w;
    ArrayList v = new ArrayList();
    private boolean y = true;
    boolean x = false;
    private int z = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void S(pmx pmxVar) {
        this.v.add(pmxVar);
        pmxVar.h = this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void T(pmx[] pmxVarArr) {
        Arrays.fill(pmxVarArr, (Object) null);
        this.A = pmxVarArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final pmx[] U() {
        pmx[] pmxVarArr = this.A;
        this.A = null;
        if (pmxVarArr == null) {
            pmxVarArr = new pmx[this.v.size()];
        }
        return (pmx[]) this.v.toArray(pmxVarArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final void A(pmg pmgVar) {
        super.A(pmgVar);
        this.z |= 4;
        if (this.v != null) {
            for (int i = 0; i < this.v.size(); i++) {
                ((pmx) this.v.get(i)).A(pmgVar);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final boolean C() {
        for (int i = 0; i < this.v.size(); i++) {
            if (((pmx) this.v.get(i)).C()) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final /* bridge */ /* synthetic */ void G(View view) {
        for (int i = 0; i < this.v.size(); i++) {
            ((pmx) this.v.get(i)).G(view);
        }
        super.G(view);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final void H(Class cls) {
        for (int i = 0; i < this.v.size(); i++) {
            ((pmx) this.v.get(i)).H(cls);
        }
        super.H(cls);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final /* bridge */ /* synthetic */ void J(View view) {
        for (int i = 0; i < this.v.size(); i++) {
            ((pmx) this.v.get(i)).J(view);
        }
        super.J(view);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final void M() {
        this.z |= 2;
        int size = this.v.size();
        for (int i = 0; i < size; i++) {
            ((pmx) this.v.get(i)).M();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final /* synthetic */ void N(long j) {
        this.a = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void O(pmx pmxVar) {
        S(pmxVar);
        long j = this.b;
        if (j >= 0) {
            pmxVar.K(j);
        }
        if ((this.z & 1) != 0) {
            pmxVar.L(this.c);
        }
        if ((this.z & 2) != 0) {
            pmxVar.M();
        }
        if ((this.z & 4) != 0) {
            pmxVar.A(this.r);
        }
        if ((this.z & 8) != 0) {
            pmxVar.z(this.q);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: K(J)V */
    @Override // defpackage.pmx
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public final void K(long j) {
        ArrayList arrayList;
        this.b = j;
        if (this.b < 0 || (arrayList = this.v) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((pmx) this.v.get(i)).K(j);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void Q(int i) {
        this.y = i == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: L(Landroid/animation/TimeInterpolator;)V */
    @Override // defpackage.pmx
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void L(TimeInterpolator timeInterpolator) {
        this.z |= 1;
        ArrayList arrayList = this.v;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((pmx) this.v.get(i)).L(timeInterpolator);
            }
        }
        this.c = timeInterpolator;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final void b(pnh pnhVar) {
        if (E(pnhVar.b)) {
            ArrayList arrayList = this.v;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                pmx pmxVar = (pmx) arrayList.get(i);
                if (pmxVar.E(pnhVar.b)) {
                    pmxVar.b(pnhVar);
                    pnhVar.c.add(pmxVar);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final void c(pnh pnhVar) {
        if (E(pnhVar.b)) {
            ArrayList arrayList = this.v;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                pmx pmxVar = (pmx) arrayList.get(i);
                if (pmxVar.E(pnhVar.b)) {
                    pmxVar.c(pnhVar);
                    pnhVar.c.add(pmxVar);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final /* bridge */ /* synthetic */ Object clone() {
        return clone();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final boolean d() {
        int size = this.v.size();
        for (int i = 0; i < size; i++) {
            if (!((pmx) this.v.get(i)).d()) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int f() {
        return this.v.size();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final pmx g(int i) {
        if (i < 0 || i >= this.v.size()) {
            return null;
        }
        return (pmx) this.v.get(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    /* renamed from: i */
    public final pmx clone() {
        pnf pnfVar = (pnf) super.clone();
        pnfVar.v = new ArrayList();
        int size = this.v.size();
        for (int i = 0; i < size; i++) {
            pnfVar.S(((pmx) this.v.get(i)).clone());
        }
        return pnfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final String m(String str) {
        String strM = super.m(str);
        for (int i = 0; i < this.v.size(); i++) {
            strM = strM + "\n" + ((pmx) this.v.get(i)).m(str.concat("  "));
        }
        return strM;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    protected final void n() {
        super.n();
        pmx[] pmxVarArrU = U();
        int size = this.v.size();
        for (int i = 0; i < size; i++) {
            pmxVarArrU[i].n();
        }
        T(pmxVarArrU);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final void o(pnh pnhVar) {
        int size = this.v.size();
        for (int i = 0; i < size; i++) {
            ((pmx) this.v.get(i)).o(pnhVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // defpackage.pmx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(ViewGroup viewGroup, pni pniVar, pni pniVar2, ArrayList arrayList, ArrayList arrayList2) {
        long j;
        long j2 = this.a;
        int size = this.v.size();
        int i = 0;
        while (i < size) {
            pmx pmxVar = (pmx) this.v.get(i);
            if (j2 > 0) {
                if (this.y) {
                    j = pmxVar.a;
                    if (j <= 0) {
                        pmxVar.N(j + j2);
                    } else {
                        pmxVar.N(j2);
                    }
                } else if (i == 0) {
                    i = 0;
                    j = pmxVar.a;
                    if (j <= 0) {
                    }
                }
            }
            pmxVar.r(viewGroup, pniVar, pniVar2, arrayList, arrayList2);
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final void u(View view) {
        super.u(view);
        int size = this.v.size();
        for (int i = 0; i < size; i++) {
            ((pmx) this.v.get(i)).u(view);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final void v() {
        this.s = 0L;
        pnd pndVar = new pnd(this);
        for (int i = 0; i < this.v.size(); i++) {
            pmx pmxVar = (pmx) this.v.get(i);
            pmxVar.F(pndVar);
            pmxVar.v();
            long j = pmxVar.s;
            if (this.y) {
                this.s = Math.max(this.s, j);
            } else {
                long j2 = this.s;
                pmxVar.u = j2;
                this.s = j2 + j;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final void w(View view) {
        super.w(view);
        pmx[] pmxVarArrU = U();
        int size = this.v.size();
        for (int i = 0; i < size; i++) {
            pmxVarArrU[i].w(view);
        }
        T(pmxVarArrU);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    protected final void x() {
        if (this.v.isEmpty()) {
            B();
            s();
            return;
        }
        pne pneVar = new pne(this);
        ArrayList arrayList = this.v;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((pmx) arrayList.get(i)).F(pneVar);
        }
        this.w = this.v.size();
        if (this.y) {
            ArrayList arrayList2 = this.v;
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((pmx) arrayList2.get(i2)).x();
            }
            return;
        }
        for (int i3 = 1; i3 < this.v.size(); i3++) {
            ((pmx) this.v.get(i3 - 1)).F(new pnc((pmx) this.v.get(i3)));
        }
        pmx pmxVar = (pmx) this.v.get(0);
        if (pmxVar != null) {
            pmxVar.x();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.pmx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(long j, long j2) {
        long j3;
        long j4 = this.s;
        long j5 = 0;
        if (this.h != null) {
            if (j < 0 && j2 < 0) {
                return;
            }
            if (j > j4 && j2 > j4) {
                return;
            }
        }
        boolean z = j < j2;
        if ((j >= 0 && j2 < 0) || (j <= j4 && j2 > j4)) {
            this.n = false;
            super.t(this, pmw.a, z);
        }
        if (!this.y) {
            int size = 1;
            while (true) {
                if (size >= this.v.size()) {
                    size = this.v.size();
                    break;
                } else if (((pmx) this.v.get(size)).u > j2) {
                    break;
                } else {
                    size++;
                }
            }
            int i = size - 1;
            if (j < j2) {
                j3 = 0;
                while (i >= 0) {
                    pmx pmxVar = (pmx) this.v.get(i);
                    long j6 = pmxVar.u;
                    long j7 = j - j6;
                    pmxVar.y(j7, j2 - j6);
                    if (j7 >= 0) {
                        break;
                    } else {
                        i--;
                    }
                }
            } else {
                while (i < this.v.size()) {
                    pmx pmxVar2 = (pmx) this.v.get(i);
                    long j8 = pmxVar2.u;
                    j3 = j5;
                    long j9 = j - j8;
                    if (j9 < j3) {
                        break;
                    }
                    pmxVar2.y(j9, j2 - j8);
                    i++;
                    j5 = j3;
                }
            }
            if (this.h == null) {
                if ((j <= j4 || j2 > j4) && (j >= 0 || j2 < j3)) {
                    return;
                }
                if (j > j4) {
                    this.n = true;
                }
                super.t(this, pmw.b, z);
                return;
            }
            return;
        }
        for (int i2 = 0; i2 < this.v.size(); i2++) {
            ((pmx) this.v.get(i2)).y(j, j2);
        }
        j3 = j5;
        if (this.h == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final void z(pmm pmmVar) {
        this.q = pmmVar;
        this.z |= 8;
        int size = this.v.size();
        for (int i = 0; i < size; i++) {
            ((pmx) this.v.get(i)).z(pmmVar);
        }
    }
}
