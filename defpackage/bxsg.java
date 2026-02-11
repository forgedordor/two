package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Arrays;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bxsg implements bxrw {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/search/appsearch/LegacyIcingIndexerImpl");
    public final fcsu b;
    public final fcsu c;
    private final fdjx d;
    private final byav e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bxsg(fdjx fdjxVar, byav byavVar, fcsu fcsuVar, fcsu fcsuVar2) {
        fdjxVar.getClass();
        byavVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.d = fdjxVar;
        this.e = byavVar;
        this.b = fcsuVar;
        this.c = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxrw
    public final eiju a() {
        return auvw.c(this.d, fcyi.a, fdjz.a, new bxrx(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxrw
    public final eiju b(int i, Set set) {
        return auvw.c(this.d, fcyi.a, fdjz.a, new bxsa(this, set, i, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxrw
    public final eiju c(int i, Set set) {
        return auvw.c(this.d, fcyi.a, fdjz.a, new bxse(this, set, i, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Set set, fcxy fcxyVar) throws Throwable {
        bxsb bxsbVar;
        dzub dzubVar;
        if (fcxyVar instanceof bxsb) {
            bxsbVar = (bxsb) fcxyVar;
            int i = bxsbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bxsbVar.c = i - Integer.MIN_VALUE;
            } else {
                bxsbVar = new bxsb(this, fcxyVar);
            }
        }
        Object obj = bxsbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bxsbVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            byav byavVar = this.e;
            fcsu fcsuVar = this.b;
            dzub dzubVarA = byavVar.a();
            esab esabVar = (esab) fcsuVar.b();
            String[] strArr = (String[]) set.toArray(new String[0]);
            ListenableFuture listenableFutureA = drgi.a(esabVar.a((String[]) Arrays.copyOf(strArr, strArr.length)));
            bxsbVar.d = dzubVarA;
            bxsbVar.c = 1;
            Object objC = fdxs.c(listenableFutureA, bxsbVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            obj = objC;
            dzubVar = dzubVarA;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dzubVar = bxsbVar.d;
            fctl.b(obj);
        }
        this.e.b(dzubVar);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Set set, fcxy fcxyVar) throws Throwable {
        bxsf bxsfVar;
        dzub dzubVar;
        if (fcxyVar instanceof bxsf) {
            bxsfVar = (bxsf) fcxyVar;
            int i = bxsfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bxsfVar.c = i - Integer.MIN_VALUE;
            } else {
                bxsfVar = new bxsf(this, fcxyVar);
            }
        }
        Object obj = bxsfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bxsfVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            byav byavVar = this.e;
            fcsu fcsuVar = this.b;
            dzub dzubVarA = byavVar.a();
            esab esabVar = (esab) fcsuVar.b();
            esal[] esalVarArr = (esal[]) set.toArray(new esal[0]);
            ListenableFuture listenableFutureA = drgi.a(esabVar.c((esal[]) Arrays.copyOf(esalVarArr, esalVarArr.length)));
            bxsfVar.d = dzubVarA;
            bxsfVar.c = 1;
            Object objC = fdxs.c(listenableFutureA, bxsfVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            obj = objC;
            dzubVar = dzubVarA;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dzubVar = bxsfVar.d;
            fctl.b(obj);
        }
        this.e.c(dzubVar);
        return fctx.a;
    }
}
