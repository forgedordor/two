package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akcv {
    private final fcsu a;
    private final fcsu b;
    private final ekrg c;
    private final ekrz d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public akcv(fcsu fcsuVar, fcsu fcsuVar2) {
        fcsuVar2.getClass();
        this.a = fcsuVar;
        this.b = fcsuVar2;
        this.c = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/conversation/common/RcsOnlySelfIdentitySelector");
        this.d = new ekrz("local_self_identities", String.class, false, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v16, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x018e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ekgb ekgbVar, ajlk ajlkVar, ajln ajlnVar, ConversationId conversationId, boolean z, fcxy fcxyVar) throws Throwable {
        akcr akcrVar;
        ajlk ajlkVar2;
        ConversationId conversationId2;
        ajln ajlnVar2;
        Object objC;
        if (fcxyVar instanceof akcr) {
            akcrVar = (akcr) fcxyVar;
            int i = akcrVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                akcrVar.f = i - Integer.MIN_VALUE;
            } else {
                akcrVar = new akcr(this, fcxyVar);
            }
        }
        Object objG = akcrVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = akcrVar.f;
        if (i2 == 0) {
            fctl.b(objG);
            ejag ejagVar = new ejag(new ejad(ejap.a(new fdpr(!z ? fcva.al(ekgbVar, new akct(new akcs())) : ekgbVar), new ejah(new akcu(null), null))));
            ajlkVar2 = ajlkVar;
            akcrVar.a = ajlkVar2;
            akcrVar.b = ajlnVar;
            conversationId2 = conversationId;
            akcrVar.c = conversationId2;
            akcrVar.f = 1;
            objG = ekfv.g(ejagVar, akcrVar);
            if (objG != fcylVar) {
                ajlnVar2 = ajlnVar;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ekgb ekgbVar2 = (ekgb) akcrVar.a;
            fctl.b(objG);
            return ekgbVar2;
        }
        Object obj = akcrVar.c;
        Object obj2 = akcrVar.b;
        ajlk ajlkVar3 = (ajlk) akcrVar.a;
        fctl.b(objG);
        conversationId2 = obj;
        ajlkVar2 = ajlkVar3;
        ajlnVar2 = obj2;
        ekrg ekrgVar = this.c;
        ekgb ekgbVar3 = (ekgb) objG;
        ekrw ekrwVarE = ekrgVar.e();
        ekrz ekrzVar = eksq.a;
        ekrwVarE.X(ekrzVar, "BugleGemini");
        ekrd ekrdVar = (ekrd) ekrwVarE;
        ekrdVar.X(this.d, fcva.aF(ekgbVar3, null, null, null, null, 63));
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/api/messaging/conversation/common/RcsOnlySelfIdentitySelector", "logFilteredSelfIdentities", 98, "RcsOnlySelfIdentitySelector.kt")).q("Filtered RCS only self identities for the conversation SIM picker");
        akcrVar.a = ekgbVar3;
        akcrVar.b = null;
        akcrVar.c = null;
        akcrVar.f = 2;
        if ((ekgbVar3 instanceof Collection) && ekgbVar3.isEmpty()) {
            if (ekgbVar3.isEmpty()) {
            }
            if (objC == fcylVar) {
            }
        } else {
            Iterator<E> it = ekgbVar3.iterator();
            while (it.hasNext()) {
                SelfIdentityId selfIdentityIdH = ((aoer) it.next()).h();
                aoer aoerVarH = ajlkVar2.h();
                if (fdbq.f(selfIdentityIdH, aoerVarH != null ? aoerVarH.h() : null)) {
                    objC = fctx.a;
                    break;
                }
            }
            if (ekgbVar3.isEmpty()) {
                aoer aoerVar = (aoer) fcva.N(ekgbVar3);
                ekrw ekrwVarE2 = ekrgVar.e();
                ekrwVarE2.X(ekrzVar, "BugleGemini");
                ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/api/messaging/conversation/common/RcsOnlySelfIdentitySelector", "ensureActiveSelfIdentityIsRcsCapable", 80, "RcsOnlySelfIdentitySelector.kt")).D("Setting new SelfIdentity %s for conversation %s", aoerVar.h(), conversationId2);
                if (ajlnVar2 == null || ((arqv) this.a.b()).a()) {
                    eiju eijuVarX = ((ajln) this.b.b()).x(conversationId2, aoerVar);
                    eijuVarX.getClass();
                    objC = fdxs.c(eijuVarX, akcrVar);
                    if (objC != fcylVar) {
                        objC = fctx.a;
                    }
                } else {
                    eiju eijuVarX2 = ajlnVar2.x(conversationId2, aoerVar);
                    eijuVarX2.getClass();
                    objC = fdxs.c(eijuVarX2, akcrVar);
                    if (objC != fcylVar) {
                        objC = fctx.a;
                    }
                }
            } else {
                ekrw ekrwVarE3 = ekrgVar.e();
                ekrwVarE3.X(ekrzVar, "BugleGemini");
                ((ekrd) ekrwVarE3.h("com/google/android/apps/messaging/shared/api/messaging/conversation/common/RcsOnlySelfIdentitySelector", "ensureActiveSelfIdentityIsRcsCapable", 74, "RcsOnlySelfIdentitySelector.kt")).q("No RCS capable SIM found for conversation %s, conversationId");
                objC = fctx.a;
            }
            if (objC == fcylVar) {
                return ekgbVar3;
            }
        }
        return fcylVar;
    }
}
