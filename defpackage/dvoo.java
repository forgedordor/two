package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dvoo implements Runnable {
    final /* synthetic */ dvop a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dvoo(dvop dvopVar) {
        this.a = dvopVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        dvop dvopVar = this.a;
        dvopVar.s();
        dvopVar.m.postDelayed(dvopVar.t, fbef.a.get().b());
    }
}
