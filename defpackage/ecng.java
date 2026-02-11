package defpackage;

import android.app.ActivityManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteOutOfMemoryException;
import android.database.sqlite.SQLiteTableLockedException;
import com.android.vcard.VCardConfig;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
@Deprecated
/* loaded from: classes5.dex */
public final class ecng implements ComponentCallbacks2 {
    public static final ekrg a = ekrg.c("com/google/android/libraries/storage/sqlite/AsyncSQLiteOpenHelper");
    public final Context b;
    public final ScheduledExecutorService c;
    public final ecnf d;
    public final ejwi e;
    public final List f;
    public final List g;
    public final ecnm h;
    public final Executor k;
    public ListenableFuture l;
    public boolean o;
    private final eooy q;
    private ScheduledFuture t;
    public final Set i = new HashSet();
    public final Object j = new Object();
    public final ecmy p = new ecmy(this);
    private final eora r = new ecmz(this);
    public int m = 0;
    private boolean s = false;
    public boolean n = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public ecng(Context context, ScheduledExecutorService scheduledExecutorService, ecnf ecnfVar, eooy eooyVar, ecnr ecnrVar) {
        this.q = eooyVar;
        this.c = scheduledExecutorService;
        this.d = ecnfVar;
        this.k = new eoss(scheduledExecutorService);
        this.b = context;
        this.e = ecnrVar.a;
        this.f = ecnrVar.b;
        this.g = ecnrVar.c;
        this.h = ecnrVar.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static SQLiteDatabase a(Context context, File file, ecnm ecnmVar, ejwi ejwiVar, List list, List list2) {
        SQLiteDatabase sQLiteDatabaseG = g(context, ecnmVar, file);
        try {
            if (!h(sQLiteDatabaseG, ecnmVar, ejwiVar, list, list2)) {
                return sQLiteDatabaseG;
            }
            sQLiteDatabaseG.close();
            SQLiteDatabase sQLiteDatabaseG2 = g(context, ecnmVar, file);
            try {
                eieu eieuVarK = eiiy.k("Configuring reopened database.");
                try {
                    ejwl.m(!h(sQLiteDatabaseG2, ecnmVar, ejwiVar, list, list2), "Reopen request for a database that was already reopened after upgrade. Upgrade did not take despite error-free completion of the upgrade transaction.");
                    eieuVarK.close();
                    return sQLiteDatabaseG2;
                } catch (Throwable th) {
                    try {
                        eieuVarK.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (SQLiteException e) {
                e = e;
                sQLiteDatabaseG2.close();
                throw new ecnb("Failed to open database.", e);
            } catch (IllegalStateException e2) {
                e = e2;
                sQLiteDatabaseG2.close();
                throw new ecnb("Failed to open database.", e);
            } catch (Throwable th3) {
                sQLiteDatabaseG2.close();
                throw th3;
            }
        } catch (SQLiteException e3) {
            sQLiteDatabaseG.close();
            throw new ecnb("Failed to open database.", e3);
        } catch (Throwable th4) {
            sQLiteDatabaseG.close();
            throw th4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eopy b(final ListenableFuture listenableFuture, final Closeable... closeableArr) {
        listenableFuture.getClass();
        eopn eopnVar = new eopn() { // from class: ecmw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eopn
            public final Object a(eopt eoptVar) {
                for (int i = 0; i <= 0; i++) {
                    eoptVar.a(closeableArr[i], eoqg.a);
                }
                return null;
            }
        };
        eoqg eoqgVar = eoqg.a;
        return eopy.c(eopnVar, eoqgVar).f(new eopl() { // from class: ecmx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eopl
            public final eopy a(eopt eoptVar, Object obj) {
                return new eopy(listenableFuture);
            }
        }, eoqgVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean f(Context context, ecnm ecnmVar) {
        int i = ecnmVar.b;
        return !((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static SQLiteDatabase g(Context context, ecnm ecnmVar, File file) {
        boolean zF = f(context, ecnmVar);
        int i = zF ? 805306368 : VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES;
        file.getParentFile().mkdirs();
        try {
            SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(file.getPath(), null, i, null);
            if (zF) {
                sQLiteDatabaseOpenDatabase.enableWriteAheadLogging();
            }
            return sQLiteDatabaseOpenDatabase;
        } catch (Throwable th) {
            throw new ecnb("Failed to open database.", th);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean h(SQLiteDatabase sQLiteDatabase, ecnm ecnmVar, ejwi ejwiVar, List list, List list2) throws SQLException {
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
        Iterator it = ecnmVar.a.iterator();
        while (it.hasNext()) {
            sQLiteDatabase.execSQL("PRAGMA ".concat(String.valueOf((String) it.next())));
        }
        return i(sQLiteDatabase, list, list2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v7, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    private static boolean i(SQLiteDatabase sQLiteDatabase, List list, List list2) {
        int version = sQLiteDatabase.getVersion();
        ((ekrd) ((ekrd) a.e()).h("com/google/android/libraries/storage/sqlite/AsyncSQLiteOpenHelper", "upgradeDatabase", 747, "AsyncSQLiteOpenHelper.java")).r("Database version is %d", version);
        int i = ((ekoe) list).c;
        ejwl.q(version <= i, "Can't downgrade from version %s to version %s", version, i);
        ecoa ecoaVar = new ecoa(sQLiteDatabase);
        sQLiteDatabase.beginTransaction();
        try {
            if (version != i) {
                try {
                    try {
                        eieu eieuVarK = eiiy.k("Applying upgrade steps");
                        try {
                            Iterator<E> it = ((ekgb) list).subList(version, i).iterator();
                            while (it.hasNext()) {
                                ((ecnq) it.next()).a(ecoaVar);
                            }
                            eieuVarK.close();
                            sQLiteDatabase.setVersion(i);
                        } catch (Throwable th) {
                            try {
                                eieuVarK.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (SQLiteFullException e) {
                        e = e;
                        throw new ecne("An Exception was thrown during upgrade. This is probably recoverable by the user clearing disk space or when another process releases a database lock.", e);
                    } catch (SQLiteOutOfMemoryException e2) {
                        e = e2;
                        throw new ecne("An Exception was thrown during upgrade. This is probably recoverable by the user clearing disk space or when another process releases a database lock.", e);
                    } catch (Throwable th3) {
                        throw new ecnd(th3);
                    }
                } catch (SQLiteDatabaseLockedException e3) {
                    e = e3;
                    throw new ecne("An Exception was thrown during upgrade. This is probably recoverable by the user clearing disk space or when another process releases a database lock.", e);
                } catch (SQLiteDiskIOException e4) {
                    e = e4;
                    throw new ecne("An Exception was thrown during upgrade. This is probably recoverable by the user clearing disk space or when another process releases a database lock.", e);
                } catch (SQLiteTableLockedException e5) {
                    e = e5;
                    throw new ecne("An Exception was thrown during upgrade. This is probably recoverable by the user clearing disk space or when another process releases a database lock.", e);
                } catch (InterruptedException e6) {
                    throw new ecne("Thread interrupted during database upgrade. Upgrade transaction will be unsuccessful.", e6);
                }
            }
            ekqh it2 = ((ekgb) list2).iterator();
            while (it2.hasNext()) {
                ecnp ecnpVar = (ecnp) it2.next();
                if (Thread.interrupted()) {
                    throw new InterruptedException();
                }
                ecoaVar.b.execSQL(ecnpVar.a);
            }
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
            return version != sQLiteDatabase.getVersion();
        } catch (Throwable th4) {
            sQLiteDatabase.endTransaction();
            throw th4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c A[Catch: all -> 0x007f, TryCatch #2 {, blocks: (B:5:0x0007, B:10:0x0017, B:11:0x0022, B:15:0x0044, B:14:0x0040, B:16:0x0046, B:18:0x004c, B:19:0x004f), top: B:39:0x0007, outer: #1, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eopy c() {
        ListenableFuture listenableFuture;
        ScheduledFuture scheduledFuture;
        ListenableFuture listenableFutureH;
        eiiy.e();
        eieu eieuVarK = null;
        try {
            synchronized (this.j) {
                int i = this.m + 1;
                this.m = i;
                if (this.l != null) {
                    listenableFuture = this.l;
                    scheduledFuture = this.t;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(true);
                    }
                } else {
                    ejwl.m(i == 1, "DB was null with nonzero refcount");
                    eieuVarK = eiiy.k("Opening database");
                    try {
                        eooy eooyVar = this.q;
                        Executor executor = this.k;
                        ListenableFuture listenableFutureN = eork.n(eooyVar, executor);
                        eork.r(listenableFutureN, this.r, this.c);
                        listenableFutureH = eooq.f(listenableFutureN, eiid.a(new ejvr() { // from class: ecms
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj) {
                                SQLiteDatabase sQLiteDatabaseA;
                                ecng ecngVar = this.a;
                                Context context = ecngVar.b;
                                File databasePath = context.getDatabasePath((String) obj);
                                if (!ecngVar.n) {
                                    ecnf ecnfVar = ecngVar.d;
                                    String path = databasePath.getPath();
                                    if (!ecnfVar.a.add(path)) {
                                        throw new IllegalStateException(a.a(path, "DB ", " opened from different AsyncSQLiteOpenHelper. Are you missing a scope on your binding?"));
                                    }
                                    ecngVar.n = true;
                                    boolean zF = ecng.f(context, ecngVar.h);
                                    ecngVar.o = zF;
                                    if (zF) {
                                        try {
                                            File cacheDir = context.getCacheDir();
                                            if (cacheDir != null) {
                                                ecngVar.o = databasePath.getCanonicalPath().startsWith(cacheDir.getCanonicalPath());
                                            }
                                        } catch (IOException unused) {
                                        }
                                    }
                                }
                                Set set = ecngVar.i;
                                if (!set.isEmpty()) {
                                    Iterator it = set.iterator();
                                    while (it.hasNext()) {
                                        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) ((WeakReference) it.next()).get();
                                        if (sQLiteDatabase == null) {
                                            it.remove();
                                        } else if (sQLiteDatabase.isOpen()) {
                                            throw new IllegalStateException("Open database reference to " + sQLiteDatabase.getPath() + " already exists. Follow instructions in source to file a bug against TikTok.");
                                        }
                                    }
                                }
                                try {
                                    try {
                                        sQLiteDatabaseA = ecng.a(ecngVar.b, databasePath, ecngVar.h, ecngVar.e, ecngVar.f, ecngVar.g);
                                    } catch (ecnb | ecnd | ecne unused2) {
                                        sQLiteDatabaseA = ecng.a(ecngVar.b, databasePath, ecngVar.h, ecngVar.e, ecngVar.f, ecngVar.g);
                                    }
                                    ecngVar.i.add(new WeakReference(sQLiteDatabaseA));
                                    ecngVar.b.registerComponentCallbacks(ecngVar);
                                    return sQLiteDatabaseA;
                                } catch (ecnd e) {
                                    ((ekrd) ((ekrd) ((ekrd) ecng.a.i()).g(e)).h("com/google/android/libraries/storage/sqlite/AsyncSQLiteOpenHelper", "innerOpenDatabase", (char) 447, "AsyncSQLiteOpenHelper.java")).q("Fatal Exception when trying to upgrade database. Proceeding to delete.");
                                    try {
                                        File file = new File(String.valueOf(databasePath.getPath()).concat("-wal"));
                                        File file2 = new File(String.valueOf(databasePath.getPath()).concat("-journal"));
                                        File file3 = new File(String.valueOf(databasePath.getPath()).concat("-shm"));
                                        try {
                                            if ((!file.exists() || file.delete()) && ((!file2.exists() || file2.delete()) && ((!file3.exists() || file3.delete()) && databasePath.delete()))) {
                                                throw new ecnb("Failed to open the database with an unrecoverable Exception. Deleted its files so the next open attempt will create a new instance.", e);
                                            }
                                            throw new ecnc(String.format("Unable to clean up database %s", databasePath.getAbsolutePath()));
                                        } catch (Throwable th) {
                                            throw new ecnc(String.format("Unable to clean up database %s", databasePath.getAbsolutePath()), th);
                                        }
                                    } catch (Throwable th2) {
                                        throw new ecnb("Recovery by deletion failed.", th2);
                                    }
                                } catch (ecne e2) {
                                    throw new ecnb("Probably-recoverable database upgrade failure.", e2);
                                }
                            }
                        }), executor);
                    } catch (Exception e) {
                        listenableFutureH = eork.h(e);
                    }
                    this.l = listenableFutureH;
                    listenableFuture = this.l;
                    scheduledFuture = this.t;
                    if (scheduledFuture != null) {
                    }
                }
            }
            ListenableFuture listenableFutureJ = eork.j(listenableFuture);
            if (eieuVarK != null) {
                eieuVarK.b(listenableFutureJ);
            }
            return b(listenableFutureJ, new Closeable() { // from class: ecmu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    ecng ecngVar = this.a;
                    synchronized (ecngVar.j) {
                        int i2 = ecngVar.m;
                        ejwl.n(i2 > 0, "Refcount went negative!", i2);
                        ecngVar.m--;
                        ecngVar.d();
                    }
                }
            }).f(eiid.e(new eopl() { // from class: ecmv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eopl
                public final eopy a(eopt eoptVar, Object obj) {
                    SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                    boolean zIsWriteAheadLoggingEnabled = sQLiteDatabase.isWriteAheadLoggingEnabled();
                    ecng ecngVar = this.a;
                    Executor executor2 = ecngVar.k;
                    final ecmp ecmpVar = zIsWriteAheadLoggingEnabled ? new ecmp(sQLiteDatabase, ecngVar.c, executor2, ecngVar.p) : new ecmp(sQLiteDatabase, executor2, executor2, ecngVar.p);
                    return ecng.b(eork.i(ecmpVar), new Closeable() { // from class: ecmq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.io.Closeable, java.lang.AutoCloseable
                        public final void close() {
                            ecmpVar.c = true;
                        }
                    });
                }
            }), eoqg.a);
        } finally {
            if (eieuVarK != null) {
                eieuVarK.close();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        if (this.m != 0 || this.l == null) {
            return;
        }
        if (this.s) {
            e();
            return;
        }
        this.t = this.c.schedule(new Runnable() { // from class: ecmr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                ecng ecngVar = this.a;
                synchronized (ecngVar.j) {
                    if (ecngVar.m == 0) {
                        ecngVar.e();
                    }
                }
            }
        }, 60L, TimeUnit.SECONDS);
        if (this.o) {
            return;
        }
        eork.r(this.l, new ecna(this), this.k);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        this.k.execute(new Runnable() { // from class: ecmt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                ecng ecngVar = this.a;
                synchronized (ecngVar.j) {
                    ListenableFuture listenableFuture = ecngVar.l;
                    if (ecngVar.m == 0 && listenableFuture != null) {
                        ecngVar.l = null;
                        if (!listenableFuture.cancel(true)) {
                            try {
                                ((SQLiteDatabase) eork.q(listenableFuture)).close();
                            } catch (ExecutionException unused) {
                            }
                        }
                        ecngVar.b.unregisterComponentCallbacks(ecngVar);
                        Iterator it = ecngVar.i.iterator();
                        while (it.hasNext()) {
                            if (((WeakReference) it.next()).get() == null) {
                                it.remove();
                            }
                        }
                    }
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        onTrimMemory(80);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        synchronized (this.j) {
            this.s = i >= 40;
            d();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }
}
