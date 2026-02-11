package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdkj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final long a(long j) {
        long j2 = fdhi.a;
        if (j > 0) {
            return fdhi.g(fdhi.j(j, fdhk.g(999999L, fdhl.a)));
        }
        return 0L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(fcxy fcxyVar) throws Throwable {
        fdki fdkiVar;
        if (fcxyVar instanceof fdki) {
            fdkiVar = (fdki) fcxyVar;
            int i = fdkiVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdkiVar.b = i - Integer.MIN_VALUE;
            } else {
                fdkiVar = new fdki(fcxyVar);
            }
        }
        Object obj = fdkiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdkiVar.b;
        if (i2 == 0) {
            fctl.b(obj);
            fdkiVar.b = 1;
            fdiu fdiuVar = new fdiu(fcym.c(fdkiVar), 1);
            fdiuVar.B();
            Object objM = fdiuVar.m();
            if (objM == fcylVar) {
                fdkiVar.getClass();
            }
            if (objM == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        throw new fcta();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object c(long j, fcxy fcxyVar) {
        if (j > 0) {
            fdiu fdiuVar = new fdiu(fcym.c(fcxyVar), 1);
            fdiuVar.B();
            if (j < Long.MAX_VALUE) {
                e(fdiuVar.b).d(j, fdiuVar);
            }
            Object objM = fdiuVar.m();
            fcyl fcylVar = fcyl.a;
            if (objM == fcylVar) {
                fcxyVar.getClass();
            }
            if (objM == fcylVar) {
                return objM;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object d(long j, fcxy fcxyVar) {
        Object objC = c(a(j), fcxyVar);
        return objC == fcyl.a ? objC : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fdkh e(fcyh fcyhVar) {
        fcyf fcyfVar = fcyhVar.get(fcya.k);
        fdkh fdkhVar = fcyfVar instanceof fdkh ? (fdkh) fcyfVar : null;
        return fdkhVar == null ? fdke.a : fdkhVar;
    }
}
