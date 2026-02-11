package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmvd implements cmuv {
    public static final /* synthetic */ int d = 0;
    private static final eksp e = eksp.c("BugleMmsConfig");
    public final cebq a;
    public final cmuo b;
    public final fdjx c;
    private final cmlb f;
    private final fdjx g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmvd(cebq cebqVar, cmuo cmuoVar, cmlb cmlbVar, fdjx fdjxVar, fdjx fdjxVar2) {
        cebqVar.getClass();
        cmuoVar.getClass();
        cmlbVar.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        this.a = cebqVar;
        this.b = cmuoVar;
        this.f = cmlbVar;
        this.g = fdjxVar;
        this.c = fdjxVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
    
        if (r9 != r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, fcxy fcxyVar) throws Throwable {
        cmva cmvaVar;
        if (fcxyVar instanceof cmva) {
            cmvaVar = (cmva) fcxyVar;
            int i2 = cmvaVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cmvaVar.c = i2 - Integer.MIN_VALUE;
            } else {
                cmvaVar = new cmva(this, fcxyVar);
            }
        }
        Object objB = cmvaVar.a;
        Object obj = fcyl.a;
        int i3 = cmvaVar.c;
        if (i3 == 0) {
            fctl.b(objB);
            cmvaVar.c = 1;
            objB = b(i, cmvaVar);
            if (objB != obj) {
            }
            return obj;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
            Optional optional = (Optional) objB;
            if (optional.isPresent()) {
                etsc etscVar = (etsc) optional.get();
                return etscVar.c == 4 ? (etsn) etscVar.d : etsn.a;
            }
            return null;
        }
        fctl.b(objB);
        String str = (String) objB;
        if (str != null && str.length() != 0) {
            fdkf fdkfVarB = fdin.b(this.g, eicg.a(fcyi.a), fdjz.a, new cmuz(null, this, str));
            cmvaVar.c = 2;
            objB = fdkfVarB.c(cmvaVar);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, fcxy fcxyVar) throws Throwable {
        cmvb cmvbVar;
        if (fcxyVar instanceof cmvb) {
            cmvbVar = (cmvb) fcxyVar;
            int i2 = cmvbVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cmvbVar.d = i2 - Integer.MIN_VALUE;
            } else {
                cmvbVar = new cmvb(this, fcxyVar);
            }
        }
        Object objM = cmvbVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = cmvbVar.d;
        if (i3 == 0) {
            fctl.b(objM);
            cmlb cmlbVar = this.f;
            cmvbVar.a = i;
            cmvbVar.d = 1;
            objM = cmlbVar.m(i, cmvbVar);
            if (objM == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = cmvbVar.a;
            fctl.b(objM);
        }
        cmmh cmmhVar = (cmmh) objM;
        String str = cmmhVar != null ? cmmhVar.c : null;
        if (str != null && str.length() != 0) {
            return str;
        }
        ((eksl) e.j()).r("No simId found for subId %d", i);
        return null;
    }
}
