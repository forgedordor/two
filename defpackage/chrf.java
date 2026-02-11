package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chrf implements efoj {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/profile/transport/IncomingProfileActionHandler");
    private final fdjx b;
    private final fcsu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chrf(fdjx fdjxVar, fcsu fcsuVar) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        this.b = fdjxVar;
        this.c = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efoj
    public final /* bridge */ /* synthetic */ void a(evuh evuhVar, efoi efoiVar) {
        chrh chrhVar = (chrh) evuhVar;
        ekrg ekrgVar = a;
        ekrw ekrwVarH = ekrgVar.h();
        ekrz ekrzVar = eksq.a;
        ekrwVarH.X(ekrzVar, "BugleProfiles");
        ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/profile/transport/IncomingProfileActionHandler", "onMessageReceived", 29, "IncomingProfileActionHandler.kt");
        int iC = chrx.c(chrhVar.d);
        if (iC == 0) {
            iC = 1;
        }
        ekrdVar.t("Received profile action: %s", chrx.a(iC));
        int iC2 = chrx.c(chrhVar.d);
        if (iC2 == 0) {
            iC2 = 1;
        }
        int i = iC2 - 2;
        if (i == 1) {
            auvw.k(this.b, null, null, new chrd(this, chrhVar, efoiVar, null), 3);
            return;
        }
        if (i == 2) {
            auvw.k(this.b, null, null, new chre(this, efoiVar, null), 3);
            return;
        }
        ekrw ekrwVarH2 = ekrgVar.h();
        ekrwVarH2.X(ekrzVar, "BugleProfiles");
        ekrd ekrdVar2 = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/profile/transport/IncomingProfileActionHandler", "onMessageReceived", 40, "IncomingProfileActionHandler.kt");
        int iC3 = chrx.c(chrhVar.d);
        ekrdVar2.t("Unable to handle profile action: %s", chrx.a(iC3 != 0 ? iC3 : 1));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b0, code lost:
    
        if (defpackage.fdxs.c(r9, r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(alqm alqmVar, fcxy fcxyVar) throws Throwable {
        chrb chrbVar;
        if (fcxyVar instanceof chrb) {
            chrbVar = (chrb) fcxyVar;
            int i = chrbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chrbVar.c = i - Integer.MIN_VALUE;
            } else {
                chrbVar = new chrb(this, fcxyVar);
            }
        }
        Object objC = chrbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chrbVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarP = ((anty) this.c.b()).p(alqmVar);
            chrbVar.c = 1;
            objC = fdxs.c(eijuVarP, chrbVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return fctx.a;
        }
        fctl.b(objC);
        ResolvedRecipient resolvedRecipient = (ResolvedRecipient) objC;
        if (resolvedRecipient == null) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleProfiles");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/profile/transport/IncomingProfileActionHandler", "handleProfileRevoke", 74, "IncomingProfileActionHandler.kt")).q("Not updating profile metadata, unable to find recipient");
            return fctx.a;
        }
        ekrw ekrwVarH2 = a.h();
        ekrwVarH2.X(eksq.a, "BugleProfiles");
        ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/profile/transport/IncomingProfileActionHandler", "handleProfileRevoke", 80, "IncomingProfileActionHandler.kt")).t("Received revoke action from recipient=%s, remove profile data", resolvedRecipient.F());
        eiju eijuVarH = ((anty) this.c.b()).H(resolvedRecipient.F(), new antu(null, null, null));
        eijuVarH.getClass();
        chrbVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00cf, code lost:
    
        if (defpackage.fdxs.c(r9, r0) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(chsh chshVar, alqm alqmVar, fcxy fcxyVar) throws Throwable {
        chrc chrcVar;
        if (fcxyVar instanceof chrc) {
            chrcVar = (chrc) fcxyVar;
            int i = chrcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chrcVar.c = i - Integer.MIN_VALUE;
            } else {
                chrcVar = new chrc(this, fcxyVar);
            }
        }
        Object objC = chrcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chrcVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarP = ((anty) this.c.b()).p(alqmVar);
            chrcVar.d = chshVar;
            chrcVar.c = 1;
            objC = fdxs.c(eijuVarP, chrcVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return fctx.a;
        }
        chshVar = chrcVar.d;
        fctl.b(objC);
        ResolvedRecipient resolvedRecipient = (ResolvedRecipient) objC;
        if (resolvedRecipient == null) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleProfiles");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/profile/transport/IncomingProfileActionHandler", "handleProfileShare", 52, "IncomingProfileActionHandler.kt")).q("Not updating profile metadata, unable to find recipient");
            return fctx.a;
        }
        ekrw ekrwVarH2 = a.h();
        ekrwVarH2.X(eksq.a, "BugleProfiles");
        ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/profile/transport/IncomingProfileActionHandler", "handleProfileShare", 56, "IncomingProfileActionHandler.kt")).t("Received profile metadata from recipient=%s, updating DB", resolvedRecipient.F());
        anty antyVar = (anty) this.c.b();
        anue anueVarF = resolvedRecipient.F();
        String str = chshVar.c;
        String str2 = chshVar.d;
        evvp evvpVar = chshVar.e;
        if (evvpVar == null) {
            evvpVar = evvp.a;
        }
        evvpVar.getClass();
        eiju eijuVarH = antyVar.H(anueVarF, new antu(str, str2, String.valueOf(evxd.d(evvpVar).toEpochMilli())));
        eijuVarH.getClass();
        chrcVar.d = null;
        chrcVar.c = 2;
    }
}
