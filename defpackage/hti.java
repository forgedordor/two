package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hti extends hty {
    public static final hti a = new hti();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private hti() {
        super(1, 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hty
    protected final void a(hud hudVar, hlw hlwVar, hre hreVar, hqs hqsVar, htz htzVar) {
        hlv hlvVar = (hlv) hudVar.c(0);
        int iA = hudVar.a(0);
        hlwVar.h();
        hlwVar.i(iA, hreVar.w(hreVar.a(hlvVar)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hty
    protected final hlv b(hud hudVar) {
        return (hlv) hudVar.c(0);
    }
}
