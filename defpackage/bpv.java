package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class bpv implements koi {
    final /* synthetic */ bpw a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bpv(bpw bpwVar) {
        this.a = bpwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.koi
    public final Object a(kog kogVar) {
        bpw bpwVar = this.a;
        lcg.d(bpwVar.b == null, "The result can only set once!");
        bpwVar.b = kogVar;
        return "FutureChain[" + bpwVar + "]";
    }
}
