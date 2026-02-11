package defpackage;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dotr implements dpvw {
    final /* synthetic */ dots a;
    private final /* synthetic */ dpvw b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dotr(dpvw dpvwVar, dots dotsVar) {
        this.a = dotsVar;
        this.b = dpvwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpvw
    public final int a() {
        return this.b.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpvw
    public final /* bridge */ /* synthetic */ View b() {
        dots dotsVar = this.a;
        ConstraintLayout constraintLayoutB = dotsVar.b();
        if (dotsVar.g || dotsVar.j != 3) {
            return null;
        }
        return constraintLayoutB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpvw
    public final dpvp c() {
        return this.b.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpvw
    public final void d(int i) {
        this.b.d(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpvw
    public final void e() {
        this.a.d.b.f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpvw
    public final void f(int i) {
        this.b.f(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpvw
    public final boolean g() {
        return this.b.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpvw
    public final boolean h() {
        return this.b.h();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpvw
    public final boolean i(int i) {
        doum doumVar = this.a.d.b;
        doumVar.g = false;
        if (!doumVar.b(-i, true) && doumVar.c()) {
            doumVar.g = true;
            if (doumVar.c()) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpvw
    public final void j(int i) {
        this.b.j(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpvw
    public final void k(boolean z) {
        this.b.k(z);
    }
}
