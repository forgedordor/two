package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class ejvj<A, B> implements ejvr<A, B> {
    private transient ejvj a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected ejvj() {
    }

    protected abstract Object a(Object obj);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejvr
    @Deprecated
    public final B apply(A a) {
        return (B) fM(a);
    }

    protected abstract Object b(Object obj);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejvj fH() {
        ejvj ejvjVar = this.a;
        if (ejvjVar != null) {
            return ejvjVar;
        }
        ejvi ejviVar = new ejvi(this);
        this.a = ejviVar;
        return ejviVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Object fL(Object obj) {
        if (obj == null) {
            return null;
        }
        Object objA = a(obj);
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Object fM(Object obj) {
        if (obj == null) {
            return null;
        }
        Object objB = b(obj);
        objB.getClass();
        return objB;
    }
}
