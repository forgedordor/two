package defpackage;

import j$.time.Instant;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cipg extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    int d;
    final /* synthetic */ ciph e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cipg(ciph ciphVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = ciphVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cipg) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b1, code lost:
    
        if (r15 != r0) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fe  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        cioy cioyVar;
        Object obj2;
        Object obj3;
        Object obj4;
        fcyl fcylVar = fcyl.a;
        int i = this.d;
        try {
        } catch (CancellationException e) {
            ekrw ekrwVarJ = ciph.a.j();
            ekrwVarJ.X(eksq.a, "BugleGroupManagement");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/MmsGroupUpgradeSynclet$sync$1$1", "invokeSuspend", 118, "MmsGroupUpgradeSynclet.kt")).q("MmsGroupUpgradeSynclet has been cancelled.");
            cioyVar = cios.a;
        }
        if (i == 0) {
            fctl.b(obj);
            ciph ciphVar = this.e;
            this.d = 1;
            obj = ciphVar.c(this);
            if (obj == fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i == 2) {
                fctl.b(obj);
                cioyVar = (cioy) obj;
                cioy cioyVar2 = cioyVar;
                ciph ciphVar2 = this.e;
                this.a = cioyVar2;
                this.b = ciphVar2;
                this.c = cioyVar2;
                this.d = 3;
                Object objA = fdin.a(eicg.a(fdmk.a), new cipf(null, ciphVar2, cioyVar2), this);
                if (objA != fcyl.a) {
                    objA = fctx.a;
                }
                if (objA != fcylVar) {
                    obj2 = ciphVar2;
                    obj3 = cioyVar2;
                    obj4 = cioyVar2;
                    if (!(obj4 instanceof cios)) {
                    }
                    return obj3;
                }
                return fcylVar;
            }
            if (i != 3) {
                Object obj5 = this.a;
                fctl.b(obj);
                return obj5;
            }
            Object obj6 = this.c;
            obj2 = this.b;
            obj3 = this.a;
            fctl.b(obj);
            obj4 = obj6;
            if (!(obj4 instanceof cios)) {
                this.a = obj3;
                this.b = null;
                this.c = null;
                this.d = 4;
                final ciph ciphVar3 = (ciph) obj2;
                Object objB = crrj.b(ciphVar3.e, new fdap() { // from class: ciop
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj7) {
                        cipi cipiVar = (cipi) obj7;
                        Instant instantF = ciphVar3.f.f();
                        instantF.getClass();
                        evvp evvpVarB = evxd.b(instantF);
                        cipiVar.copyOnWrite();
                        cipj cipjVar = (cipj) cipiVar.instance;
                        cipj cipjVar2 = cipj.a;
                        cipjVar.d = evvpVarB;
                        cipjVar.b |= 2;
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
            return obj3;
        }
        fctl.b(obj);
        if (!((Boolean) obj).booleanValue()) {
            ekrw ekrwVarE = ciph.a.e();
            ekrwVarE.X(eksq.a, "BugleGroupManagement");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/MmsGroupUpgradeSynclet$sync$1$1", "invokeSuspend", 109, "MmsGroupUpgradeSynclet.kt")).q("Skip as MmsGroupUpgradeSynclet interval has not passed.");
            return null;
        }
        ciph ciphVar4 = this.e;
        long hour = ciphVar4.f.g().getHour();
        if (((Number) ciphVar4.g.b()).longValue() <= hour && hour < ((Number) ciphVar4.h.b()).longValue()) {
            ekrw ekrwVarE2 = ciph.a.e();
            ekrwVarE2.X(eksq.a, "BugleGroupManagement");
            ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/MmsGroupUpgradeSynclet$sync$1$1", "invokeSuspend", 113, "MmsGroupUpgradeSynclet.kt")).q("Skip MmsGroupUpgradeSynclet due to peak hours.");
            return null;
        }
        this.d = 2;
        obj = ciphVar4.b(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cipg(this.e, fcxyVar);
    }
}
