package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cgxm {
    public final String a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cgxm(String str) {
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdap fdapVar, fcxy fcxyVar) throws Throwable {
        cgxl cgxlVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof cgxl) {
            cgxlVar = (cgxl) fcxyVar;
            int i = cgxlVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgxlVar.c = i - Integer.MIN_VALUE;
            } else {
                cgxlVar = new cgxl(this, fcxyVar);
            }
        }
        Object obj = cgxlVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cgxlVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = cgxlVar.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        fctl.b(obj);
        String str = this.a;
        if (!eicg.b(cgxlVar.u())) {
            throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
        }
        eieu eieuVarH = eiiy.h(str);
        try {
            cgxlVar.d = eieuVarH;
            cgxlVar.c = 1;
            Object objInvoke = fdapVar.invoke(cgxlVar);
            if (objInvoke == fcylVar) {
                return fcylVar;
            }
            obj = objInvoke;
            eieuVar = eieuVarH;
            fczl.a(eieuVar, null);
            return obj;
        } catch (Throwable th4) {
            th = th4;
            eieuVar = eieuVarH;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cgxm) && fdbq.f(this.a, ((cgxm) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "InterceptorMetadata(_name=" + this.a + ")";
    }
}
