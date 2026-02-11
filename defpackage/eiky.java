package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eiky implements fbso {
    private final eigp a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eiky(eigp eigpVar) {
        this.a = eigpVar;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.fbso
    public final fbsl a(fbsm fbsmVar, fbrg fbrgVar, fbsn fbsnVar) {
        eikq eikqVar = (eikq) fbrgVar.c(eikr.a);
        eiik eiikVar = eikqVar != null ? eikqVar.a : null;
        eifp eifpVarA = eiikVar != null ? eiikVar.a() : this.a.h("com/google/apps/tiktok/tracing/contrib/grpc/OnDeviceServerPropagation$TracePropagationServerInterceptor", "restoreOrCreateRootTrace", 146, fbsmVar.d().b, eiey.a);
        try {
            eieu eieuVarK = eiiy.k(fbsmVar.d().b);
            try {
                eikv eikvVar = new eikv(fbsnVar.a(new eikw(fbsmVar, eieuVarK), fbrgVar), eiik.b());
                eieuVarK.close();
                eifpVarA.close();
                return eikvVar;
            } finally {
            }
        } finally {
        }
    }
}
