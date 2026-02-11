package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class fdnw implements fdoa {
    public final fdhy a;
    public final fdhy b;
    public final fdhz c;
    public final fdhz d;
    private final int f;
    private final fdhy g;
    private final fdhy h;
    private final fdhz i;
    private final fdhz j;
    private final fdhz k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdnw(int i) {
        this.f = i;
        if (i < 0) {
            throw new IllegalArgumentException(a.e(i, "Invalid channel capacity: ", ", should be >=0"));
        }
        fdia fdiaVar = fdia.a;
        this.a = new fdhy(0L, fdiaVar);
        this.b = new fdhy(0L, fdiaVar);
        fdoh fdohVar = fdny.a;
        this.g = new fdhy(i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L, fdiaVar);
        this.h = new fdhy(F(), fdiaVar);
        fdoh fdohVar2 = new fdoh(0L, null, this, 3);
        this.c = new fdhz(fdohVar2, fdiaVar);
        this.d = new fdhz(fdohVar2, fdiaVar);
        if (Q()) {
            fdohVar2 = fdny.a;
            fdohVar2.getClass();
        }
        this.i = new fdhz(fdohVar2, fdiaVar);
        this.j = new fdhz(fdny.s, fdiaVar);
        this.k = new fdhz(null, fdiaVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void D(fdne fdneVar, fdoh fdohVar, int i) {
        fdneVar.C(fdohVar, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0031 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0000 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int E(fdoh fdohVar, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object objD = fdohVar.d(i);
            if (objD == null) {
                if (N(j)) {
                    if (z) {
                        if (!fdohVar.k(i, null, fdny.j)) {
                            fdohVar.h(i, false);
                            return 4;
                        }
                    } else if (fdohVar.k(i, null, fdny.d)) {
                        return 1;
                    }
                } else if (z) {
                    if (!fdohVar.k(i, null, fdny.j)) {
                    }
                } else {
                    if (obj2 == null) {
                        return 3;
                    }
                    if (fdohVar.k(i, null, obj2)) {
                        return 2;
                    }
                }
            } else {
                if (objD != fdny.e) {
                    fdzi fdziVar = fdny.k;
                    if (objD == fdziVar) {
                        fdohVar.g(i);
                        return 5;
                    }
                    if (objD == fdny.h) {
                        fdohVar.g(i);
                        return 5;
                    }
                    if (objD == fdny.l) {
                        fdohVar.g(i);
                        f();
                        return 4;
                    }
                    boolean z2 = fdkb.a;
                    fdohVar.g(i);
                    if (objD instanceof fdox) {
                        objD = ((fdox) objD).a;
                    }
                    if (R(objD, obj)) {
                        fdohVar.j(i, fdny.i);
                        return 0;
                    }
                    if (fdohVar.b(i, fdziVar) == fdziVar) {
                        return 5;
                    }
                    fdohVar.h(i, true);
                    return 5;
                }
                if (fdohVar.k(i, objD, fdny.d)) {
                    return 1;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long F() {
        return this.g.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007d, code lost:
    
        r1 = (defpackage.fdoh) r1.o();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final fdoh G(long j) {
        Object objA;
        long j2;
        Object obj = this.i.a;
        fdoh fdohVar = (fdoh) this.c.a;
        if (fdohVar.b > ((fdoh) obj).b) {
            obj = fdohVar;
        }
        fdoh fdohVar2 = (fdoh) this.d.a;
        if (fdohVar2.b > ((fdoh) obj).b) {
            obj = fdohVar2;
        }
        fdxy fdxyVar = (fdxy) obj;
        while (true) {
            Object objM = fdxyVar.m();
            fdzi fdziVar = fdxx.a;
            objA = null;
            if (objM == fdziVar) {
                break;
            }
            fdxy fdxyVar2 = (fdxy) objM;
            if (fdxyVar2 == null) {
                if (fdxyVar.a.d(null, fdziVar)) {
                    break;
                }
            } else {
                fdxyVar = fdxyVar2;
            }
        }
        fdoh fdohVar3 = (fdoh) fdxyVar;
        if (A()) {
            fdoh fdohVar4 = fdohVar3;
            loop1: do {
                int i = fdny.b;
                int i2 = i - 1;
                while (true) {
                    if (i2 < 0) {
                        break;
                    }
                    j2 = (fdohVar4.b * i) + i2;
                    if (j2 < g()) {
                        break loop1;
                    }
                    while (true) {
                        Object objD = fdohVar4.d(i2);
                        if (objD != null && objD != fdny.e) {
                            if (objD == fdny.d) {
                                break loop1;
                            }
                        } else {
                            if (fdohVar4.k(i2, objD, fdny.l)) {
                                fdohVar4.t();
                                break;
                            }
                        }
                    }
                    i2--;
                }
            } while (fdohVar4 != null);
            j2 = -1;
            if (j2 != -1) {
                v(j2);
            }
        }
        loop4: for (fdoh fdohVar5 = fdohVar3; fdohVar5 != null; fdohVar5 = (fdoh) fdohVar5.o()) {
            int i3 = fdny.b;
            for (int i4 = i3 - 1; i4 >= 0; i4--) {
                if ((fdohVar5.b * i3) + i4 < j) {
                    break loop4;
                }
                while (true) {
                    Object objD2 = fdohVar5.d(i4);
                    if (objD2 != null && objD2 != fdny.e) {
                        if (!(objD2 instanceof fdox)) {
                            if (!(objD2 instanceof fdne)) {
                                break;
                            }
                            if (fdohVar5.k(i4, objD2, fdny.l)) {
                                objA = fdyp.a(objA, objD2);
                                fdohVar5.h(i4, true);
                                break;
                            }
                        } else {
                            if (fdohVar5.k(i4, objD2, fdny.l)) {
                                objA = fdyp.a(objA, ((fdox) objD2).a);
                                fdohVar5.h(i4, true);
                                break;
                            }
                        }
                    } else {
                        if (fdohVar5.k(i4, objD2, fdny.l)) {
                            fdohVar5.t();
                            break;
                        }
                    }
                }
            }
        }
        if (objA != null) {
            if (!(objA instanceof ArrayList)) {
                K((fdne) objA);
                return fdohVar3;
            }
            ArrayList arrayList = (ArrayList) objA;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                K((fdne) arrayList.get(size));
            }
        }
        return fdohVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0175, code lost:
    
        I(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0178, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x000f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void H() {
        long j;
        Object obj;
        fdoh fdohVar;
        if (!Q()) {
            fdhz fdhzVar = this.i;
            fdoh fdohVar2 = (fdoh) fdhzVar.a;
            loop0: while (true) {
                fdhy fdhyVar = this.g;
                long jB = fdhyVar.b();
                long j2 = fdny.b;
                long j3 = jB / j2;
                if (h() > jB) {
                    if (fdohVar2.b != j3) {
                        fdnx fdnxVar = fdnx.a;
                        while (true) {
                            Object objA = fdxx.a(fdohVar2, j3, fdnxVar);
                            if (!fdzg.b(objA)) {
                                fdzf fdzfVarA = fdzg.a(objA);
                                while (true) {
                                    fdzf fdzfVar = (fdzf) fdhzVar.a;
                                    obj = objA;
                                    j = jB;
                                    if (fdzfVar.b >= fdzfVarA.b) {
                                        break;
                                    }
                                    if (fdzfVarA.v()) {
                                        if (!fdhzVar.d(fdzfVar, fdzfVarA)) {
                                            if (fdzfVarA.u()) {
                                                fdzfVarA.q();
                                            }
                                            objA = obj;
                                            jB = j;
                                        } else if (fdzfVar.u()) {
                                            fdzfVar.q();
                                        }
                                    }
                                }
                            } else {
                                j = jB;
                                obj = objA;
                                break;
                            }
                            jB = j;
                        }
                        if (fdzg.b(obj)) {
                            f();
                            J(j3, fdohVar2);
                            I(1L);
                        } else {
                            fdohVar = (fdoh) fdzg.a(obj);
                            long j4 = fdohVar.b;
                            if (j4 > j3) {
                                long j5 = j4 * j2;
                                if (fdhyVar.c(j + 1, j5)) {
                                    I(j5 - j);
                                } else {
                                    I(1L);
                                }
                            } else {
                                boolean z = fdkb.a;
                                if (fdohVar == null) {
                                    fdohVar2 = fdohVar;
                                } else {
                                    continue;
                                }
                            }
                        }
                        fdohVar = null;
                        if (fdohVar == null) {
                        }
                    } else {
                        j = jB;
                    }
                    int i = (int) (j % j2);
                    Object objD = fdohVar2.d(i);
                    if (!(objD instanceof fdne) || j < this.b.c || !fdohVar2.k(i, objD, fdny.g)) {
                        while (true) {
                            Object objD2 = fdohVar2.d(i);
                            if (!(objD2 instanceof fdne)) {
                                if (objD2 != fdny.j) {
                                    if (objD2 != null) {
                                        if (objD2 == fdny.d || objD2 == fdny.h || objD2 == fdny.i || objD2 == fdny.k || objD2 == fdny.l) {
                                            break loop0;
                                        } else if (objD2 != fdny.f) {
                                            Objects.toString(objD2);
                                            throw new IllegalStateException("Unexpected cell state: ".concat(objD2.toString()));
                                        }
                                    } else if (fdohVar2.k(i, null, fdny.e)) {
                                        break loop0;
                                    }
                                } else {
                                    break;
                                }
                            } else if (j < this.b.c) {
                                if (fdohVar2.k(i, objD2, new fdox((fdne) objD2))) {
                                    break loop0;
                                }
                            } else if (fdohVar2.k(i, objD2, fdny.g)) {
                                if (S(objD2, fdohVar2, i)) {
                                    fdohVar2.j(i, fdny.d);
                                    break;
                                } else {
                                    fdohVar2.j(i, fdny.j);
                                    fdohVar2.h(i, false);
                                }
                            }
                        }
                    } else if (S(objD, fdohVar2, i)) {
                        fdohVar2.j(i, fdny.d);
                        break;
                    } else {
                        fdohVar2.j(i, fdny.j);
                        fdohVar2.h(i, false);
                        I(1L);
                    }
                } else {
                    if (fdohVar2.b < j3 && fdohVar2.n() != null) {
                        J(j3, fdohVar2);
                    }
                    I(1L);
                    return;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final void I(long j) {
        fdhy fdhyVar = this.h;
        if ((fdhyVar.a(j) & 4611686018427387904L) != 0) {
            while ((fdhyVar.c & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void J(long j, fdoh fdohVar) {
        fdoh fdohVar2;
        fdoh fdohVar3;
        while (fdohVar.b < j && (fdohVar3 = (fdoh) fdohVar.n()) != null) {
            fdohVar = fdohVar3;
        }
        while (true) {
            if (!fdohVar.r() || (fdohVar2 = (fdoh) fdohVar.n()) == null) {
                fdhz fdhzVar = this.i;
                while (true) {
                    fdzf fdzfVar = (fdzf) fdhzVar.a;
                    if (fdzfVar.b >= ((fdzf) fdohVar).b) {
                        return;
                    }
                    if (fdohVar.v()) {
                        if (fdhzVar.d(fdzfVar, fdohVar)) {
                            if (fdzfVar.u()) {
                                fdzfVar.q();
                                return;
                            }
                            return;
                        } else if (fdohVar.u()) {
                            fdohVar.q();
                        }
                    }
                }
            } else {
                fdohVar = fdohVar2;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void K(fdne fdneVar) {
        M(fdneVar, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void L(fdne fdneVar) {
        M(fdneVar, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void M(fdne fdneVar, boolean z) {
        if (fdneVar instanceof fdnr) {
            throw null;
        }
        if (fdneVar instanceof fdis) {
            ((fcxy) fdneVar).w(fctl.a(z ? p() : q()));
            return;
        }
        if (fdneVar instanceof fdot) {
            ((fdot) fdneVar).a.w(new fdog(new fdoe(o())));
            return;
        }
        if (!(fdneVar instanceof fdnq)) {
            if (fdneVar instanceof fear) {
                ((fear) fdneVar).j(this, fdny.l);
                return;
            } else {
                Objects.toString(fdneVar);
                throw new IllegalStateException("Unexpected waiter: ".concat(String.valueOf(fdneVar)));
            }
        }
        fdnq fdnqVar = (fdnq) fdneVar;
        fdiu fdiuVar = fdnqVar.b;
        fdiuVar.getClass();
        fdnqVar.b = null;
        fdnqVar.a = fdny.l;
        Throwable thO = fdnqVar.c.o();
        if (thO == null) {
            fdiuVar.w(false);
            return;
        }
        if (fdkb.b) {
            thO = fdzh.a(thO, fdiuVar);
        }
        fdiuVar.w(fctl.a(thO));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean N(long j) {
        return j < F() || j < g() + ((long) this.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x009d, code lost:
    
        r12 = (defpackage.fdoh) r12.o();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0106, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean O(long j, boolean z) {
        int i = (int) (j >> 60);
        if (i == 0 || i == 1) {
            return false;
        }
        if (i != 2) {
            if (i != 3) {
                throw new IllegalStateException(a.g(i, "unexpected close status: "));
            }
            fdoh fdohVarG = G(j & 1152921504606846975L);
            Object objA = null;
            loop0: do {
                int i2 = fdny.b;
                int i3 = i2 - 1;
                while (true) {
                    if (i3 < 0) {
                        break;
                    }
                    long j2 = fdohVarG.b * i2;
                    while (true) {
                        Object objD = fdohVarG.d(i3);
                        if (objD == fdny.i) {
                            break loop0;
                        }
                        long j3 = i3 + j2;
                        if (objD == fdny.d) {
                            if (j3 < g()) {
                                break loop0;
                            }
                            if (fdohVarG.k(i3, objD, fdny.l)) {
                                fdohVarG.g(i3);
                                fdohVarG.t();
                                break;
                            }
                        } else if (objD == fdny.e || objD == null) {
                            if (fdohVarG.k(i3, objD, fdny.l)) {
                                fdohVarG.t();
                                break;
                            }
                        } else if (!(objD instanceof fdne) && !(objD instanceof fdox)) {
                            fdzi fdziVar = fdny.g;
                            if (objD == fdziVar || objD == fdny.f) {
                                break loop0;
                            }
                            if (objD != fdziVar) {
                                break;
                            }
                        } else {
                            if (j3 < g()) {
                                break loop0;
                            }
                            fdne fdneVar = objD instanceof fdox ? ((fdox) objD).a : (fdne) objD;
                            if (fdohVarG.k(i3, objD, fdny.l)) {
                                objA = fdyp.a(objA, fdneVar);
                                fdohVarG.g(i3);
                                fdohVarG.t();
                                break;
                            }
                        }
                    }
                    i3--;
                }
            } while (fdohVarG != null);
            if (objA != null) {
                if (objA instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) objA;
                    int size = arrayList.size();
                    while (true) {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        L((fdne) arrayList.get(size));
                    }
                } else {
                    L((fdne) objA);
                }
            }
            return true;
        }
        G(j & 1152921504606846975L);
        if (!z) {
            return true;
        }
        while (true) {
            fdhz fdhzVar = this.d;
            fdoh fdohVarS = (fdoh) fdhzVar.a;
            long jG = g();
            if (h() <= jG) {
                break;
            }
            long j4 = fdny.b;
            long j5 = jG / j4;
            if (fdohVarS.b == j5 || (fdohVarS = s(j5, fdohVarS)) != null) {
                fdohVarS.p();
                int i4 = (int) (jG % j4);
                while (true) {
                    Object objD2 = fdohVarS.d(i4);
                    if (objD2 == null || objD2 == fdny.e) {
                        if (fdohVarS.k(i4, objD2, fdny.h)) {
                            H();
                            break;
                        }
                    } else {
                        if (objD2 == fdny.d) {
                            return false;
                        }
                        if (objD2 != fdny.j && objD2 != fdny.l && objD2 != fdny.i && objD2 != fdny.h) {
                            if (objD2 == fdny.g) {
                                return false;
                            }
                            if (objD2 != fdny.f && jG == g()) {
                                return false;
                            }
                        }
                    }
                }
                this.b.c(jG, 1 + jG);
            } else if (((fdoh) fdhzVar.a).b < j5) {
                break;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean P(long j) {
        return O(j, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean Q() {
        long jF = F();
        return jF == 0 || jF == Long.MAX_VALUE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean R(Object obj, Object obj2) {
        if (obj instanceof fear) {
            return ((fear) obj).j(this, obj2);
        }
        if (obj instanceof fdot) {
            obj.getClass();
            return fdny.c(((fdot) obj).a, new fdog(obj2));
        }
        if (!(obj instanceof fdnq)) {
            if (obj instanceof fdis) {
                obj.getClass();
                return fdny.c((fdis) obj, obj2);
            }
            Objects.toString(obj);
            throw new IllegalStateException("Unexpected receiver type: ".concat(String.valueOf(obj)));
        }
        obj.getClass();
        fdnq fdnqVar = (fdnq) obj;
        fdiu fdiuVar = fdnqVar.b;
        fdiuVar.getClass();
        fdnqVar.b = null;
        fdnqVar.a = obj2;
        return fdny.c(fdiuVar, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean S(Object obj, fdoh fdohVar, int i) {
        if (obj instanceof fdis) {
            obj.getClass();
            return fdny.c((fdis) obj, fctx.a);
        }
        if (!(obj instanceof fear)) {
            if (obj instanceof fdnr) {
                throw null;
            }
            Objects.toString(obj);
            throw new IllegalStateException("Unexpected waiter: ".concat(String.valueOf(obj)));
        }
        obj.getClass();
        int iC = ((feaq) obj).c(this, fctx.a);
        char c = iC != 0 ? iC != 1 ? iC != 2 ? (char) 4 : (char) 3 : (char) 2 : (char) 1;
        if (c != 2) {
            return c == 1;
        }
        fdohVar.g(i);
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object T(fcxy fcxyVar) {
        fdiu fdiuVar = new fdiu(fcym.c(fcxyVar), 1);
        fdiuVar.B();
        Throwable thQ = q();
        if (fdkb.b) {
            thQ = fdzh.a(thQ, fdiuVar);
        }
        fdiuVar.w(fctl.a(thQ));
        Object objM = fdiuVar.m();
        fcyl fcylVar = fcyl.a;
        if (objM == fcylVar) {
            fcxyVar.getClass();
        }
        return objM == fcylVar ? objM : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: fdis */
    /* JADX WARN: Multi-variable type inference failed */
    private final void U(fdis fdisVar) {
        Throwable thQ = q();
        if (fdkb.b) {
            thQ = fdzh.a(thQ, fdisVar);
        }
        fdisVar.w(fctl.a(thQ));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void V(fdne fdneVar, fdoh fdohVar, int i) {
        fdneVar.C(fdohVar, i + fdny.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object k(fdnw fdnwVar, fcxy fcxyVar) throws Throwable {
        fdnu fdnuVar;
        fdoh fdohVar;
        if (fcxyVar instanceof fdnu) {
            fdnuVar = (fdnu) fcxyVar;
            int i = fdnuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdnuVar.c = i - Integer.MIN_VALUE;
            } else {
                fdnuVar = new fdnu(fdnwVar, fcxyVar);
            }
        }
        fdnu fdnuVar2 = fdnuVar;
        Object obj = fdnuVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdnuVar2.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return ((fdog) obj).b;
        }
        fctl.b(obj);
        fdoh fdohVar2 = (fdoh) fdnwVar.d.a;
        while (!fdnwVar.y()) {
            long jB = fdnwVar.b.b();
            long j = fdny.b;
            long j2 = jB / j;
            int i3 = (int) (jB % j);
            if (fdohVar2.b != j2) {
                fdoh fdohVarS = fdnwVar.s(j2, fdohVar2);
                if (fdohVarS != null) {
                    fdohVar = fdohVarS;
                } else {
                    continue;
                }
            } else {
                fdohVar = fdohVar2;
            }
            fdnw fdnwVar2 = fdnwVar;
            Object objN = fdnwVar2.n(fdohVar, i3, jB, null);
            if (objN == fdny.m) {
                throw new IllegalStateException("unexpected");
            }
            if (objN != fdny.o) {
                if (objN != fdny.n) {
                    fdohVar.p();
                    return objN;
                }
                fdnuVar2.c = 1;
                Object objL = fdnwVar2.l(fdohVar, i3, jB, fdnuVar2);
                return objL == fcylVar ? fcylVar : objL;
            }
            if (jB < fdnwVar2.h()) {
                fdohVar.p();
            }
            fdnwVar = fdnwVar2;
            fdohVar2 = fdohVar;
        }
        return new fdoe(fdnwVar.o());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected boolean A() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdou
    public final feam B() {
        fdns fdnsVar = fdns.a;
        fdcm.e(fdnsVar, 3);
        fdnt fdntVar = fdnt.a;
        fdcm.e(fdntVar, 3);
        return new feam(this, fdnsVar, fdntVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0135 A[RETURN] */
    @Override // defpackage.fdow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(Object obj, fcxy fcxyVar) {
        fctx fctxVar;
        Object objM;
        fcyl fcylVar;
        fdhz fdhzVar = this.c;
        fdoh fdohVar = (fdoh) fdhzVar.a;
        while (true) {
            fdhy fdhyVar = this.a;
            long jB = fdhyVar.b();
            long j = jB & 1152921504606846975L;
            boolean z = z(jB);
            long j2 = fdny.b;
            long j3 = j / j2;
            int i = (int) (j % j2);
            if (fdohVar.b != j3) {
                fdoh fdohVarU = u(j3, fdohVar);
                if (fdohVarU != null) {
                    fdohVar = fdohVarU;
                } else if (z) {
                    Object objT = T(fcxyVar);
                    if (objT == fcyl.a) {
                        return objT;
                    }
                }
            }
            int iC = c(fdohVar, i, obj, j, null, z);
            if (iC == 0) {
                fdohVar.p();
                break;
            }
            if (iC == 1) {
                break;
            }
            if (iC != 2) {
                if (iC == 3) {
                    fdiu fdiuVarA = fdiw.a(fcym.c(fcxyVar));
                    try {
                        int iC2 = c(fdohVar, i, obj, j, fdiuVarA, false);
                        if (iC2 == 0) {
                            fdohVar.p();
                            fctxVar = fctx.a;
                        } else if (iC2 != 1) {
                            if (iC2 != 2) {
                                if (iC2 != 4) {
                                    String str = "unexpected";
                                    if (iC2 != 5) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    fdohVar.p();
                                    fdoh fdohVar2 = (fdoh) fdhzVar.a;
                                    while (true) {
                                        long jB2 = fdhyVar.b();
                                        long j4 = jB2 & 1152921504606846975L;
                                        boolean z2 = z(jB2);
                                        long j5 = j4 / j2;
                                        long j6 = j2;
                                        int i2 = (int) (j4 % j6);
                                        if (fdohVar2.b != j5) {
                                            fdoh fdohVarU2 = u(j5, fdohVar2);
                                            if (fdohVarU2 != null) {
                                                fdohVar2 = fdohVarU2;
                                            } else {
                                                if (z2) {
                                                    break;
                                                }
                                                j2 = j6;
                                            }
                                        }
                                        String str2 = str;
                                        int iC3 = c(fdohVar2, i2, obj, j4, fdiuVarA, z2);
                                        if (iC3 == 0) {
                                            fdohVar2.p();
                                            fctxVar = fctx.a;
                                            break;
                                        }
                                        if (iC3 == 1) {
                                            fctxVar = fctx.a;
                                            break;
                                        }
                                        if (iC3 != 2) {
                                            if (iC3 == 3) {
                                                throw new IllegalStateException(str2);
                                            }
                                            if (iC3 != 4) {
                                                fdohVar2.p();
                                                str = str2;
                                                j2 = j6;
                                            } else if (j4 < g()) {
                                                fdohVar2.p();
                                            }
                                        } else if (z2) {
                                            fdohVar2.t();
                                        } else {
                                            V(fdiuVarA, fdohVar2, i2);
                                        }
                                    }
                                } else if (j < g()) {
                                    fdohVar.p();
                                }
                                U(fdiuVarA);
                            } else {
                                V(fdiuVarA, fdohVar, i);
                            }
                            objM = fdiuVarA.m();
                            fcylVar = fcyl.a;
                            if (objM == fcylVar) {
                                fcxyVar.getClass();
                            }
                            if (objM != fcylVar) {
                                objM = fctx.a;
                            }
                            if (objM == fcylVar) {
                                return objM;
                            }
                        } else {
                            fctxVar = fctx.a;
                        }
                        fdiuVarA.w(fctxVar);
                        objM = fdiuVarA.m();
                        fcylVar = fcyl.a;
                        if (objM == fcylVar) {
                        }
                        if (objM != fcylVar) {
                        }
                        if (objM == fcylVar) {
                        }
                    } catch (Throwable th) {
                        fdiuVarA.E();
                        throw th;
                    }
                } else if (iC != 4) {
                    fdohVar.p();
                } else {
                    if (j < g()) {
                        fdohVar.p();
                    }
                    Object objT2 = T(fcxyVar);
                    if (objT2 == fcyl.a) {
                        return objT2;
                    }
                }
            } else if (z) {
                fdohVar.t();
                Object objT3 = T(fcxyVar);
                if (objT3 == fcyl.a) {
                    return objT3;
                }
            } else {
                boolean z3 = fdkb.a;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdow
    public Object b(Object obj) {
        fdoh fdohVar;
        fdhy fdhyVar = this.a;
        long j = fdhyVar.c;
        if (!z(j) && !N(j & 1152921504606846975L)) {
            return fdog.a;
        }
        fdhz fdhzVar = this.c;
        fdzi fdziVar = fdny.j;
        fdoh fdohVar2 = (fdoh) fdhzVar.a;
        while (true) {
            long jB = fdhyVar.b();
            long j2 = jB & 1152921504606846975L;
            boolean z = z(jB);
            long j3 = fdny.b;
            long j4 = j2 / j3;
            int i = (int) (j2 % j3);
            if (fdohVar2.b != j4) {
                fdoh fdohVarU = u(j4, fdohVar2);
                if (fdohVarU != null) {
                    fdohVar = fdohVarU;
                } else if (z) {
                    return new fdoe(q());
                }
            } else {
                fdohVar = fdohVar2;
            }
            Object obj2 = obj;
            int iC = c(fdohVar, i, obj2, j2, fdziVar, z);
            fdohVar2 = fdohVar;
            if (iC == 0) {
                fdohVar2.p();
                return fctx.a;
            }
            if (iC == 1) {
                return fctx.a;
            }
            if (iC == 2) {
                if (z) {
                    fdohVar2.t();
                    return new fdoe(q());
                }
                fdohVar2.t();
                return fdog.a;
            }
            if (iC == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iC == 4) {
                if (j2 < g()) {
                    fdohVar2.p();
                }
                return new fdoe(q());
            }
            fdohVar2.p();
            obj = obj2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int c(fdoh fdohVar, int i, Object obj, long j, Object obj2, boolean z) {
        fdohVar.i(i, obj);
        if (z) {
            return E(fdohVar, i, obj, j, obj2, true);
        }
        Object objD = fdohVar.d(i);
        if (objD == null) {
            if (N(j)) {
                if (fdohVar.k(i, null, fdny.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (fdohVar.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (objD instanceof fdne) {
            fdohVar.g(i);
            if (R(objD, obj)) {
                fdohVar.j(i, fdny.i);
                return 0;
            }
            fdzi fdziVar = fdny.k;
            if (fdohVar.b(i, fdziVar) == fdziVar) {
                return 5;
            }
            fdohVar.h(i, true);
            return 5;
        }
        return E(fdohVar, i, obj, j, obj2, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdow
    public final void d(fdap fdapVar) {
        fdzi fdziVar;
        fdhz fdhzVar = this.k;
        if (fdhzVar.d(null, fdapVar)) {
            return;
        }
        do {
            Object obj = fdhzVar.a;
            fdziVar = fdny.q;
            if (obj != fdziVar) {
                if (obj == fdny.r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                Objects.toString(obj);
                throw new IllegalStateException("Another handler is already registered: ".concat(String.valueOf(obj)));
            }
        } while (!fdhzVar.d(fdziVar, fdny.r));
        fdapVar.invoke(o());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdow
    public final boolean e(Throwable th) {
        return x(th, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdow
    public final boolean f() {
        return z(this.a.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long g() {
        return this.b.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long h() {
        return this.a.c & 1152921504606846975L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdou
    public final Object i(fcxy fcxyVar) throws Throwable {
        fdoh fdohVarS;
        fdnw fdnwVar = this;
        fdhz fdhzVar = fdnwVar.d;
        fdoh fdohVar = (fdoh) fdhzVar.a;
        while (!fdnwVar.y()) {
            fdhy fdhyVar = fdnwVar.b;
            long jB = fdhyVar.b();
            long j = fdny.b;
            long j2 = jB / j;
            int i = (int) (jB % j);
            if (fdohVar.b != j2) {
                fdoh fdohVarS2 = fdnwVar.s(j2, fdohVar);
                if (fdohVarS2 != null) {
                    fdohVar = fdohVarS2;
                } else {
                    continue;
                }
            }
            Object objN = fdnwVar.n(fdohVar, i, jB, null);
            fdzi fdziVar = fdny.m;
            if (objN == fdziVar) {
                throw new IllegalStateException("unexpected");
            }
            fdzi fdziVar2 = fdny.o;
            if (objN != fdziVar2) {
                fdzi fdziVar3 = fdny.n;
                if (objN != fdziVar3) {
                    fdohVar.p();
                    return objN;
                }
                fdiu fdiuVarA = fdiw.a(fcym.c(fcxyVar));
                fdnw fdnwVar2 = this;
                try {
                    Object objN2 = fdnwVar2.n(fdohVar, i, jB, fdiuVarA);
                    if (objN2 == fdziVar) {
                        D(fdiuVarA, fdohVar, i);
                    } else if (objN2 == fdziVar2) {
                        if (jB < fdnwVar2.h()) {
                            fdohVar.p();
                        }
                        fdoh fdohVar2 = (fdoh) fdhzVar.a;
                        while (true) {
                            if (fdnwVar2.y()) {
                                fdiuVarA.w(fctl.a(fdnwVar2.p()));
                                break;
                            }
                            long jB2 = fdhyVar.b();
                            long j3 = jB2 / j;
                            int i2 = (int) (jB2 % j);
                            if (fdohVar2.b != j3) {
                                fdohVarS = fdnwVar2.s(j3, fdohVar2);
                                if (fdohVarS == null) {
                                    continue;
                                }
                            } else {
                                fdohVarS = fdohVar2;
                            }
                            Object objN3 = fdnwVar2.n(fdohVarS, i2, jB2, fdiuVarA);
                            if (objN3 == fdziVar) {
                                D(fdiuVarA, fdohVarS, i2);
                                break;
                            }
                            if (objN3 == fdziVar2) {
                                if (jB2 < h()) {
                                    fdohVarS.p();
                                }
                                fdnwVar2 = this;
                                fdohVar2 = fdohVarS;
                            } else {
                                if (objN3 == fdziVar3) {
                                    throw new IllegalStateException("unexpected");
                                }
                                fdohVarS.p();
                                fdiuVarA.f(objN3, null);
                            }
                        }
                    } else {
                        fdohVar.p();
                        fdiuVarA.f(objN2, null);
                    }
                    Object objM = fdiuVarA.m();
                    if (objM == fcyl.a) {
                        fcxyVar.getClass();
                    }
                    return objM;
                } catch (Throwable th) {
                    fdiuVarA.E();
                    throw th;
                }
            }
            if (jB < h()) {
                fdohVar.p();
            }
            fdnwVar = this;
        }
        throw fdzh.b(p());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdou
    public final Object j(fcxy fcxyVar) {
        return k(this, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(fdoh fdohVar, int i, long j, fcxy fcxyVar) throws Throwable {
        fdnv fdnvVar;
        fdog fdogVar;
        fdoh fdohVarS;
        fdnw fdnwVar = this;
        if (fcxyVar instanceof fdnv) {
            fdnvVar = (fdnv) fcxyVar;
            int i2 = fdnvVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fdnvVar.c = i2 - Integer.MIN_VALUE;
            } else {
                fdnvVar = new fdnv(fdnwVar, fcxyVar);
            }
        }
        Object objM = fdnvVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = fdnvVar.c;
        if (i3 == 0) {
            fctl.b(objM);
            fdnvVar.c = 1;
            fdiu fdiuVarA = fdiw.a(fcym.c(fdnvVar));
            try {
                fdot fdotVar = new fdot(fdiuVarA);
                Object objN = fdnwVar.n(fdohVar, i, j, fdotVar);
                fdzi fdziVar = fdny.m;
                if (objN == fdziVar) {
                    D(fdotVar, fdohVar, i);
                } else {
                    fdzi fdziVar2 = fdny.o;
                    if (objN == fdziVar2) {
                        if (j < fdnwVar.h()) {
                            fdohVar.p();
                        }
                        fdoh fdohVar2 = (fdoh) fdnwVar.d.a;
                        while (true) {
                            if (fdnwVar.y()) {
                                fdiuVarA.w(new fdog(new fdoe(fdnwVar.o())));
                                break;
                            }
                            long jB = fdnwVar.b.b();
                            long j2 = fdny.b;
                            long j3 = jB / j2;
                            int i4 = (int) (jB % j2);
                            if (fdohVar2.b != j3) {
                                fdohVarS = fdnwVar.s(j3, fdohVar2);
                                if (fdohVarS == null) {
                                    continue;
                                }
                            } else {
                                fdohVarS = fdohVar2;
                            }
                            Object objN2 = fdnwVar.n(fdohVarS, i4, jB, fdotVar);
                            if (objN2 == fdziVar) {
                                D(fdotVar, fdohVarS, i4);
                                break;
                            }
                            if (objN2 == fdziVar2) {
                                if (jB < h()) {
                                    fdohVarS.p();
                                }
                                fdnwVar = this;
                                fdohVar2 = fdohVarS;
                            } else {
                                if (objN2 == fdny.n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                fdohVarS.p();
                                fdogVar = new fdog(objN2);
                            }
                        }
                    } else {
                        fdohVar.p();
                        fdogVar = new fdog(objN);
                    }
                    fdiuVarA.f(fdogVar, null);
                }
                objM = fdiuVarA.m();
                if (objM == fcylVar) {
                    return fcylVar;
                }
            } catch (Throwable th) {
                fdiuVarA.E();
                throw th;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objM);
        }
        return ((fdog) objM).b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdou
    public final Object m() {
        fdoh fdohVar;
        fdhy fdhyVar = this.b;
        long j = fdhyVar.c;
        long j2 = this.a.c;
        if (P(j2)) {
            return new fdoe(o());
        }
        if (j >= (j2 & 1152921504606846975L)) {
            return fdog.a;
        }
        fdhz fdhzVar = this.d;
        fdzi fdziVar = fdny.k;
        fdoh fdohVar2 = (fdoh) fdhzVar.a;
        while (!y()) {
            long jB = fdhyVar.b();
            long j3 = fdny.b;
            long j4 = jB / j3;
            int i = (int) (jB % j3);
            if (fdohVar2.b != j4) {
                fdoh fdohVarS = s(j4, fdohVar2);
                if (fdohVarS != null) {
                    fdohVar = fdohVarS;
                } else {
                    continue;
                }
            } else {
                fdohVar = fdohVar2;
            }
            Object objN = n(fdohVar, i, jB, fdziVar);
            fdoh fdohVar3 = fdohVar;
            if (objN == fdny.m) {
                w(jB);
                fdohVar3.t();
                return fdog.a;
            }
            if (objN != fdny.o) {
                if (objN == fdny.n) {
                    throw new IllegalStateException("unexpected");
                }
                fdohVar3.p();
                return objN;
            }
            if (jB < h()) {
                fdohVar3.p();
            }
            fdohVar2 = fdohVar3;
        }
        return new fdoe(o());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object n(fdoh fdohVar, int i, long j, Object obj) {
        Object objD = fdohVar.d(i);
        if (objD == null) {
            if (j >= (this.a.c & 1152921504606846975L)) {
                if (obj == null) {
                    return fdny.n;
                }
                if (fdohVar.k(i, null, obj)) {
                    H();
                    return fdny.m;
                }
            }
        } else if (objD == fdny.d && fdohVar.k(i, objD, fdny.i)) {
            H();
            return fdohVar.e(i);
        }
        while (true) {
            Object objD2 = fdohVar.d(i);
            if (objD2 == null || objD2 == fdny.e) {
                if (j < (this.a.c & 1152921504606846975L)) {
                    if (fdohVar.k(i, objD2, fdny.h)) {
                        H();
                        return fdny.o;
                    }
                } else {
                    if (obj == null) {
                        return fdny.n;
                    }
                    if (fdohVar.k(i, objD2, obj)) {
                        H();
                        return fdny.m;
                    }
                }
            } else if (objD2 != fdny.d) {
                fdzi fdziVar = fdny.j;
                if (objD2 == fdziVar) {
                    return fdny.o;
                }
                if (objD2 == fdny.h) {
                    return fdny.o;
                }
                if (objD2 == fdny.l) {
                    H();
                    return fdny.o;
                }
                if (objD2 != fdny.g && fdohVar.k(i, objD2, fdny.f)) {
                    boolean z = objD2 instanceof fdox;
                    if (z) {
                        objD2 = ((fdox) objD2).a;
                    }
                    if (S(objD2, fdohVar, i)) {
                        fdohVar.j(i, fdny.i);
                        H();
                        return fdohVar.e(i);
                    }
                    fdohVar.j(i, fdziVar);
                    fdohVar.h(i, false);
                    if (z) {
                        H();
                    }
                    return fdny.o;
                }
            } else if (fdohVar.k(i, objD2, fdny.i)) {
                H();
                return fdohVar.e(i);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final Throwable o() {
        return (Throwable) this.j.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Throwable p() {
        Throwable thO = o();
        return thO == null ? new fdol() : thO;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final Throwable q() {
        Throwable thO = o();
        return thO == null ? new fdom("Channel was closed") : thO;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdou
    public final fdoc r() {
        return new fdnq(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fdoh s(long j, fdoh fdohVar) {
        Object objA;
        long j2;
        long j3;
        fdoh fdohVar2 = fdny.a;
        fdnx fdnxVar = fdnx.a;
        loop0: while (true) {
            objA = fdxx.a(fdohVar, j, fdnxVar);
            if (!fdzg.b(objA)) {
                fdzf fdzfVarA = fdzg.a(objA);
                while (true) {
                    fdhz fdhzVar = this.d;
                    fdzf fdzfVar = (fdzf) fdhzVar.a;
                    if (fdzfVar.b >= fdzfVarA.b) {
                        break loop0;
                    }
                    if (fdzfVarA.v()) {
                        if (fdhzVar.d(fdzfVar, fdzfVarA)) {
                            if (fdzfVar.u()) {
                                fdzfVar.q();
                            }
                        } else if (fdzfVarA.u()) {
                            fdzfVarA.q();
                        }
                    }
                }
            } else {
                break;
            }
        }
        if (fdzg.b(objA)) {
            f();
            if (fdohVar.b * fdny.b >= h()) {
                return null;
            }
            fdohVar.p();
            return null;
        }
        fdoh fdohVar3 = (fdoh) fdzg.a(objA);
        if (!Q() && j <= F() / fdny.b) {
            fdhz fdhzVar2 = this.i;
            while (true) {
                fdzf fdzfVar2 = (fdzf) fdhzVar2.a;
                if (fdzfVar2.b >= ((fdzf) fdohVar3).b || !fdohVar3.v()) {
                    break;
                }
                if (fdhzVar2.d(fdzfVar2, fdohVar3)) {
                    if (fdzfVar2.u()) {
                        fdzfVar2.q();
                    }
                } else if (fdohVar3.u()) {
                    fdohVar3.q();
                }
            }
        }
        long j4 = fdohVar3.b;
        if (j4 <= j) {
            boolean z = fdkb.a;
            return fdohVar3;
        }
        long j5 = fdny.b;
        fdhy fdhyVar = this.b;
        do {
            j2 = j4 * j5;
            j3 = fdhyVar.c;
            if (j3 >= j2) {
                break;
            }
        } while (!fdhyVar.c(j3, j2));
        if (j2 >= h()) {
            return null;
        }
        fdohVar3.p();
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdou
    public final void t(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        x(cancellationException, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0198, code lost:
    
        r4 = (defpackage.fdoh) r4.n();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x019f, code lost:
    
        if (r4 != null) goto L93;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i = (int) (this.a.c >> 60);
        if (i == 2) {
            sb.append("closed,");
        } else if (i == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.f + ",");
        sb.append("data=[");
        int i2 = 0;
        List listG = fcva.g((fdoh) this.d.a, (fdoh) this.c.a, (fdoh) this.i.a);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listG) {
            if (((fdoh) obj) != fdny.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((fdoh) next).b;
            do {
                Object next2 = it.next();
                long j2 = ((fdoh) next2).b;
                if (j > j2) {
                    j = j2;
                }
                if (j > j2) {
                    next = next2;
                }
            } while (it.hasNext());
        }
        fdoh fdohVar = (fdoh) next;
        long jG = g();
        long jH = h();
        loop2: while (true) {
            int i3 = fdny.b;
            int i4 = i2;
            while (true) {
                if (i4 >= i3) {
                    break;
                }
                long j3 = (fdohVar.b * i3) + i4;
                if (j3 >= jH && j3 >= jG) {
                    break loop2;
                }
                Object objD = fdohVar.d(i4);
                Object objC = fdohVar.c(i4);
                if (objD instanceof fdis) {
                    string = (j3 >= jG || j3 < jH) ? (j3 >= jH || j3 < jG) ? "cont" : "send" : "receive";
                } else if (objD instanceof fear) {
                    string = (j3 >= jG || j3 < jH) ? (j3 >= jH || j3 < jG) ? "select" : "onSend" : "onReceive";
                } else if (objD instanceof fdot) {
                    string = "receiveCatching";
                } else if (objD instanceof fdnr) {
                    string = "sendBroadcast";
                } else if (objD instanceof fdox) {
                    string = a.h(objD, "EB(", ")");
                } else if (fdbq.f(objD, fdny.f) || fdbq.f(objD, fdny.g)) {
                    string = "resuming_sender";
                } else if (objD == null || fdbq.f(objD, fdny.e) || fdbq.f(objD, fdny.i) || fdbq.f(objD, fdny.h) || fdbq.f(objD, fdny.k) || fdbq.f(objD, fdny.j) || fdbq.f(objD, fdny.l)) {
                    i4++;
                } else {
                    string = objD.toString();
                }
                if (objC != null) {
                    sb.append("(" + string + "," + objC + "),");
                } else {
                    sb.append(String.valueOf(string).concat(","));
                }
                i4++;
            }
            i2 = 0;
        }
        if (fdgn.W(sb) == ',') {
            sb.deleteCharAt(sb.length() - 1).getClass();
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fdoh u(long j, fdoh fdohVar) {
        Object objA;
        long j2;
        long j3;
        long j4;
        fdoh fdohVar2 = fdny.a;
        fdnx fdnxVar = fdnx.a;
        loop0: while (true) {
            objA = fdxx.a(fdohVar, j, fdnxVar);
            if (!fdzg.b(objA)) {
                fdzf fdzfVarA = fdzg.a(objA);
                while (true) {
                    fdhz fdhzVar = this.c;
                    fdzf fdzfVar = (fdzf) fdhzVar.a;
                    if (fdzfVar.b >= fdzfVarA.b) {
                        break loop0;
                    }
                    if (fdzfVarA.v()) {
                        if (fdhzVar.d(fdzfVar, fdzfVarA)) {
                            if (fdzfVar.u()) {
                                fdzfVar.q();
                            }
                        } else if (fdzfVarA.u()) {
                            fdzfVarA.q();
                        }
                    }
                }
            } else {
                break;
            }
        }
        if (fdzg.b(objA)) {
            f();
            if (fdohVar.b * fdny.b >= g()) {
                return null;
            }
            fdohVar.p();
            return null;
        }
        fdoh fdohVar3 = (fdoh) fdzg.a(objA);
        long j5 = fdohVar3.b;
        if (j5 <= j) {
            boolean z = fdkb.a;
            return fdohVar3;
        }
        long j6 = fdny.b;
        fdhy fdhyVar = this.a;
        do {
            j2 = j5 * j6;
            j3 = fdhyVar.c;
            j4 = 1152921504606846975L & j3;
            if (j4 >= j2) {
                break;
            }
        } while (!fdhyVar.c(j3, fdny.b(j4, (int) (j3 >> 60))));
        if (j2 >= g()) {
            return null;
        }
        fdohVar3.p();
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void v(long j) {
        fdoh fdohVar;
        boolean z = fdkb.a;
        fdoh fdohVar2 = (fdoh) this.d.a;
        while (true) {
            fdhy fdhyVar = this.b;
            int i = this.f;
            long j2 = fdhyVar.c;
            if (j < Math.max(i + j2, F())) {
                return;
            }
            if (fdhyVar.c(j2, 1 + j2)) {
                long j3 = fdny.b;
                long j4 = j2 / j3;
                int i2 = (int) (j2 % j3);
                if (fdohVar2.b != j4) {
                    fdoh fdohVarS = s(j4, fdohVar2);
                    if (fdohVarS != null) {
                        fdohVar = fdohVarS;
                    }
                } else {
                    fdohVar = fdohVar2;
                }
                if (n(fdohVar, i2, j2, null) != fdny.o || j2 < h()) {
                    fdohVar.p();
                }
                fdohVar2 = fdohVar;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void w(long j) {
        long j2;
        long j3;
        if (Q()) {
            return;
        }
        while (F() <= j) {
        }
        int i = fdny.c;
        for (int i2 = 0; i2 < i; i2++) {
            long jF = F();
            if (jF == (4611686018427387903L & this.h.c) && jF == F()) {
                return;
            }
        }
        fdhy fdhyVar = this.h;
        do {
            j2 = fdhyVar.c;
        } while (!fdhyVar.c(j2, fdny.a(j2 & 4611686018427387903L, true)));
        while (true) {
            long jF2 = F();
            long j4 = fdhyVar.c;
            long j5 = j4 & 4611686018427387903L;
            long j6 = 4611686018427387904L & j4;
            if (jF2 == j5 && jF2 == F()) {
                break;
            } else if (j6 == 0) {
                fdhyVar.c(j4, fdny.a(j5, true));
            }
        }
        do {
            j3 = fdhyVar.c;
        } while (!fdhyVar.c(j3, fdny.a(j3 & 4611686018427387903L, false)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final boolean x(Throwable th, boolean z) {
        long j;
        long jB;
        Object obj;
        long j2;
        long j3;
        if (z) {
            fdhy fdhyVar = this.a;
            do {
                j3 = fdhyVar.c;
                if (((int) (j3 >> 60)) != 0) {
                    break;
                }
            } while (!fdhyVar.c(j3, fdny.b(j3 & 1152921504606846975L, 1)));
        }
        boolean zD = this.j.d(fdny.s, th);
        if (z) {
            fdhy fdhyVar2 = this.a;
            do {
                j2 = fdhyVar2.c;
            } while (!fdhyVar2.c(j2, fdny.b(j2 & 1152921504606846975L, 3)));
        } else {
            fdhy fdhyVar3 = this.a;
            do {
                j = fdhyVar3.c;
                int i = (int) (j >> 60);
                if (i == 0) {
                    jB = fdny.b(j & 1152921504606846975L, 2);
                } else {
                    if (i != 1) {
                        break;
                    }
                    jB = fdny.b(j & 1152921504606846975L, 3);
                }
            } while (!fdhyVar3.c(j, jB));
        }
        f();
        if (zD) {
            fdhz fdhzVar = this.k;
            do {
                obj = fdhzVar.a;
            } while (!fdhzVar.d(obj, obj == null ? fdny.q : fdny.r));
            if (obj != null) {
                fdcm.e(obj, 1);
                ((fdap) obj).invoke(o());
                return true;
            }
        }
        return zD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean y() {
        return P(this.a.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean z(long j) {
        return O(j, false);
    }
}
