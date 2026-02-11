package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final /* synthetic */ class fgex implements Runnable {
    public final /* synthetic */ fgfw a;
    public final /* synthetic */ fgfx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ fgex(fgfw fgfwVar, fgfx fgfxVar) {
        this.a = fgfwVar;
        this.b = fgfxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.b.a();
        } catch (Throwable th) {
            this.a.c(th);
        }
    }
}
