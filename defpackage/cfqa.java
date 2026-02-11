package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfqa implements cfps {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/net/handler/reflectedmessage/ReflectedReactionCpimHeadersDelegate");
    private final fcsu b;
    private final fcsu c;
    private final fcsu d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfqa(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void d(String str, int i) {
        ((cfra) this.d.b()).p(str, emfy.REACTION, emfv.UNKNOWN_CONTENT_TYPE, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:54:0x002a */
    /* JADX DEBUG: Multi-variable search result rejected for r0v18, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: cfpw */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0167, code lost:
    
        if (defpackage.fdxs.c(r0, r9) == r11) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r3v20, types: [cfpw] */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    @Override // defpackage.cfps
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(eyga eygaVar, cfpw cfpwVar, fcxy fcxyVar) throws Throwable {
        cfpz cfpzVar;
        eyga eygaVar2;
        aoer aoerVar;
        eyga eygaVar3;
        cfpw cfpwVar2;
        alza alzaVar;
        cfpw cfpwVar3 = cfpwVar;
        if (fcxyVar instanceof cfpz) {
            cfpzVar = (cfpz) fcxyVar;
            int i = cfpzVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfpzVar.f = i - Integer.MIN_VALUE;
            } else {
                cfpzVar = new cfpz(this, fcxyVar);
            }
        }
        cfpz cfpzVar2 = cfpzVar;
        Object objO = cfpzVar2.d;
        Object obj = fcyl.a;
        cfpw cfpwVar4 = cfpzVar2.f;
        try {
            if (cfpwVar4 == 0) {
                fctl.b(objO);
                if (!fdbq.f(ciuy.b(eygaVar).get(), "+Reaction") && !fdbq.f(ciuy.b(eygaVar).get(), "-Reaction")) {
                    d(cfpwVar3.a, 11);
                    Object obj2 = ciuy.b(eygaVar).get();
                    Objects.toString(obj2);
                    throw new cfpt("Invalid ReferenceType for reaction: referenceType: ".concat((String) obj2));
                }
                if (ciuy.a(eygaVar).isEmpty()) {
                    d(cfpwVar3.a, 12);
                    throw new cfpt("The referenceId cannot be empty.");
                }
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleDittoRcs");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/net/handler/reflectedmessage/ReflectedReactionCpimHeadersDelegate", "handleCustomCpimHeaders", 58, "ReflectedReactionCpimHeadersDelegate.kt")).D("Handling CPIM headers: referenceType: %s, referenceId= %s.", ciuy.b(eygaVar).get(), ciuy.a(eygaVar).get());
                cfra cfraVar = (cfra) this.d.b();
                String str = cfpwVar3.a;
                ezol ezolVar = cfpwVar3.b;
                emfy emfyVar = emfy.REACTION;
                eygaVar2 = eygaVar;
                cfpzVar2.a = eygaVar2;
                cfpzVar2.b = cfpwVar3;
                cfpzVar2.f = 1;
                objO = cfra.o(cfraVar, str, ezolVar, emfyVar, null, cfpzVar2, 8);
                if (objO != obj) {
                }
                return obj;
            }
            if (cfpwVar4 == 1) {
                cfpwVar3 = (cfpw) cfpzVar2.b;
                eygaVar2 = (eyga) cfpzVar2.a;
                fctl.b(objO);
            } else {
                if (cfpwVar4 == 2) {
                    Object obj3 = cfpzVar2.c;
                    cfpw cfpwVar5 = (cfpw) cfpzVar2.b;
                    eygaVar3 = (eyga) cfpzVar2.a;
                    fctl.b(objO);
                    aoerVar = obj3;
                    cfpwVar3 = cfpwVar5;
                    alza alzaVar2 = (alza) objO;
                    String strE = cfpwVar3.e.E();
                    cfpzVar2.a = cfpwVar3;
                    cfpzVar2.b = alzaVar2;
                    cfpzVar2.c = null;
                    cfpzVar2.f = 3;
                    objO = c(eygaVar3, strE, alzaVar2, aoerVar, cfpwVar3.a, cfpzVar2);
                    if (objO != obj) {
                        cfpwVar2 = cfpwVar3;
                        alzaVar = alzaVar2;
                        eiju eijuVarX = alzaVar.X((ckwl) objO);
                        cfpzVar2.a = cfpwVar2;
                        cfpzVar2.b = null;
                        cfpzVar2.f = 4;
                        cfpwVar4 = cfpwVar2;
                    }
                    return obj;
                }
                if (cfpwVar4 != 3) {
                    if (cfpwVar4 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cfpw cfpwVar6 = (cfpw) cfpzVar2.a;
                    fctl.b(objO);
                    cfpwVar4 = cfpwVar6;
                    ((cfra) this.d.b()).k(cfpwVar4.a, emfy.REACTION, emfv.UNKNOWN_CONTENT_TYPE);
                    return new cfpm((byte[]) null);
                }
                alzaVar = (alza) cfpzVar2.b;
                cfpw cfpwVar7 = (cfpw) cfpzVar2.a;
                fctl.b(objO);
                cfpwVar2 = cfpwVar7;
                eiju eijuVarX2 = alzaVar.X((ckwl) objO);
                cfpzVar2.a = cfpwVar2;
                cfpzVar2.b = null;
                cfpzVar2.f = 4;
                cfpwVar4 = cfpwVar2;
            }
            aoer aoerVar2 = (aoer) objO;
            cfra cfraVar2 = (cfra) this.d.b();
            emfy emfyVar2 = emfy.REACTION;
            cfpzVar2.a = eygaVar2;
            cfpzVar2.b = cfpwVar3;
            cfpzVar2.c = aoerVar2;
            cfpzVar2.f = 2;
            Object objM = cfra.m(cfraVar2, cfpwVar3.c, cfpwVar3.a, emfyVar2, null, cfpzVar2, 8);
            if (objM != obj) {
                aoerVar = aoerVar2;
                objO = objM;
                eygaVar3 = eygaVar2;
                alza alzaVar22 = (alza) objO;
                String strE2 = cfpwVar3.e.E();
                cfpzVar2.a = cfpwVar3;
                cfpzVar2.b = alzaVar22;
                cfpzVar2.c = null;
                cfpzVar2.f = 3;
                objO = c(eygaVar3, strE2, alzaVar22, aoerVar, cfpwVar3.a, cfpzVar2);
                if (objO != obj) {
                }
            }
            return obj;
        } catch (Exception e) {
            d(cfpwVar4.a, 8);
            throw new cfpt("ReflectedReactionCpimHeadersDelegate: Import Message Failed.", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfps
    public final boolean b() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(eyga eygaVar, String str, alza alzaVar, aoer aoerVar, String str2, fcxy fcxyVar) throws Throwable {
        cfpy cfpyVar;
        String str3;
        eiju eijuVarV;
        String str4;
        aoer aoerVar2;
        ConversationIdType conversationIdType;
        eyga eygaVar2;
        if (fcxyVar instanceof cfpy) {
            cfpyVar = (cfpy) fcxyVar;
            int i = cfpyVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfpyVar.d = i - Integer.MIN_VALUE;
            } else {
                cfpyVar = new cfpy(this, fcxyVar);
            }
        }
        Object obj = cfpyVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cfpyVar.d;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            conversationIdType = cfpyVar.h;
            String str5 = cfpyVar.g;
            Object obj2 = cfpyVar.a;
            str4 = cfpyVar.f;
            eygaVar2 = cfpyVar.e;
            try {
                fctl.b(obj);
                str3 = str5;
                aoerVar2 = obj2;
                MessageId messageId = (MessageId) obj;
                if (!((Boolean) cbpz.j.e()).booleanValue() && messageId == null) {
                    d(str3, 18);
                    throw new cfpt("ReflectedReactionCpimHeadersDelegate: Reacted message id is empty.");
                }
                if (((cqmb) this.b.b()).e(str4)) {
                    d(str3, 13);
                    throw new cfpt("ReflectedReactionCpimHeadersDelegate: The input text message is not an emoji.");
                }
                ckmb ckmbVarB = ((ckmg) this.c.b()).b(str4);
                ckmbVarB.getClass();
                ckmh ckmhVar = (ckmh) ckmi.a.createBuilder();
                ckmhVar.getClass();
                cklx cklxVar = (cklx) ckly.a.createBuilder();
                cklxVar.getClass();
                cklz.c(aoerVar2.h().b(), cklxVar);
                cklz.b(true, cklxVar);
                ckmj.b(cklz.a(cklxVar), ckmhVar);
                return ckwk.a(conversationIdType, bary.b(messageId != null ? messageId.a() : null), ckmbVarB, ckmj.a(ckmhVar), ckxi.a(eygaVar2), null);
            } catch (Exception e) {
                e = e;
                str3 = str5;
                d(str3, 18);
                throw new cfpt("ReflectedReactionCpimHeadersDelegate: Find Message with RcsMessageId failed.", e);
            }
        }
        fctl.b(obj);
        ConversationIdType conversationIdType2 = alzaVar.U().a;
        try {
            eijuVarV = alzaVar.V((String) ciuy.a(eygaVar).get());
            eijuVarV.getClass();
            cfpyVar.e = eygaVar;
            cfpyVar.f = str;
            cfpyVar.a = aoerVar;
            str3 = str2;
        } catch (Exception e2) {
            e = e2;
            str3 = str2;
            d(str3, 18);
            throw new cfpt("ReflectedReactionCpimHeadersDelegate: Find Message with RcsMessageId failed.", e);
        }
        try {
            cfpyVar.g = str3;
            cfpyVar.h = conversationIdType2;
            cfpyVar.d = 1;
            Object objC = fdxs.c(eijuVarV, cfpyVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            str4 = str;
            aoerVar2 = aoerVar;
            conversationIdType = conversationIdType2;
            obj = objC;
            eygaVar2 = eygaVar;
            MessageId messageId2 = (MessageId) obj;
            if (!((Boolean) cbpz.j.e()).booleanValue()) {
            }
            if (((cqmb) this.b.b()).e(str4)) {
            }
        } catch (Exception e3) {
            e = e3;
            d(str3, 18);
            throw new cfpt("ReflectedReactionCpimHeadersDelegate: Find Message with RcsMessageId failed.", e);
        }
    }
}
