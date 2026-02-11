package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final /* synthetic */ class plz {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ pmx b;
    public final /* synthetic */ Runnable c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ plz(Runnable runnable, pmx pmxVar, Runnable runnable2) {
        this.a = runnable;
        this.b = pmxVar;
        this.c = runnable2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
            return;
        }
        Runnable runnable2 = this.c;
        this.b.n();
        runnable2.run();
    }
}
