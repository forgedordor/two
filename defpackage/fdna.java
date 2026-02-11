package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdna {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object a(long j, fdat fdatVar, fcxy fcxyVar) {
        if (j > 0) {
            return d(new fdmy(j, fcxyVar), fdatVar);
        }
        throw new fdmx("Timed out immediately");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object b(long j, fdat fdatVar, fcxy fcxyVar) {
        return a(fdkj.a(j), fdatVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(long j, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        fdmz fdmzVar;
        fdmx e;
        fdci fdciVar;
        if (fcxyVar instanceof fdmz) {
            fdmzVar = (fdmz) fcxyVar;
            int i = fdmzVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdmzVar.b = i - Integer.MIN_VALUE;
            } else {
                fdmzVar = new fdmz(fcxyVar);
            }
        }
        Object obj = fdmzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdmzVar.b;
        if (i2 == 0) {
            fctl.b(obj);
            if (j <= 0) {
                return null;
            }
            fdci fdciVar2 = new fdci();
            try {
                fdmzVar.c = fdciVar2;
                fdmzVar.b = 1;
                fdmy fdmyVar = new fdmy(j, fdmzVar);
                fdciVar2.a = fdmyVar;
                Object objD = d(fdmyVar, fdatVar);
                return objD == fcylVar ? fcylVar : objD;
            } catch (fdmx e2) {
                e = e2;
                fdciVar = fdciVar2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdciVar = fdmzVar.c;
            try {
                fctl.b(obj);
                return obj;
            } catch (fdmx e3) {
                e = e3;
            }
        }
        if (e.a == fdciVar.a) {
            return null;
        }
        throw e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final Object d(fdmy fdmyVar, fdat fdatVar) {
        fdlw.b(fdmyVar, true, new fdku(fdkj.e(fdmyVar.e.u()).c(fdmyVar.b, fdmyVar, ((fdic) fdmyVar).a)));
        return fdzv.b(fdmyVar, false, fdmyVar, fdatVar);
    }
}
