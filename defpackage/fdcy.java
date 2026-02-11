package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class fdcy implements fdcz {
    private Object a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdcy(Object obj) {
        this.a = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void a(fdeh fdehVar, Object obj, Object obj2) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected boolean b(Object obj, Object obj2) {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdcz
    public final Object c(fdeh fdehVar) {
        fdehVar.getClass();
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdcz
    public final void d(fdeh fdehVar, Object obj) {
        fdehVar.getClass();
        Object obj2 = this.a;
        if (b(obj2, obj)) {
            this.a = obj;
            a(fdehVar, obj2, obj);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ObservableProperty(value=" + this.a + ")";
    }
}
