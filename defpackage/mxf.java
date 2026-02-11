package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mxf {
    public boolean a;
    public boolean b;
    public boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final mxg a() {
        if (this.a || !(this.b || this.c)) {
            return new mxg(this);
        }
        throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        this.a = true;
    }
}
