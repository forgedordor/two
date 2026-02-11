package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejmt implements ejkz {
    final /* synthetic */ euob a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejmt(euob euobVar) {
        this.a = euobVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejkz
    public final ejky a() {
        return new ejms(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejkz
    public final void b() {
        this.a.onTrimMemory();
    }
}
