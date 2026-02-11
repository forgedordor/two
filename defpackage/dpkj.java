package defpackage;

import com.google.android.libraries.compose.ui.keyboard.detector.KeyboardDetectorViewInsetsListener;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpkj extends dpkl {
    public final dpku a;
    public final KeyboardDetectorViewInsetsListener b;
    public final dpje c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpkj(dpku dpkuVar, KeyboardDetectorViewInsetsListener keyboardDetectorViewInsetsListener, dpje dpjeVar) {
        this.a = dpkuVar;
        this.b = keyboardDetectorViewInsetsListener;
        this.c = dpjeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dpkj)) {
            return false;
        }
        dpkj dpkjVar = (dpkj) obj;
        return fdbq.f(this.a, dpkjVar.a) && fdbq.f(this.b, dpkjVar.b) && fdbq.f(this.c, dpkjVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Attached(detectorView=" + this.a + ", insetsListener=" + this.b + ", stateListener=" + this.c + ")";
    }
}
