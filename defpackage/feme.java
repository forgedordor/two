package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class feme {
    public static feme a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        try {
            a = (feme) Class.forName(fews.a("net.fortuna.ical4j.parser")).newInstance();
        } catch (Exception unused) {
            a = new femn();
        }
    }

    public abstract femd a();
}
