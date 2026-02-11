package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class htd extends hty {
    public static final htd a = new htd();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private htd() {
        super(1, 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hty
    protected final void a(hud hudVar, hlw hlwVar, hre hreVar, hqs hqsVar, htz htzVar) {
        Object objInvoke = ((fdae) hudVar.c(0)).invoke();
        hlv hlvVar = (hlv) hudVar.c(1);
        int iA = hudVar.a(0);
        hreVar.R(hreVar.a(hlvVar), objInvoke);
        hlwVar.j(iA, objInvoke);
        hlwVar.d(objInvoke);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hty
    protected final hlv b(hud hudVar) {
        return (hlv) hudVar.c(1);
    }
}
