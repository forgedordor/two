package defpackage;

import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class coaw implements cnyi {
    public final fcsu a;
    public final cogw b;
    public final fcyh c;
    public boolean d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;
    private final fcsu k;
    private final fdjx l;
    private final cnvv m;
    private final fcsu n;
    private final fcsu o;
    private final cqce p;
    private final ekrg q;
    private final fdue r;
    private final List s;
    private final feav t;
    private final coaf u;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public coaw(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, cogw cogwVar, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcyh fcyhVar, fdjx fdjxVar, cnvv cnvvVar, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12) throws IOException {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        cogwVar.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcyhVar.getClass();
        fdjxVar.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        fcsuVar11.getClass();
        fcsuVar12.getClass();
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.a = fcsuVar4;
        this.b = cogwVar;
        this.h = fcsuVar5;
        this.i = fcsuVar6;
        this.j = fcsuVar7;
        this.k = fcsuVar8;
        this.c = fcyhVar;
        this.l = fdjxVar;
        this.m = cnvvVar;
        this.n = fcsuVar9;
        this.o = fcsuVar12;
        this.p = cqce.g("Bugle", "MergingForwardSyncWorkOrganizer");
        this.q = ekrg.c("com/google/android/apps/messaging/shared/telephony/forwardsync/workorganizer/MergingForwardSyncWorkOrganizer");
        eieu eieuVarH = eiiy.h("MergingForwardSyncWorkOrganizer::init");
        try {
            auvw.k(fdjxVar, null, null, new cnzt(this, null), 3);
            fczl.a(eieuVarH, null);
            this.r = fdun.d(0, 100, 2);
            this.s = new ArrayList();
            this.t = new feaz();
            this.u = new coaf(fcsuVar11, this);
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final fcti w(Collection collection) {
        Object objB = this.e.b();
        objB.getClass();
        cnyz cnyzVar = (cnyz) fcva.U(collection, (Comparator) objB);
        List listAq = fcva.aq(collection);
        fdcm.f(listAq);
        listAq.remove(cnyzVar);
        return new fcti(cnyzVar, listAq);
    }

    /* JADX DEBUG: Class process forced to load method for inline: coay.d(cqds, cnyz):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void x(String str, cnyz cnyzVar) {
        cqbd cqbdVarC = this.p.c();
        cqbdVarC.I(str);
        coay.c(cqbdVarC, cnyzVar, "syncId");
        cqbdVarC.A("syncParams", coay.a(cnyzVar));
        cqbdVarC.r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean y(cnyx cnyxVar, cnyy cnyyVar) {
        cnyx cnyxVar2 = cnyyVar.c;
        if (cnyxVar2 == null) {
            cnyxVar2 = cnyx.a;
        }
        if (!fdbq.f(cnyxVar, cnyxVar2)) {
            return false;
        }
        ekrg ekrgVar = this.q;
        ((ekrd) ekrgVar.j().h("com/google/android/apps/messaging/shared/telephony/forwardsync/workorganizer/MergingForwardSyncWorkOrganizer", "noChangeAfterRetry", 609, "MergingForwardSyncWorkOrganizer.kt")).q("Detected the same out-of-sync messages after retrying sync");
        ((ekrd) ekrgVar.h().h("com/google/android/apps/messaging/shared/telephony/forwardsync/workorganizer/MergingForwardSyncWorkOrganizer", "noChangeAfterRetry", 612, "MergingForwardSyncWorkOrganizer.kt")).u("Telephony message count: [%d], Bugle message count: [%d]", cnyxVar.b, cnyxVar.c);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean z(cnxt cnxtVar) {
        return !fcva.g(cnxu.a, cnxu.b).contains(cnxtVar.a) || cnxtVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v13, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x02f4, code lost:
    
        if (a(r2, r0, r3) != r4) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0319, code lost:
    
        if (r2.a(r0, r5, r3) == r4) goto L103;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0297 A[PHI: r0 r5 r6
      0x0297: PHI (r0v24 cobx) = (r0v18 cobx), (r0v21 cobx), (r0v26 cobx) binds: [B:57:0x01d9, B:83:0x0295, B:15:0x0053] A[DONT_GENERATE, DONT_INLINE]
      0x0297: PHI (r5v49 cnyz) = (r5v44 cnyz), (r5v47 cnyz), (r5v50 cnyz) binds: [B:57:0x01d9, B:83:0x0295, B:15:0x0053] A[DONT_GENERATE, DONT_INLINE]
      0x0297: PHI (r6v8 enqq) = (r6v4 enqq), (r6v6 enqq), (r6v9 enqq) binds: [B:57:0x01d9, B:83:0x0295, B:15:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02fc  */
    @Override // defpackage.cnyi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(cnyz cnyzVar, enqq enqqVar, fcxy fcxyVar) throws Throwable {
        cnzv cnzvVar;
        cnyz cnyzVarC;
        feav feavVar;
        cnyz cnyzVar2;
        feav feavVar2;
        enqq enqqVar2;
        feav feavVar3;
        Object objB;
        feav feavVar4;
        final cnyz cnyzVar3;
        coby cobyVar;
        final cobx cobxVarB;
        cnyz cnyzVar4;
        cobx cobxVar;
        cnza cnzaVar;
        UUID uuidC;
        Object objFO;
        cnyz cnyzVar5;
        enqq enqqVar3;
        evqs evqsVar;
        cnxc cnxcVar;
        enqq enqqVar4;
        cnyz cnyzVar6;
        enqq enqqVar5;
        enqq enqqVar6 = enqqVar;
        if (fcxyVar instanceof cnzv) {
            cnzvVar = (cnzv) fcxyVar;
            int i = cnzvVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnzvVar.f = i - Integer.MIN_VALUE;
            } else {
                cnzvVar = new cnzv(this, fcxyVar);
            }
        }
        Object objC = cnzvVar.d;
        Object obj = fcyl.a;
        switch (cnzvVar.f) {
            case 0:
                fctl.b(objC);
                cnyu cnyuVar = (cnyu) cnyzVar.toBuilder();
                cnyuVar.getClass();
                Instant instantF = this.b.f();
                instantF.getClass();
                evvp evvpVarB = evxd.b(instantF);
                cnyuVar.copyOnWrite();
                cnyz cnyzVar7 = (cnyz) cnyuVar.instance;
                cnyzVar7.g = evvpVarB;
                cnyzVar7.b |= 1;
                cnyzVarC = cnzi.c(cnyuVar);
                cnzvVar.g = enqqVar6;
                cnzvVar.h = cnyzVarC;
                cnzvVar.f = 1;
                cqbd cqbdVarC = this.p.c();
                cqbdVarC.I("New sync request received.");
                coay.c(cqbdVarC, cnyzVarC, "syncId");
                cqbdVarC.A("syncReason", enqqVar6.name());
                cqbdVarC.r();
                cnut cnutVar = (cnut) this.h.b();
                evqs evqsVar2 = cnyzVarC.e;
                evqsVar2.getClass();
                UUID uuidC2 = cobs.c(evqsVar2);
                boolean zE = cobt.e(cnyzVarC);
                boolean z = false;
                if (cnyzVarC.c == 3 && ((cnyn) cnyzVarC.d).b) {
                    z = true;
                }
                int i2 = ekgb.d;
                cnutVar.a.b(uuidC2, ekoe.a, cnut.a(enqqVar6, 4, zE, z));
                Object objFO2 = this.r.fO(new cnvi(cnyzVarC, enqqVar6), cnzvVar);
                if (objFO2 != obj) {
                    objFO2 = fctx.a;
                }
                if (objFO2 != obj) {
                    feavVar = this.t;
                    cnzvVar.g = enqqVar6;
                    cnzvVar.h = cnyzVarC;
                    cnzvVar.a = feavVar;
                    cnzvVar.f = 2;
                    if (feavVar.b(cnzvVar) != obj) {
                        cnyzVar2 = cnyzVarC;
                        feavVar2 = feavVar;
                        enqqVar2 = enqqVar6;
                        try {
                            coby cobyVar2 = (coby) this.f.b();
                            coaf coafVar = this.u;
                            cnzvVar.g = enqqVar2;
                            cnzvVar.h = cnyzVar2;
                            cnzvVar.a = feavVar2;
                            cnzvVar.b = cnyzVar2;
                            cnzvVar.c = cobyVar2;
                            cnzvVar.f = 3;
                            objB = coafVar.b(cnzvVar);
                            if (objB != obj) {
                                feavVar4 = feavVar2;
                                objC = objB;
                                cnyzVar3 = cnyzVar2;
                                cobyVar = cobyVar2;
                                evtg evtgVar = ((cnza) objC).c;
                                evtgVar.getClass();
                                cobxVarB = cobyVar.b(cnyzVar2, evtgVar);
                                coaf coafVar2 = this.u;
                                fdap fdapVar = new fdap() { // from class: cnzk
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdap
                                    public final Object invoke(Object obj2) {
                                        cnze cnzeVar = (cnze) obj2;
                                        cnzeVar.getClass();
                                        cobx cobxVar2 = cobxVarB;
                                        if (cobxVar2 != null) {
                                            cnzeVar.e();
                                            cnzeVar.d();
                                            cnzeVar.e();
                                            cnzeVar.c(cobxVar2.a);
                                        } else {
                                            cnyz cnyzVar8 = cnyzVar3;
                                            cnzeVar.e();
                                            cnyzVar8.getClass();
                                            cnyl cnylVar = cnzeVar.a;
                                            cnylVar.copyOnWrite();
                                            cnza cnzaVar2 = (cnza) cnylVar.instance;
                                            cnza cnzaVar3 = cnza.a;
                                            cnzaVar2.a();
                                            cnzaVar2.c.add(cnyzVar8);
                                        }
                                        return fctx.a;
                                    }
                                };
                                cnzvVar.g = enqqVar2;
                                cnzvVar.h = cnyzVar3;
                                cnzvVar.a = feavVar4;
                                cnzvVar.b = cobxVarB;
                                cnzvVar.c = null;
                                cnzvVar.f = 4;
                                objC = coafVar2.c(fdapVar, cnzvVar);
                                if (objC != obj) {
                                    feavVar3 = feavVar4;
                                    cnyzVar4 = cnyzVar3;
                                    fcti fctiVar = new fcti(cobxVarB, (cnza) objC);
                                    feavVar3.d();
                                    cobxVar = (cobx) fctiVar.a;
                                    cnzaVar = (cnza) fctiVar.b;
                                    if (cobxVar != null) {
                                        Collection collection = cobxVar.a;
                                        ArrayList arrayList = new ArrayList(fcva.p(collection, 10));
                                        Iterator it = collection.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(((cnyz) it.next()).e);
                                        }
                                        if (!arrayList.contains(cnyzVar4.e)) {
                                            cnyzVar5 = cnyzVar4;
                                            enqqVar3 = enqqVar2;
                                            if (cobxVar != null) {
                                                evqs evqsVar3 = cnyzVar5.e;
                                                evqsVar3.getClass();
                                                UUID uuidC3 = cobs.c(evqsVar3);
                                                cnzvVar.g = enqqVar3;
                                                cnzvVar.h = cnyzVar5;
                                                cnzvVar.a = cobxVar;
                                                cnzvVar.b = null;
                                                cnzvVar.f = 7;
                                                if (p(cobxVar, uuidC3, cnzvVar) != obj) {
                                                    enqqVar4 = cobxVar.c;
                                                    if (enqqVar4 != null) {
                                                        cnyu cnyuVar2 = (cnyu) cnyz.a.createBuilder();
                                                        cnyuVar2.getClass();
                                                        UUID uuidRandomUUID = UUID.randomUUID();
                                                        uuidRandomUUID.getClass();
                                                        cnzi.g(cobs.a(uuidRandomUUID), cnyuVar2);
                                                        cnym cnymVar = (cnym) cnyn.a.createBuilder();
                                                        cnymVar.getClass();
                                                        cnzi.d(cnzf.a(cnymVar), cnyuVar2);
                                                        cnyz cnyzVarC2 = cnzi.c(cnyuVar2);
                                                        cnzvVar.g = enqqVar3;
                                                        cnzvVar.h = cnyzVar5;
                                                        cnzvVar.a = enqqVar4;
                                                        cnzvVar.f = 8;
                                                        break;
                                                    }
                                                    cnyzVar6 = cnyzVar5;
                                                    enqqVar5 = enqqVar3;
                                                    if (!this.d) {
                                                        this.p.p("Sync was merged but no sync is in progress. Starting sync engine.");
                                                        cnxc cnxcVar2 = (cnxc) this.a.b();
                                                        cnzvVar.g = null;
                                                        cnzvVar.h = null;
                                                        cnzvVar.a = null;
                                                        cnzvVar.f = 9;
                                                        break;
                                                    }
                                                }
                                            }
                                            return fctx.a;
                                        }
                                    }
                                    int size = cnzaVar.c.size();
                                    if (1 != (cnzaVar.b & 1)) {
                                        cnzaVar = null;
                                    }
                                    if (cnzaVar != null) {
                                        cnyk cnykVar = cnzaVar.d;
                                        if (cnykVar == null) {
                                            cnykVar = cnyk.a;
                                        }
                                        if (cnykVar != null) {
                                            cnyz cnyzVar8 = cnykVar.c;
                                            if (cnyzVar8 == null) {
                                                cnyzVar8 = cnyz.a;
                                            }
                                            if (cnyzVar8 != null && (evqsVar = cnyzVar8.e) != null) {
                                                uuidC = cobs.c(evqsVar);
                                            }
                                            cnzvVar.g = enqqVar2;
                                            cnzvVar.h = cnyzVar4;
                                            cnzvVar.a = cobxVar;
                                            cnzvVar.b = null;
                                            cnzvVar.f = 5;
                                            cqbd cqbdVarC2 = this.p.c();
                                            cqbdVarC2.I("New sync request added.");
                                            coay.c(cqbdVarC2, cnyzVar4, "syncId");
                                            cqbdVarC2.r();
                                            cnvb cnvbVar = (cnvb) this.k.b();
                                            evqs evqsVar4 = cnyzVar4.e;
                                            evqsVar4.getClass();
                                            UUID uuidC4 = cobs.c(evqsVar4);
                                            enpx enpxVar = (enpx) enpy.a.createBuilder();
                                            enpxVar.copyOnWrite();
                                            enpy enpyVar = (enpy) enpxVar.instance;
                                            enpyVar.b = 2 | enpyVar.b;
                                            enpyVar.d = size;
                                            if (uuidC != null) {
                                                evqs evqsVarA = cnru.a(uuidC);
                                                enpxVar.copyOnWrite();
                                                enpy enpyVar2 = (enpy) enpxVar.instance;
                                                enpyVar2.b |= 1;
                                                enpyVar2.c = evqsVarA;
                                            }
                                            cnuj cnujVar = cnvbVar.a;
                                            int i3 = ekgb.d;
                                            cnujVar.b(uuidC4, ekoe.a, (enpy) enpxVar.build());
                                            objFO = this.r.fO(new cnvd(cnyzVar4), cnzvVar);
                                            if (objFO != fcyl.a) {
                                                objFO = fctx.a;
                                            }
                                            if (objFO != obj) {
                                                cnyzVar5 = cnyzVar4;
                                                enqqVar3 = enqqVar2;
                                                cnxcVar = (cnxc) this.a.b();
                                                cnzvVar.g = enqqVar3;
                                                cnzvVar.h = cnyzVar5;
                                                cnzvVar.a = cobxVar;
                                                cnzvVar.f = 6;
                                                if (cnxcVar.a(cnyzVar5, enqqVar3, cnzvVar) != obj) {
                                                    if (cobxVar != null) {
                                                    }
                                                    return fctx.a;
                                                }
                                            }
                                        }
                                    }
                                    uuidC = null;
                                    cnzvVar.g = enqqVar2;
                                    cnzvVar.h = cnyzVar4;
                                    cnzvVar.a = cobxVar;
                                    cnzvVar.b = null;
                                    cnzvVar.f = 5;
                                    cqbd cqbdVarC22 = this.p.c();
                                    cqbdVarC22.I("New sync request added.");
                                    coay.c(cqbdVarC22, cnyzVar4, "syncId");
                                    cqbdVarC22.r();
                                    cnvb cnvbVar2 = (cnvb) this.k.b();
                                    evqs evqsVar42 = cnyzVar4.e;
                                    evqsVar42.getClass();
                                    UUID uuidC42 = cobs.c(evqsVar42);
                                    enpx enpxVar2 = (enpx) enpy.a.createBuilder();
                                    enpxVar2.copyOnWrite();
                                    enpy enpyVar3 = (enpy) enpxVar2.instance;
                                    enpyVar3.b = 2 | enpyVar3.b;
                                    enpyVar3.d = size;
                                    if (uuidC != null) {
                                    }
                                    cnuj cnujVar2 = cnvbVar2.a;
                                    int i32 = ekgb.d;
                                    cnujVar2.b(uuidC42, ekoe.a, (enpy) enpxVar2.build());
                                    objFO = this.r.fO(new cnvd(cnyzVar4), cnzvVar);
                                    if (objFO != fcyl.a) {
                                    }
                                    if (objFO != obj) {
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            feavVar3 = feavVar2;
                            feavVar3.d();
                            throw th;
                        }
                    }
                }
                return obj;
            case 1:
                cnyz cnyzVar9 = cnzvVar.h;
                enqq enqqVar7 = cnzvVar.g;
                fctl.b(objC);
                cnyzVarC = cnyzVar9;
                enqqVar6 = enqqVar7;
                feavVar = this.t;
                cnzvVar.g = enqqVar6;
                cnzvVar.h = cnyzVarC;
                cnzvVar.a = feavVar;
                cnzvVar.f = 2;
                if (feavVar.b(cnzvVar) != obj) {
                }
                return obj;
            case 2:
                feav feavVar5 = (feav) cnzvVar.a;
                cnyzVar2 = cnzvVar.h;
                enqq enqqVar8 = cnzvVar.g;
                fctl.b(objC);
                feavVar2 = feavVar5;
                enqqVar2 = enqqVar8;
                coby cobyVar22 = (coby) this.f.b();
                coaf coafVar3 = this.u;
                cnzvVar.g = enqqVar2;
                cnzvVar.h = cnyzVar2;
                cnzvVar.a = feavVar2;
                cnzvVar.b = cnyzVar2;
                cnzvVar.c = cobyVar22;
                cnzvVar.f = 3;
                objB = coafVar3.b(cnzvVar);
                if (objB != obj) {
                }
                return obj;
            case 3:
                Object obj2 = cnzvVar.c;
                cnyzVar2 = (cnyz) cnzvVar.b;
                feavVar4 = (feav) cnzvVar.a;
                cnyzVar3 = cnzvVar.h;
                enqqVar2 = cnzvVar.g;
                try {
                    fctl.b(objC);
                    cobyVar = obj2;
                    evtg evtgVar2 = ((cnza) objC).c;
                    evtgVar2.getClass();
                    cobxVarB = cobyVar.b(cnyzVar2, evtgVar2);
                    coaf coafVar22 = this.u;
                    fdap fdapVar2 = new fdap() { // from class: cnzk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj22) {
                            cnze cnzeVar = (cnze) obj22;
                            cnzeVar.getClass();
                            cobx cobxVar2 = cobxVarB;
                            if (cobxVar2 != null) {
                                cnzeVar.e();
                                cnzeVar.d();
                                cnzeVar.e();
                                cnzeVar.c(cobxVar2.a);
                            } else {
                                cnyz cnyzVar82 = cnyzVar3;
                                cnzeVar.e();
                                cnyzVar82.getClass();
                                cnyl cnylVar = cnzeVar.a;
                                cnylVar.copyOnWrite();
                                cnza cnzaVar2 = (cnza) cnylVar.instance;
                                cnza cnzaVar3 = cnza.a;
                                cnzaVar2.a();
                                cnzaVar2.c.add(cnyzVar82);
                            }
                            return fctx.a;
                        }
                    };
                    cnzvVar.g = enqqVar2;
                    cnzvVar.h = cnyzVar3;
                    cnzvVar.a = feavVar4;
                    cnzvVar.b = cobxVarB;
                    cnzvVar.c = null;
                    cnzvVar.f = 4;
                    objC = coafVar22.c(fdapVar2, cnzvVar);
                    if (objC != obj) {
                    }
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    feavVar3 = feavVar4;
                    feavVar3.d();
                    throw th;
                }
            case 4:
                cobxVarB = (cobx) cnzvVar.b;
                feavVar3 = (feav) cnzvVar.a;
                cnyzVar4 = cnzvVar.h;
                enqq enqqVar9 = cnzvVar.g;
                try {
                    fctl.b(objC);
                    enqqVar2 = enqqVar9;
                    fcti fctiVar2 = new fcti(cobxVarB, (cnza) objC);
                    feavVar3.d();
                    cobxVar = (cobx) fctiVar2.a;
                    cnzaVar = (cnza) fctiVar2.b;
                    if (cobxVar != null) {
                    }
                    int size2 = cnzaVar.c.size();
                    if (1 != (cnzaVar.b & 1)) {
                    }
                    if (cnzaVar != null) {
                    }
                    uuidC = null;
                    cnzvVar.g = enqqVar2;
                    cnzvVar.h = cnyzVar4;
                    cnzvVar.a = cobxVar;
                    cnzvVar.b = null;
                    cnzvVar.f = 5;
                    cqbd cqbdVarC222 = this.p.c();
                    cqbdVarC222.I("New sync request added.");
                    coay.c(cqbdVarC222, cnyzVar4, "syncId");
                    cqbdVarC222.r();
                    cnvb cnvbVar22 = (cnvb) this.k.b();
                    evqs evqsVar422 = cnyzVar4.e;
                    evqsVar422.getClass();
                    UUID uuidC422 = cobs.c(evqsVar422);
                    enpx enpxVar22 = (enpx) enpy.a.createBuilder();
                    enpxVar22.copyOnWrite();
                    enpy enpyVar32 = (enpy) enpxVar22.instance;
                    enpyVar32.b = 2 | enpyVar32.b;
                    enpyVar32.d = size2;
                    if (uuidC != null) {
                    }
                    cnuj cnujVar22 = cnvbVar22.a;
                    int i322 = ekgb.d;
                    cnujVar22.b(uuidC422, ekoe.a, (enpy) enpxVar22.build());
                    objFO = this.r.fO(new cnvd(cnyzVar4), cnzvVar);
                    if (objFO != fcyl.a) {
                    }
                    if (objFO != obj) {
                    }
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    feavVar3.d();
                    throw th;
                }
            case 5:
                cobxVar = (cobx) cnzvVar.a;
                cnyzVar5 = cnzvVar.h;
                enqqVar3 = cnzvVar.g;
                fctl.b(objC);
                cnxcVar = (cnxc) this.a.b();
                cnzvVar.g = enqqVar3;
                cnzvVar.h = cnyzVar5;
                cnzvVar.a = cobxVar;
                cnzvVar.f = 6;
                if (cnxcVar.a(cnyzVar5, enqqVar3, cnzvVar) != obj) {
                }
                return obj;
            case 6:
                cobxVar = (cobx) cnzvVar.a;
                cnyzVar5 = cnzvVar.h;
                enqqVar3 = cnzvVar.g;
                fctl.b(objC);
                if (cobxVar != null) {
                }
                return fctx.a;
            case 7:
                cobxVar = (cobx) cnzvVar.a;
                cnyzVar5 = cnzvVar.h;
                enqqVar3 = cnzvVar.g;
                fctl.b(objC);
                enqqVar4 = cobxVar.c;
                if (enqqVar4 != null) {
                }
                cnyzVar6 = cnyzVar5;
                enqqVar5 = enqqVar3;
                if (!this.d) {
                }
                return fctx.a;
            case 8:
                cnyzVar6 = cnzvVar.h;
                enqqVar5 = cnzvVar.g;
                fctl.b(objC);
                if (!this.d) {
                }
                return fctx.a;
            case 9:
                fctl.b(objC);
                return fctx.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: cnzj.a(cnyv):cnyy */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:306:0x0936) to fix multi-entry loop: BACK_EDGE: B:306:0x0936 -> B:299:0x092a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:339:0x0028 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:381:0x092a */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x092a, code lost:
    
        r5 = r6;
        r9 = r7;
        r6 = r10;
        r4 = r15;
        r7 = r21;
        r10 = r26;
        r15 = r13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:280:0x082a, B:288:0x08bd], limit reached: 394 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0375 A[Catch: all -> 0x03e6, TryCatch #7 {all -> 0x03e6, blocks: (B:101:0x0368, B:103:0x0375, B:105:0x037f, B:104:0x037b), top: B:352:0x0368 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x037b A[Catch: all -> 0x03e6, TryCatch #7 {all -> 0x03e6, blocks: (B:101:0x0368, B:103:0x0375, B:105:0x037f, B:104:0x037b), top: B:352:0x0368 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0402 A[Catch: all -> 0x0220, TryCatch #0 {all -> 0x0220, blocks: (B:298:0x091b, B:73:0x0298, B:75:0x029c, B:77:0x02b0, B:79:0x02d2, B:80:0x02d4, B:82:0x02e6, B:83:0x02e8, B:86:0x02fb, B:88:0x0308, B:89:0x030a, B:91:0x0312, B:93:0x031a, B:94:0x031c, B:96:0x032a, B:98:0x0331, B:126:0x03f8, B:128:0x0402, B:130:0x040a, B:132:0x0419, B:133:0x041b, B:135:0x0427, B:137:0x042b, B:138:0x042d, B:139:0x0447, B:141:0x044d, B:143:0x045a, B:145:0x0461, B:144:0x045f, B:146:0x046d, B:148:0x047c, B:149:0x047e, B:196:0x0574, B:198:0x0587, B:199:0x0589, B:291:0x08c7, B:304:0x0932, B:305:0x0935, B:311:0x0947, B:312:0x094a, B:324:0x0960, B:325:0x0963, B:150:0x048f, B:152:0x0498, B:153:0x049a, B:158:0x04aa, B:160:0x04b0, B:161:0x04b2, B:162:0x04d2, B:163:0x04d3, B:165:0x04d7, B:166:0x04d9, B:168:0x04de, B:170:0x04e5, B:172:0x04e9, B:173:0x04eb, B:175:0x04f8, B:177:0x0502, B:179:0x0506, B:180:0x0508, B:192:0x0558, B:194:0x0564, B:195:0x0566, B:181:0x0519, B:183:0x051f, B:184:0x0521, B:187:0x052f, B:189:0x0535, B:190:0x0537, B:191:0x0557, B:169:0x04e3, B:174:0x04f3, B:123:0x03ee, B:124:0x03f1, B:97:0x032f, B:326:0x0964, B:18:0x0085, B:21:0x00b1, B:44:0x01d7, B:72:0x027c, B:331:0x097c, B:332:0x097f, B:55:0x0219, B:60:0x022c, B:322:0x095e), top: B:339:0x0028, inners: #21 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0419 A[Catch: all -> 0x0220, TryCatch #0 {all -> 0x0220, blocks: (B:298:0x091b, B:73:0x0298, B:75:0x029c, B:77:0x02b0, B:79:0x02d2, B:80:0x02d4, B:82:0x02e6, B:83:0x02e8, B:86:0x02fb, B:88:0x0308, B:89:0x030a, B:91:0x0312, B:93:0x031a, B:94:0x031c, B:96:0x032a, B:98:0x0331, B:126:0x03f8, B:128:0x0402, B:130:0x040a, B:132:0x0419, B:133:0x041b, B:135:0x0427, B:137:0x042b, B:138:0x042d, B:139:0x0447, B:141:0x044d, B:143:0x045a, B:145:0x0461, B:144:0x045f, B:146:0x046d, B:148:0x047c, B:149:0x047e, B:196:0x0574, B:198:0x0587, B:199:0x0589, B:291:0x08c7, B:304:0x0932, B:305:0x0935, B:311:0x0947, B:312:0x094a, B:324:0x0960, B:325:0x0963, B:150:0x048f, B:152:0x0498, B:153:0x049a, B:158:0x04aa, B:160:0x04b0, B:161:0x04b2, B:162:0x04d2, B:163:0x04d3, B:165:0x04d7, B:166:0x04d9, B:168:0x04de, B:170:0x04e5, B:172:0x04e9, B:173:0x04eb, B:175:0x04f8, B:177:0x0502, B:179:0x0506, B:180:0x0508, B:192:0x0558, B:194:0x0564, B:195:0x0566, B:181:0x0519, B:183:0x051f, B:184:0x0521, B:187:0x052f, B:189:0x0535, B:190:0x0537, B:191:0x0557, B:169:0x04e3, B:174:0x04f3, B:123:0x03ee, B:124:0x03f1, B:97:0x032f, B:326:0x0964, B:18:0x0085, B:21:0x00b1, B:44:0x01d7, B:72:0x027c, B:331:0x097c, B:332:0x097f, B:55:0x0219, B:60:0x022c, B:322:0x095e), top: B:339:0x0028, inners: #21 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0427 A[Catch: all -> 0x0220, TryCatch #0 {all -> 0x0220, blocks: (B:298:0x091b, B:73:0x0298, B:75:0x029c, B:77:0x02b0, B:79:0x02d2, B:80:0x02d4, B:82:0x02e6, B:83:0x02e8, B:86:0x02fb, B:88:0x0308, B:89:0x030a, B:91:0x0312, B:93:0x031a, B:94:0x031c, B:96:0x032a, B:98:0x0331, B:126:0x03f8, B:128:0x0402, B:130:0x040a, B:132:0x0419, B:133:0x041b, B:135:0x0427, B:137:0x042b, B:138:0x042d, B:139:0x0447, B:141:0x044d, B:143:0x045a, B:145:0x0461, B:144:0x045f, B:146:0x046d, B:148:0x047c, B:149:0x047e, B:196:0x0574, B:198:0x0587, B:199:0x0589, B:291:0x08c7, B:304:0x0932, B:305:0x0935, B:311:0x0947, B:312:0x094a, B:324:0x0960, B:325:0x0963, B:150:0x048f, B:152:0x0498, B:153:0x049a, B:158:0x04aa, B:160:0x04b0, B:161:0x04b2, B:162:0x04d2, B:163:0x04d3, B:165:0x04d7, B:166:0x04d9, B:168:0x04de, B:170:0x04e5, B:172:0x04e9, B:173:0x04eb, B:175:0x04f8, B:177:0x0502, B:179:0x0506, B:180:0x0508, B:192:0x0558, B:194:0x0564, B:195:0x0566, B:181:0x0519, B:183:0x051f, B:184:0x0521, B:187:0x052f, B:189:0x0535, B:190:0x0537, B:191:0x0557, B:169:0x04e3, B:174:0x04f3, B:123:0x03ee, B:124:0x03f1, B:97:0x032f, B:326:0x0964, B:18:0x0085, B:21:0x00b1, B:44:0x01d7, B:72:0x027c, B:331:0x097c, B:332:0x097f, B:55:0x0219, B:60:0x022c, B:322:0x095e), top: B:339:0x0028, inners: #21 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x048f A[Catch: all -> 0x0220, TryCatch #0 {all -> 0x0220, blocks: (B:298:0x091b, B:73:0x0298, B:75:0x029c, B:77:0x02b0, B:79:0x02d2, B:80:0x02d4, B:82:0x02e6, B:83:0x02e8, B:86:0x02fb, B:88:0x0308, B:89:0x030a, B:91:0x0312, B:93:0x031a, B:94:0x031c, B:96:0x032a, B:98:0x0331, B:126:0x03f8, B:128:0x0402, B:130:0x040a, B:132:0x0419, B:133:0x041b, B:135:0x0427, B:137:0x042b, B:138:0x042d, B:139:0x0447, B:141:0x044d, B:143:0x045a, B:145:0x0461, B:144:0x045f, B:146:0x046d, B:148:0x047c, B:149:0x047e, B:196:0x0574, B:198:0x0587, B:199:0x0589, B:291:0x08c7, B:304:0x0932, B:305:0x0935, B:311:0x0947, B:312:0x094a, B:324:0x0960, B:325:0x0963, B:150:0x048f, B:152:0x0498, B:153:0x049a, B:158:0x04aa, B:160:0x04b0, B:161:0x04b2, B:162:0x04d2, B:163:0x04d3, B:165:0x04d7, B:166:0x04d9, B:168:0x04de, B:170:0x04e5, B:172:0x04e9, B:173:0x04eb, B:175:0x04f8, B:177:0x0502, B:179:0x0506, B:180:0x0508, B:192:0x0558, B:194:0x0564, B:195:0x0566, B:181:0x0519, B:183:0x051f, B:184:0x0521, B:187:0x052f, B:189:0x0535, B:190:0x0537, B:191:0x0557, B:169:0x04e3, B:174:0x04f3, B:123:0x03ee, B:124:0x03f1, B:97:0x032f, B:326:0x0964, B:18:0x0085, B:21:0x00b1, B:44:0x01d7, B:72:0x027c, B:331:0x097c, B:332:0x097f, B:55:0x0219, B:60:0x022c, B:322:0x095e), top: B:339:0x0028, inners: #21 }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0587 A[Catch: all -> 0x0220, TryCatch #0 {all -> 0x0220, blocks: (B:298:0x091b, B:73:0x0298, B:75:0x029c, B:77:0x02b0, B:79:0x02d2, B:80:0x02d4, B:82:0x02e6, B:83:0x02e8, B:86:0x02fb, B:88:0x0308, B:89:0x030a, B:91:0x0312, B:93:0x031a, B:94:0x031c, B:96:0x032a, B:98:0x0331, B:126:0x03f8, B:128:0x0402, B:130:0x040a, B:132:0x0419, B:133:0x041b, B:135:0x0427, B:137:0x042b, B:138:0x042d, B:139:0x0447, B:141:0x044d, B:143:0x045a, B:145:0x0461, B:144:0x045f, B:146:0x046d, B:148:0x047c, B:149:0x047e, B:196:0x0574, B:198:0x0587, B:199:0x0589, B:291:0x08c7, B:304:0x0932, B:305:0x0935, B:311:0x0947, B:312:0x094a, B:324:0x0960, B:325:0x0963, B:150:0x048f, B:152:0x0498, B:153:0x049a, B:158:0x04aa, B:160:0x04b0, B:161:0x04b2, B:162:0x04d2, B:163:0x04d3, B:165:0x04d7, B:166:0x04d9, B:168:0x04de, B:170:0x04e5, B:172:0x04e9, B:173:0x04eb, B:175:0x04f8, B:177:0x0502, B:179:0x0506, B:180:0x0508, B:192:0x0558, B:194:0x0564, B:195:0x0566, B:181:0x0519, B:183:0x051f, B:184:0x0521, B:187:0x052f, B:189:0x0535, B:190:0x0537, B:191:0x0557, B:169:0x04e3, B:174:0x04f3, B:123:0x03ee, B:124:0x03f1, B:97:0x032f, B:326:0x0964, B:18:0x0085, B:21:0x00b1, B:44:0x01d7, B:72:0x027c, B:331:0x097c, B:332:0x097f, B:55:0x0219, B:60:0x022c, B:322:0x095e), top: B:339:0x0028, inners: #21 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x05de A[Catch: all -> 0x0951, TryCatch #14 {all -> 0x0951, blocks: (B:206:0x05d5, B:208:0x05de, B:210:0x05e4, B:223:0x061f, B:235:0x0652, B:237:0x066f, B:238:0x0671, B:240:0x068c, B:241:0x068e, B:260:0x0742, B:262:0x074b, B:265:0x0757, B:267:0x075d, B:269:0x078b, B:271:0x07a6, B:272:0x07a8, B:274:0x07b1, B:275:0x07cf, B:277:0x081d, B:278:0x0821, B:280:0x082a, B:282:0x0840, B:283:0x0842, B:285:0x084b, B:286:0x0868, B:288:0x08bd, B:226:0x0626, B:228:0x062a, B:230:0x0630, B:232:0x063a, B:234:0x0646, B:213:0x05eb, B:214:0x05ef, B:216:0x05f5, B:218:0x0606, B:220:0x060e, B:221:0x061b, B:313:0x094b, B:314:0x0950), top: B:365:0x05d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x061b A[Catch: all -> 0x0951, TryCatch #14 {all -> 0x0951, blocks: (B:206:0x05d5, B:208:0x05de, B:210:0x05e4, B:223:0x061f, B:235:0x0652, B:237:0x066f, B:238:0x0671, B:240:0x068c, B:241:0x068e, B:260:0x0742, B:262:0x074b, B:265:0x0757, B:267:0x075d, B:269:0x078b, B:271:0x07a6, B:272:0x07a8, B:274:0x07b1, B:275:0x07cf, B:277:0x081d, B:278:0x0821, B:280:0x082a, B:282:0x0840, B:283:0x0842, B:285:0x084b, B:286:0x0868, B:288:0x08bd, B:226:0x0626, B:228:0x062a, B:230:0x0630, B:232:0x063a, B:234:0x0646, B:213:0x05eb, B:214:0x05ef, B:216:0x05f5, B:218:0x0606, B:220:0x060e, B:221:0x061b, B:313:0x094b, B:314:0x0950), top: B:365:0x05d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x066f A[Catch: all -> 0x0951, TryCatch #14 {all -> 0x0951, blocks: (B:206:0x05d5, B:208:0x05de, B:210:0x05e4, B:223:0x061f, B:235:0x0652, B:237:0x066f, B:238:0x0671, B:240:0x068c, B:241:0x068e, B:260:0x0742, B:262:0x074b, B:265:0x0757, B:267:0x075d, B:269:0x078b, B:271:0x07a6, B:272:0x07a8, B:274:0x07b1, B:275:0x07cf, B:277:0x081d, B:278:0x0821, B:280:0x082a, B:282:0x0840, B:283:0x0842, B:285:0x084b, B:286:0x0868, B:288:0x08bd, B:226:0x0626, B:228:0x062a, B:230:0x0630, B:232:0x063a, B:234:0x0646, B:213:0x05eb, B:214:0x05ef, B:216:0x05f5, B:218:0x0606, B:220:0x060e, B:221:0x061b, B:313:0x094b, B:314:0x0950), top: B:365:0x05d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x068c A[Catch: all -> 0x0951, TryCatch #14 {all -> 0x0951, blocks: (B:206:0x05d5, B:208:0x05de, B:210:0x05e4, B:223:0x061f, B:235:0x0652, B:237:0x066f, B:238:0x0671, B:240:0x068c, B:241:0x068e, B:260:0x0742, B:262:0x074b, B:265:0x0757, B:267:0x075d, B:269:0x078b, B:271:0x07a6, B:272:0x07a8, B:274:0x07b1, B:275:0x07cf, B:277:0x081d, B:278:0x0821, B:280:0x082a, B:282:0x0840, B:283:0x0842, B:285:0x084b, B:286:0x0868, B:288:0x08bd, B:226:0x0626, B:228:0x062a, B:230:0x0630, B:232:0x063a, B:234:0x0646, B:213:0x05eb, B:214:0x05ef, B:216:0x05f5, B:218:0x0606, B:220:0x060e, B:221:0x061b, B:313:0x094b, B:314:0x0950), top: B:365:0x05d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x06cf A[Catch: all -> 0x0942, TRY_LEAVE, TryCatch #2 {all -> 0x0942, blocks: (B:245:0x06c9, B:247:0x06cf), top: B:342:0x06c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x074b A[Catch: all -> 0x0951, TryCatch #14 {all -> 0x0951, blocks: (B:206:0x05d5, B:208:0x05de, B:210:0x05e4, B:223:0x061f, B:235:0x0652, B:237:0x066f, B:238:0x0671, B:240:0x068c, B:241:0x068e, B:260:0x0742, B:262:0x074b, B:265:0x0757, B:267:0x075d, B:269:0x078b, B:271:0x07a6, B:272:0x07a8, B:274:0x07b1, B:275:0x07cf, B:277:0x081d, B:278:0x0821, B:280:0x082a, B:282:0x0840, B:283:0x0842, B:285:0x084b, B:286:0x0868, B:288:0x08bd, B:226:0x0626, B:228:0x062a, B:230:0x0630, B:232:0x063a, B:234:0x0646, B:213:0x05eb, B:214:0x05ef, B:216:0x05f5, B:218:0x0606, B:220:0x060e, B:221:0x061b, B:313:0x094b, B:314:0x0950), top: B:365:0x05d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x08e7  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x090e  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0936  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0959  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0964 A[Catch: all -> 0x0220, TRY_LEAVE, TryCatch #0 {all -> 0x0220, blocks: (B:298:0x091b, B:73:0x0298, B:75:0x029c, B:77:0x02b0, B:79:0x02d2, B:80:0x02d4, B:82:0x02e6, B:83:0x02e8, B:86:0x02fb, B:88:0x0308, B:89:0x030a, B:91:0x0312, B:93:0x031a, B:94:0x031c, B:96:0x032a, B:98:0x0331, B:126:0x03f8, B:128:0x0402, B:130:0x040a, B:132:0x0419, B:133:0x041b, B:135:0x0427, B:137:0x042b, B:138:0x042d, B:139:0x0447, B:141:0x044d, B:143:0x045a, B:145:0x0461, B:144:0x045f, B:146:0x046d, B:148:0x047c, B:149:0x047e, B:196:0x0574, B:198:0x0587, B:199:0x0589, B:291:0x08c7, B:304:0x0932, B:305:0x0935, B:311:0x0947, B:312:0x094a, B:324:0x0960, B:325:0x0963, B:150:0x048f, B:152:0x0498, B:153:0x049a, B:158:0x04aa, B:160:0x04b0, B:161:0x04b2, B:162:0x04d2, B:163:0x04d3, B:165:0x04d7, B:166:0x04d9, B:168:0x04de, B:170:0x04e5, B:172:0x04e9, B:173:0x04eb, B:175:0x04f8, B:177:0x0502, B:179:0x0506, B:180:0x0508, B:192:0x0558, B:194:0x0564, B:195:0x0566, B:181:0x0519, B:183:0x051f, B:184:0x0521, B:187:0x052f, B:189:0x0535, B:190:0x0537, B:191:0x0557, B:169:0x04e3, B:174:0x04f3, B:123:0x03ee, B:124:0x03f1, B:97:0x032f, B:326:0x0964, B:18:0x0085, B:21:0x00b1, B:44:0x01d7, B:72:0x027c, B:331:0x097c, B:332:0x097f, B:55:0x0219, B:60:0x022c, B:322:0x095e), top: B:339:0x0028, inners: #21 }] */
    /* JADX WARN: Removed duplicated region for block: B:391:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:394:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:395:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:398:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:399:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0266 A[Catch: all -> 0x0209, TryCatch #9 {all -> 0x0209, blocks: (B:47:0x01f4, B:70:0x0279, B:50:0x0205, B:66:0x0262, B:68:0x0266), top: B:339:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x029c A[Catch: all -> 0x0220, TryCatch #0 {all -> 0x0220, blocks: (B:298:0x091b, B:73:0x0298, B:75:0x029c, B:77:0x02b0, B:79:0x02d2, B:80:0x02d4, B:82:0x02e6, B:83:0x02e8, B:86:0x02fb, B:88:0x0308, B:89:0x030a, B:91:0x0312, B:93:0x031a, B:94:0x031c, B:96:0x032a, B:98:0x0331, B:126:0x03f8, B:128:0x0402, B:130:0x040a, B:132:0x0419, B:133:0x041b, B:135:0x0427, B:137:0x042b, B:138:0x042d, B:139:0x0447, B:141:0x044d, B:143:0x045a, B:145:0x0461, B:144:0x045f, B:146:0x046d, B:148:0x047c, B:149:0x047e, B:196:0x0574, B:198:0x0587, B:199:0x0589, B:291:0x08c7, B:304:0x0932, B:305:0x0935, B:311:0x0947, B:312:0x094a, B:324:0x0960, B:325:0x0963, B:150:0x048f, B:152:0x0498, B:153:0x049a, B:158:0x04aa, B:160:0x04b0, B:161:0x04b2, B:162:0x04d2, B:163:0x04d3, B:165:0x04d7, B:166:0x04d9, B:168:0x04de, B:170:0x04e5, B:172:0x04e9, B:173:0x04eb, B:175:0x04f8, B:177:0x0502, B:179:0x0506, B:180:0x0508, B:192:0x0558, B:194:0x0564, B:195:0x0566, B:181:0x0519, B:183:0x051f, B:184:0x0521, B:187:0x052f, B:189:0x0535, B:190:0x0537, B:191:0x0557, B:169:0x04e3, B:174:0x04f3, B:123:0x03ee, B:124:0x03f1, B:97:0x032f, B:326:0x0964, B:18:0x0085, B:21:0x00b1, B:44:0x01d7, B:72:0x027c, B:331:0x097c, B:332:0x097f, B:55:0x0219, B:60:0x022c, B:322:0x095e), top: B:339:0x0028, inners: #21 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r12v38, types: [cnxb, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v57 */
    /* JADX WARN: Type inference failed for: r15v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v49, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v27, types: [coaw] */
    /* JADX WARN: Type inference failed for: r3v115 */
    /* JADX WARN: Type inference failed for: r3v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v33, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v34, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v94, types: [cnxb, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v99 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v91 */
    /* JADX WARN: Type inference failed for: r4v92 */
    /* JADX WARN: Type inference failed for: r4v93 */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:296:0x090e -> B:361:0x0919). Please report as a decompilation issue!!! */
    @Override // defpackage.cnyi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(cnxb cnxbVar, fcxy fcxyVar) throws Throwable {
        coat coatVar;
        ?? r4;
        Throwable th;
        feav feavVar;
        Closeable closeable;
        Object objH;
        fdci fdciVar;
        cnxb cnxbVar2;
        feav feavVar2;
        fdci fdciVar2;
        Object objI;
        Object obj;
        feav feavVar3;
        fdci fdciVar3;
        ?? r6;
        cnyk cnykVar;
        feav feavVar4;
        Closeable closeable2;
        fdci fdciVar4;
        fdci fdciVar5;
        fdci fdciVar6;
        Object obj2;
        Instant instant;
        Instant instantPlus;
        Closeable closeable3;
        fdci fdciVar7;
        Object obj3;
        fdci fdciVar8;
        fdci fdciVar9;
        fdci fdciVar10;
        coat coatVar2;
        fdci fdciVar11;
        feav feavVar5;
        fdci fdciVar12;
        fdci fdciVar13;
        feav feavVar6;
        fdci fdciVar14;
        Closeable closeable4;
        Object obj4;
        Object obj5;
        Object obj6;
        Instant instant2;
        fdci fdciVar15;
        fdci fdciVar16;
        fdci fdciVar17;
        Closeable closeable5;
        Throwable th2;
        Closeable closeable6;
        fcyl fcylVar;
        String str;
        fdci fdciVar18;
        String str2;
        Closeable closeable7;
        cnxb cnxbVar3;
        cobo cobmVar;
        cnxt cnxtVar;
        fdci fdciVar19;
        cnyz cnyzVar;
        fdci fdciVar20;
        Object obj7;
        fdci fdciVar21;
        cnxb cnxbVar4;
        cobo coboVar;
        fdci fdciVar22;
        fdci fdciVar23;
        fdci fdciVar24;
        feav feavVar7;
        cnyz cnyzVar2;
        Object obj8;
        fdci fdciVar25;
        fdci fdciVar26;
        fdci fdciVar27;
        feav feavVar8;
        String str3;
        fdci fdciVar28;
        cnxb cnxbVar5;
        fdci fdciVar29;
        fdci fdciVar30;
        fdci fdciVar31;
        fdci fdciVar32;
        Object obj9;
        Object obj10;
        fdci fdciVar33;
        fdci fdciVar34;
        Object obj11;
        fdci fdciVar35;
        Object obj12;
        feav feavVar9;
        feav feavVar10;
        Throwable th3;
        Closeable closeable8;
        coaw coawVar;
        Object objL;
        fdci fdciVar36;
        fdci fdciVar37;
        Object obj13;
        Instant instant3;
        Object obj14;
        Closeable closeable9;
        coaw coawVar2;
        feav feavVar11;
        cnxb cnxbVar6;
        cnyk cnykVar2;
        coaw coawVar3;
        Closeable closeable10;
        Instant instant4;
        Object objA;
        coaw coawVar4;
        cnyk cnykVar3;
        coaw coawVar5;
        coat coatVar3;
        fdci fdciVar38;
        coaw coawVar6;
        Object obj15;
        cnyz cnyzVar3;
        feav feavVar12;
        Closeable closeable11;
        ?? r12;
        Instant instant5;
        fdci fdciVar39;
        coaw coawVar7;
        Instant instantPlusMillis;
        cnyz cnyzVar4;
        Object obj16;
        fcyl fcylVar2;
        Instant instantD;
        UUID uuid;
        cnyz cnyzVar5;
        eieu eieuVarH;
        Object objB;
        fcyl fcylVar3;
        coaw coawVar8;
        ?? r3;
        Object obj17;
        Instant instant6;
        ?? r1;
        fdci fdciVar40;
        fdci fdciVar41;
        Object objH2;
        coaw coawVar9;
        Instant instant7;
        coaw coawVar10 = this;
        if (fcxyVar instanceof coat) {
            coatVar = (coat) fcxyVar;
            int i = coatVar.j;
            r4 = -2147483648;
            if ((i & Integer.MIN_VALUE) != 0) {
                coatVar.j = i - Integer.MIN_VALUE;
            } else {
                coatVar = new coat(coawVar10, fcxyVar);
            }
        }
        Object objL2 = coatVar.h;
        fcyl fcylVar4 = fcyl.a;
        String str4 = "syncUpperBoundTime";
        String str5 = "syncStartTime";
        String str6 = "]";
        try {
            try {
                switch (coatVar.j) {
                    case 0:
                        fctl.b(objL2);
                        objH = eiiy.h("MergingForwardSyncWorkOrganizer#processBatches");
                        fdciVar = new fdci();
                        feav feavVar13 = coawVar10.t;
                        cnxbVar2 = cnxbVar;
                        coatVar.a = cnxbVar2;
                        coatVar.b = objH;
                        coatVar.k = fdciVar;
                        coatVar.c = feavVar13;
                        coatVar.l = fdciVar;
                        coatVar.j = 1;
                        if (feavVar13.b(coatVar) == fcylVar4) {
                            return fcylVar4;
                        }
                        feavVar2 = feavVar13;
                        fdciVar2 = fdciVar;
                        try {
                            coatVar.a = cnxbVar2;
                            coatVar.b = objH;
                            coatVar.k = fdciVar2;
                            coatVar.c = feavVar2;
                            coatVar.l = fdciVar;
                            coatVar.j = 2;
                            objI = coawVar10.i(coatVar);
                            if (objI != fcylVar4) {
                                return fcylVar4;
                            }
                            obj = cnxbVar2;
                            feavVar3 = feavVar2;
                            fdciVar3 = fdciVar2;
                            objL2 = objI;
                            r6 = objH;
                            cnykVar = (cnyk) objL2;
                            feavVar4 = feavVar3;
                            if (cnykVar == null) {
                                coatVar.a = obj;
                                coatVar.b = r6;
                                coatVar.k = fdciVar3;
                                coatVar.c = feavVar3;
                                coatVar.l = fdciVar;
                                coatVar.j = 3;
                                objL2 = coawVar10.l(coatVar);
                                r4 = feavVar3;
                                if (objL2 == fcylVar4) {
                                    return fcylVar4;
                                }
                                cnykVar = (cnyk) objL2;
                                feavVar4 = r4;
                            }
                            closeable2 = r6;
                            feavVar4.d();
                            fdciVar.a = cnykVar;
                            fdciVar4 = new fdci();
                            fdciVar5 = new fdci();
                            fdciVar5.a = UUID.randomUUID();
                            fdciVar6 = new fdci();
                            obj2 = null;
                            instant = null;
                            coawVar9 = coawVar10;
                            if (fdciVar3.a == null) {
                                coawVar9.d = false;
                                coawVar9.m.b();
                                coawVar9.p.p("All queued syncs complete.");
                                fczl.a(closeable2, null);
                                return fctx.a;
                            }
                            if (!((Boolean) ((cczi) cmqf.a.get()).e()).booleanValue()) {
                                cnyk cnykVar4 = (cnyk) fdciVar3.a;
                                enqm enqmVar = enqm.REDESIGN_DISABLED_DURING_EXECUTION;
                                String str7 = "Sync failed to start: [" + enqmVar.name() + str6;
                                cnyz cnyzVar6 = cnykVar4.c;
                                if (cnyzVar6 == null) {
                                    cnyzVar6 = cnyz.a;
                                }
                                cnyzVar6.getClass();
                                coawVar9.x(str7, cnyzVar6);
                                cnvb cnvbVar = (cnvb) coawVar9.k.b();
                                cnyz cnyzVar7 = cnykVar4.c;
                                if (cnyzVar7 == null) {
                                    cnyzVar7 = cnyz.a;
                                }
                                evqs evqsVar = cnyzVar7.e;
                                evqsVar.getClass();
                                cnvbVar.b(cobs.c(evqsVar), enqmVar);
                                fctx fctxVar = fctx.a;
                                fczl.a(closeable2, null);
                                return fctxVar;
                            }
                            coawVar9.s.clear();
                            cnyz cnyzVar8 = ((cnyk) fdciVar3.a).c;
                            if (cnyzVar8 == null) {
                                cnyzVar8 = cnyz.a;
                            }
                            if (fdbq.f(cnyzVar8.e, obj2)) {
                                try {
                                    r12 = obj;
                                    fdciVar16 = fdciVar6;
                                    instant5 = instant;
                                    fdciVar15 = fdciVar5;
                                    fdciVar39 = fdciVar3;
                                    coawVar7 = coawVar9;
                                    closeable11 = closeable2;
                                    cnyk cnykVar5 = (cnyk) fdciVar39.a;
                                    cnxt cnxtVar2 = (cnxt) fdciVar4.a;
                                    if (instant5 == null) {
                                        fdbq.c(str4);
                                        instantPlusMillis = null;
                                    } else {
                                        instantPlusMillis = instant5;
                                    }
                                    Object obj18 = fdciVar15.a;
                                    obj18.getClass();
                                    UUID uuid2 = (UUID) obj18;
                                    str = str4;
                                    cnyzVar4 = cnykVar5.c;
                                    if (cnyzVar4 == null) {
                                        cnyzVar4 = cnyz.a;
                                    }
                                    cnyzVar4.getClass();
                                    str2 = str5;
                                    if (cobq.a(cnyzVar4) != 3) {
                                        obj16 = obj2;
                                        fcylVar2 = fcylVar4;
                                        cnyz cnyzVar9 = cnykVar5.c;
                                        if (cnyzVar9 == null) {
                                            cnyzVar9 = cnyz.a;
                                        }
                                        cnyzVar9.getClass();
                                        int iA = cobq.a(cnyzVar9) - 1;
                                        if (iA == 0) {
                                            instantD = Instant.EPOCH;
                                            instantD.getClass();
                                        } else {
                                            if (iA != 1) {
                                                cnyz cnyzVar10 = cnykVar5.c;
                                                if (cnyzVar10 == null) {
                                                    cnyzVar10 = cnyz.a;
                                                }
                                                cnyzVar10.getClass();
                                                throw new IllegalStateException("Unexpected SyncType [" + ((Object) cobp.a(cobq.a(cnyzVar10))) + str6);
                                            }
                                            cnyz cnyzVar11 = cnykVar5.c;
                                            if (cnyzVar11 == null) {
                                                cnyzVar11 = cnyz.a;
                                            }
                                            evvp evvpVar = (cnyzVar11.c == 4 ? (cnyr) cnyzVar11.d : cnyr.a).c;
                                            if (evvpVar == null) {
                                                evvpVar = evvp.a;
                                            }
                                            instantD = evwz.d(evvpVar);
                                            instantD.getClass();
                                        }
                                        Instant instant8 = instantD;
                                        if ((cnykVar5.b & 4) == 0) {
                                            uuid = uuid2;
                                            cnyz cnyzVar12 = cnykVar5.c;
                                            if (cnyzVar12 == null) {
                                                cnyzVar12 = cnyz.a;
                                            }
                                            cnyzVar12.getClass();
                                            int iA2 = cobq.a(cnyzVar12) - 1;
                                            if (iA2 != 0 && iA2 != 1) {
                                                cnyz cnyzVar13 = cnykVar5.c;
                                                if (cnyzVar13 == null) {
                                                    cnyzVar13 = cnyz.a;
                                                }
                                                cnyzVar13.getClass();
                                                throw new IllegalStateException("Unexpected SyncType [" + ((Object) cobp.a(cobq.a(cnyzVar13))) + str6);
                                            }
                                        } else {
                                            evvp evvpVar2 = cnykVar5.e;
                                            if (evvpVar2 == null) {
                                                evvpVar2 = evvp.a;
                                            }
                                            uuid = uuid2;
                                            instantPlusMillis = evwz.d(evvpVar2).plusMillis(1L);
                                            instantPlusMillis.getClass();
                                        }
                                        Instant instant9 = instantPlusMillis;
                                        int iA3 = cnzu.a(cnxtVar2);
                                        cnyz cnyzVar14 = cnykVar5.c;
                                        if (cnyzVar14 == null) {
                                            cnyzVar14 = cnyz.a;
                                        }
                                        evqs evqsVar2 = cnyzVar14.e;
                                        evqsVar2.getClass();
                                        cobmVar = new cobm(instant9, instant8, iA3, cobs.c(evqsVar2), uuid);
                                    } else {
                                        cnyz cnyzVar15 = cnykVar5.c;
                                        if (cnyzVar15 == null) {
                                            cnyzVar15 = cnyz.a;
                                        }
                                        cnyzVar15.getClass();
                                        Collection collectionA = cobt.a(cnyzVar15);
                                        obj16 = obj2;
                                        fcylVar2 = fcylVar4;
                                        ArrayList arrayList = new ArrayList(fcva.p(collectionA, 10));
                                        Iterator it = collectionA.iterator();
                                        while (it.hasNext()) {
                                            cnyz cnyzVar16 = (cnyz) it.next();
                                            Iterator it2 = it;
                                            arrayList.add(Uri.parse((cnyzVar16.c == 5 ? (cnyt) cnyzVar16.d : cnyt.a).c));
                                            it = it2;
                                        }
                                        Set setAv = fcva.av(arrayList);
                                        int iA4 = cnzu.a(cnxtVar2);
                                        cnyz cnyzVar17 = cnykVar5.c;
                                        if (cnyzVar17 == null) {
                                            cnyzVar17 = cnyz.a;
                                        }
                                        evqs evqsVar3 = cnyzVar17.e;
                                        evqsVar3.getClass();
                                        cobmVar = new cobn(setAv, iA4, cobs.c(evqsVar3), uuid2);
                                    }
                                    cqbd cqbdVarA = coawVar7.p.a();
                                    cqbdVarA.I("Next sync batch");
                                    cnyzVar5 = ((cnyk) fdciVar39.a).c;
                                    if (cnyzVar5 == null) {
                                        cnyzVar5 = cnyz.a;
                                    }
                                    coatVar.a = r12;
                                    coatVar.b = closeable11;
                                    coatVar.k = fdciVar39;
                                    coatVar.c = fdciVar4;
                                    coatVar.l = fdciVar16;
                                    coatVar.m = fdciVar4;
                                    coatVar.n = fdciVar15;
                                    coatVar.o = instant5;
                                    Object obj19 = obj16;
                                    coatVar.d = obj19;
                                    coatVar.e = cobmVar;
                                    coatVar.f = cnxtVar;
                                    coatVar.g = eieuVarH;
                                    coatVar.j = 6;
                                    objB = r12.b(cobmVar, coatVar);
                                    fcylVar3 = fcylVar2;
                                    if (objB == fcylVar3) {
                                        return fcylVar3;
                                    }
                                    fcylVar = fcylVar3;
                                    closeable7 = closeable11;
                                    fdciVar17 = fdciVar4;
                                    objL2 = objB;
                                    instant2 = instant5;
                                    fdciVar19 = fdciVar39;
                                    closeable5 = eieuVarH;
                                    obj6 = obj19;
                                    fdciVar18 = fdciVar17;
                                    coawVar6 = coawVar7;
                                    cnxbVar3 = r12;
                                    try {
                                        try {
                                            cnxt cnxtVar3 = (cnxt) objL2;
                                            fczl.a(closeable5, null);
                                            fdciVar18.a = cnxtVar3;
                                            if (cobmVar instanceof cobm) {
                                                List list = coawVar6.s;
                                                if (!(list instanceof Collection) || !list.isEmpty()) {
                                                    Iterator it3 = list.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            Instant instant10 = (Instant) it3.next();
                                                            cobm cobmVar2 = (cobm) cobmVar;
                                                            if (instant10.compareTo(cobmVar2.b) >= 0 && instant10.compareTo(cobmVar2.a) <= 0) {
                                                                fdciVar17.a = cnxt.a((cnxt) fdciVar17.a, cnxu.b);
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (!(cobmVar instanceof cobn)) {
                                                throw new fctg();
                                            }
                                            cnxt cnxtVar4 = (cnxt) fdciVar17.a;
                                            if (cnxtVar != null && !cnxtVar4.b && cnxtVar4.a == cnxu.a && fdbq.f(cnxtVar.c, cnxtVar4.c) && cnxtVar.h + cnxtVar.i <= cnxtVar4.h + cnxtVar4.i) {
                                                fdciVar17.a = cnxt.a((cnxt) fdciVar17.a, cnxu.f);
                                            }
                                            cqbd cqbdVarC = coawVar6.p.c();
                                            cqbdVarC.I(a.h(((cnxt) fdciVar17.a).a, "Sync batch complete with status [", str6));
                                            cnyzVar3 = ((cnyk) fdciVar19.a).c;
                                            if (cnyzVar3 == null) {
                                                cnyzVar3 = cnyz.a;
                                            }
                                            cnyzVar3.getClass();
                                            coay.c(cqbdVarC, cnyzVar3, "syncId");
                                            coay.b(cqbdVarC, cobmVar);
                                            cqbdVarC.A("batchStats", fdciVar17.a);
                                            cqbdVarC.r();
                                            cnyzVar = ((cnyk) fdciVar19.a).c;
                                            if (cnyzVar == null) {
                                                cnyzVar = cnyz.a;
                                            }
                                            cnyzVar.getClass();
                                            fdciVar15.a = UUID.randomUUID();
                                            feavVar12 = coawVar6.t;
                                            coatVar.a = cnxbVar3;
                                            coatVar.b = closeable7;
                                            coatVar.k = fdciVar19;
                                            coatVar.c = fdciVar17;
                                            coatVar.l = fdciVar16;
                                            coatVar.m = fdciVar19;
                                            coatVar.n = fdciVar15;
                                            coatVar.o = instant2;
                                            coatVar.d = obj15;
                                            coatVar.e = cobmVar;
                                            coatVar.f = cnyzVar;
                                            coatVar.g = feavVar12;
                                            coatVar.j = 7;
                                            fcylVar4 = fcylVar;
                                            if (feavVar12.b(coatVar) != fcylVar4) {
                                                return fcylVar4;
                                            }
                                            Instant instant11 = instant2;
                                            feavVar7 = feavVar12;
                                            coboVar = cobmVar;
                                            obj7 = obj15;
                                            cnxbVar4 = cnxbVar3;
                                            fdciVar24 = fdciVar15;
                                            instant = instant11;
                                            fdciVar23 = fdciVar19;
                                            fdciVar20 = fdciVar17;
                                            fdciVar21 = fdciVar16;
                                            fdciVar22 = fdciVar23;
                                            try {
                                                cnykVar3 = (cnyk) fdciVar23.a;
                                                if (cnykVar3 == null) {
                                                    try {
                                                        cnxt cnxtVar5 = (cnxt) fdciVar20.a;
                                                        Object obj20 = fdciVar24.a;
                                                        obj20.getClass();
                                                        UUID uuid3 = (UUID) obj20;
                                                        coatVar.a = cnxbVar4;
                                                        coatVar.b = closeable7;
                                                        coatVar.k = fdciVar23;
                                                        coatVar.c = fdciVar20;
                                                        coatVar.l = fdciVar21;
                                                        coatVar.m = fdciVar22;
                                                        coatVar.n = fdciVar24;
                                                        coatVar.o = instant;
                                                        coatVar.d = obj7;
                                                        coatVar.e = cnyzVar;
                                                        coatVar.f = feavVar7;
                                                        coatVar.g = null;
                                                        coatVar.j = 8;
                                                        Object objG = coawVar5.g(cnykVar3, coboVar, cnxtVar5, uuid3, cnxbVar4, coatVar3);
                                                        if (objG == fcylVar4) {
                                                            return fcylVar4;
                                                        }
                                                        cnyzVar2 = cnyzVar;
                                                        objL2 = objG;
                                                        coatVar = coatVar3;
                                                        feavVar8 = feavVar7;
                                                        obj8 = obj7;
                                                        fdciVar25 = fdciVar24;
                                                        fdciVar26 = fdciVar21;
                                                        fdciVar27 = fdciVar38;
                                                        coawVar4 = coawVar5;
                                                        cnxbVar5 = cnxbVar4;
                                                        try {
                                                            fdci fdciVar42 = fdciVar25;
                                                            feavVar7 = feavVar8;
                                                            fdciVar5 = fdciVar42;
                                                            obj7 = obj8;
                                                            cnxbVar6 = cnxbVar5;
                                                            fdciVar30 = fdciVar27;
                                                            cnykVar2 = (cnyk) objL2;
                                                            fdciVar21 = fdciVar26;
                                                            coawVar3 = coawVar4;
                                                            fdciVar4 = fdciVar28;
                                                            feavVar7.d();
                                                            fdciVar22.a = cnykVar2;
                                                            if (fdciVar30.a != null || ((cnxt) fdciVar4.a).a == cnxu.d) {
                                                                fdciVar3 = fdciVar30;
                                                                obj = cnxbVar6;
                                                                obj2 = obj7;
                                                                fdciVar6 = fdciVar21;
                                                                str6 = str3;
                                                                str4 = str;
                                                                closeable10 = closeable7;
                                                                str5 = str2;
                                                                coawVar9 = coawVar3;
                                                                closeable2 = closeable10;
                                                                if (fdciVar3.a == null) {
                                                                }
                                                            } else {
                                                                if (instant == null) {
                                                                    fdbq.c(str);
                                                                    instant4 = null;
                                                                } else {
                                                                    instant4 = instant;
                                                                }
                                                                coatVar.a = cnxbVar6;
                                                                coatVar.b = closeable7;
                                                                coatVar.k = fdciVar30;
                                                                coatVar.c = fdciVar4;
                                                                coatVar.l = fdciVar21;
                                                                coatVar.m = fdciVar30;
                                                                coatVar.n = fdciVar5;
                                                                coatVar.o = instant;
                                                                coatVar.d = obj7;
                                                                coatVar.e = null;
                                                                coatVar.f = null;
                                                                coatVar.g = null;
                                                                coatVar.j = 9;
                                                                Instant instantF = coawVar3.b.f();
                                                                Instant instant12 = Instant.EPOCH;
                                                                instant12.getClass();
                                                                if (cnxbVar6.c(instant12, instant4)) {
                                                                    instantF.getClass();
                                                                    if (!cnxbVar6.c(instant4, instantF)) {
                                                                        cqbd cqbdVarC2 = coawVar3.p.c();
                                                                        cqbdVarC2.I("Detected out-of-sync messages after the current workflow start time. Scheduling partial sync to fix.");
                                                                        cqbdVarC2.r();
                                                                        cnyx cnyxVarA = cnxbVar6.a(instant4, instantF);
                                                                        cnyy cnyyVar = cnyzVar2.i;
                                                                        if (cnyyVar == null) {
                                                                            cnyyVar = cnyy.a;
                                                                        }
                                                                        cnyyVar.getClass();
                                                                        if (coawVar3.y(cnyxVarA, cnyyVar)) {
                                                                            cnvb cnvbVar2 = (cnvb) coawVar3.k.b();
                                                                            evqs evqsVar4 = cnyzVar2.e;
                                                                            evqsVar4.getClass();
                                                                            cnvbVar2.a(cobs.c(evqsVar4), ekgb.r(enqm.RECENT_MESSAGES_OUT_OF_SYNC_AFTER_RETRY));
                                                                            objA = fctx.a;
                                                                        } else {
                                                                            cnyu cnyuVar = (cnyu) cnyz.a.createBuilder();
                                                                            cnyuVar.getClass();
                                                                            UUID uuidRandomUUID = UUID.randomUUID();
                                                                            uuidRandomUUID.getClass();
                                                                            cnzi.g(cobs.a(uuidRandomUUID), cnyuVar);
                                                                            cnyq cnyqVar = (cnyq) cnyr.a.createBuilder();
                                                                            cnyqVar.getClass();
                                                                            cnzg.b(evxd.b(instant4), cnyqVar);
                                                                            cnzi.e(cnzg.a(cnyqVar), cnyuVar);
                                                                            cnyv cnyvVar = (cnyv) cnyy.a.createBuilder();
                                                                            cnyvVar.getClass();
                                                                            cnzj.b(cnyxVarA, cnyvVar);
                                                                            cnzi.h(cnzj.a(cnyvVar), cnyuVar);
                                                                            objA = coawVar3.a(cnzi.c(cnyuVar), enqq.RECENT_MESSAGES_OUT_OF_SYNC, coatVar);
                                                                            if (objA != fcyl.a) {
                                                                            }
                                                                        }
                                                                    }
                                                                    objA = fctx.a;
                                                                } else {
                                                                    cqbd cqbdVarC3 = coawVar3.p.c();
                                                                    cqbdVarC3.I("Detected out-of-sync messages before the current workflow start time. Scheduling full sync to fix.");
                                                                    cqbdVarC3.r();
                                                                    Instant instant13 = Instant.EPOCH;
                                                                    instant13.getClass();
                                                                    cnyx cnyxVarA2 = cnxbVar6.a(instant13, instant4);
                                                                    cnyy cnyyVar2 = cnyzVar2.i;
                                                                    if (cnyyVar2 == null) {
                                                                        cnyyVar2 = cnyy.a;
                                                                    }
                                                                    cnyyVar2.getClass();
                                                                    if (coawVar3.y(cnyxVarA2, cnyyVar2)) {
                                                                        cnvb cnvbVar3 = (cnvb) coawVar3.k.b();
                                                                        evqs evqsVar5 = cnyzVar2.e;
                                                                        evqsVar5.getClass();
                                                                        cnvbVar3.a(cobs.c(evqsVar5), ekgb.r(enqm.OLDER_MESSAGES_OUT_OF_SYNC_AFTER_RETRY));
                                                                        objA = fctx.a;
                                                                    } else {
                                                                        cnyu cnyuVar2 = (cnyu) cnyz.a.createBuilder();
                                                                        cnyuVar2.getClass();
                                                                        UUID uuidRandomUUID2 = UUID.randomUUID();
                                                                        uuidRandomUUID2.getClass();
                                                                        cnzi.g(cobs.a(uuidRandomUUID2), cnyuVar2);
                                                                        cnym cnymVar = (cnym) cnyn.a.createBuilder();
                                                                        cnymVar.getClass();
                                                                        cnzi.d(cnzf.a(cnymVar), cnyuVar2);
                                                                        cnyv cnyvVar2 = (cnyv) cnyy.a.createBuilder();
                                                                        cnyvVar2.getClass();
                                                                        cnzj.b(cnyxVarA2, cnyvVar2);
                                                                        cnzi.h(cnzj.a(cnyvVar2), cnyuVar2);
                                                                        objA = coawVar3.a(cnzi.c(cnyuVar2), enqq.OLDER_MESSAGES_OUT_OF_SYNC, coatVar);
                                                                        if (objA != fcyl.a) {
                                                                            objA = fctx.a;
                                                                        }
                                                                    }
                                                                }
                                                                if (objA == fcylVar4) {
                                                                    return fcylVar4;
                                                                }
                                                                fdciVar29 = fdciVar5;
                                                                fdciVar32 = fdciVar30;
                                                                obj9 = cnxbVar6;
                                                                obj10 = obj7;
                                                                fdciVar31 = fdciVar21;
                                                                closeable9 = closeable7;
                                                                coawVar2 = coawVar3;
                                                                feavVar11 = coawVar2.t;
                                                                coatVar.a = obj9;
                                                                coatVar.b = closeable9;
                                                                coatVar.k = fdciVar32;
                                                                coatVar.c = fdciVar4;
                                                                coatVar.l = fdciVar31;
                                                                coatVar.m = fdciVar30;
                                                                coatVar.n = fdciVar29;
                                                                coatVar.o = instant;
                                                                coatVar.d = obj10;
                                                                coatVar.e = feavVar11;
                                                                coatVar.j = 10;
                                                                if (feavVar11.b(coatVar) != fcylVar4) {
                                                                    return fcylVar4;
                                                                }
                                                                Object obj21 = obj10;
                                                                feavVar9 = feavVar11;
                                                                obj11 = obj9;
                                                                fdciVar35 = fdciVar31;
                                                                fdciVar34 = fdciVar30;
                                                                fdciVar33 = fdciVar29;
                                                                obj12 = obj21;
                                                                coawVar = coawVar2;
                                                                closeable8 = closeable9;
                                                                try {
                                                                    coatVar.a = obj11;
                                                                    coatVar.b = closeable8;
                                                                    coatVar.k = fdciVar32;
                                                                    coatVar.c = fdciVar4;
                                                                    coatVar.l = fdciVar35;
                                                                    coatVar.m = fdciVar34;
                                                                    coatVar.n = fdciVar33;
                                                                    coatVar.o = instant;
                                                                    coatVar.d = obj12;
                                                                    coatVar.e = feavVar9;
                                                                    coatVar.j = 11;
                                                                    objL = coawVar.l(coatVar);
                                                                    if (objL != fcylVar4) {
                                                                        return fcylVar4;
                                                                    }
                                                                    feav feavVar14 = feavVar9;
                                                                    fdciVar36 = fdciVar4;
                                                                    objL2 = objL;
                                                                    fdciVar37 = fdciVar34;
                                                                    obj13 = obj12;
                                                                    fdciVar3 = fdciVar32;
                                                                    instant3 = instant;
                                                                    obj14 = obj11;
                                                                    feavVar10 = feavVar14;
                                                                    coawVar3 = coawVar;
                                                                    closeable10 = closeable8;
                                                                    try {
                                                                        cnyk cnykVar6 = (cnyk) objL2;
                                                                        feavVar10.d();
                                                                        fdciVar37.a = cnykVar6;
                                                                        fdciVar4 = fdciVar36;
                                                                        fdciVar5 = fdciVar33;
                                                                        obj2 = obj13;
                                                                        obj = obj14;
                                                                        instant = instant3;
                                                                        fdciVar6 = fdciVar35;
                                                                        str6 = str3;
                                                                        str4 = str;
                                                                        str5 = str2;
                                                                        coawVar9 = coawVar3;
                                                                        closeable2 = closeable10;
                                                                        if (fdciVar3.a == null) {
                                                                        }
                                                                    } catch (Throwable th4) {
                                                                        th3 = th4;
                                                                        feavVar10.d();
                                                                        throw th3;
                                                                    }
                                                                } catch (Throwable th5) {
                                                                    th3 = th5;
                                                                    feavVar10 = feavVar9;
                                                                    feavVar10.d();
                                                                    throw th3;
                                                                }
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            feavVar8.d();
                                                            throw th;
                                                        }
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        feavVar8 = feavVar7;
                                                        feavVar8.d();
                                                        throw th;
                                                    }
                                                    coawVar5 = this;
                                                    fdciVar28 = fdciVar20;
                                                    str3 = str6;
                                                    coatVar3 = coatVar;
                                                    fdciVar38 = fdciVar23;
                                                } else {
                                                    coawVar3 = this;
                                                    fdciVar28 = fdciVar20;
                                                    fdci fdciVar43 = fdciVar23;
                                                    str3 = str6;
                                                    cnyzVar2 = cnyzVar;
                                                    fdciVar5 = fdciVar24;
                                                    cnykVar2 = null;
                                                    cnxbVar6 = cnxbVar4;
                                                    fdciVar30 = fdciVar43;
                                                    fdciVar4 = fdciVar28;
                                                    feavVar7.d();
                                                    fdciVar22.a = cnykVar2;
                                                    if (fdciVar30.a != null) {
                                                        fdciVar3 = fdciVar30;
                                                        obj = cnxbVar6;
                                                        obj2 = obj7;
                                                        fdciVar6 = fdciVar21;
                                                        str6 = str3;
                                                        str4 = str;
                                                        closeable10 = closeable7;
                                                    }
                                                    str5 = str2;
                                                    coawVar9 = coawVar3;
                                                    closeable2 = closeable10;
                                                    if (fdciVar3.a == null) {
                                                    }
                                                }
                                            } catch (Throwable th8) {
                                                th = th8;
                                            }
                                        } catch (Throwable th9) {
                                            th = th9;
                                            closeable = closeable7;
                                            try {
                                                throw th;
                                            } catch (Throwable th10) {
                                                fczl.a(closeable, th);
                                                throw th10;
                                            }
                                        }
                                        obj15 = obj6;
                                    } catch (Throwable th11) {
                                        th2 = th11;
                                        closeable6 = closeable7;
                                        try {
                                            throw th2;
                                        } catch (Throwable th12) {
                                            fczl.a(closeable5, th2);
                                            throw th12;
                                        }
                                    }
                                } catch (Throwable th13) {
                                    th2 = th13;
                                    closeable5 = eieuVarH;
                                    closeable6 = closeable11;
                                    throw th2;
                                }
                                cnyzVar5.getClass();
                                coay.c(cqbdVarA, cnyzVar5, "syncId");
                                cqbdVarA.A("syncBatch", cobmVar);
                                cqbdVarA.r();
                                cnxtVar = (cnxt) fdciVar4.a;
                                eieuVarH = eiiy.h("MergingForwardSyncWorkOrganizer#processOneBatch");
                            } else {
                                cnyz cnyzVar18 = ((cnyk) fdciVar3.a).c;
                                if (cnyzVar18 == null) {
                                    cnyzVar18 = cnyz.a;
                                }
                                evqs evqsVar6 = cnyzVar18.e;
                                fdciVar6.a = coawVar9.b.f();
                                Object obj22 = fdciVar6.a;
                                if (obj22 == null) {
                                    fdbq.c(str5);
                                    instant7 = null;
                                } else {
                                    instant7 = (Instant) obj22;
                                }
                                instantPlus = instant7.plus(cnrt.b());
                                feavVar5 = coawVar9.t;
                                coatVar.a = obj;
                                coatVar.b = closeable2;
                                coatVar.k = fdciVar3;
                                coatVar.c = fdciVar4;
                                coatVar.l = fdciVar6;
                                coatVar.m = fdciVar3;
                                coatVar.n = fdciVar5;
                                coatVar.o = instantPlus;
                                coatVar.d = evqsVar6;
                                coatVar.e = feavVar5;
                                coatVar.f = null;
                                coatVar.g = null;
                                coatVar.j = 4;
                                if (feavVar5.b(coatVar) == fcylVar4) {
                                    return fcylVar4;
                                }
                                coat coatVar4 = coatVar;
                                fdciVar11 = fdciVar4;
                                obj3 = evqsVar6;
                                coatVar2 = coatVar4;
                                Object obj23 = obj;
                                fdciVar10 = fdciVar5;
                                r3 = obj23;
                                fdciVar9 = fdciVar3;
                                closeable3 = closeable2;
                                fdciVar7 = fdciVar6;
                                fdciVar8 = fdciVar9;
                                try {
                                    try {
                                        Object obj24 = fdciVar8.a;
                                        obj24.getClass();
                                        cnyk cnykVar7 = (cnyk) obj24;
                                        obj17 = fdciVar7.a;
                                        if (obj17 != null) {
                                            fdbq.c(str5);
                                            instant6 = null;
                                        } else {
                                            instant6 = (Instant) obj17;
                                        }
                                        Object obj25 = fdciVar10.a;
                                        obj25.getClass();
                                        UUID uuid4 = (UUID) obj25;
                                        coatVar2.a = r3;
                                        coatVar2.b = closeable3;
                                        coatVar2.k = fdciVar8;
                                        coatVar2.c = fdciVar11;
                                        coatVar2.l = fdciVar7;
                                        coatVar2.m = fdciVar9;
                                        coatVar2.n = fdciVar10;
                                        coatVar2.o = instantPlus;
                                        coatVar2.d = obj3;
                                        coatVar2.e = feavVar5;
                                        coatVar2.j = 5;
                                        objH2 = r1.h(cnykVar7, r3, instant, uuid4, coatVar2);
                                        if (objH2 != fcylVar4) {
                                            return fcylVar4;
                                        }
                                        try {
                                            obj4 = obj3;
                                            objL2 = objH2;
                                            obj5 = r3;
                                            coatVar = coatVar2;
                                            feavVar6 = feavVar5;
                                            fdciVar13 = fdciVar41;
                                            fdciVar12 = fdciVar40;
                                            coawVar8 = r1;
                                            try {
                                                feavVar6.d();
                                                fdciVar9.a = cnykVar;
                                                ((cnrp) coawVar8.o.b()).d();
                                                fdciVar4 = fdciVar13;
                                                fdciVar16 = fdciVar7;
                                                fdciVar39 = fdciVar14;
                                                closeable11 = closeable4;
                                                r12 = obj5;
                                                instant5 = instantPlus;
                                                fdciVar15 = fdciVar12;
                                                obj2 = obj4;
                                                coawVar7 = coawVar8;
                                                cnyk cnykVar52 = (cnyk) fdciVar39.a;
                                                cnxt cnxtVar22 = (cnxt) fdciVar4.a;
                                                if (instant5 == null) {
                                                }
                                                Object obj182 = fdciVar15.a;
                                                obj182.getClass();
                                                UUID uuid22 = (UUID) obj182;
                                                str = str4;
                                                cnyzVar4 = cnykVar52.c;
                                                if (cnyzVar4 == null) {
                                                }
                                                cnyzVar4.getClass();
                                                str2 = str5;
                                                if (cobq.a(cnyzVar4) != 3) {
                                                }
                                                cqbd cqbdVarA2 = coawVar7.p.a();
                                                cqbdVarA2.I("Next sync batch");
                                                cnyzVar5 = ((cnyk) fdciVar39.a).c;
                                                if (cnyzVar5 == null) {
                                                }
                                                cnyzVar5.getClass();
                                                coay.c(cqbdVarA2, cnyzVar5, "syncId");
                                                cqbdVarA2.A("syncBatch", cobmVar);
                                                cqbdVarA2.r();
                                                cnxtVar = (cnxt) fdciVar4.a;
                                                eieuVarH = eiiy.h("MergingForwardSyncWorkOrganizer#processOneBatch");
                                                coatVar.a = r12;
                                                coatVar.b = closeable11;
                                                coatVar.k = fdciVar39;
                                                coatVar.c = fdciVar4;
                                                coatVar.l = fdciVar16;
                                                coatVar.m = fdciVar4;
                                                coatVar.n = fdciVar15;
                                                coatVar.o = instant5;
                                                Object obj192 = obj16;
                                                coatVar.d = obj192;
                                                coatVar.e = cobmVar;
                                                coatVar.f = cnxtVar;
                                                coatVar.g = eieuVarH;
                                                coatVar.j = 6;
                                                objB = r12.b(cobmVar, coatVar);
                                                fcylVar3 = fcylVar2;
                                                if (objB == fcylVar3) {
                                                }
                                            } catch (Throwable th14) {
                                                th = th14;
                                                feavVar6.d();
                                                throw th;
                                            }
                                        } catch (Throwable th15) {
                                            th = th15;
                                            closeable = closeable4;
                                            throw th;
                                        }
                                        cnyk cnykVar8 = (cnyk) objL2;
                                    } catch (Throwable th16) {
                                        th = th16;
                                        feavVar6 = feavVar5;
                                        feavVar6.d();
                                        throw th;
                                    }
                                    r1 = this;
                                    fdciVar14 = fdciVar8;
                                    fdciVar40 = fdciVar10;
                                    Instant instant14 = instant6;
                                    closeable4 = closeable3;
                                    fdciVar41 = fdciVar11;
                                } catch (Throwable th17) {
                                    th = th17;
                                    closeable4 = closeable3;
                                }
                            }
                        } catch (Throwable th18) {
                            th = th18;
                            feavVar = feavVar2;
                            feavVar.d();
                            throw th;
                        }
                        break;
                    case 1:
                        fdciVar = coatVar.l;
                        feav feavVar15 = (feav) coatVar.c;
                        fdci fdciVar44 = coatVar.k;
                        objH = coatVar.b;
                        ?? r62 = coatVar.a;
                        fctl.b(objL2);
                        fdciVar2 = fdciVar44;
                        feavVar2 = feavVar15;
                        cnxbVar2 = r62;
                        coatVar.a = cnxbVar2;
                        coatVar.b = objH;
                        coatVar.k = fdciVar2;
                        coatVar.c = feavVar2;
                        coatVar.l = fdciVar;
                        coatVar.j = 2;
                        objI = coawVar10.i(coatVar);
                        if (objI != fcylVar4) {
                        }
                        break;
                    case 2:
                        fdciVar = coatVar.l;
                        feav feavVar16 = (feav) coatVar.c;
                        fdciVar3 = coatVar.k;
                        r6 = coatVar.b;
                        obj = coatVar.a;
                        fctl.b(objL2);
                        feavVar3 = feavVar16;
                        cnykVar = (cnyk) objL2;
                        feavVar4 = feavVar3;
                        if (cnykVar == null) {
                        }
                        closeable2 = r6;
                        feavVar4.d();
                        fdciVar.a = cnykVar;
                        fdciVar4 = new fdci();
                        fdciVar5 = new fdci();
                        fdciVar5.a = UUID.randomUUID();
                        fdciVar6 = new fdci();
                        obj2 = null;
                        instant = null;
                        coawVar9 = coawVar10;
                        if (fdciVar3.a == null) {
                        }
                        break;
                    case 3:
                        fdciVar = coatVar.l;
                        feav feavVar17 = (feav) coatVar.c;
                        fdciVar3 = coatVar.k;
                        r6 = coatVar.b;
                        obj = coatVar.a;
                        fctl.b(objL2);
                        r4 = feavVar17;
                        cnykVar = (cnyk) objL2;
                        feavVar4 = r4;
                        closeable2 = r6;
                        feavVar4.d();
                        fdciVar.a = cnykVar;
                        fdciVar4 = new fdci();
                        fdciVar5 = new fdci();
                        fdciVar5.a = UUID.randomUUID();
                        fdciVar6 = new fdci();
                        obj2 = null;
                        instant = null;
                        coawVar9 = coawVar10;
                        if (fdciVar3.a == null) {
                        }
                        break;
                    case 4:
                        feav feavVar18 = (feav) coatVar.e;
                        Object obj26 = coatVar.d;
                        Instant instant15 = coatVar.o;
                        fdci fdciVar45 = coatVar.n;
                        fdci fdciVar46 = coatVar.m;
                        fdci fdciVar47 = coatVar.l;
                        fdci fdciVar48 = (fdci) coatVar.c;
                        fdci fdciVar49 = coatVar.k;
                        ?? r15 = coatVar.b;
                        Object obj27 = coatVar.a;
                        fctl.b(objL2);
                        instantPlus = instant15;
                        closeable3 = r15;
                        fdciVar7 = fdciVar47;
                        obj3 = obj26;
                        fdciVar8 = fdciVar49;
                        fdciVar9 = fdciVar46;
                        fdciVar10 = fdciVar45;
                        coatVar2 = coatVar;
                        fdciVar11 = fdciVar48;
                        feavVar5 = feavVar18;
                        r3 = obj27;
                        Object obj242 = fdciVar8.a;
                        obj242.getClass();
                        cnyk cnykVar72 = (cnyk) obj242;
                        obj17 = fdciVar7.a;
                        if (obj17 != null) {
                        }
                        Object obj252 = fdciVar10.a;
                        obj252.getClass();
                        UUID uuid42 = (UUID) obj252;
                        coatVar2.a = r3;
                        coatVar2.b = closeable3;
                        coatVar2.k = fdciVar8;
                        coatVar2.c = fdciVar11;
                        coatVar2.l = fdciVar7;
                        coatVar2.m = fdciVar9;
                        coatVar2.n = fdciVar10;
                        coatVar2.o = instantPlus;
                        coatVar2.d = obj3;
                        coatVar2.e = feavVar5;
                        coatVar2.j = 5;
                        r1 = this;
                        fdciVar14 = fdciVar8;
                        fdciVar40 = fdciVar10;
                        Instant instant142 = instant6;
                        closeable4 = closeable3;
                        fdciVar41 = fdciVar11;
                        objH2 = r1.h(cnykVar72, r3, instant142, uuid42, coatVar2);
                        if (objH2 != fcylVar4) {
                        }
                        break;
                    case 5:
                        feav feavVar19 = (feav) coatVar.e;
                        Object obj28 = coatVar.d;
                        Instant instant16 = coatVar.o;
                        fdciVar12 = coatVar.n;
                        fdci fdciVar50 = coatVar.m;
                        fdci fdciVar51 = coatVar.l;
                        fdciVar13 = (fdci) coatVar.c;
                        fdci fdciVar52 = coatVar.k;
                        ?? r152 = coatVar.b;
                        Object obj29 = coatVar.a;
                        try {
                            fctl.b(objL2);
                            fdciVar14 = fdciVar52;
                            closeable4 = r152;
                            fdciVar9 = fdciVar50;
                            fdciVar7 = fdciVar51;
                            instantPlus = instant16;
                            obj4 = obj28;
                            obj5 = obj29;
                            feavVar6 = feavVar19;
                            coawVar8 = coawVar10;
                            cnyk cnykVar82 = (cnyk) objL2;
                            feavVar6.d();
                            fdciVar9.a = cnykVar82;
                            ((cnrp) coawVar8.o.b()).d();
                            fdciVar4 = fdciVar13;
                            fdciVar16 = fdciVar7;
                            fdciVar39 = fdciVar14;
                            closeable11 = closeable4;
                            r12 = obj5;
                            instant5 = instantPlus;
                            fdciVar15 = fdciVar12;
                            obj2 = obj4;
                            coawVar7 = coawVar8;
                            cnyk cnykVar522 = (cnyk) fdciVar39.a;
                            cnxt cnxtVar222 = (cnxt) fdciVar4.a;
                            if (instant5 == null) {
                            }
                            Object obj1822 = fdciVar15.a;
                            obj1822.getClass();
                            UUID uuid222 = (UUID) obj1822;
                            str = str4;
                            cnyzVar4 = cnykVar522.c;
                            if (cnyzVar4 == null) {
                            }
                            cnyzVar4.getClass();
                            str2 = str5;
                            if (cobq.a(cnyzVar4) != 3) {
                            }
                            cqbd cqbdVarA22 = coawVar7.p.a();
                            cqbdVarA22.I("Next sync batch");
                            cnyzVar5 = ((cnyk) fdciVar39.a).c;
                            if (cnyzVar5 == null) {
                            }
                            cnyzVar5.getClass();
                            coay.c(cqbdVarA22, cnyzVar5, "syncId");
                            cqbdVarA22.A("syncBatch", cobmVar);
                            cqbdVarA22.r();
                            cnxtVar = (cnxt) fdciVar4.a;
                            eieuVarH = eiiy.h("MergingForwardSyncWorkOrganizer#processOneBatch");
                            coatVar.a = r12;
                            coatVar.b = closeable11;
                            coatVar.k = fdciVar39;
                            coatVar.c = fdciVar4;
                            coatVar.l = fdciVar16;
                            coatVar.m = fdciVar4;
                            coatVar.n = fdciVar15;
                            coatVar.o = instant5;
                            Object obj1922 = obj16;
                            coatVar.d = obj1922;
                            coatVar.e = cobmVar;
                            coatVar.f = cnxtVar;
                            coatVar.g = eieuVarH;
                            coatVar.j = 6;
                            objB = r12.b(cobmVar, coatVar);
                            fcylVar3 = fcylVar2;
                            if (objB == fcylVar3) {
                            }
                        } catch (Throwable th19) {
                            th = th19;
                            feavVar6 = feavVar19;
                            feavVar6.d();
                            throw th;
                        }
                        break;
                    case 6:
                        Closeable closeable12 = (Closeable) coatVar.g;
                        cnxt cnxtVar6 = (cnxt) coatVar.f;
                        cobo coboVar2 = (cobo) coatVar.e;
                        obj6 = coatVar.d;
                        instant2 = coatVar.o;
                        fdciVar15 = coatVar.n;
                        fdci fdciVar53 = coatVar.m;
                        fdciVar16 = coatVar.l;
                        fdciVar17 = (fdci) coatVar.c;
                        fdci fdciVar54 = coatVar.k;
                        ?? r32 = coatVar.b;
                        ?? r33 = coatVar.a;
                        try {
                            fctl.b(objL2);
                            fcylVar = fcylVar4;
                            str = "syncUpperBoundTime";
                            fdciVar18 = fdciVar53;
                            str2 = "syncStartTime";
                            closeable7 = r32;
                            cnxbVar3 = r33;
                            cobmVar = coboVar2;
                            closeable5 = closeable12;
                            cnxtVar = cnxtVar6;
                            fdciVar19 = fdciVar54;
                            coawVar6 = coawVar10;
                            cnxt cnxtVar32 = (cnxt) objL2;
                            obj15 = obj6;
                            fczl.a(closeable5, null);
                            fdciVar18.a = cnxtVar32;
                            if (cobmVar instanceof cobm) {
                            }
                            cnxt cnxtVar42 = (cnxt) fdciVar17.a;
                            if (cnxtVar != null) {
                                fdciVar17.a = cnxt.a((cnxt) fdciVar17.a, cnxu.f);
                                break;
                            }
                            cqbd cqbdVarC4 = coawVar6.p.c();
                            cqbdVarC4.I(a.h(((cnxt) fdciVar17.a).a, "Sync batch complete with status [", str6));
                            cnyzVar3 = ((cnyk) fdciVar19.a).c;
                            if (cnyzVar3 == null) {
                            }
                            cnyzVar3.getClass();
                            coay.c(cqbdVarC4, cnyzVar3, "syncId");
                            coay.b(cqbdVarC4, cobmVar);
                            cqbdVarC4.A("batchStats", fdciVar17.a);
                            cqbdVarC4.r();
                            cnyzVar = ((cnyk) fdciVar19.a).c;
                            if (cnyzVar == null) {
                            }
                            cnyzVar.getClass();
                            fdciVar15.a = UUID.randomUUID();
                            feavVar12 = coawVar6.t;
                            coatVar.a = cnxbVar3;
                            coatVar.b = closeable7;
                            coatVar.k = fdciVar19;
                            coatVar.c = fdciVar17;
                            coatVar.l = fdciVar16;
                            coatVar.m = fdciVar19;
                            coatVar.n = fdciVar15;
                            coatVar.o = instant2;
                            coatVar.d = obj15;
                            coatVar.e = cobmVar;
                            coatVar.f = cnyzVar;
                            coatVar.g = feavVar12;
                            coatVar.j = 7;
                            fcylVar4 = fcylVar;
                            if (feavVar12.b(coatVar) != fcylVar4) {
                            }
                        } catch (Throwable th20) {
                            closeable5 = closeable12;
                            th2 = th20;
                            closeable6 = r32;
                            throw th2;
                        }
                        break;
                    case 7:
                        feav feavVar20 = (feav) coatVar.g;
                        cnyz cnyzVar19 = (cnyz) coatVar.f;
                        cobo coboVar3 = (cobo) coatVar.e;
                        Object obj30 = coatVar.d;
                        Instant instant17 = coatVar.o;
                        fdci fdciVar55 = coatVar.n;
                        fdci fdciVar56 = coatVar.m;
                        fdci fdciVar57 = coatVar.l;
                        fdci fdciVar58 = (fdci) coatVar.c;
                        fdci fdciVar59 = coatVar.k;
                        ?? r34 = coatVar.b;
                        ?? r35 = coatVar.a;
                        try {
                            fctl.b(objL2);
                            cnyzVar = cnyzVar19;
                            str = "syncUpperBoundTime";
                            str2 = "syncStartTime";
                            fdciVar20 = fdciVar58;
                            closeable7 = r34;
                            obj7 = obj30;
                            fdciVar21 = fdciVar57;
                            cnxbVar4 = r35;
                            coboVar = coboVar3;
                            fdciVar22 = fdciVar56;
                            fdciVar23 = fdciVar59;
                            fdciVar24 = fdciVar55;
                            instant = instant17;
                            feavVar7 = feavVar20;
                            cnykVar3 = (cnyk) fdciVar23.a;
                            if (cnykVar3 == null) {
                            }
                        } catch (Throwable th21) {
                            th = th21;
                            closeable = r34;
                            throw th;
                        }
                        break;
                    case 8:
                        feav feavVar21 = (feav) coatVar.f;
                        cnyzVar2 = (cnyz) coatVar.e;
                        obj8 = coatVar.d;
                        Instant instant18 = coatVar.o;
                        fdciVar25 = coatVar.n;
                        fdci fdciVar60 = coatVar.m;
                        fdciVar26 = coatVar.l;
                        fdci fdciVar61 = (fdci) coatVar.c;
                        fdciVar27 = coatVar.k;
                        ?? r36 = coatVar.b;
                        ?? r37 = coatVar.a;
                        try {
                            fctl.b(objL2);
                            str3 = "]";
                            str = "syncUpperBoundTime";
                            str2 = "syncStartTime";
                            fdciVar28 = fdciVar61;
                            closeable7 = r36;
                            fdciVar22 = fdciVar60;
                            instant = instant18;
                            cnxbVar5 = r37;
                            feavVar8 = feavVar21;
                            coawVar4 = coawVar10;
                            fdci fdciVar422 = fdciVar25;
                            feavVar7 = feavVar8;
                            fdciVar5 = fdciVar422;
                            obj7 = obj8;
                            cnxbVar6 = cnxbVar5;
                            fdciVar30 = fdciVar27;
                            cnykVar2 = (cnyk) objL2;
                            fdciVar21 = fdciVar26;
                            coawVar3 = coawVar4;
                            fdciVar4 = fdciVar28;
                            feavVar7.d();
                            fdciVar22.a = cnykVar2;
                            if (fdciVar30.a != null) {
                            }
                            str5 = str2;
                            coawVar9 = coawVar3;
                            closeable2 = closeable10;
                            if (fdciVar3.a == null) {
                            }
                        } catch (Throwable th22) {
                            th = th22;
                            feavVar8 = feavVar21;
                            feavVar8.d();
                            throw th;
                        }
                        break;
                    case 9:
                        Object obj31 = coatVar.d;
                        Instant instant19 = coatVar.o;
                        fdciVar29 = coatVar.n;
                        fdciVar30 = coatVar.m;
                        fdciVar31 = coatVar.l;
                        fdci fdciVar62 = (fdci) coatVar.c;
                        fdciVar32 = coatVar.k;
                        ?? r153 = coatVar.b;
                        obj9 = coatVar.a;
                        fctl.b(objL2);
                        str3 = "]";
                        str = "syncUpperBoundTime";
                        fdciVar4 = fdciVar62;
                        str2 = "syncStartTime";
                        instant = instant19;
                        obj10 = obj31;
                        coawVar2 = coawVar10;
                        closeable9 = r153;
                        feavVar11 = coawVar2.t;
                        coatVar.a = obj9;
                        coatVar.b = closeable9;
                        coatVar.k = fdciVar32;
                        coatVar.c = fdciVar4;
                        coatVar.l = fdciVar31;
                        coatVar.m = fdciVar30;
                        coatVar.n = fdciVar29;
                        coatVar.o = instant;
                        coatVar.d = obj10;
                        coatVar.e = feavVar11;
                        coatVar.j = 10;
                        if (feavVar11.b(coatVar) != fcylVar4) {
                        }
                        break;
                    case 10:
                        feav feavVar22 = (feav) coatVar.e;
                        Object obj32 = coatVar.d;
                        Instant instant20 = coatVar.o;
                        fdciVar33 = coatVar.n;
                        fdciVar34 = coatVar.m;
                        fdci fdciVar63 = coatVar.l;
                        fdci fdciVar64 = (fdci) coatVar.c;
                        fdci fdciVar65 = coatVar.k;
                        ?? r154 = coatVar.b;
                        obj11 = coatVar.a;
                        fctl.b(objL2);
                        str3 = "]";
                        str = "syncUpperBoundTime";
                        fdciVar4 = fdciVar64;
                        str2 = "syncStartTime";
                        fdciVar32 = fdciVar65;
                        fdciVar35 = fdciVar63;
                        instant = instant20;
                        obj12 = obj32;
                        feavVar9 = feavVar22;
                        coawVar = coawVar10;
                        closeable8 = r154;
                        coatVar.a = obj11;
                        coatVar.b = closeable8;
                        coatVar.k = fdciVar32;
                        coatVar.c = fdciVar4;
                        coatVar.l = fdciVar35;
                        coatVar.m = fdciVar34;
                        coatVar.n = fdciVar33;
                        coatVar.o = instant;
                        coatVar.d = obj12;
                        coatVar.e = feavVar9;
                        coatVar.j = 11;
                        objL = coawVar.l(coatVar);
                        if (objL != fcylVar4) {
                        }
                        break;
                    case 11:
                        feav feavVar23 = (feav) coatVar.e;
                        Object obj33 = coatVar.d;
                        Instant instant21 = coatVar.o;
                        fdci fdciVar66 = coatVar.n;
                        fdci fdciVar67 = coatVar.m;
                        fdciVar35 = coatVar.l;
                        fdciVar36 = (fdci) coatVar.c;
                        fdci fdciVar68 = coatVar.k;
                        ?? r155 = coatVar.b;
                        Object obj34 = coatVar.a;
                        try {
                            fctl.b(objL2);
                            str3 = "]";
                            str = "syncUpperBoundTime";
                            str2 = "syncStartTime";
                            fdciVar37 = fdciVar67;
                            obj13 = obj33;
                            fdciVar3 = fdciVar68;
                            instant3 = instant21;
                            fdciVar33 = fdciVar66;
                            obj14 = obj34;
                            feavVar10 = feavVar23;
                            coawVar3 = coawVar10;
                            closeable10 = r155;
                            cnyk cnykVar62 = (cnyk) objL2;
                            feavVar10.d();
                            fdciVar37.a = cnykVar62;
                            fdciVar4 = fdciVar36;
                            fdciVar5 = fdciVar33;
                            obj2 = obj13;
                            obj = obj14;
                            instant = instant3;
                            fdciVar6 = fdciVar35;
                            str6 = str3;
                            str4 = str;
                            str5 = str2;
                            coawVar9 = coawVar3;
                            closeable2 = closeable10;
                            if (fdciVar3.a == null) {
                            }
                        } catch (Throwable th23) {
                            th3 = th23;
                            feavVar10 = feavVar23;
                            feavVar10.d();
                            throw th3;
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th24) {
                th = th24;
                closeable = closeable6;
            }
        } catch (Throwable th25) {
            th = th25;
            feavVar = r4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cnyi
    public final void c(Instant instant) {
        if (this.d) {
            this.p.p(a.h(instant, "New message inserted at timestamp [", "] while sync in progress"));
            this.s.add(instant);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cnyi
    public final boolean d() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        cnzw cnzwVar;
        if (fcxyVar instanceof cnzw) {
            cnzwVar = (cnzw) fcxyVar;
            int i = cnzwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnzwVar.c = i - Integer.MIN_VALUE;
            } else {
                cnzwVar = new cnzw(this, fcxyVar);
            }
        }
        Object objC = cnzwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cnzwVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            coaf coafVar = this.u;
            fdap fdapVar = new fdap() { // from class: cnzp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    cnze cnzeVar = (cnze) obj;
                    cnzeVar.getClass();
                    cnyl cnylVar = cnzeVar.a;
                    cnylVar.copyOnWrite();
                    cnza cnzaVar = (cnza) cnylVar.instance;
                    cnza cnzaVar2 = cnza.a;
                    cnzaVar.d = null;
                    cnzaVar.b &= -2;
                    return fctx.a;
                }
            };
            cnzwVar.c = 1;
            objC = coafVar.c(fdapVar, cnzwVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00f3, code lost:
    
        if (defpackage.fdxs.c(r2, r3) != r4) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x013e, code lost:
    
        if (defpackage.fdxs.c(r2, r3) == r4) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x015f, code lost:
    
        if (q(r1, r5, r3) != r4) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(cnyk cnykVar, cnxu cnxuVar, fcxy fcxyVar) throws Throwable {
        cnzx cnzxVar;
        cnxu cnxuVar2;
        eiju eijuVar;
        cnxu cnxuVar3;
        cnyk cnykVar2;
        eiju eijuVar2;
        cnyp cnypVar;
        cnyk cnykVar3;
        cnxu cnxuVar4;
        cnyk cnykVar4;
        cnyk cnykVar5 = cnykVar;
        if (fcxyVar instanceof cnzx) {
            cnzxVar = (cnzx) fcxyVar;
            int i = cnzxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnzxVar.c = i - Integer.MIN_VALUE;
            } else {
                cnzxVar = new cnzx(this, fcxyVar);
            }
        }
        Object obj = cnzxVar.a;
        Object obj2 = fcyl.a;
        int i2 = cnzxVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            fcsu fcsuVar = this.g;
            cnxa cnxaVar = (cnxa) fcsuVar.b();
            evvp evvpVar = cnykVar5.d;
            if (evvpVar == null) {
                evvpVar = evvp.a;
            }
            crqv crqvVar = cnxaVar.e;
            final Instant instantD = evwz.d(evvpVar);
            crqvVar.k("last_sync_time_millis", instantD.toEpochMilli());
            eiju eijuVarH = cnxaVar.g.j(new ejvr() { // from class: cnwx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj3) {
                    cczi ccziVar = cnxa.a;
                    cnwk cnwkVar = (cnwk) ((cnwl) obj3).toBuilder();
                    evvp evvpVarB = evwz.b(instantD);
                    cnwkVar.copyOnWrite();
                    cnwl cnwlVar = (cnwl) cnwkVar.instance;
                    evvpVarB.getClass();
                    cnwlVar.e = evvpVarB;
                    cnwlVar.b |= 4;
                    return (cnwl) cnwkVar.build();
                }
            }).h(new ejvr() { // from class: cnwy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj3) {
                    cczi ccziVar = cnxa.a;
                    return null;
                }
            }, cnxaVar.h);
            cnyz cnyzVar = cnykVar5.c;
            if (cnyzVar == null) {
                cnyzVar = cnyz.a;
            }
            cnyzVar.getClass();
            if (cobt.e(cnyzVar)) {
                cnxa cnxaVar2 = (cnxa) fcsuVar.b();
                evvp evvpVar2 = cnykVar5.d;
                if (evvpVar2 == null) {
                    evvpVar2 = evvp.a;
                }
                crqv crqvVar2 = cnxaVar2.e;
                final Instant instantD2 = evwz.d(evvpVar2);
                crqvVar2.k("last_full_sync_time_millis", instantD2.toEpochMilli());
                eiju eijuVarH2 = cnxaVar2.g.j(new ejvr() { // from class: cnwm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj3) {
                        cnwl cnwlVar = (cnwl) obj3;
                        cczi ccziVar = cnxa.a;
                        cnwk cnwkVar = (cnwk) cnwlVar.toBuilder();
                        Instant instant = instantD2;
                        evvp evvpVarB = evwz.b(instant);
                        cnwkVar.copyOnWrite();
                        cnwl cnwlVar2 = (cnwl) cnwkVar.instance;
                        evvpVarB.getClass();
                        cnwlVar2.d = evvpVarB;
                        cnwlVar2.b |= 2;
                        if ((cnwlVar.b & 8) == 0) {
                            evvp evvpVarB2 = evwz.b(instant);
                            cnwkVar.copyOnWrite();
                            cnwl cnwlVar3 = (cnwl) cnwkVar.instance;
                            evvpVarB2.getClass();
                            cnwlVar3.f = evvpVarB2;
                            cnwlVar3.b |= 8;
                        }
                        return (cnwl) cnwkVar.build();
                    }
                }).h(new ejvr() { // from class: cnwt
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj3) {
                        cczi ccziVar = cnxa.a;
                        return null;
                    }
                }, cnxaVar2.h);
                cnzxVar.d = cnykVar5;
                cnxuVar2 = cnxuVar;
                cnzxVar.e = cnxuVar2;
                cnzxVar.f = eijuVarH;
                cnzxVar.c = 1;
            } else {
                cnxuVar2 = cnxuVar;
            }
            eijuVar = eijuVarH;
            cnxuVar3 = cnxuVar2;
        } else if (i2 == 1) {
            eiju eijuVar3 = cnzxVar.f;
            cnxuVar3 = cnzxVar.e;
            cnyk cnykVar6 = cnzxVar.d;
            fctl.b(obj);
            eijuVar = eijuVar3;
            cnykVar5 = cnykVar6;
        } else if (i2 == 2) {
            eijuVar2 = cnzxVar.f;
            cnxuVar3 = cnzxVar.e;
            cnykVar2 = cnzxVar.d;
            fctl.b(obj);
            cnypVar = (cnyp) obj;
            if (cnypVar != null) {
                cnyk cnykVar7 = cnypVar.c;
                if (cnykVar7 == null) {
                    cnykVar7 = cnyk.a;
                }
                if (cnykVar7 != null) {
                    cnyz cnyzVar2 = cnykVar7.c;
                    if (cnyzVar2 == null) {
                        cnyzVar2 = cnyz.a;
                    }
                    if (cnyzVar2 == null || !cobt.e(cnyzVar2)) {
                    }
                    cnykVar3 = cnykVar2;
                    eijuVar2.getClass();
                    cnzxVar.d = cnykVar3;
                    cnzxVar.e = cnxuVar3;
                    cnzxVar.f = null;
                    cnzxVar.c = 4;
                    if (fdxs.c(eijuVar2, cnzxVar) != obj2) {
                    }
                    return obj2;
                }
            }
            eiju eijuVarB = ((cnxa) this.g.b()).b(false);
            cnzxVar.d = cnykVar2;
            cnzxVar.e = cnxuVar3;
            cnzxVar.f = eijuVar2;
            cnzxVar.c = 3;
        } else {
            if (i2 == 3) {
                eijuVar2 = cnzxVar.f;
                cnxuVar3 = cnzxVar.e;
                cnykVar3 = cnzxVar.d;
                fctl.b(obj);
                eijuVar2.getClass();
                cnzxVar.d = cnykVar3;
                cnzxVar.e = cnxuVar3;
                cnzxVar.f = null;
                cnzxVar.c = 4;
                if (fdxs.c(eijuVar2, cnzxVar) != obj2) {
                    cnxuVar4 = cnxuVar3;
                    cnykVar4 = cnykVar3;
                    cnzxVar.d = null;
                    cnzxVar.e = null;
                    cnzxVar.c = 5;
                }
                return obj2;
            }
            if (i2 != 4) {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return fctx.a;
            }
            cnxuVar4 = cnzxVar.e;
            cnykVar4 = cnzxVar.d;
            fctl.b(obj);
            cnzxVar.d = null;
            cnzxVar.e = null;
            cnzxVar.c = 5;
        }
        cnzxVar.d = cnykVar5;
        cnzxVar.e = cnxuVar3;
        cnzxVar.f = eijuVar;
        cnzxVar.c = 2;
        Object objJ = j(cnzxVar);
        if (objJ != obj2) {
            cnykVar2 = cnykVar5;
            eijuVar2 = eijuVar;
            obj = objJ;
            cnypVar = (cnyp) obj;
            if (cnypVar != null) {
            }
            eiju eijuVarB2 = ((cnxa) this.g.b()).b(false);
            cnzxVar.d = cnykVar2;
            cnzxVar.e = cnxuVar3;
            cnzxVar.f = eijuVar2;
            cnzxVar.c = 3;
        }
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v6, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01fe, code lost:
    
        if (r3 == r6) goto L75;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01db A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0207 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(cnyk cnykVar, cobo coboVar, cnxt cnxtVar, UUID uuid, cnxb cnxbVar, fcxy fcxyVar) throws Throwable {
        cnzy cnzyVar;
        cobo coboVar2;
        cnyk cnykVar2;
        UUID uuid2;
        Object obj;
        int i;
        Integer numValueOf;
        Integer numValueOf2;
        cnxt cnxtVar2;
        cnyk cnykVar3;
        int i2;
        cnyk cnykVar4;
        cnxt cnxtVar3 = cnxtVar;
        if (fcxyVar instanceof cnzy) {
            cnzyVar = (cnzy) fcxyVar;
            int i3 = cnzyVar.d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cnzyVar.d = i3 - Integer.MIN_VALUE;
            } else {
                cnzyVar = new cnzy(this, fcxyVar);
            }
        }
        Object objK = cnzyVar.b;
        Object obj2 = fcyl.a;
        int i4 = cnzyVar.d;
        if (i4 == 0) {
            fctl.b(objK);
            if (!z(cnxtVar3) && cnxtVar3.c == null) {
                throw new IllegalStateException("Found non-final batchStats with null lastScannedMessageTime");
            }
            if (cnxtVar3.a == cnxu.b) {
                return cnykVar;
            }
            cnzyVar.e = cnykVar;
            coboVar2 = coboVar;
            cnzyVar.a = coboVar2;
            cnzyVar.f = cnxtVar3;
            cnzyVar.g = uuid;
            cnzyVar.d = 1;
            Object objV = v(cnykVar, cnxtVar3, cnxbVar, cnzyVar);
            if (objV != obj2) {
                cnykVar2 = cnykVar;
                uuid2 = uuid;
                obj = objV;
            }
        }
        if (i4 == 1) {
            uuid2 = cnzyVar.g;
            cnxtVar3 = cnzyVar.f;
            Object obj3 = cnzyVar.a;
            cnykVar2 = cnzyVar.e;
            fctl.b(objK);
            obj = objK;
            coboVar2 = obj3;
        } else {
            if (i4 == 2) {
                fctl.b(objK);
                i2 = 3;
                cnzyVar.d = i2;
                Object objL = l(cnzyVar);
                return objL != obj2 ? obj2 : objL;
            }
            if (i4 == 3) {
                fctl.b(objK);
                return objK;
            }
            if (i4 != 4) {
                if (i4 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cnykVar3 = cnzyVar.e;
                fctl.b(objK);
                cnyk cnykVar5 = (cnyk) objK;
                return cnykVar5 != null ? cnykVar5 : cnykVar3;
            }
            cnykVar3 = cnzyVar.e;
            fctl.b(objK);
            cnykVar4 = (cnyk) objK;
            if (cnykVar4 == null) {
                return cnykVar4;
            }
            cnzyVar.e = cnykVar3;
            cnzyVar.d = 5;
            objK = t(cnykVar3, cnzyVar);
        }
        cnyk cnykVar6 = (cnyk) obj;
        cnxu cnxuVar = cnxtVar3.a;
        if (cnxuVar == cnxu.a && !cnxtVar3.b) {
            i = 2;
        } else {
            if (cnxuVar != cnxu.b) {
                i = 1;
                cnxv cnxvVar = (cnxv) this.n.b();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
                Intent intentRegisterReceiver = cnxvVar.a.registerReceiver(null, intentFilter);
                numValueOf = intentRegisterReceiver == null ? Integer.valueOf(intentRegisterReceiver.getIntExtra("temperature", Integer.MIN_VALUE)) : null;
                if (numValueOf != null) {
                    if (numValueOf.intValue() == Integer.MIN_VALUE) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        numValueOf2 = Integer.valueOf(numValueOf.intValue() / 10);
                    }
                    cqbd cqbdVarA = this.p.a();
                    cqbdVarA.I(a.h(numValueOf2, "battery temp after batch [", "]"));
                    coay.b(cqbdVarA, coboVar2);
                    cqbdVarA.r();
                    cnuc cnucVar = (cnuc) this.j.b();
                    UUID uuidD = coboVar2.d();
                    UUID uuidC = coboVar2.c();
                    Duration duration = cnxtVar3.f;
                    Duration duration2 = cnxtVar3.g;
                    Optional optionalOfNullable = Optional.ofNullable(numValueOf2);
                    int i5 = ekgb.d;
                    ekgb ekgbVar = ekoe.a;
                    UUID uuid3 = uuid2;
                    final enpp enppVar = (enpp) enpr.a.createBuilder();
                    evqs evqsVarA = cnru.a(uuidC);
                    enppVar.copyOnWrite();
                    cnxtVar2 = cnxtVar3;
                    enpr enprVar = (enpr) enppVar.instance;
                    enprVar.b |= 1;
                    enprVar.c = evqsVarA;
                    evqs evqsVarA2 = cnru.a(uuid3);
                    enppVar.copyOnWrite();
                    enpr enprVar2 = (enpr) enppVar.instance;
                    enprVar2.b |= 8;
                    enprVar2.f = evqsVarA2;
                    enppVar.copyOnWrite();
                    enpr enprVar3 = (enpr) enppVar.instance;
                    enprVar3.g = i - 1;
                    enprVar3.b |= 16;
                    evrj evrjVarA = evwz.a(duration);
                    enppVar.copyOnWrite();
                    enpr enprVar4 = (enpr) enppVar.instance;
                    evrjVarA.getClass();
                    enprVar4.d = evrjVarA;
                    enprVar4.b |= 2;
                    evrj evrjVarA2 = evwz.a(duration2);
                    enppVar.copyOnWrite();
                    enpr enprVar5 = (enpr) enppVar.instance;
                    evrjVarA2.getClass();
                    enprVar5.e = evrjVarA2;
                    enprVar5.b |= 4;
                    optionalOfNullable.ifPresent(new Consumer() { // from class: cnub
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj4) {
                            int iIntValue = ((Integer) obj4).intValue();
                            enpp enppVar2 = enppVar;
                            enppVar2.copyOnWrite();
                            enpr enprVar6 = (enpr) enppVar2.instance;
                            enpr enprVar7 = enpr.a;
                            enprVar6.b |= 32;
                            enprVar6.h = iIntValue;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    cnucVar.a.b(uuidD, ekgbVar, (enpr) enppVar.build());
                    if (z(cnxtVar2)) {
                        cnzyVar.e = null;
                        cnzyVar.a = null;
                        cnzyVar.f = null;
                        cnzyVar.g = null;
                        cnzyVar.d = 2;
                        if (f(cnykVar2, cnxuVar, cnzyVar) != obj2) {
                            i2 = 3;
                            cnzyVar.d = i2;
                            Object objL2 = l(cnzyVar);
                            if (objL2 != obj2) {
                            }
                        }
                    } else {
                        cnzyVar.e = cnykVar6;
                        cnzyVar.a = null;
                        cnzyVar.f = null;
                        cnzyVar.g = null;
                        cnzyVar.d = 4;
                        objK = k(cnykVar6, cnzyVar);
                        if (objK != obj2) {
                            cnykVar3 = cnykVar6;
                            cnykVar4 = (cnyk) objK;
                            if (cnykVar4 == null) {
                            }
                        }
                    }
                }
                numValueOf2 = null;
                cqbd cqbdVarA2 = this.p.a();
                cqbdVarA2.I(a.h(numValueOf2, "battery temp after batch [", "]"));
                coay.b(cqbdVarA2, coboVar2);
                cqbdVarA2.r();
                cnuc cnucVar2 = (cnuc) this.j.b();
                UUID uuidD2 = coboVar2.d();
                UUID uuidC2 = coboVar2.c();
                Duration duration3 = cnxtVar3.f;
                Duration duration22 = cnxtVar3.g;
                Optional optionalOfNullable2 = Optional.ofNullable(numValueOf2);
                int i52 = ekgb.d;
                ekgb ekgbVar2 = ekoe.a;
                UUID uuid32 = uuid2;
                final enpp enppVar2 = (enpp) enpr.a.createBuilder();
                evqs evqsVarA3 = cnru.a(uuidC2);
                enppVar2.copyOnWrite();
                cnxtVar2 = cnxtVar3;
                enpr enprVar6 = (enpr) enppVar2.instance;
                enprVar6.b |= 1;
                enprVar6.c = evqsVarA3;
                evqs evqsVarA22 = cnru.a(uuid32);
                enppVar2.copyOnWrite();
                enpr enprVar22 = (enpr) enppVar2.instance;
                enprVar22.b |= 8;
                enprVar22.f = evqsVarA22;
                enppVar2.copyOnWrite();
                enpr enprVar32 = (enpr) enppVar2.instance;
                enprVar32.g = i - 1;
                enprVar32.b |= 16;
                evrj evrjVarA3 = evwz.a(duration3);
                enppVar2.copyOnWrite();
                enpr enprVar42 = (enpr) enppVar2.instance;
                evrjVarA3.getClass();
                enprVar42.d = evrjVarA3;
                enprVar42.b |= 2;
                evrj evrjVarA22 = evwz.a(duration22);
                enppVar2.copyOnWrite();
                enpr enprVar52 = (enpr) enppVar2.instance;
                evrjVarA22.getClass();
                enprVar52.e = evrjVarA22;
                enprVar52.b |= 4;
                optionalOfNullable2.ifPresent(new Consumer() { // from class: cnub
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj4) {
                        int iIntValue = ((Integer) obj4).intValue();
                        enpp enppVar22 = enppVar2;
                        enppVar22.copyOnWrite();
                        enpr enprVar62 = (enpr) enppVar22.instance;
                        enpr enprVar7 = enpr.a;
                        enprVar62.b |= 32;
                        enprVar62.h = iIntValue;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                cnucVar2.a.b(uuidD2, ekgbVar2, (enpr) enppVar2.build());
                if (z(cnxtVar2)) {
                }
            }
            i = 3;
        }
        cnxv cnxvVar2 = (cnxv) this.n.b();
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("android.intent.action.BATTERY_CHANGED");
        Intent intentRegisterReceiver2 = cnxvVar2.a.registerReceiver(null, intentFilter2);
        if (intentRegisterReceiver2 == null) {
        }
        if (numValueOf != null) {
        }
        numValueOf2 = null;
        cqbd cqbdVarA22 = this.p.a();
        cqbdVarA22.I(a.h(numValueOf2, "battery temp after batch [", "]"));
        coay.b(cqbdVarA22, coboVar2);
        cqbdVarA22.r();
        cnuc cnucVar22 = (cnuc) this.j.b();
        UUID uuidD22 = coboVar2.d();
        UUID uuidC22 = coboVar2.c();
        Duration duration32 = cnxtVar3.f;
        Duration duration222 = cnxtVar3.g;
        Optional optionalOfNullable22 = Optional.ofNullable(numValueOf2);
        int i522 = ekgb.d;
        ekgb ekgbVar22 = ekoe.a;
        UUID uuid322 = uuid2;
        final enpp enppVar22 = (enpp) enpr.a.createBuilder();
        evqs evqsVarA32 = cnru.a(uuidC22);
        enppVar22.copyOnWrite();
        cnxtVar2 = cnxtVar3;
        enpr enprVar62 = (enpr) enppVar22.instance;
        enprVar62.b |= 1;
        enprVar62.c = evqsVarA32;
        evqs evqsVarA222 = cnru.a(uuid322);
        enppVar22.copyOnWrite();
        enpr enprVar222 = (enpr) enppVar22.instance;
        enprVar222.b |= 8;
        enprVar222.f = evqsVarA222;
        enppVar22.copyOnWrite();
        enpr enprVar322 = (enpr) enppVar22.instance;
        enprVar322.g = i - 1;
        enprVar322.b |= 16;
        evrj evrjVarA32 = evwz.a(duration32);
        enppVar22.copyOnWrite();
        enpr enprVar422 = (enpr) enppVar22.instance;
        evrjVarA32.getClass();
        enprVar422.d = evrjVarA32;
        enprVar422.b |= 2;
        evrj evrjVarA222 = evwz.a(duration222);
        enppVar22.copyOnWrite();
        enpr enprVar522 = (enpr) enppVar22.instance;
        evrjVarA222.getClass();
        enprVar522.e = evrjVarA222;
        enprVar522.b |= 4;
        optionalOfNullable22.ifPresent(new Consumer() { // from class: cnub
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj4) {
                int iIntValue = ((Integer) obj4).intValue();
                enpp enppVar222 = enppVar22;
                enppVar222.copyOnWrite();
                enpr enprVar622 = (enpr) enppVar222.instance;
                enpr enprVar7 = enpr.a;
                enprVar622.b |= 32;
                enprVar622.h = iIntValue;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        cnucVar22.a.b(uuidD22, ekgbVar22, (enpr) enppVar22.build());
        if (z(cnxtVar2)) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01d8, code lost:
    
        if (s(r10, r11, r0) != r1) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(cnyk cnykVar, cnxb cnxbVar, Instant instant, UUID uuid, fcxy fcxyVar) throws Throwable {
        coag coagVar;
        cnzc cnzcVarA;
        cnzc cnzcVar;
        Object obj;
        UUID uuid2;
        cnzc cnzcVar2;
        cnzc cnzcVarA2;
        cnxb cnxbVar2;
        Object obj2;
        cnzc cnzcVar3;
        UUID uuid3;
        fdce fdceVar;
        cnzc cnzcVar4;
        coaf coafVar;
        final cnyk cnykVarA;
        fdap fdapVar;
        cnyk cnykVar2;
        UUID uuid4;
        Object obj3;
        cnyj cnyjVar;
        final cnyk cnykVarA2;
        coaf coafVar2;
        fdap fdapVar2;
        cnyk cnykVar3;
        fdce fdceVar2;
        UUID uuid5;
        boolean z;
        if (fcxyVar instanceof coag) {
            coagVar = (coag) fcxyVar;
            int i = coagVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                coagVar.g = i - Integer.MIN_VALUE;
            } else {
                coagVar = new coag(this, fcxyVar);
            }
        }
        Object obj4 = coagVar.e;
        Object obj5 = fcyl.a;
        switch (coagVar.g) {
            case 0:
                fctl.b(obj4);
                if ((cnykVar.b & 8) == 0) {
                    cnzcVarA = cnzb.a((cnyj) cnykVar.toBuilder());
                    cnyz cnyzVarB = cnzcVarA.b();
                    coagVar.a = instant;
                    coagVar.b = uuid;
                    coagVar.c = cnzcVarA;
                    coagVar.d = cnzcVarA;
                    coagVar.h = cnzcVarA;
                    coagVar.g = 1;
                    Object objD = cnxbVar.d(cnyzVarB);
                    if (objD != obj5) {
                        cnzcVar = cnzcVarA;
                        obj = objD;
                        uuid2 = uuid;
                        cnzcVar2 = cnzcVar;
                        cnzcVarA.d(((Number) obj).intValue());
                        cnzcVar.e(evxd.b(instant));
                        cnzcVar.c(evxd.b(instant));
                        coafVar = this.u;
                        cnykVarA = cnzcVar2.a();
                        fdapVar = new fdap() { // from class: cnzl
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj6) {
                                cnze cnzeVar = (cnze) obj6;
                                cnzeVar.getClass();
                                cnzeVar.b(cnykVarA);
                                return fctx.a;
                            }
                        };
                        coagVar.a = uuid2;
                        coagVar.b = cnykVarA;
                        coagVar.c = cnykVarA;
                        coagVar.d = null;
                        coagVar.h = null;
                        coagVar.g = 2;
                        if (coafVar.c(fdapVar, coagVar) != obj5) {
                            cnykVar2 = cnykVarA;
                            uuid4 = uuid2;
                            coagVar.a = cnykVar2;
                            coagVar.b = null;
                            coagVar.c = null;
                            coagVar.g = 3;
                            break;
                        }
                    }
                } else {
                    fdce fdceVar3 = new fdce();
                    cnzcVarA2 = cnzb.a((cnyj) cnykVar.toBuilder());
                    cnyz cnyzVarB2 = cnzcVarA2.b();
                    coagVar.a = cnxbVar;
                    coagVar.b = instant;
                    coagVar.c = uuid;
                    coagVar.d = fdceVar3;
                    coagVar.h = cnzcVarA2;
                    coagVar.i = cnzcVarA2;
                    coagVar.j = cnzcVarA2;
                    coagVar.g = 4;
                    Object objD2 = cnxbVar.d(cnyzVarB2);
                    if (objD2 != obj5) {
                        cnxbVar2 = cnxbVar;
                        obj2 = objD2;
                        cnzcVar3 = cnzcVarA2;
                        uuid3 = uuid;
                        fdceVar = fdceVar3;
                        cnzcVar4 = cnzcVar3;
                        cnzcVarA2.d(((Number) obj2).intValue());
                        cnzcVar3.c(evxd.b(instant));
                        cnyjVar = cnzcVar3.a;
                        if (!((cnyk) cnyjVar.instance).j) {
                            cnyjVar.copyOnWrite();
                            ((cnyk) cnyjVar.instance).j = false;
                        } else if (cobt.e(cnzcVar3.b())) {
                            evvp evvpVar = ((cnyk) cnyjVar.instance).e;
                            if (evvpVar == null) {
                                evvpVar = evvp.a;
                            }
                            evvpVar.getClass();
                            cogw cogwVar = this.b;
                            Instant instantD = evxd.d(evvpVar);
                            Instant instantF = cogwVar.f();
                            instantF.getClass();
                            if (!cnxbVar2.c(instantD, instantF)) {
                                cnyjVar.copyOnWrite();
                                cnyk cnykVar4 = (cnyk) cnyjVar.instance;
                                cnykVar4.e = null;
                                cnykVar4.b &= -5;
                                fdceVar.a = true;
                            }
                        }
                        cnykVarA2 = cnzcVar4.a();
                        coafVar2 = this.u;
                        fdapVar2 = new fdap() { // from class: cnzm
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj6) {
                                cnze cnzeVar = (cnze) obj6;
                                cnzeVar.getClass();
                                cnzeVar.b(cnykVarA2);
                                return fctx.a;
                            }
                        };
                        coagVar.a = uuid3;
                        coagVar.b = fdceVar;
                        coagVar.c = cnykVarA2;
                        coagVar.d = cnykVarA2;
                        coagVar.h = null;
                        coagVar.i = null;
                        coagVar.j = null;
                        coagVar.g = 5;
                        if (coafVar2.c(fdapVar2, coagVar) != obj5) {
                            cnykVar3 = cnykVarA2;
                            fdceVar2 = fdceVar;
                            uuid5 = uuid3;
                            z = fdceVar2.a;
                            coagVar.a = cnykVar3;
                            coagVar.b = null;
                            coagVar.c = null;
                            coagVar.d = null;
                            coagVar.g = 6;
                            if (r(cnykVarA2, uuid5, z, coagVar) != obj5) {
                                cnykVar2 = cnykVar3;
                                this.d = true;
                                return cnykVar2;
                            }
                        }
                    }
                }
                return obj5;
            case 1:
                cnzcVarA = coagVar.h;
                cnzcVar = (cnzc) coagVar.d;
                cnzc cnzcVar5 = (cnzc) coagVar.c;
                UUID uuid6 = (UUID) coagVar.b;
                Instant instant2 = (Instant) coagVar.a;
                fctl.b(obj4);
                cnzcVar2 = cnzcVar5;
                instant = instant2;
                obj = obj4;
                uuid2 = uuid6;
                cnzcVarA.d(((Number) obj).intValue());
                cnzcVar.e(evxd.b(instant));
                cnzcVar.c(evxd.b(instant));
                coafVar = this.u;
                cnykVarA = cnzcVar2.a();
                fdapVar = new fdap() { // from class: cnzl
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj6) {
                        cnze cnzeVar = (cnze) obj6;
                        cnzeVar.getClass();
                        cnzeVar.b(cnykVarA);
                        return fctx.a;
                    }
                };
                coagVar.a = uuid2;
                coagVar.b = cnykVarA;
                coagVar.c = cnykVarA;
                coagVar.d = null;
                coagVar.h = null;
                coagVar.g = 2;
                if (coafVar.c(fdapVar, coagVar) != obj5) {
                }
                return obj5;
            case 2:
                cnyk cnykVar5 = (cnyk) coagVar.c;
                cnyk cnykVar6 = (cnyk) coagVar.b;
                uuid4 = (UUID) coagVar.a;
                fctl.b(obj4);
                cnykVarA = cnykVar5;
                cnykVar2 = cnykVar6;
                coagVar.a = cnykVar2;
                coagVar.b = null;
                coagVar.c = null;
                coagVar.g = 3;
                break;
            case 3:
                obj3 = coagVar.a;
                cnykVar2 = (cnyk) obj3;
                fctl.b(obj4);
                this.d = true;
                return cnykVar2;
            case 4:
                cnzcVarA2 = coagVar.j;
                cnzcVar3 = coagVar.i;
                cnzc cnzcVar6 = coagVar.h;
                fdceVar = (fdce) coagVar.d;
                uuid3 = (UUID) coagVar.c;
                Instant instant3 = (Instant) coagVar.b;
                cnxbVar2 = (cnxb) coagVar.a;
                fctl.b(obj4);
                cnzcVar4 = cnzcVar6;
                instant = instant3;
                obj2 = obj4;
                cnzcVarA2.d(((Number) obj2).intValue());
                cnzcVar3.c(evxd.b(instant));
                cnyjVar = cnzcVar3.a;
                if (!((cnyk) cnyjVar.instance).j) {
                }
                cnykVarA2 = cnzcVar4.a();
                coafVar2 = this.u;
                fdapVar2 = new fdap() { // from class: cnzm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj6) {
                        cnze cnzeVar = (cnze) obj6;
                        cnzeVar.getClass();
                        cnzeVar.b(cnykVarA2);
                        return fctx.a;
                    }
                };
                coagVar.a = uuid3;
                coagVar.b = fdceVar;
                coagVar.c = cnykVarA2;
                coagVar.d = cnykVarA2;
                coagVar.h = null;
                coagVar.i = null;
                coagVar.j = null;
                coagVar.g = 5;
                if (coafVar2.c(fdapVar2, coagVar) != obj5) {
                }
                return obj5;
            case 5:
                cnykVarA2 = (cnyk) coagVar.d;
                cnykVar3 = (cnyk) coagVar.c;
                fdceVar2 = (fdce) coagVar.b;
                uuid5 = (UUID) coagVar.a;
                fctl.b(obj4);
                z = fdceVar2.a;
                coagVar.a = cnykVar3;
                coagVar.b = null;
                coagVar.c = null;
                coagVar.d = null;
                coagVar.g = 6;
                if (r(cnykVarA2, uuid5, z, coagVar) != obj5) {
                }
                return obj5;
            case 6:
                obj3 = coagVar.a;
                cnykVar2 = (cnyk) obj3;
                fctl.b(obj4);
                this.d = true;
                return cnykVar2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(fcxy fcxyVar) throws Throwable {
        coah coahVar;
        if (fcxyVar instanceof coah) {
            coahVar = (coah) fcxyVar;
            int i = coahVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                coahVar.c = i - Integer.MIN_VALUE;
            } else {
                coahVar = new coah(this, fcxyVar);
            }
        }
        Object objB = coahVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = coahVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            coaf coafVar = this.u;
            coahVar.c = 1;
            objB = coafVar.b(coahVar);
            if (objB != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objB);
        fcylVar = null;
        if (1 != (((cnza) objB).b & 1)) {
            objB = null;
        }
        cnza cnzaVar = (cnza) objB;
        if (cnzaVar != null) {
            cnyk cnykVar = cnzaVar.d;
            return cnykVar == null ? cnyk.a : cnykVar;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(fcxy fcxyVar) throws Throwable {
        coai coaiVar;
        if (fcxyVar instanceof coai) {
            coaiVar = (coai) fcxyVar;
            int i = coaiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                coaiVar.c = i - Integer.MIN_VALUE;
            } else {
                coaiVar = new coai(this, fcxyVar);
            }
        }
        Object objB = coaiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = coaiVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            coaf coafVar = this.u;
            coaiVar.c = 1;
            objB = coafVar.b(coaiVar);
            if (objB != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objB);
        fcylVar = null;
        if ((((cnza) objB).b & 2) == 0) {
            objB = null;
        }
        cnza cnzaVar = (cnza) objB;
        if (cnzaVar != null) {
            cnyp cnypVar = cnzaVar.e;
            return cnypVar == null ? cnyp.a : cnypVar;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0188 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(cnyk cnykVar, fcxy fcxyVar) throws Throwable {
        coaj coajVar;
        final cnyk cnykVar2;
        coaw coawVar;
        cnyz cnyzVar;
        cnyk cnykVar3;
        cnyk cnykVar4;
        cnyk cnykVar5;
        cnyz cnyzVar2;
        cnyz cnyzVar3;
        cnyz cnyzVar4;
        cnyz cnyzVar5;
        cnyz cnyzVar6;
        cnyz cnyzVar7;
        Object objFO;
        if (fcxyVar instanceof coaj) {
            coajVar = (coaj) fcxyVar;
            int i = coajVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                coajVar.d = i - Integer.MIN_VALUE;
            } else {
                coajVar = new coaj(this, fcxyVar);
            }
        }
        Object objJ = coajVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = coajVar.d;
        if (i2 == 0) {
            fctl.b(objJ);
            coajVar.e = cnykVar;
            coajVar.d = 1;
            objJ = j(coajVar);
            if (objJ != fcylVar) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cnyk cnykVar6 = coajVar.e;
                    fctl.b(objJ);
                    return cnykVar6;
                }
                cnykVar3 = coajVar.f;
                cnykVar5 = (cnyk) coajVar.a;
                cnykVar4 = coajVar.e;
                fctl.b(objJ);
                coajVar.e = cnykVar5;
                coajVar.a = null;
                coajVar.f = null;
                coajVar.d = 4;
                cqbd cqbdVarC = this.p.c();
                cqbdVarC.I("Active sync interrupted");
                cnyzVar2 = cnykVar3.c;
                if (cnyzVar2 == null) {
                    cnyzVar2 = cnyz.a;
                }
                cnyzVar2.getClass();
                coay.c(cqbdVarC, cnyzVar2, "newActiveSyncId");
                cnyzVar3 = cnykVar3.c;
                if (cnyzVar3 == null) {
                    cnyzVar3 = cnyz.a;
                }
                cnyzVar3.getClass();
                cqbdVarC.A("newActiveSyncParams", coay.a(cnyzVar3));
                cnyzVar4 = cnykVar4.c;
                if (cnyzVar4 == null) {
                    cnyzVar4 = cnyz.a;
                }
                cnyzVar4.getClass();
                coay.c(cqbdVarC, cnyzVar4, "interruptedActiveSyncId");
                cnyzVar5 = cnykVar4.c;
                if (cnyzVar5 == null) {
                    cnyzVar5 = cnyz.a;
                }
                cnyzVar5.getClass();
                cqbdVarC.A("interruptedSyncParams", coay.a(cnyzVar5));
                cqbdVarC.r();
                cnvb cnvbVar = (cnvb) this.k.b();
                cnyzVar6 = cnykVar4.c;
                if (cnyzVar6 == null) {
                    cnyzVar6 = cnyz.a;
                }
                evqs evqsVar = cnyzVar6.e;
                evqsVar.getClass();
                UUID uuidC = cobs.c(evqsVar);
                cnyzVar7 = cnykVar3.c;
                if (cnyzVar7 == null) {
                    cnyzVar7 = cnyz.a;
                }
                evqs evqsVar2 = cnyzVar7.e;
                evqsVar2.getClass();
                UUID uuidC2 = cobs.c(evqsVar2);
                enqg enqgVar = (enqg) enqh.a.createBuilder();
                evqs evqsVarA = cnru.a(uuidC2);
                enqgVar.copyOnWrite();
                enqh enqhVar = (enqh) enqgVar.instance;
                enqhVar.b = 1 | enqhVar.b;
                enqhVar.c = evqsVarA;
                enqh enqhVar2 = (enqh) enqgVar.build();
                cnuj cnujVar = cnvbVar.c;
                int i3 = ekgb.d;
                cnujVar.b(uuidC, ekoe.a, enqhVar2);
                objFO = this.r.fO(new cnvf(cnykVar3, cnykVar4), coajVar);
                if (objFO != fcylVar) {
                    objFO = fctx.a;
                }
                return objFO != fcylVar ? fcylVar : cnykVar5;
            }
            coawVar = (coaw) coajVar.a;
            cnykVar2 = coajVar.e;
            fctl.b(objJ);
            evtg evtgVar = ((cnza) objJ).c;
            evtgVar.getClass();
            fcti fctiVarW = coawVar.w(evtgVar);
            cnyzVar = (cnyz) fctiVarW.a;
            final Collection collection = (Collection) fctiVarW.b;
            if (cnyzVar != null) {
                codc codcVar = (codc) this.e.b();
                cnyz cnyzVar8 = cnykVar2.c;
                if (cnyzVar8 == null) {
                    cnyzVar8 = cnyz.a;
                }
                if ((codcVar.compare(cnyzVar, cnyzVar8) > 0 ? cnyzVar : null) != null) {
                    cnzc cnzcVarA = cnzb.a((cnyj) cnyk.a.createBuilder());
                    cnzcVarA.f(cnyzVar);
                    final cnyk cnykVarA = cnzcVarA.a();
                    coaf coafVar = this.u;
                    fdap fdapVar = new fdap() { // from class: cnzq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            cnze cnzeVar = (cnze) obj;
                            cnzeVar.getClass();
                            cnzeVar.e();
                            cnzeVar.d();
                            cnzeVar.e();
                            cnzeVar.c(collection);
                            cnzeVar.b(cnykVarA);
                            cnyo cnyoVar = (cnyo) cnyp.a.createBuilder();
                            cnyoVar.getClass();
                            cnzc cnzcVarA2 = cnzb.a((cnyj) cnykVar2.toBuilder());
                            cnyj cnyjVar = cnzcVarA2.a;
                            cnyjVar.copyOnWrite();
                            ((cnyk) cnyjVar.instance).j = true;
                            cnyk cnykVarA2 = cnzcVarA2.a();
                            cnyoVar.copyOnWrite();
                            cnyp cnypVar = (cnyp) cnyoVar.instance;
                            cnypVar.c = cnykVarA2;
                            cnypVar.b |= 1;
                            Instant instantF = this.b.f();
                            instantF.getClass();
                            evvp evvpVarB = evxd.b(instantF);
                            cnyoVar.copyOnWrite();
                            cnyp cnypVar2 = (cnyp) cnyoVar.instance;
                            cnypVar2.d = evvpVarB;
                            cnypVar2.b |= 2;
                            evsn evsnVarBuild = cnyoVar.build();
                            evsnVarBuild.getClass();
                            cnyl cnylVar = cnzeVar.a;
                            cnylVar.copyOnWrite();
                            cnza cnzaVar = (cnza) cnylVar.instance;
                            cnza cnzaVar2 = cnza.a;
                            cnzaVar.e = (cnyp) evsnVarBuild;
                            cnzaVar.b |= 2;
                            return fctx.a;
                        }
                    };
                    coajVar.e = cnykVar2;
                    coajVar.a = cnykVarA;
                    coajVar.f = cnykVarA;
                    coajVar.d = 3;
                    if (coafVar.c(fdapVar, coajVar) != fcylVar) {
                        cnykVar3 = cnykVarA;
                        cnykVar4 = cnykVar2;
                        cnykVar5 = cnykVar3;
                        coajVar.e = cnykVar5;
                        coajVar.a = null;
                        coajVar.f = null;
                        coajVar.d = 4;
                        cqbd cqbdVarC2 = this.p.c();
                        cqbdVarC2.I("Active sync interrupted");
                        cnyzVar2 = cnykVar3.c;
                        if (cnyzVar2 == null) {
                        }
                        cnyzVar2.getClass();
                        coay.c(cqbdVarC2, cnyzVar2, "newActiveSyncId");
                        cnyzVar3 = cnykVar3.c;
                        if (cnyzVar3 == null) {
                        }
                        cnyzVar3.getClass();
                        cqbdVarC2.A("newActiveSyncParams", coay.a(cnyzVar3));
                        cnyzVar4 = cnykVar4.c;
                        if (cnyzVar4 == null) {
                        }
                        cnyzVar4.getClass();
                        coay.c(cqbdVarC2, cnyzVar4, "interruptedActiveSyncId");
                        cnyzVar5 = cnykVar4.c;
                        if (cnyzVar5 == null) {
                        }
                        cnyzVar5.getClass();
                        cqbdVarC2.A("interruptedSyncParams", coay.a(cnyzVar5));
                        cqbdVarC2.r();
                        cnvb cnvbVar2 = (cnvb) this.k.b();
                        cnyzVar6 = cnykVar4.c;
                        if (cnyzVar6 == null) {
                        }
                        evqs evqsVar3 = cnyzVar6.e;
                        evqsVar3.getClass();
                        UUID uuidC3 = cobs.c(evqsVar3);
                        cnyzVar7 = cnykVar3.c;
                        if (cnyzVar7 == null) {
                        }
                        evqs evqsVar22 = cnyzVar7.e;
                        evqsVar22.getClass();
                        UUID uuidC22 = cobs.c(evqsVar22);
                        enqg enqgVar2 = (enqg) enqh.a.createBuilder();
                        evqs evqsVarA2 = cnru.a(uuidC22);
                        enqgVar2.copyOnWrite();
                        enqh enqhVar3 = (enqh) enqgVar2.instance;
                        enqhVar3.b = 1 | enqhVar3.b;
                        enqhVar3.c = evqsVarA2;
                        enqh enqhVar22 = (enqh) enqgVar2.build();
                        cnuj cnujVar2 = cnvbVar2.c;
                        int i32 = ekgb.d;
                        cnujVar2.b(uuidC3, ekoe.a, enqhVar22);
                        objFO = this.r.fO(new cnvf(cnykVar3, cnykVar4), coajVar);
                        if (objFO != fcylVar) {
                        }
                        if (objFO != fcylVar) {
                        }
                    }
                }
            }
            return null;
        }
        cnykVar = coajVar.e;
        fctl.b(objJ);
        if (objJ != null) {
            return null;
        }
        coaf coafVar2 = this.u;
        coajVar.e = cnykVar;
        coajVar.a = this;
        coajVar.d = 2;
        objJ = coafVar2.b(coajVar);
        if (objJ != fcylVar) {
            cnykVar2 = cnykVar;
            coawVar = this;
            evtg evtgVar2 = ((cnza) objJ).c;
            evtgVar2.getClass();
            fcti fctiVarW2 = coawVar.w(evtgVar2);
            cnyzVar = (cnyz) fctiVarW2.a;
            final Collection collection2 = (Collection) fctiVarW2.b;
            if (cnyzVar != null) {
            }
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        if (r7 != r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(fcxy fcxyVar) throws Throwable {
        coak coakVar;
        if (fcxyVar instanceof coak) {
            coakVar = (coak) fcxyVar;
            int i = coakVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                coakVar.c = i - Integer.MIN_VALUE;
            } else {
                coakVar = new coak(this, fcxyVar);
            }
        }
        Object objJ = coakVar.a;
        Object obj = fcyl.a;
        int i2 = coakVar.c;
        if (i2 == 0) {
            fctl.b(objJ);
            coakVar.c = 1;
            objJ = j(coakVar);
            if (objJ != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objJ);
                return objJ;
            }
            fctl.b(objJ);
            cnyk cnykVar = (cnyk) objJ;
            if (cnykVar != null) {
                return cnykVar;
            }
            coakVar.c = 3;
            Object objM = m(coakVar);
            return objM != obj ? obj : objM;
        }
        fctl.b(objJ);
        cnyp cnypVar = (cnyp) objJ;
        if (cnypVar != null) {
            coakVar.c = 2;
            objJ = u(cnypVar, coakVar);
        } else {
            coakVar.c = 3;
            Object objM2 = m(coakVar);
            if (objM2 != obj) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d5, code lost:
    
        if (defpackage.fdxs.c(r11, r0) != r1) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00db A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ea A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(fcxy fcxyVar) throws Throwable {
        coal coalVar;
        coaw coawVar;
        final cnyk cnykVarA;
        cnyk cnykVar;
        cnyz cnyzVar;
        cnyk cnykVar2;
        if (fcxyVar instanceof coal) {
            coalVar = (coal) fcxyVar;
            int i = coalVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                coalVar.d = i - Integer.MIN_VALUE;
            } else {
                coalVar = new coal(this, fcxyVar);
            }
        }
        Object objB = coalVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = coalVar.d;
        if (i2 == 0) {
            fctl.b(objB);
            coaf coafVar = this.u;
            coalVar.a = this;
            coalVar.d = 1;
            objB = coafVar.b(coalVar);
            if (objB != fcylVar) {
                coawVar = this;
            }
        }
        if (i2 == 1) {
            coawVar = (coaw) coalVar.a;
            fctl.b(objB);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(objB);
                    return objB;
                }
                cnykVar2 = (cnyk) coalVar.a;
                fctl.b(objB);
                if (cnykVar2 != null) {
                    return cnykVar2;
                }
                coalVar.a = null;
                coalVar.e = null;
                coalVar.d = 4;
                Object objE = e(coalVar);
                return objE != fcylVar ? fcylVar : objE;
            }
            cnykVarA = coalVar.e;
            cnykVar = (cnyk) coalVar.a;
            fctl.b(objB);
            cnyzVar = cnykVarA.c;
            if (cnyzVar == null) {
                cnyzVar = cnyz.a;
            }
            cnyzVar.getClass();
            if (cobt.e(cnyzVar)) {
                eiju eijuVarB = ((cnxa) this.g.b()).b(true);
                coalVar.a = cnykVar;
                coalVar.e = null;
                coalVar.d = 3;
            }
            cnykVar2 = cnykVar;
            if (cnykVar2 != null) {
            }
            coalVar.a = null;
            coalVar.e = null;
            coalVar.d = 4;
            Object objE2 = e(coalVar);
            if (objE2 != fcylVar) {
            }
        }
        evtg evtgVar = ((cnza) objB).c;
        evtgVar.getClass();
        fcti fctiVarW = coawVar.w(evtgVar);
        cnyz cnyzVar2 = (cnyz) fctiVarW.a;
        final Collection collection = (Collection) fctiVarW.b;
        if (cnyzVar2 != null) {
            cnzc cnzcVarA = cnzb.a((cnyj) cnyk.a.createBuilder());
            cnzcVarA.f(cnyzVar2);
            Instant instantF = this.b.f();
            instantF.getClass();
            cnzcVarA.e(evxd.b(instantF));
            cnykVarA = cnzcVarA.a();
            coaf coafVar2 = this.u;
            fdap fdapVar = new fdap() { // from class: cnzn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    cnze cnzeVar = (cnze) obj;
                    cnzeVar.getClass();
                    cnzeVar.e();
                    cnzeVar.d();
                    cnzeVar.e();
                    cnzeVar.c(collection);
                    cnzeVar.b(cnykVarA);
                    return fctx.a;
                }
            };
            coalVar.a = cnykVarA;
            coalVar.e = cnykVarA;
            coalVar.d = 2;
            if (coafVar2.c(fdapVar, coalVar) != fcylVar) {
                cnykVar = cnykVarA;
                cnyzVar = cnykVarA.c;
                if (cnyzVar == null) {
                }
                cnyzVar.getClass();
                if (cobt.e(cnyzVar)) {
                }
                cnykVar2 = cnykVar;
                if (cnykVar2 != null) {
                }
                coalVar.a = null;
                coalVar.e = null;
                coalVar.d = 4;
                Object objE22 = e(coalVar);
                if (objE22 != fcylVar) {
                }
            }
        } else {
            coalVar.a = null;
            coalVar.e = null;
            coalVar.d = 4;
            Object objE222 = e(coalVar);
            if (objE222 != fcylVar) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(fcxy fcxyVar) throws Throwable {
        coam coamVar;
        if (fcxyVar instanceof coam) {
            coamVar = (coam) fcxyVar;
            int i = coamVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                coamVar.c = i - Integer.MIN_VALUE;
            } else {
                coamVar = new coam(this, fcxyVar);
            }
        }
        Object objB = coamVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = coamVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            coaf coafVar = this.u;
            coamVar.c = 1;
            objB = coafVar.b(coamVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        return new Integer(((cnza) objB).c.size());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r13v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(cobw cobwVar, fcxy fcxyVar) throws Throwable {
        coan coanVar;
        Iterator it;
        if (fcxyVar instanceof coan) {
            coanVar = (coan) fcxyVar;
            int i = coanVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                coanVar.d = i - Integer.MIN_VALUE;
            } else {
                coanVar = new coan(this, fcxyVar);
            }
        }
        Object obj = coanVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = coanVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            cqce cqceVar = this.p;
            cqbd cqbdVarC = cqceVar.c();
            cqbdVarC.I("Queued sync(s) merged with Active Sync");
            Set<cobv> set = cobwVar.c;
            cqbdVarC.y("mergeDetailsCount", set.size());
            cqbdVarC.r();
            for (cobv cobvVar : set) {
                cnyz cnyzVar = cobvVar.c;
                cqbd cqbdVarA = cqceVar.a();
                cnyz cnyzVar2 = cobvVar.a;
                evqs evqsVar = cnyzVar2.e;
                evqsVar.getClass();
                evqs evqsVar2 = cobvVar.b;
                cqbdVarA.I("Queued sync request [" + cobs.c(evqsVar) + "] merged into active sync [" + cobs.c(evqsVar2) + "]");
                boolean z = cnyzVar != null;
                cqbdVarA.B("wasPartialMerge", z);
                cqbdVarA.r();
                cnvb cnvbVar = (cnvb) this.k.b();
                evqs evqsVar3 = cnyzVar2.e;
                evqsVar3.getClass();
                cnvbVar.c(cobs.c(evqsVar3), cobs.c(evqsVar2), 8, z);
            }
            it = set.iterator();
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = coanVar.a;
            fctl.b(obj);
            it = obj2;
        }
        while (it.hasNext()) {
            cobv cobvVar2 = (cobv) it.next();
            fdue fdueVar = this.r;
            cnvg cnvgVar = new cnvg(cobvVar2, 2);
            coanVar.a = it;
            coanVar.d = 1;
            if (fdueVar.fO(cnvgVar, coanVar) == fcylVar) {
                return fcylVar;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(cobx cobxVar, UUID uuid, fcxy fcxyVar) throws Throwable {
        coao coaoVar;
        Iterator it;
        if (fcxyVar instanceof coao) {
            coaoVar = (coao) fcxyVar;
            int i = coaoVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                coaoVar.d = i - Integer.MIN_VALUE;
            } else {
                coaoVar = new coao(this, fcxyVar);
            }
        }
        Object obj = coaoVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = coaoVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            cqce cqceVar = this.p;
            cqbd cqbdVarC = cqceVar.c();
            cqbdVarC.I("New sync request merged with queued sync(s)");
            Collection<cobv> collection = cobxVar.b;
            cqbdVarC.y("mergeDetailsCount", collection.size());
            cqbdVarC.r();
            if (collection.isEmpty()) {
                ((cnvb) this.k.b()).c(uuid, null, cobxVar.d, false);
            }
            for (cobv cobvVar : collection) {
                cnyz cnyzVar = cobvVar.c;
                cqbd cqbdVarA = cqceVar.a();
                cnyz cnyzVar2 = cobvVar.a;
                evqs evqsVar = cnyzVar2.e;
                evqsVar.getClass();
                evqs evqsVar2 = cobvVar.b;
                cqbdVarA.I("Sync request [" + cobs.c(evqsVar) + "] merged with sync [" + cobs.c(evqsVar2) + "]");
                boolean z = cnyzVar != null;
                cqbdVarA.B("wasPartialMerge", z);
                cqbdVarA.r();
                cnvb cnvbVar = (cnvb) this.k.b();
                evqs evqsVar3 = cnyzVar2.e;
                evqsVar3.getClass();
                cnvbVar.c(cobs.c(evqsVar3), cobs.c(evqsVar2), cobxVar.d, z);
            }
            it = collection.iterator();
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = coaoVar.a;
            fctl.b(obj);
            it = obj2;
        }
        while (it.hasNext()) {
            cobv cobvVar2 = (cobv) it.next();
            fdue fdueVar = this.r;
            cnvg cnvgVar = new cnvg(cobvVar2, 1);
            coaoVar.a = it;
            coaoVar.d = 1;
            if (fdueVar.fO(cnvgVar, coaoVar) == fcylVar) {
                return fcylVar;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x015c, code lost:
    
        if (r2.fO(r1, r4) != r5) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(cnxu cnxuVar, cnyk cnykVar, fcxy fcxyVar) throws Throwable {
        coap coapVar;
        ekgb ekgbVarR;
        ekgb ekgbVar;
        cnup cnupVar;
        Instant instantD;
        UUID uuid;
        Instant instant;
        Instant instant2;
        cnxu cnxuVar2;
        final cnve cnveVar;
        cnyk cnykVar2 = cnykVar;
        if (fcxyVar instanceof coap) {
            coapVar = (coap) fcxyVar;
            int i = coapVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                coapVar.e = i - Integer.MIN_VALUE;
            } else {
                coapVar = new coap(this, fcxyVar);
            }
        }
        Object obj = coapVar.c;
        Object obj2 = fcyl.a;
        int i2 = coapVar.e;
        if (i2 == 0) {
            fctl.b(obj);
            cqbd cqbdVarC = this.p.c();
            cqbdVarC.I(a.h(cnxuVar, "Sync complete with status [", "]"));
            cnyz cnyzVar = cnykVar2.c;
            if (cnyzVar == null) {
                cnyzVar = cnyz.a;
            }
            cnyzVar.getClass();
            coay.c(cqbdVarC, cnyzVar, "syncId");
            cqbdVarC.r();
            int iOrdinal = cnxuVar.ordinal();
            if (iOrdinal == 0) {
                int i3 = ekgb.d;
                ekgbVarR = ekoe.a;
                ekgbVarR.getClass();
            } else if (iOrdinal == 1) {
                ekgbVarR = ekgb.r(enqm.BATCH_IS_DIRTY);
                ekgbVarR.getClass();
            } else if (iOrdinal == 2) {
                ekgbVarR = ekgb.r(enqm.CURSOR_SCAN_FAILED);
                ekgbVarR.getClass();
            } else if (iOrdinal == 3) {
                ekgbVarR = ekgb.r(enqm.BUGLE_NOT_DEFAULT_SMS_APP);
                ekgbVarR.getClass();
            } else if (iOrdinal == 4) {
                ekgbVarR = ekgb.r(enqm.MISSING_PERMISSIONS);
                ekgbVarR.getClass();
            } else {
                if (iOrdinal != 5) {
                    throw new fctg();
                }
                ekgbVarR = ekgb.r(enqm.STALLED);
                ekgbVarR.getClass();
            }
            ekgbVar = ekgbVarR;
            cnupVar = (cnup) this.i.b();
            cnyz cnyzVar2 = cnykVar2.c;
            if (cnyzVar2 == null) {
                cnyzVar2 = cnyz.a;
            }
            evqs evqsVar = cnyzVar2.e;
            evqsVar.getClass();
            UUID uuidC = cobs.c(evqsVar);
            evvp evvpVar = cnykVar2.i;
            if (evvpVar == null) {
                evvpVar = evvp.a;
            }
            instantD = evwz.d(evvpVar);
            evvp evvpVar2 = cnykVar2.d;
            if (evvpVar2 == null) {
                evvpVar2 = evvp.a;
            }
            cogw cogwVar = this.b;
            Instant instantD2 = evwz.d(evvpVar2);
            Instant instantF = cogwVar.f();
            coapVar.a = cnxuVar;
            coapVar.b = cnykVar2;
            coapVar.k = (ekoe) ekgbVar;
            coapVar.f = cnupVar;
            coapVar.g = uuidC;
            coapVar.h = instantD;
            coapVar.i = instantD2;
            coapVar.j = instantF;
            coapVar.e = 1;
            Object objN = n(coapVar);
            if (objN != obj2) {
                uuid = uuidC;
                obj = objN;
                instant = instantD2;
                instant2 = instantF;
                cnxuVar2 = cnxuVar;
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cnveVar = (cnve) coapVar.b;
            fctl.b(obj);
            cnvv cnvvVar = this.m;
            cnveVar.getClass();
            cnvvVar.a(cnvvVar.a, new fdap() { // from class: cnvr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj3) {
                    cnvl cnvlVar = (cnvl) obj3;
                    cnvlVar.getClass();
                    cnvlVar.c();
                    return fctx.a;
                }
            });
            cnvvVar.a(cnvvVar.b, new fdap() { // from class: cnvs
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj3) {
                    cmqg cmqgVar = (cmqg) obj3;
                    cmqgVar.getClass();
                    cnyz cnyzVar3 = cnveVar.a.c;
                    if (cnyzVar3 == null) {
                        cnyzVar3 = cnyz.a;
                    }
                    cnyzVar3.getClass();
                    cmqgVar.a(cobt.e(cnyzVar3));
                    return fctx.a;
                }
            });
            return fctx.a;
        }
        Instant instant3 = coapVar.j;
        Instant instant4 = coapVar.i;
        instantD = coapVar.h;
        UUID uuid2 = coapVar.g;
        cnupVar = coapVar.f;
        ekgbVar = coapVar.k;
        cnyk cnykVar3 = (cnyk) coapVar.b;
        cnxuVar2 = (cnxu) coapVar.a;
        fctl.b(obj);
        instant2 = instant3;
        instant = instant4;
        uuid = uuid2;
        cnykVar2 = cnykVar3;
        cnupVar.a(uuid, instantD, instant, instant2, ((Number) obj).intValue(), ekgbVar);
        cnveVar = new cnve(cnykVar2, cnxuVar2);
        fdue fdueVar = this.r;
        coapVar.a = cnveVar;
        coapVar.b = cnveVar;
        coapVar.k = null;
        coapVar.f = null;
        coapVar.g = null;
        coapVar.h = null;
        coapVar.i = null;
        coapVar.j = null;
        coapVar.e = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(cnyk cnykVar, UUID uuid, boolean z, fcxy fcxyVar) throws Throwable {
        coaq coaqVar;
        cnvj cnvjVar;
        if (fcxyVar instanceof coaq) {
            coaqVar = (coaq) fcxyVar;
            int i = coaqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                coaqVar.c = i - Integer.MIN_VALUE;
            } else {
                coaqVar = new coaq(this, fcxyVar);
            }
        }
        Object obj = coaqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = coaqVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            cnyz cnyzVar = cnykVar.c;
            if (cnyzVar == null) {
                cnyzVar = cnyz.a;
            }
            cnyzVar.getClass();
            x("Resumed sync", cnyzVar);
            cnvb cnvbVar = (cnvb) this.k.b();
            cnyz cnyzVar2 = cnykVar.c;
            if (cnyzVar2 == null) {
                cnyzVar2 = cnyz.a;
            }
            evqs evqsVar = cnyzVar2.e;
            evqsVar.getClass();
            UUID uuidC = cobs.c(evqsVar);
            enqs enqsVar = (enqs) enqt.a.createBuilder();
            evqs evqsVarA = cnru.a(uuid);
            enqsVar.copyOnWrite();
            enqt enqtVar = (enqt) enqsVar.instance;
            enqtVar.b |= 1;
            enqtVar.c = evqsVarA;
            enqsVar.copyOnWrite();
            enqt enqtVar2 = (enqt) enqsVar.instance;
            enqtVar2.b |= 2;
            enqtVar2.d = z;
            enqt enqtVar3 = (enqt) enqsVar.build();
            cnuj cnujVar = cnvbVar.d;
            int i3 = ekgb.d;
            cnujVar.b(uuidC, ekoe.a, enqtVar3);
            cnvj cnvjVar2 = new cnvj(cnykVar);
            fdue fdueVar = this.r;
            coaqVar.d = cnvjVar2;
            coaqVar.c = 1;
            if (fdueVar.fO(cnvjVar2, coaqVar) == fcylVar) {
                return fcylVar;
            }
            cnvjVar = cnvjVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cnvjVar = coaqVar.d;
            fctl.b(obj);
        }
        cnvv cnvvVar = this.m;
        cnvjVar.getClass();
        cnvvVar.c(new cnvk(cnvjVar.a));
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(cnyk cnykVar, UUID uuid, fcxy fcxyVar) throws Throwable {
        coar coarVar;
        cnvk cnvkVar;
        if (fcxyVar instanceof coar) {
            coarVar = (coar) fcxyVar;
            int i = coarVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                coarVar.c = i - Integer.MIN_VALUE;
            } else {
                coarVar = new coar(this, fcxyVar);
            }
        }
        Object obj = coarVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = coarVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            cnyz cnyzVar = cnykVar.c;
            if (cnyzVar == null) {
                cnyzVar = cnyz.a;
            }
            cnyzVar.getClass();
            x("Started sync", cnyzVar);
            cnyz cnyzVar2 = cnykVar.c;
            if (cnyzVar2 == null) {
                cnyzVar2 = cnyz.a;
            }
            evvp evvpVar = cnyzVar2.g;
            if (evvpVar == null) {
                evvpVar = evvp.a;
            }
            Duration durationBetween = Duration.between(evwz.d(evvpVar), this.b.f());
            cnvb cnvbVar = (cnvb) this.k.b();
            cnyz cnyzVar3 = cnykVar.c;
            if (cnyzVar3 == null) {
                cnyzVar3 = cnyz.a;
            }
            evqs evqsVar = cnyzVar3.e;
            evqsVar.getClass();
            UUID uuidC = cobs.c(evqsVar);
            int i3 = cnykVar.g;
            if (true != ((Boolean) cnuj.a.e()).booleanValue()) {
                i3 = -1;
            }
            enqu enquVar = (enqu) enqv.a.createBuilder();
            evrj evrjVarA = evwz.a(durationBetween);
            enquVar.copyOnWrite();
            enqv enqvVar = (enqv) enquVar.instance;
            evrjVarA.getClass();
            enqvVar.c = evrjVarA;
            enqvVar.b |= 1;
            enquVar.copyOnWrite();
            enqv enqvVar2 = (enqv) enquVar.instance;
            enqvVar2.b |= 2;
            enqvVar2.d = i3;
            evqs evqsVarA = cnru.a(uuid);
            enquVar.copyOnWrite();
            enqv enqvVar3 = (enqv) enquVar.instance;
            enqvVar3.b |= 4;
            enqvVar3.e = evqsVarA;
            enqv enqvVar4 = (enqv) enquVar.build();
            cnuj cnujVar = cnvbVar.b;
            int i4 = ekgb.d;
            cnujVar.b(uuidC, ekoe.a, enqvVar4);
            cnvk cnvkVar2 = new cnvk(cnykVar);
            fdue fdueVar = this.r;
            coarVar.d = cnvkVar2;
            coarVar.c = 1;
            if (fdueVar.fO(cnvkVar2, coarVar) == fcylVar) {
                return fcylVar;
            }
            cnvkVar = cnvkVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cnvkVar = coarVar.d;
            fctl.b(obj);
        }
        this.m.c(cnvkVar);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008f, code lost:
    
        if (o(r7, r0) != r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(cnyk cnykVar, fcxy fcxyVar) throws Throwable {
        coas coasVar;
        coby cobyVar;
        final cobw cobwVarA;
        if (fcxyVar instanceof coas) {
            coasVar = (coas) fcxyVar;
            int i = coasVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                coasVar.d = i - Integer.MIN_VALUE;
            } else {
                coasVar = new coas(this, fcxyVar);
            }
        }
        Object objB = coasVar.b;
        Object obj = fcyl.a;
        int i2 = coasVar.d;
        if (i2 == 0) {
            fctl.b(objB);
            cobyVar = (coby) this.f.b();
            coaf coafVar = this.u;
            coasVar.a = cobyVar;
            coasVar.e = cnykVar;
            coasVar.d = 1;
            objB = coafVar.b(coasVar);
            if (objB != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            cnykVar = coasVar.e;
            cobyVar = (coby) coasVar.a;
            fctl.b(objB);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cobwVarA = (cobw) coasVar.a;
                fctl.b(objB);
                return cobwVarA.b;
            }
            cobwVarA = (cobw) coasVar.a;
            fctl.b(objB);
            coasVar.a = cobwVarA;
            coasVar.d = 3;
        }
        evtg evtgVar = ((cnza) objB).c;
        evtgVar.getClass();
        cobwVarA = cobyVar.a(cnykVar, evtgVar);
        if (cobwVarA == null) {
            return null;
        }
        coaf coafVar2 = this.u;
        fdap fdapVar = new fdap() { // from class: cnzo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj2) {
                cnze cnzeVar = (cnze) obj2;
                cnzeVar.getClass();
                cnzeVar.e();
                cnzeVar.d();
                cnzeVar.e();
                cobw cobwVar = cobwVarA;
                cnzeVar.c(cobwVar.a);
                cnzeVar.b(cobwVar.b);
                return fctx.a;
            }
        };
        coasVar.a = cobwVarA;
        coasVar.e = null;
        coasVar.d = 2;
        if (coafVar2.c(fdapVar, coasVar) != obj) {
            coasVar.a = cobwVarA;
            coasVar.d = 3;
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(cnyp cnypVar, fcxy fcxyVar) throws Throwable {
        coau coauVar;
        final cnyk cnykVar;
        cnyk cnykVar2;
        if (fcxyVar instanceof coau) {
            coauVar = (coau) fcxyVar;
            int i = coauVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                coauVar.c = i - Integer.MIN_VALUE;
            } else {
                coauVar = new coau(this, fcxyVar);
            }
        }
        Object obj = coauVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = coauVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            cnykVar = cnypVar.c;
            if (cnykVar == null) {
                cnykVar = cnyk.a;
            }
            coaf coafVar = this.u;
            fdap fdapVar = new fdap() { // from class: cnzs
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    cnze cnzeVar = (cnze) obj2;
                    cnzeVar.getClass();
                    cnyk cnykVar3 = cnykVar;
                    cnykVar3.getClass();
                    cnzeVar.b(cnykVar3);
                    cnyl cnylVar = cnzeVar.a;
                    cnylVar.copyOnWrite();
                    cnza cnzaVar = (cnza) cnylVar.instance;
                    cnza cnzaVar2 = cnza.a;
                    cnzaVar.e = null;
                    cnzaVar.b &= -3;
                    return fctx.a;
                }
            };
            coauVar.d = cnykVar;
            coauVar.e = cnykVar;
            coauVar.c = 1;
            if (coafVar.c(fdapVar, coauVar) == fcylVar) {
                return fcylVar;
            }
            cnykVar2 = cnykVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cnykVar = coauVar.e;
            cnykVar2 = coauVar.d;
            fctl.b(obj);
        }
        cqbd cqbdVarC = this.p.c();
        cqbdVarC.I("Restored interrupted sync to active");
        cnyz cnyzVar = cnykVar.c;
        if (cnyzVar == null) {
            cnyzVar = cnyz.a;
        }
        cnyzVar.getClass();
        coay.c(cqbdVarC, cnyzVar, "syncId");
        cqbdVarC.r();
        return cnykVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(cnyk cnykVar, cnxt cnxtVar, cnxb cnxbVar, fcxy fcxyVar) throws Throwable {
        coav coavVar;
        final cnyk cnykVarA;
        cnxt cnxtVar2;
        cnyk cnykVar2;
        cnvh cnvhVar;
        fdue fdueVar;
        cnvh cnvhVar2;
        if (fcxyVar instanceof coav) {
            coavVar = (coav) fcxyVar;
            int i = coavVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                coavVar.f = i - Integer.MIN_VALUE;
            } else {
                coavVar = new coav(this, fcxyVar);
            }
        }
        Object objD = coavVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = coavVar.f;
        if (i2 == 0) {
            fctl.b(objD);
            if (cnxtVar.a != cnxu.a) {
                return cnykVar;
            }
            cnyz cnyzVar = cnykVar.c;
            if (cnyzVar == null) {
                cnyzVar = cnyz.a;
            }
            cnyzVar.getClass();
            coavVar.a = cnykVar;
            coavVar.b = cnxtVar;
            coavVar.f = 1;
            objD = cnxbVar.d(cnyzVar);
            if (objD != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cnvhVar2 = (cnvh) coavVar.c;
                cnykVar2 = (cnyk) coavVar.a;
                fctl.b(objD);
                cnvv cnvvVar = this.m;
                cnvhVar2.getClass();
                cnvvVar.a(cnvvVar.a, new fdap() { // from class: cnvn
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        cnvl cnvlVar = (cnvl) obj;
                        cnvlVar.getClass();
                        cnvlVar.d();
                        return fctx.a;
                    }
                });
                return cnykVar2;
            }
            cnykVarA = (cnyk) coavVar.c;
            cnykVar2 = (cnyk) coavVar.b;
            cnxtVar2 = (cnxt) coavVar.a;
            fctl.b(objD);
            cnvhVar = new cnvh(cnykVarA, new cnvc(cnxtVar2.d, (cnykVarA.h * 100.0d) / cnykVarA.g));
            fdueVar = this.r;
            coavVar.a = cnykVar2;
            coavVar.b = cnvhVar;
            coavVar.c = cnvhVar;
            coavVar.f = 3;
            if (fdueVar.fO(cnvhVar, coavVar) != fcylVar) {
                cnvhVar2 = cnvhVar;
                cnvv cnvvVar2 = this.m;
                cnvhVar2.getClass();
                cnvvVar2.a(cnvvVar2.a, new fdap() { // from class: cnvn
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        cnvl cnvlVar = (cnvl) obj;
                        cnvlVar.getClass();
                        cnvlVar.d();
                        return fctx.a;
                    }
                });
                return cnykVar2;
            }
            return fcylVar;
        }
        cnxtVar = (cnxt) coavVar.b;
        cnykVar = (cnyk) coavVar.a;
        fctl.b(objD);
        int iIntValue = ((Number) objD).intValue();
        cnzc cnzcVarA = cnzb.a((cnyj) cnykVar.toBuilder());
        Instant instant = cnxtVar.c;
        if (instant != null) {
            cnyj cnyjVar = cnzcVarA.a;
            evvp evvpVarB = evxd.b(instant);
            cnyjVar.copyOnWrite();
            cnyk cnykVar3 = (cnyk) cnyjVar.instance;
            cnykVar3.e = evvpVarB;
            cnykVar3.b |= 4;
        }
        Instant instantF = this.b.f();
        instantF.getClass();
        cnyj cnyjVar2 = cnzcVarA.a;
        evvp evvpVarB2 = evxd.b(instantF);
        cnyjVar2.copyOnWrite();
        cnyk cnykVar4 = (cnyk) cnyjVar2.instance;
        cnykVar4.f = evvpVarB2;
        cnykVar4.b |= 8;
        int i3 = cnykVar4.h + cnxtVar.d;
        cnyjVar2.copyOnWrite();
        ((cnyk) cnyjVar2.instance).h = i3;
        cnzcVarA.d(iIntValue);
        cnykVarA = cnzcVarA.a();
        coaf coafVar = this.u;
        fdap fdapVar = new fdap() { // from class: cnzr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                cnze cnzeVar = (cnze) obj;
                cnzeVar.getClass();
                cnzeVar.b(cnykVarA);
                return fctx.a;
            }
        };
        coavVar.a = cnxtVar;
        coavVar.b = cnykVarA;
        coavVar.c = cnykVarA;
        coavVar.f = 2;
        if (coafVar.c(fdapVar, coavVar) != fcylVar) {
            cnxtVar2 = cnxtVar;
            cnykVar2 = cnykVarA;
            cnvhVar = new cnvh(cnykVarA, new cnvc(cnxtVar2.d, (cnykVarA.h * 100.0d) / cnykVarA.g));
            fdueVar = this.r;
            coavVar.a = cnykVar2;
            coavVar.b = cnvhVar;
            coavVar.c = cnvhVar;
            coavVar.f = 3;
            if (fdueVar.fO(cnvhVar, coavVar) != fcylVar) {
            }
        }
        return fcylVar;
    }
}
