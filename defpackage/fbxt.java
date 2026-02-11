package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fbxt implements Runnable {
    final /* synthetic */ fbxv a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbxt(fbxv fbxvVar) {
        this.a = fbxvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        fbxv fbxvVar = this.a;
        fchl fchlVar = fbxvVar.b;
        fbmw fbmwVar = fbxvVar.h;
        fchlVar.e();
        fbxvVar.h = fbmwVar;
        fbxvVar.b.b();
    }
}
