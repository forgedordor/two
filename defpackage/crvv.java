package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.DefaultConversation;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import j$.time.Instant;
import j$.time.temporal.ChronoUnit;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class crvv extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    int d;
    final /* synthetic */ BugleConversation e;
    final /* synthetic */ crvw f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public crvv(BugleConversation bugleConversation, crvw crvwVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = bugleConversation;
        this.f = crvwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((crvv) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v16, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d1  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ResolvedRecipient resolvedRecipient;
        Object objX;
        Object obj2;
        ResolvedRecipient resolvedRecipient2;
        ekgb ekgbVar;
        fcyl fcylVar = fcyl.a;
        int i = this.d;
        if (i == 0) {
            fctl.b(obj);
            eiju eijuVarB = ((DefaultConversation) this.e).d.b();
            eijuVarB.getClass();
            this.d = 1;
            obj = fdxs.c(eijuVarB, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i == 2) {
                Object obj3 = this.a;
                fctl.b(obj);
                resolvedRecipient = obj3;
                if (obj != null) {
                    return null;
                }
                Integer num = (Integer) crvx.g.e();
                objX = ((cogw) this.f.b.b()).f().x(((Number) crvx.h.e()).intValue(), ChronoUnit.DAYS);
                objX.getClass();
                ajmh ajmhVarC = this.e.c();
                num.getClass();
                eiju eijuVarO = ajmhVarC.O(num.intValue());
                this.a = resolvedRecipient;
                this.b = num;
                this.c = objX;
                this.d = 3;
                Object objC = fdxs.c(eijuVarO, this);
                if (objC != fcylVar) {
                    obj2 = num;
                    obj = objC;
                    resolvedRecipient2 = resolvedRecipient;
                    ekgbVar = (ekgb) obj;
                    if (ekgbVar.size() >= ((Integer) obj2).intValue()) {
                    }
                    return null;
                }
                return fcylVar;
            }
            if (i != 3) {
                fctl.b(obj);
                return null;
            }
            objX = this.c;
            obj2 = this.b;
            Object obj4 = this.a;
            fctl.b(obj);
            resolvedRecipient2 = obj4;
            ekgbVar = (ekgb) obj;
            if (ekgbVar.size() >= ((Integer) obj2).intValue()) {
                ekgbVar.getClass();
                if (!ekgbVar.isEmpty()) {
                    Iterator<E> it = ekgbVar.iterator();
                    while (it.hasNext()) {
                        if (((ajlt) it.next()).d().d() == 2) {
                            break;
                        }
                    }
                }
                if (((ajlt) fcva.S(ekgbVar)).o().compareTo((Instant) objX) >= 0) {
                    crwr crwrVar = (crwr) this.f.a.b();
                    anue anueVarF = resolvedRecipient2.F();
                    crws crwsVar = crws.SHOW;
                    this.a = null;
                    this.b = null;
                    this.c = null;
                    this.d = 4;
                    if (crwrVar.f(anueVarF, crwsVar, crwi.CONVERSATION_SUBSCRIPTION_STATE_UNSPECIFIED, this) == fcylVar) {
                        return fcylVar;
                    }
                }
            }
            return null;
        }
        fctl.b(obj);
        obj.getClass();
        ResolvedRecipient resolvedRecipient3 = (ResolvedRecipient) fcva.Y((List) obj);
        if (resolvedRecipient3 == null || !resolvedRecipient3.B()) {
            return null;
        }
        crwr crwrVar2 = (crwr) this.f.a.b();
        anue anueVarF2 = resolvedRecipient3.F();
        this.a = resolvedRecipient3;
        this.d = 2;
        Object objE = crwrVar2.e(anueVarF2, this);
        if (objE != fcylVar) {
            resolvedRecipient = resolvedRecipient3;
            obj = objE;
            if (obj != null) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new crvv(this.e, this.f, fcxyVar);
    }
}
