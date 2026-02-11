package defpackage;

import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cdot extends fcyz implements fdat {
    int a;
    final /* synthetic */ cdpb b;
    final /* synthetic */ Integer c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cdot(cdpb cdpbVar, Integer num, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = cdpbVar;
        this.c = num;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cdot) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0111, code lost:
    
        if (defpackage.fdin.a((defpackage.fcyh) r1, r2, r8) == r0) goto L24;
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
        cdpb cdpbVar = this.b;
        cdmo cdmoVar = (cdmo) cdpbVar.g.b();
        Integer num = this.c;
        cdmoVar.b(num == null ? cdmn.c : cdmn.b);
        this.a = 1;
        obj = cdpbVar.a(num, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        if (((Boolean) obj).booleanValue()) {
            cdpb cdpbVar2 = this.b;
            Integer num2 = this.c;
            ekrw ekrwVarH = cdpb.a.h();
            ekrwVarH.X(eksq.a, "BugleTrustedContacts");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(cqnc.S, "TrustedContactsSyncManager");
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/kids/sync/TrustedContactsSyncManager", "queueAllowlistUpdateWork", 184, "TrustedContactsSyncManager.kt")).t("Schedule a work item to update local database. Hash:%s", num2);
            ((ains) cdpbVar2.h.b()).c("Bugle.Kids.AllowlistUpdate.Listener.HasUpdatesToProcess");
            cdmp cdmpVar = (cdmp) cdmq.a.createBuilder();
            cdmpVar.getClass();
            if (num2 != null) {
                int iIntValue = num2.intValue();
                cdmpVar.copyOnWrite();
                cdmq cdmqVar = (cdmq) cdmpVar.instance;
                cdmqVar.b = 1 | cdmqVar.b;
                cdmqVar.c = iIntValue;
            }
            evsn evsnVarBuild = cdmpVar.build();
            evsnVarBuild.getClass();
            cdob cdobVar = (cdob) cdpbVar2.i.b();
            caxr caxrVar = new caxr();
            caxrVar.b = "parent_allowlist_update_handler_dedupe_tag";
            Object objB = cdpbVar2.j.b();
            objB.getClass();
            caxrVar.c = Duration.ofMillis(((Number) objB).longValue());
            ((cazj) cdobVar.a.b()).g(cbcu.g("parent_allowlist_update", (cdmq) evsnVarBuild, caxrVar.a()));
        } else {
            ekrw ekrwVarH2 = cdpb.a.h();
            ekrwVarH2.X(eksq.a, "BugleTrustedContacts");
            ekrd ekrdVar2 = (ekrd) ekrwVarH2;
            ekrdVar2.X(cqnc.S, "TrustedContactsSyncManager");
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/kids/sync/TrustedContactsSyncManager$ParentalControlClientListener$onParentalControlsChange$sequence$1", "invokeSuspend", 166, "TrustedContactsSyncManager.kt")).t("No allowlist change. No work required. Hash: %s", this.c);
        }
        cdpb cdpbVar3 = this.b;
        Object objB2 = cdpbVar3.f.b();
        objB2.getClass();
        cdos cdosVar = new cdos(cdpbVar3, null);
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cdot(this.b, this.c, fcxyVar);
    }
}
