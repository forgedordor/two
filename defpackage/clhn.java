package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class clhn extends fcyz implements fdat {
    int a;
    final /* synthetic */ clhq b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public clhn(fcxy fcxyVar, clhq clhqVar) {
        super(2, fcxyVar);
        this.b = clhqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((clhn) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0099, code lost:
    
        if (defpackage.fdxs.c(r7, r6) == r0) goto L15;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fctx.a;
        }
        eiju eijuVarF = this.b.b.f("EMERGENCY+SERVICE+PROVIDER+DEMO");
        eijuVarF.getClass();
        this.a = 1;
        obj = fdxs.c(eijuVarF, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        Optional optional = (Optional) obj;
        if (optional.isPresent()) {
            ekrw ekrwVarH = clhq.a.h();
            ekrwVarH.X(eksq.a, "BugleSatellite");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(cqnc.s, ((bojh) optional.get()).C());
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/satelliteapi/conversation/EmergencyConversationOperations$deleteEmergencyConversationDemoIfPresent$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 158, "EmergencyConversationOperations.kt")).q("Deleting emergency conversation demo");
            clhq clhqVar = this.b;
            avnk avnkVarF = avnl.f();
            avnkVarF.b(((bojh) optional.get()).C());
            avnkVarF.c(clhqVar.e.f().toEpochMilli());
            avnkVarF.f(elka.UNKNOWN_BUGLE_CONVERSATION_ORIGIN);
            eiju eijuVarA = clhqVar.d.a(avnkVarF.a());
            eijuVarA.getClass();
            this.a = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        clhn clhnVar = new clhn(fcxyVar, this.b);
        clhnVar.c = obj;
        return clhnVar;
    }
}
