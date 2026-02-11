package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzhe {
    public static final eksp a = eksp.c("BugleCms");
    public final ains b;
    public final cden c;
    public final apqc d;
    public final String e;
    public final bzba f;
    private final fdjx g;
    private final aukz h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzhe(ains ainsVar, cden cdenVar, apqc apqcVar, fdjx fdjxVar, aukz aukzVar, String str, bzba bzbaVar) {
        this.b = ainsVar;
        this.c = cdenVar;
        this.d = apqcVar;
        this.g = fdjxVar;
        this.h = aukzVar;
        this.e = str;
        this.f = bzbaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(bzbz bzbzVar, Throwable th) {
        bzch bzchVar = bzbzVar.b;
        this.h.g(aukk.a(bzchVar.e, bzchVar.b), cpxz.b(bzbzVar.c), bzchVar.c, th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Throwable th, bzhh bzhhVar, bzbz bzbzVar, fcxy fcxyVar) throws Throwable {
        bzhc bzhcVar;
        Object obj;
        if (fcxyVar instanceof bzhc) {
            bzhcVar = (bzhc) fcxyVar;
            int i = bzhcVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzhcVar.d = i - Integer.MIN_VALUE;
            } else {
                bzhcVar = new bzhc(this, fcxyVar);
            }
        }
        Object obj2 = bzhcVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = bzhcVar.d;
        if (i2 == 0) {
            fctl.b(obj2);
            if (bzbzVar != null) {
                int i3 = bzbzVar.b.b;
                avbk avbkVar = bzgz.a(i3, bzas.a(9)) ? avbk.CMS_EVENT_TYPE_DELETE_TRIGGERED : bzgz.a(i3, bzas.a(17)) ? avbk.CMS_EVENT_TYPE_CREATE_TRIGGERED : (bzgz.a(i3, bzas.a(5)) || bzgz.a(i3, bzas.a(3)) || bzgz.a(i3, bzas.a(65)) || bzgz.a(i3, bzas.a(33))) ? avbk.CMS_EVENT_TYPE_UPDATE_TRIGGERED : avbk.CMS_EVENT_TYPE_UNKNOWN;
                bzba bzbaVar = this.f;
                String str = bzbzVar.a;
                Optional.empty();
                Optional.of(th);
                bzbaVar.e(avbkVar, str, bzbzVar);
                h(bzbzVar, th);
            }
            ((eksl) ((eksl) a.i()).g(th)).t("Uncaught exception while processing WorkHandler item %s", bzbzVar != null ? bzbzVar.b.a : "unknown");
            eiju eijuVarB = this.c.b(th);
            bzhcVar.a = th;
            bzhcVar.e = bzhhVar;
            bzhcVar.d = 1;
            obj = th;
            if (fdxs.c(eijuVarB, bzhcVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bzhhVar = bzhcVar.e;
            Object obj3 = bzhcVar.a;
            fctl.b(obj2);
            obj = obj3;
        }
        c(bzhhVar, (Throwable) obj);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b(Object obj, final avbk avbkVar, final bzbz bzbzVar, final Optional optional) {
        final String str = bzbzVar.a;
        fdap fdapVar = new fdap() { // from class: bzgx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj2) {
                bzca bzcaVar = (bzca) obj2;
                bzcaVar.getClass();
                this.a.f.b(avbkVar, str, optional, bzcaVar.a(), bzbzVar);
                return fctx.a;
            }
        };
        if (fctk.d(obj)) {
            try {
                fdapVar.invoke(obj);
            } catch (Throwable th) {
                obj = fctl.a(th);
            }
        }
        fdap fdapVar2 = new fdap() { // from class: bzgy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj2) {
                Throwable th2 = (Throwable) obj2;
                th2.getClass();
                Optional.of(th2);
                this.a.f.e(avbkVar, str, bzbzVar);
                return fctx.a;
            }
        };
        Throwable thC = fctk.c(obj);
        if (thC == null) {
            return obj;
        }
        try {
            fdapVar2.invoke(thC);
            throw thC;
        } catch (Throwable th2) {
            return fctl.a(th2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(bzhh bzhhVar, Throwable th) {
        String strC = bzhhVar.c(this.e);
        emcn emcnVarA = auls.a(th);
        emcnVarA.getClass();
        int i = emcnVarA.bs;
        Integer numValueOf = i == 0 ? null : Integer.valueOf(i);
        if (numValueOf != null) {
            this.b.e(strC, numValueOf.intValue());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(Object obj, bzbz bzbzVar) {
        Throwable thC = fctk.c(obj);
        if (thC != null) {
            h(bzbzVar, thC);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(Object obj, bzbz bzbzVar) {
        Throwable thC = fctk.c(obj);
        if (thC != null) {
            auvw.k(this.g, null, null, new bzhd(thC, this, bzbzVar, null), 3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(Object obj, bzhh bzhhVar) {
        if (fctk.d(obj)) {
            this.b.e(bzhhVar.c(this.e), 22);
        }
        Throwable thC = fctk.c(obj);
        if (thC != null) {
            c(bzhhVar, thC);
        }
    }
}
