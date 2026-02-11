package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class ekvr {
    public ekwe b = null;
    public ekvg c = null;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected ekvr() {
    }

    public abstract ekvt a();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(ekrz ekrzVar, Object obj) {
        if (obj == null) {
            return;
        }
        if (this.c == null) {
            this.c = new ekvg();
        }
        this.c.b.add(new ekvi(ekrzVar, obj));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(ekwe ekweVar) {
        ekwr.b(this.b == null, "tags already set");
        this.b = ekweVar;
    }
}
