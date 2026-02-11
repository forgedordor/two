package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ddjo implements ddix {
    public final AtomicReference b;
    private final String d;
    private final ddjy e;
    private final ExecutorService f;
    private final etpk g;
    public final Deque a = new ArrayDeque();
    public final AtomicInteger c = new AtomicInteger();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ddjo(ddjy ddjyVar, String str, etpk etpkVar, etph etphVar, ExecutorService executorService) {
        this.f = executorService;
        this.e = ddjyVar;
        this.d = str;
        this.g = etpkVar;
        this.b = new AtomicReference(etphVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ddix
    public final void a(ddkb ddkbVar) {
        ListenableFuture listenableFutureF;
        if (Log.isLoggable("ExampleIterator", 3)) {
            Log.d("ExampleIterator", "next() called");
        }
        Deque deque = this.a;
        synchronized (deque) {
            if (deque.isEmpty()) {
                final ddjy ddjyVar = this.e;
                final String str = this.d;
                final etpk etpkVar = this.g;
                final etph etphVar = (etph) this.b.get();
                int i = etpkVar.h;
                final int iMin = i > 0 ? Math.min(100, i - this.c.get()) : 100;
                listenableFutureF = eooq.f(eork.n(new eooy() { // from class: ddjv
                    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION, THROW, IF] complete} */
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX DEBUG: Finally have unexpected throw blocks count: 3, expect 1 */
                    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
                    @Override // defpackage.eooy
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final ListenableFuture a() {
                        long jLongValue;
                        long millis;
                        long millis2;
                        String str2;
                        int i2;
                        String str3 = str;
                        etpk etpkVar2 = etpkVar;
                        int i3 = iMin;
                        SQLiteDatabase readableDatabase = ddjyVar.a.getReadableDatabase();
                        try {
                            ddjy.b(a.v(str3, "Querying collection "));
                            ArrayList arrayList = new ArrayList();
                            StringBuilder sb = new StringBuilder();
                            sb.append("collection_name = ?");
                            arrayList.add(str3);
                            int i4 = etpkVar2.e;
                            int iA = etpj.a(i4);
                            if (iA == 0) {
                                iA = 1;
                            }
                            String str4 = iA != 2 ? "id" : "selection_key";
                            int iA2 = etpj.a(i4);
                            if (iA2 == 0) {
                                iA2 = 1;
                            }
                            etph etphVar2 = etphVar;
                            if (iA2 == 2) {
                                jLongValue = etphVar2.b == 2 ? ((Long) etphVar2.c).longValue() : 0L;
                            } else if (etphVar2.b == 1) {
                                jLongValue = ((Long) etphVar2.c).longValue();
                            }
                            sb.append(" AND ");
                            sb.append(str4);
                            int iA3 = etpj.a(etpkVar2.e);
                            if (iA3 != 0 && iA3 == 4 && jLongValue > 0) {
                                sb.append(" < ?");
                            } else {
                                sb.append(" > ?");
                            }
                            arrayList.add(Long.toString(jLongValue));
                            if (etpkVar2.b > 0) {
                                sb.append(" AND ((selection_key % ?) BETWEEN CAST(? as INTEGER) AND CAST(? as INTEGER))");
                                arrayList.add(String.valueOf(etpkVar2.b));
                                arrayList.add(String.valueOf(etpkVar2.c));
                                arrayList.add(String.valueOf(etpkVar2.d));
                            }
                            evvp evvpVar = etpkVar2.f;
                            if (evvpVar == null) {
                                evvpVar = evvp.a;
                            }
                            long j = evvpVar.b;
                            evvp evvpVar2 = etpkVar2.g;
                            if (evvpVar2 == null) {
                                evvpVar2 = evvp.a;
                            }
                            int i5 = 1;
                            String str5 = "selection_key";
                            long j2 = evvpVar2.b;
                            if (j == 0) {
                                millis = 0;
                            } else {
                                long millis3 = TimeUnit.SECONDS.toMillis(j);
                                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                                evvp evvpVar3 = etpkVar2.f;
                                if (evvpVar3 == null) {
                                    evvpVar3 = evvp.a;
                                }
                                millis = millis3 + timeUnit.toMillis(evvpVar3.c);
                            }
                            if (j2 == 0) {
                                millis2 = Long.MAX_VALUE;
                            } else {
                                long millis4 = TimeUnit.SECONDS.toMillis(j2);
                                TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                                evvp evvpVar4 = etpkVar2.g;
                                if (evvpVar4 == null) {
                                    evvpVar4 = evvp.a;
                                }
                                millis2 = millis4 + timeUnit2.toMillis(evvpVar4.c);
                            }
                            sb.append(" AND (time BETWEEN CAST(? as INTEGER) AND CAST(? as INTEGER))");
                            arrayList.add(String.valueOf(millis));
                            arrayList.add(String.valueOf(millis2));
                            sb.append(" ORDER BY ");
                            sb.append(str4);
                            sb.append(" ");
                            int iA4 = etpj.a(etpkVar2.e);
                            if (iA4 == 0) {
                                iA4 = 1;
                            }
                            String str6 = "ASC";
                            if (iA4 == 4) {
                                str6 = "DESC";
                            }
                            sb.append(str6);
                            sb.append(" LIMIT ?");
                            arrayList.add(String.valueOf(i3));
                            String str7 = String.format("%s WHERE %s", "SELECT id, time, selection_key, value FROM collections", sb);
                            ddjy.b(a.v(str7, "query: "));
                            ddjy.b("queryParams: " + Arrays.toString(ddjw.a(arrayList)));
                            Cursor cursorRawQuery = readableDatabase.rawQuery(str7, ddjw.a(arrayList));
                            try {
                                ArrayList arrayList2 = new ArrayList();
                                while (cursorRawQuery.moveToNext()) {
                                    etpg etpgVar = (etpg) etph.a.createBuilder();
                                    int iA5 = etpj.a(etpkVar2.e);
                                    if (iA5 != 0 && iA5 == 2) {
                                        str2 = str5;
                                        long j3 = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex(str2));
                                        etpgVar.copyOnWrite();
                                        etph etphVar3 = (etph) etpgVar.instance;
                                        etphVar3.b = 2;
                                        etphVar3.c = Long.valueOf(j3);
                                        i2 = i5;
                                    } else {
                                        str2 = str5;
                                        long j4 = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("id"));
                                        etpgVar.copyOnWrite();
                                        etph etphVar4 = (etph) etpgVar.instance;
                                        i2 = i5;
                                        etphVar4.b = i2;
                                        etphVar4.c = Long.valueOf(j4);
                                    }
                                    arrayList2.add(new ejwj((etph) etpgVar.build(), cursorRawQuery.getBlob(cursorRawQuery.getColumnIndex(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.VALUE))));
                                    str5 = str2;
                                    i5 = i2;
                                }
                                ddjy.b("Returning " + arrayList2.size() + " examples");
                                ListenableFuture listenableFutureI = eork.i(arrayList2);
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                }
                                if (readableDatabase != null) {
                                    readableDatabase.close();
                                }
                                return listenableFutureI;
                            } finally {
                            }
                        } finally {
                        }
                    }
                }, ddjyVar.d), new ejvr() { // from class: ddjm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        List list = (List) obj;
                        if (list == null || list.isEmpty()) {
                            return null;
                        }
                        ddjo ddjoVar = this.a;
                        ddjoVar.b.set((etph) ((ejwj) list.get(list.size() - 1)).a);
                        ddjoVar.c.addAndGet(list.size());
                        Deque deque2 = ddjoVar.a;
                        synchronized (deque2) {
                            deque2.addAll(list);
                        }
                        return null;
                    }
                }, this.f);
            } else {
                listenableFutureF = eork.i(null);
            }
        }
        eork.r(listenableFutureF, new ddjn(this, ddkbVar), this.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ddix
    public final void b() {
        if (Log.isLoggable("ExampleIterator", 3)) {
            Log.d("ExampleIterator", "request() called");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ddix, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (Log.isLoggable("ExampleIterator", 3)) {
            Log.d("ExampleIterator", "close() called");
        }
    }
}
