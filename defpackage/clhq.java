package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class clhq {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/satelliteapi/conversation/EmergencyConversationOperations");
    public final avpc b;
    public final fcsu c;
    public final avnh d;
    public final cogw e;
    private final fcyh f;
    private final anuh g;
    private final fcsu h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public clhq(fcyh fcyhVar, anuh anuhVar, fcsu fcsuVar, avpc avpcVar, fcsu fcsuVar2, avnh avnhVar, cogw cogwVar) {
        fcyhVar.getClass();
        anuhVar.getClass();
        fcsuVar.getClass();
        avpcVar.getClass();
        fcsuVar2.getClass();
        avnhVar.getClass();
        cogwVar.getClass();
        this.f = fcyhVar;
        this.g = anuhVar;
        this.h = fcsuVar;
        this.b = avpcVar;
        this.c = fcsuVar2;
        this.d = avnhVar;
        this.e = cogwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean f(alqm alqmVar) {
        return alpd.a(alqmVar.n());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean g(clod clodVar) {
        cloc clocVarB = cloc.b(clodVar.c);
        if (clocVarB == null) {
            clocVarB = cloc.UNRECOGNIZED;
        }
        return clocVarB == cloc.SESSION_STATUS_DEMO;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean h(alqm alqmVar) {
        return alpd.b(alqmVar.n());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ParticipantsTable.BindData a(alqm alqmVar) {
        alqmVar.getClass();
        if (!alqmVar.B()) {
            throw new IllegalArgumentException("Only satellite identities are supported");
        }
        ParticipantsTable.BindData bindDataA = this.g.a(alqmVar);
        ((bbca) this.h.b()).i(bindDataA);
        bindDataA.getClass();
        return bindDataA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b(int i, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.f), new clhm(null, this, i), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.f), new clhn(null, this), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object d(fcxy fcxyVar) {
        Object objB = b(9, fcxyVar);
        return objB == fcyl.a ? objB : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(alqm alqmVar, clod clodVar, fcxy fcxyVar) {
        if (!alqmVar.B()) {
            throw new IllegalArgumentException("Only satellite identities are supported");
        }
        if (!f(alqmVar) && (!h(alqmVar) || !g(clodVar))) {
            throw new IllegalArgumentException("Emergency demo conversation is supported only when the active session is in demo mode");
        }
        int i = 0;
        if (f(alqmVar)) {
            cloc clocVarB = cloc.b(clodVar.c);
            if (clocVarB == null) {
                clocVarB = cloc.UNRECOGNIZED;
            }
            if (clocVarB != cloc.SESSION_STATUS_EMERGENCY) {
            }
        } else if (!h(alqmVar) || !g(clodVar)) {
            i = 9;
        }
        return fdin.a(eicg.a(this.f), new clho(null, this, alqmVar, i), fcxyVar);
    }
}
