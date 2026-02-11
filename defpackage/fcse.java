package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fcse implements fbsn {
    public final fcsc a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcse(fcsc fcscVar) {
        this.a = fcscVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbsn
    public final fbsl a(fbsm fbsmVar, fbrg fbrgVar) {
        ejwl.b(fbsmVar.d().a.a(), "asyncUnaryRequestCall is only for clientSendsOneMessage methods");
        fcsb fcsbVar = new fcsb(fbsmVar);
        fbsmVar.g(2);
        return new fcsd(this, fcsbVar, fbsmVar);
    }
}
