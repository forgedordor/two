package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
@fcsv
/* loaded from: classes6.dex */
public class fdme implements fdlr, fdjb, fdmn {
    private final fdhz a;
    public final fdhz d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdme(boolean z) {
        fdkv fdkvVar = z ? fdmf.g : fdmf.f;
        fdia fdiaVar = fdia.a;
        this.d = new fdhz(fdkvVar, fdiaVar);
        this.a = new fdhz(null, fdiaVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fdja U(fdyw fdywVar) {
        while (fdywVar.hB()) {
            fdywVar = fdywVar.i();
        }
        while (true) {
            fdywVar = fdywVar.h();
            if (!fdywVar.hB()) {
                if (fdywVar instanceof fdja) {
                    return (fdja) fdywVar;
                }
                if (fdywVar instanceof fdmj) {
                    return null;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ CancellationException V(fdme fdmeVar, Throwable th) {
        return fdmeVar.H(th, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean W(Throwable th) {
        if (hD()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        fdiz fdizVarI = I();
        return (fdizVarI == null || fdizVarI == fdml.a) ? z : fdizVarI.d(th) || z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final String X(Object obj) {
        if (!(obj instanceof fdma)) {
            return obj instanceof fdll ? ((fdll) obj).hA() ? "Active" : "New" : obj instanceof fdjg ? "Cancelled" : "Completed";
        }
        fdma fdmaVar = (fdma) obj;
        return fdmaVar.g() ? "Cancelling" : fdmaVar.h() ? "Completing" : "Active";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object d(Object obj, Object obj2) throws Throwable {
        if (!(obj instanceof fdll)) {
            return fdmf.a;
        }
        if (((obj instanceof fdkv) || (obj instanceof fdlx)) && !(obj instanceof fdja) && !(obj2 instanceof fdjg)) {
            fdll fdllVar = (fdll) obj;
            boolean z = fdkb.a;
            if (!this.d.d(fdllVar, fdmf.a(obj2))) {
                return fdmf.c;
            }
            hI(obj2);
            k(fdllVar, obj2);
            return obj2;
        }
        fdll fdllVar2 = (fdll) obj;
        fdmj fdmjVarI = i(fdllVar2);
        if (fdmjVarI == null) {
            return fdmf.c;
        }
        Throwable th = null;
        fdma fdmaVar = fdllVar2 instanceof fdma ? (fdma) fdllVar2 : null;
        if (fdmaVar == null) {
            fdmaVar = new fdma(fdmjVarI, null);
        }
        fdci fdciVar = new fdci();
        synchronized (fdmaVar) {
            if (fdmaVar.h()) {
                return fdmf.a;
            }
            fdmaVar.b.c = 1;
            if (fdmaVar != fdllVar2 && !this.d.d(fdllVar2, fdmaVar)) {
                return fdmf.c;
            }
            boolean z2 = fdkb.a;
            boolean zG = fdmaVar.g();
            fdjg fdjgVar = obj2 instanceof fdjg ? (fdjg) obj2 : null;
            if (fdjgVar != null) {
                fdmaVar.e(fdjgVar.b);
            }
            Throwable thD = fdmaVar.d();
            boolean z3 = !zG;
            Boolean.valueOf(z3).getClass();
            if (true == z3) {
                th = thD;
            }
            fdciVar.a = th;
            Throwable th2 = (Throwable) fdciVar.a;
            if (th2 != null) {
                l(fdmjVarI, th2);
            }
            fdja fdjaVarU = U(fdmjVarI);
            if (fdjaVarU != null && S(fdmaVar, fdjaVarU, obj2)) {
                return fdmf.b;
            }
            fdmjVarI.j(2);
            fdja fdjaVarU2 = U(fdmjVarI);
            return (fdjaVarU2 == null || !S(fdmaVar, fdjaVarU2, obj2)) ? C(fdmaVar, obj2) : fdmf.b;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Throwable f(Object obj) {
        if (obj != null && !(obj instanceof Throwable)) {
            return ((fdmn) obj).G();
        }
        Throwable th = (Throwable) obj;
        return th != null ? th : new fdls(g(), null, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final fdmj i(fdll fdllVar) {
        fdmj fdmjVarHy = fdllVar.hy();
        if (fdmjVarHy != null) {
            return fdmjVarHy;
        }
        if (fdllVar instanceof fdkv) {
            return new fdmj();
        }
        if (fdllVar instanceof fdlx) {
            w((fdlx) fdllVar);
            return null;
        }
        Objects.toString(fdllVar);
        throw new IllegalStateException("State should have list: ".concat(String.valueOf(fdllVar)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void k(fdll fdllVar, Object obj) throws Throwable {
        fdiz fdizVarI = I();
        if (fdizVarI != null) {
            fdizVarI.hz();
            N(fdml.a);
        }
        fdjh fdjhVar = null;
        fdjg fdjgVar = obj instanceof fdjg ? (fdjg) obj : null;
        Throwable th = fdjgVar != null ? fdjgVar.b : null;
        if (fdllVar instanceof fdlx) {
            try {
                ((fdlx) fdllVar).a(th);
                return;
            } catch (Throwable th2) {
                hH(new fdjh(a.i(this, fdllVar, "Exception in completion handler ", " for "), th2));
                return;
            }
        }
        fdmj fdmjVarHy = fdllVar.hy();
        if (fdmjVarHy != null) {
            fdmjVarHy.j(1);
            Object objF = fdmjVarHy.f();
            objF.getClass();
            for (fdyw fdywVarH = (fdyw) objF; !fdbq.f(fdywVarH, fdmjVarHy); fdywVarH = fdywVarH.h()) {
                if (fdywVarH instanceof fdlx) {
                    try {
                        ((fdlx) fdywVarH).a(th);
                    } catch (Throwable th3) {
                        if (fdjhVar != null) {
                            fcsw.a(fdjhVar, th3);
                        } else {
                            fdjhVar = new fdjh(a.i(this, fdywVarH, "Exception in completion handler ", " for "), th3);
                        }
                    }
                }
            }
            if (fdjhVar != null) {
                hH(fdjhVar);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void l(fdmj fdmjVar, Throwable th) throws Throwable {
        fdmjVar.j(4);
        Object objF = fdmjVar.f();
        objF.getClass();
        fdjh fdjhVar = null;
        for (fdyw fdywVarH = (fdyw) objF; !fdbq.f(fdywVarH, fdmjVar); fdywVarH = fdywVarH.h()) {
            if (fdywVarH instanceof fdlx) {
                fdlx fdlxVar = (fdlx) fdywVarH;
                if (fdlxVar.b()) {
                    try {
                        fdlxVar.a(th);
                    } catch (Throwable th2) {
                        if (fdjhVar != null) {
                            fcsw.a(fdjhVar, th2);
                        } else {
                            fdjhVar = new fdjh(a.i(this, fdywVarH, "Exception in completion handler ", " for "), th2);
                        }
                    }
                }
            }
        }
        if (fdjhVar != null) {
            hH(fdjhVar);
        }
        W(th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [fdlk] */
    private final void u(fdkv fdkvVar) {
        fdmj fdmjVar = new fdmj();
        if (!fdkvVar.a) {
            fdmjVar = new fdlk(fdmjVar);
        }
        this.d.d(fdkvVar, fdmjVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void w(fdlx fdlxVar) {
        fdmj fdmjVar = new fdmj();
        fdmjVar.f.b(fdlxVar);
        fdmjVar.e.b(fdlxVar);
        while (true) {
            if (fdlxVar.f() != fdlxVar) {
                break;
            } else if (fdlxVar.e.d(fdlxVar, fdmjVar)) {
                fdmjVar.k(fdlxVar);
                break;
            }
        }
        this.d.d(fdlxVar, fdlxVar.h());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int A(Object obj) {
        if (obj instanceof fdkv) {
            if (((fdkv) obj).a) {
                return 0;
            }
            if (!this.d.d(obj, fdmf.g)) {
                return -1;
            }
            M();
            return 1;
        }
        if (!(obj instanceof fdlk)) {
            return 0;
        }
        if (!this.d.d(obj, ((fdlk) obj).a)) {
            return -1;
        }
        M();
        return 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object C(fdma fdmaVar, Object obj) throws Throwable {
        ArrayList<Throwable> arrayList;
        Object next;
        Throwable fdlsVar;
        boolean z = fdkb.a;
        Throwable th = null;
        fdjg fdjgVar = obj instanceof fdjg ? (fdjg) obj : null;
        Throwable th2 = fdjgVar != null ? fdjgVar.b : null;
        synchronized (fdmaVar) {
            fdmaVar.g();
            Object objC = fdmaVar.c();
            if (objC == null) {
                arrayList = new ArrayList(4);
            } else if (objC instanceof Throwable) {
                ArrayList arrayList2 = new ArrayList(4);
                arrayList2.add(objC);
                arrayList = arrayList2;
            } else {
                if (!(objC instanceof ArrayList)) {
                    Objects.toString(objC);
                    throw new IllegalStateException("State is ".concat(objC.toString()));
                }
                arrayList = (ArrayList) objC;
            }
            Throwable thD = fdmaVar.d();
            if (thD != null) {
                arrayList.add(0, thD);
            }
            if (th2 != null && !fdbq.f(th2, thD)) {
                arrayList.add(th2);
            }
            fdmaVar.f(fdmf.e);
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (!(((Throwable) next) instanceof CancellationException)) {
                        break;
                    }
                }
                Throwable th3 = (Throwable) next;
                if (th3 == null) {
                    fdlsVar = (Throwable) arrayList.get(0);
                    if (fdlsVar instanceof fdmx) {
                        Iterator it2 = arrayList.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next2 = it2.next();
                            Throwable th4 = (Throwable) next2;
                            if (th4 != fdlsVar && (th4 instanceof fdmx)) {
                                th = next2;
                                break;
                            }
                        }
                        th = th;
                        if (th == null) {
                            th = fdlsVar;
                        }
                    } else {
                        th = fdlsVar;
                    }
                } else {
                    th = th3;
                }
            } else if (fdmaVar.g()) {
                fdlsVar = new fdls(g(), null, this);
                th = fdlsVar;
            }
            if (th != null && arrayList.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayList.size()));
                boolean z2 = fdkb.b;
                Throwable thC = !z2 ? th : fdzh.c(th);
                for (Throwable thC2 : arrayList) {
                    if (z2) {
                        thC2 = fdzh.c(thC2);
                    }
                    if (thC2 != th && thC2 != thC && !(thC2 instanceof CancellationException) && setNewSetFromMap.add(thC2)) {
                        fcsw.a(th, thC2);
                    }
                }
            }
        }
        if (th != null && th != th2) {
            obj = new fdjg(th);
        }
        if (th != null && (W(th) || Q(th))) {
            obj.getClass();
            ((fdjg) obj).a();
        }
        hI(obj);
        this.d.d(fdmaVar, fdmf.a(obj));
        k(fdmaVar, obj);
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object D() throws Throwable {
        Object objE = E();
        if (objE instanceof fdll) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (objE instanceof fdjg) {
            throw ((fdjg) objE).b;
        }
        return fdmf.b(objE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object E() {
        return this.d.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object F(Object obj) throws Throwable {
        Object objD;
        do {
            objD = d(E(), obj);
            if (objD == fdmf.a) {
                String strI = a.i(obj, this, "Job ", " is already complete or completing, but is being completed with ");
                fdjg fdjgVar = obj instanceof fdjg ? (fdjg) obj : null;
                throw new IllegalStateException(strI, fdjgVar != null ? fdjgVar.b : null);
            }
        } while (objD == fdmf.c);
        return objD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    @Override // defpackage.fdmn
    public final CancellationException G() {
        CancellationException cancellationExceptionD;
        Object objE = E();
        if (objE instanceof fdma) {
            cancellationExceptionD = ((fdma) objE).d();
        } else if (objE instanceof fdjg) {
            cancellationExceptionD = ((fdjg) objE).b;
        } else {
            if (objE instanceof fdll) {
                Objects.toString(objE);
                throw new IllegalStateException("Cannot be cancelling child in this state: ".concat(String.valueOf(objE)));
            }
            cancellationExceptionD = null;
        }
        CancellationException cancellationException = cancellationExceptionD instanceof CancellationException ? cancellationExceptionD : null;
        return cancellationException == null ? new fdls("Parent job is ".concat(X(objE)), cancellationExceptionD, this) : cancellationException;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final CancellationException H(Throwable th, String str) {
        CancellationException fdlsVar = th instanceof CancellationException ? (CancellationException) th : null;
        if (fdlsVar == null) {
            if (str == null) {
                str = g();
            }
            fdlsVar = new fdls(str, th, this);
        }
        return fdlsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fdiz I() {
        return (fdiz) this.a.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0076, code lost:
    
        return defpackage.fdml.a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fdks J(boolean z, fdlx fdlxVar) {
        boolean zL;
        fdlxVar.d = this;
        while (true) {
            Object objE = E();
            if (objE instanceof fdkv) {
                fdkv fdkvVar = (fdkv) objE;
                if (!fdkvVar.a) {
                    u(fdkvVar);
                } else if (this.d.d(objE, fdlxVar)) {
                    break;
                }
            } else {
                if (objE instanceof fdll) {
                    fdll fdllVar = (fdll) objE;
                    fdmj fdmjVarHy = fdllVar.hy();
                    if (fdmjVarHy == null) {
                        objE.getClass();
                        w((fdlx) objE);
                    } else {
                        if (fdlxVar.b()) {
                            fdma fdmaVar = fdllVar instanceof fdma ? (fdma) fdllVar : null;
                            Throwable thD = fdmaVar != null ? fdmaVar.d() : null;
                            if (thD == null) {
                                zL = fdmjVarHy.l(fdlxVar, 5);
                            } else if (z) {
                                fdlxVar.a(thD);
                            }
                        } else {
                            zL = fdmjVarHy.l(fdlxVar, 1);
                        }
                        if (zL) {
                            break;
                        }
                    }
                } else if (z) {
                    Object objE2 = E();
                    fdjg fdjgVar = objE2 instanceof fdjg ? (fdjg) objE2 : null;
                    fdlxVar.a(fdjgVar != null ? fdjgVar.b : null);
                }
            }
        }
        return fdlxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void K(Throwable th) throws Throwable {
        O(th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void L(fdlr fdlrVar) {
        boolean z = fdkb.a;
        if (fdlrVar == null) {
            N(fdml.a);
            return;
        }
        fdlrVar.z();
        fdiz fdizVarQ = fdlrVar.q(this);
        N(fdizVarQ);
        if (y()) {
            fdizVarQ.hz();
            N(fdml.a);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void N(fdiz fdizVar) {
        this.a.c(fdizVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean O(Object obj) throws Throwable {
        Object objD;
        Throwable thD;
        boolean zHL = hL();
        fdzi fdziVar = fdmf.a;
        if (zHL) {
            do {
                Object objE = E();
                if (!(objE instanceof fdll) || ((objE instanceof fdma) && ((fdma) objE).h())) {
                    objD = fdziVar;
                    break;
                }
                objD = d(objE, new fdjg(f(obj)));
            } while (objD == fdmf.c);
            if (objD == fdmf.b) {
                return true;
            }
        } else {
            objD = fdziVar;
        }
        if (objD == fdziVar) {
            Throwable thF = null;
            while (true) {
                Object objE2 = E();
                if (!(objE2 instanceof fdma)) {
                    if (!(objE2 instanceof fdll)) {
                        objD = fdmf.d;
                        break;
                    }
                    if (thF == null) {
                        thF = f(obj);
                    }
                    fdll fdllVar = (fdll) objE2;
                    if (fdllVar.hA()) {
                        boolean z = fdkb.a;
                        fdmj fdmjVarI = i(fdllVar);
                        if (fdmjVarI != null) {
                            if (this.d.d(fdllVar, new fdma(fdmjVarI, thF))) {
                                l(fdmjVarI, thF);
                                objD = fdmf.a;
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        Object objD2 = d(objE2, new fdjg(thF));
                        if (objD2 == fdziVar) {
                            Objects.toString(objE2);
                            throw new IllegalStateException("Cannot happen in ".concat(String.valueOf(objE2)));
                        }
                        if (objD2 != fdmf.c) {
                            objD = objD2;
                            break;
                        }
                    }
                } else {
                    synchronized (objE2) {
                        fdma fdmaVar = (fdma) objE2;
                        if (fdmaVar.c() == fdmf.e) {
                            objD = fdmf.d;
                        } else {
                            boolean zG = fdmaVar.g();
                            if (obj == null) {
                                if (!zG) {
                                    if (thF == null) {
                                        thF = f(obj);
                                    }
                                    fdmaVar.e(thF);
                                }
                                thD = true != zG ? fdmaVar.d() : null;
                                if (thD != null) {
                                    l(((fdma) objE2).a, thD);
                                }
                                objD = fdmf.a;
                            } else {
                                if (thF == null) {
                                    thF = f(obj);
                                }
                                fdmaVar.e(thF);
                                if (true != zG) {
                                }
                                if (thD != null) {
                                }
                                objD = fdmf.a;
                            }
                        }
                    }
                }
            }
        }
        if (objD == fdmf.a || objD == fdmf.b) {
            return true;
        }
        if (objD == fdmf.d) {
            return false;
        }
        hC(objD);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean P(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return O(th) && hx();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected boolean Q(Throwable th) {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean R(Object obj) throws Throwable {
        while (true) {
            Object objD = d(E(), obj);
            if (objD == fdmf.a) {
                return false;
            }
            if (objD == fdmf.b) {
                break;
            }
            if (objD != fdmf.c) {
                hC(objD);
                break;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean S(fdma fdmaVar, fdja fdjaVar, Object obj) {
        while (fdlw.b(fdjaVar.a, false, new fdlz(this, fdmaVar, fdjaVar, obj)) == fdml.a) {
            fdjaVar = U(fdjaVar);
            if (fdjaVar == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final feam T() {
        fdmc fdmcVar = fdmc.a;
        fdcm.e(fdmcVar, 3);
        fdmd fdmdVar = fdmd.a;
        fdcm.e(fdmdVar, 3);
        return new feam(this, fdmcVar, fdmdVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyh
    public final <R> R fold(R r, fdat<? super R, ? super fcyf, ? extends R> fdatVar) {
        return (R) fcye.a(this, r, fdatVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected String g() {
        return "Job was cancelled";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyf, defpackage.fcyh
    public final <E extends fcyf> E get(fcyg<E> fcygVar) {
        return (E) fcye.b(this, fcygVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyf
    public final fcyg<?> getKey() {
        return fdlr.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String h() {
        return fdkc.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected boolean hD() {
        return false;
    }

    /* JADX DEBUG: Class process forced to load method for inline: fdlu.c(fdlr, fdlx):fdks */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object hJ(fcxy fcxyVar) throws Throwable {
        Object objE;
        do {
            objE = E();
            if (!(objE instanceof fdll)) {
                if (!(objE instanceof fdjg)) {
                    return fdmf.b(objE);
                }
                Throwable th = ((fdjg) objE).b;
                if (fdkb.b && (fcxyVar instanceof fcyw)) {
                    throw fdzh.a(th, (fcyw) fcxyVar);
                }
                throw th;
            }
        } while (A(objE) < 0);
        fdly fdlyVar = new fdly(fcym.c(fcxyVar), this);
        fdlyVar.B();
        fdiw.b(fdlyVar, fdlw.b(this, true, new fdmo(fdlyVar)));
        Object objM = fdlyVar.m();
        if (objM == fcyl.a) {
            fcxyVar.getClass();
        }
        return objM;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdlr
    public final fdks hK(fdap fdapVar) {
        return J(true, new fdlo(fdapVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean hL() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean hx() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyh
    public final fcyh minusKey(fcyg<?> fcygVar) {
        return fcye.c(this, fcygVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdjb
    public final void n(fdmn fdmnVar) throws Throwable {
        O(fdmnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdlr
    public final Object o(fcxy fcxyVar) {
        Object objE;
        do {
            objE = E();
            if (!(objE instanceof fdll)) {
                fdlw.f(fcxyVar.u());
                return fctx.a;
            }
        } while (A(objE) < 0);
        fdiu fdiuVar = new fdiu(fcym.c(fcxyVar), 1);
        fdiuVar.B();
        fdiw.b(fdiuVar, fdlw.b(this, true, new fdmp(fdiuVar)));
        Object objM = fdiuVar.m();
        fcyl fcylVar = fcyl.a;
        if (objM == fcylVar) {
            fcxyVar.getClass();
        }
        if (objM != fcylVar) {
            objM = fctx.a;
        }
        return objM == fcylVar ? objM : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdlr
    public final CancellationException p() {
        Object objE = E();
        if (!(objE instanceof fdma)) {
            if (!(objE instanceof fdll)) {
                return objE instanceof fdjg ? V(this, ((fdjg) objE).b) : new fdls(String.valueOf(fdkc.a(this)).concat(" has completed normally"), null, this);
            }
            toString();
            throw new IllegalStateException("Job is still new or active: ".concat(toString()));
        }
        Throwable thD = ((fdma) objE).d();
        if (thD != null) {
            return H(thD, String.valueOf(fdkc.a(this)).concat(" is cancelling"));
        }
        toString();
        throw new IllegalStateException("Job is still new or active: ".concat(toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyh
    public final fcyh plus(fcyh fcyhVar) {
        return fcye.d(this, fcyhVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdlr
    public final fdiz q(fdjb fdjbVar) {
        fdja fdjaVar = new fdja(fdjbVar);
        fdjaVar.d = this;
        while (true) {
            Object objE = E();
            if (objE instanceof fdkv) {
                fdkv fdkvVar = (fdkv) objE;
                if (!fdkvVar.a) {
                    u(fdkvVar);
                } else if (this.d.d(objE, fdjaVar)) {
                    break;
                }
            } else {
                if (!(objE instanceof fdll)) {
                    Object objE2 = E();
                    fdjg fdjgVar = objE2 instanceof fdjg ? (fdjg) objE2 : null;
                    fdjaVar.a(fdjgVar != null ? fdjgVar.b : null);
                    return fdml.a;
                }
                fdmj fdmjVarHy = ((fdll) objE).hy();
                if (fdmjVarHy == null) {
                    objE.getClass();
                    w((fdlx) objE);
                } else if (!fdmjVarHy.l(fdjaVar, 7)) {
                    boolean zL = fdmjVarHy.l(fdjaVar, 3);
                    Object objE3 = E();
                    if (objE3 instanceof fdma) {
                        thD = ((fdma) objE3).d();
                    } else {
                        boolean z = fdkb.a;
                        fdjg fdjgVar2 = objE3 instanceof fdjg ? (fdjg) objE3 : null;
                        if (fdjgVar2 != null) {
                            thD = fdjgVar2.b;
                        }
                    }
                    fdjaVar.a(thD);
                    if (!zL) {
                        return fdml.a;
                    }
                    boolean z2 = fdkb.a;
                    return fdjaVar;
                }
            }
        }
        return fdjaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdlr
    public final fdks s(boolean z, boolean z2, fdap fdapVar) {
        return J(z2, z ? new fdln(fdapVar) : new fdlo(fdapVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdlr
    public void t(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new fdls(g(), null, this);
        }
        K(cancellationException);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return (h() + "{" + X(E()) + "}") + "@" + fdkc.b(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdlr
    public final boolean v() {
        Object objE = E();
        return (objE instanceof fdll) && ((fdll) objE).hA();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdlr
    public final boolean x() {
        Object objE = E();
        if (objE instanceof fdjg) {
            return true;
        }
        return (objE instanceof fdma) && ((fdma) objE).g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdlr
    public final boolean y() {
        return !(E() instanceof fdll);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdlr
    public final boolean z() {
        int iA;
        do {
            iA = A(E());
            if (iA == 0) {
                return false;
            }
        } while (iA != 1);
        return true;
    }

    protected void M() {
    }

    protected void hC(Object obj) {
    }

    public void hH(Throwable th) throws Throwable {
        throw th;
    }

    protected void hI(Object obj) {
    }
}
