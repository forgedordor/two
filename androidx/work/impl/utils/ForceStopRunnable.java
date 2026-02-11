package androidx.work.impl.utils;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import com.android.vcard.VCardConfig;
import defpackage.a;
import defpackage.aee$$ExternalSyntheticApiModelOutline0;
import defpackage.fcti;
import defpackage.fcwa;
import defpackage.fddu;
import defpackage.lal;
import defpackage.lbz;
import defpackage.pex;
import defpackage.pff;
import defpackage.phn;
import defpackage.pkl;
import defpackage.pzd;
import defpackage.qar;
import defpackage.qas;
import defpackage.qbj;
import defpackage.qbo;
import defpackage.qcz;
import defpackage.qdo;
import defpackage.qdp;
import defpackage.qee;
import defpackage.qfv;
import defpackage.qfx;
import defpackage.qig;
import defpackage.qiu;
import defpackage.qiw;
import defpackage.qjc;
import defpackage.qjg;
import defpackage.qjn;
import defpackage.qjo;
import defpackage.qlj;
import defpackage.qlk;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ForceStopRunnable implements Runnable {
    private static final String a = qas.d("ForceStopRunnable");
    private static final long b = TimeUnit.DAYS.toMillis(3650);
    private final Context c;
    private final qee d;
    private final qlj e;
    private int f = 0;

    /* compiled from: PG */
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {
        private static final String a = qas.d("ForceStopRunnable$Rcvr");

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            int i = ((qar) qas.c()).a;
            String str = a;
            if (i <= 2) {
                Log.v(str, "Rescheduling alarm that keeps track of force-stops.");
            }
            ForceStopRunnable.a(context);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ForceStopRunnable(Context context, qee qeeVar) {
        this.c = context.getApplicationContext();
        this.d = qeeVar;
        this.e = qeeVar.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void a(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntentB = b(context, Build.VERSION.SDK_INT >= 31 ? 167772160 : VCardConfig.FLAG_CONVERT_PHONETIC_NAME_STRINGS);
        long jCurrentTimeMillis = System.currentTimeMillis() + b;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, pendingIntentB);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static PendingIntent b(Context context, int i) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return PendingIntent.getBroadcast(context, -1, intent, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0322 A[Catch: SQLiteTableLockedException -> 0x0397, SQLiteFullException -> 0x0399, SQLiteDiskIOException -> 0x039b, SQLiteDatabaseLockedException -> 0x039d, SQLiteDatabaseCorruptException -> 0x039f, SQLiteConstraintException -> 0x03a1, SQLiteCantOpenDatabaseException -> 0x03a3, SQLiteAccessPermException -> 0x03a5, all -> 0x043a, TRY_ENTER, TryCatch #12 {all -> 0x043a, blocks: (B:3:0x0006, B:5:0x0012, B:9:0x0037, B:11:0x0048, B:13:0x007a, B:14:0x00b6, B:16:0x00c1, B:18:0x00d2, B:19:0x00da, B:21:0x00e0, B:23:0x00f8, B:25:0x00fe, B:26:0x0111, B:28:0x0117, B:30:0x012a, B:29:0x0120, B:17:0x00c6, B:32:0x0132, B:33:0x013d, B:39:0x0175, B:41:0x017d, B:43:0x0183, B:45:0x018a, B:47:0x0190, B:48:0x0194, B:50:0x019a, B:52:0x01a6, B:53:0x01ac, B:54:0x01b4, B:55:0x01b8, B:57:0x01be, B:59:0x01ca, B:63:0x01dc, B:69:0x01fa, B:71:0x01ff, B:72:0x0202, B:73:0x0203, B:144:0x0389, B:145:0x038c, B:87:0x026d, B:93:0x0279, B:95:0x0289, B:97:0x0293, B:99:0x02b5, B:103:0x02c0, B:106:0x02cc, B:107:0x02cf, B:109:0x02df, B:111:0x02e5, B:113:0x02f3, B:115:0x02f8, B:117:0x02fe, B:119:0x030e, B:132:0x0343, B:122:0x0317, B:127:0x0322, B:124:0x031c, B:131:0x0339, B:181:0x03b8, B:183:0x03c1, B:187:0x03ce, B:189:0x03e3, B:190:0x03f0, B:191:0x03f1, B:193:0x0413, B:147:0x038e, B:148:0x0396, B:196:0x0419, B:198:0x0430, B:201:0x0439, B:6:0x001e), top: B:210:0x0006, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03f1 A[Catch: all -> 0x043a, TRY_LEAVE, TryCatch #12 {all -> 0x043a, blocks: (B:3:0x0006, B:5:0x0012, B:9:0x0037, B:11:0x0048, B:13:0x007a, B:14:0x00b6, B:16:0x00c1, B:18:0x00d2, B:19:0x00da, B:21:0x00e0, B:23:0x00f8, B:25:0x00fe, B:26:0x0111, B:28:0x0117, B:30:0x012a, B:29:0x0120, B:17:0x00c6, B:32:0x0132, B:33:0x013d, B:39:0x0175, B:41:0x017d, B:43:0x0183, B:45:0x018a, B:47:0x0190, B:48:0x0194, B:50:0x019a, B:52:0x01a6, B:53:0x01ac, B:54:0x01b4, B:55:0x01b8, B:57:0x01be, B:59:0x01ca, B:63:0x01dc, B:69:0x01fa, B:71:0x01ff, B:72:0x0202, B:73:0x0203, B:144:0x0389, B:145:0x038c, B:87:0x026d, B:93:0x0279, B:95:0x0289, B:97:0x0293, B:99:0x02b5, B:103:0x02c0, B:106:0x02cc, B:107:0x02cf, B:109:0x02df, B:111:0x02e5, B:113:0x02f3, B:115:0x02f8, B:117:0x02fe, B:119:0x030e, B:132:0x0343, B:122:0x0317, B:127:0x0322, B:124:0x031c, B:131:0x0339, B:181:0x03b8, B:183:0x03c1, B:187:0x03ce, B:189:0x03e3, B:190:0x03f0, B:191:0x03f1, B:193:0x0413, B:147:0x038e, B:148:0x0396, B:196:0x0419, B:198:0x0430, B:201:0x0439, B:6:0x001e), top: B:210:0x0006, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03c1 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v48, types: [java.util.Map] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        boolean z;
        PendingIntent pendingIntentB;
        LinkedHashMap linkedHashMapC;
        try {
            qee qeeVar = this.d;
            pzd pzdVar = qeeVar.d;
            if (!TextUtils.isEmpty(pzdVar.g)) {
                boolean zA = qlk.a(this.c, pzdVar);
                qas.c().a(a, a.r(zA, "Is default app process = "));
                if (zA) {
                }
            }
            qas.c().a(a, "The default process name was not specified.");
            while (true) {
                try {
                    Context context = this.c;
                    context.getClass();
                    if (qdo.a(context).exists()) {
                        qas qasVarC = qas.c();
                        String str = qdp.a;
                        qasVarC.a(str, "Migrating WorkDatabase to the no-backup directory");
                        File fileA = qdo.a(context);
                        File noBackupFilesDir = context.getNoBackupFilesDir();
                        noBackupFilesDir.getClass();
                        File file = new File(noBackupFilesDir, "androidx.work.workdb");
                        String[] strArr = qdp.b;
                        int length = strArr.length;
                        LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(3), 16));
                        int i2 = 0;
                        for (int i3 = 3; i2 < i3; i3 = 3) {
                            String str2 = strArr[i2];
                            fcti fctiVar = new fcti(new File(String.valueOf(fileA.getPath()).concat(String.valueOf(str2))), new File(String.valueOf(file.getPath()).concat(String.valueOf(str2))));
                            linkedHashMap.put(fctiVar.a, fctiVar.b);
                            i2++;
                        }
                        fcti fctiVar2 = new fcti(fileA, file);
                        if (linkedHashMap.isEmpty()) {
                            linkedHashMapC = fcwa.c(fctiVar2);
                        } else {
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                            linkedHashMap2.put(fctiVar2.a, fctiVar2.b);
                            linkedHashMapC = linkedHashMap2;
                        }
                        for (Map.Entry entry : linkedHashMapC.entrySet()) {
                            File file2 = (File) entry.getKey();
                            File file3 = (File) entry.getValue();
                            if (file2.exists()) {
                                if (file3.exists()) {
                                    qas.c();
                                    Objects.toString(file3);
                                    Log.w(str, "Over-writing contents of ".concat(String.valueOf(file3)));
                                }
                                qas.c().a(str, file2.renameTo(file3) ? a.i(file3, file2, "Migrated ", "to ") : a.j(file3, file2, "Renaming ", " to ", " failed"));
                            }
                        }
                    }
                    qas qasVarC2 = qas.c();
                    String str3 = a;
                    qasVarC2.a(str3, "Performing cleanup operations.");
                    try {
                        try {
                            WorkDatabase workDatabase = qeeVar.e;
                            String str4 = qfx.a;
                            JobScheduler jobSchedulerA = qfv.a(context);
                            List<JobInfo> listE = qfx.e(context, jobSchedulerA);
                            pex pexVar = ((qiu) workDatabase.A()).a;
                            pff pffVarA = pff.a("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
                            pexVar.m();
                            Cursor cursorA = phn.a(pexVar, pffVarA, false);
                            try {
                                ArrayList arrayList = new ArrayList(cursorA.getCount());
                                while (cursorA.moveToNext()) {
                                    arrayList.add(cursorA.getString(0));
                                }
                                cursorA.close();
                                pffVarA.j();
                                HashSet hashSet = new HashSet(listE != null ? listE.size() : 0);
                                if (listE != null && !listE.isEmpty()) {
                                    for (JobInfo jobInfo : listE) {
                                        qiw qiwVarA = qfx.a(jobInfo);
                                        if (qiwVarA != null) {
                                            hashSet.add(qiwVarA.a);
                                        } else {
                                            qfx.f(jobSchedulerA, jobInfo.getId());
                                        }
                                    }
                                }
                                Iterator it = arrayList.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (!hashSet.contains((String) it.next())) {
                                            qas.c().a(qfx.a, "Reconciling jobs");
                                            z = true;
                                            break;
                                        }
                                    } else {
                                        z = false;
                                        break;
                                    }
                                }
                                if (z) {
                                    workDatabase.n();
                                    try {
                                        qjo qjoVarD = workDatabase.D();
                                        Iterator it2 = arrayList.iterator();
                                        while (it2.hasNext()) {
                                            qjoVarD.l((String) it2.next(), -1L);
                                        }
                                        workDatabase.q();
                                        workDatabase.o();
                                    } finally {
                                        workDatabase.o();
                                    }
                                }
                                WorkDatabase workDatabase2 = qeeVar.e;
                                qjo qjoVarD2 = workDatabase2.D();
                                qjc qjcVarC = workDatabase2.C();
                                workDatabase2.n();
                                try {
                                    List<qjn> listC = qjoVarD2.c();
                                    boolean zIsEmpty = listC.isEmpty();
                                    if (!zIsEmpty) {
                                        for (qjn qjnVar : listC) {
                                            try {
                                                qbo qboVar = qbo.a;
                                                String str5 = qjnVar.c;
                                                qjoVarD2.m(qboVar, str5);
                                                qjoVarD2.j(str5, -512);
                                                qjoVarD2.l(str5, -1L);
                                            } catch (Throwable th) {
                                                th = th;
                                                throw th;
                                            }
                                        }
                                    }
                                    pex pexVar2 = ((qjg) qjcVarC).a;
                                    pexVar2.m();
                                    pkl pklVarD = ((qjg) qjcVarC).b.d();
                                    try {
                                        pexVar2.n();
                                        try {
                                            pklVarD.a();
                                            pexVar2.q();
                                            ((qjg) qjcVarC).b.f(pklVarD);
                                            workDatabase2.q();
                                            boolean z2 = !zIsEmpty || z;
                                            Long lA = qeeVar.h.a.y().a("reschedule_needed");
                                            if (lA == null || lA.longValue() != 1) {
                                                try {
                                                    pendingIntentB = b(context, Build.VERSION.SDK_INT >= 31 ? 570425344 : 536870912);
                                                } catch (IllegalArgumentException e) {
                                                    e = e;
                                                    qas.c();
                                                    Log.w(a, "Ignoring exception", e);
                                                    qas.c().a(a, "Application was force-stopped, rescheduling.");
                                                    qee qeeVar2 = this.d;
                                                    qeeVar2.p();
                                                    qlj qljVar = this.e;
                                                    qbj qbjVar = qeeVar2.d.l;
                                                    qljVar.a.y().b(new qig("last_force_stop_ms", Long.valueOf(System.currentTimeMillis())));
                                                } catch (SecurityException e2) {
                                                    e = e2;
                                                    qas.c();
                                                    Log.w(a, "Ignoring exception", e);
                                                    qas.c().a(a, "Application was force-stopped, rescheduling.");
                                                    qee qeeVar22 = this.d;
                                                    qeeVar22.p();
                                                    qlj qljVar2 = this.e;
                                                    qbj qbjVar2 = qeeVar22.d.l;
                                                    qljVar2.a.y().b(new qig("last_force_stop_ms", Long.valueOf(System.currentTimeMillis())));
                                                }
                                                if (Build.VERSION.SDK_INT >= 30) {
                                                    if (pendingIntentB != null) {
                                                        pendingIntentB.cancel();
                                                    }
                                                    List historicalProcessExitReasons = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                                                    if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                                                        Long lA2 = this.e.a.y().a("last_force_stop_ms");
                                                        long jLongValue = lA2 != null ? lA2.longValue() : 0L;
                                                        for (int i4 = 0; i4 < historicalProcessExitReasons.size(); i4++) {
                                                            ApplicationExitInfo applicationExitInfoM = aee$$ExternalSyntheticApiModelOutline0.m(historicalProcessExitReasons.get(i4));
                                                            if (applicationExitInfoM.getReason() == 10 && applicationExitInfoM.getTimestamp() >= jLongValue) {
                                                                qas.c().a(a, "Application was force-stopped, rescheduling.");
                                                                qee qeeVar222 = this.d;
                                                                qeeVar222.p();
                                                                qlj qljVar22 = this.e;
                                                                qbj qbjVar22 = qeeVar222.d.l;
                                                                qljVar22.a.y().b(new qig("last_force_stop_ms", Long.valueOf(System.currentTimeMillis())));
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    if (z2) {
                                                        qas.c().a(str3, "Found unfinished work, scheduling it.");
                                                        qcz.a(qeeVar.d, qeeVar.e, qeeVar.f);
                                                    }
                                                } else {
                                                    if (pendingIntentB == null) {
                                                        a(context);
                                                        qas.c().a(a, "Application was force-stopped, rescheduling.");
                                                        qee qeeVar2222 = this.d;
                                                        qeeVar2222.p();
                                                        qlj qljVar222 = this.e;
                                                        qbj qbjVar222 = qeeVar2222.d.l;
                                                        qljVar222.a.y().b(new qig("last_force_stop_ms", Long.valueOf(System.currentTimeMillis())));
                                                        break;
                                                    }
                                                    if (z2) {
                                                    }
                                                }
                                            } else {
                                                qas.c().a(str3, "Rescheduling Workers.");
                                                qeeVar.p();
                                                qeeVar.h.a.y().b(new qig("reschedule_needed", 0L));
                                            }
                                        } finally {
                                            ((qjg) qjcVarC).a.o();
                                        }
                                    } catch (Throwable th2) {
                                        ((qjg) qjcVarC).b.f(pklVarD);
                                        throw th2;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } catch (Throwable th4) {
                                cursorA.close();
                                pffVarA.j();
                                throw th4;
                            }
                        } catch (SQLiteAccessPermException e3) {
                            e = e3;
                            i = this.f + 1;
                            this.f = i;
                            if (i >= 3) {
                                String str6 = lal.a(this.c) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                                qas.c();
                                String str7 = a;
                                Log.e(str7, str6, e);
                                IllegalStateException illegalStateException = new IllegalStateException(str6, e);
                                lbz lbzVar = this.d.d.f;
                                if (lbzVar == null) {
                                    throw illegalStateException;
                                }
                                qas.c().b(str7, "Routing exception to the specified exception handler", illegalStateException);
                                lbzVar.accept(illegalStateException);
                            }
                            qas.c().b(a, "Retrying after " + (i * 300), e);
                            try {
                                Thread.sleep(this.f * 300);
                            } catch (InterruptedException unused) {
                            }
                        } catch (SQLiteCantOpenDatabaseException e4) {
                            e = e4;
                            i = this.f + 1;
                            this.f = i;
                            if (i >= 3) {
                            }
                        } catch (SQLiteConstraintException e5) {
                            e = e5;
                            i = this.f + 1;
                            this.f = i;
                            if (i >= 3) {
                            }
                        } catch (SQLiteDatabaseCorruptException e6) {
                            e = e6;
                            i = this.f + 1;
                            this.f = i;
                            if (i >= 3) {
                            }
                        } catch (SQLiteDatabaseLockedException e7) {
                            e = e7;
                            i = this.f + 1;
                            this.f = i;
                            if (i >= 3) {
                            }
                        } catch (SQLiteDiskIOException e8) {
                            e = e8;
                            i = this.f + 1;
                            this.f = i;
                            if (i >= 3) {
                            }
                        } catch (SQLiteFullException e9) {
                            e = e9;
                            i = this.f + 1;
                            this.f = i;
                            if (i >= 3) {
                            }
                        } catch (SQLiteTableLockedException e10) {
                            e = e10;
                            i = this.f + 1;
                            this.f = i;
                            if (i >= 3) {
                            }
                        }
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e11) {
                        e = e11;
                        i = this.f + 1;
                        this.f = i;
                        if (i >= 3) {
                        }
                    }
                } catch (SQLiteException e12) {
                    qas.c();
                    Log.e(a, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e12);
                    lbz lbzVar2 = this.d.d.f;
                    if (lbzVar2 == null) {
                        throw illegalStateException2;
                    }
                    lbzVar2.accept(illegalStateException2);
                }
            }
        } finally {
            this.d.o();
        }
    }
}
