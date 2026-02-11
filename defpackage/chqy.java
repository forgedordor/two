package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class chqy extends fcyz implements fdat {
    int a;
    final /* synthetic */ chqz b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public chqy(chqz chqzVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = chqzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((chqy) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c6, code lost:
    
        if (r1.e.b(r8) == r0) goto L25;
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
            ekrw ekrwVarH = chqz.a.h();
            ekrwVarH.X(eksq.a, "BugleProfiles");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/profile/synclet/ProfileRefreshSynclet$sync$1", "invokeSuspend", 71, "ProfileRefreshSynclet.kt")).t("Profiles daily synclet full refresh worker finished: %s", this.b.b);
            return fctx.a;
        }
        chqz chqzVar = this.b;
        if (!((Boolean) chqzVar.f.b()).booleanValue()) {
            ekrw ekrwVarH2 = chqz.a.h();
            ekrwVarH2.X(eksq.a, "BugleProfiles");
            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/profile/synclet/ProfileRefreshSynclet$sync$1", "invokeSuspend", 45, "ProfileRefreshSynclet.kt")).q("Profiles full refresh disabled, not refreshing profiles");
            return fctx.a;
        }
        if (((artb) chqzVar.g.b()).a()) {
            this.a = 1;
            obj = fdin.a(chqzVar.d, new chqx(chqzVar, null), this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        ekrw ekrwVarH3 = chqz.a.h();
        ekrwVarH3.X(eksq.a, "BugleProfiles");
        ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/profile/synclet/ProfileRefreshSynclet$sync$1", "invokeSuspend", 50, "ProfileRefreshSynclet.kt")).q("Profiles synclet disabled, using startup task instead");
        return fctx.a;
        if (!((Boolean) obj).booleanValue()) {
            ekrw ekrwVarH4 = chqz.a.h();
            ekrwVarH4.X(eksq.a, "BugleProfiles");
            ((ekrd) ekrwVarH4.h("com/google/android/apps/messaging/shared/profile/synclet/ProfileRefreshSynclet$sync$1", "invokeSuspend", 61, "ProfileRefreshSynclet.kt")).t("Not running synclet for %s, id does not match current user state", this.b.b);
            return fctx.a;
        }
        ekrw ekrwVarH5 = chqz.a.h();
        ekrwVarH5.X(eksq.a, "BugleProfiles");
        ekrd ekrdVar = (ekrd) ekrwVarH5.h("com/google/android/apps/messaging/shared/profile/synclet/ProfileRefreshSynclet$sync$1", "invokeSuspend", 67, "ProfileRefreshSynclet.kt");
        chqz chqzVar2 = this.b;
        ekrdVar.t("Profiles daily synclet full refresh worker started: %s", chqzVar2.b);
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new chqy(this.b, fcxyVar);
    }
}
