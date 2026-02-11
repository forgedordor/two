package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public abstract class babv extends babu {
    private boolean a = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.babu
    public final void fY(String str) {
        if (this.a) {
            throw new IllegalStateException();
        }
        super.fY(str);
        this.a = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.babu
    public final boolean i() {
        return super.i();
    }
}
