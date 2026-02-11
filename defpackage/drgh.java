package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class drgh extends eooi {
    Object a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public drgh(Object obj) {
        this.a = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eooi
    public final String gu() {
        Object obj = this.a;
        return obj == null ? "" : obj.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eooi
    protected final void gv() {
        this.a = null;
    }
}
