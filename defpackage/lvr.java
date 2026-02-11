package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class lvr implements Runnable {
    final /* synthetic */ lvv a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lvr(lvv lvvVar) {
        this.a = lvvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        lvv lvvVar = this.a;
        synchronized (lvvVar.c) {
            obj = lvvVar.f;
            lvvVar.f = lvv.b;
        }
        this.a.m(obj);
    }
}
