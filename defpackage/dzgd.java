package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.google.android.gms.learning.InAppTrainerOptions;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import j$.time.Instant;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzgd implements dzfx {
    private final Context a;
    private final Executor b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzgd(Context context, Executor executor) {
        this.a = context;
        this.b = executor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ defn d(dzgd dzgdVar, String str, String str2, int i, deeq deeqVar) {
        ddje ddjeVar = new ddje();
        ddjeVar.b(str);
        ddjeVar.d(str2);
        ddjeVar.c(i);
        InAppTrainerOptions inAppTrainerOptionsA = ddjeVar.a();
        Context context = dzgdVar.a;
        Executor executor = dzgdVar.b;
        return ddlc.c(context, executor, inAppTrainerOptionsA).c(executor, deeqVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ fgvl h(evqs evqsVar, evqs evqsVar2) {
        fgvk fgvkVar = (fgvk) fgvl.a.createBuilder();
        fgvo fgvoVar = (fgvo) fgvq.a.createBuilder();
        fgvn fgvnVar = fgvn.a;
        fgvm fgvmVar = (fgvm) fgvnVar.createBuilder();
        fgvj fgvjVar = fgvj.a;
        fgvi fgviVar = (fgvi) fgvjVar.createBuilder();
        fgviVar.a(evqsVar2);
        fgvj fgvjVar2 = (fgvj) fgviVar.build();
        fgvmVar.copyOnWrite();
        fgvn fgvnVar2 = (fgvn) fgvmVar.instance;
        fgvjVar2.getClass();
        fgvnVar2.c = fgvjVar2;
        fgvnVar2.b = 1;
        fgvoVar.a("token", (fgvn) fgvmVar.build());
        fgvm fgvmVar2 = (fgvm) fgvnVar.createBuilder();
        fgvi fgviVar2 = (fgvi) fgvjVar.createBuilder();
        fgviVar2.a(evqsVar);
        fgvj fgvjVar3 = (fgvj) fgviVar2.build();
        fgvmVar2.copyOnWrite();
        fgvn fgvnVar3 = (fgvn) fgvmVar2.instance;
        fgvjVar3.getClass();
        fgvnVar3.c = fgvjVar3;
        fgvnVar3.b = 1;
        fgvoVar.a("application_package", (fgvn) fgvmVar2.build());
        fgvq fgvqVar = (fgvq) fgvoVar.build();
        fgvkVar.copyOnWrite();
        fgvl fgvlVar = (fgvl) fgvkVar.instance;
        fgvqVar.getClass();
        fgvlVar.c = fgvqVar;
        fgvlVar.b |= 1;
        return (fgvl) fgvkVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void i(final String str, final deeq deeqVar) {
        final int iIntValue = erxf.a(str).intValue();
        eork.m(new Callable() { // from class: dzga
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return dzgd.d(this.a, str, str, iIntValue, deeqVar);
            }
        }, this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x007d, code lost:
    
        if (r3.schedule(r1) == 1) goto L15;
     */
    @Override // defpackage.dzfx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(final String str, List<evqs> list) {
        Context context = this.a;
        final evqs evqsVarA = evqs.A(context.getPackageName());
        ddjt ddjtVarA = dzgg.a(context);
        final List listG = ekjz.g(ekjz.g(list, new ejvr() { // from class: dzfy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return dzgd.h(evqsVarA, (evqs) obj);
            }
        }), new ejvr() { // from class: ddjr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return ((fgvl) obj).toByteString();
            }
        });
        ddjt.a(str);
        Context context2 = ddjtVarA.a;
        Class cls = ddjtVarA.d;
        long j = ddjk.a;
        if (Log.isLoggable("ExampleStrDataTtlSvc", 3)) {
            Log.d("ExampleStrDataTtlSvc", "maybeScheduleExampleDataTtl");
        }
        JobScheduler jobScheduler = (JobScheduler) context2.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            JobInfo pendingJob = jobScheduler.getPendingJob(216934020);
            JobInfo.Builder requiresCharging = new JobInfo.Builder(216934020, new ComponentName(context2, (Class<?>) cls)).setPersisted(true).setRequiresCharging(true);
            long j2 = ddjk.a;
            JobInfo jobInfoBuild = requiresCharging.setPeriodic(j2).build();
            if (pendingJob == null || pendingJob.isRequireCharging() != jobInfoBuild.isRequireCharging() || pendingJob.getIntervalMillis() != j2) {
                try {
                } catch (IllegalArgumentException e) {
                    Log.e("ExampleStrDataTtlSvc", "Buggy schedule() implementation!", e);
                }
            }
            eork.r(ddjtVarA.b.a(new ejvr() { // from class: ddjq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    ddjx ddjxVar = (ddjx) obj;
                    for (evqs evqsVar : listG) {
                        String str2 = str;
                        ContentValues contentValues = new ContentValues();
                        diep diepVar = ddjxVar.b;
                        contentValues.put("time", Long.valueOf(Instant.now().toEpochMilli()));
                        contentValues.put("collection_name", str2);
                        contentValues.put("selection_key", Integer.valueOf(ddjxVar.c.nextInt(2147483646) + 1));
                        contentValues.put(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.VALUE, evqsVar.I());
                        ddjxVar.a.insertWithOnConflict("collections", null, contentValues, 5);
                        ddjy.b("Added example to collection ".concat(String.valueOf(str2)));
                    }
                    SQLiteDatabase sQLiteDatabase = ddjxVar.a;
                    long jQueryNumEntries = DatabaseUtils.queryNumEntries(sQLiteDatabase, "collections") - 10000;
                    if (jQueryNumEntries > 0) {
                        sQLiteDatabase.delete("collections", a.A(jQueryNumEntries, "id IN (SELECT id FROM collections ORDER BY id ASC LIMIT ", ")"), new String[0]);
                        ddjy.b(a.A(jQueryNumEntries, "Deleted ", " examples"));
                    }
                    return null;
                }
            }), new dzgc(), this.b);
            return;
        }
        throw new ddjs();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzfx
    public void b(String str) {
        i(str, new deeq() { // from class: dzfz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.deeq
            public final Object a(defn defnVar) {
                return ((ddjd) defnVar.i()).a();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzfx
    public void c(String str) {
        i(str, new deeq() { // from class: dzgb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.deeq
            public final Object a(defn defnVar) {
                return ((ddjd) defnVar.i()).b();
            }
        });
    }
}
