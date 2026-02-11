package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class fal {
    public final ebk a;
    public final hri b = new hph(0);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fal(ebk ebkVar) {
        this.a = ebkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a() {
        return (this.b.c() & 1) != 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b() {
        return (this.b.c() & 2) != 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c() {
        return (this.b.c() & 4) != 0;
    }
}
