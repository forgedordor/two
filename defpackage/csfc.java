package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csfc implements cscu {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/FuzzyMatchingSpamEnforcement");
    private final fcsu b;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csfc(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar4;
        this.e = fcsuVar5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final csdl a() {
        return csdl.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final eieu b() {
        return eiiy.a("FuzzyMatchingSpamEnforcement.classify");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final eieu c() {
        return eiiy.a("FuzzyMatchingSpamEnforcement.reclassify");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final Object d(csch cschVar, fcxy fcxyVar) {
        return g(cschVar, null, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final Object e(csch cschVar, int i, fcxy fcxyVar) {
        return g(cschVar, new Integer(i), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cscu
    public final /* synthetic */ boolean f() {
        return false;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0185 A[Catch: all -> 0x0211, TryCatch #0 {all -> 0x0211, blocks: (B:67:0x017b, B:69:0x0185, B:70:0x0194, B:72:0x019a, B:91:0x020b, B:92:0x0210), top: B:110:0x017b }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x020b A[Catch: all -> 0x0211, TRY_ENTER, TryCatch #0 {all -> 0x0211, blocks: (B:67:0x017b, B:69:0x0185, B:70:0x0194, B:72:0x019a, B:91:0x020b, B:92:0x0210), top: B:110:0x017b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(csch cschVar, Integer num, fcxy fcxyVar) throws Throwable {
        csfb csfbVar;
        csch cschVar2;
        Integer num2;
        String str;
        List list;
        Throwable th;
        eieu eieuVar;
        List list2;
        Integer num3;
        Iterator it;
        Integer num4 = num;
        if (fcxyVar instanceof csfb) {
            csfbVar = (csfb) fcxyVar;
            int i = csfbVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                csfbVar.e = i - Integer.MIN_VALUE;
            } else {
                csfbVar = new csfb(this, fcxyVar);
            }
        }
        Object objE = csfbVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = csfbVar.e;
        Integer numValueOf = null;
        if (i2 == 0) {
            fctl.b(objE);
            if (!((Boolean) csfa.a.e()).booleanValue()) {
                ekrw ekrwVarE = a.e();
                ekrwVarE.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/FuzzyMatchingSpamEnforcement", "classifyCore", 63, "FuzzyMatchingSpamEnforcement.kt")).q("feature flag disabled. skipping FuzzyMatching");
                return csdc.a();
            }
            cschVar2 = cschVar;
            csfbVar.a = cschVar2;
            csfbVar.b = num4;
            csfbVar.e = 1;
            if (((Boolean) csfa.b.e()).booleanValue() && num4 == null) {
                csfg csfgVar = (csfg) this.e.b();
                auvw.k(csfgVar.c, null, null, new csff(csfgVar, null), 3);
            }
            Object objB = ((csfj) this.d.b()).b(csfbVar);
            if (objB != fcylVar) {
                objB = fctx.a;
            }
            if (objB != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            num4 = (Integer) csfbVar.b;
            csch cschVar3 = (csch) csfbVar.a;
            fctl.b(objE);
            cschVar2 = cschVar3;
        } else {
            if (i2 == 2) {
                str = (String) csfbVar.b;
                num2 = (Integer) csfbVar.a;
                fctl.b(objE);
                list = (List) objE;
                if (!list.isEmpty()) {
                    ekrw ekrwVarE2 = a.e();
                    ekrwVarE2.X(eksq.a, "BugleSpam");
                    ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/FuzzyMatchingSpamEnforcement", "classifyCore", 76, "FuzzyMatchingSpamEnforcement.kt")).q("no spam templates, skipping FuzzyMatching");
                    return csdc.a();
                }
                if (!eicg.b(csfbVar.u())) {
                    throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                }
                eieu eieuVarH = eiiy.h("FuzzyMatchingSpamEnforcement#normalize");
                try {
                    csfm csfmVar = (csfm) this.c.b();
                    csfbVar.a = num2;
                    csfbVar.b = list;
                    csfbVar.f = eieuVarH;
                    csfbVar.e = 3;
                    Object objA = csfmVar.a(str, csfbVar);
                    if (objA != fcylVar) {
                        objE = objA;
                        list2 = list;
                        num3 = num2;
                        eieuVar = eieuVarH;
                        String str2 = (String) objE;
                        fczl.a(eieuVar, null);
                        eieu eieuVarH2 = eiiy.h("FuzzyMatchingSpamEnforcement#maxSimilarity");
                        it = list2.iterator();
                        if (it.hasNext()) {
                        }
                    }
                    return fcylVar;
                } catch (Throwable th2) {
                    th = th2;
                    eieuVar = eieuVarH;
                    throw th;
                }
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = csfbVar.f;
            list2 = (List) csfbVar.b;
            num3 = (Integer) csfbVar.a;
            try {
                fctl.b(objE);
                String str22 = (String) objE;
                fczl.a(eieuVar, null);
                eieu eieuVarH22 = eiiy.h("FuzzyMatchingSpamEnforcement#maxSimilarity");
                try {
                    it = list2.iterator();
                    if (it.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    String str3 = (String) it.next();
                    str3.getClass();
                    float fMax = csfd.a(str3, str22).a;
                    while (it.hasNext()) {
                        String str4 = (String) it.next();
                        str4.getClass();
                        fMax = Math.max(fMax, csfd.a(str4, str22).a);
                    }
                    fczl.a(eieuVarH22, null);
                    eoff eoffVar = fMax > ((Number) csfa.c.e()).floatValue() ? eoff.SPAM : eoff.NO_VERDICT;
                    csdo csdoVar = new csdo(fMax);
                    int iIntValue = num3 != null ? num3.intValue() + 1 : 0;
                    if (eoffVar != eoff.SPAM) {
                        cczv cczvVar = csfa.g;
                        if (iIntValue < ((ewtm) cczvVar.e()).b.size()) {
                            numValueOf = Integer.valueOf(((ewtm) cczvVar.e()).b.d(iIntValue));
                        }
                    }
                    return new csdd(eoffVar, csdoVar, null, numValueOf, null, 20);
                } finally {
                }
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
        String str5 = cschVar2.l;
        if (str5 == null || fdgn.H(str5)) {
            ekrw ekrwVarE3 = a.e();
            ekrwVarE3.X(eksq.a, "BugleSpam");
            ((ekrd) ekrwVarE3.h("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/FuzzyMatchingSpamEnforcement", "classifyCore", 70, "FuzzyMatchingSpamEnforcement.kt")).q("empty text message, skipping FuzzyMatching");
            return csdc.a();
        }
        csfbVar.a = num4;
        csfbVar.b = str5;
        csfbVar.e = 2;
        int i3 = cschVar2.m;
        if (i3 == 0 || i3 == 1) {
            objE = ((csgc) this.b.b()).e(csfbVar);
            if (objE != fcylVar) {
                objE = (List) objE;
            }
        } else if (i3 != 3) {
            objE = fcvo.a;
        } else {
            objE = ((csgc) this.b.b()).b(csfbVar);
            if (objE != fcylVar) {
                objE = (List) objE;
            }
        }
        if (objE != fcylVar) {
            num2 = num4;
            str = str5;
            list = (List) objE;
            if (!list.isEmpty()) {
            }
        }
        return fcylVar;
    }
}
