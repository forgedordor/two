package defpackage;

import android.os.Build;
import android.view.View;
import j$.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
public class lgp {
    static final lgt f;
    final lgt g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        f = (Build.VERSION.SDK_INT >= 34 ? new lgg() : Build.VERSION.SDK_INT >= 31 ? new lgf() : Build.VERSION.SDK_INT >= 30 ? new lge() : Build.VERSION.SDK_INT >= 29 ? new lgd() : new lgc()).a().k().l().m();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lgp(lgt lgtVar) {
        this.g = lgtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kzc a(int i) {
        return kzc.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kzc c(int i) {
        if ((i & 8) == 0) {
            return kzc.a;
        }
        throw new IllegalArgumentException("Unable to query the maximum insets for IME");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kzc d() {
        return kzc.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lgt e(int i, int i2, int i3, int i4) {
        return f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lgp)) {
            return false;
        }
        lgp lgpVar = (lgp) obj;
        return l() == lgpVar.l() && t() == lgpVar.t() && Objects.equals(d(), lgpVar.d()) && Objects.equals(p(), lgpVar.p()) && Objects.equals(u(), lgpVar.u());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int hashCode() {
        return Objects.hash(Boolean.valueOf(l()), Boolean.valueOf(t()), d(), p(), u());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean l() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean n(int i) {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kzc p() {
        return kzc.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lgt q() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lgt r() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean t() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lcz u() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lgt v() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kzc w() {
        return d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kzc x() {
        return d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kzc y() {
        return d();
    }

    public void f(View view) {
    }

    public void g(lgt lgtVar) {
    }

    public void h(kzc[] kzcVarArr) {
    }

    public void i(kzc kzcVar) {
    }

    public void j(lgt lgtVar) {
    }

    public void k(int i) {
    }

    public void s(kzc kzcVar) {
    }
}
