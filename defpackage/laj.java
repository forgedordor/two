package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class laj extends RuntimeException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public laj() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public laj(String str) {
        super(str == null ? "The operation has been canceled." : str);
    }
}
