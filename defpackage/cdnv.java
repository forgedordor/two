package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import j$.util.Map;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cdnv extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ cdoa d;
    final /* synthetic */ cdmq e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cdnv(cdoa cdoaVar, cdmq cdmqVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = cdoaVar;
        this.e = cdmqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cdnv) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:50:0x00e5 */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x03d0, code lost:
    
        if (r3 != r0) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c7, code lost:
    
        if (r12.o(r11, r22) != r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x019d, code lost:
    
        if (r3 == r0) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0245, code lost:
    
        if (r12.o(r11, r22) == r0) goto L124;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x00cb: MOVE (r2 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:204), block:B:40:0x00cb */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0336 A[Catch: Exception -> 0x03d3, TRY_LEAVE, TryCatch #2 {Exception -> 0x03d3, blocks: (B:104:0x0311, B:106:0x0336, B:76:0x0223, B:72:0x01eb, B:74:0x01f9, B:83:0x024b, B:84:0x0264, B:86:0x026a, B:88:0x0284, B:98:0x02bd, B:100:0x02f4, B:91:0x028f, B:92:0x0293, B:94:0x0299, B:102:0x0300, B:70:0x01cf, B:53:0x0112, B:55:0x011a, B:57:0x0151, B:68:0x01b0), top: B:134:0x0112 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x034f A[Catch: Exception -> 0x00e5, TRY_ENTER, TryCatch #1 {Exception -> 0x00e5, blocks: (B:127:0x03d6, B:128:0x03d9, B:10:0x002c, B:110:0x033d, B:113:0x034f, B:115:0x038a, B:117:0x038e, B:118:0x0391, B:120:0x03ca, B:122:0x03ce, B:7:0x0020, B:79:0x0237, B:16:0x0042, B:37:0x00ba, B:29:0x0072, B:42:0x00d0, B:45:0x00da, B:66:0x019f, B:48:0x00e1, B:60:0x0156, B:62:0x0197, B:64:0x019b), top: B:133:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0391 A[Catch: Exception -> 0x00e5, TryCatch #1 {Exception -> 0x00e5, blocks: (B:127:0x03d6, B:128:0x03d9, B:10:0x002c, B:110:0x033d, B:113:0x034f, B:115:0x038a, B:117:0x038e, B:118:0x0391, B:120:0x03ca, B:122:0x03ce, B:7:0x0020, B:79:0x0237, B:16:0x0042, B:37:0x00ba, B:29:0x0072, B:42:0x00d0, B:45:0x00da, B:66:0x019f, B:48:0x00e1, B:60:0x0156, B:62:0x0197, B:64:0x019b), top: B:133:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0068 A[PHI: r2 r11
      0x0068: PHI (r2v40 cdnl) = (r2v37 cdnl), (r2v43 cdnl) binds: [B:35:0x00b6, B:24:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x0068: PHI (r11v20 java.lang.Object) = (r11v18 java.lang.Object), (r11v23 java.lang.Object) binds: [B:35:0x00b6, B:24:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0197 A[Catch: Exception -> 0x00e5, TryCatch #1 {Exception -> 0x00e5, blocks: (B:127:0x03d6, B:128:0x03d9, B:10:0x002c, B:110:0x033d, B:113:0x034f, B:115:0x038a, B:117:0x038e, B:118:0x0391, B:120:0x03ca, B:122:0x03ce, B:7:0x0020, B:79:0x0237, B:16:0x0042, B:37:0x00ba, B:29:0x0072, B:42:0x00d0, B:45:0x00da, B:66:0x019f, B:48:0x00e1, B:60:0x0156, B:62:0x0197, B:64:0x019b), top: B:133:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x019b A[Catch: Exception -> 0x00e5, TryCatch #1 {Exception -> 0x00e5, blocks: (B:127:0x03d6, B:128:0x03d9, B:10:0x002c, B:110:0x033d, B:113:0x034f, B:115:0x038a, B:117:0x038e, B:118:0x0391, B:120:0x03ca, B:122:0x03ce, B:7:0x0020, B:79:0x0237, B:16:0x0042, B:37:0x00ba, B:29:0x0072, B:42:0x00d0, B:45:0x00da, B:66:0x019f, B:48:0x00e1, B:60:0x0156, B:62:0x0197, B:64:0x019b), top: B:133:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01eb A[Catch: Exception -> 0x03d3, PHI: r2 r11 r14
      0x01eb: PHI (r2v45 cdnj) = (r2v29 cdnj), (r2v68 cdnj) binds: [B:71:0x01e9, B:20:0x0053] A[DONT_GENERATE, DONT_INLINE]
      0x01eb: PHI (r11v24 java.lang.Object) = (r11v16 java.lang.Object), (r11v33 java.lang.Object) binds: [B:71:0x01e9, B:20:0x0053] A[DONT_GENERATE, DONT_INLINE]
      0x01eb: PHI (r14v8 dzub) = (r14v4 dzub), (r14v9 dzub) binds: [B:71:0x01e9, B:20:0x0053] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {Exception -> 0x03d3, blocks: (B:104:0x0311, B:106:0x0336, B:76:0x0223, B:72:0x01eb, B:74:0x01f9, B:83:0x024b, B:84:0x0264, B:86:0x026a, B:88:0x0284, B:98:0x02bd, B:100:0x02f4, B:91:0x028f, B:92:0x0293, B:94:0x0299, B:102:0x0300, B:70:0x01cf, B:53:0x0112, B:55:0x011a, B:57:0x0151, B:68:0x01b0), top: B:134:0x0112 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01f9 A[Catch: Exception -> 0x03d3, TryCatch #2 {Exception -> 0x03d3, blocks: (B:104:0x0311, B:106:0x0336, B:76:0x0223, B:72:0x01eb, B:74:0x01f9, B:83:0x024b, B:84:0x0264, B:86:0x026a, B:88:0x0284, B:98:0x02bd, B:100:0x02f4, B:91:0x028f, B:92:0x0293, B:94:0x0299, B:102:0x0300, B:70:0x01cf, B:53:0x0112, B:55:0x011a, B:57:0x0151, B:68:0x01b0), top: B:134:0x0112 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0249  */
    /* JADX WARN: Type inference failed for: r11v32, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v72, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v85, types: [java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        dzub dzubVarD;
        Object objA;
        Object obj3;
        Object objA2;
        cdnj cdnjVar;
        Object objC;
        Object obj4;
        Object objA3;
        cdnl cdnlVar;
        cdoa cdoaVar;
        Object obj5;
        cdoa cdoaVar2;
        Object cdnkVar;
        Iterator it;
        boolean z;
        Object objA4;
        cdnl cdnlVar2;
        cdoa cdoaVar3;
        cdnl cdnlVar3;
        Object objA5;
        cdmq cdmqVar;
        Object objA6;
        fcyl fcylVar = fcyl.a;
        ?? r2 = this.c;
        boolean z2 = true;
        try {
            try {
                switch (r2) {
                    case 0:
                        fctl.b(obj);
                        ekrg ekrgVar = cdoa.a;
                        ekrw ekrwVarH = ekrgVar.h();
                        ekrz ekrzVar = eksq.a;
                        ekrwVarH.X(ekrzVar, "BugleTrustedContacts");
                        ekrd ekrdVar = (ekrd) ekrwVarH;
                        ekrz ekrzVar2 = cqnc.S;
                        ekrdVar.X(ekrzVar2, "ParentAllowlistUpdateHandler");
                        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/kids/handler/ParentAllowlistUpdateHandler$processPendingWorkItemAsync$1", "invokeSuspend", 125, "ParentAllowlistUpdateHandler.kt")).q("Start processing parent allowlist update.");
                        cdoa cdoaVar4 = this.d;
                        dzubVarD = cdoaVar4.l.d();
                        try {
                            if (!cdoaVar4.f.d()) {
                                this.a = dzubVarD;
                                this.c = 3;
                                Object objB = cdoaVar4.c.b();
                                objB.getClass();
                                objA = fdin.a(eicg.a((fcyh) objB), new cdnp(null, cdoaVar4), this);
                                if (objA != fcylVar) {
                                    cdnjVar = (cdnj) objA;
                                    anvh anvhVar = (anvh) this.d.e.b();
                                    Set set = cdnjVar.c;
                                    this.a = dzubVarD;
                                    this.b = cdnjVar;
                                    this.c = 8;
                                    objC = anvhVar.c(set, this);
                                    if (objC != fcylVar) {
                                        Map map = (Map) objC;
                                        cdoaVar2 = this.d;
                                        if (!cdoaVar2.m.a()) {
                                            Map map2 = cdnjVar.d;
                                            Map map3 = cdnjVar.a;
                                            this.a = dzubVarD;
                                            this.b = null;
                                            this.c = 9;
                                            Object objB2 = cdoaVar2.b.b();
                                            objB2.getClass();
                                            objA4 = eicj.a((fcyh) objB2, new cdnn(map3, cdoaVar2, map, map2, null), this);
                                            if (objA4 != fcylVar) {
                                                cdnlVar2 = (cdnl) objA4;
                                                cdoaVar3 = this.d;
                                                this.a = dzubVarD;
                                                this.b = cdnlVar2;
                                                this.c = 10;
                                                if (cdoaVar3.p(cdnlVar2, this) != fcylVar) {
                                                    cdnlVar3 = cdnlVar2;
                                                    obj5 = dzubVarD;
                                                    cdoa cdoaVar5 = this.d;
                                                    this.a = obj5;
                                                    this.b = null;
                                                    this.c = 11;
                                                    break;
                                                }
                                            }
                                        } else {
                                            Map map4 = map;
                                            Set set2 = cdnjVar.b;
                                            Map map5 = cdnjVar.a;
                                            this.a = dzubVarD;
                                            this.b = null;
                                            this.c = 12;
                                            HashSet hashSet = new HashSet();
                                            Iterator it2 = map5.entrySet().iterator();
                                            while (it2.hasNext()) {
                                                Map.Entry entry = (Map.Entry) it2.next();
                                                boolean z3 = z2;
                                                ConversationIdType conversationIdType = (ConversationIdType) entry.getKey();
                                                Set set3 = (Set) entry.getValue();
                                                if ((set3 instanceof Collection) && set3.isEmpty()) {
                                                    it = it2;
                                                    z = z3;
                                                } else {
                                                    Iterator it3 = set3.iterator();
                                                    while (it3.hasNext()) {
                                                        it = it2;
                                                        z = false;
                                                        Iterator it4 = it3;
                                                        if (((Boolean) Map.EL.getOrDefault(map4, (alqm) it3.next(), false)).booleanValue()) {
                                                            it2 = it;
                                                            it3 = it4;
                                                        }
                                                    }
                                                    it = it2;
                                                    z = z3;
                                                }
                                                ekrw ekrwVarH2 = cdoa.a.h();
                                                ekrwVarH2.X(eksq.a, "BugleTrustedContacts");
                                                ekrd ekrdVar2 = (ekrd) ekrwVarH2;
                                                ekrdVar2.X(cqnc.S, "ParentAllowlistUpdateHandler");
                                                ekrdVar2.X(cqnc.s, conversationIdType);
                                                java.util.Map map6 = map4;
                                                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/kids/handler/ParentAllowlistUpdateHandler", "findConversationsNeedUpdate", 474, "ParentAllowlistUpdateHandler.kt")).I("ConversationId=%s with %s participants is approved by parent=%s", conversationIdType, new Integer(set3.size()), Boolean.valueOf(z));
                                                if (!z) {
                                                    hashSet.add(conversationIdType);
                                                }
                                                it2 = it;
                                                z2 = z3;
                                                map4 = map6;
                                            }
                                            cdnkVar = new cdnk(fcwm.e(hashSet, set2), fcwm.e(set2, hashSet));
                                            if (cdnkVar != fcylVar) {
                                                cdoa cdoaVar6 = this.d;
                                                this.a = dzubVarD;
                                                this.c = 13;
                                                Object objB3 = cdoaVar6.c.b();
                                                objB3.getClass();
                                                objA5 = fdin.a(eicg.a((fcyh) objB3), new cdnw(null, cdoaVar6, (cdnk) cdnkVar), this);
                                                if (objA5 != fcylVar) {
                                                    objA5 = fctx.a;
                                                }
                                                if (objA5 != fcylVar) {
                                                    obj5 = dzubVarD;
                                                    cdoa cdoaVar7 = this.d;
                                                    cdmqVar = this.e;
                                                    this.a = obj5;
                                                    this.c = 14;
                                                    if ((cdmqVar.b & 1) != 0) {
                                                        ekrw ekrwVarJ = cdoa.a.j();
                                                        ekrwVarJ.X(eksq.a, "BugleTrustedContacts");
                                                        ekrd ekrdVar3 = (ekrd) ekrwVarJ;
                                                        ekrdVar3.X(cqnc.S, "ParentAllowlistUpdateHandler");
                                                        ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/kids/handler/ParentAllowlistUpdateHandler", "updateAllowlistHash", 596, "ParentAllowlistUpdateHandler.kt")).q("Device is under supervision. No allowlist hash passed in.");
                                                        cdnb cdnbVar = (cdnb) cdoaVar7.j.b();
                                                        objA6 = fdin.a(eicg.a(cdnbVar.a), new cdmx(null, cdnbVar), this);
                                                        if (objA6 != fcylVar) {
                                                            objA6 = fctx.a;
                                                        }
                                                        if (objA6 != fcylVar) {
                                                            objA6 = fctx.a;
                                                            break;
                                                        }
                                                    } else {
                                                        ekrw ekrwVarH3 = cdoa.a.h();
                                                        ekrwVarH3.X(eksq.a, "BugleTrustedContacts");
                                                        ekrd ekrdVar4 = (ekrd) ekrwVarH3;
                                                        ekrdVar4.X(cqnc.S, "ParentAllowlistUpdateHandler");
                                                        ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/kids/handler/ParentAllowlistUpdateHandler", "updateAllowlistHash", 582, "ParentAllowlistUpdateHandler.kt")).q("Device is under supervision, updating allowlist hash.");
                                                        cdnb cdnbVar2 = (cdnb) cdoaVar7.j.b();
                                                        objA6 = fdin.a(eicg.a(cdnbVar2.a), new cdmz(null, cdnbVar2, cdmqVar.c), this);
                                                        if (objA6 != fcylVar) {
                                                            objA6 = fctx.a;
                                                        }
                                                        if (objA6 != fcylVar) {
                                                            objA6 = fctx.a;
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                ekrw ekrwVarH4 = ekrgVar.h();
                                ekrwVarH4.X(ekrzVar, "BugleTrustedContacts");
                                ekrd ekrdVar5 = (ekrd) ekrwVarH4;
                                ekrdVar5.X(ekrzVar2, "ParentAllowlistUpdateHandler");
                                ((ekrd) ekrdVar5.h("com/google/android/apps/messaging/shared/kids/handler/ParentAllowlistUpdateHandler$processPendingWorkItemAsync$1", "invokeSuspend", 132, "ParentAllowlistUpdateHandler.kt")).q("Exiting supervised mode, clearing ParentDisallowedTable");
                                this.a = dzubVarD;
                                this.c = 1;
                                Object objB4 = cdoaVar4.c.b();
                                objB4.getClass();
                                Object objA7 = fdin.a(eicg.a((fcyh) objB4), new cdnq(null, cdoaVar4), this);
                                if (objA7 != fcylVar) {
                                    objA7 = fctx.a;
                                }
                                if (objA7 != fcylVar) {
                                    obj3 = dzubVarD;
                                    cdoa cdoaVar8 = this.d;
                                    this.a = obj3;
                                    this.c = 2;
                                    ekrw ekrwVarH5 = cdoa.a.h();
                                    ekrwVarH5.X(eksq.a, "BugleTrustedContacts");
                                    ekrd ekrdVar6 = (ekrd) ekrwVarH5;
                                    ekrdVar6.X(cqnc.S, "ParentAllowlistUpdateHandler");
                                    ((ekrd) ekrdVar6.h("com/google/android/apps/messaging/shared/kids/handler/ParentAllowlistUpdateHandler", "clearAllowlistHash", 606, "ParentAllowlistUpdateHandler.kt")).q("Device no longer under supervision, clearing allowlist hash.");
                                    cdnb cdnbVar3 = (cdnb) cdoaVar8.j.b();
                                    objA2 = fdin.a(eicg.a(cdnbVar3.a), new cdmr(null, cdnbVar3), this);
                                    if (objA2 != fcylVar) {
                                        objA2 = fctx.a;
                                    }
                                    if (objA2 != fcylVar) {
                                        objA2 = fctx.a;
                                        break;
                                    }
                                }
                            }
                            return fcylVar;
                        } catch (Exception e) {
                            e = e;
                            r2 = dzubVarD;
                            ekrw ekrwVarJ2 = cdoa.a.j();
                            ekrwVarJ2.X(eksq.a, "BugleTrustedContacts");
                            ekrd ekrdVar7 = (ekrd) ((ekrd) ekrwVarJ2).g(e);
                            ekrdVar7.X(cqnc.S, "ParentAllowlistUpdateHandler");
                            ((ekrd) ekrdVar7.h("com/google/android/apps/messaging/shared/kids/handler/ParentAllowlistUpdateHandler$processPendingWorkItemAsync$1", "invokeSuspend", 192, "ParentAllowlistUpdateHandler.kt")).q("Failed to update conversations' allowlist status in BugleDB. Retrying.");
                            cdoa cdoaVar9 = this.d;
                            r2.getClass();
                            cdoaVar9.r((dzub) r2, cdmd.d, dzua.ERROR);
                            return cbcw.m();
                        }
                    case 1:
                        obj3 = this.a;
                        fctl.b(obj);
                        cdoa cdoaVar82 = this.d;
                        this.a = obj3;
                        this.c = 2;
                        ekrw ekrwVarH52 = cdoa.a.h();
                        ekrwVarH52.X(eksq.a, "BugleTrustedContacts");
                        ekrd ekrdVar62 = (ekrd) ekrwVarH52;
                        ekrdVar62.X(cqnc.S, "ParentAllowlistUpdateHandler");
                        ((ekrd) ekrdVar62.h("com/google/android/apps/messaging/shared/kids/handler/ParentAllowlistUpdateHandler", "clearAllowlistHash", 606, "ParentAllowlistUpdateHandler.kt")).q("Device no longer under supervision, clearing allowlist hash.");
                        cdnb cdnbVar32 = (cdnb) cdoaVar82.j.b();
                        objA2 = fdin.a(eicg.a(cdnbVar32.a), new cdmr(null, cdnbVar32), this);
                        if (objA2 != fcylVar) {
                        }
                        if (objA2 != fcylVar) {
                        }
                        break;
                    case 2:
                        obj3 = this.a;
                        fctl.b(obj);
                        cdoa cdoaVar10 = this.d;
                        obj3.getClass();
                        cdoaVar10.r((dzub) obj3, cdmd.c, dzua.SUCCESS);
                        ekrw ekrwVarH6 = cdoa.a.h();
                        ekrwVarH6.X(eksq.a, "BugleTrustedContacts");
                        ekrd ekrdVar8 = (ekrd) ekrwVarH6;
                        ekrdVar8.X(cqnc.S, "ParentAllowlistUpdateHandler");
                        ((ekrd) ekrdVar8.h("com/google/android/apps/messaging/shared/kids/handler/ParentAllowlistUpdateHandler$processPendingWorkItemAsync$1", "invokeSuspend", BasePaymentResult.ERROR_BOT_DOMAIN_NOT_WHITELISTED, "ParentAllowlistUpdateHandler.kt")).q("Finished processing parent allowlist update");
                        return cbcw.i();
                    case 3:
                        ?? r22 = this.a;
                        fctl.b(obj);
                        dzubVarD = r22;
                        objA = obj;
                        cdnjVar = (cdnj) objA;
                        anvh anvhVar2 = (anvh) this.d.e.b();
                        Set set4 = cdnjVar.c;
                        this.a = dzubVarD;
                        this.b = cdnjVar;
                        this.c = 8;
                        objC = anvhVar2.c(set4, this);
                        if (objC != fcylVar) {
                        }
                        return fcylVar;
                    case 4:
                        cdnj cdnjVar2 = (cdnj) this.b;
                        obj4 = this.a;
                        fctl.b(obj);
                        cdoa cdoaVar11 = this.d;
                        java.util.Map map7 = cdnjVar2.d;
                        this.a = obj4;
                        this.b = null;
                        this.c = 5;
                        Object objB5 = cdoaVar11.b.b();
                        objB5.getClass();
                        objA3 = eicj.a((fcyh) objB5, new cdno((java.util.Map) obj, map7, null), this);
                        if (objA3 != fcylVar) {
                            cdnlVar = (cdnl) objA3;
                            cdoaVar = this.d;
                            this.a = obj4;
                            this.b = cdnlVar;
                            this.c = 6;
                            if (cdoaVar.p(cdnlVar, this) != fcylVar) {
                                Object obj6 = obj4;
                                cdnl cdnlVar4 = cdnlVar;
                                obj5 = obj6;
                                cdoa cdoaVar12 = this.d;
                                this.a = obj5;
                                this.b = null;
                                this.c = 7;
                                break;
                            }
                        }
                        return fcylVar;
                    case 5:
                        Object obj7 = this.a;
                        fctl.b(obj);
                        obj4 = obj7;
                        objA3 = obj;
                        cdnlVar = (cdnl) objA3;
                        cdoaVar = this.d;
                        this.a = obj4;
                        this.b = cdnlVar;
                        this.c = 6;
                        if (cdoaVar.p(cdnlVar, this) != fcylVar) {
                        }
                        return fcylVar;
                    case 6:
                        cdnlVar = (cdnl) this.b;
                        obj4 = this.a;
                        fctl.b(obj);
                        Object obj62 = obj4;
                        cdnl cdnlVar42 = cdnlVar;
                        obj5 = obj62;
                        cdoa cdoaVar122 = this.d;
                        this.a = obj5;
                        this.b = null;
                        this.c = 7;
                        break;
                    case 7:
                        obj5 = this.a;
                        fctl.b(obj);
                        cdoa cdoaVar72 = this.d;
                        cdmqVar = this.e;
                        this.a = obj5;
                        this.c = 14;
                        if ((cdmqVar.b & 1) != 0) {
                        }
                        break;
                    case 8:
                        cdnjVar = (cdnj) this.b;
                        ?? r11 = this.a;
                        fctl.b(obj);
                        dzubVarD = r11;
                        objC = obj;
                        java.util.Map map8 = (java.util.Map) objC;
                        cdoaVar2 = this.d;
                        if (!cdoaVar2.m.a()) {
                        }
                        return fcylVar;
                    case 9:
                        ?? r23 = this.a;
                        fctl.b(obj);
                        dzubVarD = r23;
                        objA4 = obj;
                        cdnlVar2 = (cdnl) objA4;
                        cdoaVar3 = this.d;
                        this.a = dzubVarD;
                        this.b = cdnlVar2;
                        this.c = 10;
                        if (cdoaVar3.p(cdnlVar2, this) != fcylVar) {
                        }
                        return fcylVar;
                    case 10:
                        cdnl cdnlVar5 = (cdnl) this.b;
                        Object obj8 = this.a;
                        fctl.b(obj);
                        cdnlVar3 = cdnlVar5;
                        obj5 = obj8;
                        cdoa cdoaVar52 = this.d;
                        this.a = obj5;
                        this.b = null;
                        this.c = 11;
                        break;
                    case 11:
                        obj5 = this.a;
                        fctl.b(obj);
                        cdoa cdoaVar722 = this.d;
                        cdmqVar = this.e;
                        this.a = obj5;
                        this.c = 14;
                        if ((cdmqVar.b & 1) != 0) {
                        }
                        break;
                    case 12:
                        ?? r24 = this.a;
                        fctl.b(obj);
                        dzubVarD = r24;
                        cdnkVar = obj;
                        cdoa cdoaVar62 = this.d;
                        this.a = dzubVarD;
                        this.c = 13;
                        Object objB32 = cdoaVar62.c.b();
                        objB32.getClass();
                        objA5 = fdin.a(eicg.a((fcyh) objB32), new cdnw(null, cdoaVar62, (cdnk) cdnkVar), this);
                        if (objA5 != fcylVar) {
                        }
                        if (objA5 != fcylVar) {
                        }
                        return fcylVar;
                    case 13:
                        obj5 = this.a;
                        fctl.b(obj);
                        cdoa cdoaVar7222 = this.d;
                        cdmqVar = this.e;
                        this.a = obj5;
                        this.c = 14;
                        if ((cdmqVar.b & 1) != 0) {
                        }
                        break;
                    default:
                        obj5 = this.a;
                        fctl.b(obj);
                        cdoa cdoaVar13 = this.d;
                        obj5.getClass();
                        cdoaVar13.r((dzub) obj5, cdmd.d, dzua.SUCCESS);
                        ekrw ekrwVarH62 = cdoa.a.h();
                        ekrwVarH62.X(eksq.a, "BugleTrustedContacts");
                        ekrd ekrdVar82 = (ekrd) ekrwVarH62;
                        ekrdVar82.X(cqnc.S, "ParentAllowlistUpdateHandler");
                        ((ekrd) ekrdVar82.h("com/google/android/apps/messaging/shared/kids/handler/ParentAllowlistUpdateHandler$processPendingWorkItemAsync$1", "invokeSuspend", BasePaymentResult.ERROR_BOT_DOMAIN_NOT_WHITELISTED, "ParentAllowlistUpdateHandler.kt")).q("Finished processing parent allowlist update");
                        return cbcw.i();
                }
            } catch (Exception e2) {
                e = e2;
                r2 = obj2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cdnv(this.d, this.e, fcxyVar);
    }
}
