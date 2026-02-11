package defpackage;

import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class avlg implements avld {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/contacts/sync/incremental/recipient/ContactRecipientSyncImpl");
    private final anty b;
    private final fcsu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public avlg(anty antyVar, fcsu fcsuVar) {
        antyVar.getClass();
        this.b = antyVar;
        this.c = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.avld
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, boolean z, fcxy fcxyVar) throws Throwable {
        avle avleVar;
        dzub dzubVar;
        if (fcxyVar instanceof avle) {
            avleVar = (avle) fcxyVar;
            int i = avleVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                avleVar.d = i - Integer.MIN_VALUE;
            } else {
                avleVar = new avle(this, fcxyVar);
            }
        }
        Object obj = avleVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = avleVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleRecipientSync");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/contacts/sync/incremental/recipient/ContactRecipientSyncImpl", "syncChangedContacts", 36, "ContactRecipientSyncImpl.kt")).r("Syncing %d changed contacts with recipients", list.size());
            dzub dzubVarD = ((dzuc) this.c.b()).d();
            eiju eijuVarV = this.b.v(ekfv.a(list));
            avleVar.e = dzubVarD;
            avleVar.a = z;
            avleVar.d = 1;
            if (fdxs.c(eijuVarV, avleVar) == fcylVar) {
                return fcylVar;
            }
            dzubVar = dzubVarD;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = avleVar.a;
            dzubVar = avleVar.e;
            fctl.b(obj);
        }
        ((dzuc) this.c.b()).f(dzubVar, z ? avbv.d : avbv.k, null, dzua.SUCCESS);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.avld
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Set set, fcxy fcxyVar) throws Throwable {
        avlf avlfVar;
        dzub dzubVar;
        if (fcxyVar instanceof avlf) {
            avlfVar = (avlf) fcxyVar;
            int i = avlfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                avlfVar.c = i - Integer.MIN_VALUE;
            } else {
                avlfVar = new avlf(this, fcxyVar);
            }
        }
        Object obj = avlfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = avlfVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleRecipientSync");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/contacts/sync/incremental/recipient/ContactRecipientSyncImpl", "syncDeletedContacts", 54, "ContactRecipientSyncImpl.kt")).r("Syncing %d deleted contacts with recipients", set.size());
            dzub dzubVarD = ((dzuc) this.c.b()).d();
            eiju eijuVarW = this.b.w(ekfv.f(set));
            avlfVar.d = dzubVarD;
            avlfVar.c = 1;
            if (fdxs.c(eijuVarW, avlfVar) == fcylVar) {
                return fcylVar;
            }
            dzubVar = dzubVarD;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dzubVar = avlfVar.d;
            fctl.b(obj);
        }
        ((dzuc) this.c.b()).f(dzubVar, avbv.l, null, dzua.SUCCESS);
        return fctx.a;
    }
}
