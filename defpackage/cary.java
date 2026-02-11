package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cary implements caar {
    private static final cqce a = cqce.g("BugleCms", "CmsBackupValidationWorkItemProcessor");
    private final fdjx b;
    private final ains c;
    private final fcsu d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cary(fdjx fdjxVar, ains ainsVar, fcsu fcsuVar) {
        fdjxVar.getClass();
        ainsVar.getClass();
        fcsuVar.getClass();
        this.b = fdjxVar;
        this.c = ainsVar;
        this.d = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caas
    public final /* bridge */ /* synthetic */ int a(Object obj) {
        return ((bzzx) obj).c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        carx carxVar;
        if (fcxyVar instanceof carx) {
            carxVar = (carx) fcxyVar;
            int i = carxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                carxVar.c = i - Integer.MIN_VALUE;
            } else {
                carxVar = new carx(this, fcxyVar);
            }
        }
        Object objB = carxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = carxVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objB);
                fdjx fdjxVar = this.b;
                fcyi fcyiVar = fcyi.a;
                fdjz fdjzVar = fdjz.a;
                fdkf[] fdkfVarArr = {fdin.b(fdjxVar, eicg.a(fcyiVar), fdjzVar, new carv(null, this)), fdin.b(fdjxVar, eicg.a(fcyiVar), fdjzVar, new carw(null, this))};
                carxVar.c = 1;
                objB = fdii.b(fdkfVarArr, carxVar);
                if (objB == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objB);
            }
            List list = (List) objB;
            cars carsVar = (cars) list.get(0);
            cars carsVar2 = (cars) list.get(1);
            cqbd cqbdVarC = a.c();
            cqbdVarC.I("CMS Backup Metrics:");
            int i3 = carsVar2.c;
            cqbdVarC.y("Participants in BugleDB", i3);
            int i4 = carsVar.c;
            cqbdVarC.y("Participants Backed Up", i4);
            int i5 = carsVar2.b;
            cqbdVarC.y("Conversations in BugleDB", i5);
            int i6 = carsVar.b;
            cqbdVarC.y("Conversations Backed Up", i6);
            int i7 = carsVar2.a;
            cqbdVarC.y("Messages in BugleDB", i7);
            int i8 = carsVar.a;
            cqbdVarC.y("Messages Backed Up", i8);
            cqbdVarC.r();
            int iAbs = Math.abs(i7 - i8);
            ains ainsVar = this.c;
            ainsVar.e("Bugle.Cms.BackupValidation.Messages", iAbs);
            ainsVar.e("Bugle.Cms.BackupValidation.Participants", Math.abs(i3 - i4));
            ainsVar.e("Bugle.Cms.BackupValidation.Conversations", Math.abs(i5 - i6));
        } catch (Exception e) {
            if (((apqc) this.d.b()).a()) {
                cpri.c("Unexpected error happened during CMS Backup metrics validation.", e);
            } else {
                a.s("Unexpected error happened during CMS Backup metrics validation.", e);
            }
            this.c.c("Bugle.Cms.BackupValidation.Exceptions");
        }
        return cbcw.i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caar
    public final /* bridge */ /* synthetic */ Object d(Object obj, cayy cayyVar, Object obj2, fcxy fcxyVar) {
        return b(fcxyVar);
    }
}
