package defpackage;

import j$.util.DesugarCollections;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cchq {
    public final cmfo a;
    public final int b;
    private final String c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cchq(cmgk cmgkVar, String str, int i) {
        cmgkVar.getClass();
        if (i == 0) {
            throw null;
        }
        this.c = str;
        this.b = i;
        cmgg cmggVarC = cmgh.c();
        cmggVarC.d(cmfn.MLS_SELF_PARTICIPANT_STATE);
        cmggVarC.g(str);
        cmggVarC.b(true);
        cmggVarC.f(cchj.a);
        this.a = cmgkVar.a(cmggVarC.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String e(int i, int i2) {
        return ccin.a(i) + "_" + cccs.a(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(fcxy fcxyVar) {
        return c(3, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b(fcxy fcxyVar) {
        return d(3, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(int i, fcxy fcxyVar) throws Throwable {
        ccho cchoVar;
        String strE;
        if (fcxyVar instanceof ccho) {
            cchoVar = (ccho) fcxyVar;
            int i2 = cchoVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cchoVar.c = i2 - Integer.MIN_VALUE;
            } else {
                cchoVar = new ccho(this, fcxyVar);
            }
        }
        Object objC = cchoVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = cchoVar.c;
        if (i3 == 0) {
            fctl.b(objC);
            strE = e(i, this.b);
            cmfo cmfoVar = this.a;
            cchoVar.d = strE;
            cchoVar.c = 1;
            objC = cmfoVar.c(cchoVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strE = cchoVar.d;
            fctl.b(objC);
        }
        cchi cchiVar = (cchi) DesugarCollections.unmodifiableMap(((cchj) objC).b).get(strE);
        if (cchiVar == null) {
            return null;
        }
        evqs evqsVar = cchiVar.d;
        evqsVar.getClass();
        evqs evqsVar2 = cchiVar.e;
        evqsVar2.getClass();
        return new ccio(evqsVar, evqsVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(int i, fcxy fcxyVar) throws Throwable {
        cchp cchpVar;
        String strE;
        if (fcxyVar instanceof cchp) {
            cchpVar = (cchp) fcxyVar;
            int i2 = cchpVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cchpVar.c = i2 - Integer.MIN_VALUE;
            } else {
                cchpVar = new cchp(this, fcxyVar);
            }
        }
        Object objC = cchpVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = cchpVar.c;
        if (i3 == 0) {
            fctl.b(objC);
            strE = e(i, this.b);
            cmfo cmfoVar = this.a;
            cchpVar.d = strE;
            cchpVar.c = 1;
            objC = cmfoVar.c(cchpVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strE = cchpVar.d;
            fctl.b(objC);
        }
        cchi cchiVar = (cchi) DesugarCollections.unmodifiableMap(((cchj) objC).b).get(strE);
        if (cchiVar == null) {
            return null;
        }
        evqs evqsVar = cchiVar.b;
        evqsVar.getClass();
        evqs evqsVar2 = cchiVar.c;
        evqsVar2.getClass();
        return new ccio(evqsVar, evqsVar2);
    }
}
