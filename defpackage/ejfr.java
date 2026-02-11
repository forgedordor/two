package defpackage;

import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejfr {
    public final fcsu a;
    private final fcsu b;
    private final fcsu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejfr(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.a = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0073, code lost:
    
        if (r10 == r1) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Uri uri, kjg kjgVar, fcxy fcxyVar) throws Throwable {
        ejfo ejfoVar;
        if (fcxyVar instanceof ejfo) {
            ejfoVar = (ejfo) fcxyVar;
            int i = ejfoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ejfoVar.c = i - Integer.MIN_VALUE;
            } else {
                ejfoVar = new ejfo(this, fcxyVar);
            }
        }
        Object obj = ejfoVar.a;
        Object obj2 = fcyl.a;
        int i2 = ejfoVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (uri == null) {
                ejfoVar.d = kjgVar;
                ejfoVar.c = 1;
                eg egVarG = ((ejfn) this.b.b()).G();
                if (egVarG != null) {
                    aek aekVar = new aek();
                    aed.a();
                    Object objD = dpgw.d(egVarG, "", aekVar, adu.a(aeg.a), ejfoVar);
                    if (objD != obj2) {
                        objD = (Uri) objD;
                    }
                    obj = objD;
                } else {
                    obj = null;
                }
            } else if (kjgVar == null) {
                Object objB = this.c.b();
                objB.getClass();
                ejfp ejfpVar = new ejfp(this, uri, kjgVar, null);
                ejfoVar.d = null;
                ejfoVar.c = 2;
                Object objA = fdin.a((fcyh) objB, ejfpVar, ejfoVar);
                if (objA != obj2) {
                    return objA;
                }
            } else {
                Object objB2 = this.c.b();
                objB2.getClass();
                ejfq ejfqVar = new ejfq(this, uri, null);
                ejfoVar.d = null;
                ejfoVar.c = 3;
                Object objA2 = fdin.a((fcyh) objB2, ejfqVar, ejfoVar);
                if (objA2 != obj2) {
                    return objA2;
                }
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fctl.b(obj);
                return obj;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return obj;
        }
        kjg kjgVar2 = ejfoVar.d;
        fctl.b(obj);
        kjgVar = kjgVar2;
        uri = (Uri) obj;
        if (uri == null) {
            return null;
        }
        if (kjgVar == null) {
        }
        return obj2;
    }
}
