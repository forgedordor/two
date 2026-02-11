package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csli implements cscu, csde {
    public static final cczv a;
    public static final cczi b;
    public static final cczi c;
    public static final ejxr d;
    private static final ekrg g = ekrg.c("com/google/android/apps/messaging/shared/util/spam/safeurl/SafeUrlSpamProtection");
    public final fcsu e;
    public final fcsu f;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;
    private final fcyh k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        dzzf dzzfVar = cdag.b;
        ewtl ewtlVar = (ewtl) ewtm.a.createBuilder();
        ewtlVar.a(30);
        ewtlVar.a(30);
        ewtlVar.a(30);
        a = cdag.t(dzzfVar, "safe_url_recheck_delay_array_seconds", ewtlVar.build(), new dzze() { // from class: csky
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dzze
            public final Object a(byte[] bArr) {
                return (ewtm) evsn.parseFrom(ewtm.a, bArr);
            }
        });
        b = cdag.m(cdag.b, "enable_safe_url_on_click_prevent_redundant_check", true);
        c = cdag.m(cdag.b, "enable_safe_url_reclassify_after_verdict", false);
        d = cdag.v("safe_url_optimize_reclassification");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csli(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcyh fcyhVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcyhVar.getClass();
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.h = fcsuVar3;
        this.i = fcsuVar4;
        this.j = fcsuVar5;
        this.k = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final csdl a() {
        return csdl.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final eieu b() {
        return eiiy.a("SafeUrlSpamProtection.classify");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final eieu c() {
        return eiiy.a("SafeUrlSpamProtection.reclassify");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final Object d(csch cschVar, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.k), new cslb(null, this, cschVar), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final Object e(csch cschVar, int i, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.k), new csle(null, this, cschVar, i), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final /* synthetic */ boolean f() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csde
    public final eieu g() {
        return eiiy.a("SafeUrlSpamProtection.classifyOnClickTrace");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csde
    public final Object h(csch cschVar, String str, fcxy fcxyVar) {
        if (str.length() > 0) {
            return fdin.a(eicg.a(this.k), new cslc(null, this, cschVar, str), fcxyVar);
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(csch cschVar, List list, fcxy fcxyVar) {
        csld csldVar;
        Object next;
        if (fcxyVar instanceof csld) {
            csldVar = (csld) fcxyVar;
            int i = csldVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csldVar.c = i - Integer.MIN_VALUE;
            } else {
                csldVar = new csld(this, fcxyVar);
            }
        }
        Object objA = csldVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csldVar.c;
        sck sckVarA = null;
        try {
            if (i2 == 0) {
                fctl.b(objA);
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(auvw.e(((bbgw) this.i.b()).a((String) it.next(), cschVar.h)));
                }
                csldVar.d = cschVar;
                csldVar.c = 1;
                objA = fdii.a(arrayList, csldVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cschVar = csldVar.d;
                fctl.b(objA);
            }
            List list2 = (List) objA;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                if ((((eyks) obj).b & 1) != 0) {
                    arrayList2.add(obj);
                }
            }
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    eyku eykuVar = ((eyks) next).h;
                    if (eykuVar == null) {
                        eykuVar = eyku.a;
                    }
                    int iA = felu.a(eykuVar.c);
                    if (iA == 0) {
                        iA = 1;
                    }
                    csdo csdoVarC = cskz.c(iA);
                    do {
                        Object next2 = it2.next();
                        eyku eykuVar2 = ((eyks) next2).h;
                        if (eykuVar2 == null) {
                            eykuVar2 = eyku.a;
                        }
                        int iA2 = felu.a(eykuVar2.c);
                        if (iA2 == 0) {
                            iA2 = 1;
                        }
                        csdo csdoVarC2 = cskz.c(iA2);
                        int iCompareTo = csdoVarC.compareTo(csdoVarC2);
                        if (iCompareTo < 0) {
                            csdoVarC = csdoVarC2;
                        }
                        if (iCompareTo < 0) {
                            next = next2;
                        }
                    } while (it2.hasNext());
                }
            } else {
                next = null;
            }
            eyks eyksVar = (eyks) next;
            if (eyksVar == null) {
                return null;
            }
            eyku eykuVar3 = eyksVar.h;
            if (eykuVar3 == null) {
                eykuVar3 = eyku.a;
            }
            String str = eykuVar3.d;
            if (str == null || str.length() == 0) {
                str = null;
            }
            eyku eykuVar4 = eyksVar.h;
            if (((eykuVar4 == null ? eyku.a : eykuVar4).b & 1) != 0) {
                if (eykuVar4 == null) {
                    eykuVar4 = eyku.a;
                }
                evyk evykVar = eykuVar4.e;
                if (evykVar == null) {
                    evykVar = evyk.a;
                }
                evykVar.getClass();
                sckVarA = cskz.a(evykVar);
            }
            eyku eykuVar5 = eyksVar.h;
            if (eykuVar5 == null) {
                eykuVar5 = eyku.a;
            }
            int iA3 = felu.a(eykuVar5.c);
            return new csla(iA3 != 0 ? iA3 : 1, str, sckVarA);
        } catch (Throwable th) {
            ((csed) this.h.b()).b(cschVar.r.a, th, csdl.g, eoeo.MESSAGE_RECEIPT, 0);
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v25, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0104 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(csch cschVar, List list, eoeo eoeoVar, Integer num, fcxy fcxyVar) {
        cslg cslgVar;
        Integer num2;
        csch cschVar2;
        Throwable th;
        eoeo eoeoVar2;
        ArrayList arrayList;
        eoeo eoeoVar3;
        eoeo eoeoVar4;
        csch cschVar3;
        Iterator it;
        Object next;
        eztm eztmVar;
        if (fcxyVar instanceof cslg) {
            cslgVar = (cslg) fcxyVar;
            int i = cslgVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cslgVar.d = i - Integer.MIN_VALUE;
            } else {
                cslgVar = new cslg(this, fcxyVar);
            }
        }
        cslg cslgVar2 = cslgVar;
        Object objA = cslgVar2.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cslgVar2.d;
        sck sckVarA = null;
        try {
            if (i2 == 0) {
                fctl.b(objA);
                eoeo eoeoVar5 = eoeo.RECLASSIFICATION;
                if (eoeoVar != eoeoVar5 && eoeoVar != eoeo.LINK_CLICK) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i3 = eoeoVar == eoeoVar5 ? 2 : 3;
                try {
                    ArrayList arrayList2 = new ArrayList();
                    fcyh fcyhVarA = eicg.a(this.k);
                    cslf cslfVar = new cslf(null, list, arrayList2, this, cschVar, i3);
                    cslgVar2.e = cschVar;
                    cslgVar2.f = eoeoVar;
                    num2 = num;
                    try {
                        cslgVar2.g = num2;
                        cslgVar2.a = arrayList2;
                        cslgVar2.d = 1;
                        if (fdin.a(fcyhVarA, cslfVar, cslgVar2) != fcylVar) {
                            cschVar2 = cschVar;
                            arrayList = arrayList2;
                            eoeoVar3 = eoeoVar;
                        }
                        return fcylVar;
                    } catch (Throwable th2) {
                        th = th2;
                        cschVar2 = cschVar;
                        th = th;
                        eoeoVar2 = eoeoVar;
                        ((csed) this.h.b()).b(cschVar2.r.a, th, csdl.g, eoeoVar2, num2 == null ? num2.intValue() : 0);
                        return null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    num2 = num;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    num2 = cslgVar2.g;
                    eoeoVar4 = cslgVar2.f;
                    cschVar3 = cslgVar2.e;
                    try {
                        fctl.b(objA);
                        it = fcva.ae((List) objA).iterator();
                        if (it.hasNext()) {
                            next = null;
                        } else {
                            next = it.next();
                            if (it.hasNext()) {
                                int iA = felu.a(((eztm) next).c);
                                if (iA == 0) {
                                    iA = 1;
                                }
                                csdo csdoVarC = cskz.c(iA);
                                do {
                                    Object next2 = it.next();
                                    int iA2 = felu.a(((eztm) next2).c);
                                    if (iA2 == 0) {
                                        iA2 = 1;
                                    }
                                    csdo csdoVarC2 = cskz.c(iA2);
                                    int iCompareTo = csdoVarC.compareTo(csdoVarC2);
                                    if (iCompareTo < 0) {
                                        csdoVarC = csdoVarC2;
                                    }
                                    if (iCompareTo < 0) {
                                        next = next2;
                                    }
                                } while (it.hasNext());
                            }
                        }
                        eztmVar = (eztm) next;
                        if (eztmVar != null) {
                            return null;
                        }
                        String str = eztmVar.d;
                        if (str == null || str.length() == 0) {
                            str = null;
                        }
                        if ((eztmVar.b & 2) != 0) {
                            evyk evykVar = eztmVar.e;
                            if (evykVar == null) {
                                evykVar = evyk.a;
                            }
                            evykVar.getClass();
                            sckVarA = cskz.a(evykVar);
                        }
                        int iA3 = felu.a(eztmVar.c);
                        return new csla(iA3 != 0 ? iA3 : 1, str, sckVarA);
                    } catch (Throwable th4) {
                        th = th4;
                        eoeoVar2 = eoeoVar4;
                        cschVar2 = cschVar3;
                        ((csed) this.h.b()).b(cschVar2.r.a, th, csdl.g, eoeoVar2, num2 == null ? num2.intValue() : 0);
                        return null;
                    }
                }
                Object obj = cslgVar2.a;
                Integer num3 = cslgVar2.g;
                eoeoVar3 = cslgVar2.f;
                cschVar2 = cslgVar2.e;
                try {
                    fctl.b(objA);
                    arrayList = obj;
                    num2 = num3;
                } catch (Throwable th5) {
                    th = th5;
                    num2 = num3;
                    eoeoVar2 = eoeoVar3;
                    ((csed) this.h.b()).b(cschVar2.r.a, th, csdl.g, eoeoVar2, num2 == null ? num2.intValue() : 0);
                    return null;
                }
            }
            cslgVar2.e = cschVar2;
            cslgVar2.f = eoeoVar3;
            cslgVar2.g = num2;
            cslgVar2.a = null;
            cslgVar2.d = 2;
            objA = fdii.a(arrayList, cslgVar2);
            if (objA != fcylVar) {
                eoeoVar4 = eoeoVar3;
                cschVar3 = cschVar2;
                it = fcva.ae((List) objA).iterator();
                if (it.hasNext()) {
                }
                eztmVar = (eztm) next;
                if (eztmVar != null) {
                }
            }
            return fcylVar;
        } catch (Throwable th6) {
            th = th6;
            eoeoVar2 = eoeoVar3;
            ((csed) this.h.b()).b(cschVar2.r.a, th, csdl.g, eoeoVar2, num2 == null ? num2.intValue() : 0);
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean k() {
        if (((afhk) this.j.b()).c()) {
            return true;
        }
        ekrw ekrwVarE = g.e();
        ekrwVarE.X(eksq.a, "BugleSpam");
        ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/util/spam/safeurl/SafeUrlSpamProtection", "allowedToCheckUrls", 291, "SafeUrlSpamProtection.kt")).q("Link preview disabled, skipping URL check");
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object l(csch cschVar) {
        if (k()) {
            String str = cschVar.l;
            if (str != null && str.length() != 0) {
                List listB = cdsc.b(str);
                if (listB != null && !listB.isEmpty()) {
                    return listB;
                }
                ekrw ekrwVarE = g.e();
                ekrwVarE.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/util/spam/safeurl/SafeUrlSpamProtection", "getUrlsFromMessage", 307, "SafeUrlSpamProtection.kt")).q("No urls found, skipping bad urls check.");
                return null;
            }
            ekrw ekrwVarE2 = g.e();
            ekrwVarE2.X(eksq.a, "BugleSpam");
            ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/util/spam/safeurl/SafeUrlSpamProtection", "getUrlsFromMessage", 301, "SafeUrlSpamProtection.kt")).q("No text in the message, skipping URL check.");
        }
        return null;
    }
}
