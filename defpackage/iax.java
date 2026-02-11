package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class iax implements iaw {
    private final hwu a = new hwu();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iaw
    public /* synthetic */ iay g(iay iayVar, iay iayVar2, iay iayVar3) {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(int i) {
        hwu hwuVar;
        int i2;
        do {
            hwuVar = this.a;
            i2 = hwuVar.get();
            if ((i2 & i) != 0) {
                return;
            }
        } while (!hwuVar.compareAndSet(i2, i2 | i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean k(int i) {
        return (i & this.a.get()) != 0;
    }
}
