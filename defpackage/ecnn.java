package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecnn implements ecnq {
    private final ecnv a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecnn(ecnv ecnvVar) {
        this.a = ecnvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecnq
    public final void a(ecoa ecoaVar) throws InterruptedException {
        ecoaVar.g(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ecnn(String str) {
        ecnw ecnwVar = new ecnw();
        ecnwVar.b(str);
        this.a = ecnwVar.a();
    }
}
