package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final /* synthetic */ class dvoa implements Runnable {
    public final /* synthetic */ dvop a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [dvoa.run():void] */
    public /* synthetic */ dvoa(dvop dvopVar) {
        this.a = dvopVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        long jA = fbfa.a.get().a();
        final long jA2 = fbfa.a();
        final dvop dvopVar = this.a;
        eork.l(new Runnable() { // from class: dvob
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                dvopVar.u(jA2);
            }
        }, dvopVar.c);
        dvopVar.m.postDelayed(new dvoa(dvopVar), jA);
    }
}
