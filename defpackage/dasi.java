package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dasi extends cayv {
    public static final eksp a = eksp.c("BugleWearable");
    public final dens b;
    public final fcsu c;
    private final fcsu d;
    private final fdjx e;
    private final fcyh f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dasi(fcsu fcsuVar, dens densVar, fdjx fdjxVar, fcyh fcyhVar, fcsu fcsuVar2) {
        fcsuVar.getClass();
        densVar.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        fcsuVar2.getClass();
        this.d = fcsuVar;
        this.b = densVar;
        this.e = fdjxVar;
        this.f = fcyhVar;
        this.c = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object l(defn defnVar, fcxy fcxyVar) {
        return fdxs.c(drgi.a(defnVar), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        caxz caxzVarL = caya.l();
        caxzVarL.c(10);
        caxzVarL.b(caze.WORKMANAGER_ONLY);
        caxzVarL.f(pza.b);
        pzh pzhVar = new pzh();
        pzhVar.c(2);
        ((caxk) caxzVarL).a = pzhVar.a();
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("SyncConversationDataToWearableHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = dasl.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final String f() {
        return "wear_sync_queue";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final /* bridge */ /* synthetic */ boolean h(evuh evuhVar) throws IOException {
        ((dasl) evuhVar).getClass();
        eieu eieuVarH = eiiy.h("SyncConversationDataToWearableHandler#preflight");
        try {
            if (((ctap) this.d.b()).b()) {
                fczl.a(eieuVarH, null);
                return true;
            }
            ekrw ekrwVarO = a.o();
            ekrwVarO.X(cqnc.S, "SyncConversationDataToWearableHandler");
            ekrwVarO.q("Skipping sync conversation data to wear devices.");
            fczl.a(eieuVarH, null);
            return false;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        dasl daslVar = (dasl) evuhVar;
        daslVar.getClass();
        return auvw.c(this.e, fcyi.a, fdjz.a, new dash(daslVar, this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(ConversationIdType conversationIdType, fcxy fcxyVar) throws Throwable {
        dasf dasfVar;
        if (fcxyVar instanceof dasf) {
            dasfVar = (dasf) fcxyVar;
            int i = dasfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dasfVar.c = i - Integer.MIN_VALUE;
            } else {
                dasfVar = new dasf(this, fcxyVar);
            }
        }
        Object objA = dasfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dasfVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.f);
            dase daseVar = new dase(null, conversationIdType, this);
            dasfVar.c = 1;
            objA = fdin.a(fcyhVarA, daseVar, dasfVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }
}
