package defpackage;

import android.text.SegmentFinder;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jzn extends SegmentFinder {
    final /* synthetic */ jzr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jzn(jzr jzrVar) {
        this.a = jzrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int nextEndBoundary(int i) {
        return this.a.b(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int nextStartBoundary(int i) {
        return this.a.c(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int previousEndBoundary(int i) {
        return this.a.e(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int previousStartBoundary(int i) {
        return this.a.f(i);
    }
}
