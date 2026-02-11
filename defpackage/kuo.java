package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class kuo implements Runnable {
    final /* synthetic */ kur a;
    final /* synthetic */ Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kuo(kur kurVar, Object obj) {
        this.a = kurVar;
        this.b = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.a.a = this.b;
    }
}
