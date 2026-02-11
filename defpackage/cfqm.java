package defpackage;

import j$.time.Instant;
import j$.util.DesugarCollections;
import j$.util.Optional;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfqm {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/net/handler/reflectedmessage/ReflectedTachygramMessageHandler");
    public final fdjx b;
    public final fcsu c;
    private final fcsu d;
    private final fcsu e;
    private final Map f;
    private final Map g;
    private final Map h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfqm(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, Map map, Map map2, Map map3, fcsu fcsuVar3) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.b = fdjxVar;
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.f = map;
        this.g = map2;
        this.h = map3;
        this.c = fcsuVar3;
        Iterator<E> it = ((ekgp) map).keySet().iterator();
        while (it.hasNext()) {
            ((ekrd) a.h().h("com/google/android/apps/messaging/shared/net/handler/reflectedmessage/ReflectedTachygramMessageHandler", "<init>", 52, "ReflectedTachygramMessageHandler.kt")).t("Registered ReflectedBugleMessageContentHandler for %s ", ((elhc) it.next()).name());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final String d(ezjj ezjjVar) {
        ezji ezjiVarB = ezji.b(ezjjVar.d);
        if (ezjiVarB == null) {
            ezjiVarB = ezji.UNRECOGNIZED;
        }
        String str = String.format("messageType: %s, messageId: %s", Arrays.copyOf(new Object[]{ezjiVarB.name(), ezjjVar.c}, 2));
        str.getClass();
        return str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e(String str, int i) {
        ((cfra) this.c.b()).p(str, emfy.BASIC_MESSAGE, emfv.UNKNOWN_CONTENT_TYPE, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v22, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ezui ezuiVar, cfpw cfpwVar, fcxy fcxyVar) throws Throwable {
        cfqi cfqiVar;
        cfps cfpsVar;
        if (fcxyVar instanceof cfqi) {
            cfqiVar = (cfqi) fcxyVar;
            int i = cfqiVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfqiVar.d = i - Integer.MIN_VALUE;
            } else {
                cfqiVar = new cfqi(this, fcxyVar);
            }
        }
        Object objA = cfqiVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cfqiVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            evtg evtgVar = ezuiVar.c;
            evtgVar.getClass();
            if (!evtgVar.isEmpty()) {
                evtg<ezuf> evtgVar2 = ezuiVar.c;
                evtgVar2.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (ezuf ezufVar : evtgVar2) {
                    String str = ezufVar.b;
                    Object linkedHashMap2 = linkedHashMap.get(str);
                    if (linkedHashMap2 == null) {
                        linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap.put(str, linkedHashMap2);
                    }
                    ((Map) linkedHashMap2).put(ezufVar.c, ezufVar.d);
                }
                eyfy eyfyVar = (eyfy) eyga.a.createBuilder();
                eyfyVar.getClass();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str2 = (String) entry.getKey();
                    Map map = (Map) entry.getValue();
                    eygb.a(eyfyVar);
                    eygc eygcVar = (eygc) eyge.a.createBuilder();
                    eygcVar.getClass();
                    DesugarCollections.unmodifiableMap(DesugarCollections.unmodifiableMap(((eyge) eygcVar.instance).b)).getClass();
                    eygf.b(map, eygcVar);
                    eygb.c(str2, eygf.a(eygcVar), eyfyVar);
                }
                eyga eygaVarB = eygb.b(eyfyVar);
                Optional optionalB = ciuy.b(eygaVarB);
                if (optionalB.isPresent()) {
                    cfps cfpsVar2 = (cfps) this.h.get(optionalB.get());
                    if (cfpsVar2 == null) {
                        ekrw ekrwVarJ = a.j();
                        ekrwVarJ.X(eksq.a, "BugleDittoRcs");
                        ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/net/handler/reflectedmessage/ReflectedTachygramMessageHandler", "getHeaderInfo", 162, "ReflectedTachygramMessageHandler.kt")).t("No ReflectedCpimHeadersHandler registered, referenceType: %s", optionalB.get());
                        return new fcti(true, null);
                    }
                    cfqiVar.a = cfpsVar2;
                    cfqiVar.d = 1;
                    objA = cfpsVar2.a(eygaVarB, cfpwVar, cfqiVar);
                    if (objA == fcylVar) {
                        return fcylVar;
                    }
                    cfpsVar = cfpsVar2;
                } else {
                    ekrw ekrwVarJ2 = a.j();
                    ekrwVarJ2.X(eksq.a, "BugleDittoRcs");
                    ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/net/handler/reflectedmessage/ReflectedTachygramMessageHandler", "getHeaderInfo", 172, "ReflectedTachygramMessageHandler.kt")).q("referenceType of the GSMA CPIM headers is empty");
                }
            }
            return new fcti(true, null);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj = cfqiVar.a;
        fctl.b(objA);
        cfpsVar = obj;
        return new fcti(Boolean.valueOf(cfpsVar.b()), (cfpm) objA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:97:0x02af) to fix multi-entry loop: BACK_EDGE: B:97:0x02af -> B:61:0x0170 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:109:0x0170 */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0170, code lost:
    
        r5 = r7;
        r0 = r14;
        r14 = r15;
        r9 = r17;
        r8 = 2;
        r15 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0149, code lost:
    
        if (r0 == r4) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x020b, code lost:
    
        if (r5.a(r11, r0, r3) != r4) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0250, code lost:
    
        if (r5.a(r11, r0, r3) == r4) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x028e, code lost:
    
        if (r6.b(r11, r0, r3) == r4) goto L98;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:71:0x01d8, B:96:0x02ae], limit reached: 105 */
    /* JADX WARN: Path cross not found for [B:96:0x02ae, B:71:0x01d8], limit reached: 105 */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02ba  */
    /* JADX WARN: Type inference failed for: r18v0, types: [cfqm] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v25, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v31, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v35 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ezjj ezjjVar, fcxy fcxyVar) throws Throwable {
        cfqk cfqkVar;
        Instant instantOfEpochMilli;
        ezol ezolVar;
        ezjj ezjjVar2;
        ?? it;
        ezui ezuiVar;
        boolean z;
        ezol ezolVar2;
        ezui ezuiVar2;
        Instant instant;
        cfpw cfpwVar;
        ezjj ezjjVar3;
        ezuh ezuhVar;
        elhc elhcVar;
        boolean zBooleanValue;
        ezjj ezjjVar4 = ezjjVar;
        if (fcxyVar instanceof cfqk) {
            cfqkVar = (cfqk) fcxyVar;
            int i = cfqkVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfqkVar.e = i - Integer.MIN_VALUE;
            } else {
                cfqkVar = new cfqk(this, fcxyVar);
            }
        }
        Object fctiVar = cfqkVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = cfqkVar.e;
        int i3 = 2;
        boolean z2 = true;
        if (i2 == 0) {
            fctl.b(fctiVar);
            if (!((Boolean) cbpz.c.e()).booleanValue()) {
                String str = ezjjVar4.c;
                str.getClass();
                e(str, 2);
                throw new cfpt("Ditto Rcs feature is not enabled.".concat(d(ezjjVar4)));
            }
            cczi ccziVar = cbpz.l;
            if (((Boolean) ccziVar.e()).booleanValue()) {
                ezji ezjiVarB = ezji.b(ezjjVar4.d);
                if (ezjiVarB == null) {
                    ezjiVarB = ezji.UNRECOGNIZED;
                }
                if (ezjiVarB != ezji.TACHYGRAM_MESSAGE) {
                    String str2 = ezjjVar4.c;
                    str2.getClass();
                    e(str2, 3);
                    throw new cfpt("Incorrect message type forwarded to handler. Expected TACHYGRAM_MESSAGE. ".concat(d(ezjjVar4)));
                }
            } else {
                ezji ezjiVarB2 = ezji.b(ezjjVar4.d);
                if (ezjiVarB2 == null) {
                    ezjiVarB2 = ezji.UNRECOGNIZED;
                }
                if (ezjiVarB2 != ezji.REFLECTED_TACHYGRAM_MESSAGE) {
                    String str3 = ezjjVar4.c;
                    str3.getClass();
                    e(str3, 3);
                    throw new cfpt("Incorrect message type forwarded to handler. Expected REFLECTED_TACHYGRAM_MESSAGE. ".concat(d(ezjjVar4)));
                }
                ezol ezolVar3 = ezjjVar4.g;
                if (ezolVar3 == null) {
                    ezolVar3 = ezol.a;
                }
                String str4 = ezolVar3.c;
                ezol ezolVar4 = ezjjVar4.i;
                if (ezolVar4 == null) {
                    ezolVar4 = ezol.a;
                }
                if (!fdbq.f(str4, ezolVar4.c)) {
                    String str5 = ezjjVar4.c;
                    str5.getClass();
                    e(str5, 4);
                    throw new cfpt("SenderId and receiverId does not match. ".concat(d(ezjjVar4)));
                }
            }
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleDittoRcs");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/net/handler/reflectedmessage/ReflectedTachygramMessageHandler", "handleMessageInternal", 82, "ReflectedTachygramMessageHandler.kt")).q("Received a reflection message.");
            cfqkVar.f = ezjjVar4;
            cfqkVar.e = 1;
            if (((Boolean) ccziVar.e()).booleanValue()) {
                try {
                    ezui ezuiVar3 = (ezui) evsn.parseFrom(ezui.a, ezjjVar4.e, evrr.a());
                    ezuiVar3.getClass();
                    ezol ezolVar5 = ezjjVar4.i;
                    if (ezolVar5 == null) {
                        ezolVar5 = ezol.a;
                    }
                    fctiVar = new fcti(ezolVar5, ezuiVar3);
                } catch (evtj e) {
                    String str6 = ezjjVar4.c;
                    str6.getClass();
                    e(str6, 5);
                    throw new cfpt("Error parsing TachygramMessage proto from InboxMessage's message field.", e);
                }
            } else {
                fctiVar = c(ezjjVar4, cfqkVar);
            }
        } else if (i2 == 1) {
            ezjjVar4 = cfqkVar.f;
            fctl.b(fctiVar);
        } else if (i2 != 2) {
            if (i2 == 3 || i2 == 4) {
            } else {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            it = cfqkVar.a;
            Instant instant2 = cfqkVar.i;
            ezui ezuiVar4 = cfqkVar.h;
            ezol ezolVar6 = cfqkVar.g;
            ezjj ezjjVar5 = cfqkVar.f;
            fctl.b(fctiVar);
            instantOfEpochMilli = instant2;
            ezuiVar = ezuiVar4;
            ezolVar = ezolVar6;
            ezjjVar2 = ezjjVar5;
            if (it.hasNext()) {
                ezuh ezuhVar2 = (ezuh) it.next();
                String str7 = ezuhVar2.b;
                str7.getClass();
                elhc elhcVarA = cqmg.a(str7);
                String str8 = ezjjVar2.c;
                str8.getClass();
                z = z2;
                ezol ezolVar7 = ezjjVar2.g;
                if (ezolVar7 == null) {
                    ezolVar7 = ezol.a;
                }
                ezolVar7.getClass();
                instantOfEpochMilli.getClass();
                evqs evqsVar = ezuhVar2.c;
                evqsVar.getClass();
                cfpwVar = new cfpw(str8, ezolVar7, ezolVar, instantOfEpochMilli, evqsVar);
                cfqkVar.f = ezjjVar2;
                cfqkVar.g = ezolVar;
                cfqkVar.h = ezuiVar;
                cfqkVar.i = instantOfEpochMilli;
                cfqkVar.a = it;
                cfqkVar.b = ezuhVar2;
                cfqkVar.j = elhcVarA;
                cfqkVar.k = cfpwVar;
                cfqkVar.e = i3;
                Object objA = a(ezuiVar, cfpwVar, cfqkVar);
                if (objA != fcylVar) {
                    ezjjVar3 = ezjjVar2;
                    elhcVar = elhcVarA;
                    ezuhVar = ezuhVar2;
                    instant = instantOfEpochMilli;
                    ezolVar2 = ezolVar;
                    ezuiVar2 = ezuiVar;
                    fctiVar = objA;
                    it = it;
                    fcti fctiVar2 = (fcti) fctiVar;
                    zBooleanValue = ((Boolean) fctiVar2.a).booleanValue();
                    cfpm cfpmVar = (cfpm) fctiVar2.b;
                    if (zBooleanValue) {
                        if (((Boolean) cbpz.k.e()).booleanValue()) {
                            cfpx cfpxVar = (cfpx) this.g.get(ezuhVar.b);
                            if (cfpxVar == null) {
                                String str9 = ezjjVar3.c;
                                str9.getClass();
                                e(str9, 9);
                                throw new cfpt("No OtherMessageContentHandler registered, messageContentType: ".concat(String.valueOf(ezuhVar.b)));
                            }
                            cfqkVar.f = ezjjVar3;
                            cfqkVar.g = ezolVar2;
                            cfqkVar.h = ezuiVar2;
                            cfqkVar.i = instant;
                            cfqkVar.a = it;
                            cfqkVar.b = ezuhVar;
                            cfqkVar.j = null;
                            cfqkVar.k = null;
                            cfqkVar.e = 3;
                        } else if (elhcVar != elhc.UNKNOWN_BUGLE_CONTENT_TYPE) {
                            cfpr cfprVar = (cfpr) this.f.get(elhcVar);
                            if (cfprVar == null) {
                                String str10 = ezjjVar3.c;
                                str10.getClass();
                                e(str10, 9);
                                Objects.toString(elhcVar);
                                throw new cfpt("No BugleMessageContentHandlers registered, contentType: ".concat(String.valueOf(elhcVar)));
                            }
                            cfqkVar.f = ezjjVar3;
                            cfqkVar.g = ezolVar2;
                            cfqkVar.h = ezuiVar2;
                            cfqkVar.i = instant;
                            cfqkVar.a = it;
                            cfqkVar.b = elhcVar;
                            cfqkVar.j = null;
                            cfqkVar.k = null;
                            cfqkVar.e = 5;
                        } else {
                            cfpx cfpxVar2 = (cfpx) this.g.get(ezuhVar.b);
                            if (cfpxVar2 == null) {
                                String str11 = ezjjVar3.c;
                                str11.getClass();
                                e(str11, 9);
                                throw new cfpt("No OtherMessageContentHandler registered, messageContentType: ".concat(String.valueOf(ezuhVar.b)));
                            }
                            cfqkVar.f = ezjjVar3;
                            cfqkVar.g = ezolVar2;
                            cfqkVar.h = ezuiVar2;
                            cfqkVar.i = instant;
                            cfqkVar.a = it;
                            cfqkVar.b = ezuhVar;
                            cfqkVar.j = null;
                            cfqkVar.k = null;
                            cfqkVar.e = 4;
                        }
                        if (it.hasNext()) {
                            return Boolean.valueOf(z2);
                        }
                    }
                    ezjjVar2 = ezjjVar3;
                    ezuiVar = ezuiVar2;
                    ezolVar = ezolVar2;
                    z2 = z;
                    i3 = 2;
                    instantOfEpochMilli = instant;
                    if (it.hasNext()) {
                    }
                }
                return fcylVar;
            }
        } else {
            cfpw cfpwVar2 = cfqkVar.k;
            elhcVar = cfqkVar.j;
            ezuh ezuhVar3 = (ezuh) cfqkVar.b;
            Object obj = cfqkVar.a;
            instant = cfqkVar.i;
            ezuiVar2 = cfqkVar.h;
            ezolVar2 = cfqkVar.g;
            ezjjVar3 = cfqkVar.f;
            fctl.b(fctiVar);
            z = true;
            ezuhVar = ezuhVar3;
            cfpwVar = cfpwVar2;
            it = obj;
            fcti fctiVar22 = (fcti) fctiVar;
            zBooleanValue = ((Boolean) fctiVar22.a).booleanValue();
            cfpm cfpmVar2 = (cfpm) fctiVar22.b;
            if (zBooleanValue) {
            }
            ezjjVar2 = ezjjVar3;
            ezuiVar = ezuiVar2;
            ezolVar = ezolVar2;
            z2 = z;
            i3 = 2;
            instantOfEpochMilli = instant;
            if (it.hasNext()) {
            }
        }
        fcti fctiVar3 = (fcti) fctiVar;
        ezol ezolVar8 = (ezol) fctiVar3.a;
        ezui ezuiVar5 = (ezui) fctiVar3.b;
        instantOfEpochMilli = Instant.ofEpochMilli(TimeUnit.MICROSECONDS.toMillis(ezjjVar4.f));
        ezolVar = ezolVar8;
        ezjjVar2 = ezjjVar4;
        it = ezuiVar5.b.iterator();
        ezuiVar = ezuiVar5;
        if (it.hasNext()) {
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ezjj ezjjVar, fcxy fcxyVar) throws Throwable {
        cfql cfqlVar;
        ezol ezolVar;
        eztw eztwVar;
        if (fcxyVar instanceof cfql) {
            cfqlVar = (cfql) fcxyVar;
            int i = cfqlVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfqlVar.c = i - Integer.MIN_VALUE;
            } else {
                cfqlVar = new cfql(this, fcxyVar);
            }
        }
        Object obj = cfqlVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cfqlVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            String str = ezjjVar.c;
            str.getClass();
            if (str.length() > 0) {
                ezol ezolVar2 = ezjjVar.g;
                if (ezolVar2 == null) {
                    ezolVar2 = ezol.a;
                }
                String str2 = ezolVar2.c;
                str2.getClass();
                if (str2.length() > 0) {
                    try {
                        eztw eztwVar2 = (eztw) evsn.parseFrom(eztw.a, ezjjVar.e, evrr.a());
                        eztwVar2.getClass();
                        ezolVar = eztwVar2.c;
                        if (ezolVar == null) {
                            ezolVar = ezol.a;
                        }
                        ezolVar.getClass();
                        eiju eijuVarB = ((bvkx) this.d.b()).b();
                        cfqlVar.d = ezjjVar;
                        cfqlVar.e = eztwVar2;
                        cfqlVar.f = ezolVar;
                        cfqlVar.c = 1;
                        Object objC = fdxs.c(eijuVarB, cfqlVar);
                        if (objC == fcylVar) {
                            return fcylVar;
                        }
                        eztwVar = eztwVar2;
                        obj = objC;
                    } catch (evtj e) {
                        String str3 = ezjjVar.c;
                        str3.getClass();
                        e(str3, 5);
                        throw new cfpt("Error parsing ReflectedTachygramMessageContainer proto.", e);
                    }
                }
            }
            String str4 = ezjjVar.c;
            str4.getClass();
            e(str4, 5);
            throw new cfpt("Received InboxMessage does not contain required information.");
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ezol ezolVar3 = cfqlVar.f;
        eztwVar = cfqlVar.e;
        ezjj ezjjVar2 = cfqlVar.d;
        fctl.b(obj);
        ezolVar = ezolVar3;
        ezjjVar = ezjjVar2;
        evqs evqsVar = (evqs) obj;
        try {
            byte[] bArrI = eztwVar.b.I();
            bArrI.getClass();
            byte[] bArrI2 = evqsVar.I();
            bArrI2.getClass();
            eieu eieuVarH = eiiy.h("DittoRcsCipher#decrypt");
            try {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrI);
                byteBufferWrap.getClass();
                byte[] bArr = new byte[12];
                byteBufferWrap.get(bArr);
                byte[] bArr2 = new byte[byteBufferWrap.remaining()];
                byteBufferWrap.get(bArr2);
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(2, new SecretKeySpec(bArrI2, "AES"), new GCMParameterSpec(128, bArr));
                byte[] bArrDoFinal = cipher.doFinal(bArr2);
                bArrDoFinal.getClass();
                fczl.a(eieuVarH, null);
                eztu eztuVar = (eztu) evsn.parseFrom(eztu.a, bArrDoFinal, evrr.a());
                eztuVar.getClass();
                ezui ezuiVar = eztuVar.b;
                if (ezuiVar == null) {
                    ezuiVar = ezui.a;
                }
                return new fcti(ezolVar, ezuiVar);
            } finally {
            }
        } catch (Exception e2) {
            String str5 = ezjjVar.c;
            str5.getClass();
            e(str5, 5);
            throw new cfpt("Error parsing reflectedTachygramMessage.", e2);
        }
    }
}
