package defpackage;

import android.app.job.JobInfo;
import android.os.Build;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cymf implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ cymk b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cymf(fdpm fdpmVar, cymk cymkVar) {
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
        cyme cymeVar;
        int pendingJobReason;
        if (fcxyVar instanceof cyme) {
            cymeVar = (cyme) fcxyVar;
            int i = cymeVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cymeVar.b = i - Integer.MIN_VALUE;
            } else {
                cymeVar = new cyme(this, fcxyVar);
            }
        }
        Object obj2 = cymeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cymeVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            List list = (List) obj;
            list.getClass();
            ArrayList<JobInfo> arrayList = new ArrayList();
            for (Object obj3 : list) {
                if (((JobInfo) obj3).getExtras().containsKey("EXTRA_WORK_SPEC_ID")) {
                    arrayList.add(obj3);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(arrayList, 10)), 16));
            for (JobInfo jobInfo : arrayList) {
                String string = jobInfo.getExtras().getString("EXTRA_WORK_SPEC_ID");
                string.getClass();
                if (Build.VERSION.SDK_INT >= 34) {
                    cymk cymkVar = this.b;
                    pendingJobReason = cymkVar.b.getPendingJobReason(jobInfo.getId());
                } else {
                    pendingJobReason = 0;
                }
                fcti fctiVar = new fcti(string, new Integer(pendingJobReason));
                linkedHashMap.put(fctiVar.a, fctiVar.b);
            }
            cymeVar.b = 1;
            if (fdpmVar.fO(linkedHashMap, cymeVar) == fcylVar) {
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
