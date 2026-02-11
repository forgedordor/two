package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class anzn extends cayv {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/recipient/sync/ParticipantContactSyncHandler");
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    private final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public anzn(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        this.e = fcsuVar;
        this.b = fcsuVar2;
        this.c = fcsuVar3;
        this.d = fcsuVar4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        caxz caxzVarL = caya.l();
        caxzVarL.c(5);
        caxzVarL.f(pza.a);
        caxzVarL.g(1000L);
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("ContactRecipientDeletedSyncHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = anzp.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        anzp anzpVar = (anzp) evuhVar;
        anzpVar.getClass();
        Object objB = this.e.b();
        objB.getClass();
        return auvw.c((fdjx) objB, fcyi.a, fdjz.a, new anzm(anzpVar, this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(String str, fcxy fcxyVar) {
        anzi anziVar;
        if (fcxyVar instanceof anzi) {
            anziVar = (anzi) fcxyVar;
            int i = anziVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                anziVar.c = i - Integer.MIN_VALUE;
            } else {
                anziVar = new anzi(this, fcxyVar);
            }
        }
        Object objA = anziVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = anziVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objA);
                Object objB = this.b.b();
                objB.getClass();
                anzk anzkVar = new anzk(str, null);
                anziVar.c = 1;
                objA = fdin.a((fcyh) objB, anzkVar, anziVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
            }
            return (ParticipantsTable.BindData) objA;
        } catch (Throwable th) {
            ekrw ekrwVarI = a.i();
            ekrwVarI.X(eksq.a, "BugleRecipientSync");
            ((ekrd) ((ekrd) ekrwVarI).g(th).h("com/google/android/apps/messaging/shared/api/messaging/recipient/sync/ParticipantContactSyncHandler", "getParticipant", 102, "ParticipantContactSyncHandler.kt")).q("ParticipantContactSync: failed to read participant");
            return null;
        }
    }
}
