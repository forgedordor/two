package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.function.Function$CC;
import java.io.IOException;
import java.util.Queue;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzap {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsZeroKeyRecoveryHelper");
    public static final int b = ((bzas.a(3) | bzas.a(5)) | bzas.a(65)) | bzas.a(33);
    public final efwo c;
    public final bykf d;
    private final Queue e;
    private final Queue f;
    private final Queue g;
    private final ains h;
    private final fdjx i;
    private final bzdx j;
    private final cpmc k;
    private final cpqk l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzap(Queue queue, Queue queue2, Queue queue3, ains ainsVar, fdjx fdjxVar, efwo efwoVar, bykf bykfVar, bzdx bzdxVar, cpmc cpmcVar, cpqk cpqkVar) {
        queue.getClass();
        queue2.getClass();
        queue3.getClass();
        ainsVar.getClass();
        fdjxVar.getClass();
        efwoVar.getClass();
        bykfVar.getClass();
        cpmcVar.getClass();
        cpqkVar.getClass();
        this.e = queue;
        this.f = queue2;
        this.g = queue3;
        this.h = ainsVar;
        this.i = fdjxVar;
        this.c = efwoVar;
        this.d = bykfVar;
        this.j = bzdxVar;
        this.k = cpmcVar;
        this.l = cpqkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ekhx i(Queue queue) {
        ekhv ekhvVarI = ekhx.i(0);
        while (true) {
            String str = (String) queue.poll();
            if (str == null) {
                break;
            }
            ekhvVarI.c(str);
        }
        ekhx ekhxVarG = ekhvVarI.g();
        if (true != ekhxVarG.isEmpty()) {
            return ekhxVarG;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final eiju j(Queue queue, int i, int i2, fdap fdapVar) {
        return auvw.c(this.i, fcyi.a, fdjz.a, new bzam(this, queue, i, i2, fdapVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju a() {
        return j(this.e, 3, 2, new fdap() { // from class: bzaj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) throws IOException {
                final String str = (String) obj;
                str.getClass();
                botb botbVarE = botm.e();
                botbVarE.A("Cms#getConversationTableIdFromCmsId");
                botbVarE.c(botm.c.a);
                botbVarE.i(new Function() { // from class: bzai
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        botl botlVar = (botl) obj2;
                        botlVar.e(str);
                        return botlVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                dqqj dqqjVarP = botbVarE.b().p();
                try {
                    bopr boprVar = (bopr) dqqjVarP;
                    if (!boprVar.moveToFirst()) {
                        throw new RuntimeException(a.x(str, " not found in BugleDb"));
                    }
                    String strA = boprVar.h().a();
                    fczl.a(dqqjVarP, null);
                    strA.getClass();
                    return strA;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        fczl.a(dqqjVarP, th);
                        throw th2;
                    }
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju b() {
        return auvw.c(this.i, fcyi.a, fdjz.a, new bzao(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju c() {
        return j(this.g, 4, 3, new fdap() { // from class: bzal
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) throws IOException {
                final String str = (String) obj;
                str.getClass();
                bsbo bsboVarE = ParticipantsTable.e();
                bsboVarE.A("Cms#getParticipantTableIdFromCmsId");
                bsboVarE.c(ParticipantsTable.c.a);
                bsboVarE.h(new Function() { // from class: bzak
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        bsbx bsbxVar = (bsbx) obj2;
                        bsbxVar.d(str);
                        return bsbxVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                dqqj dqqjVarP = bsboVarE.b().p();
                try {
                    brzj brzjVar = (brzj) dqqjVarP;
                    if (!brzjVar.moveToFirst()) {
                        throw new RuntimeException(a.x(str, " not found in BugleDb"));
                    }
                    String strO = brzjVar.o();
                    fczl.a(dqqjVarP, null);
                    strO.getClass();
                    return strO;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        fczl.a(dqqjVarP, th);
                        throw th2;
                    }
                }
            }
        });
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:50:0x0021 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0134 -> B:25:0x00aa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x014c -> B:25:0x00aa). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        bzan bzanVar;
        Object obj;
        evrw evrwVar;
        eqmi eqmiVarA;
        Object obj2;
        String str;
        eiju eijuVarV;
        dqqj dqqjVarP;
        if (fcxyVar instanceof bzan) {
            bzanVar = (bzan) fcxyVar;
            int i = bzanVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzanVar.e = i - Integer.MIN_VALUE;
            } else {
                bzanVar = new bzan(this, fcxyVar);
            }
        }
        Object objG = bzanVar.c;
        fcyl fcylVar = fcyl.a;
        final Object obj3 = bzanVar.e;
        try {
        } catch (Exception e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleCms");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsZeroKeyRecoveryHelper", "updateZeroKeyMessagesInCms", 119, "CmsZeroKeyRecoveryHelper.kt")).t("Failed to re-encrypt and update message %s.", obj3);
        }
        if (obj3 == 0) {
            fctl.b(objG);
            ekhx ekhxVarI = i(this.f);
            if (ekhxVarI != null) {
                h(2, ekhxVarI.size());
                bnar bnarVarC = this.l.c(1);
                bnarVarC.getClass();
                evrv evrvVar = (evrv) evrw.a.createBuilder();
                evrvVar.getClass();
                evrx.b(evrvVar);
                evrvVar.a("payload");
                evrw evrwVarA = evrx.a(evrvVar);
                eqmh eqmhVar = (eqmh) eqmi.a.createBuilder();
                eqmhVar.getClass();
                eqmhVar.copyOnWrite();
                ((eqmi) eqmhVar.instance).b = true;
                eqmj.b(eqmhVar);
                eqmj.c(eqmhVar);
                eqmiVarA = eqmj.a(eqmhVar);
                ekqg ekqgVarListIterator = ekhxVarI.listIterator();
                ekqgVarListIterator.getClass();
                obj = bnarVarC;
                evrwVar = evrwVarA;
                obj2 = ekqgVarListIterator;
            }
            return fctx.a;
        }
        if (obj3 == 1) {
            String str2 = bzanVar.h;
            obj2 = bzanVar.b;
            eqmiVarA = bzanVar.g;
            evrwVar = bzanVar.f;
            obj = bzanVar.a;
            fctl.b(objG);
            str = str2;
            eijuVarV = this.k.V((eqnd) objG, evrwVar, eqmiVarA, false);
            bzanVar.a = obj;
            bzanVar.f = evrwVar;
            bzanVar.g = eqmiVarA;
            bzanVar.b = obj2;
            bzanVar.h = str;
            bzanVar.e = 2;
            if (fdxs.c(eijuVarV, bzanVar) != fcylVar) {
            }
            return fcylVar;
        }
        if (obj3 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str3 = bzanVar.h;
        obj2 = bzanVar.b;
        eqmiVarA = bzanVar.g;
        evrwVar = bzanVar.f;
        obj = bzanVar.a;
        fctl.b(objG);
        ekqg ekqgVar = (ekqg) obj2;
        if (ekqgVar.hasNext()) {
            try {
                obj3 = (String) ekqgVar.next();
                brap brapVar = (brap) dqqjVarP;
                if (!brapVar.moveToFirst()) {
                    throw new RuntimeException(a.x(obj3, " not found in BugleDb"));
                }
                String strB = brapVar.q().b();
                fczl.a(dqqjVarP, null);
                strB.getClass();
                bzdx bzdxVar = this.j;
                cprt cprtVarC = bzdxVar.c(strB, bzcf.a());
                bzcf.a();
                bzanVar.a = obj;
                bzanVar.f = evrwVar;
                bzanVar.g = eqmiVarA;
                bzanVar.b = obj2;
                bzanVar.h = obj3;
                bzanVar.e = 1;
                objG = bzdxVar.g(cprtVarC, (bnar) obj, false, bzanVar);
                str = obj3;
                if (objG != fcylVar) {
                    eijuVarV = this.k.V((eqnd) objG, evrwVar, eqmiVarA, false);
                    bzanVar.a = obj;
                    bzanVar.f = evrwVar;
                    bzanVar.g = eqmiVarA;
                    bzanVar.b = obj2;
                    bzanVar.h = str;
                    bzanVar.e = 2;
                    if (fdxs.c(eijuVarV, bzanVar) != fcylVar) {
                        ekqg ekqgVar2 = (ekqg) obj2;
                        if (ekqgVar2.hasNext()) {
                        }
                    }
                }
                return fcylVar;
            } finally {
            }
            obj3.getClass();
            brdr brdrVarD = MessagesTable.d();
            brdrVarD.A("Cms#getMessageTableIdFromCmsId");
            brdrVarD.c(MessagesTable.c.a);
            brdrVarD.h(new Function() { // from class: bzah
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj4) {
                    brec brecVar = (brec) obj4;
                    brecVar.f(obj3);
                    return brecVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            dqqjVarP = brdrVarD.b().p();
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(String str) {
        str.getClass();
        this.e.add(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(String str) {
        str.getClass();
        this.f.add(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(String str) {
        this.g.add(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(int i, int i2) {
        this.h.f("Bugle.Cms.Cloudstore.ZeroKeyFallback", i, i2);
    }
}
