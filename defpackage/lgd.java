package defpackage;

import android.view.WindowInsets;

/* compiled from: PG */
/* loaded from: classes.dex */
public class lgd extends lgh {
    final WindowInsets.Builder a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lgd() {
        this.a = new WindowInsets.Builder();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lgh
    public lgt a() {
        h();
        lgt lgtVarO = lgt.o(this.a.build());
        lgtVarO.r(this.b);
        return lgtVarO;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lgh
    public void b(kzc kzcVar) {
        this.a.setStableInsets(kzcVar.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lgh
    public void c(kzc kzcVar) {
        this.a.setSystemWindowInsets(kzcVar.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lgh
    public void d(kzc kzcVar) {
        this.a.setMandatorySystemGestureInsets(kzcVar.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lgh
    public void e(kzc kzcVar) {
        this.a.setSystemGestureInsets(kzcVar.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lgh
    public void f(kzc kzcVar) {
        this.a.setTappableElementInsets(kzcVar.a());
    }

    public lgd(lgt lgtVar) {
        WindowInsets.Builder builder;
        super(lgtVar);
        WindowInsets windowInsetsE = lgtVar.e();
        if (windowInsetsE != null) {
            builder = new WindowInsets.Builder(windowInsetsE);
        } else {
            builder = new WindowInsets.Builder();
        }
        this.a = builder;
    }
}
