package defpackage;

import java.io.Closeable;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bwql extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ bwqm d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bwql(bwqm bwqmVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = bwqmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bwql) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:17:0x0043 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:55:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d7 A[Catch: all -> 0x0043, LOOP:0: B:33:0x00d1->B:35:0x00d7, LOOP_END, TryCatch #0 {all -> 0x0043, blocks: (B:12:0x002e, B:32:0x00b5, B:33:0x00d1, B:35:0x00d7, B:36:0x00fb, B:15:0x003c, B:28:0x009e, B:30:0x00a9, B:42:0x010f, B:43:0x0116), top: B:53:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0108  */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v8 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        eieu eieuVar;
        Throwable th;
        Object objC;
        bwqm bwqmVar;
        Object obj2;
        Object objE;
        Object objF;
        ?? r2;
        fcyl fcylVar = fcyl.a;
        ?? r4 = this.c;
        try {
            if (r4 == 0) {
                fctl.b(obj);
                bwqm bwqmVar2 = this.d;
                if (!eicg.b(u())) {
                    throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                }
                eieu eieuVarH = eiiy.h("E2eeInfoDataSource#loadData");
                try {
                    ekrw ekrwVarE = bwqm.a.e();
                    ekrwVarE.X(eksq.a, "BugleE2eeEtouffee");
                    ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/info/E2eeInfoDataSource$loadData$1", "invokeSuspend", 92, "E2eeInfoDataSource.kt")).q("E2eeInfoDataSource#loadData");
                    bvut bvutVar = (bvut) bwqmVar2.e.b();
                    aubq aubqVar = bwqmVar2.g.f;
                    if (aubqVar == null) {
                        aubqVar = aubq.a;
                    }
                    eiju eijuVarE = bvutVar.e(aubqVar.d);
                    eijuVarE.getClass();
                    this.a = bwqmVar2;
                    this.b = eieuVarH;
                    this.c = 1;
                    objC = fdxs.c(eijuVarE, this);
                    if (objC != fcylVar) {
                        bwqmVar = bwqmVar2;
                        obj2 = eieuVarH;
                    }
                    return fcylVar;
                } catch (Throwable th2) {
                    th = th2;
                    eieuVar = eieuVarH;
                    throw th;
                }
            }
            if (r4 != 1) {
                if (r4 != 2) {
                    r2 = (Closeable) this.a;
                    try {
                        fctl.b(obj);
                        objF = obj;
                        r2 = r2;
                        egyh egyhVar = (egyh) objF;
                        fczl.a(r2, null);
                        return egyhVar;
                    } catch (Throwable th3) {
                        th = th3;
                        r4 = r2;
                        th = th;
                        eieuVar = r4;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            fczl.a(eieuVar, th);
                            throw th4;
                        }
                    }
                }
                obj2 = this.b;
                bwqm bwqmVar3 = (bwqm) this.a;
                fctl.b(obj);
                bwqmVar = bwqmVar3;
                objE = obj;
                List<aubq> list = (List) objE;
                ekrg ekrgVar = bwqm.a;
                ekrw ekrwVarE2 = ekrgVar.e();
                ekrz ekrzVar = eksq.a;
                ekrwVarE2.X(ekrzVar, "BugleE2eeEtouffee");
                ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/info/E2eeInfoDataSource", "logFetchedChatEndpoints", 104, "E2eeInfoDataSource.kt")).q("E2eeInfoDataSource#loadData");
                for (aubq aubqVar2 : list) {
                    ekrw ekrwVarE3 = ekrgVar.e();
                    ekrwVarE3.X(ekrzVar, "BugleE2eeEtouffee");
                    ekrd ekrdVar = (ekrd) ekrwVarE3;
                    ekrdVar.X(cqnc.I, aubqVar2.d);
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/info/E2eeInfoDataSource", "logFetchedChatEndpoints", 109, "E2eeInfoDataSource.kt")).q("E2eeInfoDataSource#loadData fetched chat endpoint.");
                }
                this.a = obj2;
                this.b = null;
                this.c = 3;
                objF = bwqmVar.f(list, this);
                if (objF != fcylVar) {
                    r2 = obj2;
                    egyh egyhVar2 = (egyh) objF;
                    fczl.a(r2, null);
                    return egyhVar2;
                }
                return fcylVar;
            }
            obj2 = this.b;
            bwqm bwqmVar4 = (bwqm) this.a;
            fctl.b(obj);
            bwqmVar = bwqmVar4;
            objC = obj;
            Boolean bool = (Boolean) objC;
            bool.getClass();
            if (!bool.booleanValue()) {
                throw new IllegalStateException("E2EE is not provisioned when trying to load E2eeInfo");
            }
            this.a = bwqmVar;
            this.b = obj2;
            this.c = 2;
            objE = bwqmVar.e(this);
            if (objE != fcylVar) {
                List<aubq> list2 = (List) objE;
                ekrg ekrgVar2 = bwqm.a;
                ekrw ekrwVarE22 = ekrgVar2.e();
                ekrz ekrzVar2 = eksq.a;
                ekrwVarE22.X(ekrzVar2, "BugleE2eeEtouffee");
                ((ekrd) ekrwVarE22.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/info/E2eeInfoDataSource", "logFetchedChatEndpoints", 104, "E2eeInfoDataSource.kt")).q("E2eeInfoDataSource#loadData");
                while (r9.hasNext()) {
                }
                this.a = obj2;
                this.b = null;
                this.c = 3;
                objF = bwqmVar.f(list2, this);
                if (objF != fcylVar) {
                }
            }
            return fcylVar;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bwql(this.d, fcxyVar);
    }
}
