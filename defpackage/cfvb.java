package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfvb implements cfvh {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/net/proxy/server/bindchannel/machine/MessagePendingState");
    private final cftg b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfvb(cftg cftgVar) {
        this.b = cftgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cfvh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        cfva cfvaVar;
        Object objB;
        if (fcxyVar instanceof cfva) {
            cfvaVar = (cfva) fcxyVar;
            int i = cfvaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfvaVar.c = i - Integer.MIN_VALUE;
            } else {
                cfvaVar = new cfva(this, fcxyVar);
            }
        }
        Object obj = cfvaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cfvaVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            cftg cftgVar = this.b;
            cfvaVar.c = 1;
            objB = cftgVar.b(cfvaVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            objB = ((fctk) obj).a;
        }
        Throwable thC = fctk.c(objB);
        if (thC != null) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleBindChannelProxy");
            ((ekrd) ((ekrd) ekrwVarJ).g(thC).h("com/google/android/apps/messaging/shared/net/proxy/server/bindchannel/machine/MessagePendingState", "onEntry", 21, "MessagePendingState.kt")).q("Failed to notify the main process about the connection failure.");
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfvh
    public final String b() {
        return "MessagePending";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfvh
    public final /* synthetic */ Object c() {
        return fctx.a;
    }
}
