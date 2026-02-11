package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public abstract class cebg {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static cebg c(String str, etsf etsfVar) {
        ejwl.f(!str.isEmpty(), "Invalid simId: %s", str);
        return new cebc(str, etsfVar);
    }

    public abstract etsf a();

    public abstract String b();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String d() {
        return b() + "." + a().name();
    }
}
