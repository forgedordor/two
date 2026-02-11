package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlyj implements dlym {
    public static final ekrg a = ekrg.c("com/google/android/libraries/compose/audio/processor/AudioLevelProcessor");
    public final dlyk b;
    public final fdue c;
    public final fduj d;
    private final fdjx e;
    private fdlr f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlyj(fdjx fdjxVar, dlyk dlykVar) {
        fdjxVar.getClass();
        this.e = fdjxVar;
        this.b = dlykVar;
        fdue fdueVarE = fdun.e(0, 0, 0, 7);
        this.c = fdueVarE;
        this.d = new fdug(fdueVarE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        dlyc dlycVar;
        if (fcxyVar instanceof dlyc) {
            dlycVar = (dlyc) fcxyVar;
            int i = dlycVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dlycVar.d = i - Integer.MIN_VALUE;
            } else {
                dlycVar = new dlyc(this, fcxyVar);
            }
        }
        Object obj = dlycVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dlycVar.d;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = dlycVar.a;
            fctl.b(obj);
            return obj2;
        }
        fctl.b(obj);
        fdjd fdjdVar = new fdjd();
        long millis = ((r11.b * r11.c) * this.b.d.toMillis()) / eoob.g(1).toMillis();
        ((ekrd) a.h().h("com/google/android/libraries/compose/audio/processor/AudioLevelProcessor", "launchInputCoroutine", 65, "AudioLevelProcessor.kt")).s("Starting audio level processing with polling window of: %d", millis);
        fdlr fdlrVarD = fdil.d(this.e, null, null, new dlyh(this, fdjdVar, millis, null), 3);
        dlycVar.a = fdlrVarD;
        dlycVar.d = 1;
        return fdjdVar.hJ(dlycVar) == fcylVar ? fcylVar : fdlrVarD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlym
    public final Object b(fcxy fcxyVar) {
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlym
    public final Object c(fcxy fcxyVar) {
        fdlr fdlrVar = this.f;
        if (fdlrVar != null) {
            fdlrVar.t(new CancellationException("AudioLevelProcessor released."));
        }
        this.f = null;
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dlym
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        dlyi dlyiVar;
        dlyj dlyjVar;
        if (fcxyVar instanceof dlyi) {
            dlyiVar = (dlyi) fcxyVar;
            int i = dlyiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dlyiVar.c = i - Integer.MIN_VALUE;
            } else {
                dlyiVar = new dlyi(this, fcxyVar);
            }
        }
        Object objA = dlyiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dlyiVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            dlyiVar.d = this;
            dlyiVar.c = 1;
            objA = a(dlyiVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            dlyjVar = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dlyjVar = dlyiVar.d;
            fctl.b(objA);
        }
        dlyjVar.f = (fdlr) objA;
        return fctx.a;
    }
}
