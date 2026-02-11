package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ProfilesTable;
import j$.time.Instant;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aobn implements aoay {
    public final Context b;
    public final fdjx c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final eizx h;
    private final fcsu j;
    private final fcsu k;
    private final fcsu l;
    private final dqsn m;
    private static final aoba i = new aoba();
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/recipient/sync/RecipientRepositoryProfileUpdateExtensionImpl");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aobn(Context context, fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, dqsn dqsnVar) {
        context.getClass();
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        dqsnVar.getClass();
        this.b = context;
        this.c = fdjxVar;
        this.d = fcsuVar;
        this.j = fcsuVar2;
        this.k = fcsuVar3;
        this.l = fcsuVar4;
        this.e = fcsuVar5;
        this.f = fcsuVar6;
        this.g = fcsuVar7;
        this.m = dqsnVar;
        this.h = new eizx();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoay
    public final eiju a(efwo efwoVar, anty antyVar, anue anueVar) {
        fcyi fcyiVar = fcyi.a;
        fdjz fdjzVar = fdjz.a;
        return auvw.a(fdin.b(this.c, eicg.a(fcyiVar), fdjzVar, new aobb(null, antyVar, efwoVar, anueVar)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(anty antyVar, antg antgVar, fcxy fcxyVar) throws Throwable {
        aobd aobdVar;
        eiju eijuVarA;
        antg antgVar2;
        Boolean bool;
        antg antgVar3;
        if (fcxyVar instanceof aobd) {
            aobdVar = (aobd) fcxyVar;
            int i2 = aobdVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aobdVar.e = i2 - Integer.MIN_VALUE;
            } else {
                aobdVar = new aobd(this, fcxyVar);
            }
        }
        Object objC = aobdVar.c;
        fcyl fcylVar = fcyl.a;
        int i3 = aobdVar.e;
        if (i3 == 0) {
            fctl.b(objC);
            anue anueVarF = antgVar.b().F();
            antq antqVarA = antgVar.a();
            Optional optional = ((antf) antyVar).h;
            if (optional.isEmpty()) {
                eijuVarA = eijx.e(false);
            } else {
                aobn aobnVar = (aobn) optional.get();
                eijuVarA = auvw.a(fdin.b(aobnVar.c, eicg.a(fcyi.a), fdjz.a, new aobm(null, aobnVar, antyVar, anueVarF, antqVarA)));
            }
            eijuVarA.getClass();
            aobdVar.a = antyVar;
            antgVar2 = antgVar;
            aobdVar.b = antgVar2;
            aobdVar.e = 1;
            objC = fdxs.c(eijuVarA, aobdVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bool = (Boolean) aobdVar.b;
            antgVar3 = (antg) aobdVar.a;
            fctl.b(objC);
            Boolean bool2 = (Boolean) objC;
            if (!bool.booleanValue() && bool2.booleanValue()) {
                return antgVar3.b();
            }
        }
        antg antgVar4 = (antg) aobdVar.b;
        anty antyVar2 = (anty) aobdVar.a;
        fctl.b(objC);
        antgVar2 = antgVar4;
        antyVar = antyVar2;
        Boolean bool3 = (Boolean) objC;
        eiju eijuVarG = antyVar.G(antgVar2.c(), antgVar2.g());
        eijuVarG.getClass();
        aobdVar.a = antgVar2;
        aobdVar.b = bool3;
        aobdVar.e = 2;
        Object objC2 = fdxs.c(eijuVarG, aobdVar);
        if (objC2 != fcylVar) {
            objC = objC2;
            bool = bool3;
            antgVar3 = antgVar2;
            Boolean bool22 = (Boolean) objC;
            return !bool.booleanValue() ? null : null;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v13, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008e A[Catch: all -> 0x003c, TryCatch #0 {all -> 0x003c, blocks: (B:12:0x0031, B:30:0x00b8, B:25:0x0088, B:27:0x008e, B:32:0x00ca, B:33:0x00da, B:35:0x00e0, B:37:0x00f0, B:40:0x00f9, B:41:0x00fd, B:20:0x004c, B:21:0x005b, B:23:0x0061, B:24:0x006b), top: B:54:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ca A[Catch: all -> 0x003c, TryCatch #0 {all -> 0x003c, blocks: (B:12:0x0031, B:30:0x00b8, B:25:0x0088, B:27:0x008e, B:32:0x00ca, B:33:0x00da, B:35:0x00e0, B:37:0x00f0, B:40:0x00f9, B:41:0x00fd, B:20:0x004c, B:21:0x005b, B:23:0x0061, B:24:0x006b), top: B:54:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00b1 -> B:30:0x00b8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(anty antyVar, List list, boolean z, fcxy fcxyVar) throws Throwable {
        aobe aobeVar;
        aoba aobaVar;
        LinkedHashMap linkedHashMap;
        Iterator it;
        if (fcxyVar instanceof aobe) {
            aobeVar = (aobe) fcxyVar;
            int i2 = aobeVar.g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aobeVar.g = i2 - Integer.MIN_VALUE;
            } else {
                aobeVar = new aobe(this, fcxyVar);
            }
        }
        Object obj = aobeVar.e;
        Object obj2 = fcyl.a;
        int i3 = aobeVar.g;
        try {
            if (i3 == 0) {
                fctl.b(obj);
                if (z) {
                    Object objB = this.l.b();
                    objB.getClass();
                    Iterator it2 = ((Iterable) objB).iterator();
                    while (it2.hasNext()) {
                        ((bxkq) it2.next()).c();
                    }
                }
                aobaVar = i;
                linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(list, 10)), 16));
                it = list.iterator();
                if (it.hasNext()) {
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = aobeVar.d;
                aoba aobaVar2 = aobeVar.h;
                anue anueVar = aobeVar.j;
                Object obj3 = aobeVar.c;
                Object obj4 = aobeVar.b;
                Object obj5 = aobeVar.a;
                anty antyVar2 = aobeVar.i;
                fctl.b(obj);
                aobe aobeVar2 = aobeVar;
                aoba aobaVar3 = aobaVar2;
                antyVar = antyVar2;
                Iterator it3 = obj4;
                LinkedHashMap linkedHashMap2 = obj3;
                aobe aobeVar3 = aobeVar2;
                LinkedHashMap linkedHashMap3 = obj5;
                fcti fctiVar = new fcti(anueVar, obj);
                linkedHashMap2.put(fctiVar.a, fctiVar.b);
                aobaVar = aobaVar3;
                aobeVar = aobeVar3;
                linkedHashMap = linkedHashMap3;
                it = it3;
                if (it.hasNext()) {
                    antg antgVar = (antg) it.next();
                    anue anueVarC = antgVar.c();
                    aobeVar.i = (antf) antyVar;
                    aobeVar.a = linkedHashMap;
                    aobeVar.b = it;
                    aobeVar.c = linkedHashMap;
                    aobeVar.j = anueVarC;
                    aobeVar.h = aobaVar;
                    aobeVar.d = z;
                    aobeVar.g = 1;
                    Object objB2 = b(antyVar, antgVar, aobeVar);
                    if (objB2 == obj2) {
                        return obj2;
                    }
                    it3 = it;
                    linkedHashMap2 = linkedHashMap;
                    aobeVar3 = aobeVar;
                    aobaVar3 = aobaVar;
                    obj = objB2;
                    anueVar = anueVarC;
                    linkedHashMap3 = linkedHashMap2;
                    fcti fctiVar2 = new fcti(anueVar, obj);
                    linkedHashMap2.put(fctiVar2.a, fctiVar2.b);
                    aobaVar = aobaVar3;
                    aobeVar = aobeVar3;
                    linkedHashMap = linkedHashMap3;
                    it = it3;
                    if (it.hasNext()) {
                        linkedHashMap.getClass();
                        ArrayList arrayList = new ArrayList();
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            fcti fctiVar3 = value != null ? new fcti(key, value) : null;
                            if (fctiVar3 != null) {
                                arrayList.add(fctiVar3);
                            }
                        }
                        return fcwa.k(arrayList);
                    }
                }
            }
        } finally {
            if (z) {
                Object objB3 = this.l.b();
                objB3.getClass();
                Iterator it4 = ((Iterable) objB3).iterator();
                while (it4.hasNext()) {
                    ((bxkq) it4.next()).d();
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v14, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0138 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0139 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(anty antyVar, ajmu ajmuVar, ekgb ekgbVar, boolean z, fcxy fcxyVar) throws Throwable {
        aobk aobkVar;
        anty antyVar2;
        anty antyVar3;
        List list;
        chjq chjqVar;
        List list2;
        anty antyVar4;
        chpc chpcVar;
        boolean z2 = z;
        if (fcxyVar instanceof aobk) {
            aobkVar = (aobk) fcxyVar;
            int i2 = aobkVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aobkVar.e = i2 - Integer.MIN_VALUE;
            } else {
                aobkVar = new aobk(this, fcxyVar);
            }
        }
        Object objB = aobkVar.c;
        Object obj = fcyl.a;
        int i3 = aobkVar.e;
        if (i3 == 0) {
            fctl.b(objB);
            List arrayList = new ArrayList();
            for (Object obj2 : ekgbVar) {
                ResolvedRecipient resolvedRecipient = (ResolvedRecipient) obj2;
                chsm chsmVar = (chsm) this.j.b();
                resolvedRecipient.getClass();
                if (chsmVar.a.g(resolvedRecipient.g().p(true)) && !resolvedRecipient.g().A() && !resolvedRecipient.g().z()) {
                    arrayList.add(obj2);
                }
            }
            aobkVar.f = (antf) antyVar;
            aobkVar.b = z2;
            aobkVar.e = 1;
            objB = ajmuVar.b(arrayList, z2, aobkVar);
            if (objB != obj) {
                antyVar2 = antyVar;
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(objB);
                    return objB;
                }
                z2 = aobkVar.b;
                Object obj3 = aobkVar.a;
                antyVar3 = aobkVar.f;
                fctl.b(objB);
                list = obj3;
                aobkVar.f = null;
                aobkVar.a = null;
                aobkVar.e = 4;
                Object objC = c(antyVar3, list, z2, aobkVar);
                return objC == obj ? obj : objC;
            }
            z2 = aobkVar.b;
            chjq chjqVar2 = aobkVar.g;
            Object obj4 = aobkVar.a;
            anty antyVar5 = aobkVar.f;
            fctl.b(objB);
            antyVar4 = antyVar5;
            chjqVar = chjqVar2;
            list2 = obj4;
            aobkVar.f = (antf) antyVar4;
            aobkVar.a = list2;
            aobkVar.g = null;
            aobkVar.b = z2;
            aobkVar.e = 3;
            if (chjqVar.b(aobkVar) != obj) {
                antyVar3 = antyVar4;
                list = list2;
                aobkVar.f = null;
                aobkVar.a = null;
                aobkVar.e = 4;
                Object objC2 = c(antyVar3, list, z2, aobkVar);
                if (objC2 == obj) {
                }
            }
        }
        z2 = aobkVar.b;
        antyVar2 = aobkVar.f;
        fctl.b(objB);
        List list3 = (List) objB;
        if (!z2 && (!(list3 instanceof Collection) || !list3.isEmpty())) {
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                antq antqVarA = ((antg) it.next()).a();
                if (((antqVarA == null || (chpcVar = ((chos) antqVarA).h) == null) ? null : chpcVar.b) == chpq.PROFILE_PEOPLE_SHARING_SOURCE) {
                    chjqVar = (chjq) this.k.b();
                    aobkVar.f = (antf) antyVar2;
                    aobkVar.a = list3;
                    aobkVar.g = chjqVar;
                    aobkVar.b = false;
                    aobkVar.e = 2;
                    if (chjqVar.a(aobkVar) != obj) {
                        anty antyVar6 = antyVar2;
                        list2 = list3;
                        antyVar4 = antyVar6;
                        aobkVar.f = (antf) antyVar4;
                        aobkVar.a = list2;
                        aobkVar.g = null;
                        aobkVar.b = z2;
                        aobkVar.e = 3;
                        if (chjqVar.b(aobkVar) != obj) {
                        }
                    }
                }
            }
        }
        antyVar3 = antyVar2;
        list = list3;
        aobkVar.f = null;
        aobkVar.a = null;
        aobkVar.e = 4;
        Object objC22 = c(antyVar3, list, z2, aobkVar);
        if (objC22 == obj) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(anty antyVar, anue anueVar, final antq antqVar, fcxy fcxyVar) {
        aobc aobcVar;
        if (fcxyVar instanceof aobc) {
            aobcVar = (aobc) fcxyVar;
            int i2 = aobcVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aobcVar.c = i2 - Integer.MIN_VALUE;
            } else {
                aobcVar = new aobc(this, fcxyVar);
            }
        }
        Object objC = aobcVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = aobcVar.c;
        if (i3 == 0) {
            fctl.b(objC);
            eieu eieuVarK = eiiy.k("getRecipientById");
            try {
                final antf antfVar = (antf) antyVar;
                eiju eijuVarH = antf.l(ekgb.r(anueVar)).x().h(new ejvr() { // from class: anrz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: E */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        ekgb ekgbVar = (ekgb) obj;
                        if (ekgbVar.isEmpty()) {
                            return null;
                        }
                        return antfVar.j((ParticipantsTable.BindData) ekgbVar.get(0));
                    }
                }, ((antf) antyVar).b);
                eieuVarK.b(eijuVarH);
                eieuVarK.close();
                aobcVar.d = (chos) antqVar;
                aobcVar.c = 1;
                objC = fdxs.c(eijuVarH, aobcVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } catch (Throwable th) {
                try {
                    eieuVarK.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            antqVar = aobcVar.d;
            fctl.b(objC);
        }
        final ResolvedRecipient resolvedRecipient = (ResolvedRecipient) objC;
        if (resolvedRecipient == null) {
            return false;
        }
        Object objC2 = this.m.c("internalUpdateUntrustedDisplayNameAndMetaDataV2", new ejxr() { // from class: aoaz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                Instant instant;
                chpc chpcVar;
                ResolvedRecipient resolvedRecipient2 = resolvedRecipient;
                long jLongValue = Long.valueOf(resolvedRecipient2.F().a).longValue();
                antq antqVar2 = antqVar;
                if (antqVar2 != null && ((chos) antqVar2).b) {
                    String[] strArr = ProfilesTable.a;
                    bsup bsupVar = new bsup();
                    bsupVar.am();
                    bsupVar.ap("profileIsTaleUpdater");
                    bsupVar.c(null);
                    bsupVar.d(null);
                    bsupVar.f(null);
                    bsupVar.e(null);
                    bsur bsurVar = new bsur();
                    bsurVar.b(jLongValue);
                    bsupVar.af(new bsuq(bsurVar));
                    bsupVar.a().e();
                }
                ProfilesTable.BindData bindDataB = anur.b(resolvedRecipient2);
                String strO = resolvedRecipient2.g().o();
                bsrs bsrsVarS = bindDataB.s();
                bsrsVarS.e(antqVar2 != null ? ((chos) antqVar2).g.c : null);
                bsrsVarS.h(antqVar2 != null ? ((chos) antqVar2).g.d : null);
                bsrsVarS.d(antqVar2 != null ? ((chos) antqVar2).g.e : null);
                bsrsVarS.l((antqVar2 == null || (chpcVar = ((chos) antqVar2).h) == null) ? null : chpcVar.a);
                bsrsVarS.i(jLongValue);
                bsrsVarS.k(strO);
                bsrsVarS.c(String.valueOf(resolvedRecipient2.a()));
                String strC = bindDataB.C();
                String string = (antqVar2 == null || (instant = ((chos) antqVar2).a) == null) ? null : Long.valueOf(instant.toEpochMilli()).toString();
                bsrsVarS.o((string == null && strC == null) ? null : string == null ? strC : strC != null ? (String) fcxl.c(string, strC) : string);
                ProfilesTable.BindData bindDataA = bsrsVarS.a();
                String[] strArr2 = ProfilesTable.a;
                bsur bsurVar2 = new bsur();
                bsurVar2.b(jLongValue);
                return Boolean.valueOf(bindDataA.G(new bsuq(bsurVar2)));
            }
        });
        objC2.getClass();
        return objC2;
    }
}
