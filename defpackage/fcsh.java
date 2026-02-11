package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class fcsh extends fcsg {
    final /* synthetic */ fcsi a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected fcsh(fcsi fcsiVar) {
        this.a = fcsiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsg, defpackage.fbqa
    public void f(fbnv fbnvVar, fbqg fbqgVar) {
        fcsi fcsiVar = this.a;
        if (fcsiVar.c == fbnv.SHUTDOWN) {
            return;
        }
        fcsiVar.c = fbnvVar;
        fcsiVar.d = fbqgVar;
        fcsk fcskVar = fcsiVar.e;
        if (fcskVar.i) {
            return;
        }
        fcskVar.f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsg
    protected final fbqa g() {
        return this.a.e.h;
    }
}
