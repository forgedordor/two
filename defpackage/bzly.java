package defpackage;

import io.grpc.Status;
import j$.util.DesugarCollections;
import j$.util.Optional;
import java.util.LinkedList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzly implements caar {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/batchbackup/post_processing/UploadSessionIdsWorkItemProcessor");
    private final aurx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzly(aurx aurxVar) {
        aurxVar.getClass();
        this.b = aurxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caas
    public final /* bridge */ /* synthetic */ int a(Object obj) {
        return ((bzzx) obj).c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(bzlz bzlzVar, List list, fcxy fcxyVar) throws Exception {
        bzlt bzltVar;
        if (fcxyVar instanceof bzlt) {
            bzltVar = (bzlt) fcxyVar;
            int i = bzltVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzltVar.c = i - Integer.MIN_VALUE;
            } else {
                bzltVar = new bzlt(this, fcxyVar);
            }
        }
        Object objC = bzltVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bzltVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                if (!list.isEmpty()) {
                    eqnc eqncVar = (eqnc) eqnd.a.createBuilder();
                    eqncVar.getClass();
                    eqncVar.copyOnWrite();
                    ((eqnd) eqncVar.instance).e = eqnh.a(4);
                    eqncVar.copyOnWrite();
                    ((eqnd) eqncVar.instance).k = "previous_session_ids";
                    eqnr eqnrVar = (eqnr) eqns.a.createBuilder();
                    eqnrVar.getClass();
                    DesugarCollections.unmodifiableList(((eqns) eqnrVar.instance).b).getClass();
                    eqnt eqntVar = (eqnt) eqnu.a.createBuilder();
                    eqntVar.getClass();
                    eqnv.c(eqntVar);
                    eqnv.b(fcva.aF(list, ",", null, null, null, 62), eqntVar);
                    eqnv.d(eqntVar);
                    eqnrVar.a(eqnv.a(eqntVar));
                    evsn evsnVarBuild = eqnrVar.build();
                    evsnVarBuild.getClass();
                    eqncVar.copyOnWrite();
                    eqnd eqndVar = (eqnd) eqncVar.instance;
                    eqndVar.i = (eqns) evsnVarBuild;
                    eqndVar.b |= 4;
                    evsn evsnVarBuild2 = eqncVar.build();
                    evsnVarBuild2.getClass();
                    eiju eijuVarF = ((cpmc) bzlzVar.hF().b()).f((eqnd) evsnVarBuild2, false);
                    bzltVar.c = 1;
                    objC = fdxs.c(eijuVarF, bzltVar);
                    if (objC == fcylVar) {
                        return fcylVar;
                    }
                }
                return fctx.a;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return fctx.a;
        } catch (Exception e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleCms");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/batchbackup/post_processing/UploadSessionIdsWorkItemProcessor", "createSessionIdsObject", 138, "UploadSessionIdsWorkItemProcessor.kt")).q("Failed to create Object");
            throw e;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(bzlz bzlzVar, fcxy fcxyVar) throws Throwable {
        bzlu bzluVar;
        if (fcxyVar instanceof bzlu) {
            bzluVar = (bzlu) fcxyVar;
            int i = bzluVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzluVar.c = i - Integer.MIN_VALUE;
            } else {
                bzluVar = new bzlu(this, fcxyVar);
            }
        }
        Object objC = bzluVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bzluVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                eiju eijuVarR = ((cpmc) bzlzVar.hF().b()).r("previous_session_ids");
                bzluVar.c = 1;
                objC = fdxs.c(eijuVarR, bzluVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
            }
            return Optional.of((eqnd) objC);
        } catch (fbtf e) {
            Status status = e.a;
            if (status.getCode() == Status.g.getCode()) {
                return Optional.empty();
            }
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleCms");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/batchbackup/post_processing/UploadSessionIdsWorkItemProcessor", "getServerObject", 104, "UploadSessionIdsWorkItemProcessor.kt")).D("Error when getting Object with correlation_id = %s, status = %s", "previous_session_ids", status);
            throw e;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caar
    public final /* bridge */ /* synthetic */ Object d(Object obj, cayy cayyVar, Object obj2, fcxy fcxyVar) {
        return g((bzlz) obj, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(bzlz bzlzVar, List list, String str, fcxy fcxyVar) throws Exception {
        bzlw bzlwVar;
        if (fcxyVar instanceof bzlw) {
            bzlwVar = (bzlw) fcxyVar;
            int i = bzlwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzlwVar.c = i - Integer.MIN_VALUE;
            } else {
                bzlwVar = new bzlw(this, fcxyVar);
            }
        }
        Object objC = bzlwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bzlwVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                eqnt eqntVar = (eqnt) eqnu.a.createBuilder();
                eqntVar.getClass();
                eqnv.c(eqntVar);
                eqnv.b(fcva.aF(list, ",", null, null, null, 62), eqntVar);
                eqnv.d(eqntVar);
                eqnu eqnuVarA = eqnv.a(eqntVar);
                cpmc cpmcVar = (cpmc) bzlzVar.hF().b();
                evrv evrvVar = (evrv) evrw.a.createBuilder();
                evrvVar.getClass();
                eiju eijuVarX = cpmcVar.X(str, eqnuVarA, evrx.a(evrvVar), false);
                bzlwVar.c = 1;
                objC = fdxs.c(eijuVarX, bzlwVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
            }
            return fctx.a;
        } catch (Exception e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleCms");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/batchbackup/post_processing/UploadSessionIdsWorkItemProcessor", "updateSessionIdsObject", 158, "UploadSessionIdsWorkItemProcessor.kt")).q("Failed to update payload part");
            throw e;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v10, resolved type: E */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00fb, code lost:
    
        if (e(r6, r7, r12, r0) == r1) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x010a, code lost:
    
        if (b(r6, r7, r0) == r1) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00dd A[LOOP:1: B:35:0x00cb->B:37:0x00dd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v2, types: [cmfo, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(bzlz bzlzVar, fcxy fcxyVar) throws Throwable {
        bzlx bzlxVar;
        bzlz bzlzVar2;
        List listR;
        bzlz bzlzVar3;
        boolean z;
        List list;
        Optional optional;
        LinkedList linkedList;
        if (fcxyVar instanceof bzlx) {
            bzlxVar = (bzlx) fcxyVar;
            int i = bzlxVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzlxVar.f = i - Integer.MIN_VALUE;
            } else {
                bzlxVar = new bzlx(this, fcxyVar);
            }
        }
        Object objC = bzlxVar.d;
        Object obj = fcyl.a;
        int i2 = bzlxVar.f;
        if (i2 == 0) {
            fctl.b(objC);
            bzlxVar.a = bzlzVar;
            bzlxVar.f = 1;
            objC = c(bzlzVar, bzlxVar);
            bzlzVar2 = bzlzVar;
            if (objC != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            Object obj2 = bzlxVar.a;
            fctl.b(objC);
            bzlzVar2 = obj2;
        } else {
            if (i2 != 2) {
                if (i2 != 3 && i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                return fctx.a;
            }
            z = bzlxVar.c;
            Object obj3 = bzlxVar.b;
            optional = bzlxVar.g;
            Object obj4 = bzlxVar.a;
            fctl.b(objC);
            list = obj3;
            bzlzVar3 = obj4;
            List<String> list2 = (List) objC;
            list2.getClass();
            linkedList = new LinkedList(list);
            for (String str : list2) {
                if (!list.contains(str)) {
                    linkedList.add(str);
                }
            }
            while (linkedList.size() > ((Number) aurx.c.e()).intValue()) {
                linkedList.pollFirst();
            }
            if (z) {
                bzlxVar.a = null;
                bzlxVar.g = null;
                bzlxVar.b = null;
                bzlxVar.f = 4;
            } else {
                String str2 = ((eqnd) optional.get()).c;
                str2.getClass();
                bzlxVar.a = null;
                bzlxVar.g = null;
                bzlxVar.b = null;
                bzlxVar.f = 3;
            }
        }
        Optional optional2 = (Optional) objC;
        boolean zIsPresent = optional2.isPresent();
        if (zIsPresent) {
            eqns eqnsVar = ((eqnd) optional2.get()).i;
            if (eqnsVar == null) {
                eqnsVar = eqns.a;
            }
            String str3 = ((eqnu) eqnsVar.b.get(0)).d;
            str3.getClass();
            listR = fdgn.R(str3, new char[]{','});
        } else {
            listR = fcvo.a;
        }
        eiju eijuVarH = this.b.e.get().h().h(new ejvr() { // from class: aunl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj5) {
                return ((aumq) obj5).L;
            }
        }, eoqg.a);
        bzlxVar.a = bzlzVar2;
        bzlxVar.g = optional2;
        bzlxVar.b = listR;
        bzlxVar.c = zIsPresent;
        bzlxVar.f = 2;
        Object objC2 = fdxs.c(eijuVarH, bzlxVar);
        if (objC2 != obj) {
            List list3 = listR;
            bzlzVar3 = bzlzVar2;
            z = zIsPresent;
            list = list3;
            optional = optional2;
            objC = objC2;
            List<String> list22 = (List) objC;
            list22.getClass();
            linkedList = new LinkedList(list);
            while (r13.hasNext()) {
            }
            while (linkedList.size() > ((Number) aurx.c.e()).intValue()) {
            }
            if (z) {
            }
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(bzlz bzlzVar, fcxy fcxyVar) throws Throwable {
        bzlv bzlvVar;
        if (fcxyVar instanceof bzlv) {
            bzlvVar = (bzlv) fcxyVar;
            int i = bzlvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzlvVar.c = i - Integer.MIN_VALUE;
            } else {
                bzlvVar = new bzlv(this, fcxyVar);
            }
        }
        Object obj = bzlvVar.a;
        Object obj2 = fcyl.a;
        int i2 = bzlvVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                bzlvVar.c = 1;
                if (f(bzlzVar, bzlvVar) == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
            }
        } catch (Exception e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleCms");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/batchbackup/post_processing/UploadSessionIdsWorkItemProcessor", "processCmsWorkItem", 56, "UploadSessionIdsWorkItemProcessor.kt")).q("Failed to upload previous session ids.");
        }
        return cbcw.i();
    }
}
