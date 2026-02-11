package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ahy extends Exception {
    public final int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ahy(int i, String str) {
        this(i, str, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ahy(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
