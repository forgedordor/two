package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.startchat.chip.ChipData;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctvo implements ctvb {
    private static final cqce a = cqce.g("BugleContacts", "RcsGroupChatCapabilityCacheImpl");
    private final fdjx b;
    private final fdjx c;
    private final bwuv d;
    private final dggw e;
    private final fcsu f;
    private final ared g;
    private final feav h;
    private final Map i;
    private final Map j;
    private final ctxu k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctvo(fdjx fdjxVar, fdjx fdjxVar2, bwuv bwuvVar, ctxu ctxuVar, dggw dggwVar, fcsu fcsuVar, fcsu fcsuVar2, apwn apwnVar, ared aredVar) {
        fdjxVar.getClass();
        fdjxVar2.getClass();
        bwuvVar.getClass();
        ctxuVar.getClass();
        dggwVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        apwnVar.getClass();
        this.b = fdjxVar;
        this.c = fdjxVar2;
        this.d = bwuvVar;
        this.k = ctxuVar;
        this.e = dggwVar;
        this.f = fcsuVar;
        this.g = aredVar;
        this.h = new feaz();
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [ctvo] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0070 -> B:23:0x0073). Please report as a decompilation issue!!! */
    @Override // defpackage.ctvb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, aoer aoerVar, fcxy fcxyVar) throws Throwable {
        ctvj ctvjVar;
        Iterator it;
        ArrayList arrayList;
        aoer aoerVar2;
        if (fcxyVar instanceof ctvj) {
            ctvjVar = (ctvj) fcxyVar;
            int i = ctvjVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctvjVar.g = i - Integer.MIN_VALUE;
            } else {
                ctvjVar = new ctvj(this, fcxyVar);
            }
        }
        Object obj = ctvjVar.e;
        fcyl fcylVar = fcyl.a;
        int i2 = ctvjVar.g;
        if (i2 == 0) {
            fctl.b(obj);
            ArrayList arrayList2 = new ArrayList(fcva.p(list, 10));
            it = list.iterator();
            arrayList = arrayList2;
            aoerVar2 = aoerVar;
            if (it.hasNext()) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return obj;
        }
        ?? r8 = ctvjVar.d;
        ?? r9 = ctvjVar.c;
        ?? r2 = ctvjVar.b;
        ?? r5 = ctvjVar.a;
        fctl.b(obj);
        aoer aoerVar3 = r5;
        ArrayList arrayList3 = r8;
        Iterator it2 = r9;
        arrayList3.add((fdkf) obj);
        arrayList = r2;
        aoerVar2 = aoerVar3;
        it = it2;
        if (it.hasNext()) {
            ChipData chipData = (ChipData) it.next();
            ctvjVar.a = aoerVar2;
            ctvjVar.b = arrayList;
            ctvjVar.c = it;
            ctvjVar.d = arrayList;
            ctvjVar.g = 1;
            Object objG = g(chipData, true, aoerVar2, ctvjVar);
            if (objG != fcylVar) {
                aoerVar3 = aoerVar2;
                obj = objG;
                r2 = arrayList;
                arrayList3 = arrayList;
                it2 = it;
                arrayList3.add((fdkf) obj);
                arrayList = r2;
                aoerVar2 = aoerVar3;
                it = it2;
                if (it.hasNext()) {
                    ctvjVar.a = null;
                    ctvjVar.b = null;
                    ctvjVar.c = null;
                    ctvjVar.d = null;
                    ctvjVar.g = 2;
                    Object objA = fdii.a(arrayList, ctvjVar);
                    if (objA != fcylVar) {
                        return objA;
                    }
                }
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [ctvo] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x006c -> B:23:0x006d). Please report as a decompilation issue!!! */
    @Override // defpackage.ctvb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(List list, fcxy fcxyVar) throws Throwable {
        ctvn ctvnVar;
        Iterator it;
        ArrayList arrayList;
        if (fcxyVar instanceof ctvn) {
            ctvnVar = (ctvn) fcxyVar;
            int i = ctvnVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctvnVar.f = i - Integer.MIN_VALUE;
            } else {
                ctvnVar = new ctvn(this, fcxyVar);
            }
        }
        Object objG = ctvnVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = ctvnVar.f;
        if (i2 == 0) {
            fctl.b(objG);
            ArrayList arrayList2 = new ArrayList(fcva.p(list, 10));
            it = list.iterator();
            arrayList = arrayList2;
            if (it.hasNext()) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objG);
            return objG;
        }
        ?? r8 = ctvnVar.c;
        ?? r2 = ctvnVar.b;
        ?? r5 = ctvnVar.a;
        fctl.b(objG);
        Iterator it2 = r2;
        ArrayList arrayList3 = r8;
        arrayList3.add((fdkf) objG);
        arrayList = r5;
        it = it2;
        if (it.hasNext()) {
            ChipData chipData = (ChipData) it.next();
            ctvnVar.a = arrayList;
            ctvnVar.b = it;
            ctvnVar.c = arrayList;
            ctvnVar.f = 1;
            objG = g(chipData, false, null, ctvnVar);
            if (objG != fcylVar) {
                r5 = arrayList;
                it2 = it;
                arrayList3 = arrayList;
                arrayList3.add((fdkf) objG);
                arrayList = r5;
                it = it2;
                if (it.hasNext()) {
                    ctvnVar.a = null;
                    ctvnVar.b = null;
                    ctvnVar.c = null;
                    ctvnVar.f = 2;
                    Object objA = fdii.a(arrayList, ctvnVar);
                    if (objA != fcylVar) {
                        return objA;
                    }
                }
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ChipData chipData, boolean z, aoer aoerVar, fcxy fcxyVar) {
        ctvf ctvfVar;
        int i;
        ChipData chipData2;
        if (fcxyVar instanceof ctvf) {
            ctvfVar = (ctvf) fcxyVar;
            int i2 = ctvfVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ctvfVar.c = i2 - Integer.MIN_VALUE;
            } else {
                ctvfVar = new ctvf(this, fcxyVar);
            }
        }
        ctvf ctvfVar2 = ctvfVar;
        Object objA = ctvfVar2.a;
        fcyl fcylVar = fcyl.a;
        int i3 = ctvfVar2.c;
        if (i3 == 0) {
            fctl.b(objA);
            fdjx fdjxVar = this.c;
            fcyi fcyiVar = fcyi.a;
            fdjz fdjzVar = fdjz.a;
            i = 2;
            try {
                List listG = fcva.g(fdin.b(fdjxVar, eicg.a(fcyiVar), fdjzVar, new ctvc(null, this, chipData)), fdin.b(fdjxVar, eicg.a(fcyiVar), fdjzVar, new ctvd(null, z, this, chipData, aoerVar)), fdin.b(fdjxVar, eicg.a(fcyiVar), fdjzVar, new ctve(null, z, this, chipData)));
                ctvfVar2.d = chipData;
                ctvfVar2.c = 1;
                objA = fdii.a(listG, ctvfVar2);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                chipData2 = chipData;
            } catch (Exception e) {
                e = e;
                chipData2 = chipData;
                if ((e instanceof assm) && !(e instanceof efar)) {
                    throw e;
                }
                cqbd cqbdVarE = a.e();
                cqbdVarE.I("Failed to get Rcs capabilities");
                cqbdVarE.s(e);
                return new ctva(chipData2, false, false, false);
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            chipData2 = ctvfVar2.d;
            try {
                fctl.b(objA);
                i = 2;
            } catch (Exception e2) {
                e = e2;
                if (e instanceof assm) {
                }
                cqbd cqbdVarE2 = a.e();
                cqbdVarE2.I("Failed to get Rcs capabilities");
                cqbdVarE2.s(e);
                return new ctva(chipData2, false, false, false);
            }
        }
        List list = (List) objA;
        return new ctva(chipData2, ((Boolean) list.get(0)).booleanValue(), ((Boolean) list.get(1)).booleanValue(), ((Boolean) list.get(i)).booleanValue());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v12, resolved type: E */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006d, code lost:
    
        if (r9 != r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(alqm alqmVar, aoer aoerVar, fcxy fcxyVar) {
        ctvg ctvgVar;
        if (fcxyVar instanceof ctvg) {
            ctvgVar = (ctvg) fcxyVar;
            int i = ctvgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctvgVar.c = i - Integer.MIN_VALUE;
            } else {
                ctvgVar = new ctvg(this, fcxyVar);
            }
        }
        Object objE = ctvgVar.a;
        Object obj = fcyl.a;
        int i2 = ctvgVar.c;
        if (i2 == 0) {
            fctl.b(objE);
            if (alqmVar.e().isEmpty()) {
                cqbd cqbdVarA = a.a();
                cqbdVarA.I("Skip fetching e2ee info for the recipient due to missing rcs identifier.");
                cqbdVarA.r();
                return false;
            }
            ctvgVar.c = 1;
            objE = e(alqmVar, aoerVar, ctvgVar);
            if (objE != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objE);
            bwvh bwvhVar = (bwvh) objE;
            if (bwvhVar == null || bwvhVar.b.isEmpty()) {
                cqbd cqbdVarA2 = a.a();
                cqbdVarA2.I("Empty e2eeInfo from chat end point");
                cqbdVarA2.r();
                return false;
            }
            bwvb bwvbVar = (bwvb) bwvhVar.b.get(0);
            evsx evsxVar = bwvbVar.e;
            evsy evsyVar = bwvb.a;
            return Boolean.valueOf(new evsz(evsxVar, evsyVar).contains(bwva.ONE_ON_ONE_ENCRYPTION) && new evsz(bwvbVar.e, evsyVar).contains(bwva.GROUP_ENCRYPTION));
        }
        fctl.b(objE);
        eiju eijuVarB = this.d.b((bwvf) objE);
        ctvgVar.c = 2;
        objE = fdxs.c(eijuVarB, ctvgVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v13, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(alqm alqmVar, aoer aoerVar, fcxy fcxyVar) throws Throwable {
        ctvh ctvhVar;
        alqm alqmVar2;
        if (fcxyVar instanceof ctvh) {
            ctvhVar = (ctvh) fcxyVar;
            int i = ctvhVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctvhVar.d = i - Integer.MIN_VALUE;
            } else {
                ctvhVar = new ctvh(this, fcxyVar);
            }
        }
        Object objA = ctvhVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ctvhVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            if (aoerVar == null) {
                throw new IllegalStateException("The provided self identity to group capability cache was null.");
            }
            chtk chtkVar = (chtk) this.f.b();
            SelfIdentityId selfIdentityIdH = aoerVar.h();
            ctvhVar.a = alqmVar;
            ctvhVar.d = 1;
            objA = fdin.a(eicg.a(chtkVar.d), new chtg(null, chtkVar, selfIdentityIdH), ctvhVar);
            alqmVar2 = alqmVar;
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = ctvhVar.a;
            fctl.b(objA);
            alqmVar2 = obj;
        }
        aubq aubqVar = (aubq) objA;
        bwvc bwvcVar = (bwvc) bwvf.a.createBuilder();
        bwvcVar.getClass();
        bwvd bwvdVar = (bwvd) bwve.a.createBuilder();
        bwvdVar.getClass();
        DesugarCollections.unmodifiableList(((bwve) bwvdVar.instance).b).getClass();
        Object objOrElseThrow = alqmVar2.e().orElseThrow();
        objOrElseThrow.getClass();
        bwvdVar.a((aubq) objOrElseThrow);
        evsn evsnVarBuild = bwvdVar.build();
        evsnVarBuild.getClass();
        bwvcVar.copyOnWrite();
        bwvf bwvfVar = (bwvf) bwvcVar.instance;
        bwvfVar.d = (bwve) evsnVarBuild;
        bwvfVar.c = 1;
        aubqVar.getClass();
        bwvcVar.copyOnWrite();
        bwvf bwvfVar2 = (bwvf) bwvcVar.instance;
        bwvfVar2.f = aubqVar;
        bwvfVar2.b |= 2;
        evsn evsnVarBuild2 = bwvcVar.build();
        evsnVarBuild2.getClass();
        return (bwvf) evsnVarBuild2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(alqm alqmVar, fcxy fcxyVar) {
        ctvi ctviVar;
        if (fcxyVar instanceof ctvi) {
            ctviVar = (ctvi) fcxyVar;
            int i = ctviVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctviVar.c = i - Integer.MIN_VALUE;
            } else {
                ctviVar = new ctvi(this, fcxyVar);
            }
        }
        Object objC = ctviVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctviVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (alqmVar.r() && alqmVar.e().isPresent() && this.e.v(((aubq) alqmVar.e().get()).d)) {
                return true;
            }
            eiju eijuVar = this.k.b(alqmVar).b;
            ctviVar.c = 1;
            objC = fdxs.c(eijuVar, ctviVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return Boolean.valueOf(((anyy) objC).r());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008f A[Catch: all -> 0x00ad, TryCatch #1 {all -> 0x00ad, blocks: (B:23:0x0085, B:25:0x008f, B:26:0x00a7), top: B:47:0x0085 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d5 A[Catch: all -> 0x00f3, TryCatch #0 {all -> 0x00f3, blocks: (B:35:0x00cb, B:37:0x00d5, B:38:0x00ed), top: B:45:0x00cb }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(ChipData chipData, boolean z, aoer aoerVar, fcxy fcxyVar) throws Throwable {
        ctvk ctvkVar;
        ChipData chipData2;
        aoer aoerVar2;
        feav feavVar;
        boolean z2;
        ChipData chipData3;
        aoer aoerVar3;
        feav feavVar2;
        boolean z3;
        Object objB;
        Object objB2;
        if (fcxyVar instanceof ctvk) {
            ctvkVar = (ctvk) fcxyVar;
            int i = ctvkVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctvkVar.e = i - Integer.MIN_VALUE;
            } else {
                ctvkVar = new ctvk(this, fcxyVar);
            }
        }
        Object obj = ctvkVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = ctvkVar.e;
        if (i2 == 0) {
            fctl.b(obj);
            if (z && ((eoth) ((arcn) this.g).a.b()).a("bugle.separate_group_chat_capability_cache_for_e2ee")) {
                feav feavVar3 = this.h;
                ctvkVar.f = chipData;
                ctvkVar.a = aoerVar;
                ctvkVar.g = (feaz) feavVar3;
                ctvkVar.b = true;
                ctvkVar.e = 1;
                if (feavVar3.b(ctvkVar) != fcylVar) {
                    chipData3 = chipData;
                    aoerVar3 = aoerVar;
                    feavVar2 = feavVar3;
                    z3 = z;
                    Map map = this.j;
                    alqm alqmVar = chipData3.a;
                    objB = map.get(alqmVar);
                    if (objB == null) {
                    }
                    return (fdkf) objB;
                }
            } else {
                feav feavVar4 = this.h;
                ctvkVar.f = chipData;
                ctvkVar.a = aoerVar;
                ctvkVar.g = (feaz) feavVar4;
                ctvkVar.b = z;
                ctvkVar.e = 2;
                if (feavVar4.b(ctvkVar) != fcylVar) {
                    chipData2 = chipData;
                    aoerVar2 = aoerVar;
                    feavVar = feavVar4;
                    z2 = z;
                    Map map2 = this.i;
                    alqm alqmVar2 = chipData2.a;
                    objB2 = map2.get(alqmVar2);
                    if (objB2 == null) {
                    }
                    return (fdkf) objB2;
                }
            }
            return fcylVar;
        }
        if (i2 == 1) {
            boolean z4 = ctvkVar.b;
            feaz feazVar = ctvkVar.g;
            Object obj2 = ctvkVar.a;
            ChipData chipData4 = ctvkVar.f;
            fctl.b(obj);
            aoerVar3 = obj2;
            chipData3 = chipData4;
            z3 = z4;
            feavVar2 = feazVar;
            try {
                Map map3 = this.j;
                alqm alqmVar3 = chipData3.a;
                objB = map3.get(alqmVar3);
                if (objB == null) {
                    fdjx fdjxVar = this.b;
                    fcyi fcyiVar = fcyi.a;
                    objB = fdin.b(fdjxVar, eicg.a(fcyiVar), fdjz.a, new ctvl(null, this, chipData3, z3, aoerVar3));
                    map3.put(alqmVar3, objB);
                }
                return (fdkf) objB;
            } finally {
            }
        }
        if (i2 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean z5 = ctvkVar.b;
        feaz feazVar2 = ctvkVar.g;
        Object obj3 = ctvkVar.a;
        ChipData chipData5 = ctvkVar.f;
        fctl.b(obj);
        aoerVar2 = obj3;
        chipData2 = chipData5;
        z2 = z5;
        feavVar = feazVar2;
        try {
            Map map22 = this.i;
            alqm alqmVar22 = chipData2.a;
            objB2 = map22.get(alqmVar22);
            if (objB2 == null) {
                fdjx fdjxVar2 = this.b;
                fcyi fcyiVar2 = fcyi.a;
                objB2 = fdin.b(fdjxVar2, eicg.a(fcyiVar2), fdjz.a, new ctvm(null, this, chipData2, z2, aoerVar2));
                map22.put(alqmVar22, objB2);
            }
            return (fdkf) objB2;
        } finally {
        }
    }
}
