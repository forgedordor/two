package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eumm implements Runnable {
    final /* synthetic */ eumy a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eumm(eumy eumyVar) {
        this.a = eumyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        eumy eumyVar = this.a;
        eumyVar.k();
        eumyVar.f.setAlpha(1.0f);
    }
}
