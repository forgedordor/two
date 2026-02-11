package defpackage;

import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cwxt extends fcyz implements fdat {
    int a;
    final /* synthetic */ cwxu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cwxt(cwxu cwxuVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = cwxuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cwxt) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a3, code lost:
    
        if (r15 != r0) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0122  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        String string;
        Object objD;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        boolean z = false;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            ekrw ekrwVarG = cwxu.a.g();
            ekrwVarG.X(eksq.a, "Bugle");
            ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/ui/conversationlist/popups/enterprisearchival/ArchivalPopupPresenter$wantsToShow$1", "invokeSuspend", 67, "ArchivalPopupPresenter.kt")).q("Archival is off; will not show popup.");
            return false;
        }
        cmfo cmfoVar = (cmfo) this.b.c.b();
        this.a = 1;
        obj = cmfoVar.c(this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        cnqg cnqgVar = (cnqg) obj;
        ekrg ekrgVar = cwxu.a;
        ekrw ekrwVarG2 = ekrgVar.g();
        ekrz ekrzVar = eksq.a;
        ekrwVarG2.X(ekrzVar, "Bugle");
        ekrd ekrdVar = (ekrd) ekrwVarG2.h("com/google/android/apps/messaging/ui/conversationlist/popups/enterprisearchival/ArchivalPopupPresenter", "logArchivalData", 128, "ArchivalPopupPresenter.kt");
        if ((cnqgVar.b & 1) != 0) {
            evvp evvpVar = cnqgVar.c;
            if (evvpVar == null) {
                evvpVar = evvp.a;
            }
            evvpVar.getClass();
            string = evxd.d(evvpVar).toString();
        } else {
            string = "{null}";
        }
        ekrdVar.t("Archival popup last dismissed time is %s", string);
        cwxu cwxuVar = this.b;
        if (((cnqi) cwxuVar.b.b()).b()) {
            if ((cnqgVar.b & 1) != 0) {
                Long l = (Long) cwxuVar.e.b();
                if (l.longValue() > 0) {
                    long epochMilli = ((cogw) cwxuVar.d.b()).f().toEpochMilli();
                    evvp evvpVar2 = cnqgVar.c;
                    if (evvpVar2 == null) {
                        evvpVar2 = evvp.a;
                    }
                    evvpVar2.getClass();
                    if (Duration.ofMillis(epochMilli - evxd.d(evvpVar2).toEpochMilli()).toDays() >= l.longValue()) {
                        ekrw ekrwVarG3 = ekrgVar.g();
                        ekrwVarG3.X(ekrzVar, "Bugle");
                        ((ekrd) ekrwVarG3.h("com/google/android/apps/messaging/ui/conversationlist/popups/enterprisearchival/ArchivalPopupPresenter$wantsToShow$1", "invokeSuspend", 79, "ArchivalPopupPresenter.kt")).q("Archival popup wants to show");
                        z = true;
                    }
                }
                ekrw ekrwVarG4 = ekrgVar.g();
                ekrwVarG4.X(ekrzVar, "Bugle");
                ((ekrd) ekrwVarG4.h("com/google/android/apps/messaging/ui/conversationlist/popups/enterprisearchival/ArchivalPopupPresenter$wantsToShow$1", "invokeSuspend", 74, "ArchivalPopupPresenter.kt")).q("Popup seen recently or frequency is not configured; should not show Archival popup.");
            }
            return Boolean.valueOf(z);
        }
        this.a = 2;
        if ((cnqgVar.b & 1) != 0) {
            ekrw ekrwVarG5 = ekrgVar.g();
            ekrwVarG5.X(ekrzVar, "Bugle");
            ((ekrd) ekrwVarG5.h("com/google/android/apps/messaging/ui/conversationlist/popups/enterprisearchival/ArchivalPopupPresenter", "onArchivalFeatureDisabled", 146, "ArchivalPopupPresenter.kt")).q("Clearing Archival popup last dismissed time.");
            objD = ((cmfo) cwxuVar.c.b()).d(new fdap() { // from class: cwxq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    cnqg cnqgVar2 = (cnqg) obj2;
                    cnqgVar2.getClass();
                    cnqf cnqfVar = (cnqf) cnqgVar2.toBuilder();
                    cnqfVar.copyOnWrite();
                    cnqg cnqgVar3 = (cnqg) cnqfVar.instance;
                    cnqgVar3.c = null;
                    cnqgVar3.b &= -2;
                    evsn evsnVarBuild = cnqfVar.build();
                    evsnVarBuild.getClass();
                    return (cnqg) evsnVarBuild;
                }
            }, this);
            if (objD != fcylVar) {
            }
        }
        objD = fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cwxt(this.b, fcxyVar);
    }
}
