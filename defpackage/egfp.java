package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class egfp extends fcyz implements fdat {
    long a;
    Object b;
    int c;
    final /* synthetic */ egfq d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public egfp(egfq egfqVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = egfqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((egfp) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004d, code lost:
    
        if (defpackage.fdxs.c(r12, r11) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00e2, code lost:
    
        if (defpackage.fdxs.c(r12, r11) != r0) goto L22;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        long j;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            ekrg ekrgVar = egfq.a;
            ((ekrd) ekrgVar.h().h("com/google/apps/tiktok/account/data/google/InvalidateAndScheduleSync$onDeviceAccountsUpdated$1", "invokeSuspend", 59, "InvalidateAndScheduleSync.kt")).q("InvalidateAndScheduleSync start");
            egfq egfqVar = this.d;
            egfo egfoVar = egfqVar.g;
            if (egfoVar.b) {
                egsl egslVar = egfoVar.a;
                ((ekrd) ekrgVar.h().h("com/google/apps/tiktok/account/data/google/InvalidateAndScheduleSync$onDeviceAccountsUpdated$1", "invokeSuspend", 69, "InvalidateAndScheduleSync.kt")).q("InvalidateAndScheduleSync before invalidate");
                egcq egcqVar = egfqVar.c;
                egsa egsaVar = (egsa) egslVar;
                TimeUnit timeUnit = egsaVar.b;
                ListenableFuture listenableFutureF = egcqVar.f();
                this.b = timeUnit;
                long j2 = egsaVar.a;
                this.a = j2;
                this.c = 2;
                if (fdxs.c(listenableFutureF, this) != fcylVar) {
                    obj2 = timeUnit;
                    j = j2;
                    ekrg ekrgVar2 = egfq.a;
                    ((ekrd) ekrgVar2.h().h("com/google/apps/tiktok/account/data/google/InvalidateAndScheduleSync$onDeviceAccountsUpdated$1", "invokeSuspend", 77, "InvalidateAndScheduleSync.kt")).q("InvalidateAndScheduleSync after invalidate");
                    egfq egfqVar2 = this.d;
                    egfqVar2.e.a(eorv.a, "com.google.apps.tiktok.account.data.AllAccounts");
                    ((ekrd) ekrgVar2.h().h("com/google/apps/tiktok/account/data/google/InvalidateAndScheduleSync$onDeviceAccountsUpdated$1", "invokeSuspend", 89, "InvalidateAndScheduleSync.kt")).q("InvalidateAndScheduleSync after notifyLocalStateChange");
                    egsj egsjVarN = egsn.n(egdo.class);
                    egsjVarN.g(new egsb("com.google.apps.tiktok.account.data.SyncAccountsWorker", pzy.b));
                    ((egrx) egsjVarN).c = new egsa(j, (TimeUnit) obj2);
                    ListenableFuture listenableFutureC = egfqVar2.d.c(egsjVarN.h());
                    this.b = null;
                    this.c = 3;
                }
            } else {
                ListenableFuture listenableFutureG = egfqVar.b.g();
                this.c = 1;
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
            return fctx.a;
        }
        if (i != 2) {
            fctl.b(obj);
            ((ekrd) egfq.a.h().h("com/google/apps/tiktok/account/data/google/InvalidateAndScheduleSync$onDeviceAccountsUpdated$1", "invokeSuspend", 99, "InvalidateAndScheduleSync.kt")).q("InvalidateAndScheduleSync after work scheduled");
            return fctx.a;
        }
        j = this.a;
        obj2 = this.b;
        fctl.b(obj);
        ekrg ekrgVar22 = egfq.a;
        ((ekrd) ekrgVar22.h().h("com/google/apps/tiktok/account/data/google/InvalidateAndScheduleSync$onDeviceAccountsUpdated$1", "invokeSuspend", 77, "InvalidateAndScheduleSync.kt")).q("InvalidateAndScheduleSync after invalidate");
        egfq egfqVar22 = this.d;
        egfqVar22.e.a(eorv.a, "com.google.apps.tiktok.account.data.AllAccounts");
        ((ekrd) ekrgVar22.h().h("com/google/apps/tiktok/account/data/google/InvalidateAndScheduleSync$onDeviceAccountsUpdated$1", "invokeSuspend", 89, "InvalidateAndScheduleSync.kt")).q("InvalidateAndScheduleSync after notifyLocalStateChange");
        egsj egsjVarN2 = egsn.n(egdo.class);
        egsjVarN2.g(new egsb("com.google.apps.tiktok.account.data.SyncAccountsWorker", pzy.b));
        ((egrx) egsjVarN2).c = new egsa(j, (TimeUnit) obj2);
        ListenableFuture listenableFutureC2 = egfqVar22.d.c(egsjVarN2.h());
        this.b = null;
        this.c = 3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new egfp(this.d, fcxyVar);
    }
}
