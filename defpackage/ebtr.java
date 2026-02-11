package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebtr {
    public ebtq a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(ebtq ebtqVar) {
        if (this.a == ebtqVar) {
            this.a = null;
        }
        notifyAll();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void b(ebtq ebtqVar) {
        ebtqVar.a = true;
        if (this.a == ebtqVar) {
            this.a = null;
        }
        notifyAll();
    }
}
