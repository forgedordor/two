package defpackage;

import android.os.Trace;
import com.android.vcard.VCardConfig;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.net.NetError;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hmw implements hml {
    public long A;
    public hxi B;
    public iwm C;
    private final Set D;
    private hpp F;
    private int G;
    private int H;
    private int I;
    private cuf K;
    private int M;
    private final hmu N;
    private final ArrayList O;
    private hlv P;
    private hso Q;
    private final ibk R;
    private ibh S;
    public final hlw a;
    public final hnb b;
    public final hra c;
    public final hsm d;
    public final hsm e;
    public final hnq f;
    public int[] g;
    public boolean h;
    public boolean i;
    public cuh k;
    public boolean l;
    public boolean n;
    public int p;
    public boolean q;
    public boolean r;
    public hqz s;
    public hra t;
    public hre u;
    public boolean v;
    public hsm w;
    public final hsn x;
    public final fcyh y;
    public boolean z;
    private final ArrayList E = new ArrayList();
    private final hog J = new hog();
    public final List j = new ArrayList();
    private final hog L = new hog();
    private hxi T = hxi.d;
    public final hog m = new hog();
    public int o = -1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hmw(hlw hlwVar, hnb hnbVar, hra hraVar, Set set, hsm hsmVar, hsm hsmVar2, hnq hnqVar) {
        this.a = hlwVar;
        this.b = hnbVar;
        this.c = hraVar;
        this.D = set;
        this.d = hsmVar;
        this.e = hsmVar2;
        this.f = hnqVar;
        this.q = hnbVar.s() || hnbVar.q();
        this.N = new hmu(this);
        this.O = new ArrayList();
        hqz hqzVarC = hraVar.c();
        hqzVarC.r();
        this.s = hqzVarC;
        hra hraVar2 = new hra();
        if (hnbVar.s()) {
            hraVar2.f();
        }
        if (hnbVar.q()) {
            hraVar2.e();
        }
        this.t = hraVar2;
        hre hreVarD = hraVar2.d();
        hreVarD.A(true);
        this.u = hreVarD;
        this.x = new hsn(this, hsmVar);
        hqz hqzVarC2 = this.t.c();
        try {
            hlv hlvVarG = hqzVarC2.g(0);
            hqzVarC2.r();
            this.P = hlvVarG;
            this.Q = new hso();
            this.R = new ibk(this);
            fcyh fcyhVarD = hnbVar.d();
            fcyh fcyhVarQ = Q();
            this.y = fcyhVarD.plus(fcyhVarQ == null ? fcyi.a : fcyhVarQ);
        } catch (Throwable th) {
            hqzVarC2.r();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void aA(hmw hmwVar, List list, int i) {
        int iC = hmwVar.s.c(i) + i;
        int iC2 = i + 1;
        while (iC2 < iC) {
            if (hmwVar.s.y(iC2)) {
                how howVarAr = ar(hmwVar, iC2);
                if (howVarAr != null) {
                    list.add(howVarAr);
                }
            } else if (hmwVar.s.w(iC2)) {
                aA(hmwVar, list, iC2);
            }
            iC2 += hmwVar.s.c(iC2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aB() {
        hqz hqzVar = this.s;
        int i = hqzVar.h;
        this.H = i >= 0 ? hqzVar.b[(i * 5) + 1] & 67108863 : 0;
        hqzVar.u();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aC(int i) {
        ad(i, null, 0, null);
    }

    /* JADX DEBUG: Class process forced to load method for inline: hsn.n(hsn):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aD(boolean z, Object obj) {
        if (z) {
            hqz hqzVar = this.s;
            if (hqzVar.i <= 0) {
                if ((hqzVar.b[(hqzVar.f * 5) + 1] & 1073741824) == 0) {
                    hpq.a("Expected a node group");
                }
                hqzVar.v();
                return;
            }
            return;
        }
        if (obj != null && this.s.h() != obj) {
            hsn hsnVar = this.x;
            hsnVar.j(false);
            huf hufVar = hsnVar.a.a;
            hufVar.c(htt.a);
            hue.a(hufVar, 0, obj);
        }
        this.s.v();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aE(int i, int i2) {
        int iO = O(i);
        if (iO != i2) {
            ArrayList arrayList = this.E;
            int size = arrayList.size() - 1;
            while (i != -1) {
                int iO2 = O(i) + (i2 - iO);
                ah(i, iO2);
                int i3 = size;
                while (true) {
                    if (i3 < 0) {
                        break;
                    }
                    int i4 = i3 - 1;
                    hpp hppVar = (hpp) arrayList.get(i3);
                    if (hppVar != null && hppVar.d(i, iO2)) {
                        size = i4;
                        break;
                    }
                    i3 = i4;
                }
                if (i < 0) {
                    i = this.s.h;
                } else if (this.s.B(i)) {
                    return;
                } else {
                    i = this.s.e(i);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aF(Object obj) {
        R();
        ai(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aG() {
        if (!this.i) {
            hmz.j("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.i = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aH() {
        if (this.i) {
            hmz.j("A call to createNode(), emitNode() or useNode() expected");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final hxi aI(int i) {
        hxi hxiVar;
        if (this.z && this.v) {
            int iL = this.u.s;
            while (iL > 0) {
                if (this.u.i(iL) == 202 && fdbq.f(this.u.v(iL), hmz.c)) {
                    Object objU = this.u.u(iL);
                    objU.getClass();
                    hxi hxiVar2 = (hxi) objU;
                    this.B = hxiVar2;
                    return hxiVar2;
                }
                iL = this.u.l(iL);
            }
        }
        if (this.s.c > 0) {
            while (i > 0) {
                if (this.s.b(i) == 202 && fdbq.f(this.s.m(i), hmz.c)) {
                    cuh cuhVar = this.k;
                    if (cuhVar == null || (hxiVar = (hxi) cuhVar.a(i)) == null) {
                        Object objJ = this.s.j(i);
                        objJ.getClass();
                        hxiVar = (hxi) objJ;
                    }
                    this.B = hxiVar;
                    return hxiVar;
                }
                i = this.s.e(i);
            }
        }
        hxi hxiVar3 = this.T;
        this.B = hxiVar3;
        return hxiVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final int aJ(int i) {
        return (-2) - i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int ap(int i) {
        int iE = this.s.e(i) + 1;
        int i2 = 0;
        while (iE < i) {
            if (!this.s.z(iE)) {
                i2++;
            }
            iE += this.s.c(iE);
        }
        return i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final int aq(hmw hmwVar, int i, int i2, boolean z, int i3) {
        hqz hqzVar = hmwVar.s;
        if (!hqzVar.y(i2)) {
            if (!hqzVar.w(i2)) {
                if (hqzVar.B(i2)) {
                    return 1;
                }
                return hqzVar.d(i2);
            }
            int iC = hqzVar.c(i2) + i2;
            int iAq = 0;
            for (int iC2 = i2 + 1; iC2 < iC; iC2 += hqzVar.c(iC2)) {
                boolean zB = hqzVar.B(iC2);
                if (zB) {
                    hsn hsnVar = hmwVar.x;
                    hsnVar.i();
                    hsnVar.d(hqzVar.o(iC2));
                }
                iAq += aq(hmwVar, i, iC2, zB || z, zB ? 0 : i3 + iAq);
                if (zB) {
                    hsn hsnVar2 = hmwVar.x;
                    hsnVar2.i();
                    hsnVar2.f();
                }
            }
            if (hqzVar.B(i2)) {
                return 1;
            }
            return iAq;
        }
        int iB = hqzVar.b(i2);
        Object objM = hqzVar.m(i2);
        if (iB == 126665345) {
            if (objM instanceof hot) {
                how howVarAr = ar(hmwVar, i2);
                if (howVarAr != null) {
                    hnb hnbVar = hmwVar.b;
                    hnbVar.f(howVarAr);
                    hsn hsnVar3 = hmwVar.x;
                    hsnVar3.k();
                    hnq hnqVar = hmwVar.f;
                    huf hufVar = hsnVar3.a.a;
                    hufVar.c(htj.a);
                    hue.c(hufVar, hnqVar, hnbVar, howVarAr);
                }
                if (!z || i2 == i) {
                    return hqzVar.d(i2);
                }
                hsn hsnVar4 = hmwVar.x;
                hsnVar4.i();
                hsnVar4.g();
                int iD = hsnVar4.a().B(i2) ? 1 : hsnVar4.a().d(i2);
                if (iD <= 0) {
                    return 0;
                }
                hsnVar4.l(i3, iD);
                return 0;
            }
        } else if (iB == 206 && fdbq.f(objM, hmz.e)) {
            Object objL = hqzVar.l(i2, 0);
            hms hmsVar = objL instanceof hms ? (hms) objL : null;
            if (hmsVar != null) {
                for (hmw hmwVar2 : hmsVar.a.a) {
                    hra hraVar = hmwVar2.c;
                    if (hraVar.b > 0 && (hraVar.a[1] & VCardConfig.FLAG_APPEND_TYPE_PARAM) != 0) {
                        hnq hnqVar2 = hmwVar2.f;
                        synchronized (((hne) hnqVar2).b) {
                            Object andSet = ((hne) hnqVar2).a.getAndSet(fcvq.a);
                            if (!fdbq.f(andSet, hnf.a) && andSet != null) {
                                if (andSet instanceof Set) {
                                    ((hne) hnqVar2).h((Set) andSet, false);
                                } else {
                                    if (!(andSet instanceof Object[])) {
                                        AtomicReference atomicReference = ((hne) hnqVar2).a;
                                        Objects.toString(atomicReference);
                                        hmz.h("corrupt pendingModifications drain: ".concat(atomicReference.toString()));
                                        throw new fcta();
                                    }
                                    for (Set set : (Set[]) andSet) {
                                        ((hne) hnqVar2).h(set, false);
                                    }
                                }
                            }
                            cuz cuzVarF = ((hne) hnqVar2).f();
                            try {
                                ((hne) hnqVar2).k.ag(cuzVarF);
                            } catch (Throwable th) {
                                ((hne) hnqVar2).g = cuzVarF;
                                throw th;
                            }
                        }
                        hsm hsmVar = new hsm();
                        hmwVar2.w = hsmVar;
                        hqz hqzVarC = hraVar.c();
                        try {
                            hmwVar2.s = hqzVarC;
                            hsn hsnVar5 = hmwVar2.x;
                            hsm hsmVar2 = hsnVar5.a;
                            try {
                                hsnVar5.a = hsmVar;
                                hmwVar2.az(0);
                                hsnVar5.g();
                                if (hsnVar5.b) {
                                    hsnVar5.m();
                                    hsnVar5.b();
                                }
                            } finally {
                            }
                        } finally {
                            hqzVarC.r();
                        }
                    }
                    hmwVar.b.m(hmwVar2.f);
                }
            }
            return hqzVar.d(i2);
        }
        if (hqzVar.B(i2)) {
            return 1;
        }
        return hqzVar.d(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final how ar(hmw hmwVar, int i) {
        ArrayList arrayList;
        int iB = hmwVar.s.b(i);
        Object objM = hmwVar.s.m(i);
        if (iB != 126665345 || !(objM instanceof hot)) {
            return null;
        }
        if (hmwVar.s.w(i)) {
            ArrayList arrayList2 = new ArrayList();
            aA(hmwVar, arrayList2, i);
            arrayList = arrayList2.isEmpty() ? null : arrayList2;
        }
        Object objM2 = hmwVar.s.m(i);
        objM2.getClass();
        hot hotVar = (hot) objM2;
        Object objL = hmwVar.s.l(i, 0);
        hlv hlvVarG = hmwVar.s.g(i);
        int iC = hmwVar.s.c(i) + i;
        ArrayList arrayList3 = new ArrayList();
        List list = hmwVar.j;
        for (int iC2 = hmz.c(list, i); iC2 < list.size(); iC2++) {
            hoh hohVar = (hoh) list.get(iC2);
            if (hohVar.b >= iC) {
                break;
            }
            arrayList3.add(new fcti(hohVar.a, hohVar.c));
        }
        return new how(hotVar, objL, hmwVar.f, hmwVar.c, hlvVarG, arrayList3, hmwVar.aI(i), arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void as(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        as(this.s.e(i), i2);
        if (this.s.B(i)) {
            this.x.d(this.s.o(i));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void at() {
        if (this.u.t) {
            hre hreVarD = this.t.d();
            this.u = hreVarD;
            hreVarD.K();
            this.v = false;
            this.B = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void au(boolean z, hpp hppVar) {
        this.E.add(this.F);
        this.F = hppVar;
        hog hogVar = this.J;
        hogVar.d(this.H);
        hogVar.d(this.I);
        hogVar.d(this.G);
        if (z) {
            this.G = 0;
        }
        this.H = 0;
        this.I = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void av() {
        hra hraVar = new hra();
        if (this.q) {
            hraVar.f();
        }
        if (this.b.q()) {
            hraVar.e();
        }
        this.t = hraVar;
        hre hreVarD = hraVar.d();
        hreVarD.A(true);
        this.u = hreVarD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0060, code lost:
    
        if (defpackage.hpx.p((defpackage.hnu) r12, r5) == false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:134:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02e1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void aw() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        hoh hohVar;
        long j;
        int i6;
        long j2;
        int i7;
        int i8;
        long j3;
        boolean z;
        cuq cuqVar;
        int i9;
        int i10;
        int iE;
        int iE2;
        hoh hohVar2;
        boolean z2;
        fdat fdatVar;
        long jRotateLeft;
        int iHashCode;
        boolean z3 = this.r;
        this.r = true;
        hqz hqzVar = this.s;
        int i11 = hqzVar.h;
        int iC = hqzVar.c(i11) + i11;
        int i12 = this.G;
        long j4 = this.A;
        int i13 = this.H;
        int i14 = this.I;
        int i15 = this.s.f;
        List list = this.j;
        hoh hohVarE = hmz.e(list, i15, iC);
        int i16 = i11;
        boolean z4 = false;
        while (hohVarE != null) {
            int i17 = hohVarE.b;
            hmz.f(list, i17);
            Object obj = hohVarE.c;
            if (obj == null) {
                i2 = iC;
                i3 = i11;
                i = i12;
            } else {
                hpx hpxVar = hohVarE.a;
                i = i12;
                cuz cuzVar = hpxVar.g;
                if (cuzVar != null) {
                    i4 = i13;
                    if (!(obj instanceof hnu)) {
                        int i18 = 8;
                        if (obj instanceof cvr) {
                            cvr cvrVar = (cvr) obj;
                            if (cvrVar.l()) {
                                Object[] objArr = cvrVar.b;
                                long[] jArr = cvrVar.a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    i5 = i14;
                                    hohVar = hohVarE;
                                    int i19 = 0;
                                    while (true) {
                                        long j5 = jArr[i19];
                                        j = j4;
                                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i20 = 8 - ((~(i19 - length)) >>> 31);
                                            int i21 = 0;
                                            while (i21 < i20) {
                                                if ((j5 & 255) < 128) {
                                                    i6 = i21;
                                                    Object obj2 = objArr[(i19 << 3) + i21];
                                                    j2 = j5;
                                                    if (!(obj2 instanceof hnu) || hpx.p((hnu) obj2, cuzVar)) {
                                                        break;
                                                    }
                                                } else {
                                                    i6 = i21;
                                                    j2 = j5;
                                                }
                                                j5 = j2 >> i18;
                                                i21 = i6 + 1;
                                            }
                                            if (i20 != i18) {
                                                break;
                                            }
                                            if (i19 == length) {
                                                break;
                                            }
                                            i19++;
                                            j4 = j;
                                            i18 = 8;
                                        }
                                    }
                                    i2 = iC;
                                    i3 = i11;
                                    this.s.t(i17);
                                    i10 = this.s.f;
                                    i8 = i3;
                                    ay(i16, i10, i8);
                                    iE = this.s.e(i10);
                                    while (iE != i8 && !this.s.B(iE)) {
                                        iE = this.s.e(iE);
                                    }
                                    int iO = true != this.s.B(iE) ? i : 0;
                                    if (iE != i10) {
                                        int iO2 = (O(iE) - this.s.d(i10)) + iO;
                                        while (iO < iO2 && iE != i17) {
                                            iE++;
                                            while (iE < i17) {
                                                int iC2 = this.s.c(iE) + iE;
                                                if (i17 >= iC2) {
                                                    iO += this.s.B(iE) ? 1 : O(iE);
                                                    iE = iC2;
                                                }
                                            }
                                            break;
                                        }
                                    }
                                    this.G = iO;
                                    this.I = ap(i10);
                                    iE2 = this.s.e(i10);
                                    int i22 = 3;
                                    long jRotateLeft2 = 0;
                                    int i23 = 0;
                                    while (iE2 >= 0) {
                                        if (iE2 == i8) {
                                            j3 = j;
                                            jRotateLeft = Long.rotateLeft(j3, i23);
                                        } else {
                                            j3 = j;
                                            hqz hqzVar2 = this.s;
                                            if (hqzVar2.z(iE2)) {
                                                Object objM = hqzVar2.m(iE2);
                                                iHashCode = objM != null ? objM instanceof Enum ? ((Enum) objM).ordinal() : objM instanceof hot ? 126665345 : objM.hashCode() : 0;
                                            } else {
                                                int iB = hqzVar2.b(iE2);
                                                if (iB == 207) {
                                                    Object objJ = hqzVar2.j(iE2);
                                                    iHashCode = (objJ == null || fdbq.f(objJ, hmk.a)) ? 207 : objJ.hashCode();
                                                } else {
                                                    iHashCode = iB;
                                                }
                                            }
                                            if (iHashCode == 126665345) {
                                                jRotateLeft = Long.rotateLeft(126665345L, i23);
                                            } else {
                                                jRotateLeft2 = (jRotateLeft2 ^ Long.rotateLeft(iHashCode, i22)) ^ Long.rotateLeft(this.s.z(iE2) ? 0 : ap(iE2), i23);
                                                iE2 = this.s.e(iE2);
                                                i23 = (i23 + 6) % 64;
                                                i22 = (i22 + 6) % 64;
                                                j = j3;
                                            }
                                        }
                                        jRotateLeft2 ^= jRotateLeft;
                                        break;
                                    }
                                    j3 = j;
                                    this.A = jRotateLeft2;
                                    this.B = null;
                                    if (this.n) {
                                        hohVar2 = hohVar;
                                    } else {
                                        hohVar2 = hohVar;
                                        z2 = hohVar2.a.i();
                                        z = true;
                                        if (z2) {
                                            this.n = true;
                                        }
                                        fdatVar = hohVar2.a.d;
                                        if (fdatVar != null) {
                                            throw new IllegalStateException("Invalid restart scope");
                                        }
                                        fdatVar.a(this, 1);
                                        if (z2) {
                                            this.n = false;
                                        }
                                        this.B = null;
                                        hqz hqzVar3 = this.s;
                                        int iA = hrc.a(hqzVar3.b, i8) + i8;
                                        int i24 = hqzVar3.f;
                                        if (i24 < i8 || i24 > iA) {
                                            hmz.j(a.s(i24, i8, "Index ", " is not a parent of "));
                                        }
                                        hqzVar3.h = i8;
                                        hqzVar3.g = iA;
                                        hqzVar3.j = 0;
                                        hqzVar3.k = 0;
                                        i16 = i10;
                                        z4 = true;
                                    }
                                    z = true;
                                    if (z2) {
                                    }
                                    fdatVar = hohVar2.a.d;
                                    if (fdatVar != null) {
                                    }
                                } else {
                                    j = j4;
                                    i5 = i14;
                                }
                                ArrayList arrayList = this.O;
                                arrayList.add(hpxVar);
                                hpz hpzVar = hpxVar.b;
                                if (hpzVar == null || (cuqVar = hpxVar.f) == null) {
                                    i2 = iC;
                                    i7 = i11;
                                } else {
                                    hpxVar.e(true);
                                    try {
                                        Object[] objArr2 = cuqVar.b;
                                        int[] iArr = cuqVar.c;
                                        long[] jArr2 = cuqVar.a;
                                        int length2 = jArr2.length - 2;
                                        if (length2 >= 0) {
                                            int i25 = 0;
                                            while (true) {
                                                long j6 = jArr2[i25];
                                                i2 = iC;
                                                i7 = i11;
                                                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i26 = 8 - ((~(i25 - length2)) >>> 31);
                                                    int i27 = 0;
                                                    while (i27 < i26) {
                                                        if ((j6 & 255) < 128) {
                                                            int i28 = (i25 << 3) + i27;
                                                            i9 = i27;
                                                            Object obj3 = objArr2[i28];
                                                            int i29 = iArr[i28];
                                                            hpzVar.a(obj3);
                                                        } else {
                                                            i9 = i27;
                                                        }
                                                        j6 >>= 8;
                                                        i27 = i9 + 1;
                                                    }
                                                    if (i26 != 8) {
                                                        break;
                                                    }
                                                }
                                                if (i25 == length2) {
                                                    break;
                                                }
                                                i25++;
                                                i11 = i7;
                                                iC = i2;
                                            }
                                        } else {
                                            i2 = iC;
                                            i7 = i11;
                                        }
                                    } finally {
                                        hpxVar.e(false);
                                    }
                                }
                                hse.a(arrayList);
                                i8 = i7;
                                j3 = j;
                                z = true;
                            }
                        }
                        i2 = iC;
                        i3 = i11;
                        j = j4;
                        i5 = i14;
                        hohVar = hohVarE;
                        this.s.t(i17);
                        i10 = this.s.f;
                        i8 = i3;
                        ay(i16, i10, i8);
                        iE = this.s.e(i10);
                        while (iE != i8) {
                            iE = this.s.e(iE);
                        }
                        if (true != this.s.B(iE)) {
                        }
                        if (iE != i10) {
                        }
                        this.G = iO;
                        this.I = ap(i10);
                        iE2 = this.s.e(i10);
                        int i222 = 3;
                        long jRotateLeft22 = 0;
                        int i232 = 0;
                        while (iE2 >= 0) {
                        }
                        j3 = j;
                        this.A = jRotateLeft22;
                        this.B = null;
                        if (this.n) {
                        }
                        z = true;
                        if (z2) {
                        }
                        fdatVar = hohVar2.a.d;
                        if (fdatVar != null) {
                        }
                    }
                    int i30 = i2;
                    hoh hohVarE2 = hmz.e(list, this.s.f, i30);
                    i11 = i8;
                    iC = i30;
                    j4 = j3;
                    i12 = i;
                    i14 = i5;
                    hohVarE = hohVarE2;
                    i13 = i4;
                } else {
                    i2 = iC;
                    i3 = i11;
                }
            }
            j = j4;
            i4 = i13;
            i5 = i14;
            hohVar = hohVarE;
            this.s.t(i17);
            i10 = this.s.f;
            i8 = i3;
            ay(i16, i10, i8);
            iE = this.s.e(i10);
            while (iE != i8) {
            }
            if (true != this.s.B(iE)) {
            }
            if (iE != i10) {
            }
            this.G = iO;
            this.I = ap(i10);
            iE2 = this.s.e(i10);
            int i2222 = 3;
            long jRotateLeft222 = 0;
            int i2322 = 0;
            while (iE2 >= 0) {
            }
            j3 = j;
            this.A = jRotateLeft222;
            this.B = null;
            if (this.n) {
            }
            z = true;
            if (z2) {
            }
            fdatVar = hohVar2.a.d;
            if (fdatVar != null) {
            }
        }
        int i31 = i11;
        int i32 = i12;
        int i33 = i13;
        int i34 = i14;
        long j7 = j4;
        if (z4) {
            ay(i16, i31, i31);
            this.s.u();
            int iO3 = O(i31);
            this.G = i32 + iO3;
            this.H = i33 + iO3;
            this.I = i34;
        } else {
            aB();
        }
        this.A = j7;
        this.r = z3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void ax() {
        az(this.s.f);
        hsn hsnVar = this.x;
        hsnVar.h();
        hsnVar.a.a.c(htl.a);
        int i = hsnVar.e;
        hqz hqzVarA = hsnVar.a();
        hsnVar.e = i + hrc.a(hqzVarA.b, hqzVarA.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void ay(int i, int i2, int i3) {
        hqz hqzVar = this.s;
        if (i != i2) {
            if (i != i3 && i2 != i3) {
                if (hqzVar.e(i) == i2) {
                    i3 = i2;
                } else if (hqzVar.e(i2) == i) {
                    i3 = i;
                } else if (hqzVar.e(i) == hqzVar.e(i2)) {
                    i3 = hqzVar.e(i);
                } else {
                    int iB = hmz.b(hqzVar, i, i3);
                    int iB2 = hmz.b(hqzVar, i2, i3);
                    int i4 = iB - iB2;
                    int iE = i;
                    for (int i5 = 0; i5 < i4; i5++) {
                        iE = hqzVar.e(iE);
                    }
                    int i6 = iB2 - iB;
                    int iE2 = i2;
                    for (int i7 = 0; i7 < i6; i7++) {
                        iE2 = hqzVar.e(iE2);
                    }
                    while (iE != iE2) {
                        iE = hqzVar.e(iE);
                        iE2 = hqzVar.e(iE2);
                    }
                    i3 = iE;
                }
            }
        }
        while (i > 0 && i != i3) {
            if (hqzVar.B(i)) {
                this.x.f();
            }
            i = hqzVar.e(i);
        }
        as(i2, i3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void az(int i) {
        boolean zB = this.s.B(i);
        if (zB) {
            hsn hsnVar = this.x;
            hsnVar.i();
            hsnVar.d(this.s.o(i));
        }
        aq(this, i, i, zB, 0);
        hsn hsnVar2 = this.x;
        hsnVar2.i();
        if (zB) {
            hsnVar2.f();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final boolean A(float f) {
        Object objR = R();
        if ((objR instanceof Float) && f == ((Number) objR).floatValue()) {
            return false;
        }
        ai(Float.valueOf(f));
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final boolean B(int i) {
        Object objR = R();
        if ((objR instanceof Integer) && i == ((Number) objR).intValue()) {
            return false;
        }
        ai(Integer.valueOf(i));
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final boolean C(long j) {
        Object objR = R();
        if ((objR instanceof Long) && j == ((Number) objR).longValue()) {
            return false;
        }
        ai(Long.valueOf(j));
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final boolean D(Object obj) {
        if (fdbq.f(R(), obj)) {
            return false;
        }
        ai(obj);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final boolean E(boolean z) {
        Object objR = R();
        if ((objR instanceof Boolean) && z == ((Boolean) objR).booleanValue()) {
            return false;
        }
        ai(Boolean.valueOf(z));
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final boolean F(Object obj) {
        if (R() == obj) {
            return false;
        }
        ai(obj);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final boolean G() {
        if (!I() || this.l) {
            return true;
        }
        hpx hpxVarP = P();
        return (hpxVarP == null || (hpxVarP.a & 4) == 0) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final boolean H() {
        return this.z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final boolean I() {
        hpx hpxVarP;
        return (this.z || this.n || this.l || (hpxVarP = P()) == null || (hpxVarP.a & 8) != 0) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final boolean J(boolean z, int i) {
        return (i == 0 && (this.z || this.n)) || z || !I();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final void K(Object obj) {
        if (!this.z && this.s.a() == 207 && !fdbq.f(this.s.h(), obj) && this.o < 0) {
            this.o = this.s.f;
            this.n = true;
        }
        ad(207, null, 0, obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0070 A[EDGE_INSN: B:54:0x0070->B:29:0x0070 BREAK  A[LOOP:0: B:15:0x0030->B:28:0x006d], EDGE_INSN: B:55:0x0070->B:29:0x0070 BREAK  A[LOOP:0: B:15:0x0030->B:28:0x006d]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008a  */
    @Override // defpackage.hml
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hpx L() {
        hpx hpxVar;
        hlv hlvVarG;
        fdap fdapVar;
        ArrayList arrayList = this.O;
        final hpx hpxVar2 = hse.b(arrayList) ? (hpx) hse.a(arrayList) : null;
        if (hpxVar2 != null) {
            hpxVar2.d(false);
            final int i = this.M;
            final cuq cuqVar = hpxVar2.f;
            if (cuqVar == null || hpxVar2.j()) {
                fdapVar = null;
                if (fdapVar != null) {
                    hsn hsnVar = this.x;
                    hnq hnqVar = this.f;
                    huf hufVar = hsnVar.a.a;
                    hufVar.c(hsx.a);
                    hue.b(hufVar, 0, fdapVar, 1, hnqVar);
                }
                if ((hpxVar2.a & 512) != 0) {
                    hpxVar2.f(false);
                    huf hufVar2 = this.x.a.a;
                    hufVar2.c(hta.a);
                    hue.a(hufVar2, 0, hpxVar2);
                }
            } else {
                Object[] objArr = cuqVar.b;
                int[] iArr = cuqVar.c;
                long[] jArr = cuqVar.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    loop0: while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i2 == length) {
                                break;
                            }
                            i2++;
                        } else {
                            int i3 = i2 - length;
                            int i4 = 0;
                            while (true) {
                                int i5 = 8 - ((~i3) >>> 31);
                                if (i4 >= i5) {
                                    if (i5 != 8) {
                                        break;
                                    }
                                } else {
                                    if ((j & 255) < 128) {
                                        int i6 = (i2 << 3) + i4;
                                        Object obj = objArr[i6];
                                        if (iArr[i6] != i) {
                                            fdapVar = new fdap() { // from class: hpv
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                /* JADX WARN: Removed duplicated region for block: B:29:0x007d  */
                                                /* JADX WARN: Removed duplicated region for block: B:33:0x0089  */
                                                @Override // defpackage.fdap
                                                /*
                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                */
                                                public final Object invoke(Object obj2) {
                                                    int i7;
                                                    char c;
                                                    hpx hpxVar3 = hpxVar2;
                                                    hna hnaVar = (hna) obj2;
                                                    int i8 = hpxVar3.e;
                                                    int i9 = i;
                                                    if (i8 == i9) {
                                                        cuq cuqVar2 = cuqVar;
                                                        if (fdbq.f(cuqVar2, hpxVar3.f) && (hnaVar instanceof hne)) {
                                                            long[] jArr2 = cuqVar2.a;
                                                            int length2 = jArr2.length - 2;
                                                            if (length2 >= 0) {
                                                                int i10 = 0;
                                                                while (true) {
                                                                    long j2 = jArr2[i10];
                                                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                        int i11 = i10 - length2;
                                                                        int i12 = 0;
                                                                        while (true) {
                                                                            i7 = 8 - ((~i11) >>> 31);
                                                                            if (i12 >= i7) {
                                                                                break;
                                                                            }
                                                                            if ((255 & j2) < 128) {
                                                                                int i13 = (i10 << 3) + i12;
                                                                                Object obj3 = cuqVar2.b[i13];
                                                                                if (cuqVar2.c[i13] != i9) {
                                                                                    hne hneVar = (hne) hnaVar;
                                                                                    c = '\b';
                                                                                    cuz cuzVar = hneVar.e;
                                                                                    huq.c(cuzVar, obj3, hpxVar3);
                                                                                    if (obj3 instanceof hnu) {
                                                                                        hnu hnuVar = (hnu) obj3;
                                                                                        if (!cuzVar.h(hnuVar)) {
                                                                                            huq.b(hneVar.f, hnuVar);
                                                                                        }
                                                                                        cuz cuzVar2 = hpxVar3.g;
                                                                                        if (cuzVar2 != null) {
                                                                                            cuzVar2.b(obj3);
                                                                                        }
                                                                                    }
                                                                                    cuqVar2.b(i13);
                                                                                } else {
                                                                                    c = '\b';
                                                                                }
                                                                            }
                                                                            j2 >>= c;
                                                                            i12++;
                                                                        }
                                                                        if (i7 != 8) {
                                                                            break;
                                                                        }
                                                                        if (i10 == length2) {
                                                                            break;
                                                                        }
                                                                        i10++;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    return fctx.a;
                                                }
                                            };
                                            break loop0;
                                        }
                                    }
                                    j >>= 8;
                                    i4++;
                                }
                            }
                        }
                    }
                    fdapVar = null;
                    if (fdapVar != null) {
                    }
                    if ((hpxVar2.a & 512) != 0) {
                    }
                }
            }
        }
        if (hpxVar2 == null || hpxVar2.j() || !(hpxVar2.k() || this.h)) {
            hpxVar = null;
        } else {
            if (hpxVar2.c == null) {
                if (this.z) {
                    hre hreVar = this.u;
                    hlvVarG = hreVar.r(hreVar.s);
                } else {
                    hqz hqzVar = this.s;
                    hlvVarG = hqzVar.g(hqzVar.h);
                }
                hpxVar2.c = hlvVarG;
            }
            hpxVar2.c(false);
            hpxVar = hpxVar2;
        }
        aa(false);
        return hpxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final hxi N() {
        return ak();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int O(int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = this.g;
            return (iArr == null || (i2 = iArr[i]) < 0) ? this.s.d(i) : i2;
        }
        cuf cufVar = this.K;
        if (cufVar == null || cufVar.a(i) < 0) {
            return 0;
        }
        int iA = cufVar.a(i);
        if (iA < 0) {
            cwh.d(a.g(i, "Cannot find value for key "));
        }
        return cufVar.c[iA];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final hpx P() {
        if (this.p != 0) {
            return null;
        }
        ArrayList arrayList = this.O;
        if (hse.b(arrayList)) {
            return (hpx) arrayList.get(arrayList.size() - 1);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ibk Q() {
        if (this.q) {
            return this.R;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object R() {
        if (this.z) {
            aH();
            return hmk.a;
        }
        Object objN = this.s.n();
        return (!this.n || (objN instanceof hms)) ? objN : hmk.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object S() {
        if (this.z) {
            aH();
            return hmk.a;
        }
        Object objN = this.s.n();
        return (!this.n || (objN instanceof hms)) ? objN instanceof hqu ? ((hqu) objN).a : objN : hmk.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List T() {
        RandomAccess arrayList;
        if (!this.q) {
            return fcvo.a;
        }
        ArrayList arrayList2 = new ArrayList();
        hre hreVar = this.u;
        arrayList2.addAll(ibe.d(hreVar, hreVar.q, null));
        hqz hqzVar = this.s;
        if (hqzVar.e || hqzVar.c == 0) {
            arrayList = fcvo.a;
        } else {
            arrayList = new ArrayList();
            int iE = hqzVar.h;
            Object objValueOf = Integer.valueOf(hqzVar.j - hrc.e(hqzVar.b, iE));
            while (iE >= 0) {
                ibd.a(hqzVar.a.b(iE), objValueOf);
                objValueOf = hqzVar.g(iE);
                iE = hqzVar.e(iE);
            }
        }
        arrayList2.addAll(arrayList);
        arrayList2.addAll(U());
        return arrayList2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List U() {
        hnb hnbVar = this.b;
        hna hnaVarB = hnbVar.b();
        if (true != (hnaVarB instanceof hne)) {
            hnaVarB = null;
        }
        if (hnaVarB == null) {
            return fcvo.a;
        }
        hne hneVar = (hne) hnaVarB;
        hqz hqzVarC = hneVar.d.c();
        try {
            Integer numA = ibe.a(hqzVarC, hnbVar, 0, hqzVarC.c);
            if (numA == null) {
                return fcvo.a;
            }
            try {
                return ibe.b(hneVar.d.c(), numA.intValue(), 0);
            } finally {
            }
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void V() {
        W();
        this.E.clear();
        this.J.c();
        this.L.c();
        this.m.c();
        this.k = null;
        hso hsoVar = this.Q;
        hsoVar.b.a();
        hsoVar.a.a();
        this.A = 0L;
        this.p = 0;
        this.i = false;
        this.z = false;
        this.n = false;
        this.r = false;
        this.o = -1;
        hqz hqzVar = this.s;
        if (!hqzVar.e) {
            hqzVar.r();
        }
        if (this.u.t) {
            return;
        }
        av();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void W() {
        this.F = null;
        this.G = 0;
        this.H = 0;
        this.A = 0L;
        this.i = false;
        hsn hsnVar = this.x;
        hsnVar.b = false;
        hsnVar.c.c();
        hsnVar.e = 0;
        this.O.clear();
        this.g = null;
        this.K = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void X() {
        if (!this.u.t) {
            hmz.j("Check failed");
        }
        av();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void Y() {
        this.O.clear();
        this.j.clear();
        this.d.a();
        this.k = null;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, IPUT, IGET, INVOKE, INVOKE, INVOKE, MOVE_EXCEPTION, THROW, CONSTRUCTOR, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v12, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r4v13, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r4v33, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006d A[Catch: all -> 0x0240, TryCatch #0 {all -> 0x0240, blocks: (B:7:0x002c, B:9:0x005b, B:10:0x0061, B:12:0x0065, B:15:0x007c, B:17:0x0088, B:18:0x0092, B:21:0x00a5, B:22:0x00a8, B:69:0x01e3, B:71:0x0203, B:72:0x0208, B:74:0x0210, B:75:0x0215, B:80:0x0238, B:81:0x023f, B:14:0x006d, B:23:0x00ae, B:25:0x00b5, B:26:0x00c2, B:29:0x00c8, B:31:0x00d0, B:32:0x00e3, B:34:0x00eb, B:35:0x00f0, B:39:0x0109, B:41:0x0111, B:50:0x016e, B:54:0x017f, B:58:0x018e, B:60:0x0196, B:61:0x01a8, B:63:0x01ac, B:64:0x01bb, B:66:0x01bf, B:67:0x01d2, B:43:0x0129, B:44:0x013b, B:46:0x013f, B:47:0x0155, B:48:0x0158), top: B:91:0x002c, outer: #2, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(cuz cuzVar, fdat fdatVar) {
        int i;
        int i2;
        long jRotateLeft;
        long jRotateRight;
        if (this.r) {
            hmz.j("Reentrant composition is not supported");
        }
        Trace.beginSection("Compose:recompose");
        try {
            this.M = hmm.a(hzt.b().v());
            this.k = null;
            ag(cuzVar);
            this.G = 0;
            this.r = true;
            try {
                this.I = 0;
                this.s = this.c.c();
                aC(100);
                hnb hnbVar = this.b;
                hnbVar.n();
                hxi hxiVarT = hnbVar.t();
                this.m.d(hmz.a(this.l));
                this.l = D(hxiVarT);
                this.B = null;
                if (!this.h) {
                    this.h = hnbVar.r();
                }
                if (!this.q) {
                    boolean zS = hnbVar.s();
                    this.q = zS;
                    if (zS) {
                        hxiVarT = hxiVarT.i(ibm.a, new hsh(Q()));
                    }
                }
                this.T = hxiVarT;
                Set set = (Set) hnl.b(hxiVarT, ibp.a);
                if (set != null) {
                    set.add(d());
                    hnbVar.k(set);
                }
                aC(hmm.a(hnbVar.a()));
                Object objR = R();
                if (objR != fdatVar && fdatVar != null) {
                    ai(fdatVar);
                }
                hmu hmuVar = this.N;
                hum humVarA = hrp.a();
                try {
                    humVarA.n(hmuVar);
                    if (fdatVar != null) {
                        ae(BasePaymentResult.ERROR_REQUEST_FAILED, hmz.a);
                        hxf.a(this, fdatVar);
                        ab();
                    } else if (this.l && objR != null && !fdbq.f(objR, hmk.a)) {
                        ae(BasePaymentResult.ERROR_REQUEST_FAILED, hmz.a);
                        fdcm.e(objR, 2);
                        hxf.a(this, (fdat) objR);
                        ab();
                    } else if (this.j.isEmpty()) {
                        ac();
                    } else {
                        hqz hqzVar = this.s;
                        int iA = hqzVar.a();
                        Object objI = hqzVar.i();
                        Object objH = hqzVar.h();
                        int i3 = this.I;
                        int i4 = 207;
                        if (objI != null) {
                            if (objI instanceof Enum) {
                                i = 1;
                                i2 = iA;
                                jRotateLeft = Long.rotateLeft(((Enum) objI).ordinal() ^ Long.rotateLeft(this.A, 3), 3);
                            } else {
                                i = 1;
                                i2 = iA;
                                jRotateLeft = Long.rotateLeft(objI.hashCode() ^ Long.rotateLeft(this.A, 3), 3);
                            }
                            this.A = jRotateLeft;
                            iA = i2;
                        } else if (objH == null || iA != 207) {
                            this.A = Long.rotateLeft(Long.rotateLeft(this.A, 3) ^ iA, 3) ^ i3;
                            i = 1;
                        } else if (fdbq.f(objH, hmk.a)) {
                            iA = 207;
                            this.A = Long.rotateLeft(Long.rotateLeft(this.A, 3) ^ iA, 3) ^ i3;
                            i = 1;
                        } else {
                            this.A = Long.rotateLeft(Long.rotateLeft(this.A, 3) ^ objH.hashCode(), 3) ^ i3;
                            i = 1;
                            iA = 207;
                        }
                        aD((hqzVar.b[(hqzVar.f * 5) + i] & 1073741824) != 0 ? i : 0, null);
                        aw();
                        hqzVar.s();
                        if (objI == null) {
                            if (objH == null || iA != 207) {
                                i4 = iA;
                            } else if (!fdbq.f(objH, hmk.a)) {
                                jRotateRight = Long.rotateRight(Long.rotateRight(this.A ^ i3, 3) ^ objH.hashCode(), 3);
                            }
                            jRotateRight = Long.rotateRight(Long.rotateRight(this.A ^ i3, 3) ^ i4, 3);
                        } else {
                            jRotateRight = objI instanceof Enum ? Long.rotateRight(Long.rotateRight(this.A, 3) ^ ((Enum) objI).ordinal(), 3) : Long.rotateRight(Long.rotateRight(this.A, 3) ^ objI.hashCode(), 3);
                        }
                        this.A = jRotateRight;
                    }
                    humVarA.c(humVarA.b - 1);
                    ab();
                    this.b.h();
                    ab();
                    hsn hsnVar = this.x;
                    hsnVar.b();
                    hsnVar.g();
                    if (hsnVar.c.b != 0) {
                        hmz.j("Missed recording an endGroup()");
                    }
                    if (!this.E.isEmpty()) {
                        hmz.j("Start/end imbalance");
                    }
                    W();
                    this.s.r();
                    this.l = hmz.n(this.m.b());
                    this.r = false;
                    this.j.clear();
                    X();
                } catch (Throwable th) {
                    humVarA.c(humVarA.b - 1);
                    throw th;
                }
            } finally {
            }
        } finally {
            Trace.endSection();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final /* synthetic */ int a() {
        long j = this.A;
        return (int) (j ^ (j >>> 32));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r37v0, resolved type: hmw */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02ec  */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void aa(boolean z) {
        int iHashCode;
        long j;
        long jRotateRight;
        hog hogVar;
        int i;
        ?? r5;
        int i2;
        hog hogVar2;
        List list;
        List list2;
        HashSet hashSet;
        LinkedHashSet linkedHashSet;
        int i3;
        int i4;
        int i5;
        long j2;
        int i6;
        int i7;
        int i8;
        long j3;
        int i9;
        int iHashCode2;
        long j4;
        long jRotateRight2;
        hog hogVar3 = this.J;
        int i10 = -1;
        int i11 = hogVar3.a[hogVar3.b - 2] - 1;
        int i12 = 207;
        if (this.z) {
            hre hreVar = this.u;
            int i13 = hreVar.s;
            int i14 = hreVar.i(i13);
            Object objV = this.u.v(i13);
            Object objU = this.u.u(i13);
            if (objV == null) {
                long j5 = i11;
                if (objU == null || i14 != 207) {
                    i12 = i14;
                } else if (!fdbq.f(objU, hmk.a)) {
                    iHashCode2 = objU.hashCode();
                    j4 = this.A ^ j5;
                }
                jRotateRight2 = i12 ^ Long.rotateRight(j5 ^ this.A, 3);
                this.A = Long.rotateRight(jRotateRight2, 3);
            } else if (objV instanceof Enum) {
                iHashCode2 = ((Enum) objV).ordinal();
                j4 = this.A;
            } else {
                iHashCode2 = objV.hashCode();
                j4 = this.A;
            }
            jRotateRight2 = Long.rotateRight(j4, 3) ^ iHashCode2;
            this.A = Long.rotateRight(jRotateRight2, 3);
        } else {
            hqz hqzVar = this.s;
            int i15 = hqzVar.h;
            int iB = hqzVar.b(i15);
            Object objM = this.s.m(i15);
            Object objJ = this.s.j(i15);
            if (objM == null) {
                long j6 = i11;
                if (objJ == null || iB != 207) {
                    i12 = iB;
                } else if (!fdbq.f(objJ, hmk.a)) {
                    iHashCode = objJ.hashCode();
                    j = this.A ^ j6;
                }
                jRotateRight = i12 ^ Long.rotateRight(j6 ^ this.A, 3);
                this.A = Long.rotateRight(jRotateRight, 3);
            } else if (objM instanceof Enum) {
                iHashCode = ((Enum) objM).ordinal();
                j = this.A;
            } else {
                iHashCode = objM.hashCode();
                j = this.A;
            }
            jRotateRight = Long.rotateRight(j, 3) ^ iHashCode;
            this.A = Long.rotateRight(jRotateRight, 3);
        }
        int i16 = this.H;
        hpp hppVar = this.F;
        if (hppVar != null) {
            List list3 = hppVar.a;
            if (list3.size() > 0) {
                List list4 = hppVar.d;
                HashSet hashSet2 = new HashSet(list4.size());
                int size = list4.size();
                for (int i17 = 0; i17 < size; i17++) {
                    hashSet2.add(list4.get(i17));
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                int size2 = list4.size();
                int size3 = list3.size();
                int i18 = 0;
                int i19 = 0;
                int iB2 = 0;
                while (i18 < size3) {
                    hoj hojVar = (hoj) list3.get(i18);
                    if (hashSet2.contains(hojVar)) {
                        hogVar2 = hogVar3;
                        i2 = i10;
                        if (linkedHashSet2.contains(hojVar)) {
                            i18++;
                        } else if (i19 < size2) {
                            hoj hojVar2 = (hoj) list4.get(i19);
                            if (hojVar2 != hojVar) {
                                int iA = hppVar.a(hojVar2);
                                linkedHashSet2.add(hojVar2);
                                if (iA != iB2) {
                                    int iB3 = hppVar.b(hojVar2);
                                    hsn hsnVar = this.x;
                                    list = list3;
                                    int i20 = hppVar.b;
                                    if (iB3 > 0) {
                                        int i21 = iB2 + i20;
                                        list2 = list4;
                                        int i22 = iA + i20;
                                        hashSet = hashSet2;
                                        int i23 = hsnVar.h;
                                        if (i23 > 0) {
                                            linkedHashSet = linkedHashSet2;
                                            if (hsnVar.f == i22 - i23 && hsnVar.g == i21 - i23) {
                                                hsnVar.h = i23 + iB3;
                                            }
                                        } else {
                                            linkedHashSet = linkedHashSet2;
                                        }
                                        hsnVar.i();
                                        hsnVar.f = i22;
                                        hsnVar.g = i21;
                                        hsnVar.h = iB3;
                                    } else {
                                        list2 = list4;
                                        hashSet = hashSet2;
                                        linkedHashSet = linkedHashSet2;
                                    }
                                    if (iA > iB2) {
                                        cuh cuhVar = hppVar.e;
                                        Object[] objArr = cuhVar.c;
                                        long[] jArr = cuhVar.a;
                                        int length = jArr.length - 2;
                                        if (length >= 0) {
                                            int i24 = 0;
                                            while (true) {
                                                long j7 = jArr[i24];
                                                i3 = size2;
                                                i4 = size3;
                                                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i25 = 8 - ((~(i24 - length)) >>> 31);
                                                    int i26 = 0;
                                                    while (i26 < i25) {
                                                        if ((j7 & 255) < 128) {
                                                            i8 = iB3;
                                                            hod hodVar = (hod) objArr[(i24 << 3) + i26];
                                                            j3 = j7;
                                                            int i27 = hodVar.b;
                                                            if (iA <= i27 && i27 < iA + i8) {
                                                                i9 = (i27 - iA) + iB2;
                                                            } else if (iB2 <= i27 && i27 < iA) {
                                                                i9 = i27 + i8;
                                                            }
                                                            hodVar.b = i9;
                                                        } else {
                                                            i8 = iB3;
                                                            j3 = j7;
                                                        }
                                                        j7 = j3 >> 8;
                                                        i26++;
                                                        iB3 = i8;
                                                    }
                                                    i7 = iB3;
                                                    if (i25 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    i7 = iB3;
                                                }
                                                if (i24 == length) {
                                                    break;
                                                }
                                                i24++;
                                                size2 = i3;
                                                size3 = i4;
                                                iB3 = i7;
                                            }
                                        }
                                    } else {
                                        i3 = size2;
                                        i4 = size3;
                                        if (iB2 > iA) {
                                            cuh cuhVar2 = hppVar.e;
                                            Object[] objArr2 = cuhVar2.c;
                                            long[] jArr2 = cuhVar2.a;
                                            int length2 = jArr2.length - 2;
                                            if (length2 >= 0) {
                                                int i28 = 0;
                                                while (true) {
                                                    long j8 = jArr2[i28];
                                                    long[] jArr3 = jArr2;
                                                    Object[] objArr3 = objArr2;
                                                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i29 = 8 - ((~(i28 - length2)) >>> 31);
                                                        int i30 = 0;
                                                        while (i30 < i29) {
                                                            if ((j8 & 255) < 128) {
                                                                i5 = i30;
                                                                hod hodVar2 = (hod) objArr3[(i28 << 3) + i30];
                                                                j2 = j8;
                                                                int i31 = hodVar2.b;
                                                                if (iA <= i31 && i31 < iA + iB3) {
                                                                    i6 = (i31 - iA) + iB2;
                                                                } else if (iA + 1 <= i31 && i31 < iB2) {
                                                                    i6 = i31 - iB3;
                                                                }
                                                                hodVar2.b = i6;
                                                            } else {
                                                                i5 = i30;
                                                                j2 = j8;
                                                            }
                                                            j8 = j2 >> 8;
                                                            i30 = i5 + 1;
                                                        }
                                                        if (i29 != 8) {
                                                            break;
                                                        }
                                                    }
                                                    if (i28 == length2) {
                                                        break;
                                                    }
                                                    i28++;
                                                    objArr2 = objArr3;
                                                    jArr2 = jArr3;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    list = list3;
                                    list2 = list4;
                                    hashSet = hashSet2;
                                    linkedHashSet = linkedHashSet2;
                                }
                                i3 = size2;
                                i4 = size3;
                            } else {
                                list = list3;
                                list2 = list4;
                                hashSet = hashSet2;
                                linkedHashSet = linkedHashSet2;
                                i3 = size2;
                                i4 = size3;
                                i18++;
                            }
                            i19++;
                            iB2 += hppVar.b(hojVar2);
                            hogVar3 = hogVar2;
                            i10 = i2;
                            list3 = list;
                            hashSet2 = hashSet;
                            list4 = list2;
                            linkedHashSet2 = linkedHashSet;
                            size2 = i3;
                            size3 = i4;
                        }
                    } else {
                        i18++;
                        int iA2 = hppVar.a(hojVar);
                        i2 = i10;
                        hsn hsnVar2 = this.x;
                        int i32 = iA2 + hppVar.b;
                        hogVar2 = hogVar3;
                        hsnVar2.l(i32, hojVar.d);
                        int i33 = hojVar.c;
                        hppVar.d(i33, 0);
                        hsnVar2.e(i33);
                        this.s.t(i33);
                        ax();
                        this.s.f();
                        hmz.m(this.j, i33, this.s.c(i33) + i33);
                    }
                    hogVar3 = hogVar2;
                    i10 = i2;
                }
                hogVar = hogVar3;
                i = i10;
                hsn hsnVar3 = this.x;
                hsnVar3.i();
                if (list3.size() > 0) {
                    hsnVar3.e(this.s.g);
                    this.s.u();
                }
            } else {
                hogVar = hogVar3;
                i = -1;
            }
        }
        boolean z2 = this.z;
        if (!z2) {
            hqz hqzVar2 = this.s;
            int i34 = hqzVar2.k - hqzVar2.j;
            if (i34 > 0) {
                hsn hsnVar4 = this.x;
                hsnVar4.h();
                huf hufVar = hsnVar4.a.a;
                hufVar.c(htr.a);
                hufVar.c[hufVar.d - hufVar.a[hufVar.b - 1].b] = i34;
            }
        }
        int i35 = this.G;
        while (!this.s.A()) {
            int i36 = this.s.f;
            ax();
            this.x.l(i35, this.s.f());
            hmz.m(this.j, i36, this.s.f);
        }
        if (z2) {
            if (z) {
                hso hsoVar = this.Q;
                huf hufVar2 = hsoVar.b;
                if (!hufVar2.e()) {
                    hmz.j("Cannot end node insertion, there are no pending operations that can be realized.");
                }
                huf hufVar3 = hsoVar.a;
                hty[] htyVarArr = hufVar2.a;
                int i37 = hufVar2.b - 1;
                hufVar2.b = i37;
                hty htyVar = htyVarArr[i37];
                htyVarArr[i37] = null;
                hufVar3.c(htyVar);
                Object[] objArr4 = hufVar2.e;
                Object[] objArr5 = hufVar3.e;
                int i38 = hufVar3.f;
                int i39 = htyVar.c;
                int i40 = hufVar2.f;
                int i41 = i40 - i39;
                System.arraycopy(objArr4, i41, objArr5, i38 - i39, i40 - i41);
                Object[] objArr6 = hufVar2.e;
                int i42 = hufVar2.f;
                fcur.d(objArr6, null, i42 - i39, i42);
                int[] iArr = hufVar2.c;
                int[] iArr2 = hufVar3.c;
                int i43 = hufVar3.d;
                int i44 = htyVar.b;
                int i45 = hufVar2.d;
                fcur.l(iArr, iArr2, i43 - i44, i45 - i44, i45);
                hufVar2.f -= i39;
                hufVar2.d -= i44;
                i16 = 1;
            }
            if (this.s.i <= 0) {
                hpq.a("Unbalanced begin/end empty");
            }
            r4.i--;
            hre hreVar2 = this.u;
            int i46 = hreVar2.s;
            hreVar2.X();
            if (!this.s.x()) {
                int iAJ = aJ(i46);
                this.u.B();
                this.u.A(true);
                hlv hlvVar = this.P;
                hso hsoVar2 = this.Q;
                if (hsoVar2.a.d()) {
                    hsn hsnVar5 = this.x;
                    hra hraVar = this.t;
                    hsnVar5.g();
                    hsnVar5.h();
                    hsnVar5.i();
                    huf hufVar4 = hsnVar5.a.a;
                    hufVar4.c(hte.a);
                    hue.b(hufVar4, 0, hlvVar, 1, hraVar);
                    r5 = 0;
                } else {
                    hsn hsnVar6 = this.x;
                    hra hraVar2 = this.t;
                    hsnVar6.g();
                    hsnVar6.h();
                    hsnVar6.i();
                    huf hufVar5 = hsnVar6.a.a;
                    hufVar5.c(htf.a);
                    hue.c(hufVar5, hlvVar, hraVar2, hsoVar2);
                    this.Q = new hso();
                    r5 = 0;
                }
                this.z = r5;
                if (this.c.b != 0) {
                    ah(iAJ, r5);
                    aE(iAJ, i16);
                }
            }
        } else {
            boolean z3 = false;
            if (z) {
                this.x.f();
                z3 = true;
            }
            hsn hsnVar7 = this.x;
            int i47 = hsnVar7.a().h;
            hog hogVar4 = hsnVar7.c;
            int i48 = i;
            if (hogVar4.a(i48) > i47) {
                hmz.j("Missed recording an endGroup");
            }
            if (hogVar4.a(i48) == i47) {
                hsnVar7.j(false);
                hogVar4.b();
                hsnVar7.a.c();
            }
            int i49 = this.s.h;
            if (i16 != O(i49)) {
                aE(i49, i16);
            }
            if (true == z3) {
                i16 = 1;
            }
            this.s.s();
            hsnVar7.i();
        }
        hpp hppVar2 = (hpp) hse.a(this.E);
        if (hppVar2 != null && !z2) {
            hppVar2.c++;
        }
        this.F = hppVar2;
        this.G = hogVar.b() + i16;
        this.I = hogVar.b();
        this.H = hogVar.b() + i16;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ab() {
        aa(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ac() {
        this.H += this.s.f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v16, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void ad(int i, Object obj, int i2, Object obj2) {
        int iHashCode;
        long j;
        int i3;
        int i4;
        hpp hppVar;
        boolean z;
        long[] jArr;
        int i5;
        long[] jArr2;
        int i6;
        long[] jArr3;
        char c;
        long[] jArr4;
        char c2;
        int i7;
        long jRotateLeft;
        Object obj3 = obj;
        aH();
        int i8 = this.I;
        if (obj3 == null) {
            long j2 = i8;
            if (obj2 != null) {
                i3 = 207;
                i7 = i;
                if (i7 == 207) {
                    if (!fdbq.f(obj2, hmk.a)) {
                        jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.A, 3) ^ obj2.hashCode(), 3);
                    }
                    this.A = j2 ^ jRotateLeft;
                }
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.A, 3) ^ i3, 3);
                this.A = j2 ^ jRotateLeft;
            } else {
                i7 = i;
            }
            i3 = i7;
            jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.A, 3) ^ i3, 3);
            this.A = j2 ^ jRotateLeft;
        } else {
            if (obj3 instanceof Enum) {
                iHashCode = ((Enum) obj3).ordinal();
                j = this.A;
            } else {
                iHashCode = obj3.hashCode();
                j = this.A;
            }
            this.A = Long.rotateLeft(Long.rotateLeft(j, 3) ^ iHashCode, 3);
            i3 = i;
        }
        int i9 = 1;
        boolean z2 = true;
        if (obj3 == null) {
            this.I++;
        }
        boolean z3 = i2 != 0;
        int i10 = -1;
        if (this.z) {
            this.s.q();
            hre hreVar = this.u;
            int i11 = hreVar.q;
            if (z3) {
                hreVar.O(i3, hmk.a);
            } else {
                if (obj2 != null) {
                    if (obj3 == null) {
                        obj3 = hmk.a;
                    }
                    hreVar.L(i3, obj3, obj2);
                } else {
                    if (obj3 == null) {
                        obj3 = hmk.a;
                    }
                    hreVar.N(i3, obj3);
                }
                z2 = false;
            }
            hpp hppVar2 = this.F;
            if (hppVar2 != null) {
                hoj hojVar = new hoj(i3, -1, aJ(i11), -1);
                hppVar2.c(hojVar, this.G - hppVar2.b);
                hppVar2.e(hojVar);
            }
            au(z2, null);
            return;
        }
        Object[] objArr = i2 == 1 && this.n;
        if (this.F == null) {
            int iA = this.s.a();
            if (objArr != true && iA == i3 && fdbq.f(obj3, this.s.i())) {
                aD(z3, obj2);
                i4 = -1;
            } else {
                hqz hqzVar = this.s;
                ArrayList arrayList = new ArrayList();
                if (hqzVar.i <= 0) {
                    int iA2 = hqzVar.f;
                    while (iA2 < hqzVar.g) {
                        int[] iArr = hqzVar.b;
                        int i12 = iA2 * 5;
                        int i13 = i10;
                        int i14 = iArr[i12];
                        Object objP = hqzVar.p(iArr, iA2);
                        int i15 = iArr[i12 + 1];
                        if ((i15 & 1073741824) == 0) {
                            i9 = i15 & 67108863;
                        }
                        arrayList.add(new hoj(i14, objP, iA2, i9));
                        iA2 += hrc.a(iArr, iA2);
                        i10 = i13;
                        i9 = 1;
                    }
                }
                i4 = i10;
                this.F = new hpp(arrayList, this.G);
            }
        } else {
            i4 = -1;
        }
        hpp hppVar3 = this.F;
        if (hppVar3 != null) {
            Object hoiVar = obj3 != null ? new hoi(Integer.valueOf(i3), obj3) : Integer.valueOf(i3);
            cuz cuzVar = ((hui) hppVar3.f.a()).a;
            Object objF = cuzVar.f(hoiVar);
            if (objF == null) {
                objF = null;
            } else if (objF instanceof cuu) {
                cuu cuuVar = (cuu) objF;
                Object objA = cuuVar.a(0);
                if (cuuVar.o()) {
                    cuzVar.b(hoiVar);
                }
                if (cuuVar.c == 1) {
                    cuzVar.e(hoiVar, cuuVar.k());
                }
                objF = objA;
            } else {
                cuzVar.b(hoiVar);
            }
            hoj hojVar2 = (hoj) objF;
            if (objArr == true || hojVar2 == null) {
                boolean z4 = z3;
                this.s.q();
                boolean z5 = true;
                this.z = true;
                this.B = null;
                at();
                this.u.z();
                hre hreVar2 = this.u;
                int i16 = hreVar2.q;
                if (z4) {
                    hreVar2.O(i3, hmk.a);
                } else {
                    if (obj2 != null) {
                        if (obj3 == null) {
                            obj3 = hmk.a;
                        }
                        hreVar2.L(i3, obj3, obj2);
                    } else {
                        if (obj3 == null) {
                            obj3 = hmk.a;
                        }
                        hreVar2.N(i3, obj3);
                    }
                    z5 = false;
                }
                this.P = this.u.r(i16);
                hoj hojVar3 = new hoj(i3, Integer.valueOf(i4), aJ(i16), i4);
                hppVar3.c(hojVar3, this.G - hppVar3.b);
                hppVar3.e(hojVar3);
                hppVar = new hpp(new ArrayList(), z5 ? 0 : this.G);
                z3 = z5;
            } else {
                hppVar3.e(hojVar2);
                this.G = hppVar3.a(hojVar2) + hppVar3.b;
                cuh cuhVar = hppVar3.e;
                int i17 = hojVar2.c;
                hod hodVar = (hod) cuhVar.a(i17);
                int i18 = hodVar != null ? hodVar.a : i4;
                int i19 = hppVar3.c;
                int i20 = i18 - i19;
                if (i18 > i19) {
                    Object[] objArr2 = cuhVar.c;
                    long[] jArr5 = cuhVar.a;
                    int length = jArr5.length - 2;
                    if (length >= 0) {
                        int i21 = 0;
                        char c3 = 7;
                        while (true) {
                            long j3 = jArr5[i21];
                            z = z3;
                            if ((((~j3) << c3) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i22 = 8 - ((~(i21 - length)) >>> 31);
                                int i23 = 0;
                                while (i23 < i22) {
                                    if ((j3 & 255) < 128) {
                                        c2 = c3;
                                        hod hodVar2 = (hod) objArr2[(i21 << 3) + i23];
                                        jArr4 = jArr5;
                                        int i24 = hodVar2.a;
                                        if (i24 == i18) {
                                            hodVar2.a = i19;
                                        } else if (i19 <= i24 && i24 < i18) {
                                            hodVar2.a = i24 + 1;
                                        }
                                    } else {
                                        jArr4 = jArr5;
                                        c2 = c3;
                                    }
                                    j3 >>= 8;
                                    i23++;
                                    jArr5 = jArr4;
                                    c3 = c2;
                                }
                                jArr3 = jArr5;
                                c = c3;
                                if (i22 != 8) {
                                    break;
                                }
                            } else {
                                jArr3 = jArr5;
                                c = c3;
                            }
                            if (i21 == length) {
                                break;
                            }
                            i21++;
                            z3 = z;
                            jArr5 = jArr3;
                            c3 = c;
                        }
                    } else {
                        z = z3;
                    }
                } else {
                    z = z3;
                    if (i19 > i18) {
                        Object[] objArr3 = cuhVar.c;
                        long[] jArr6 = cuhVar.a;
                        int length2 = jArr6.length - 2;
                        if (length2 >= 0) {
                            int i25 = 0;
                            while (true) {
                                long j4 = jArr6[i25];
                                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i26 = 8 - ((~(i25 - length2)) >>> 31);
                                    int i27 = 0;
                                    while (i27 < i26) {
                                        if ((j4 & 255) < 128) {
                                            hod hodVar3 = (hod) objArr3[(i25 << 3) + i27];
                                            jArr2 = jArr6;
                                            int i28 = hodVar3.a;
                                            if (i28 == i18) {
                                                hodVar3.a = i19;
                                            } else {
                                                i6 = i18;
                                                if (i6 + 1 <= i28 && i28 < i19) {
                                                    hodVar3.a = i28 - 1;
                                                }
                                                j4 >>= 8;
                                                i27++;
                                                jArr6 = jArr2;
                                                i18 = i6;
                                            }
                                        } else {
                                            jArr2 = jArr6;
                                        }
                                        i6 = i18;
                                        j4 >>= 8;
                                        i27++;
                                        jArr6 = jArr2;
                                        i18 = i6;
                                    }
                                    jArr = jArr6;
                                    i5 = i18;
                                    if (i26 != 8) {
                                        break;
                                    }
                                } else {
                                    jArr = jArr6;
                                    i5 = i18;
                                }
                                if (i25 == length2) {
                                    break;
                                }
                                i25++;
                                jArr6 = jArr;
                                i18 = i5;
                            }
                        }
                    }
                }
                hsn hsnVar = this.x;
                hsnVar.e(i17);
                this.s.t(i17);
                if (i20 > 0) {
                    hsnVar.h();
                    huf hufVar = hsnVar.a.a;
                    hufVar.c(htg.a);
                    hufVar.c[hufVar.d - hufVar.a[hufVar.b - 1].b] = i20;
                }
                aD(z, obj2);
                z3 = z;
                hppVar = null;
            }
        } else {
            hppVar = null;
        }
        au(z3, hppVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ae(int i, Object obj) {
        ad(i, obj, 0, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void af(Object obj) {
        int i;
        hqz hqzVar;
        int i2;
        hre hreVar;
        if (obj instanceof hqt) {
            hqt hqtVar = (hqt) obj;
            hlv hlvVarG = null;
            if (this.z) {
                hre hreVar2 = this.u;
                int i3 = hreVar2.q;
                if (i3 > hreVar2.s + 1) {
                    int i4 = i3 - 1;
                    int iL = hreVar2.l(i4);
                    while (true) {
                        i2 = i4;
                        i4 = iL;
                        hreVar = this.u;
                        if (i4 == hreVar.s || i4 < 0) {
                            break;
                        } else {
                            iL = hreVar.l(i4);
                        }
                    }
                    hlvVarG = hreVar.r(i2);
                }
            } else {
                hqz hqzVar2 = this.s;
                int i5 = hqzVar2.f;
                if (i5 > hqzVar2.h + 1) {
                    int i6 = i5 - 1;
                    int iE = hqzVar2.e(i6);
                    while (true) {
                        i = i6;
                        i6 = iE;
                        hqzVar = this.s;
                        if (i6 == hqzVar.h || i6 < 0) {
                            break;
                        } else {
                            iE = hqzVar.e(i6);
                        }
                    }
                    hlvVarG = hqzVar.g(i);
                }
            }
            hqu hquVar = new hqu(hqtVar, hlvVarG);
            if (this.z) {
                huf hufVar = this.x.a.a;
                hufVar.c(htk.a);
                hue.a(hufVar, 0, hquVar);
            }
            this.D.add(obj);
            obj = hquVar;
        }
        ai(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ag(cuz cuzVar) {
        int i;
        Object[] objArr = cuzVar.b;
        Object[] objArr2 = cuzVar.c;
        long[] jArr = cuzVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = i2 - length;
                    int i4 = 0;
                    while (true) {
                        i = 8 - ((~i3) >>> 31);
                        if (i4 >= i) {
                            break;
                        }
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            Object obj = objArr[i5];
                            Object obj2 = objArr2[i5];
                            obj.getClass();
                            hpx hpxVar = (hpx) obj;
                            hlv hlvVar = hpxVar.c;
                            if (hlvVar != null) {
                                List list = this.j;
                                int i6 = hlvVar.a;
                                if (obj2 == hqy.a) {
                                    obj2 = null;
                                }
                                list.add(new hoh(hpxVar, i6, obj2));
                            }
                        }
                        j >>= 8;
                        i4++;
                    }
                    if (i != 8) {
                        break;
                    } else if (i2 == length) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        fcva.s(this.j, hmz.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ah(int i, int i2) {
        if (O(i) != i2) {
            if (i < 0) {
                cuf cufVar = this.K;
                if (cufVar == null) {
                    cufVar = new cuf((byte[]) null);
                    this.K = cufVar;
                }
                cufVar.d(i, i2);
                return;
            }
            int[] iArr = this.g;
            if (iArr == null) {
                iArr = new int[this.s.c];
                Arrays.fill(iArr, 0, iArr.length, -1);
                this.g = iArr;
            }
            iArr[i] = i2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ai(Object obj) {
        if (this.z) {
            this.u.aa(obj);
            return;
        }
        hqz hqzVar = this.s;
        if (!hqzVar.l) {
            hsn hsnVar = this.x;
            hlv hlvVarG = hqzVar.g(hqzVar.h);
            huf hufVar = hsnVar.a.a;
            hufVar.c(hsq.a);
            hue.b(hufVar, 0, hlvVarG, 1, obj);
            return;
        }
        int iE = hqzVar.j - hrc.e(hqzVar.b, hqzVar.h);
        hsn hsnVar2 = this.x;
        int i = iE - 1;
        if (hsnVar2.a().h - hsnVar2.e >= 0) {
            hsnVar2.j(true);
            huf hufVar2 = hsnVar2.a.a;
            hufVar2.c(htv.a);
            hue.a(hufVar2, 0, obj);
            hufVar2.c[hufVar2.d - hufVar2.a[hufVar2.b - 1].b] = i;
            return;
        }
        hqz hqzVar2 = this.s;
        hlv hlvVarG2 = hqzVar2.g(hqzVar2.h);
        huf hufVar3 = hsnVar2.a.a;
        hufVar3.c(hts.a);
        hue.b(hufVar3, 0, obj, 1, hlvVarG2);
        hufVar3.c[hufVar3.d - hufVar3.a[hufVar3.b - 1].b] = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean aj(hpx hpxVar, Object obj) {
        hlv hlvVar = hpxVar.c;
        if (hlvVar == null) {
            return false;
        }
        int iA = this.s.a.a(hlvVar);
        if (!this.r || iA < this.s.f) {
            return false;
        }
        List list = this.j;
        int iD = hmz.d(list, iA);
        if (iD < 0) {
            int i = iD + 1;
            if (true != (obj instanceof hnu)) {
                obj = null;
            }
            list.add(-i, new hoh(hpxVar, iA, obj));
        } else {
            hoh hohVar = (hoh) list.get(iD);
            if (obj instanceof hnu) {
                Object obj2 = hohVar.c;
                if (obj2 == null) {
                    hohVar.c = obj;
                } else if (obj2 instanceof cva) {
                    ((cva) obj2).g(obj);
                } else {
                    int i2 = cvs.a;
                    cva cvaVar = new cva(2);
                    cvaVar.e(obj2);
                    cvaVar.e(obj);
                    hohVar.c = cvaVar;
                }
            } else {
                hohVar.c = null;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final hxi ak() {
        hxi hxiVar = this.B;
        return hxiVar != null ? hxiVar : aI(this.s.h);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final hxi al(hxi hxiVar, hxi hxiVar2) {
        hxh hxhVar = new hxh(hxiVar);
        hxhVar.putAll(hxiVar2);
        hxi hxiVarA = hxhVar.a();
        ae(204, hmz.d);
        aF(hxiVarA);
        aF(hxiVar2);
        ab();
        return hxiVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void am(hxi hxiVar) {
        cuh cuhVar = this.k;
        if (cuhVar == null) {
            cuhVar = new cuh((byte[]) null);
            this.k = cuhVar;
        }
        cuhVar.f(this.s.f, hxiVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final void an(hot hotVar, hxi hxiVar, Object obj) {
        u(126665345, hotVar);
        aF(obj);
        long j = this.A;
        try {
            this.A = 126665345L;
            if (this.z) {
                hre.Y(this.u);
            }
            boolean z = (this.z || fdbq.f(this.s.h(), hxiVar)) ? false : true;
            if (z) {
                am(hxiVar);
            }
            ad(BasePaymentResult.ERROR_REQUEST_CONNECTION_FAILED, hmz.c, 0, hxiVar);
            this.B = null;
            boolean z2 = this.l;
            this.l = z;
            hxf.a(this, new hxd(316014703, true, new hmv()));
            this.l = z2;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069 A[Catch: all -> 0x0071, TRY_LEAVE, TryCatch #0 {all -> 0x0071, blocks: (B:3:0x0005, B:6:0x0012, B:8:0x0020, B:10:0x0027, B:9:0x0024, B:13:0x002e, B:16:0x0036, B:19:0x003e, B:21:0x004e, B:23:0x0059, B:24:0x0062, B:25:0x0063, B:27:0x0069, B:20:0x004a), top: B:33:0x0005, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ao(hnq hnqVar, hnq hnqVar2, Integer num, List list, fdae fdaeVar) {
        Object objInvoke;
        boolean z = this.r;
        int i = this.G;
        try {
            this.r = true;
            this.G = 0;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                fcti fctiVar = (fcti) list.get(i2);
                hpx hpxVar = (hpx) fctiVar.a;
                Object obj = fctiVar.b;
                if (obj != null) {
                    aj(hpxVar, obj);
                } else {
                    aj(hpxVar, null);
                }
            }
            if (hnqVar == null) {
                fdaeVar.invoke();
            } else {
                int iIntValue = num != null ? num.intValue() : -1;
                if (hnqVar2 == null || fdbq.f(hnqVar2, hnqVar) || iIntValue < 0) {
                    objInvoke = fdaeVar.invoke();
                } else {
                    ((hne) hnqVar).h = (hne) hnqVar2;
                    ((hne) hnqVar).i = iIntValue;
                    try {
                        objInvoke = fdaeVar.invoke();
                        ((hne) hnqVar).h = null;
                        ((hne) hnqVar).i = 0;
                    } catch (Throwable th) {
                        ((hne) hnqVar).h = null;
                        ((hne) hnqVar).i = 0;
                        throw th;
                    }
                }
                if (objInvoke == null) {
                }
            }
        } finally {
            this.r = z;
            this.G = i;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final long b() {
        return this.A;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v5, types: [hnq, hpz] */
    /* JADX WARN: Type inference failed for: r5v16, types: [hnq, hpz] */
    @Override // defpackage.hml
    public final hml c(int i) {
        hpx hpxVar;
        boolean z;
        v(i);
        if (this.z) {
            hpx hpxVar2 = new hpx(this.f);
            this.O.add(hpxVar2);
            ai(hpxVar2);
            hpxVar2.h(this.M);
            return this;
        }
        hoh hohVarF = hmz.f(this.j, this.s.h);
        Object objN = this.s.n();
        if (fdbq.f(objN, hmk.a)) {
            hpxVar = new hpx(this.f);
            ai(hpxVar);
        } else {
            objN.getClass();
            hpxVar = (hpx) objN;
        }
        if (hohVarF == null) {
            int i2 = hpxVar.a;
            if ((i2 & 64) != 0) {
                hpxVar.a = i2 & (-65);
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        hpxVar.d(z);
        this.O.add(hpxVar);
        hpxVar.h(this.M);
        int i3 = hpxVar.a;
        if ((i3 & 256) != 0) {
            hpxVar.a = i3 & (-257);
            hpxVar.f(true);
            huf hufVar = this.x.a.a;
            hufVar.c(htq.a);
            hue.a(hufVar, 0, hpxVar);
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final ibh d() {
        ibh ibhVar = this.S;
        if (ibhVar != null) {
            return ibhVar;
        }
        hnd hndVar = new hnd(this.f);
        this.S = hndVar;
        return hndVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final Object e(hng hngVar) {
        return hnl.b(ak(), hngVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final Object f() {
        return S();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final fcyh g() {
        return this.y;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final void h(Object obj, fdat fdatVar) {
        if (this.z) {
            huf hufVar = this.Q.a;
            hufVar.c(htu.a);
            hue.a(hufVar, 0, obj);
            fdatVar.getClass();
            fdcm.e(fdatVar, 2);
            hue.a(hufVar, 1, fdatVar);
            return;
        }
        hsn hsnVar = this.x;
        hsnVar.g();
        huf hufVar2 = hsnVar.a.a;
        hufVar2.c(htu.a);
        fdatVar.getClass();
        fdcm.e(fdatVar, 2);
        hue.b(hufVar2, 0, obj, 1, fdatVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final void i() {
        this.h = true;
        this.q = true;
        this.c.f();
        this.t.f();
        hre hreVar = this.u;
        hra hraVar = hreVar.a;
        hreVar.e = hraVar.i;
        hreVar.f = hraVar.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final void j(fdae fdaeVar) {
        aG();
        if (!this.z) {
            hmz.j("createNode() can only be called when inserting");
        }
        int i = this.J.a[r0.b - 1];
        hre hreVar = this.u;
        hlv hlvVarR = hreVar.r(hreVar.s);
        this.H++;
        hso hsoVar = this.Q;
        huf hufVar = hsoVar.a;
        hufVar.c(htd.a);
        hue.a(hufVar, 0, fdaeVar);
        hufVar.c[hufVar.d - hufVar.a[hufVar.b - 1].b] = i;
        hue.a(hufVar, 1, hlvVarR);
        huf hufVar2 = hsoVar.b;
        hufVar2.c(hti.a);
        hufVar2.c[hufVar2.d - hufVar2.a[hufVar2.b - 1].b] = i;
        hue.a(hufVar2, 0, hlvVarR);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final void k(boolean z) {
        if (this.H != 0) {
            hmz.j("No nodes can be emitted before calling dactivateToEndGroup");
        }
        if (this.z) {
            return;
        }
        if (!z) {
            aB();
            return;
        }
        hqz hqzVar = this.s;
        int i = hqzVar.f;
        int i2 = hqzVar.g;
        hsn hsnVar = this.x;
        hsnVar.j(false);
        hsnVar.a.a.c(hsu.a);
        hmz.m(this.j, i, i2);
        this.s.u();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final void l() {
        ab();
        hpx hpxVarP = P();
        if (hpxVarP == null || !hpxVarP.k()) {
            return;
        }
        hpxVarP.a |= 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final void m() {
        ab();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final void n() {
        aa(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final void o() {
        ab();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final void p() {
        ab();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final void q() {
        if (this.n && this.s.h == this.o) {
            this.o = -1;
            this.n = false;
        }
        aa(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final void r(fdae fdaeVar) {
        huf hufVar = this.x.a.a;
        hufVar.c(hto.a);
        hue.a(hufVar, 0, fdaeVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final void s() {
        if (this.H != 0) {
            hmz.j("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (this.z) {
            return;
        }
        hpx hpxVarP = P();
        if (hpxVarP != null && !hpxVarP.i()) {
            hpxVarP.g(true);
        }
        if (this.j.isEmpty()) {
            aB();
        } else {
            aw();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final void t() {
        ad(NetError.ERR_PROXY_AUTH_REQUESTED, null, 0, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final void u(int i, Object obj) {
        ad(i, obj, 0, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final void v(int i) {
        int i2;
        if (this.F != null) {
            ad(i, null, 0, null);
            return;
        }
        aH();
        this.A = Long.rotateLeft(Long.rotateLeft(this.A, 3) ^ i, 3) ^ this.I;
        this.I++;
        hqz hqzVar = this.s;
        if (this.z) {
            hqzVar.q();
            this.u.N(i, hmk.a);
            au(false, null);
            return;
        }
        if (hqzVar.a() == i && ((i2 = hqzVar.f) >= hqzVar.g || (hqzVar.b[(i2 * 5) + 1] & 536870912) == 0)) {
            hqzVar.v();
            au(false, null);
            return;
        }
        if (!hqzVar.A()) {
            int i3 = this.G;
            int i4 = hqzVar.f;
            ax();
            this.x.l(i3, hqzVar.f());
            hmz.m(this.j, i4, hqzVar.f);
        }
        hqzVar.q();
        this.z = true;
        this.B = null;
        at();
        hre hreVar = this.u;
        hreVar.z();
        int i5 = hreVar.q;
        hreVar.N(i, hmk.a);
        this.P = hreVar.r(i5);
        au(false, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final void w(int i) {
        ad(i, null, 0, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final void x() {
        ad(125, null, 2, null);
        this.i = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final void y(Object obj) {
        af(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hml
    public final void z() {
        aG();
        if (this.z) {
            hmz.j("useNode() called while inserting");
        }
        hqz hqzVar = this.s;
        Object objO = hqzVar.o(hqzVar.h);
        hsn hsnVar = this.x;
        hsnVar.d(objO);
        if (this.n && (objO instanceof hmh)) {
            hsnVar.g();
            hsnVar.a.a.c(htx.a);
        }
    }

    @Override // defpackage.hml
    public final void M() {
    }
}
