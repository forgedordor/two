package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Duration;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class choe implements chnt {
    public final egmr a;
    public final fdjx b;
    private final cogw c;
    private final eilt d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public choe(egmr egmrVar, fdjx fdjxVar, cogw cogwVar, eilt eiltVar) {
        egmrVar.getClass();
        fdjxVar.getClass();
        cogwVar.getClass();
        eiltVar.getClass();
        this.a = egmrVar;
        this.b = fdjxVar;
        this.c = cogwVar;
        this.d = eiltVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final Object h(eilt eiltVar, String str, String[] strArr, final fdae fdaeVar) {
        ejxr ejxrVar = new ejxr() { // from class: chnw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return fdaeVar.invoke();
            }
        };
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, 0);
        eieh eiehVarC = eilt.c();
        if (eiehVarC == null) {
            return eiltVar.a(ejxrVar, str, strArr2);
        }
        try {
            return eiltVar.a(ejxrVar, str, strArr2);
        } finally {
            eidc.a(eiehVarC);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.chnt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(final chpo chpoVar, fcxy fcxyVar) throws Throwable {
        chnx chnxVar;
        if (fcxyVar instanceof chnx) {
            chnxVar = (chnx) fcxyVar;
            int i = chnxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chnxVar.c = i - Integer.MIN_VALUE;
            } else {
                chnxVar = new chnx(this, fcxyVar);
            }
        }
        Object objC = chnxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chnxVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            Object objH = h(this.d, "KeyValueProfileCacheImpl#getIfPresent", new String[0], new fdae() { // from class: chnv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    chpn chpnVar = (chpn) chpo.a.createBuilder();
                    chpnVar.getClass();
                    String str = chpoVar.c;
                    str.getClass();
                    chpp.c(str, chpnVar);
                    return this.a.a.a(chpp.a(chpnVar));
                }
            });
            objH.getClass();
            chnxVar.c = 1;
            objC = fdxs.c((ListenableFuture) objH, chnxVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return ((ejwi) objC).f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.chnt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(chpo chpoVar, fcxy fcxyVar) throws Throwable {
        choa choaVar;
        if (fcxyVar instanceof choa) {
            choaVar = (choa) fcxyVar;
            int i = choaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                choaVar.c = i - Integer.MIN_VALUE;
            } else {
                choaVar = new choa(this, fcxyVar);
            }
        }
        Object objG = choaVar.a;
        Object obj = fcyl.a;
        int i2 = choaVar.c;
        if (i2 == 0) {
            fctl.b(objG);
            choaVar.c = 1;
            objG = g(chpoVar, choaVar);
            if (objG == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objG);
        }
        return Boolean.valueOf(!((Boolean) objG).booleanValue());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        if (r8 != r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.chnt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(chpo chpoVar, fcxy fcxyVar) throws Throwable {
        chob chobVar;
        if (fcxyVar instanceof chob) {
            chobVar = (chob) fcxyVar;
            int i = chobVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chobVar.c = i - Integer.MIN_VALUE;
            } else {
                chobVar = new chob(this, fcxyVar);
            }
        }
        Object objB = chobVar.a;
        Object obj = fcyl.a;
        int i2 = chobVar.c;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objB);
            chobVar.d = chpoVar;
            chobVar.c = 1;
            objB = b(chpoVar, chobVar);
            if (objB != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
            if (!((Boolean) objB).booleanValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        chpoVar = chobVar.d;
        fctl.b(objB);
        if (((Boolean) objB).booleanValue()) {
            chobVar.d = null;
            chobVar.c = 2;
            objB = f(chpoVar, chobVar);
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.chnt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(chpo chpoVar, fcxy fcxyVar) throws Throwable {
        choc chocVar;
        if (fcxyVar instanceof choc) {
            chocVar = (choc) fcxyVar;
            int i = chocVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chocVar.c = i - Integer.MIN_VALUE;
            } else {
                chocVar = new choc(this, fcxyVar);
            }
        }
        Object objB = chocVar.a;
        Object obj = fcyl.a;
        int i2 = chocVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            chocVar.d = chpoVar;
            chocVar.c = 1;
            objB = b(chpoVar, chocVar);
            if (objB != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
            return objB;
        }
        chpoVar = chocVar.d;
        fctl.b(objB);
        if (!((Boolean) objB).booleanValue()) {
            return false;
        }
        chocVar.d = null;
        chocVar.c = 2;
        Object objF = f(chpoVar, chocVar);
        return objF == obj ? obj : objF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chnt
    public final Object e(final chpo chpoVar, final chpk chpkVar, fcxy fcxyVar) {
        Object objH = h(this.d, "KeyValueProfileCacheImpl#put", new String[0], new fdae() { // from class: chnu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                chpn chpnVar = (chpn) chpo.a.createBuilder();
                chpnVar.getClass();
                String str = chpoVar.c;
                str.getClass();
                chpp.c(str, chpnVar);
                chpo chpoVarA = chpp.a(chpnVar);
                fcyi fcyiVar = fcyi.a;
                fdjz fdjzVar = fdjz.a;
                fcyh fcyhVarA = eicg.a(fcyiVar);
                chod chodVar = new chod(null, chpkVar);
                choe choeVar = this.a;
                return choeVar.a.b(chpoVarA, fdxs.b(choeVar.b, fcyhVarA, fdjzVar, chodVar));
            }
        });
        objH.getClass();
        Object objC = fdxs.c((ListenableFuture) objH, fcxyVar);
        return objC == fcyl.a ? objC : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(chpo chpoVar, fcxy fcxyVar) throws Throwable {
        chny chnyVar;
        boolean z;
        if (fcxyVar instanceof chny) {
            chnyVar = (chny) fcxyVar;
            int i = chnyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chnyVar.c = i - Integer.MIN_VALUE;
            } else {
                chnyVar = new chny(this, fcxyVar);
            }
        }
        Object objA = chnyVar.a;
        Object obj = fcyl.a;
        int i2 = chnyVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            chpn chpnVar = (chpn) chpo.a.createBuilder();
            chpnVar.getClass();
            String str = chpoVar.c;
            str.getClass();
            chpp.c(str, chpnVar);
            chpo chpoVarA = chpp.a(chpnVar);
            chnyVar.d = chpoVar;
            chnyVar.c = 1;
            objA = a(chpoVarA, chnyVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            chpoVar = chnyVar.d;
            fctl.b(objA);
        }
        egnd egndVar = (egnd) objA;
        long j = chpoVar.d;
        if (egndVar != null) {
            z = Duration.between(egndVar.b, this.c.f()).compareTo(Duration.ofHours(j)) > 0;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(chpo chpoVar, fcxy fcxyVar) throws Throwable {
        chnz chnzVar;
        if (fcxyVar instanceof chnz) {
            chnzVar = (chnz) fcxyVar;
            int i = chnzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chnzVar.c = i - Integer.MIN_VALUE;
            } else {
                chnzVar = new chnz(this, fcxyVar);
            }
        }
        Object objA = chnzVar.a;
        Object obj = fcyl.a;
        int i2 = chnzVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            chpn chpnVar = (chpn) chpo.a.createBuilder();
            chpnVar.getClass();
            String str = chpoVar.c;
            str.getClass();
            chpp.c(str, chpnVar);
            chpo chpoVarA = chpp.a(chpnVar);
            chnzVar.c = 1;
            objA = a(chpoVarA, chnzVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return Boolean.valueOf(((egnd) objA) == null);
    }
}
