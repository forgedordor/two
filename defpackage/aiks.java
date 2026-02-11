package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class aiks extends cmwg {
    public final aiwu a;
    public final aiwq b;
    private final eosc c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aiks(aiwu aiwuVar, aiwq aiwqVar, eosc eoscVar) {
        this.c = eoscVar;
        this.a = aiwuVar;
        this.b = aiwqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cohg
    public final eieu a() {
        return eiiy.k("MessageStatusLoggerBackgroundStartupTask");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmwg
    public final eiju b() {
        return eijx.f(new Runnable() { // from class: aikr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                aiks aiksVar = this.a;
                aiksVar.a.e();
                aiksVar.b.d();
            }
        }, this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmwz
    public final boolean c() {
        return true;
    }
}
