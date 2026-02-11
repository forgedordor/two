package defpackage;

import java.lang.ref.WeakReference;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eeup {
    final WeakReference a;
    public int b;
    boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eeup(int i, eeud eeudVar) {
        this.a = new WeakReference(eeudVar);
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean a(eeud eeudVar) {
        return eeudVar != null && this.a.get() == eeudVar;
    }
}
