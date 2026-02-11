package defpackage;

import java.io.File;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lmc {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(File file, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        lmb lmbVar;
        if (fcxyVar instanceof lmb) {
            lmbVar = (lmb) fcxyVar;
            int i = lmbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                lmbVar.c = i - Integer.MIN_VALUE;
            } else {
                lmbVar = new lmb(fcxyVar);
            }
        }
        Object obj = lmbVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = lmbVar.c;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = lmbVar.a;
                fctl.b(obj);
                return obj;
            }
            fctl.b(obj);
            lmbVar.a = file;
            lmbVar.c = 1;
            Object objInvoke = fdapVar.invoke(lmbVar);
            return objInvoke == fcylVar ? fcylVar : objInvoke;
        } catch (IOException e) {
            if (e instanceof ljr) {
                throw e;
            }
            file.getClass();
            File file2 = file;
            if (!file2.exists()) {
                throw lls.a(file2, e);
            }
            if (file2.isFile()) {
                if (file2.canRead()) {
                    if (file2.canWrite()) {
                        throw lls.a(file2, e);
                    }
                    throw lls.a(file2, e);
                }
                if (file2.canWrite()) {
                    throw lls.a(file2, e);
                }
                throw lls.a(file2, e);
            }
            if (file2.canRead()) {
                if (file2.canWrite()) {
                    throw lls.a(file2, e);
                }
                throw lls.a(file2, e);
            }
            if (file2.canWrite()) {
                throw lls.a(file2, e);
            }
            throw lls.a(file2, e);
        }
    }
}
