package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes6.dex */
final /* synthetic */ class fdrj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(fdpl fdplVar, fdpm fdpmVar, fcxy fcxyVar) throws Throwable {
        fdrd fdrdVar;
        Throwable th;
        fdci fdciVar;
        fdlr fdlrVar;
        if (fcxyVar instanceof fdrd) {
            fdrdVar = (fdrd) fcxyVar;
            int i = fdrdVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdrdVar.b = i - Integer.MIN_VALUE;
            } else {
                fdrdVar = new fdrd(fcxyVar);
            }
        }
        Object obj = fdrdVar.a;
        Object obj2 = fcyl.a;
        int i2 = fdrdVar.b;
        if (i2 == 0) {
            fctl.b(obj);
            fdci fdciVar2 = new fdci();
            try {
                fdpm fdrfVar = new fdrf(fdpmVar, fdciVar2);
                fdrdVar.c = fdciVar2;
                fdrdVar.b = 1;
                if (fdplVar.a(fdrfVar, fdrdVar) == obj2) {
                    return obj2;
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                fdciVar = fdciVar2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdciVar = fdrdVar.c;
            try {
                fctl.b(obj);
                return null;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        Throwable th4 = (Throwable) fdciVar.a;
        if (b(th, th4) || ((fdlrVar = (fdlr) fdrdVar.u().get(fdlr.c)) != null && fdlrVar.x() && b(th, fdlrVar.p()))) {
            throw th;
        }
        if (th4 == null) {
            return th;
        }
        if (th instanceof CancellationException) {
            fcsw.a(th4, th);
            throw th4;
        }
        fcsw.a(th, th4);
        throw th;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean b(Throwable th, Throwable th2) {
        if (th2 == null) {
            return false;
        }
        boolean z = fdkb.b;
        if (z) {
            th2 = fdzh.c(th2);
        }
        if (z) {
            th = fdzh.c(th);
        }
        return fdbq.f(th2, th);
    }
}
