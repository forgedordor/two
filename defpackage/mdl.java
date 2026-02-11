package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mdl extends Exception {
    public final mdk a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public mdl(mdk mdkVar) {
        this("Unhandled input format:", mdkVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public mdl(String str, mdk mdkVar) {
        super(str + " " + String.valueOf(mdkVar));
        this.a = mdkVar;
    }
}
