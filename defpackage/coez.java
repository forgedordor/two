package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class coez extends fcyz implements fdat {
    int a;
    final /* synthetic */ ewtf b;
    final /* synthetic */ cofa c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public coez(ewtf ewtfVar, cofa cofaVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ewtfVar;
        this.c = cofaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((coez) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0088  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            ekrw ekrwVarH = cofa.a.h();
            ekrwVarH.X(eksq.a, "BugleTelephony");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/telephony/impl/telephonydatabaseupdate/TelephonyDatabaseUpdateWorkItemHandler$processPendingWorkItemAsync$1", "invokeSuspend", 51, "TelephonyDatabaseUpdateWorkItemHandler.kt")).q("Initiating Telephony Database update work.");
            if (this.b.b != 1) {
                if (this.b.b == 2) {
                    cogm cogmVar = (cogm) this.c.c.b();
                    this.a = 3;
                    obj = cogmVar.b(this);
                    if (obj != fcylVar) {
                        if (!((Boolean) obj).booleanValue()) {
                        }
                    }
                }
                ekrw ekrwVarJ = cofa.a.j();
                ekrwVarJ.X(eksq.a, "BugleTelephony");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/telephony/impl/telephonydatabaseupdate/TelephonyDatabaseUpdateWorkItemHandler$processPendingWorkItemAsync$1", "invokeSuspend", 68, "TelephonyDatabaseUpdateWorkItemHandler.kt")).q("No work scheduled");
                return cbcw.k();
            }
            cogm cogmVar2 = (cogm) this.c.c.b();
            this.a = 1;
            obj = cogmVar2.a(this);
            if (obj != fcylVar) {
            }
        }
        if (i != 1) {
            fctl.b(obj);
            if (i == 2 || i != 3) {
                return obj;
            }
            if (!((Boolean) obj).booleanValue()) {
                ekrw ekrwVarH2 = cofa.a.h();
                ekrwVarH2.X(eksq.a, "BugleTelephony");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/telephony/impl/telephonydatabaseupdate/TelephonyDatabaseUpdateWorkItemHandler$processPendingWorkItemAsync$1", "invokeSuspend", 65, "TelephonyDatabaseUpdateWorkItemHandler.kt")).q("Scheduling message thread Id update for messages in thread zero.");
                cofa cofaVar = this.c;
                this.a = 4;
                Object objL = cofaVar.l(this);
                return objL == fcylVar ? fcylVar : objL;
            }
            ekrw ekrwVarJ2 = cofa.a.j();
            ekrwVarJ2.X(eksq.a, "BugleTelephony");
            ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/telephony/impl/telephonydatabaseupdate/TelephonyDatabaseUpdateWorkItemHandler$processPendingWorkItemAsync$1", "invokeSuspend", 68, "TelephonyDatabaseUpdateWorkItemHandler.kt")).q("No work scheduled");
            return cbcw.k();
        }
        fctl.b(obj);
        if (!((Boolean) obj).booleanValue()) {
            cofa cofaVar2 = this.c;
            this.a = 2;
            Object objK = cofaVar2.k(this);
            if (objK != fcylVar) {
                return objK;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new coez(this.b, this.c, fcxyVar);
    }
}
