package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class krl extends krf {
    public int ao;
    private int ap;
    private krv aq;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public krl(krj krjVar) {
        super(krjVar, 5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0020  */
    @Override // defpackage.krf, defpackage.kqx, defpackage.krg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() {
        x();
        int i = this.ao;
        int i2 = i - 1;
        if (i == 0) {
            throw null;
        }
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                i3 = 1;
            } else if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        i3 = 2;
                    } else if (i2 == 5) {
                        i3 = 3;
                    }
                }
            }
        }
        krv krvVar = this.aq;
        krvVar.a = i3;
        krvVar.c = this.ap;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kqx
    public final void o(int i) {
        this.ap = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kqx
    public final void w(Object obj) {
        this.ap = this.al.a(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.krf
    public final kse x() {
        if (this.aq == null) {
            this.aq = new krv();
        }
        return this.aq;
    }
}
