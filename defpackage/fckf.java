package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fckf implements Runnable {
    final /* synthetic */ fbrg a;
    final /* synthetic */ fckm b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fckf(fckm fckmVar, fbrg fbrgVar) {
        this.a = fbrgVar;
        this.b = fckmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.b.b.C.c(this.a);
    }
}
