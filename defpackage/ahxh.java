package defpackage;

import j$.time.Duration;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ahxh extends fcyz implements fdat {
    int a;
    int b;
    final /* synthetic */ ahxy c;
    final /* synthetic */ long d;
    final /* synthetic */ UUID e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahxh(ahxy ahxyVar, long j, UUID uuid, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = ahxyVar;
        this.d = j;
        this.e = uuid;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ahxh) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|31|(1:(6:5|6|7|21|29|30)(3:8|9|10))(5:13|33|14|(1:16)|25)|35|17|18|(2:20|25)|21|29|30|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
    
        r2 = r4;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objA;
        int i;
        Object objA2;
        fcyl fcylVar = fcyl.a;
        int iIntValue = this.b;
        int iIntValue2 = 0;
        try {
        } catch (Exception e) {
            e = e;
        }
        if (iIntValue == 0) {
            fctl.b(obj);
            try {
                ahxy ahxyVar = this.c;
                this.a = 0;
                this.b = 1;
                objA = fdin.a(eicg.a(ahxyVar.g), new ahxn(null), this);
                if (objA != fcylVar) {
                    i = 0;
                }
                return fcylVar;
            } catch (Exception e2) {
                e = e2;
                iIntValue = 0;
                ekrw ekrwVarJ = ahxy.a.j();
                ekrwVarJ.X(eksq.a, "BugleRestore");
                ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/restore/impl/BasicRestoreWorkflowSteps$doBugleDbRestore$2$1$2$1", "invokeSuspend", 374, "BasicRestoreWorkflowSteps.kt")).q("Failed to gather metrics for doBugleDbRestore complete event. Resolving metrics to default value.");
                ahwi ahwiVar = (ahwi) this.c.i.b();
                long j = this.d;
                enzp enzpVar = enzp.DO_BUGLE_DATABASE_RESTORE;
                Duration durationOfSeconds = Duration.ofSeconds(fdhi.h(j), fdhi.d(j));
                durationOfSeconds.getClass();
                ahwi.a(ahwiVar, enzpVar, this.e, iIntValue, 0, 0, iIntValue2, null, durationOfSeconds, null, null, null, 1880);
                return fctx.a;
            }
        }
        if (iIntValue != 1) {
            iIntValue = this.a;
            fctl.b(obj);
            objA2 = obj;
            iIntValue2 = ((Number) objA2).intValue();
            ahwi ahwiVar2 = (ahwi) this.c.i.b();
            long j2 = this.d;
            enzp enzpVar2 = enzp.DO_BUGLE_DATABASE_RESTORE;
            Duration durationOfSeconds2 = Duration.ofSeconds(fdhi.h(j2), fdhi.d(j2));
            durationOfSeconds2.getClass();
            ahwi.a(ahwiVar2, enzpVar2, this.e, iIntValue, 0, 0, iIntValue2, null, durationOfSeconds2, null, null, null, 1880);
            return fctx.a;
        }
        int i2 = this.a;
        fctl.b(obj);
        i = i2;
        objA = obj;
        iIntValue = ((Number) objA).intValue();
        ahxy ahxyVar2 = this.c;
        this.a = iIntValue;
        this.b = 2;
        objA2 = fdin.a(eicg.a(ahxyVar2.g), new ahxl(null), this);
        if (objA2 == fcylVar) {
            return fcylVar;
        }
        iIntValue2 = ((Number) objA2).intValue();
        ahwi ahwiVar22 = (ahwi) this.c.i.b();
        long j22 = this.d;
        enzp enzpVar22 = enzp.DO_BUGLE_DATABASE_RESTORE;
        Duration durationOfSeconds22 = Duration.ofSeconds(fdhi.h(j22), fdhi.d(j22));
        durationOfSeconds22.getClass();
        ahwi.a(ahwiVar22, enzpVar22, this.e, iIntValue, 0, 0, iIntValue2, null, durationOfSeconds22, null, null, null, 1880);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ahxh(this.c, this.d, this.e, fcxyVar);
    }
}
