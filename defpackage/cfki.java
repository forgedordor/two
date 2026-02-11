package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient;
import j$.util.Optional;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfki {
    private static final eksp b = eksp.c("BugleDitto");
    public final fdjx a;
    private final crnp c;
    private final ajln d;
    private final anty e;
    private final alrj f;
    private final cfkt g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfki(fdjx fdjxVar, crnp crnpVar, ajln ajlnVar, anty antyVar, alrj alrjVar, cfkt cfktVar) {
        fdjxVar.getClass();
        crnpVar.getClass();
        ajlnVar.getClass();
        antyVar.getClass();
        alrjVar.getClass();
        cfktVar.getClass();
        this.a = fdjxVar;
        this.c = crnpVar;
        this.d = ajlnVar;
        this.e = antyVar;
        this.f = alrjVar;
        this.g = cfktVar;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:82:0x0024 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00da, code lost:
    
        if (r13 != r1) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v0, types: [aoer] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v23, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r11v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(aoer aoerVar, List list, String str, fcxy fcxyVar) throws Throwable {
        cfkf cfkfVar;
        eieu eieuVarH;
        Throwable th;
        eieu eieuVar;
        List list2;
        boolean zA;
        List list3;
        List list4;
        List list5;
        if (fcxyVar instanceof cfkf) {
            cfkfVar = (cfkf) fcxyVar;
            int i = cfkfVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfkfVar.e = i - Integer.MIN_VALUE;
            } else {
                cfkfVar = new cfkf(this, fcxyVar);
            }
        }
        Object objC = cfkfVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = cfkfVar.e;
        boolean z = false;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                if (!eicg.b(cfkfVar.u())) {
                    throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                }
                eieuVarH = eiiy.h("DittoSelfRcsAvailability");
                list2 = list;
                if (aoerVar != 0) {
                    try {
                        anpj anpjVarF = aoerVar.f();
                        list2 = list;
                        if (anpjVarF != null) {
                            eiju eijuVarB = anpjVarF.b();
                            list2 = list;
                            if (eijuVarB != null) {
                                cfkfVar.a = list;
                                cfkfVar.b = str;
                                cfkfVar.f = eieuVarH;
                                cfkfVar.e = 1;
                                Object objC2 = fdxs.c(eijuVarB, cfkfVar);
                                if (objC2 != fcylVar) {
                                    objC = objC2;
                                    eieuVar = eieuVarH;
                                    list4 = list;
                                }
                                return fcylVar;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        eieuVar = eieuVarH;
                        throw th;
                    }
                }
                eieuVar = eieuVarH;
                zA = false;
                list3 = list2;
                fczl.a(eieuVar, null);
                if (!zA) {
                    return false;
                }
                ((eksl) b.h()).t("Querying RCS Capabilities for all recipients. %s.", str);
                if (!eicg.b(cfkfVar.u())) {
                    throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                }
                eieu eieuVarH2 = eiiy.h("DittoGroupRcsCapabilities");
                eiju eijuVarB2 = this.e.D(ekfv.a(list3), 1).b();
                cfkfVar.a = list3;
                cfkfVar.b = eieuVarH2;
                cfkfVar.f = null;
                cfkfVar.e = 2;
                objC = fdxs.c(eijuVarB2, cfkfVar);
                aoerVar = eieuVarH2;
                list5 = list3;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Closeable closeable = (Closeable) cfkfVar.b;
                    ?? r11 = cfkfVar.a;
                    fctl.b(objC);
                    aoerVar = closeable;
                    list5 = r11;
                    Map map = (Map) objC;
                    fczl.a(aoerVar, null);
                    if ((list5 instanceof Collection) && list5.isEmpty()) {
                        z = true;
                    } else {
                        Iterator it = list5.iterator();
                        while (it.hasNext()) {
                            anyy anyyVar = (anyy) map.get(((Recipient) it.next()).g());
                            if (anyyVar == null || !anyyVar.r()) {
                                break;
                            }
                        }
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
                eieuVar = cfkfVar.f;
                String str2 = (String) cfkfVar.b;
                ?? r12 = cfkfVar.a;
                try {
                    fctl.b(objC);
                    str = str2;
                    list4 = r12;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        fczl.a(eieuVar, th);
                        throw th4;
                    }
                }
            }
            aoio aoioVar = (aoio) objC;
            if (aoioVar != null) {
                zA = aoioVar.a();
                list3 = list4;
                fczl.a(eieuVar, null);
                if (!zA) {
                }
            } else {
                eieuVarH = eieuVar;
                list2 = list4;
                eieuVar = eieuVarH;
                zA = false;
                list3 = list2;
                fczl.a(eieuVar, null);
                if (!zA) {
                }
            }
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v35, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r0v37, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v15, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0265, code lost:
    
        if (r3 != r5) goto L100;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0235 A[PHI: r2 r3 r6 r7
      0x0235: PHI (r2v9 java.lang.Object) = (r2v25 java.lang.Object), (r2v26 java.lang.Object) binds: [B:73:0x01b7, B:96:0x0234] A[DONT_GENERATE, DONT_INLINE]
      0x0235: PHI (r3v33 java.lang.String) = (r3v30 java.lang.String), (r3v42 java.lang.String) binds: [B:73:0x01b7, B:96:0x0234] A[DONT_GENERATE, DONT_INLINE]
      0x0235: PHI (r6v6 java.util.ArrayList) = (r6v18 java.util.ArrayList), (r6v19 java.util.ArrayList) binds: [B:73:0x01b7, B:96:0x0234] A[DONT_GENERATE, DONT_INLINE]
      0x0235: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v7 java.lang.String) binds: [B:73:0x01b7, B:96:0x0234] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(eoys eoysVar, String str, fcxy fcxyVar) throws Throwable {
        cfkg cfkgVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str2;
        String str3;
        int size;
        eoys eoysVar2;
        String str4;
        ArrayList arrayList3;
        Object obj;
        ArrayList arrayList4;
        Object obj2;
        eoys eoysVar3 = eoysVar;
        String str5 = str;
        if (fcxyVar instanceof cfkg) {
            cfkgVar = (cfkg) fcxyVar;
            int i = cfkgVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfkgVar.f = i - Integer.MIN_VALUE;
            } else {
                cfkgVar = new cfkg(this, fcxyVar);
            }
        }
        Object objB = cfkgVar.d;
        Object obj3 = fcyl.a;
        int i2 = cfkgVar.f;
        try {
            if (i2 == 0) {
                fctl.b(objB);
                if (!this.c.d()) {
                    ((eksl) b.j()).q("Unable to create conversation: Not Default Messaging App.");
                    return new cfke(7);
                }
                evtg<eowf> evtgVar = eoysVar3.b;
                evtgVar.getClass();
                ArrayList arrayList5 = new ArrayList(fcva.p(evtgVar, 10));
                for (eowf eowfVar : evtgVar) {
                    alrj alrjVar = this.f;
                    String str6 = eowfVar.d;
                    if (str6.length() == 0) {
                        str6 = eowfVar.c;
                    }
                    arrayList5.add(alrjVar.n(str6));
                }
                ArrayList arrayList6 = new ArrayList();
                for (Object obj4 : arrayList5) {
                    if (!((alqm) obj4).w()) {
                        arrayList6.add(obj4);
                    }
                }
                ArrayList arrayList7 = new ArrayList(fcva.p(arrayList6, 10));
                Iterator it = arrayList6.iterator();
                while (it.hasNext()) {
                    arrayList7.add(this.e.h((alqm) it.next()));
                }
                if (arrayList7.size() != eoysVar3.b.size()) {
                    ((eksl) b.j()).I("Found different count of Recipients [%s] vs Destinations [%s] in the request. %s.", Integer.valueOf(arrayList7.size()), Integer.valueOf(eoysVar3.b.size()), str5);
                }
                if (arrayList7.isEmpty()) {
                    ((eksl) b.j()).t("Unable to create conversation: Empty destination list. %s.", str5);
                    return new cfke(4);
                }
                cfkt cfktVar = this.g;
                epes epesVar = eoysVar3.e;
                if (epesVar == null) {
                    epesVar = epes.a;
                }
                epesVar.getClass();
                cfkgVar.a = eoysVar3;
                cfkgVar.g = str5;
                cfkgVar.b = arrayList7;
                cfkgVar.f = 1;
                objB = cfktVar.b(epesVar, cfkgVar);
                arrayList = arrayList7;
                if (objB != obj3) {
                }
                return obj3;
            }
            if (i2 == 1) {
                Object obj5 = cfkgVar.b;
                str5 = cfkgVar.g;
                eoys eoysVar4 = (eoys) cfkgVar.a;
                fctl.b(objB);
                arrayList = obj5;
                eoysVar3 = eoysVar4;
            } else {
                if (i2 == 2) {
                    Object obj6 = cfkgVar.b;
                    str5 = cfkgVar.g;
                    eoys eoysVar5 = (eoys) cfkgVar.a;
                    fctl.b(objB);
                    arrayList2 = obj6;
                    eoysVar3 = eoysVar5;
                    str2 = str5;
                    aoer aoerVar = (aoer) objB;
                    str3 = eoysVar3.c;
                    if (str3.length() == 0) {
                        str3 = null;
                    }
                    size = arrayList2.size();
                    obj = aoerVar;
                    arrayList3 = arrayList2;
                    if (size <= 1) {
                        cfkgVar.a = eoysVar3;
                        cfkgVar.g = str2;
                        cfkgVar.b = arrayList2;
                        cfkgVar.c = aoerVar;
                        cfkgVar.h = str3;
                        cfkgVar.f = 3;
                        Object objA = a(aoerVar, arrayList2, str2, cfkgVar);
                        if (objA != obj3) {
                            eoysVar2 = eoysVar3;
                            str4 = str3;
                            objB = objA;
                            obj2 = aoerVar;
                            arrayList4 = arrayList2;
                            if (((Boolean) objB).booleanValue()) {
                            }
                            str3 = str4;
                            obj = obj2;
                            arrayList3 = arrayList4;
                            Object obj7 = obj;
                            str5 = str2;
                            ((eksl) b.h()).t("Getting/Creating conversation. %s.", str5);
                            eiju eijuVarO = this.d.o(Optional.ofNullable(obj7), ekfv.a(arrayList3), str3);
                            eijuVarO.getClass();
                            cfkgVar.a = str5;
                            cfkgVar.g = null;
                            cfkgVar.b = null;
                            cfkgVar.c = null;
                            cfkgVar.h = null;
                            cfkgVar.f = 4;
                            objB = fdxs.c(eijuVarO, cfkgVar);
                        }
                    } else {
                        Object obj72 = obj;
                        str5 = str2;
                        ((eksl) b.h()).t("Getting/Creating conversation. %s.", str5);
                        eiju eijuVarO2 = this.d.o(Optional.ofNullable(obj72), ekfv.a(arrayList3), str3);
                        eijuVarO2.getClass();
                        cfkgVar.a = str5;
                        cfkgVar.g = null;
                        cfkgVar.b = null;
                        cfkgVar.c = null;
                        cfkgVar.h = null;
                        cfkgVar.f = 4;
                        objB = fdxs.c(eijuVarO2, cfkgVar);
                    }
                    return obj3;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str5 = (String) cfkgVar.a;
                    fctl.b(objB);
                    return new cfke(3, ((Conversation) objB).d());
                }
                str4 = cfkgVar.h;
                Object obj8 = cfkgVar.c;
                Object obj9 = cfkgVar.b;
                str2 = cfkgVar.g;
                eoysVar2 = (eoys) cfkgVar.a;
                fctl.b(objB);
                obj2 = obj8;
                arrayList4 = obj9;
                if (((Boolean) objB).booleanValue()) {
                    if (str4 != null && str4.length() != 0) {
                        ((eksl) b.j()).t("Unable to create RCS Group conversation. Conversation name provided but not all support RCS. %s.", str2);
                        return new cfke(6);
                    }
                    ((eksl) b.h()).t("Rcs is NOT available for all group members. An xMS group will be created. %s.", str2);
                } else {
                    if (!eoysVar2.d && (str4 == null || str4.length() == 0)) {
                        ((eksl) b.j()).t("Unable to create RCS Group conversation without a conversation name. %s.", str2);
                        return new cfke(5);
                    }
                    ((eksl) b.h()).t("All Group recipients RCS enabled. %s.", str2);
                }
                str3 = str4;
                obj = obj2;
                arrayList3 = arrayList4;
                Object obj722 = obj;
                str5 = str2;
                ((eksl) b.h()).t("Getting/Creating conversation. %s.", str5);
                eiju eijuVarO22 = this.d.o(Optional.ofNullable(obj722), ekfv.a(arrayList3), str3);
                eijuVarO22.getClass();
                cfkgVar.a = str5;
                cfkgVar.g = null;
                cfkgVar.b = null;
                cfkgVar.c = null;
                cfkgVar.h = null;
                cfkgVar.f = 4;
                objB = fdxs.c(eijuVarO22, cfkgVar);
            }
            if (!((Boolean) objB).booleanValue()) {
                eksl ekslVar = (eksl) b.j();
                ekrz ekrzVar = cqnc.w;
                epes epesVar2 = eoysVar3.e;
                if (epesVar2 == null) {
                    epesVar2 = epes.a;
                }
                ekslVar.X(ekrzVar, new Integer(epesVar2.c));
                ekslVar.t("Missing or invalid subscriptionId. %s.", str5);
                return new cfke(8);
            }
            cfkt cfktVar2 = this.g;
            epes epesVar3 = eoysVar3.e;
            if (epesVar3 == null) {
                epesVar3 = epes.a;
            }
            epesVar3.getClass();
            cfkgVar.a = eoysVar3;
            cfkgVar.g = str5;
            cfkgVar.b = arrayList;
            cfkgVar.f = 2;
            objB = cfktVar2.a(epesVar3, cfkgVar);
            arrayList2 = arrayList;
            if (objB != obj3) {
                str2 = str5;
                aoer aoerVar2 = (aoer) objB;
                str3 = eoysVar3.c;
                if (str3.length() == 0) {
                }
                size = arrayList2.size();
                obj = aoerVar2;
                arrayList3 = arrayList2;
                if (size <= 1) {
                }
            }
            return obj3;
        } catch (Exception e) {
            ((eksl) ((eksl) b.j()).g(e)).t("Failed to create conversation. %s.", str5);
            return new cfke(4);
        }
    }
}
