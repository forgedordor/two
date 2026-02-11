package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csfg {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/TachyonTemplateFetcher");
    public final fcsu b;
    public final fdjx c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csfg(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fdjx fdjxVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fdjxVar.getClass();
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.f = fcsuVar3;
        this.b = fcsuVar4;
        this.c = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void b(HashMap map, String str, ezax ezaxVar) {
        ezax ezaxVar2;
        ezax ezaxVar3 = (ezax) map.get(str);
        if (ezaxVar3 == null) {
            map.put(str, ezaxVar);
            return;
        }
        ezax ezaxVar4 = ezax.RCS;
        if ((ezaxVar3 == ezaxVar4 && ezaxVar == ezax.XMS) || ((ezaxVar3 == ezax.XMS && ezaxVar == ezaxVar4) || ezaxVar3 == (ezaxVar2 = ezax.PROTOCOL_UNSPECIFIED) || ezaxVar == ezaxVar2)) {
            map.put(str, ezax.PROTOCOL_UNSPECIFIED);
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:181:0x0030 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:32:0x006c */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Type inference failed for r0v28. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r11v14. Raw type applied. Possible types: E */
    /* JADX DEBUG: Type inference failed for r11v9. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r12v3. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r12v7. Raw type applied. Possible types: E */
    /* JADX DEBUG: Type inference failed for r13v3. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r15v2. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r5v12. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r8v40. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r9v6. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014d A[Catch: all -> 0x006c, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x006c, blocks: (B:57:0x0147, B:60:0x014d, B:63:0x016c, B:68:0x018e, B:73:0x01a9, B:75:0x01b1, B:78:0x01d6, B:88:0x01ec, B:92:0x01f3, B:93:0x020d, B:95:0x024a, B:97:0x0251, B:96:0x024f, B:103:0x027d, B:105:0x0284, B:107:0x0291, B:110:0x02bc, B:153:0x03fa, B:164:0x044e, B:165:0x0451, B:104:0x0282, B:167:0x0454, B:72:0x01a6, B:172:0x0459, B:173:0x045c, B:30:0x0068, B:39:0x0095, B:41:0x009f, B:49:0x011f, B:51:0x0127, B:54:0x012e, B:42:0x00be, B:44:0x00cf, B:45:0x00ef, B:47:0x0100, B:48:0x0107, B:37:0x0083, B:64:0x0185, B:66:0x0188, B:70:0x0192, B:170:0x0457, B:111:0x02f0, B:112:0x02fe, B:114:0x0304, B:115:0x0313, B:116:0x031c, B:118:0x0322, B:119:0x0331, B:120:0x0335, B:122:0x033b, B:124:0x034e, B:125:0x0350, B:126:0x0357, B:127:0x035b, B:129:0x0361, B:131:0x0374, B:132:0x0376, B:134:0x0381, B:137:0x0386, B:141:0x0390, B:145:0x0399, B:146:0x039d, B:142:0x0393, B:147:0x03a1, B:148:0x03b2, B:150:0x03b8, B:151:0x03f5, B:162:0x044c), top: B:181:0x0030, inners: #2, #3, #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016c A[Catch: all -> 0x006c, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x006c, blocks: (B:57:0x0147, B:60:0x014d, B:63:0x016c, B:68:0x018e, B:73:0x01a9, B:75:0x01b1, B:78:0x01d6, B:88:0x01ec, B:92:0x01f3, B:93:0x020d, B:95:0x024a, B:97:0x0251, B:96:0x024f, B:103:0x027d, B:105:0x0284, B:107:0x0291, B:110:0x02bc, B:153:0x03fa, B:164:0x044e, B:165:0x0451, B:104:0x0282, B:167:0x0454, B:72:0x01a6, B:172:0x0459, B:173:0x045c, B:30:0x0068, B:39:0x0095, B:41:0x009f, B:49:0x011f, B:51:0x0127, B:54:0x012e, B:42:0x00be, B:44:0x00cf, B:45:0x00ef, B:47:0x0100, B:48:0x0107, B:37:0x0083, B:64:0x0185, B:66:0x0188, B:70:0x0192, B:170:0x0457, B:111:0x02f0, B:112:0x02fe, B:114:0x0304, B:115:0x0313, B:116:0x031c, B:118:0x0322, B:119:0x0331, B:120:0x0335, B:122:0x033b, B:124:0x034e, B:125:0x0350, B:126:0x0357, B:127:0x035b, B:129:0x0361, B:131:0x0374, B:132:0x0376, B:134:0x0381, B:137:0x0386, B:141:0x0390, B:145:0x0399, B:146:0x039d, B:142:0x0393, B:147:0x03a1, B:148:0x03b2, B:150:0x03b8, B:151:0x03f5, B:162:0x044c), top: B:181:0x0030, inners: #2, #3, #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v7, types: [eieu, java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        csfe csfeVar;
        Throwable th;
        eieu eieuVar;
        eieu eieuVar2;
        eztc eztcVar;
        csfn csfnVar;
        ezte ezteVar;
        ezts eztsVar;
        eieu eieuVar3;
        ezax ezaxVar;
        eieu eieuVar4;
        if (fcxyVar instanceof csfe) {
            csfeVar = (csfe) fcxyVar;
            int i = csfeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csfeVar.c = i - Integer.MIN_VALUE;
            } else {
                csfeVar = new csfe(this, fcxyVar);
            }
        }
        Object objA = csfeVar.a;
        fcyl fcylVar = fcyl.a;
        ?? r4 = csfeVar.c;
        try {
            try {
                if (r4 == 0) {
                    fctl.b(objA);
                    if (!eicg.b(csfeVar.u())) {
                        throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                    }
                    eieu eieuVarH = eiiy.h("TachyonTemplateFetcher#fetch");
                    csgc csgcVar = (csgc) this.d.b();
                    csfeVar.e = eieuVarH;
                    csfeVar.c = 1;
                    objA = csgcVar.a(csfeVar);
                    eieuVar2 = eieuVarH;
                    if (objA != fcylVar) {
                    }
                    return fcylVar;
                }
                if (r4 != 1) {
                    if (r4 != 2) {
                        if (r4 == 3) {
                            eieuVar3 = csfeVar.e;
                            fctl.b(objA);
                            ((ains) this.b.b()).e("Bugle.Spam.FM.TachyonFetch.Result.Type", 1);
                            eieuVar4 = eieuVar3;
                            fczl.a(eieuVar4, null);
                            return fctx.a;
                        }
                        if (r4 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        eieuVar3 = csfeVar.e;
                        fctl.b(objA);
                        ((ains) this.b.b()).e("Bugle.Spam.FM.TachyonFetch.Result.Type", 2);
                        eieuVar4 = eieuVar3;
                        fczl.a(eieuVar4, null);
                        return fctx.a;
                    }
                    csfn csfnVar2 = csfeVar.d;
                    eieu eieuVar5 = csfeVar.e;
                    try {
                        fctl.b(objA);
                        csfnVar = csfnVar2;
                        r4 = eieuVar5;
                        ezteVar = (ezte) objA;
                        if (ezteVar != null) {
                            ekrw ekrwVarJ = a.j();
                            ekrwVarJ.X(eksq.a, "BugleSpam");
                            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/TachyonTemplateFetcher", "fetch", 68, "TachyonTemplateFetcher.kt")).q("Fetching templates from tachyon failed, most likely due to null stub.");
                            fctx fctxVar = fctx.a;
                            fczl.a(r4, null);
                            return fctxVar;
                        }
                        csft csftVar = (csft) this.f.b();
                        byte[] bArrI = ezteVar.b.I();
                        bArrI.getClass();
                        eieu eieuVarH2 = eiiy.h("TemplatesProtoCipher#decryptResponse");
                        try {
                            if (bArrI.length == 0) {
                                eztsVar = ezts.a;
                                eztsVar.getClass();
                                fczl.a(eieuVarH2, null);
                            } else {
                                eztsVar = (ezts) evsn.parseFrom(ezts.a, csftVar.a(bArrI), evrr.a());
                                eztsVar.getClass();
                                fczl.a(eieuVarH2, null);
                            }
                            if (fdbq.f(eztsVar, ezts.a)) {
                                ekrw ekrwVarJ2 = a.j();
                                ekrwVarJ2.X(eksq.a, "BugleSpam");
                                ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/TachyonTemplateFetcher", "fetch", 75, "TachyonTemplateFetcher.kt")).r("empty response from the cypher, encrypted bytes %d.", ezteVar.b.d());
                                fctx fctxVar2 = fctx.a;
                                fczl.a(r4, null);
                                return fctxVar2;
                            }
                            int i2 = eztsVar.b;
                            int i3 = i2 != 0 ? i2 != 2 ? i2 != 3 ? 0 : 2 : 1 : 3;
                            if (i3 == 0) {
                                throw null;
                            }
                            int i4 = i3 - 1;
                            if (i4 == 0) {
                                ezta eztaVar = i2 == 2 ? (ezta) eztsVar.c : ezta.a;
                                eztaVar.getClass();
                                if (eztsVar.d.compareTo(csfnVar.a) <= 0) {
                                    ekrw ekrwVarE = a.e();
                                    ekrwVarE.X(eksq.a, "BugleSpam");
                                    ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/TachyonTemplateFetcher", "fetch", 87, "TachyonTemplateFetcher.kt")).u("skip diff due to version check. %d adds and %d deletions", eztaVar.b.size(), eztaVar.c.size());
                                    fctx fctxVar3 = fctx.a;
                                    fczl.a(r4, null);
                                    return fctxVar3;
                                }
                                ekrw ekrwVarE2 = a.e();
                                ekrwVarE2.X(eksq.a, "BugleSpam");
                                ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/TachyonTemplateFetcher", "fetch", 96, "TachyonTemplateFetcher.kt")).u("got a diff with %d adds and %d deletions", eztaVar.b.size(), eztaVar.c.size());
                                evtg<ezay> evtgVar = eztaVar.b;
                                evtgVar.getClass();
                                evtg<ezay> evtgVar2 = eztaVar.c;
                                evtgVar2.getClass();
                                eieu eieuVarH3 = eiiy.h("LoadedTemplates.applyDiff");
                                try {
                                    HashMap map = new HashMap();
                                    ekqh it = csfnVar.b.iterator();
                                    it.getClass();
                                    while (it.hasNext()) {
                                        String str = (String) it.next();
                                        str.getClass();
                                        b(map, str, ezax.RCS);
                                    }
                                    ekqh it2 = csfnVar.c.iterator();
                                    it2.getClass();
                                    while (it2.hasNext()) {
                                        String str2 = (String) it2.next();
                                        str2.getClass();
                                        b(map, str2, ezax.XMS);
                                    }
                                    for (ezay ezayVar : evtgVar) {
                                        String str3 = ezayVar.b;
                                        str3.getClass();
                                        ezax ezaxVarB = ezax.b(ezayVar.c);
                                        if (ezaxVarB == null) {
                                            ezaxVarB = ezax.UNRECOGNIZED;
                                        }
                                        ezaxVarB.getClass();
                                        b(map, str3, ezaxVarB);
                                    }
                                    for (ezay ezayVar2 : evtgVar2) {
                                        String str4 = ezayVar2.b;
                                        str4.getClass();
                                        ezax ezaxVarB2 = ezax.b(ezayVar2.c);
                                        if (ezaxVarB2 == null) {
                                            ezaxVarB2 = ezax.UNRECOGNIZED;
                                        }
                                        ezaxVarB2.getClass();
                                        ezax ezaxVar2 = (ezax) map.get(str4);
                                        if (ezaxVar2 != null && ezaxVar2 == ezax.PROTOCOL_UNSPECIFIED) {
                                            int iOrdinal = ezaxVarB2.ordinal();
                                            ezaxVar = iOrdinal != 1 ? iOrdinal != 2 ? null : ezax.RCS : ezax.XMS;
                                        }
                                        if (ezaxVar != null) {
                                            map.put(str4, ezaxVar);
                                        } else {
                                            map.remove(str4);
                                        }
                                    }
                                    ArrayList arrayList = new ArrayList(map.size());
                                    for (Map.Entry entry : map.entrySet()) {
                                        ezaw ezawVar = (ezaw) ezay.a.createBuilder();
                                        ezax ezaxVar3 = (ezax) entry.getValue();
                                        ezawVar.copyOnWrite();
                                        ((ezay) ezawVar.instance).c = ezaxVar3.a();
                                        String str5 = (String) entry.getKey();
                                        ezawVar.copyOnWrite();
                                        ezay ezayVar3 = (ezay) ezawVar.instance;
                                        str5.getClass();
                                        ezayVar3.b = str5;
                                        arrayList.add((ezay) ezawVar.build());
                                    }
                                    ekgb ekgbVarA = ekfv.a(arrayList);
                                    fczl.a(eieuVarH3, null);
                                    csgc csgcVar2 = (csgc) this.d.b();
                                    ezaz ezazVar = (ezaz) ezba.a.createBuilder();
                                    String str6 = eztsVar.d;
                                    ezazVar.copyOnWrite();
                                    ezba ezbaVar = (ezba) ezazVar.instance;
                                    str6.getClass();
                                    ezbaVar.b = str6;
                                    ezazVar.a(ekgbVarA);
                                    evsn evsnVarBuild = ezazVar.build();
                                    evsnVarBuild.getClass();
                                    csfeVar.e = r4;
                                    csfeVar.d = null;
                                    csfeVar.c = 3;
                                    if (csgcVar2.c((ezba) evsnVarBuild, csfeVar) != fcylVar) {
                                        eieuVar3 = r4;
                                        ((ains) this.b.b()).e("Bugle.Spam.FM.TachyonFetch.Result.Type", 1);
                                        eieuVar4 = eieuVar3;
                                        fczl.a(eieuVar4, null);
                                        return fctx.a;
                                    }
                                } finally {
                                }
                            } else {
                                if (i4 != 1) {
                                    ekrw ekrwVarE3 = a.e();
                                    ekrwVarE3.X(eksq.a, "BugleSpam");
                                    ((ekrd) ekrwVarE3.h("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/TachyonTemplateFetcher", "fetch", 121, "TachyonTemplateFetcher.kt")).q("no results, skip");
                                    eieuVar4 = r4;
                                    fczl.a(eieuVar4, null);
                                    return fctx.a;
                                }
                                ekrw ekrwVarE4 = a.e();
                                ekrwVarE4.X(eksq.a, "BugleSpam");
                                ((ekrd) ekrwVarE4.h("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/TachyonTemplateFetcher", "fetch", 109, "TachyonTemplateFetcher.kt")).t("got an override to version %s", eztsVar.d);
                                csgc csgcVar3 = (csgc) this.d.b();
                                ezaz ezazVar2 = (ezaz) ezba.a.createBuilder();
                                String str7 = eztsVar.d;
                                ezazVar2.copyOnWrite();
                                ezba ezbaVar2 = (ezba) ezazVar2.instance;
                                str7.getClass();
                                ezbaVar2.b = str7;
                                ezazVar2.a((eztsVar.b == 3 ? (eztr) eztsVar.c : eztr.a).b);
                                evsn evsnVarBuild2 = ezazVar2.build();
                                evsnVarBuild2.getClass();
                                csfeVar.e = r4;
                                csfeVar.d = null;
                                csfeVar.c = 4;
                                if (csgcVar3.c((ezba) evsnVarBuild2, csfeVar) != fcylVar) {
                                    eieuVar3 = r4;
                                    ((ains) this.b.b()).e("Bugle.Spam.FM.TachyonFetch.Result.Type", 2);
                                    eieuVar4 = eieuVar3;
                                    fczl.a(eieuVar4, null);
                                    return fctx.a;
                                }
                            }
                            return fcylVar;
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        eieuVar = eieuVar5;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            fczl.a(eieuVar, th);
                            throw th3;
                        }
                    }
                }
                eieu eieuVar6 = csfeVar.e;
                fctl.b(objA);
                eieuVar2 = eieuVar6;
                csfn csfnVar3 = (csfn) objA;
                String str8 = csfnVar3.a;
                if (str8.length() > 0) {
                    eztb eztbVar = (eztb) eztc.a.createBuilder();
                    eztbVar.copyOnWrite();
                    eztc eztcVar2 = (eztc) eztbVar.instance;
                    eztcVar2.c = 1;
                    eztcVar2.d = str8;
                    evsn evsnVarBuild3 = eztbVar.build();
                    evsnVarBuild3.getClass();
                    eztcVar = (eztc) evsnVarBuild3;
                } else {
                    String strSubstring = (String) csfa.d.e();
                    strSubstring.getClass();
                    if (strSubstring.length() == 0) {
                        ekrw ekrwVarE5 = a.e();
                        ekrwVarE5.X(eksq.a, "BugleSpam");
                        ((ekrd) ekrwVarE5.h("com/google/android/apps/messaging/shared/util/spam/fuzzymatching/TachyonTemplateFetcher", "getRequest", 133, "TachyonTemplateFetcher.kt")).q("no file id target, skipping call");
                        eztcVar = eztc.a;
                        eztcVar.getClass();
                    } else {
                        eztb eztbVar2 = (eztb) eztc.a.createBuilder();
                        int iO = fdgn.O(strSubstring, ".", 0, false, 6);
                        if (iO != -1) {
                            strSubstring = strSubstring.substring(0, iO);
                            strSubstring.getClass();
                        }
                        String strAa = fdgn.aa(strSubstring, 2);
                        eztbVar2.copyOnWrite();
                        eztc eztcVar3 = (eztc) eztbVar2.instance;
                        eztcVar3.c = 2;
                        eztcVar3.d = strAa;
                        evsn evsnVarBuild4 = eztbVar2.build();
                        evsnVarBuild4.getClass();
                        eztcVar = (eztc) evsnVarBuild4;
                    }
                }
                if (fdbq.f(eztcVar, eztc.a)) {
                    fctx fctxVar4 = fctx.a;
                    fczl.a(eieuVar2, null);
                    return fctxVar4;
                }
                csrb csrbVar = (csrb) this.e.b();
                csfeVar.e = eieuVar2;
                csfeVar.d = csfnVar3;
                csfeVar.c = 2;
                Object objF = csrbVar.f(eztcVar, csfeVar);
                if (objF != fcylVar) {
                    csfnVar = csfnVar3;
                    objA = objF;
                    r4 = eieuVar2;
                    ezteVar = (ezte) objA;
                    if (ezteVar != null) {
                    }
                }
                return fcylVar;
            } catch (Throwable th4) {
                th = th4;
                r4 = csfeVar;
                th = th;
                eieuVar = r4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            th = th;
            eieuVar = r4;
            throw th;
        }
    }
}
