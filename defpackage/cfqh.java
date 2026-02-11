package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfqh implements cfps {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/net/handler/reflectedmessage/ReflectedReplyCpimHeadersHandlerDelegate");
    private final fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfqh(fcsu fcsuVar) {
        fcsuVar.getClass();
        this.b = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void c(String str, int i) {
        ((cfra) this.b.b()).p(str, emfy.REPLY, emfv.UNKNOWN_CONTENT_TYPE, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cfps
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(eyga eygaVar, cfpw cfpwVar, fcxy fcxyVar) throws Throwable {
        cfqg cfqgVar;
        Exception exc;
        cfpw cfpwVar2;
        MessageId messageId;
        if (fcxyVar instanceof cfqg) {
            cfqgVar = (cfqg) fcxyVar;
            int i = cfqgVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfqgVar.d = i - Integer.MIN_VALUE;
            } else {
                cfqgVar = new cfqg(this, fcxyVar);
            }
        }
        cfqg cfqgVar2 = cfqgVar;
        Object objM = cfqgVar2.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cfqgVar2.d;
        try {
            if (i2 == 0) {
                fctl.b(objM);
                if (!fdbq.f(ciuy.b(eygaVar).get(), "Reply")) {
                    c(cfpwVar.a, 11);
                    Object obj = ciuy.b(eygaVar).get();
                    Objects.toString(obj);
                    throw new cfpt("Invalid ReferenceType for reply: referenceType: ".concat((String) obj));
                }
                if (clgb.a(eygaVar).i()) {
                    c(cfpwVar.a, 12);
                    throw new cfpt("The repliedToRcsMessageId cannot be empty.");
                }
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleDittoRcs");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/net/handler/reflectedmessage/ReflectedReplyCpimHeadersHandlerDelegate", "handleCustomCpimHeaders", 46, "ReflectedReplyCpimHeadersHandlerDelegate.kt")).D("Handling CPIM headers: referenceType: %s, repliedToRcsMessageId= %s.", ciuy.b(eygaVar).get(), clgb.a(eygaVar).f());
                cfra cfraVar = (cfra) this.b.b();
                ezol ezolVar = cfpwVar.c;
                String str = cfpwVar.a;
                emfy emfyVar = emfy.REPLY;
                cfqgVar2.a = eygaVar;
                cfqgVar2.e = cfpwVar;
                cfqgVar2.d = 1;
                objM = cfra.m(cfraVar, ezolVar, str, emfyVar, null, cfqgVar2, 8);
                if (objM != fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cfpwVar2 = (cfpw) cfqgVar2.a;
                try {
                    fctl.b(objM);
                    messageId = (MessageId) objM;
                    if (((Boolean) cbpz.j.e()).booleanValue() || messageId != null) {
                        return new cfpm(messageId);
                    }
                    c(cfpwVar2.a, 15);
                    throw new cfpt("Replied to message id is empty.");
                } catch (Exception e) {
                    exc = e;
                    c(cfpwVar2.a, 15);
                    throw new cfpt("Could not find the replied-to RCS message.", exc);
                }
            }
            cfpwVar = cfqgVar2.e;
            eygaVar = (eyga) cfqgVar2.a;
            fctl.b(objM);
            eiju eijuVarV = ((alza) objM).V(clgb.a(eygaVar).f());
            eijuVarV.getClass();
            cfqgVar2.a = cfpwVar;
            cfqgVar2.e = null;
            cfqgVar2.d = 2;
            objM = fdxs.c(eijuVarV, cfqgVar2);
            if (objM != fcylVar) {
                cfpwVar2 = cfpwVar;
                messageId = (MessageId) objM;
                if (((Boolean) cbpz.j.e()).booleanValue()) {
                }
                return new cfpm(messageId);
            }
            return fcylVar;
        } catch (Exception e2) {
            cfpw cfpwVar3 = cfpwVar;
            exc = e2;
            cfpwVar2 = cfpwVar3;
            c(cfpwVar2.a, 15);
            throw new cfpt("Could not find the replied-to RCS message.", exc);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfps
    public final boolean b() {
        return true;
    }
}
