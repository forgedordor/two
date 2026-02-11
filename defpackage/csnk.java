package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Duration;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csnk implements csng {
    public final fcsu a;
    private final Context b;
    private final ecjh c;
    private final csme d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csnk(Context context, ecjh ecjhVar, csme csmeVar, fcsu fcsuVar) {
        context.getClass();
        ecjhVar.getClass();
        csmeVar.getClass();
        this.b = context;
        this.c = ecjhVar;
        this.d = csmeVar;
        this.a = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009f, code lost:
    
        if (defpackage.crrj.b(r10, r2, r0) == r1) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.csng
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        csni csniVar;
        Object objA;
        if (fcxyVar instanceof csni) {
            csniVar = (csni) fcxyVar;
            int i = csniVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csniVar.c = i - Integer.MIN_VALUE;
            } else {
                csniVar = new csni(this, fcxyVar);
            }
        }
        Object objB = csniVar.a;
        Object obj = fcyl.a;
        int i2 = csniVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            if (this.d.b()) {
                try {
                    if (Build.VERSION.SDK_INT >= 33) {
                        this.b.getPackageManager().getPackageInfo("com.google.android.safetycore", PackageManager.PackageInfoFlags.of(0L));
                    } else {
                        this.b.getPackageManager().getPackageInfo("com.google.android.safetycore", 128);
                    }
                    objA = true;
                } catch (Throwable th) {
                    objA = fctl.a(th);
                }
                if (true == (objA instanceof fctj)) {
                    objA = false;
                }
                if (!((Boolean) objA).booleanValue()) {
                    csniVar.c = 1;
                    objB = b(csniVar);
                    if (objB != obj) {
                    }
                    return obj;
                }
            }
            return false;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
            return true;
        }
        fctl.b(objB);
        if (!((Boolean) objB).booleanValue()) {
            return false;
        }
        ecjh ecjhVar = this.c;
        fdap fdapVar = new fdap() { // from class: csnh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj2) {
                csnl csnlVar = (csnl) obj2;
                long epochMilli = ((cogw) this.a.a.b()).f().toEpochMilli();
                csnlVar.copyOnWrite();
                csnm csnmVar = (csnm) csnlVar.instance;
                csnm csnmVar2 = csnm.a;
                csnmVar.b = epochMilli;
                return fctx.a;
            }
        };
        csniVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        csnj csnjVar;
        Instant instant;
        if (fcxyVar instanceof csnj) {
            csnjVar = (csnj) fcxyVar;
            int i = csnjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csnjVar.c = i - Integer.MIN_VALUE;
            } else {
                csnjVar = new csnj(this, fcxyVar);
            }
        }
        Object obj = csnjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csnjVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            Instant instantF = ((cogw) this.a.b()).f();
            ListenableFuture listenableFutureA = this.c.a();
            listenableFutureA.getClass();
            csnjVar.d = instantF;
            csnjVar.c = 1;
            Object objC = fdxs.c(listenableFutureA, csnjVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            instant = instantF;
            obj = objC;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            instant = csnjVar.d;
            fctl.b(obj);
        }
        Duration durationBetween = Duration.between(Instant.ofEpochMilli(((csnm) obj).b), instant);
        Object objE = crtr.D.e();
        objE.getClass();
        return Boolean.valueOf(durationBetween.compareTo(eoob.b(((Number) objE).intValue())) > 0);
    }
}
