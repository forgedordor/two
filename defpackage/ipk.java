package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class ipk {
    private fdap a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdap a() {
        return this.a;
    }

    public abstract void b(imz imzVar);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void e(fdap fdapVar) {
        this.a = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f() {
        fdap fdapVarA = a();
        if (fdapVarA != null) {
            fdapVarA.invoke(this);
        }
    }
}
