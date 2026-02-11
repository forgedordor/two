package defpackage;

import android.content.res.Resources;
import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;

/* compiled from: PG */
/* loaded from: classes.dex */
final class aaa implements Runnable {
    final /* synthetic */ aam a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aaa(aam aamVar) {
        this.a = aamVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00be  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws Resources.NotFoundException {
        int iO;
        int iO2;
        aam aamVar = this.a;
        if (aamVar.b != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = aamVar.s;
            long j2 = j == Long.MIN_VALUE ? 0L : jCurrentTimeMillis - j;
            wb wbVar = aamVar.m.o;
            if (aamVar.r == null) {
                aamVar.r = new Rect();
            }
            wbVar.aK(aamVar.b.a, aamVar.r);
            int i = 0;
            if (wbVar.ae()) {
                int i2 = (int) (aamVar.g + aamVar.e);
                int paddingLeft = (i2 - aamVar.r.left) - aamVar.m.getPaddingLeft();
                float f = aamVar.e;
                iO = ((f >= 0.0f || paddingLeft >= 0) && (f <= 0.0f || (paddingLeft = ((i2 + aamVar.b.a.getWidth()) + aamVar.r.right) - (aamVar.m.getWidth() - aamVar.m.getPaddingRight())) <= 0)) ? 0 : paddingLeft;
            }
            if (wbVar.af()) {
                int i3 = (int) (aamVar.h + aamVar.f);
                iO2 = (i3 - aamVar.r.top) - aamVar.m.getPaddingTop();
                float f2 = aamVar.f;
                if ((f2 >= 0.0f || iO2 >= 0) && (f2 <= 0.0f || (iO2 = ((i3 + aamVar.b.a.getHeight()) + aamVar.r.bottom) - (aamVar.m.getHeight() - aamVar.m.getPaddingBottom())) <= 0)) {
                    iO2 = 0;
                }
            }
            if (iO != 0) {
                aag aagVar = aamVar.j;
                RecyclerView recyclerView = aamVar.m;
                int width = aamVar.b.a.getWidth();
                aamVar.m.getWidth();
                iO = aagVar.o(recyclerView, width, iO, j2);
            }
            int i4 = iO;
            if (iO2 != 0) {
                aag aagVar2 = aamVar.j;
                RecyclerView recyclerView2 = aamVar.m;
                int height = aamVar.b.a.getHeight();
                aamVar.m.getHeight();
                iO2 = aagVar2.o(recyclerView2, height, iO2, j2);
            }
            if (i4 != 0) {
                i = i4;
            } else if (iO2 == 0) {
                aamVar.s = Long.MIN_VALUE;
                return;
            }
            if (aamVar.s == Long.MIN_VALUE) {
                aamVar.s = jCurrentTimeMillis;
            }
            aamVar.m.scrollBy(i, iO2);
            wv wvVar = aamVar.b;
            if (wvVar != null) {
                aamVar.i(wvVar);
            }
            aamVar.m.removeCallbacks(aamVar.n);
            RecyclerView recyclerView3 = aamVar.m;
            int[] iArr = ley.a;
            recyclerView3.postOnAnimation(this);
        }
    }
}
