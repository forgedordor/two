package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ahem extends fcyz implements fdau {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ aher c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahem(fcxy fcxyVar, aher aherVar) {
        super(3, fcxyVar);
        this.c = aherVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        ahem ahemVar = new ahem((fcxy) obj3, this.c);
        ahemVar.d = (fdpm) obj;
        ahemVar.b = obj2;
        return ahemVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x00e5, code lost:
    
        if (defpackage.fdpy.c(r1, r9, r8) == r0) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [fdpm] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ?? r1;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            Object obj2 = this.d;
            ((Boolean) this.b).booleanValue();
            ekrw ekrwVarH = aher.a.h();
            ekrwVarH.X(eksq.a, "BugleProfiles");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/profile/sendingas/SendingAsUiAdapterImpl$special$$inlined$flatMapLatest$1", "invokeSuspend", 81, "SendingAsUiAdapterImpl.kt")).q("Checking sending as UI...");
            aher aherVar = this.c;
            this.d = obj2;
            this.a = 1;
            obj = aherVar.i.a(this);
            r1 = obj2;
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        Object obj3 = this.d;
        fctl.b(obj);
        r1 = obj3;
        chnc chncVarB = chnc.b(((chmw) obj).c);
        if (chncVarB == null) {
            chncVarB = chnc.SHARE_TO_UNKNOWN;
        }
        chncVarB.getClass();
        aher aherVar2 = this.c;
        fdpl fdplVarA = auyk.a(fdqc.a(fdqq.a(aherVar2.c)), "composeConstraints");
        fdpl fdplVarA2 = auyk.a(fdqq.b(new aheg(new ahed(aherVar2.e)), new fdap() { // from class: ahdz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj4) {
                aoer aoerVar = (aoer) obj4;
                aoerVar.getClass();
                return aoerVar.h().b();
            }
        }), "selfIdentity");
        fdpl fdplVarA3 = auyk.a(fdqc.a(aherVar2.d), "recipients");
        ahei aheiVar = new ahei(aherVar2, chncVarB, null);
        fdjx fdjxVar = aherVar2.b;
        fdpl fdplVarI = avac.i(auyk.a(avac.i(fdplVarA, auyk.a(fdqq.b(avac.i(fdplVarA2, fdplVarA3, fdjxVar, aheiVar), new fdap() { // from class: ahdy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj4) {
                return Boolean.valueOf(((ResolvedRecipient) obj4) != null);
            }
        }), "recipientsEligibleForFirstTimeShare"), fdjxVar, new ahea(aherVar2, null)), "SendingAsUiData"), auyk.a(fdqq.a(new aheq(aherVar2.k.a)), "userHasDraft"), fdjxVar, new ahen(null));
        this.d = null;
        this.a = 2;
    }
}
