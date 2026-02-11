package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class rsw {
    final Class a;
    final rez b;
    private final Class c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rsw(Class cls, Class cls2, rez rezVar) {
        this.c = cls;
        this.a = cls2;
        this.b = rezVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a(Class cls, Class cls2) {
        return this.c.isAssignableFrom(cls) && cls2.isAssignableFrom(this.a);
    }
}
