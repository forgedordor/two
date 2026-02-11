package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteStatement;
import android.provider.ContactsContract;
import android.telephony.PhoneNumberUtils;
import j$.util.Objects;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfdi {
    public final ContentResolver a;
    public final dfcs b;
    public final dhgz c;
    public final crmx f;
    private final Context i;
    private ExecutorService j;
    private final ThreadFactory g = new dfdf();
    private final ContentObserver h = new dfdg(this);
    public final CopyOnWriteArraySet d = new CopyOnWriteArraySet();
    public final AtomicBoolean e = new AtomicBoolean(false);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfdi(Context context, dfcs dfcsVar, dhgz dhgzVar, crmx crmxVar) {
        this.i = context;
        this.b = dfcsVar;
        this.c = dhgzVar;
        this.a = context.getContentResolver();
        this.f = crmxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean e(int i, SQLiteDatabase sQLiteDatabase) {
        return sQLiteDatabase.delete("Subscribers", "phoneId=?", new String[]{String.valueOf(i)}) > 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void a() {
        Context context = this.i;
        if ("com.google.android.ims".equals(context.getPackageName())) {
            if (!dhkg.a(context, "android.permission.READ_CONTACTS")) {
                dhja.c("Permission to read contacts is not granted to cs apk", new Object[0]);
                return;
            }
            dhja.c("Permission to read contacts is granted to cs apk", new Object[0]);
        }
        if (this.j != null) {
            dhja.c("IMS DB syncer has already started.", new Object[0]);
            return;
        }
        dhja.c("Starting NAB to IMS DB syncer", new Object[0]);
        this.j = Executors.newSingleThreadExecutor(this.g);
        this.a.registerContentObserver(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, true, this.h);
        c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void b() {
        dhja.c("Stopping NAB to IMS DB syncer", new Object[0]);
        this.a.unregisterContentObserver(this.h);
        ExecutorService executorService = this.j;
        if (executorService != null) {
            executorService.shutdownNow();
            this.j = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void c() {
        if (!this.e.compareAndSet(false, true)) {
            dhja.c("DB sync is already running", new Object[0]);
        } else if (Objects.isNull(this.j)) {
            dhja.g("Executor not initialized", new Object[0]);
        } else {
            this.j.submit(new Runnable() { // from class: dfde
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Removed duplicated region for block: B:76:0x01da  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() throws Throwable {
                    SQLiteDatabase sQLiteDatabase;
                    Cursor cursorQuery;
                    boolean z;
                    boolean zD;
                    int i;
                    int i2;
                    final SQLiteDatabase writableDatabase;
                    dhja.c("Starting modification countdown of %dms", 1000);
                    dfdi dfdiVar = this.a;
                    synchronized (dfdiVar) {
                        try {
                            Thread.sleep(1000L);
                        } catch (InterruptedException unused) {
                            dhja.o("ImsDiscoveryRunnable interrupted", new Object[0]);
                        }
                    }
                    dhja.c("Updating IMS DB", new Object[0]);
                    dfdiVar.e.set(false);
                    Cursor cursor = null;
                    SQLiteDatabase writableDatabase2 = null;
                    try {
                        Cursor cursorQuery2 = dfdiVar.a.query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, dfdh.a, null, null, "_id ASC");
                        if (cursorQuery2 != null) {
                            try {
                                if (cursorQuery2.getCount() == 0) {
                                    dhja.c("Native address book contains no phone numbers, deleting ims contacts db entries with associated native entries", new Object[0]);
                                    dfcs dfcsVar = dfdiVar.b;
                                    try {
                                        writableDatabase = ((dfdd) dfcsVar).getWritableDatabase();
                                        dfdk dfdkVar = ((dfdd) dfcsVar).b;
                                    } catch (SQLiteException unused2) {
                                    }
                                    boolean z2 = ((Integer) dfdk.a(writableDatabase, new ejxr() { // from class: dfcx
                                        public final /* synthetic */ String b = "Subscribers";
                                        public final /* synthetic */ String c = "phoneId > 0 AND contactId > 0 AND deleted = 0";

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejxr
                                        public final Object get() {
                                            ContentValues contentValues = dfdd.a;
                                            return Integer.valueOf(writableDatabase.delete(this.b, this.c, null));
                                        }
                                    }).orElse(0)).intValue() > 0;
                                    dhid.a(cursorQuery2);
                                    z = z2;
                                } else {
                                    dfcs dfcsVar2 = dfdiVar.b;
                                    cursorQuery = ((dfdd) dfcsVar2).getReadableDatabase().query("Subscribers", (String[]) dfcz.a.toArray(new String[0]), "phoneId > 0 AND contactId > 0 AND deleted = 0", null, null, null, "phoneId");
                                    try {
                                        dhja.o("Updating the IMS contacts database", new Object[0]);
                                        writableDatabase2 = dfcsVar2.getWritableDatabase();
                                        writableDatabase2.beginTransaction();
                                        boolean z3 = false;
                                        while (true) {
                                            if (!cursorQuery2.moveToNext()) {
                                                break;
                                            }
                                            int i3 = cursorQuery2.getInt(0);
                                            boolean zE = false;
                                            while (cursorQuery.moveToNext() && (i2 = cursorQuery.getInt(0)) < i3) {
                                                zE |= dfdi.e(i2, writableDatabase2);
                                            }
                                            z3 |= zE;
                                            if (cursorQuery.isAfterLast()) {
                                                boolean zD2 = false;
                                                do {
                                                    zD2 |= dfdiVar.d(cursorQuery2, writableDatabase2);
                                                } while (cursorQuery2.moveToNext());
                                                z3 |= zD2;
                                            } else {
                                                if (i3 == cursorQuery.getInt(0)) {
                                                    if (cursorQuery2.getLong(1) != cursorQuery.getLong(2)) {
                                                        long j = cursorQuery2.getLong(1);
                                                        int i4 = cursorQuery2.getInt(0);
                                                        ContentValues contentValues = new ContentValues(1);
                                                        contentValues.put("contactId", Long.valueOf(j));
                                                        writableDatabase2.update("Subscribers", contentValues, "phoneId= ?", new String[]{String.valueOf(i4)});
                                                    }
                                                    if (cursorQuery2.getInt(3) > cursorQuery.getInt(1)) {
                                                        long j2 = cursorQuery2.getLong(0);
                                                        String string = cursorQuery2.getString(2);
                                                        int i5 = cursorQuery2.getInt(3);
                                                        ContentValues contentValues2 = new ContentValues(5);
                                                        if (Objects.isNull(string)) {
                                                            contentValues2.putNull("nativeNumber");
                                                        } else {
                                                            String strX = dfog.w() ? string : dfdiVar.f.x(string);
                                                            contentValues2.put("nativeNumber", string);
                                                            string = strX;
                                                        }
                                                        if (Objects.isNull(string) || !PhoneNumberUtils.isGlobalPhoneNumber(string)) {
                                                            contentValues2.putNull("number");
                                                            i = 0;
                                                        } else {
                                                            contentValues2.put("number", string);
                                                            i = dfcsVar2.f(string).b;
                                                        }
                                                        contentValues2.put("dataVersion", Integer.valueOf(i5));
                                                        contentValues2.put("state", Integer.valueOf(i));
                                                        contentValues2.put("date", (Long) 0L);
                                                        zD = writableDatabase2.update("Subscribers", contentValues2, "phoneId= ?", new String[]{String.valueOf(j2)}) > 0;
                                                    }
                                                } else {
                                                    zD = dfdiVar.d(cursorQuery2, writableDatabase2);
                                                }
                                                z3 |= zD;
                                            }
                                        }
                                        dhid.a(cursorQuery2);
                                        boolean zE2 = false;
                                        while (cursorQuery.moveToNext()) {
                                            zE2 |= dfdi.e(cursorQuery.getInt(0), writableDatabase2);
                                        }
                                        z = zE2 | z3;
                                        dhid.a(cursorQuery);
                                        writableDatabase2.setTransactionSuccessful();
                                        dhja.c("IMS DB update complete", new Object[0]);
                                        dhid.a(cursorQuery2);
                                        dhid.a(cursorQuery);
                                        if (writableDatabase2 != null) {
                                            writableDatabase2.endTransaction();
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        sQLiteDatabase = writableDatabase2;
                                        cursor = cursorQuery2;
                                        dhid.a(cursor);
                                        dhid.a(cursorQuery);
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.endTransaction();
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                sQLiteDatabase = null;
                                cursorQuery = null;
                            }
                        } else {
                            dhja.c("Native address book contains no phone numbers, deleting ims contacts db entries with associated native entries", new Object[0]);
                            dfcs dfcsVar3 = dfdiVar.b;
                            writableDatabase = ((dfdd) dfcsVar3).getWritableDatabase();
                            dfdk dfdkVar2 = ((dfdd) dfcsVar3).b;
                            if (((Integer) dfdk.a(writableDatabase, new ejxr() { // from class: dfcx
                                public final /* synthetic */ String b = "Subscribers";
                                public final /* synthetic */ String c = "phoneId > 0 AND contactId > 0 AND deleted = 0";

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejxr
                                public final Object get() {
                                    ContentValues contentValues3 = dfdd.a;
                                    return Integer.valueOf(writableDatabase.delete(this.b, this.c, null));
                                }
                            }).orElse(0)).intValue() > 0) {
                            }
                            dhid.a(cursorQuery2);
                            z = z2;
                        }
                        if (z) {
                            Iterator it = dfdiVar.d.iterator();
                            while (it.hasNext()) {
                                dfcf dfcfVar = ((dfby) it.next()).a;
                                if (dfcfVar.i) {
                                    dhja.c("Discovery stopped, ignoring IMS contacts DB change", new Object[0]);
                                } else {
                                    dhja.c("Ims contacts database has changed. Triggering discovery.", new Object[0]);
                                    dfcfVar.b();
                                    dfcfVar.c();
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteDatabase = null;
                        cursorQuery = null;
                    }
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(Cursor cursor, SQLiteDatabase sQLiteDatabase) throws SQLException {
        long jInsertOrThrow;
        long j = cursor.getLong(1);
        long j2 = cursor.getLong(0);
        String string = cursor.getString(2);
        int i = cursor.getInt(3);
        ContentValues contentValues = new ContentValues(8);
        contentValues.put("phoneId", Long.valueOf(j2));
        if (string != null) {
            String strX = dfog.w() ? string : this.f.x(string);
            contentValues.put("nativeNumber", string);
            string = strX;
        } else {
            contentValues.putNull("nativeNumber");
        }
        boolean zIsGlobalPhoneNumber = string != null ? PhoneNumberUtils.isGlobalPhoneNumber(string) : false;
        if (zIsGlobalPhoneNumber) {
            contentValues.put("number", string);
        } else {
            contentValues.putNull("number");
        }
        contentValues.put("dataVersion", Integer.valueOf(i));
        contentValues.put("contactId", Long.valueOf(j));
        if (!zIsGlobalPhoneNumber || Objects.isNull(string)) {
            contentValues.put("state", (Integer) 0);
            contentValues.put("date", (Long) 0L);
            try {
                jInsertOrThrow = sQLiteDatabase.insertOrThrow("Subscribers", null, contentValues);
            } catch (Exception e) {
                dhja.i(e, "Insert operation failed", new Object[0]);
                jInsertOrThrow = -1;
            }
        } else {
            SQLiteStatement sQLiteStatementCompileStatement = ((dfdd) this.b).getReadableDatabase().compileStatement("SELECT COUNT(*) FROM Subscribers WHERE number=? AND phoneId = 0 AND contactId = 0");
            sQLiteStatementCompileStatement.bindString(1, string);
            long jSimpleQueryForLong = sQLiteStatementCompileStatement.simpleQueryForLong();
            sQLiteStatementCompileStatement.close();
            if (jSimpleQueryForLong > 0) {
                jInsertOrThrow = sQLiteDatabase.update("Subscribers", contentValues, "number=?", new String[]{string});
            }
        }
        return jInsertOrThrow > 0;
    }
}
