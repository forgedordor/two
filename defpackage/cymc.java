package defpackage;

import android.app.job.JobInfo;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cymc implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ cymk b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cymc(fdpm fdpmVar, cymk cymkVar) {
        this.a = fdpmVar;
        this.b = cymkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cymb cymbVar;
        if (fcxyVar instanceof cymb) {
            cymbVar = (cymb) fcxyVar;
            int i = cymbVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cymbVar.b = i - Integer.MIN_VALUE;
            } else {
                cymbVar = new cymb(this, fcxyVar);
            }
        }
        Object obj2 = cymbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cymbVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            List<JobInfo> allPendingJobs = this.b.b.getAllPendingJobs();
            cymbVar.b = 1;
            if (fdpmVar.fO(allPendingJobs, cymbVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
