package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebnu extends ebob implements Cloneable {
    public int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebnu() {
        super("Content-Length");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebob
    public final String a() {
        return String.valueOf(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("parameter is <0");
        }
        this.a = i;
        this.d = String.valueOf(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebob, defpackage.ebmd
    public final Object clone() {
        ebnu ebnuVar = new ebnu();
        ebnuVar.a = this.a;
        return ebnuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebob
    public final ebmk d() {
        return null;
    }
}
