package defpackage;

import android.graphics.Point;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pbv implements wf, pcl {
    public final pce a;
    public boolean b = false;
    private final pcw c;
    private final pbg d;
    private final pbu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pbv(pcw pcwVar, pbu pbuVar, pbg pbgVar, pce pceVar) {
        lcg.a(true);
        lcg.a(true);
        lcg.a(true);
        lcg.a(true);
        lcg.a(true);
        this.c = pcwVar;
        this.e = pbuVar;
        this.d = pbgVar;
        this.a = pceVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void a() {
        this.b = false;
        this.d.a();
        pce pceVar = this.a;
        synchronized (pceVar.c) {
            int i = pceVar.b;
            if (i == 0) {
                return;
            }
            int i2 = i - 1;
            pceVar.b = i2;
            if (i2 == 0) {
                pceVar.a();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    @Override // defpackage.wf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(RecyclerView recyclerView, MotionEvent motionEvent) {
        boolean z;
        int i;
        if (this.b) {
            pcw pcwVar = this.c;
            if (!pcwVar.j()) {
                Log.e("GestureSelectionHelper", "Internal state of GestureSelectionHelper out of sync w/ SelectionTracker (isRangeActive is false). Ignoring event and resetting state.");
                a();
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 1) {
                pbj pbjVar = (pbj) pcwVar;
                pcm pcmVar = pbjVar.a;
                Set set = pcmVar.a;
                Set set2 = pcmVar.b;
                set.addAll(set2);
                set2.clear();
                pbjVar.e();
                a();
                return;
            }
            if (actionMasked != 2) {
                return;
            }
            if (!this.b) {
                Log.e("GestureSelectionHelper", "Received event while not started.");
            }
            RecyclerView recyclerView2 = ((pbt) this.e).a;
            View viewAE = recyclerView2.o.aE(r1.as() - 1);
            int layoutDirection = recyclerView2.getLayoutDirection();
            int top = viewAE.getTop();
            int left = viewAE.getLeft();
            int right = viewAE.getRight();
            if (layoutDirection == 0) {
                if (motionEvent.getX() > right) {
                    if (motionEvent.getY() > top) {
                        z = true;
                    }
                }
                z = false;
            } else {
                if (motionEvent.getX() < left) {
                    if (motionEvent.getY() > top) {
                    }
                }
                z = false;
            }
            float height = recyclerView2.getHeight();
            float y = motionEvent.getY();
            if (y < 0.0f) {
                height = 0.0f;
            } else if (y <= height) {
                height = y;
            }
            int iA = z ? recyclerView2.n.a() - 1 : recyclerView2.c(recyclerView2.m(motionEvent.getX(), height));
            pbj pbjVar2 = (pbj) pcwVar;
            if (!pbjVar2.j()) {
                Log.e("DefaultSelectionTracker", "Ignoring attempt to extend unestablished range. Ignoring.");
            } else if (iA == -1) {
                Log.w("DefaultSelectionTracker", "Ignoring attempt to extend range to invalid position: -1");
            } else {
                pch pchVar = pbjVar2.e;
                lcg.b(iA != -1, "Position cannot be NO_POSITION.");
                int i2 = pchVar.b;
                if (i2 == -1 || i2 == (i = pchVar.a)) {
                    pchVar.b = -1;
                    lcg.b(true, "End has already been set.");
                    pchVar.b = iA;
                    int i3 = pchVar.a;
                    if (iA > i3) {
                        pchVar.a(i3 + 1, iA, true);
                    } else if (iA < i3) {
                        pchVar.a(iA, i3 - 1, true);
                    }
                } else {
                    lcg.b(true, "End must already be set.");
                    lcg.b(i != pchVar.b, "Beging and end point to same position.");
                    int i4 = pchVar.b;
                    if (i4 > i) {
                        if (iA < i4) {
                            if (iA < i) {
                                pchVar.a(i + 1, i4, false);
                                pchVar.a(iA, i - 1, true);
                            } else {
                                pchVar.a(iA + 1, i4, false);
                            }
                        } else if (iA > i4) {
                            pchVar.a(i4 + 1, iA, true);
                        }
                    } else if (i4 < i) {
                        if (iA > i4) {
                            if (iA > i) {
                                pchVar.a(i4, i - 1, false);
                                pchVar.a(i + 1, iA, true);
                            } else {
                                pchVar.a(i4, iA - 1, false);
                            }
                        } else if (iA < i4) {
                            pchVar.a(iA, i4 - 1, true);
                        }
                    }
                    pchVar.b = iA;
                }
                pbjVar2.e();
            }
            pbg pbgVar = this.d;
            Point point = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
            pdf pdfVar = (pdf) pbgVar;
            pdfVar.d = point;
            if (pdfVar.c == null) {
                pdfVar.c = point;
            }
            pdfVar.a.c(pdfVar.b);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pcl
    public final void g() {
        this.b = false;
        this.d.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wf
    public final boolean j(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.b) {
            d(recyclerView, motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 2) {
            return this.b;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pcl
    public final boolean k() {
        return this.b;
    }

    @Override // defpackage.wf
    public final void c(boolean z) {
    }
}
