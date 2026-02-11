package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class fdum extends fdvo implements fdue, fdpl, fdww {
    public Object[] a;
    public long b;
    public long c;
    private final int f;
    private final int g;
    private int h;
    private int i;
    private final int j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdum(int i, int i2, int i3) {
        this.f = i;
        this.g = i2;
        this.j = i3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int c() {
        return (int) ((f() + this.h) - this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [fdpm, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object g(fdum fdumVar, fdpm fdpmVar, fcxy fcxyVar) throws Throwable {
        fdul fdulVar;
        fduo fduoVar;
        Object obj;
        fduo fduoVar2;
        ?? r5;
        fdlr fdlrVar;
        long j;
        Object obj2;
        Object obj3;
        fdlr fdlrVar2;
        fdum fdumVar2 = fdumVar;
        Object obj4 = fdpmVar;
        if (fcxyVar instanceof fdul) {
            fdulVar = (fdul) fcxyVar;
            int i = fdulVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdulVar.f = i - Integer.MIN_VALUE;
            } else {
                fdulVar = new fdul(fdumVar2, fcxyVar);
            }
        }
        Object obj5 = fdulVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = fdulVar.f;
        if (i2 == 0) {
            fctl.b(obj5);
            fduoVar = (fduo) fdumVar2.n();
            try {
                if (obj4 instanceof fdvj) {
                    fdulVar.a = fdumVar2;
                    fdulVar.b = obj4;
                    fdulVar.g = fduoVar;
                    fdulVar.f = 1;
                    if (((fdvj) obj4).b(fdulVar) == fcylVar) {
                        return fcylVar;
                    }
                }
            } catch (Throwable th) {
                th = th;
                obj = fdumVar2;
                fduoVar2 = fduoVar;
                ((fdvo) obj).o(fduoVar2);
                throw th;
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    ?? r0 = fdulVar.c;
                    fduoVar2 = fdulVar.g;
                    Object obj6 = fdulVar.b;
                    obj = fdulVar.a;
                    fdlrVar2 = r0;
                    obj3 = obj6;
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ?? r02 = fdulVar.c;
                    fduoVar2 = fdulVar.g;
                    Object obj7 = fdulVar.b;
                    obj = fdulVar.a;
                    fdlrVar2 = r02;
                    obj3 = obj7;
                }
                try {
                    fctl.b(obj5);
                    fdlrVar = fdlrVar2;
                    r5 = obj3;
                    while (true) {
                        fcxy[] fcxyVarArrL = fdvp.a;
                        synchronized (obj) {
                            long jS = ((fdum) obj).s(fduoVar2);
                            if (jS < 0) {
                                obj2 = fdun.a;
                                j = 0;
                            } else {
                                long j2 = fduoVar2.a;
                                Object[] objArr = ((fdum) obj).a;
                                objArr.getClass();
                                Object objA = fdun.a(objArr, jS);
                                j = 0;
                                if (objA instanceof fduk) {
                                    objA = ((fduk) objA).c;
                                }
                                fduoVar2.a = jS + 1;
                                obj2 = objA;
                                fcxyVarArrL = ((fdum) obj).l(j2);
                            }
                        }
                        for (fcxy fcxyVar2 : fcxyVarArrL) {
                            if (fcxyVar2 != null) {
                                fcxyVar2.w(fctx.a);
                            }
                        }
                        if (obj2 != fdun.a) {
                            if (fdlrVar != null) {
                                fdlw.g(fdlrVar);
                            }
                            fdulVar.a = obj;
                            fdulVar.b = r5;
                            fdulVar.g = fduoVar2;
                            fdulVar.c = fdlrVar;
                            fdulVar.f = 3;
                            if (r5.fO(obj2, fdulVar) == fcylVar) {
                                break;
                            }
                        } else {
                            fdulVar.a = obj;
                            fdulVar.b = r5;
                            fdulVar.g = fduoVar2;
                            fdulVar.c = fdlrVar;
                            fdulVar.f = 2;
                            fdiu fdiuVar = new fdiu(fcym.c(fdulVar), 1);
                            fdiuVar.B();
                            synchronized (obj) {
                                if (((fdum) obj).s(fduoVar2) < j) {
                                    fduoVar2.b = fdiuVar;
                                } else {
                                    fdiuVar.w(fctx.a);
                                }
                            }
                            Object objM = fdiuVar.m();
                            if (objM == fcylVar) {
                                fdulVar.getClass();
                            }
                            if (objM != fcylVar) {
                                objM = fctx.a;
                            }
                            if (objM == fcylVar) {
                                break;
                            }
                        }
                    }
                    return fcylVar;
                } catch (Throwable th2) {
                    th = th2;
                    ((fdvo) obj).o(fduoVar2);
                    throw th;
                }
            }
            fduoVar2 = fdulVar.g;
            obj4 = fdulVar.b;
            ?? r52 = fdulVar.a;
            try {
                fctl.b(obj5);
                fduoVar = fduoVar2;
                fdumVar2 = r52;
            } catch (Throwable th3) {
                th = th3;
                obj = r52;
                ((fdvo) obj).o(fduoVar2);
                throw th;
            }
        }
        r5 = obj4;
        fdlrVar = (fdlr) fdulVar.u().get(fdlr.c);
        obj = fdumVar2;
        fduoVar2 = fduoVar;
        while (true) {
            fcxy[] fcxyVarArrL2 = fdvp.a;
            synchronized (obj) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int p() {
        return this.h + this.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long q() {
        return f() + this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long r() {
        return f() + this.h + this.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long s(fduo fduoVar) {
        long j = fduoVar.a;
        if (j >= q() && (this.g > 0 || j > f() || this.i == 0)) {
            return -1L;
        }
        return j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void t() {
        fdvq[] fdvqVarArr;
        Object[] objArr = this.a;
        objArr.getClass();
        fdun.b(objArr, f(), null);
        this.h--;
        long jF = f() + 1;
        if (this.b < jF) {
            this.b = jF;
        }
        if (this.c < jF) {
            if (this.e != 0 && (fdvqVarArr = this.d) != null) {
                for (fdvq fdvqVar : fdvqVarArr) {
                    if (fdvqVar != null) {
                        fduo fduoVar = (fduo) fdvqVar;
                        long j = fduoVar.a;
                        if (j >= 0 && j < jF) {
                            fduoVar.a = jF;
                        }
                    }
                }
            }
            this.c = jF;
        }
        boolean z = fdkb.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void u(Object obj) {
        int iP = p();
        Object[] objArrX = this.a;
        if (objArrX == null) {
            objArrX = x(null, 0, 2);
        } else {
            int length = objArrX.length;
            if (iP >= length) {
                objArrX = x(objArrX, iP, length + length);
            }
        }
        fdun.b(objArrX, f() + iP, obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void v(long j, long j2, long j3, long j4) {
        long jMin = Math.min(j2, j);
        boolean z = fdkb.a;
        for (long jF = f(); jF < jMin; jF++) {
            Object[] objArr = this.a;
            objArr.getClass();
            fdun.b(objArr, jF, null);
        }
        this.b = j;
        this.c = j2;
        this.h = (int) (j3 - jMin);
        this.i = (int) (j4 - j3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean w(Object obj) {
        if (this.e == 0) {
            boolean z = fdkb.a;
            int i = this.f;
            if (i != 0) {
                u(obj);
                int i2 = this.h + 1;
                this.h = i2;
                if (i2 > i) {
                    t();
                }
                this.c = f() + this.h;
            }
            return true;
        }
        int i3 = this.h;
        int i4 = this.g;
        if (i3 >= i4 && this.c <= this.b) {
            int i5 = this.j;
            if (i5 == 0) {
                throw null;
            }
            int i6 = i5 - 1;
            if (i6 == 0) {
                return false;
            }
            if (i6 != 1) {
                if (i6 == 2) {
                    return true;
                }
                throw new fctg();
            }
        }
        u(obj);
        int i7 = this.h + 1;
        this.h = i7;
        if (i7 > i4) {
            t();
        }
        if (c() > this.f) {
            v(this.b + 1, this.c, q(), r());
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object[] x(Object[] objArr, int i, int i2) {
        if (i2 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i2];
        this.a = objArr2;
        if (objArr != null) {
            long jF = f();
            for (int i3 = 0; i3 < i; i3++) {
                long j = i3 + jF;
                fdun.b(objArr2, j, fdun.a(objArr, j));
            }
        }
        return objArr2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:22:0x003f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:24:0x003c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object, java.lang.Object[]] */
    private final fcxy[] y(fcxy[] fcxyVarArr) {
        fdvq[] fdvqVarArr;
        fduo fduoVar;
        fcxy fcxyVar;
        if (this.e != 0 && (fdvqVarArr = this.d) != null) {
            int length = fcxyVarArr.length;
            int i = 0;
            fcxyVarArr = fcxyVarArr;
            while (i < fdvqVarArr.length) {
                fdvq fdvqVar = fdvqVarArr[i];
                if (fdvqVar != null && (fcxyVar = (fduoVar = (fduo) fdvqVar).b) != null && s(fduoVar) >= 0) {
                    int length2 = fcxyVarArr.length;
                    fcxyVarArr = fcxyVarArr;
                    if (length >= length2) {
                        ?? CopyOf = Arrays.copyOf(fcxyVarArr, Math.max(2, length2 + length2));
                        CopyOf.getClass();
                        fcxyVarArr = CopyOf;
                    }
                    fcxyVarArr[length] = fcxyVar;
                    fduoVar.b = null;
                    length++;
                }
                i++;
                fcxyVarArr = fcxyVarArr;
            }
        }
        return fcxyVarArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fduj, defpackage.fdpl
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) {
        return g(this, fdpmVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fduj
    public final List d() {
        synchronized (this) {
            int iC = c();
            if (iC == 0) {
                return fcvo.a;
            }
            ArrayList arrayList = new ArrayList(iC);
            Object[] objArr = this.a;
            objArr.getClass();
            for (int i = 0; i < iC; i++) {
                arrayList.add(fdun.a(objArr, this.b + i));
            }
            return arrayList;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdue
    public final void e() throws Throwable {
        synchronized (this) {
            try {
                try {
                    v(q(), this.c, q(), r());
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long f() {
        return Math.min(this.c, this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdue, defpackage.fdpm
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        Throwable th;
        fcxy[] fcxyVarArrY;
        fduk fdukVar;
        if (h(obj)) {
            return fctx.a;
        }
        fdiu fdiuVar = new fdiu(fcym.c(fcxyVar), 1);
        fdiuVar.B();
        fcxy[] fcxyVarArrY2 = fdvp.a;
        synchronized (this) {
            try {
                if (w(obj)) {
                    try {
                        fdiuVar.w(fctx.a);
                        fcxyVarArrY = y(fcxyVarArrY2);
                        fdukVar = null;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    try {
                        fdukVar = new fduk(this, f() + p(), obj, fdiuVar);
                        u(fdukVar);
                        this.i++;
                        if (this.g == 0) {
                            fcxyVarArrY2 = y(fcxyVarArrY2);
                        }
                        fcxyVarArrY = fcxyVarArrY2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
                if (fdukVar != null) {
                    fdiw.b(fdiuVar, fdukVar);
                }
                for (fcxy fcxyVar2 : fcxyVarArrY) {
                    if (fcxyVar2 != null) {
                        fcxyVar2.w(fctx.a);
                    }
                }
                Object objM = fdiuVar.m();
                fcyl fcylVar = fcyl.a;
                if (objM == fcylVar) {
                    fcxyVar.getClass();
                }
                if (objM != fcylVar) {
                    objM = fctx.a;
                }
                return objM != fcylVar ? fctx.a : objM;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdue
    public final boolean h(Object obj) {
        int i;
        boolean z;
        fcxy[] fcxyVarArrY = fdvp.a;
        synchronized (this) {
            if (w(obj)) {
                fcxyVarArrY = y(fcxyVarArrY);
                z = true;
            } else {
                z = false;
            }
        }
        for (fcxy fcxyVar : fcxyVarArrY) {
            if (fcxyVar != null) {
                fcxyVar.w(fctx.a);
            }
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdww
    public final fdpl hM(fcyh fcyhVar, int i, int i2) {
        return fdun.c(this, fcyhVar, i, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final Object i() {
        Object[] objArr = this.a;
        objArr.getClass();
        return fdun.a(objArr, (this.b + c()) - 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdvo
    public final /* synthetic */ fdvq j() {
        return new fduo();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k() {
        if (this.g != 0 || this.i > 1) {
            Object[] objArr = this.a;
            objArr.getClass();
            while (this.i > 0 && fdun.a(objArr, (f() + p()) - 1) == fdun.a) {
                this.i--;
                fdun.b(objArr, f() + p(), null);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fcxy[] l(long j) {
        long j2;
        long j3;
        long j4;
        fdvq[] fdvqVarArr;
        boolean z = fdkb.a;
        if (j <= this.c) {
            long jF = f();
            long j5 = this.h + jF;
            int i = this.g;
            if (i == 0 && this.i > 0) {
                j5++;
            }
            int i2 = 0;
            if (this.e != 0 && (fdvqVarArr = this.d) != null) {
                for (fdvq fdvqVar : fdvqVarArr) {
                    if (fdvqVar != null) {
                        long j6 = ((fduo) fdvqVar).a;
                        if (j6 >= 0 && j6 < j5) {
                            j5 = j6;
                        }
                    }
                }
            }
            if (j5 > this.c) {
                long jQ = q();
                int iMin = this.e > 0 ? Math.min(this.i, i - ((int) (jQ - j5))) : this.i;
                fcxy[] fcxyVarArr = fdvp.a;
                long j7 = this.i + jQ;
                if (iMin > 0) {
                    fcxyVarArr = new fcxy[iMin];
                    Object[] objArr = this.a;
                    objArr.getClass();
                    j4 = 1;
                    long j8 = jQ;
                    while (true) {
                        if (jQ >= j7) {
                            j2 = jF;
                            j3 = j5;
                            jQ = j8;
                            break;
                        }
                        j2 = jF;
                        Object objA = fdun.a(objArr, jQ);
                        fdzi fdziVar = fdun.a;
                        if (objA != fdziVar) {
                            objA.getClass();
                            int i3 = i2 + 1;
                            j3 = j5;
                            fduk fdukVar = (fduk) objA;
                            fcxyVarArr[i2] = fdukVar.d;
                            fdun.b(objArr, jQ, fdziVar);
                            fdun.b(objArr, j8, fdukVar.c);
                            long j9 = j8 + 1;
                            if (i3 >= iMin) {
                                jQ = j9;
                                break;
                            }
                            i2 = i3;
                            j8 = j9;
                        } else {
                            j3 = j5;
                        }
                        jQ++;
                        jF = j2;
                        j5 = j3;
                    }
                } else {
                    j2 = jF;
                    j3 = j5;
                    j4 = 1;
                }
                long j10 = jQ - j2;
                long j11 = this.e == 0 ? jQ : j3;
                long jMax = Math.max(this.b, jQ - Math.min(this.f, (int) j10));
                if (i == 0 && jMax < j7) {
                    Object[] objArr2 = this.a;
                    objArr2.getClass();
                    if (fdbq.f(fdun.a(objArr2, jMax), fdun.a)) {
                        jQ += j4;
                        jMax += j4;
                    }
                }
                v(jMax, j11, jQ, j7);
                k();
                return fcxyVarArr.length == 0 ? fcxyVarArr : y(fcxyVarArr);
            }
        }
        return fdvp.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdvo
    public final /* bridge */ /* synthetic */ fdvq[] m() {
        return new fduo[2];
    }
}
