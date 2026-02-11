package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class dhft extends Exception {
    private static final long serialVersionUID = 1;
    public final int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhft(int i, String str) {
        super(str);
        this.a = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dhft(String str, Throwable th) {
        super(str, th);
        this.a = 0;
    }

    public dhft(Throwable th) {
        super(th);
        this.a = 0;
    }
}
