package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.emergency.EmergencyConversation;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akek extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ EmergencyConversation c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akek(EmergencyConversation emergencyConversation, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = emergencyConversation;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((akek) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00cf, code lost:
    
        if (defpackage.fdxs.c(r6, r5) == r0) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0095 A[PHI: r6
      0x0095: PHI (r6v26 java.lang.Object) = (r6v24 java.lang.Object), (r6v0 java.lang.Object) binds: [B:28:0x0093, B:7:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        alqm alqmVarG;
        Optional optionalE;
        aubq aubqVar;
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            eiju eijuVarB = this.c.i().b();
            eijuVarB.getClass();
            this.b = 1;
            obj = fdxs.c(eijuVarB, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                fctl.b(obj);
                if (i == 3) {
                    if (((amqj) obj) == null) {
                        ((ekrd) EmergencyConversation.a.h().h("com/google/android/apps/messaging/shared/api/messaging/conversation/emergency/EmergencyConversation$unlatchConversationIfNeeded$1", "invokeSuspend", 110, "EmergencyConversation.kt")).q("Unlatching emergency conversation. There is no active XMS session.");
                        EmergencyConversation emergencyConversation = this.c;
                        eiju eijuVarP = ((ajvr) emergencyConversation.f.b()).P(emergencyConversation.i.c(), elwp.SEND_MODE_AUTO);
                        this.b = 4;
                    }
                }
                return fctx.a;
            }
            obj2 = this.a;
            fctl.b(obj);
            if (((akep) obj).I() == elwp.SEND_MODE_XMS_LATCH) {
                ccwi ccwiVar = (ccwi) this.c.e.b();
                amrb amrbVar = amrb.b;
                this.a = null;
                this.b = 3;
                obj = ccwiVar.c((String) obj2, amrbVar, this);
                if (obj != fcylVar) {
                }
                return fcylVar;
            }
            return fctx.a;
        }
        fctl.b(obj);
        obj.getClass();
        ResolvedRecipient resolvedRecipient = (ResolvedRecipient) fcva.P((List) obj);
        if (resolvedRecipient != null && (alqmVarG = resolvedRecipient.g()) != null && (optionalE = alqmVarG.e()) != null && (aubqVar = (aubq) fdct.b(optionalE)) != null && (obj2 = aubqVar.d) != null) {
            eiju eijuVarB2 = this.c.m().b();
            eijuVarB2.getClass();
            this.a = obj2;
            this.b = 2;
            obj = fdxs.c(eijuVarB2, this);
            if (obj != fcylVar) {
                if (((akep) obj).I() == elwp.SEND_MODE_XMS_LATCH) {
                }
            }
            return fcylVar;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new akek(this.c, fcxyVar);
    }
}
