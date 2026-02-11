package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class awhp implements awhe {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static awho d() {
        awhm awhmVar = new awhm();
        awhmVar.c(false);
        return awhmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static awhp e() {
        return d().d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awhe
    public final String a(String str) {
        return (String) b().get(str);
    }

    public abstract ekgp b();

    public abstract boolean c();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean f(String str) {
        return b().containsKey(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean g() {
        return f("urn%3Aurn-7%3A3gpp-application.ims.iari.rcse.im") || f("urn%3Aurn-7%3A3gpp-application.ims.iari.rcs.fthttp");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean h() {
        return f("urn%3Aurn-7%3A3gpp-application.ims.iari.rcse.im");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean i() {
        return f("urn%3Aurn-7%3A3gpp-application.ims.iari.rcs.fthttp");
    }
}
