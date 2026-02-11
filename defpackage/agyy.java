package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class agyy extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ agzc c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public agyy(agzc agzcVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = agzcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((agyy) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v8, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0115, code lost:
    
        if (r12.l(r1, r11) != r0) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0109 A[PHI: r1
      0x0109: PHI (r1v6 com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient) = 
      (r1v9 com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient)
      (r1v10 com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient)
     binds: [B:25:0x0107, B:8:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ResolvedRecipient resolvedRecipient;
        cgsa cgsaVar;
        Object objK;
        ResolvedRecipient resolvedRecipient2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            agzc agzcVar = this.c;
            anty antyVar = agzcVar.b;
            eiju eijuVarR = antyVar.r(antyVar.h(agzcVar.c.v()));
            this.b = 1;
            obj = fdxs.c(eijuVarR, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
        } else {
            if (i == 2) {
                Object obj2 = this.a;
                fctl.b(obj);
                resolvedRecipient = obj2;
                agzc agzcVar2 = this.c;
                cgsaVar = (cgsa) ((Optional) agzcVar2.d.b()).get();
                if (!fdbq.f(cgsaVar.s(), resolvedRecipient.w()) && fdbq.f(cgsaVar.s(), resolvedRecipient.x(false)) && fdbq.f(cgsaVar.c(), resolvedRecipient.b())) {
                    ekrw ekrwVarH = agzc.a.h();
                    ekrwVarH.X(eksq.a, "BugleGemini");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/penpal/worker/PenpalBotRecipientRestoreHandler$processPendingWorkItemAsync$1", "invokeSuspend", 114, "PenpalBotRecipientRestoreHandler.kt")).q("No need to restore penpal bot info. Request completed.");
                    return cbcw.i();
                }
                ekrw ekrwVarH2 = agzc.a.h();
                ekrwVarH2.X(eksq.a, "BugleGemini");
                ekrd ekrdVar = (ekrd) ekrwVarH2;
                ekrdVar.X(new ekrz("name", String.class, false, false), resolvedRecipient.w());
                ekrdVar.X(new ekrz("trusted_display_name", String.class, false, false), resolvedRecipient.x(false));
                ekrdVar.X(new ekrz("avatar_uri", String.class, false, false), resolvedRecipient.b().toString());
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/penpal/worker/PenpalBotRecipientRestoreHandler$processPendingWorkItemAsync$1", "invokeSuspend", 110, "PenpalBotRecipientRestoreHandler.kt")).q("Penpal bot info is incorrect. Start to restore name and avatar.");
                this.a = resolvedRecipient;
                this.b = 3;
                objK = agzcVar2.k(resolvedRecipient, this);
                resolvedRecipient2 = resolvedRecipient;
                if (objK != fcylVar) {
                    agzc agzcVar3 = this.c;
                    this.a = null;
                    this.b = 4;
                }
                return fcylVar;
            }
            if (i != 3) {
                fctl.b(obj);
                return cbcw.i();
            }
            Object obj3 = this.a;
            fctl.b(obj);
            resolvedRecipient2 = obj3;
            agzc agzcVar32 = this.c;
            this.a = null;
            this.b = 4;
        }
        obj.getClass();
        agzc agzcVar4 = this.c;
        ResolvedRecipient resolvedRecipient3 = (ResolvedRecipient) obj;
        this.a = resolvedRecipient3;
        this.b = 2;
        if (agzcVar4.m(resolvedRecipient3, this) != fcylVar) {
            resolvedRecipient = resolvedRecipient3;
            agzc agzcVar22 = this.c;
            cgsaVar = (cgsa) ((Optional) agzcVar22.d.b()).get();
            if (!fdbq.f(cgsaVar.s(), resolvedRecipient.w())) {
            }
            ekrw ekrwVarH22 = agzc.a.h();
            ekrwVarH22.X(eksq.a, "BugleGemini");
            ekrd ekrdVar2 = (ekrd) ekrwVarH22;
            ekrdVar2.X(new ekrz("name", String.class, false, false), resolvedRecipient.w());
            ekrdVar2.X(new ekrz("trusted_display_name", String.class, false, false), resolvedRecipient.x(false));
            ekrdVar2.X(new ekrz("avatar_uri", String.class, false, false), resolvedRecipient.b().toString());
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/penpal/worker/PenpalBotRecipientRestoreHandler$processPendingWorkItemAsync$1", "invokeSuspend", 110, "PenpalBotRecipientRestoreHandler.kt")).q("Penpal bot info is incorrect. Start to restore name and avatar.");
            this.a = resolvedRecipient;
            this.b = 3;
            objK = agzcVar22.k(resolvedRecipient, this);
            resolvedRecipient2 = resolvedRecipient;
            if (objK != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new agyy(this.c, fcxyVar);
    }
}
