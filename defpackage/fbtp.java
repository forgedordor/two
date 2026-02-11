package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fbtp implements Runnable {
    final /* synthetic */ fbtr a;
    final /* synthetic */ fbts b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbtp(fbts fbtsVar, fbtr fbtrVar) {
        this.a = fbtrVar;
        this.b = fbtsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.b.b.unregisterReceiver(this.a);
    }
}
