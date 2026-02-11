package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dchj implements Runnable {
    final /* synthetic */ dchk a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dchj(dchk dchkVar) {
        this.a = dchkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        dcfc dcfcVar = this.a.a.b;
        dcfcVar.n(String.valueOf(dcfcVar.getClass().getName()).concat(" disconnecting because it was signed out."));
    }
}
