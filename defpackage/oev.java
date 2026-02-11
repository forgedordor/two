package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class oev {
    public int a;
    private int b;
    private int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public oev() {
        this.a = -1;
        this.b = -1;
        this.c = -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final oew a() {
        return new oew(this.a, this.b, this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public oev(oew oewVar) {
        this.a = oewVar.b;
        this.b = oewVar.d;
        this.c = oewVar.e;
    }
}
