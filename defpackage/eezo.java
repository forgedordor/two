package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class eezo implements Runnable {
    public final defr d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eezo() {
        this.d = null;
    }

    protected abstract void a();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(Exception exc) {
        defr defrVar = this.d;
        if (defrVar != null) {
            defrVar.c(exc);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e) {
            b(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public eezo(defr defrVar) {
        this.d = defrVar;
    }
}
