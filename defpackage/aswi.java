package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aswi implements asxy {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/chatapi/capabilities/provider/CapabilitiesLoggingInterceptor");
    private final asxy b;
    private final eosc c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aswi(asxy asxyVar, eosc eoscVar) {
        this.b = asxyVar;
        this.c = eoscVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.asxy
    public final eiju a(Iterable iterable) {
        eiju eijuVarA = this.b.a(iterable);
        eijuVarA.k(new aswg(), this.c);
        return eijuVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.asxy
    public final eiju b(aubq aubqVar) {
        eiju eijuVarB = this.b.b(aubqVar);
        eijuVarB.k(new aswh(aubqVar), this.c);
        return eijuVarB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.asxy
    public final /* synthetic */ Object c(Iterable iterable, fcxy fcxyVar) {
        return asxw.a(this, iterable, fcxyVar);
    }
}
