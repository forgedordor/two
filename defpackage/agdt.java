package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agdt {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/navigation/targets/MediaViewerResultProcessorImpl");
    public final lwn b;
    private final afzc c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agdt(lwn lwnVar, afzc afzcVar) {
        afzcVar.getClass();
        this.b = lwnVar;
        this.c = afzcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        agds agdsVar;
        if (fcxyVar instanceof agds) {
            agdsVar = (agds) fcxyVar;
            int i = agdsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agdsVar.c = i - Integer.MIN_VALUE;
            } else {
                agdsVar = new agds(this, fcxyVar);
            }
        }
        Object objF = agdsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = agdsVar.c;
        if (i2 == 0) {
            fctl.b(objF);
            lwn lwnVar = this.b;
            if (!fdbq.f(lwnVar.b("saved_state_pending_result"), true)) {
                return null;
            }
            ((ekrd) a.e().h("com/google/android/apps/messaging/navigation/targets/MediaViewerResultProcessorImpl", "checkForPendingResult", 30, "MediaViewerResultProcessorImpl.kt")).q("Flag detected, attempting to recover result");
            lwnVar.d("saved_state_pending_result", false);
            afzc afzcVar = this.c;
            agfi agfiVar = new agfi("com.google.android.apps.messaging.navigation.targets.MediaViewer");
            agdsVar.c = 1;
            objF = afzcVar.f(agfiVar, agdsVar);
            if (objF == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objF);
        }
        return agdo.a((adh) objF);
    }
}
