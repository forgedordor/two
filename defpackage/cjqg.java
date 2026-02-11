package defpackage;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cjqg extends cayv {
    public static final /* synthetic */ int a = 0;
    private static final eksp b = eksp.c("BugleTelephony");
    private static final ContentValues c;
    private final fcyh d;
    private final fdjx e;
    private final egxv f;
    private final ains g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        ContentValues contentValues = new ContentValues();
        contentValues.put("ct_cls", (Integer) 135);
        c = contentValues;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cjqg(fcyh fcyhVar, fdjx fdjxVar, egxv egxvVar, ains ainsVar) {
        fcyhVar.getClass();
        fdjxVar.getClass();
        egxvVar.getClass();
        ainsVar.getClass();
        this.d = fcyhVar;
        this.e = fdjxVar;
        this.f = egxvVar;
        this.g = ainsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("MarkRcsMessagesInTelephonyWorkerHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = cjpv.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        cjpv cjpvVar = (cjpv) evuhVar;
        cjpvVar.getClass();
        return auvw.c(this.e, fcyi.a, fdjz.a, new cjqe(this, cayyVar, cjpvVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(Uri uri, fcxy fcxyVar) throws Throwable {
        cjqf cjqfVar;
        Object obj;
        if (fcxyVar instanceof cjqf) {
            cjqfVar = (cjqf) fcxyVar;
            int i = cjqfVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cjqfVar.d = i - Integer.MIN_VALUE;
            } else {
                cjqfVar = new cjqf(this, fcxyVar);
            }
        }
        Object objC = cjqfVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cjqfVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureG = this.f.g(uri, c, null);
            cjqfVar.a = uri;
            cjqfVar.d = 1;
            objC = fdxs.c(listenableFutureG, cjqfVar);
            obj = uri;
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = cjqfVar.a;
            fctl.b(objC);
            obj = obj2;
        }
        Integer num = (Integer) objC;
        if (num == null || num.intValue() != 1) {
            ((eksl) b.j()).t("Did not mark RCS in telephony for %s", obj);
        }
        num.getClass();
        return num;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x0035 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:56:? */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x008d, code lost:
    
        if (r12 != r1) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v0, types: [cjqg] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v15, types: [eksl] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.net.Uri, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00c9 -> B:29:0x00ca). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00eb -> B:42:0x0106). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(final cjpv cjpvVar, fcxy fcxyVar) throws Exception {
        cjqc cjqcVar;
        cjpv cjpvVar2;
        ?? it;
        ?? r11;
        int iIntValue;
        Collection collection;
        boolean z;
        if (fcxyVar instanceof cjqc) {
            cjqcVar = (cjqc) fcxyVar;
            int i = cjqcVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                cjqcVar.g = i - Integer.MIN_VALUE;
            } else {
                cjqcVar = new cjqc(this, fcxyVar);
            }
        }
        Object objA = cjqcVar.e;
        fcyl fcylVar = fcyl.a;
        int i2 = cjqcVar.g;
        if (i2 == 0) {
            fctl.b(objA);
            ((eksl) b.h()).r("Marking %s RCS messages in telephony", cjpvVar.b.size());
            brdr brdrVarD = MessagesTable.d();
            brdrVarD.A("+MarkRcsMesagesInTelephonyWorkerHandler#processInner");
            brdrVarD.h(new Function() { // from class: cjpx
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
                    int i3 = cjqg.a;
                    Stream stream = Collection.EL.stream(cjpvVar.b);
                    final fdap fdapVar = new fdap() { // from class: cjpz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            int i4 = cjqg.a;
                            return bary.b((String) obj2);
                        }
                    };
                    brecVar.t((Iterable) stream.map(new Function() { // from class: cjqa
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            int i4 = cjqg.a;
                            return fdapVar.invoke(obj2);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).collect(Collectors.toCollection(new Supplier() { // from class: cjqb
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            int i4 = cjqg.a;
                            return new ArrayList();
                        }
                    })));
                    return brecVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            brdrVarD.f(new Function() { // from class: cjpy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    int i3 = cjqg.a;
                    return ((bran) obj).o;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            brdp brdpVarB = brdrVarD.b();
            fcyh fcyhVarA = eicg.a(this.d);
            cjqd cjqdVar = new cjqd(null, brdpVarB);
            cjqcVar.h = cjpvVar;
            cjqcVar.g = 1;
            objA = fdin.a(fcyhVarA, cjqdVar, cjqcVar);
        } else if (i2 == 1) {
            cjpvVar = cjqcVar.h;
            fctl.b(objA);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r11 = cjqcVar.d;
            ?? r2 = cjqcVar.c;
            it = cjqcVar.b;
            Object obj = cjqcVar.a;
            cjpvVar2 = cjqcVar.h;
            try {
                fctl.b(objA);
                r2 = r2;
                it = it;
                r11 = r11;
            } catch (Exception e) {
                e = e;
                if (e instanceof SQLiteException) {
                }
                this.g.c("Bugle.Rcs.MarkRcsInTelephony.Message.Failed.Counts");
                ((eksl) ((eksl) b.j()).g(e)).t("Failed marking RCS in telephony for %s", r2);
                iIntValue = 0;
                z = it;
                collection = r11;
                collection.add(new Integer(iIntValue));
                r11 = obj;
                it = z;
                if (it.hasNext()) {
                }
            }
            Number number = (Number) objA;
            number.intValue();
            this.g.c("Bugle.Rcs.MarkRcsInTelephony.Message.Success.Counts");
            iIntValue = number.intValue();
            z = it;
            collection = r11;
            collection.add(new Integer(iIntValue));
            r11 = obj;
            it = z;
            if (it.hasNext()) {
                r2 = (Uri) it.next();
                try {
                } catch (Exception e2) {
                    e = e2;
                    obj = r11;
                    if ((e instanceof SQLiteException) && !(e instanceof egrj) && !(e instanceof egrl)) {
                        throw e;
                    }
                    this.g.c("Bugle.Rcs.MarkRcsInTelephony.Message.Failed.Counts");
                    ((eksl) ((eksl) b.j()).g(e)).t("Failed marking RCS in telephony for %s", r2);
                    iIntValue = 0;
                    z = it;
                    collection = r11;
                    collection.add(new Integer(iIntValue));
                    r11 = obj;
                    it = z;
                    if (it.hasNext()) {
                    }
                }
                cjqcVar.h = cjpvVar2;
                cjqcVar.a = r11;
                cjqcVar.b = it;
                cjqcVar.c = r2;
                cjqcVar.d = r11;
                cjqcVar.g = 2;
                objA = k(r2, cjqcVar);
                if (objA != fcylVar) {
                    obj = r11;
                    r2 = r2;
                    it = it;
                    r11 = r11;
                    Number number2 = (Number) objA;
                    number2.intValue();
                    this.g.c("Bugle.Rcs.MarkRcsInTelephony.Message.Success.Counts");
                    iIntValue = number2.intValue();
                    z = it;
                    collection = r11;
                    collection.add(new Integer(iIntValue));
                    r11 = obj;
                    it = z;
                    if (it.hasNext()) {
                        int iH = fcva.H(r11);
                        eksp ekspVar = b;
                        ((eksl) ekspVar.h()).u("Marked %d/%d RCS messages in telephony", iH, cjpvVar2.b.size());
                        if (iH != cjpvVar2.b.size()) {
                            ((eksl) ekspVar.j()).r("Failed to mark %d RCS messages in telephony, were some messages deleted?", cjpvVar2.b.size() - iH);
                        }
                        if (iH == 0 && cjpvVar2.b.size() > 1) {
                            this.g.c("Bugle.Rcs.MarkRcsInTelephony.Batch.Failed.Counts");
                        }
                        return cbcw.i();
                    }
                }
                return fcylVar;
            }
        }
        ekgb ekgbVar = (ekgb) objA;
        ekgbVar.getClass();
        List listAe = fcva.ae(ekgbVar);
        ArrayList arrayList = new ArrayList(fcva.p(listAe, 10));
        cjpvVar2 = cjpvVar;
        it = listAe.iterator();
        r11 = arrayList;
        if (it.hasNext()) {
        }
    }
}
