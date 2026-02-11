package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmor extends Exception {
    private static final long serialVersionUID = 1;
    public final int a;
    public final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmor(int i) {
        this.a = i;
        a();
        this.b = 10000;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void a() {
        int i = this.a;
        boolean z = true;
        if (i != 1 && i != 2 && i != 3) {
            z = false;
        }
        ejwl.l(z);
    }

    public cmor(int i, String str) {
        super(str);
        this.a = i;
        a();
        this.b = 0;
    }
}
