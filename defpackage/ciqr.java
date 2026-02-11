package defpackage;

import j$.time.Instant;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class ciqr extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ ciqt c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ciqr(ciqt ciqtVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = ciqtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ciqr) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
    
        if (r9 != r0) goto L23;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        try {
        } catch (CancellationException e) {
            ekrw ekrwVarJ = ciqt.a.j();
            ekrwVarJ.X(eksq.a, "BugleGroupManagement");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/RepairForkedMmsGroupSynclet$sync$1$1", "invokeSuspend", 156, "RepairForkedMmsGroupSynclet.kt")).q("RepairForkedMmsGroupSynclet has been cancelled.");
            obj2 = cipr.a;
        }
        if (i == 0) {
            fctl.b(obj);
            ciqt ciqtVar = this.c;
            this.b = 1;
            obj = ciqtVar.g(this);
            if (obj == fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                Object obj3 = this.a;
                fctl.b(obj);
                return obj3;
            }
            fctl.b(obj);
            obj2 = (cipw) obj;
            final ciqt ciqtVar2 = this.c;
            if (!(obj2 instanceof cipr)) {
                this.a = obj2;
                this.b = 3;
                Object objB = crrj.b(ciqtVar2.n, new fdap() { // from class: cipm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj4) {
                        ciqu ciquVar = (ciqu) obj4;
                        Instant instantF = ciqtVar2.o.f();
                        instantF.getClass();
                        evvp evvpVarB = evxd.b(instantF);
                        ciquVar.copyOnWrite();
                        ciqw ciqwVar = (ciqw) ciquVar.instance;
                        ciqw ciqwVar2 = ciqw.a;
                        ciqwVar.c = evvpVarB;
                        ciqwVar.b |= 1;
                        return fctx.a;
                    }
                }, this);
                if (objB != fcyl.a) {
                    objB = fctx.a;
                }
                if (objB == fcylVar) {
                    return fcylVar;
                }
            }
            return obj2;
        }
        fctl.b(obj);
        if (!((Boolean) obj).booleanValue()) {
            ekrw ekrwVarE = ciqt.a.e();
            ekrwVarE.X(eksq.a, "BugleGroupManagement");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/RepairForkedMmsGroupSynclet$sync$1$1", "invokeSuspend", 151, "RepairForkedMmsGroupSynclet.kt")).q("Skip as RepairForkedMmsGroupSynclet interval has not passed.");
            return null;
        }
        ciqt ciqtVar3 = this.c;
        this.b = 2;
        obj = ciqtVar3.b(false, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ciqr(this.c, fcxyVar);
    }
}
