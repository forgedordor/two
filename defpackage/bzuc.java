package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzuc extends Exception {
    public final bzud a;
    public final Integer b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzuc(bzud bzudVar) {
        super(bzudVar.i);
        this.a = bzudVar;
        this.b = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public bzuc(bzud bzudVar, int i) {
        super(bzudVar.i);
        this.b = Integer.valueOf(i);
        this.a = bzudVar;
    }
}
