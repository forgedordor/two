package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dtrp extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dtrp() {
        super(dtrs.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(String str, dtqy dtqyVar) {
        str.getClass();
        dtqyVar.getClass();
        copyOnWrite();
        dtrs dtrsVar = (dtrs) this.instance;
        dtrs dtrsVar2 = dtrs.a;
        dtrsVar.a().put(str, dtqyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(String str) {
        str.getClass();
        copyOnWrite();
        dtrs dtrsVar = (dtrs) this.instance;
        dtrs dtrsVar2 = dtrs.a;
        dtrsVar.a().remove(str);
    }
}
