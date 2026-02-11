package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class feaf extends fdjq {
    public static final feaf a = new feaf();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private feaf() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdjq
    public final void a(fcyh fcyhVar, Runnable runnable) {
        fdzz.a.c(runnable, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdjq
    public final void h(fcyh fcyhVar, Runnable runnable) {
        fdzz.a.c(runnable, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdjq
    public final fdjq i(int i) {
        fdys.a(i);
        return i >= feae.d ? this : super.i(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdjq
    public final String toString() {
        return "Dispatchers.IO";
    }
}
