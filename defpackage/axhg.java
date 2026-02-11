package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.DatabaseErrorHandler;
import android.database.DefaultDatabaseErrorHandler;
import android.database.SQLException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteQuery;
import android.os.Build;
import android.os.StatFs;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.common.util.concurrent.SettableFuture;
import j$.lang.Iterable$EL;
import j$.util.Collection;
import j$.util.Comparator;
import j$.util.DesugarArrays;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import j$.util.stream.Stream;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class axhg extends SQLiteOpenHelper {
    private final aptk A;
    private final SettableFuture B;
    private final bbmi C;
    public final axie e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final AtomicReference i;
    public final Object j;
    public final ejxr k;
    public final dqrs l;
    public final DatabaseErrorHandler m;
    DatabaseErrorHandler n;
    public final dqro o;
    private final Context r;
    private final Optional s;
    private final fcsu t;
    private final fcsu u;
    private final cogw v;
    private final fcsu w;
    private final String x;
    private final fcsu y;
    private final Map z;
    private static final cqce p = cqce.g("Bugle", "DatabaseHelperBasic");
    private static final ekrg q = ekrg.c("com/google/android/apps/messaging/shared/datamodel/DatabaseHelperBasic");
    public static final AtomicBoolean a = new AtomicBoolean(false);
    public static final ejxr b = ejxx.a(new ejxr() { // from class: axhd
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.ejxr
        public final Object get() {
            AtomicBoolean atomicBoolean = axhg.a;
            return cdag.e(cdag.b, "database_open_retry_iterations", 20);
        }
    });
    static final cczv c = cdag.f(cdag.b, "cursor_window_size", 4194304);
    static final cczv d = cdag.g(cdag.b, "larger_cursor_window_logging_tags", "partOffsetQuery|+loadMessages");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Illegal instructions before constructor call */
    public axhg(Context context, fcsu fcsuVar, Optional optional, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, cogw cogwVar, bbmi bbmiVar, fcsu fcsuVar7, fcsu fcsuVar8, Map map, dqro dqroVar, aptk aptkVar, dqrs dqrsVar) {
        dqom dqomVar = (dqom) dqrsVar;
        super(context, dqomVar.a, null, axie.b(dqrsVar), null);
        this.i = new AtomicReference();
        this.j = new Object();
        this.m = new DefaultDatabaseErrorHandler();
        this.B = SettableFuture.create();
        this.r = context;
        this.y = fcsuVar8;
        this.z = map;
        this.o = dqroVar;
        this.A = aptkVar;
        this.l = dqrsVar;
        this.e = ((axif) fcsuVar.b()).a(dqrsVar);
        this.s = optional;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.h = fcsuVar4;
        this.t = fcsuVar5;
        this.u = fcsuVar6;
        this.v = cogwVar;
        this.C = bbmiVar;
        this.w = fcsuVar7;
        this.k = ejxx.a(new ejxr() { // from class: axgr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                Stream map2 = DesugarArrays.stream(((String) axhg.d.e()).split("\\|")).map(new Function() { // from class: axgs
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        String str = (String) obj;
                        AtomicBoolean atomicBoolean = axhg.a;
                        return str.startsWith("+") ? str.substring(1) : str;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).filter(new Predicate() { // from class: axgt
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Predicate and(Predicate predicate) {
                        return Predicate$CC.$default$and(this, predicate);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Predicate
                    /* renamed from: negate */
                    public final /* synthetic */ Predicate mo538negate() {
                        return Predicate$CC.$default$negate(this);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Predicate or(Predicate predicate) {
                        return Predicate$CC.$default$or(this, predicate);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        AtomicBoolean atomicBoolean = axhg.a;
                        return !((String) obj).isEmpty();
                    }
                }).map(new Function() { // from class: axgu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        AtomicBoolean atomicBoolean = axhg.a;
                        return "/* " + ((String) obj) + " */";
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                int i = ekgb.d;
                return (ekgb) map2.collect(ekcv.a);
            }
        });
        this.x = dqomVar.b.equals("$primary") ? "bugle_db" : dqomVar.a;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 5, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0317  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final SQLiteDatabase e() throws Throwable {
        SQLiteDatabase sQLiteDatabaseB;
        String str = this.x;
        if (str == null) {
            sQLiteDatabaseB = SQLiteDatabase.create(null);
        } else {
            File databasePath = this.r.getDatabasePath(str);
            eieu eieuVarK = eiiy.k("DatabaseHelperBasic#getOrCreateDatabase directory operations");
            try {
                if (a.getAndSet(false)) {
                    databasePath.delete();
                }
                String parent = databasePath.getParent();
                parent.getClass();
                File file = new File(parent);
                file.mkdirs();
                if (!file.exists()) {
                    p.n("Unable to create directory for database storage");
                }
                eieuVarK.close();
                try {
                    sQLiteDatabaseB = b(databasePath.toString());
                } catch (SQLiteCantOpenDatabaseException | SQLiteDiskIOException | SQLiteFullException e) {
                    File file2 = new File(databasePath.toString().concat("-shm"));
                    boolean zExists = file2.exists();
                    boolean zDelete = file2.delete();
                    cqbd cqbdVarE = p.e();
                    cqbdVarE.I("handled first exception opening database");
                    cqbdVarE.I(e.toString());
                    cqbdVarE.I("-shm file existed:");
                    cqbdVarE.J(zExists);
                    cqbdVarE.I("-shm file deleted:");
                    cqbdVarE.J(zDelete);
                    cqbdVarE.r();
                    sQLiteDatabaseB = b(databasePath.toString());
                    ((ains) this.f.b()).c("Bugle.Datamodel.UnableToOpenDatabaseDeleteShmThenOpenSucceeded.Counts");
                }
            } finally {
            }
        }
        SQLiteDatabase sQLiteDatabase = sQLiteDatabaseB;
        onConfigure(sQLiteDatabase);
        dqrs dqrsVar = this.l;
        int version = sQLiteDatabase.getVersion();
        dqom dqomVar = (dqom) dqrsVar;
        final int iA = axie.a(dqomVar.c);
        long jC = this.v.c();
        elxl elxlVar = (elxl) elxn.a.createBuilder();
        String str2 = dqomVar.b;
        elxlVar.copyOnWrite();
        elxn elxnVar = (elxn) elxlVar.instance;
        elxnVar.b |= 32;
        elxnVar.i = str2;
        elxlVar.copyOnWrite();
        elxn elxnVar2 = (elxn) elxlVar.instance;
        elxnVar2.b |= 2;
        elxnVar2.d = version;
        elxlVar.copyOnWrite();
        elxn elxnVar3 = (elxn) elxlVar.instance;
        int i = 4;
        elxnVar3.b |= 4;
        elxnVar3.e = iA;
        if (version == 0) {
            i = 2;
        } else if (version <= iA) {
            i = version < iA ? 3 : 1;
        }
        elxlVar.copyOnWrite();
        elxn elxnVar4 = (elxn) elxlVar.instance;
        int i2 = i - 1;
        elxnVar4.c = i2;
        elxnVar4.b |= 1;
        try {
            if (i2 == 1) {
                eieu eieuVarK2 = eiiy.k("DatabaseHelperBasic#createSchema");
                try {
                    AtomicReference atomicReference = this.i;
                    ((bwzy) atomicReference.get()).j.a(sQLiteDatabase);
                    final bwzy bwzyVar = (bwzy) atomicReference.get();
                    bwzyVar.o(new ejxr() { // from class: axgz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejxr
                        public final Object get() {
                            axhg axhgVar = this.a;
                            final bwzy bwzyVar2 = (bwzy) axhgVar.i.get();
                            final axie axieVar = axhgVar.e;
                            Iterable$EL.forEach((ArrayList) Collection.EL.stream(axieVar.n.entrySet()).filter(new Predicate() { // from class: axho
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Predicate and(Predicate predicate) {
                                    return Predicate$CC.$default$and(this, predicate);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Predicate
                                /* renamed from: negate */
                                public final /* synthetic */ Predicate mo538negate() {
                                    return Predicate$CC.$default$negate(this);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Predicate or(Predicate predicate) {
                                    return Predicate$CC.$default$or(this, predicate);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Predicate
                                public final boolean test(Object obj) {
                                    String str3 = axie.a;
                                    return ((String) ((Map.Entry) obj).getKey()).startsWith(((dqom) ((bwzy) bwzyVar2).e).b.concat("+"));
                                }
                            }).map(new Function() { // from class: axhp
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    String str3 = axie.a;
                                    return (dqsj) ((Map.Entry) obj).getValue();
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            }).sorted(new Comparator() { // from class: axhq
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    String str3 = axie.a;
                                    return ((dqsj) obj).a().compareTo(((dqsj) obj2).a());
                                }
                            }).collect(Collectors.toCollection(new axhy())), new Consumer() { // from class: axhr
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Consumer
                                /* renamed from: accept */
                                public final void z(Object obj) {
                                    String str3 = axie.a;
                                    ((dqsj) obj).b(bwzyVar2);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                    return Consumer$CC.$default$andThen(this, consumer);
                                }
                            });
                            String str3 = ((dqom) bwzyVar2.e).b;
                            if (str3.equals("$primary")) {
                                ArrayList arrayList = new ArrayList();
                                if (str3.equals("$primary")) {
                                    String[] strArr = bprf.a;
                                    Collections.addAll(arrayList, "CREATE INDEX index_generic_worker_queue_inflight_retries ON generic_worker_queue(in_flight,retry_count)", "CREATE INDEX index_generic_worker_queue_worker_table_itemId ON generic_worker_queue(worker_type,item_table_type,item_id)");
                                }
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    bwzyVar2.v((String) it.next());
                                }
                                axie.f(bwzyVar2);
                                Collection.EL.stream(axieVar.s.entrySet()).filter(new Predicate() { // from class: axht
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Predicate and(Predicate predicate) {
                                        return Predicate$CC.$default$and(this, predicate);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Predicate
                                    /* renamed from: negate */
                                    public final /* synthetic */ Predicate mo538negate() {
                                        return Predicate$CC.$default$negate(this);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Predicate or(Predicate predicate) {
                                        return Predicate$CC.$default$or(this, predicate);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Predicate
                                    public final boolean test(Object obj) {
                                        return ((dqso) ((Map.Entry) obj).getKey()).b().equals(axieVar.t.f());
                                    }
                                }).sorted(Comparator.CC.comparingInt(new ToIntFunction() { // from class: axhu
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.ToIntFunction
                                    public final int applyAsInt(Object obj) {
                                        String str4 = axie.a;
                                        return ((dqso) ((Map.Entry) obj).getKey()).a();
                                    }
                                })).forEach(new Consumer() { // from class: axhv
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Consumer
                                    /* renamed from: accept */
                                    public final void z(Object obj) {
                                        String str4 = axie.a;
                                        throw null;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                        return Consumer$CC.$default$andThen(this, consumer);
                                    }
                                });
                                String[] strArr2 = axie.e;
                                int length = strArr2.length;
                                for (int i3 = 0; i3 < 13; i3++) {
                                    bwzyVar2.v(strArr2[i3]);
                                }
                                axie.g(bwzyVar2);
                                axjq axjqVar = axieVar.r;
                                String[] strArr3 = ParticipantsTable.a;
                                brvq brvqVar = new brvq();
                                brvqVar.T(-1);
                                axjqVar.d(brvqVar, Optional.empty());
                                ParticipantsTable.BindData bindDataB = brvqVar.b(new Supplier() { // from class: brvn
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Supplier
                                    public final Object get() {
                                        return new brvl();
                                    }
                                });
                                bindDataB.I();
                                ejyb.e(bindDataB);
                                ejyb.e(bindDataB.R());
                                ejyb.c(!bindDataB.R().equals("-1"), bindDataB.R(), new Object[0]);
                                String strR = bindDataB.R();
                                String[] strArr4 = btyx.a;
                                btxi btxiVar = new btxi();
                                btxiVar.h(-1);
                                btxiVar.d(String.valueOf(strR));
                                String strN = btxiVar.c().n();
                                cqbd cqbdVarC = axie.k.c();
                                cqbdVarC.I("insertSelfParticipant.");
                                cqbdVarC.A("participantId", strR);
                                cqbdVarC.A("selfParticipantId", strN);
                                cqbdVarC.y("subId", -1);
                                cqbdVarC.r();
                                ((cqpz) axieVar.l.b()).h();
                                ((ains) axieVar.m.b()).c("Bugle.DataModel.DatabaseHelperUtils.RefreshGmsCore");
                            }
                            Iterator it2 = ((Set) axieVar.o.b()).iterator();
                            while (it2.hasNext()) {
                                ((bbhl) it2.next()).a(bwzyVar2);
                            }
                            bwzyVar.D(iA);
                            return 1;
                        }
                    });
                    eieuVarK2.close();
                } finally {
                }
            } else if (i2 == 2) {
                onUpgrade(sQLiteDatabase, version, iA);
            } else if (i2 == 3) {
                onDowngrade(sQLiteDatabase, version, iA);
            }
            cqce cqceVar = p;
            cqceVar.p(a.v(dqru.l(sQLiteDatabase), "sqlite version is "));
            onOpen(sQLiteDatabase);
            if (((dqom) this.l).b.equals("$primary")) {
                for (bmgk bmgkVar : (Set) this.t.b()) {
                    bmgkVar.a();
                    bmgkVar.fZ();
                }
            }
            if (this.A.a()) {
                bwzy bwzyVar2 = (bwzy) this.i.get();
                bwzyVar2.j.a(sQLiteDatabase);
                Runnable runnable = new Runnable() { // from class: axgy
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        AtomicBoolean atomicBoolean = axhg.a;
                    }
                };
                dqtw dqtwVarO = dqtx.o();
                ((dqou) dqtwVarO).a = new dqsb("dump-table-stats");
                dqtwVarO.b(bwzyVar2);
                dqtwVarO.d(dqus.OPEN);
                bwzyVar2.x(runnable, dqtwVarO.a());
            }
            if (elxlVar != null) {
                evrj evrjVarE = evwy.e(this.v.c() - jC);
                elxlVar.copyOnWrite();
                elxn elxnVar5 = (elxn) elxlVar.instance;
                evrjVarE.getClass();
                elxnVar5.h = evrjVarE;
                elxnVar5.b |= 16;
                if (elxnVar5.d != elxnVar5.e) {
                    aill aillVar = (aill) this.u.b();
                    ellg ellgVar = (ellg) ellh.a.createBuilder();
                    ellf ellfVar = ellf.DATABASE_UPGRADE;
                    ellgVar.copyOnWrite();
                    ellh ellhVar = (ellh) ellgVar.instance;
                    ellhVar.j = ellfVar.f11do;
                    ellhVar.b |= 1;
                    elxn elxnVar6 = (elxn) elxlVar.build();
                    ellgVar.copyOnWrite();
                    ellh ellhVar2 = (ellh) ellgVar.instance;
                    elxnVar6.getClass();
                    ellhVar2.aG = elxnVar6;
                    ellhVar2.e |= 512;
                    aillVar.j(ellgVar);
                }
                if ((((elxn) elxlVar.instance).b & 8) != 0 && i == 3) {
                    Optional optional = this.s;
                    if (optional.isPresent() && ((cmxa) ((fcsu) optional.get()).b()).b(sQLiteDatabase.getVersion())) {
                        ((ekrd) cqceVar.j().h("com/google/android/apps/messaging/shared/datamodel/DatabaseHelperBasic", "getOrCreateDatabaseTraced", 471, "DatabaseHelperBasic.java")).q("posted notification indicating schema upgrade failure -- blocking database initialization indefinitely");
                        d();
                        throw new IllegalStateException("should only get here in tests");
                    }
                }
            }
            return sQLiteDatabase;
        } catch (Throwable th) {
            for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                try {
                    String message = !(cause instanceof SQLiteException) ? null : cause.getMessage();
                    String strConcat = String.valueOf(cause.getClass().getSimpleName()).concat(message == null ? "" : ":".concat(message));
                    elxlVar.copyOnWrite();
                    elxn elxnVar7 = (elxn) elxlVar.instance;
                    evtg evtgVar = elxnVar7.g;
                    if (!evtgVar.c()) {
                        elxnVar7.g = evsn.mutableCopy(evtgVar);
                    }
                    elxnVar7.g.add(strConcat);
                } catch (Throwable th2) {
                    th = th2;
                    if (elxlVar != null) {
                    }
                    throw th;
                }
            }
            int version2 = sQLiteDatabase.getVersion();
            elxlVar.copyOnWrite();
            elxn elxnVar8 = (elxn) elxlVar.instance;
            elxnVar8.b |= 8;
            elxnVar8.f = version2;
            if (!((arjd) this.y.b()).a()) {
                throw th;
            }
            if (i != 3) {
                throw th;
            }
            try {
                if ("backup".equals(((dqom) this.l).b)) {
                    ((ekrd) ((ekrd) ((ekrd) q.i()).g(th)).h("com/google/android/apps/messaging/shared/datamodel/DatabaseHelperBasic", "logFailureInFlogger", (char) 484, "DatabaseHelperBasic.java")).q("Failed to open BackupDb with upgrade");
                }
                throw th;
            } catch (Throwable th3) {
                th = th3;
                i = 3;
                if (elxlVar != null) {
                    evrj evrjVarE2 = evwy.e(this.v.c() - jC);
                    elxlVar.copyOnWrite();
                    elxn elxnVar9 = (elxn) elxlVar.instance;
                    evrjVarE2.getClass();
                    elxnVar9.h = evrjVarE2;
                    elxnVar9.b |= 16;
                    if (elxnVar9.d != elxnVar9.e) {
                        aill aillVar2 = (aill) this.u.b();
                        ellg ellgVar2 = (ellg) ellh.a.createBuilder();
                        ellf ellfVar2 = ellf.DATABASE_UPGRADE;
                        ellgVar2.copyOnWrite();
                        ellh ellhVar3 = (ellh) ellgVar2.instance;
                        ellhVar3.j = ellfVar2.f11do;
                        ellhVar3.b |= 1;
                        elxn elxnVar10 = (elxn) elxlVar.build();
                        ellgVar2.copyOnWrite();
                        ellh ellhVar4 = (ellh) ellgVar2.instance;
                        elxnVar10.getClass();
                        ellhVar4.aG = elxnVar10;
                        ellhVar4.e |= 512;
                        aillVar2.j(ellgVar2);
                    }
                    if ((((elxn) elxlVar.instance).b & 8) != 0 && i == 3) {
                        Optional optional2 = this.s;
                        if (optional2.isPresent() && ((cmxa) ((fcsu) optional2.get()).b()).b(sQLiteDatabase.getVersion())) {
                            ((ekrd) p.j().h("com/google/android/apps/messaging/shared/datamodel/DatabaseHelperBasic", "getOrCreateDatabaseTraced", 471, "DatabaseHelperBasic.java")).q("posted notification indicating schema upgrade failure -- blocking database initialization indefinitely");
                            d();
                            throw new IllegalStateException("should only get here in tests");
                        }
                    }
                }
                throw th;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 3, expect 1 */
    private static boolean f(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursorQuery = sQLiteDatabase.query("sqlite_master", null, "type = 'trigger' AND name = ?", new String[]{str}, null, null, null);
        try {
            boolean z = cursorQuery.getCount() > 0;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return z;
        } catch (Throwable th) {
            if (cursorQuery == null) {
                throw th;
            }
            try {
                cursorQuery.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[IF]}, finally: {[IF, INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, INVOKE] complete} */
    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0204 A[Catch: all -> 0x0231, TRY_LEAVE, TryCatch #12 {all -> 0x0231, blocks: (B:106:0x01d3, B:108:0x0204, B:110:0x0227, B:112:0x0229, B:113:0x0230, B:104:0x01b9), top: B:147:0x01b9, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0227 A[Catch: all -> 0x0231, TRY_ENTER, TryCatch #12 {all -> 0x0231, blocks: (B:106:0x01d3, B:108:0x0204, B:110:0x0227, B:112:0x0229, B:113:0x0230, B:104:0x01b9), top: B:147:0x01b9, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SQLiteDatabase a() {
        long availableBlocksLong;
        String strGroup;
        ((bwzy) this.i.get()).getClass();
        boolean z = false;
        while (true) {
            try {
                eieu eieuVarK = eiiy.k("DatabaseHelperBasic#getOrCreateDatabase");
                try {
                    final SQLiteDatabase sQLiteDatabaseE = e();
                    eieuVarK.close();
                    eieuVarK = eiiy.k("DatabaseHelperBasic#getOrCreateDatabase post get operations");
                    try {
                        if (((dqom) this.l).b.equals("$primary")) {
                            eieu eieuVarK2 = eiiy.k("DatabaseHelperBasic#sanityCheck");
                            try {
                                if (!f(sQLiteDatabaseE, "parts_COMPRESSED_BLOB_TRIGGER")) {
                                    ((ains) this.f.b()).c("Bugle.Datamodel.DatabaseSanityCheckFailed.Counts");
                                    throw new bblf("malformed database -- parts_COMPRESSED_BLOB_TRIGGER trigger doesn't exist", null);
                                }
                                if (f(sQLiteDatabaseE, "partsCorpus_delete_trigger_appdatasearch")) {
                                    ((ains) this.f.b()).c("Bugle.Datamodel.DatabaseSanityCheckFailed.Counts");
                                    throw new bblf("malformed database -- partsCorpus_delete_trigger_appdatasearch trigger still exists", null);
                                }
                                eieuVarK2.close();
                                eieuVarK2 = eiiy.k("DatabaseHelperBasic#sanityCheckViews");
                                try {
                                    String str = axie.a;
                                    HashSet<String> hashSet = new HashSet();
                                    Pattern patternCompile = Pattern.compile("create view ([a-zA-Z_]*)", 2);
                                    String[] strArr = axie.j;
                                    int length = strArr.length;
                                    for (int i = 0; i < 6; i++) {
                                        Matcher matcher = patternCompile.matcher(strArr[i]);
                                        if (matcher.find() && (strGroup = matcher.group(1)) != null) {
                                            hashSet.add(strGroup);
                                        }
                                    }
                                    Cursor cursorRawQuery = sQLiteDatabaseE.rawQuery("SELECT name FROM sqlite_master WHERE type = 'view'", null);
                                    while (cursorRawQuery.moveToNext()) {
                                        try {
                                            hashSet.remove(cursorRawQuery.getString(0));
                                        } finally {
                                        }
                                    }
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (!hashSet.isEmpty()) {
                                        ((ains) this.f.b()).c("Bugle.Datamodel.MissingViewCorrection.Counts");
                                        for (String str2 : hashSet) {
                                            cqbd cqbdVarB = p.b();
                                            cqbdVarB.I("missing views; recreating all views");
                                            cqbdVarB.A("missingView", str2);
                                            cqbdVarB.r();
                                        }
                                        AtomicReference atomicReference = this.i;
                                        axie.e(((bwzy) atomicReference.get()).i());
                                        axie.f((dqsy) atomicReference.get());
                                    }
                                    eieuVarK2.close();
                                } finally {
                                }
                            } finally {
                            }
                        }
                        final HashSet hashSet2 = new HashSet();
                        Cursor cursorRawQuery2 = sQLiteDatabaseE.rawQuery("SELECT name FROM sqlite_master WHERE type = 'index'", null);
                        while (cursorRawQuery2.moveToNext()) {
                            try {
                                String string = cursorRawQuery2.getString(0);
                                if (string != null) {
                                    hashSet2.add(string);
                                }
                            } finally {
                            }
                        }
                        if (cursorRawQuery2 != null) {
                            cursorRawQuery2.close();
                        }
                        Collection.EL.stream(this.z.entrySet()).filter(new Predicate() { // from class: axgv
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Predicate and(Predicate predicate) {
                                return Predicate$CC.$default$and(this, predicate);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Predicate
                            /* renamed from: negate */
                            public final /* synthetic */ Predicate mo538negate() {
                                return Predicate$CC.$default$negate(this);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Predicate or(Predicate predicate) {
                                return Predicate$CC.$default$or(this, predicate);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj) {
                                return ((dqrp) ((Map.Entry) obj).getValue()).b().equals(((dqom) this.a.l).b);
                            }
                        }).forEach(new Consumer() { // from class: axgw
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj) throws SQLException {
                                Map.Entry entry = (Map.Entry) obj;
                                String str3 = (String) entry.getKey();
                                String strA = ((dqrp) entry.getValue()).a();
                                boolean zContains = hashSet2.contains(str3);
                                Map map = this.a.o.a;
                                if (!map.containsKey(strA)) {
                                    throw new IllegalStateException("no value for conditionTag: ".concat(strA));
                                }
                                SQLiteDatabase sQLiteDatabase = sQLiteDatabaseE;
                                boolean zA = ((dqrn) map.get(strA)).a();
                                if (zA && !zContains) {
                                    sQLiteDatabase.execSQL("DROP INDEX IF EXISTS ".concat(String.valueOf(str3)));
                                    sQLiteDatabase.execSQL(((dqrp) entry.getValue()).c());
                                } else {
                                    if (zA || !zContains) {
                                        return;
                                    }
                                    sQLiteDatabase.execSQL("DROP INDEX ".concat(String.valueOf(str3)));
                                }
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                        ((bwzy) this.i.get()).j.a(null);
                        eieuVarK.close();
                        return sQLiteDatabaseE;
                    } finally {
                        try {
                            eieuVarK.close();
                        } catch (Throwable th) {
                            th.addSuppressed(th);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } catch (SQLiteCantOpenDatabaseException e) {
                e = e;
                eieu eieuVarK3 = eiiy.k("DatabaseHelperBasic#getOrCreateDatabase SQLite exception handler");
                try {
                    try {
                        StatFs statFs = new StatFs(this.r.getDatabasePath(this.x).getPath());
                        availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
                        cqbd cqbdVarB2 = p.b();
                        cqbdVarB2.I("got exception opening database");
                        cqbdVarB2.I(e.toString());
                        cqbdVarB2.I("FreeSpace reported (bytes)");
                        cqbdVarB2.H(availableBlocksLong);
                        cqbdVarB2.r();
                        fcsu fcsuVar = this.f;
                        ((ains) fcsuVar.b()).g("Bugle.Datamodel.UnableToOpenFreespace.Counts", availableBlocksLong);
                        if (availableBlocksLong >= 10485760) {
                            throw e;
                        }
                        this.s.ifPresent(new Consumer() { // from class: axgq
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj) {
                                AtomicBoolean atomicBoolean = axhg.a;
                                ((cmxa) ((fcsu) obj).b()).a();
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                        ((ains) fcsuVar.b()).c("Bugle.Datamodel.UnableToOpenDatabase.Counts");
                        ((ains) fcsuVar.b()).a();
                        c();
                        eieuVarK3.close();
                        return null;
                    } catch (Throwable th3) {
                        p.s("caught exception trying to determine free space", th3);
                        throw e;
                    }
                } catch (Throwable th4) {
                    try {
                        eieuVarK3.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            } catch (SQLiteDiskIOException e2) {
                e = e2;
                eieu eieuVarK32 = eiiy.k("DatabaseHelperBasic#getOrCreateDatabase SQLite exception handler");
                StatFs statFs2 = new StatFs(this.r.getDatabasePath(this.x).getPath());
                availableBlocksLong = statFs2.getAvailableBlocksLong() * statFs2.getBlockSizeLong();
                cqbd cqbdVarB22 = p.b();
                cqbdVarB22.I("got exception opening database");
                cqbdVarB22.I(e.toString());
                cqbdVarB22.I("FreeSpace reported (bytes)");
                cqbdVarB22.H(availableBlocksLong);
                cqbdVarB22.r();
                fcsu fcsuVar2 = this.f;
                ((ains) fcsuVar2.b()).g("Bugle.Datamodel.UnableToOpenFreespace.Counts", availableBlocksLong);
                if (availableBlocksLong >= 10485760) {
                }
            } catch (SQLiteFullException e3) {
                e = e3;
                eieu eieuVarK322 = eiiy.k("DatabaseHelperBasic#getOrCreateDatabase SQLite exception handler");
                StatFs statFs22 = new StatFs(this.r.getDatabasePath(this.x).getPath());
                availableBlocksLong = statFs22.getAvailableBlocksLong() * statFs22.getBlockSizeLong();
                cqbd cqbdVarB222 = p.b();
                cqbdVarB222.I("got exception opening database");
                cqbdVarB222.I(e.toString());
                cqbdVarB222.I("FreeSpace reported (bytes)");
                cqbdVarB222.H(availableBlocksLong);
                cqbdVarB222.r();
                fcsu fcsuVar22 = this.f;
                ((ains) fcsuVar22.b()).g("Bugle.Datamodel.UnableToOpenFreespace.Counts", availableBlocksLong);
                if (availableBlocksLong >= 10485760) {
                }
            } catch (bblf e4) {
                if (z) {
                    throw new bblf("failed to delete/rebuild database", e4);
                }
                Optional optional = this.s;
                if (optional.isPresent() && ((cmxa) ((fcsu) optional.get()).b()).c()) {
                    break;
                }
                eieu eieuVarK4 = eiiy.k("DatabaseHelperBasic#getOrCreateDatabase DatabaseUpgradeException handler");
                try {
                    ((bwzy) this.i.get()).E(e4, this.x);
                    long j = e4.b;
                    long j2 = e4.a;
                    ((ains) this.f.b()).c(j == j2 ? "Bugle.Datamodel.UnableToOpenDatabase.Counts" : j > j2 ? "Bugle.Datamodel.UnableToUpgradeDatabase2.Counts" : "Bugle.Datamodel.UnableToDowngradeDatabase.Counts");
                    eieuVarK4.close();
                    z = true;
                } catch (Throwable th6) {
                    try {
                        eieuVarK4.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                    throw th6;
                }
            } catch (Throwable th8) {
                cqbd cqbdVarB3 = p.b();
                cqbdVarB3.I("got unanticipated throwable during initialization");
                cqbdVarB3.s(th8);
                throw th8;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final SQLiteDatabase b(String str) {
        eieu eieuVarK = eiiy.k("DatabaseHelperBasic#openOrCreateDatabase");
        try {
            this.n = new DatabaseErrorHandler() { // from class: axhe
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // android.database.DatabaseErrorHandler
                public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    axhg axhgVar = this.a;
                    fcsu fcsuVar = axhgVar.f;
                    ((ains) fcsuVar.b()).c("Bugle.Datamodel.DatabaseCorrupted.Counts");
                    ((ains) fcsuVar.b()).a();
                    axhgVar.m.onCorruption(sQLiteDatabase);
                    axhgVar.c();
                }
            };
            int iIntValue = ((Integer) ((cczi) b.get()).e()).intValue();
            int i = 0;
            SQLiteException sQLiteException = null;
            while (i <= iIntValue) {
                try {
                    SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(str, Build.VERSION.SDK_INT < 28 ? null : new SQLiteDatabase.CursorFactory() { // from class: axhf
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
                        public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str2, SQLiteQuery sQLiteQuery) {
                            SQLiteCursor sQLiteCursor = new SQLiteCursor(sQLiteCursorDriver, str2, sQLiteQuery);
                            ejxr ejxrVar = this.a.k;
                            final String string = sQLiteQuery.toString();
                            if (!Collection.EL.stream((ekgb) ejxrVar.get()).anyMatch(new Predicate() { // from class: axgx
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Predicate and(Predicate predicate) {
                                    return Predicate$CC.$default$and(this, predicate);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Predicate
                                /* renamed from: negate */
                                public final /* synthetic */ Predicate mo538negate() {
                                    return Predicate$CC.$default$negate(this);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Predicate or(Predicate predicate) {
                                    return Predicate$CC.$default$or(this, predicate);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Predicate
                                public final boolean test(Object obj) {
                                    AtomicBoolean atomicBoolean = axhg.a;
                                    return string.contains((String) obj);
                                }
                            }) && !string.contains("/* use_custom_cursor_window_for_testing */")) {
                                return sQLiteCursor;
                            }
                            sQLiteCursor.setWindow(new CursorWindow("bugle-cursor-window", ((Long) axhg.c.e()).longValue()));
                            return sQLiteCursor;
                        }
                    }, 805306384, this.n);
                    if (i > 0) {
                        ((ains) this.f.b()).e("Bugle.Datamodel.OpenSucceedAfterRetries.Counts", i);
                    }
                    eieuVarK.close();
                    return sQLiteDatabaseOpenDatabase;
                } catch (SQLiteCantOpenDatabaseException | SQLiteDiskIOException e) {
                    if (sQLiteException != null) {
                        e.addSuppressed(sQLiteException);
                    }
                    eote.c(50L, TimeUnit.MILLISECONDS);
                    i++;
                    sQLiteException = e;
                }
            }
            ((ains) this.f.b()).c("Bugle.Datamodel.UnableToOpenDatabaseExceededRetries.Counts");
            if (sQLiteException == null) {
                throw new SQLiteDiskIOException("doOpenDatabase was never called");
            }
            throw sQLiteException;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void c() {
        ((aill) this.u.b()).b();
        crrf.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        try {
            SettableFuture settableFuture = this.B;
            dqle.c();
            eote.a(settableFuture);
        } catch (ExecutionException unused) {
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    @Override // android.database.sqlite.SQLiteOpenHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase.isReadOnly()) {
            return;
        }
        boolean z = true;
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
        cqaz.k(axie.h(sQLiteDatabase));
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("pragma journal_mode", null);
        if (cursorRawQuery != null) {
            try {
                if (cursorRawQuery.moveToFirst()) {
                    if (cursorRawQuery.getString(0).equals("wal")) {
                        cursorRawQuery.close();
                    } else {
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        z = false;
                    }
                }
            } catch (Throwable th) {
                try {
                    cursorRawQuery.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        cqaz.k(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        eieu eieuVarK = eiiy.k("DatabaseHelperBasic#onDowngrade");
        try {
            this.C.a((dqsy) this.i.get(), this.l, i, i2).onDowngrade();
            eieuVarK.close();
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        eieu eieuVarK = eiiy.k("DatabaseHelperBasic#onUpgrade");
        try {
            ejwl.l(i2 > i);
            AtomicReference atomicReference = this.i;
            ((bwzy) atomicReference.get()).j.a(sQLiteDatabase);
            this.C.a((dqsy) atomicReference.get(), this.l, i, i2).onUpgrade();
            eieuVarK.close();
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
    }
}
