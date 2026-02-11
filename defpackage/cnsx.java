package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.Telephony;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collector;
import j$.util.stream.Collectors;
import j$.util.stream.Stream;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnsx implements Closeable, AutoCloseable {
    public final String d;
    public final String e;
    public final String f;
    private final Context j;
    private final aipo k;
    private final cnsz l;
    private final ains m;
    private final apub n;
    private final cmqj o;
    private cnss p;
    private cnss q;
    private final String r;
    private final fcsu s;
    public static final cqce a = cqce.g("Bugle", "SyncCursorPair");
    private static final ekrg g = ekrg.c("com/google/android/apps/messaging/shared/telephony/forwardsync/SyncCursorPair");
    static final cczi b = cdag.e(cdag.b, "forward_sync_spot_sync_limit", 1000);
    private static final String h = String.format(Locale.US, "(%s NOTNULL)", MessagesTable.c.o);
    public static final String c = String.format(Locale.US, "(%s NOTNULL)", MessagesTable.c.a);
    private static final String[] i = {"count()"};

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnsx(Context context, aipo aipoVar, ains ainsVar, cnsz cnszVar, cmqj cmqjVar, fcsu fcsuVar, apub apubVar, long j, long j2) {
        this.j = context;
        this.k = aipoVar;
        this.m = ainsVar;
        this.l = cnszVar;
        this.n = apubVar;
        this.s = fcsuVar;
        this.o = cmqjVar;
        long j3 = j < 0 ? j : (j / 1000) * 1000;
        long j4 = j2 < 0 ? j2 : ((j2 + 999) / 1000) * 1000;
        String str = c;
        bran branVar = MessagesTable.c;
        long j5 = j4;
        long j6 = j3;
        this.r = t(str, branVar.i.toString(), j6, j5);
        this.d = t(h, branVar.i.toString(), j6, j5);
        this.e = t(s(cmqjVar), "date", j6, j5);
        this.f = t(r(cmqjVar), "date", j3 / 1000, j5 / 1000);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int b(final String str) {
        brdr brdrVarD = MessagesTable.d();
        brdrVarD.A("+isSynchronized");
        brdrVarD.h(new Function() { // from class: cnsq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                brec brecVar = (brec) obj;
                cqce cqceVar = cnsx.a;
                brecVar.ar(new dqxm(str));
                return brecVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        return brdrVarD.b().h();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void l(List list, List list2, ctz ctzVar, cmoa cmoaVar, cmsk cmskVar) {
        String str;
        long j;
        String str2;
        long j2;
        if (cmoaVar.a() == 1) {
            cmny cmnyVar = (cmny) cmoaVar;
            cmnyVar.l = true;
            ctzVar.f(cmnyVar.b, cmnyVar);
            list2.add(cmnyVar);
            j = cmnyVar.i;
            str = cmnyVar.a;
        } else {
            if (cmoaVar.a() == 0) {
                cmoc cmocVar = (cmoc) cmoaVar;
                cmocVar.k = true;
                list.add(cmocVar);
                long j3 = cmocVar.i;
                str2 = cmocVar.b;
                j2 = j3;
                cmskVar.a(cmmo.c, j2, str2, Integer.valueOf(cmoaVar.e()));
            }
            cqbd cqbdVarE = a.e();
            cqbdVarE.I("Tried to add message with unknown protocol");
            cqbdVarE.y("protocol", cmoaVar.a());
            cqbdVarE.r();
            str = null;
            j = -1;
        }
        str2 = str;
        j2 = j;
        cmskVar.a(cmmo.c, j2, str2, Integer.valueOf(cmoaVar.e()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int m(ArrayList arrayList, ctz ctzVar, ArrayList arrayList2) {
        return arrayList.size() + ctzVar.b() + arrayList2.size();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int n(Cursor cursor) {
        if (cursor == null || !cursor.moveToFirst()) {
            throw new IllegalArgumentException(a.a(cursor != null ? cursor.getCount() == 0 ? "empty" : "" : "null", "Cannot get count from ", " cursor"));
        }
        return cursor.getInt(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final long o(cmnu cmnuVar) {
        return cmnuVar.c() / 1000;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static dzfh p(int i2, int i3) {
        return i2 >= i3 ? new dzfh("ForwardSync::ScanOneBatch::FullUpdates") : i2 > 0 ? new dzfh("ForwardSync::ScanOneBatch::SomeUpdates") : new dzfh("ForwardSync::ScanOneBatch::NoUpdates");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String q(Set set, final String str) {
        return String.format("(%s IN (%s))", "_id", (String) Collection.EL.stream(set).filter(new Predicate() { // from class: cnse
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
            public final boolean test(Object obj) throws NumberFormatException {
                Uri uri = (Uri) obj;
                cqce cqceVar = cnsx.a;
                if (!str.equals(uri.getAuthority())) {
                    return false;
                }
                if (uri.getPathSegments().size() != 1) {
                    cqbd cqbdVarE = cnsx.a.e();
                    cqbdVarE.I("Found message URI with number of path segments != 1.");
                    cqbdVarE.A("Uri", uri);
                    cqbdVarE.r();
                    return false;
                }
                try {
                    Long.parseLong(uri.getPathSegments().get(0));
                    return true;
                } catch (NumberFormatException unused) {
                    cqbd cqbdVarE2 = cnsx.a.e();
                    cqbdVarE2.I("Failed to parse message id from message Uri.");
                    cqbdVarE2.A("Uri", uri);
                    cqbdVarE2.r();
                    return false;
                }
            }
        }).map(new Function() { // from class: cnsj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                cqce cqceVar = cnsx.a;
                return ((Uri) obj).getPathSegments().get(0);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(Collectors.joining(", ")));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String r(cmqj cmqjVar) {
        return cmqjVar.B();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String s(cmqj cmqjVar) {
        return cmqjVar.E();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String t(String str, String str2, long j, long j2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (j > 0) {
            sb.append(" AND ");
            sb.append(str2);
            sb.append(">=");
            sb.append(j);
        }
        if (j2 > 0) {
            sb.append(" AND ");
            sb.append(str2);
            sb.append("<");
            sb.append(j2);
        }
        if (!TextUtils.isEmpty(null) && !TextUtils.isEmpty(null)) {
            sb.append(" AND null=null");
        }
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean u(cmoa cmoaVar, final cmnv cmnvVar) {
        boolean z;
        if (Objects.equals(cmoaVar.d(), cmnvVar.b)) {
            return true;
        }
        int iA = cmoaVar.a();
        int i2 = cmnvVar.a;
        if (iA == i2 || (cmoaVar.a() == 1 && i2 == 3)) {
            if (cmoaVar.a() == 1) {
                cmny cmnyVar = (cmny) cmoaVar;
                if (!ejwk.c(cmnyVar.o)) {
                    String str = cmnvVar.g;
                    if (!ejwk.c(str) && Objects.equals(cmnyVar.o, str)) {
                        return true;
                    }
                }
                bsje bsjeVarC = PartsTable.c();
                bsjeVarC.A("allPartsMatch");
                bsjeVarC.h(new Function() { // from class: cnsh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        bsjl bsjlVar = (bsjl) obj;
                        cqce cqceVar = cnsx.a;
                        bsjlVar.n(cmnvVar.d);
                        return bsjlVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                ekgb ekgbVarZ = bsjeVarC.b().z();
                List<cmnz> list = cmnyVar.x;
                if (list.size() == ekgbVarZ.size()) {
                    loop0: while (true) {
                        for (final cmnz cmnzVar : list) {
                            z = z && Collection.EL.stream(ekgbVarZ).anyMatch(new Predicate() { // from class: cnsi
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
                                    PartsTable.BindData bindData = (PartsTable.BindData) obj;
                                    cqce cqceVar = cnsx.a;
                                    String str2 = cmnzVar.f;
                                    return str2 == null || str2.equals(bindData.L());
                                }
                            });
                        }
                    }
                    if (z) {
                        return true;
                    }
                }
            } else if (cmoaVar.a() == 0 && Objects.equals(((cmoc) cmoaVar).e, cmnvVar.f)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean v(cmnv cmnvVar, Set set, Set set2) {
        if (!ejwk.c(cmnvVar.b)) {
            return false;
        }
        Stream map = Collection.EL.stream(set2).map(new Function() { // from class: cnsl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                cqce cqceVar = cnsx.a;
                return ((cnrv) obj).b();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        int i2 = ekgb.d;
        ekgb ekgbVar = (ekgb) map.collect(ekcv.a);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            cmoa cmoaVar = (cmoa) it.next();
            if (u(cmoaVar, cmnvVar) && !ekgbVar.contains(cmoaVar)) {
                set2.add(new cnql(cmnvVar, cmoaVar));
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        brap brapVar = ((cnsv) this.p).a;
        if (brapVar == null) {
            return 0;
        }
        return brapVar.getCount();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int c() {
        brap brapVar = ((cnsv) this.p).a;
        if (brapVar == null) {
            return 0;
        }
        return brapVar.getPosition();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        cnsv cnsvVar;
        brap brapVar;
        cnss cnssVar = this.p;
        if (cnssVar != null && (brapVar = (cnsvVar = (cnsv) cnssVar).a) != null) {
            brapVar.close();
            cnsvVar.a = null;
        }
        cnss cnssVar2 = this.q;
        if (cnssVar2 != null) {
            cnsw cnswVar = (cnsw) cnssVar2;
            Cursor cursor = cnswVar.a;
            if (cursor != null) {
                cursor.close();
                cnswVar.a = null;
            }
            Cursor cursor2 = cnswVar.b;
            if (cursor2 != null) {
                cursor2.close();
                cnswVar.b = null;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int d() {
        cnsw cnswVar = (cnsw) this.q;
        Cursor cursor = cnswVar.a;
        int count = cursor == null ? 0 : cursor.getCount();
        Cursor cursor2 = cnswVar.b;
        return count + (cursor2 != null ? cursor2.getCount() : 0);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION, THROW, IF] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 3, expect 1 */
    public final int e(String str, String str2) {
        Context context = this.j;
        ainv ainvVarB = this.k.b("Bugle.Telephony.Query.Count.Latency");
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = Telephony.Sms.CONTENT_URI;
        String[] strArr = i;
        Cursor cursorC = cdzz.c(contentResolver, uri, strArr, str, null, null);
        try {
            axie.l(cursorC);
            ainvVarB.c();
            int iN = n(cursorC);
            if (cursorC != null) {
                cursorC.close();
            }
            aipo aipoVar = this.k;
            Context context2 = this.j;
            ainv ainvVarB2 = aipoVar.b("Bugle.Telephony.Query.Count.Latency");
            cursorC = cdzz.c(context2.getContentResolver(), Telephony.Mms.CONTENT_URI, strArr, str2, null, null);
            try {
                axie.l(cursorC);
                ainvVarB2.c();
                int iN2 = n(cursorC);
                if (cursorC != null) {
                    cursorC.close();
                }
                return iN + iN2;
            } finally {
            }
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int f() {
        cnsw cnswVar = (cnsw) this.q;
        Cursor cursor = cnswVar.a;
        int position = cursor == null ? 0 : cursor.getPosition();
        return (position + (cnswVar.b != null ? r0.getPosition() : 0)) - 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final cmnv g() {
        cnsv cnsvVar = (cnsv) this.p;
        brap brapVar = cnsvVar.a;
        if (brapVar == null || !brapVar.moveToNext()) {
            return null;
        }
        cnsx cnsxVar = cnsvVar.b;
        brap brapVar2 = cnsvVar.a;
        if (brapVar2 == null) {
            return null;
        }
        Uri uriO = brapVar2.o();
        String strI = brapVar2.I();
        String strDe = brapVar2.de("parts_expression");
        MessageIdType messageIdTypeQ = brapVar2.q();
        int iC = brapVar2.c();
        String string = uriO != null ? uriO.toString() : null;
        long jL = brapVar2.l();
        ConversationIdType conversationIdTypeP = brapVar2.p();
        brapVar2.e();
        brapVar2.C();
        return new cmnv(messageIdTypeQ, iC, string, jL, conversationIdTypeP, strDe, strI);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final cmoa h(Set set, cmsk cmskVar) {
        cmoa cmoaVar;
        cnsw cnswVar = (cnsw) this.q;
        cmoa cmoaVar2 = cnswVar.c;
        if (cmoaVar2 == null || (cmoaVar = cnswVar.d) == null) {
            if (cmoaVar2 != null) {
                cnswVar.c = cnswVar.b();
            } else {
                cmoaVar2 = cnswVar.d;
                cnswVar.d = cnswVar.a();
            }
        } else if (((cmoc) cmoaVar2).f >= ((cmny) cmoaVar).g) {
            cnswVar.c = cnswVar.b();
        } else {
            cnswVar.d = cnswVar.a();
            cmoaVar2 = cmoaVar;
        }
        if (cmoaVar2 != null && !((Boolean) avos.a.e()).booleanValue()) {
            long jF = cmoaVar2.f();
            cmtz cmtzVarA = cmskVar.a(cmol.a, jF, ejwk.b(cmoaVar2.d()), Integer.valueOf(cmoaVar2.e()));
            long j = cmtzVarA.a;
            if (j != jF && j != -1 && jF != -1) {
                set.add(new cnqm(jF, cmtzVarA));
            }
        }
        if (cmoaVar2 != null && cmoaVar2.c() == 0) {
            this.m.e("Bugle.Telephony.ForwardSync.SyncCursorPair.ReadTelephonyMessageWithTimestampZero", cmoaVar2 instanceof cmny ? 1 : 0);
        }
        return cmoaVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(int i2) {
        this.p = new cnsv(this, this.r);
        cnsz cnszVar = this.l;
        Context context = (Context) cnszVar.a.b();
        context.getClass();
        aipo aipoVar = (aipo) cnszVar.b.b();
        aipoVar.getClass();
        cmof cmofVar = (cmof) cnszVar.c.b();
        cmofVar.getClass();
        cmqj cmqjVar = (cmqj) cnszVar.d.b();
        cmqjVar.getClass();
        this.q = new cnsw(context, aipoVar, cmofVar, cmqjVar, this.e, this.f, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean j() {
        String str = this.e;
        String str2 = this.f;
        try {
            int iB = b(this.d);
            int iE = e(str, str2);
            boolean z = iB == iE;
            if (z) {
                cqbd cqbdVarA = a.a();
                cqbdVarA.I("Same number of local and remote messages.");
                cqbdVarA.y("count", iB);
                cqbdVarA.r();
                return z;
            }
            cqbd cqbdVarC = a.c();
            cqbdVarC.I("Not in sync.");
            cqbdVarC.y("localCount", iB);
            cqbdVarC.y("remoteCount", iE);
            cqbdVarC.r();
            return z;
        } catch (Exception e) {
            cqbd cqbdVarB = a.b();
            cqbdVarB.I("failed to query local or remote message counts");
            cqbdVarB.s(e);
            return true;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006e A[Catch: all -> 0x0062, TryCatch #1 {all -> 0x0062, blocks: (B:8:0x005b, B:17:0x006e, B:20:0x007f, B:25:0x0092, B:31:0x00b5, B:33:0x00bd, B:36:0x00c5, B:37:0x00c7, B:39:0x00d2, B:41:0x00f2, B:43:0x0104, B:49:0x0118, B:65:0x015e, B:67:0x0167, B:69:0x016d, B:73:0x0176, B:75:0x0186, B:77:0x0195, B:79:0x0199, B:46:0x010e), top: B:196:0x005b }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007f A[Catch: all -> 0x0062, TryCatch #1 {all -> 0x0062, blocks: (B:8:0x005b, B:17:0x006e, B:20:0x007f, B:25:0x0092, B:31:0x00b5, B:33:0x00bd, B:36:0x00c5, B:37:0x00c7, B:39:0x00d2, B:41:0x00f2, B:43:0x0104, B:49:0x0118, B:65:0x015e, B:67:0x0167, B:69:0x016d, B:73:0x0176, B:75:0x0186, B:77:0x0195, B:79:0x0199, B:46:0x010e), top: B:196:0x005b }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b5 A[Catch: all -> 0x0062, TRY_ENTER, TryCatch #1 {all -> 0x0062, blocks: (B:8:0x005b, B:17:0x006e, B:20:0x007f, B:25:0x0092, B:31:0x00b5, B:33:0x00bd, B:36:0x00c5, B:37:0x00c7, B:39:0x00d2, B:41:0x00f2, B:43:0x0104, B:49:0x0118, B:65:0x015e, B:67:0x0167, B:69:0x016d, B:73:0x0176, B:75:0x0186, B:77:0x0195, B:79:0x0199, B:46:0x010e), top: B:196:0x005b }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long k(int i2, int i3, ArrayList arrayList, ArrayList arrayList2, final ctz ctzVar, final ArrayList arrayList3, Set set, Set set2, final cmsk cmskVar, ArrayList arrayList4) throws Throwable {
        Throwable th;
        dzub dzubVar;
        dzua dzuaVar;
        long jO;
        long jC;
        long jO2;
        long j;
        long j2;
        long j3;
        final ArrayList arrayList5;
        String str;
        HashSet hashSet;
        HashSet hashSet2;
        cmnv cmnvVar;
        String str2;
        long jMin;
        int i4 = i3;
        final ArrayList arrayList6 = arrayList;
        ArrayList arrayList7 = arrayList2;
        eieu eieuVarK = eiiy.k("SyncCursorPair::scan");
        try {
            try {
                dzub dzubVarD = ((dzuc) this.s.b()).d();
                dzua dzuaVar2 = dzua.ERROR;
                try {
                    HashSet hashSet3 = new HashSet();
                    HashSet<cmoa> hashSet4 = new HashSet();
                    dzuaVar = dzuaVar2;
                    cmoa cmoaVarH = h(set2, cmskVar);
                    int i5 = 0;
                    boolean z = false;
                    cmnv cmnvVarG = g();
                    String str3 = "SyncCursorPair.java";
                    HashSet hashSet5 = hashSet3;
                    int i6 = 0;
                    long j4 = Long.MAX_VALUE;
                    while (true) {
                        if (i6 + i5 < i2) {
                            try {
                                if (m(arrayList6, ctzVar, arrayList3) < i4) {
                                }
                                jO = Long.MIN_VALUE;
                                if (cmoaVarH == null) {
                                    jO2 = o(cmoaVarH);
                                    jC = cmoaVarH.c();
                                } else {
                                    jC = Long.MIN_VALUE;
                                    jO2 = Long.MIN_VALUE;
                                }
                                if (cmnvVarG == null) {
                                    jO = o(cmnvVarG);
                                    j = jC;
                                    j2 = cmnvVarG.c;
                                } else {
                                    j = jC;
                                    j2 = Long.MIN_VALUE;
                                }
                                if (cmoaVarH != null && cmnvVarG == null) {
                                    j4 = -1;
                                    break;
                                }
                                if (jO <= jO2) {
                                    if (ejwk.c(cmnvVarG.b)) {
                                        if (j2 != j4) {
                                        }
                                        jMin = Math.min(j4, j2);
                                        cmnvVarG = g();
                                    } else {
                                        arrayList3.add(cmnvVarG);
                                    }
                                    i6++;
                                    jMin = Math.min(j4, j2);
                                    cmnvVarG = g();
                                } else if (jO < jO2) {
                                    l(arrayList6, arrayList7, ctzVar, cmoaVarH, cmskVar);
                                    jMin = Math.min(j4, j);
                                    cmoaVarH = h(set2, cmskVar);
                                    i5++;
                                } else {
                                    long jMin2 = Math.min(j4, j2);
                                    cmoa cmoaVarH2 = h(set2, cmskVar);
                                    cmnv cmnvVarG2 = g();
                                    j3 = jMin2;
                                    if ((cmoaVarH2 == null || o(cmoaVarH2) != jO) && (cmnvVarG2 == null || o(cmnvVarG2) != jO)) {
                                        dzubVar = dzubVarD;
                                        HashSet hashSet6 = hashSet5;
                                        arrayList5 = arrayList7;
                                        str = str3;
                                        String str4 = cmnvVarG.b;
                                        if (ejwk.c(str4)) {
                                            if (cmoaVarH.a() == 1) {
                                                ctz ctzVar2 = new ctz();
                                                cmny cmnyVar = (cmny) cmoaVarH;
                                                hashSet = hashSet6;
                                                ctzVar2.h(cmnyVar.b, cmnyVar);
                                                this.o.H(ctzVar2);
                                            } else {
                                                hashSet = hashSet6;
                                            }
                                            if (u(cmoaVarH, cmnvVarG)) {
                                                set.add(new cnql(cmnvVarG, cmoaVarH));
                                            }
                                            arrayList6 = arrayList;
                                            i6++;
                                            i5++;
                                            cmoaVarH = cmoaVarH2;
                                            z = false;
                                            cmnvVarG = cmnvVarG2;
                                        } else {
                                            hashSet = hashSet6;
                                        }
                                        if (cmoaVarH.equals(cmnvVarG)) {
                                            arrayList6 = arrayList;
                                        } else {
                                            if (!ejwk.c(str4)) {
                                                arrayList3.add(cmnvVarG);
                                            }
                                            arrayList6 = arrayList;
                                            l(arrayList6, arrayList5, ctzVar, cmoaVarH, cmskVar);
                                        }
                                        i6++;
                                        i5++;
                                        cmoaVarH = cmoaVarH2;
                                        z = false;
                                        cmnvVarG = cmnvVarG2;
                                    } else {
                                        hashSet4.clear();
                                        hashSet4.add(cmoaVarH);
                                        i5++;
                                        while (cmoaVarH2 != null) {
                                            try {
                                                if (o(cmoaVarH2) != jO) {
                                                    break;
                                                }
                                                Iterator it = hashSet4.iterator();
                                                while (it.hasNext()) {
                                                    cmoa cmoaVar = (cmoa) it.next();
                                                    Iterator it2 = it;
                                                    if (!Objects.equals(cmoaVarH2.d(), cmoaVar.d())) {
                                                        if (cmoaVarH2.a() != cmoaVar.a()) {
                                                            break;
                                                        }
                                                        if (cmoaVarH2.a() == 1) {
                                                            cmny cmnyVar2 = (cmny) cmoaVarH2;
                                                            final cmny cmnyVar3 = (cmny) cmoaVar;
                                                            String str5 = cmnyVar2.o;
                                                            if (str5 != null) {
                                                                cmnvVar = cmnvVarG2;
                                                                String str6 = cmnyVar3.o;
                                                                if (str6 == null || !Objects.equals(str5, str6)) {
                                                                }
                                                            } else {
                                                                cmnvVar = cmnvVarG2;
                                                            }
                                                            List list = cmnyVar2.x;
                                                            if (list.size() != cmnyVar3.x.size() || !Collection.EL.stream(list).allMatch(new Predicate() { // from class: cnsk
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
                                                                    cmnz cmnzVar = (cmnz) obj;
                                                                    cqce cqceVar = cnsx.a;
                                                                    for (cmnz cmnzVar2 : cmnyVar3.x) {
                                                                        if (cmnzVar2 != null && cmnzVar != null && Objects.equals(cmnzVar2.f, cmnzVar.f) && cmnzVar2.h == cmnzVar.h) {
                                                                            return true;
                                                                        }
                                                                    }
                                                                    return false;
                                                                }
                                                            }) || (cmnyVar2.o != null && cmnyVar3.o != null)) {
                                                                it = it2;
                                                                cmnvVarG2 = cmnvVar;
                                                            }
                                                        } else {
                                                            cmnvVar = cmnvVarG2;
                                                            if (cmoaVarH2.a() != 0 || !Objects.equals(((cmoc) cmoaVarH2).e, ((cmoc) cmoaVar).e)) {
                                                                it = it2;
                                                                cmnvVarG2 = cmnvVar;
                                                            }
                                                        }
                                                        hashSet4.add(cmoaVarH2);
                                                        i5++;
                                                        cmoaVarH2 = h(set2, cmskVar);
                                                        str3 = str2;
                                                        cmnvVarG2 = cmnvVar;
                                                        dzubVarD = dzubVar;
                                                    } else {
                                                        cmnvVar = cmnvVarG2;
                                                    }
                                                    arrayList4.add(enqm.DUPLICATE_TELEPHONY_MESSAGE_TIMESTAMP_FOUND);
                                                    if (this.n.a()) {
                                                        dzubVar = dzubVarD;
                                                        str2 = str3;
                                                        try {
                                                            ((ekrd) ((ekrd) g.j()).h("com/google/android/apps/messaging/shared/telephony/forwardsync/SyncCursorPair", "scanInternal", 665, str2)).C("Found duplicate message during remote cursor scan: uri = [%s], threadId = [%s]", cmoaVarH2.d(), cmoaVarH2.f());
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            arrayList6 = arrayList;
                                                            ((dzuc) this.s.b()).f(dzubVar, p(arrayList6.size() + ctzVar.b(), i3), null, dzuaVar);
                                                            throw th;
                                                        }
                                                    } else {
                                                        dzubVar = dzubVarD;
                                                        str2 = str3;
                                                        ekrd ekrdVar = (ekrd) g.j();
                                                        ekrdVar.Z(eksk.LARGE);
                                                        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/telephony/forwardsync/SyncCursorPair", "scanInternal", 671, str2)).C("Found duplicate message during remote cursor scan: uri = [%s], threadId = [%s]", cmoaVarH2.d(), cmoaVarH2.f());
                                                    }
                                                    hashSet4.add(cmoaVarH2);
                                                    i5++;
                                                    cmoaVarH2 = h(set2, cmskVar);
                                                    str3 = str2;
                                                    cmnvVarG2 = cmnvVar;
                                                    dzubVarD = dzubVar;
                                                }
                                                dzubVar = dzubVarD;
                                                cmnvVar = cmnvVarG2;
                                                str2 = str3;
                                                hashSet4.add(cmoaVarH2);
                                                i5++;
                                                cmoaVarH2 = h(set2, cmskVar);
                                                str3 = str2;
                                                cmnvVarG2 = cmnvVar;
                                                dzubVarD = dzubVar;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                dzubVar = dzubVarD;
                                            }
                                        }
                                        dzubVar = dzubVarD;
                                        cmnv cmnvVar2 = cmnvVarG2;
                                        String str7 = str3;
                                        hashSet5.clear();
                                        ctz ctzVar3 = new ctz();
                                        for (cmoa cmoaVar2 : hashSet4) {
                                            if (cmoaVar2.a() == 1) {
                                                cmny cmnyVar4 = (cmny) cmoaVar2;
                                                ctzVar3.h(cmnyVar4.b, cmnyVar4);
                                            }
                                        }
                                        this.o.H(ctzVar3);
                                        if (v(cmnvVarG, hashSet4, set)) {
                                            hashSet2 = hashSet5;
                                        } else {
                                            hashSet2 = hashSet5;
                                            hashSet2.add(cmnvVarG);
                                        }
                                        i6++;
                                        cmnv cmnvVarG3 = cmnvVar2;
                                        while (cmnvVarG3 != null) {
                                            try {
                                                if (o(cmnvVarG3) != jO) {
                                                    break;
                                                }
                                                if (!v(cmnvVarG3, hashSet4, set)) {
                                                    if (hashSet2.contains(cmnvVarG3)) {
                                                        if (this.n.a()) {
                                                            arrayList6 = arrayList;
                                                            try {
                                                                if (m(arrayList6, ctzVar, arrayList3) < i3) {
                                                                    try {
                                                                        if (!ejwk.c(cmnvVarG3.b)) {
                                                                        }
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                        ((dzuc) this.s.b()).f(dzubVar, p(arrayList6.size() + ctzVar.b(), i3), null, dzuaVar);
                                                                        throw th;
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                            }
                                                        }
                                                        arrayList3.add(cmnvVarG3);
                                                    } else {
                                                        hashSet2.add(cmnvVarG3);
                                                    }
                                                }
                                                i6++;
                                                cmnvVarG3 = g();
                                            } catch (Throwable th6) {
                                                th = th6;
                                                arrayList6 = arrayList;
                                                ((dzuc) this.s.b()).f(dzubVar, p(arrayList6.size() + ctzVar.b(), i3), null, dzuaVar);
                                                throw th;
                                            }
                                        }
                                        arrayList6 = arrayList;
                                        int iM = i3 - m(arrayList6, ctzVar, arrayList3);
                                        apub apubVar = this.n;
                                        if (apubVar.a() && iM < 0) {
                                            iM = 0;
                                        }
                                        Stream map = Collection.EL.stream(set).map(new Function() { // from class: cnsm
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj) {
                                                cqce cqceVar = cnsx.a;
                                                return ((cnrv) obj).a();
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        });
                                        int i7 = ekgb.d;
                                        Collector collector = ekcv.a;
                                        final ekgb ekgbVar = (ekgb) map.collect(collector);
                                        str = str7;
                                        Stream streamFilter = Collection.EL.stream(ekpg.b(hashSet2, hashSet4)).filter(new Predicate() { // from class: cnsn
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
                                                cqce cqceVar = cnsx.a;
                                                return !ekgbVar.contains((cmnv) obj);
                                            }
                                        }).filter(new Predicate() { // from class: cnso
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
                                                String str8 = ((cmnv) obj).b;
                                                cqce cqceVar = cnsx.a;
                                                return !ejwk.c(str8);
                                            }
                                        });
                                        cmoa cmoaVar3 = cmoaVarH2;
                                        cmnvVarG = cmnvVarG3;
                                        streamFilter.limit(iM).forEach(new Consumer() { // from class: cnsp
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Consumer
                                            /* renamed from: accept */
                                            public final void z(Object obj) {
                                                cqce cqceVar = cnsx.a;
                                                arrayList3.add((cmnv) obj);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                return Consumer$CC.$default$andThen(this, consumer);
                                            }
                                        });
                                        int iM2 = i3 - m(arrayList6, ctzVar, arrayList3);
                                        if (apubVar.a() && iM2 < 0) {
                                            iM2 = 0;
                                        }
                                        final ekgb ekgbVar2 = (ekgb) Collection.EL.stream(set).map(new Function() { // from class: cnsr
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj) {
                                                cqce cqceVar = cnsx.a;
                                                return ((cnrv) obj).b();
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        }).collect(collector);
                                        arrayList5 = arrayList2;
                                        Collection.EL.stream(ekpg.b(hashSet4, hashSet2)).filter(new Predicate() { // from class: cnsf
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
                                                cqce cqceVar = cnsx.a;
                                                return !ekgbVar2.contains((cmoa) obj);
                                            }
                                        }).limit(iM2).forEach(new Consumer() { // from class: cnsg
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Consumer
                                            /* renamed from: accept */
                                            public final void z(Object obj) {
                                                cnsx.l(arrayList6, arrayList5, ctzVar, (cmoa) obj, cmskVar);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                return Consumer$CC.$default$andThen(this, consumer);
                                            }
                                        });
                                        if (m(arrayList6, ctzVar, arrayList3) < i3) {
                                            cmoaVarH = cmoaVar3;
                                            z = true;
                                        } else {
                                            this.m.g("Bugle.Telephony.ForwardSync.SyncCursorPair.UpdatedMaxMessagesAtSameTimestamp", jO == 0 ? 0 : 1);
                                            cmoaVarH = cmoaVar3;
                                            cmnvVarG = cmnvVarG;
                                            z = false;
                                        }
                                        hashSet = hashSet2;
                                    }
                                    i4 = i3;
                                    arrayList7 = arrayList5;
                                    str3 = str;
                                    j4 = j3;
                                    dzubVarD = dzubVar;
                                    hashSet5 = hashSet;
                                }
                                arrayList5 = arrayList7;
                                j3 = jMin;
                                dzubVar = dzubVarD;
                                z = false;
                                hashSet = hashSet5;
                                str = str3;
                                i4 = i3;
                                arrayList7 = arrayList5;
                                str3 = str;
                                j4 = j3;
                                dzubVarD = dzubVar;
                                hashSet5 = hashSet;
                            } catch (Throwable th7) {
                                th = th7;
                                dzubVar = dzubVarD;
                                ((dzuc) this.s.b()).f(dzubVar, p(arrayList6.size() + ctzVar.b(), i3), null, dzuaVar);
                                throw th;
                            }
                        }
                        if (!z) {
                            break;
                        }
                        jO = Long.MIN_VALUE;
                        if (cmoaVarH == null) {
                        }
                        if (cmnvVarG == null) {
                        }
                        if (cmoaVarH != null) {
                        }
                        if (jO <= jO2) {
                        }
                        arrayList5 = arrayList7;
                        j3 = jMin;
                        dzubVar = dzubVarD;
                        z = false;
                        hashSet = hashSet5;
                        str = str3;
                        i4 = i3;
                        arrayList7 = arrayList5;
                        str3 = str;
                        j4 = j3;
                        dzubVarD = dzubVar;
                        hashSet5 = hashSet;
                    }
                    ((dzuc) this.s.b()).f(dzubVarD, p(arrayList6.size() + ctzVar.b(), i4), null, dzua.SUCCESS);
                    eieuVarK.close();
                    return j4;
                } catch (Throwable th8) {
                    th = th8;
                    dzubVar = dzubVarD;
                    dzuaVar = dzuaVar2;
                }
            } catch (Throwable th9) {
                th = th9;
                th = th;
                try {
                    eieuVarK.close();
                    throw th;
                } catch (Throwable th10) {
                    th.addSuppressed(th10);
                    throw th;
                }
            }
        } catch (Throwable th11) {
            th = th11;
            th = th;
            eieuVarK.close();
            throw th;
        }
    }

    public cnsx(Context context, aipo aipoVar, ains ainsVar, cnsz cnszVar, cmqj cmqjVar, fcsu fcsuVar, apub apubVar, Set set) {
        this.j = context;
        this.k = aipoVar;
        this.m = ainsVar;
        this.l = cnszVar;
        this.n = apubVar;
        this.s = fcsuVar;
        this.o = cmqjVar;
        int size = set.size();
        cczi ccziVar = b;
        int iIntValue = ((Integer) ccziVar.e()).intValue();
        int size2 = set.size();
        Object objE = ccziVar.e();
        if (size <= iIntValue) {
            String[] strArr = MessagesTable.a;
            brec brecVar = new brec();
            brecVar.ab(set);
            this.r = new brdv(brecVar).a(dqxp.b());
            brec brecVar2 = new brec();
            brecVar2.ab(set);
            this.d = new brdv(brecVar2).a(dqxp.b());
            this.e = String.format("%s AND %s", s(cmqjVar), q(set, "sms"));
            this.f = String.format("%s AND %s", r(cmqjVar), q(set, "mms"));
            return;
        }
        throw new ejyc(ejxq.a("Spot sync size exceeds limit: [%s] > [%s]", Integer.valueOf(size2), objE));
    }
}
