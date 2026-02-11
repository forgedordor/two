package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class di implements Runnable {
    final /* synthetic */ dn a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public di(dn dnVar) {
        this.a = dnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        dn dnVar = this.a;
        dnVar.a.onDismiss(dnVar.d);
    }
}
