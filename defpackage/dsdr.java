package defpackage;

import android.app.job.JobScheduler;
import android.content.SharedPreferences;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dsdr extends fcyz implements fdat {
    Object a;
    long b;
    long c;
    int d;
    final /* synthetic */ dsdu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dsdr(dsdu dsduVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = dsduVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dsdr) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0086  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        SharedPreferences sharedPreferences;
        long j;
        long j2;
        SharedPreferences sharedPreferences2;
        long j3;
        fcyl fcylVar = fcyl.a;
        int i = this.d;
        if (i == 0) {
            fctl.b(obj);
            dsdu.a.o().q("Scheduling jobs on startup");
            Object objB = this.e.c.b();
            objB.getClass();
            this.d = 1;
            obj = fdxs.c((ListenableFuture) objB, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                j3 = this.b;
                Object obj2 = this.a;
                fctl.b(obj);
                sharedPreferences2 = obj2;
                Object systemService = this.e.d.getSystemService("jobscheduler");
                systemService.getClass();
                JobScheduler jobScheduler = (JobScheduler) systemService;
                jobScheduler.cancel(1573857706);
                jobScheduler.cancel(1573857705);
                jobScheduler.cancel(1573857707);
                j2 = j3;
                sharedPreferences = sharedPreferences2;
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putLong("GNP_JOBS_SCHEDULED_TIMESTAMP_MS", j2);
                editorEdit.apply();
                return fctx.a;
            }
            j2 = this.c;
            j = this.b;
            Object obj3 = this.a;
            fctl.b(obj);
            sharedPreferences = obj3;
            if (j == 0) {
                dsdu.a.o().q("Scheduling one-off sync job and canceling migrated jobs");
                dsdu dsduVar = this.e;
                this.a = sharedPreferences;
                this.b = j2;
                this.d = 3;
                if (dsduVar.c(this) != fcylVar) {
                    sharedPreferences2 = sharedPreferences;
                    j3 = j2;
                    Object systemService2 = this.e.d.getSystemService("jobscheduler");
                    systemService2.getClass();
                    JobScheduler jobScheduler2 = (JobScheduler) systemService2;
                    jobScheduler2.cancel(1573857706);
                    jobScheduler2.cancel(1573857705);
                    jobScheduler2.cancel(1573857707);
                    j2 = j3;
                    sharedPreferences = sharedPreferences2;
                }
                return fcylVar;
            }
            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
            editorEdit2.putLong("GNP_JOBS_SCHEDULED_TIMESTAMP_MS", j2);
            editorEdit2.apply();
            return fctx.a;
        }
        fctl.b(obj);
        sharedPreferences = (SharedPreferences) obj;
        j = sharedPreferences.getLong("GNP_JOBS_SCHEDULED_TIMESTAMP_MS", 0L);
        dsdu dsduVar2 = this.e;
        long epochMilli = dsduVar2.e.f().toEpochMilli();
        if ((-86400000) + epochMilli < j) {
            dsdu.a.o().q("Rescheduling startup job interval did not pass, not re-scheduling.");
            return fctx.a;
        }
        this.a = sharedPreferences;
        this.b = j;
        this.c = epochMilli;
        this.d = 2;
        if (dsduVar2.d(this) != fcylVar) {
            j2 = epochMilli;
            if (j == 0) {
            }
            SharedPreferences.Editor editorEdit22 = sharedPreferences.edit();
            editorEdit22.putLong("GNP_JOBS_SCHEDULED_TIMESTAMP_MS", j2);
            editorEdit22.apply();
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dsdr(this.e, fcxyVar);
    }
}
