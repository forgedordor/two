package defpackage;

import android.os.Trace;
import android.support.v7.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ty implements Runnable {
    public static final ThreadLocal a = new ThreadLocal();
    static final Comparator b = new tv();
    long d;
    public long e;
    public final ArrayList c = new ArrayList();
    private final ArrayList f = new ArrayList();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final wv b(RecyclerView recyclerView, int i, long j) {
        int iB = recyclerView.h.b();
        for (int i2 = 0; i2 < iB; i2++) {
            wv wvVarK = RecyclerView.k(recyclerView.h.e(i2));
            if (wvVarK.c == i && !wvVarK.t()) {
                return null;
            }
        }
        wj wjVar = recyclerView.e;
        if (j == Long.MAX_VALUE) {
            try {
                if (lak.a()) {
                    Trace.beginSection("RV Prefetch forced - needed next frame");
                }
            } finally {
                recyclerView.X(false);
                Trace.endSection();
            }
        }
        recyclerView.V();
        wv wvVarQ = wjVar.q(i, j);
        if (wvVarQ != null) {
            if (!wvVarQ.s() || wvVarQ.t()) {
                wjVar.d(wvVarQ, false);
            } else {
                wjVar.l(wvVarQ.a);
            }
        }
        return wvVarQ;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.r && this.d == 0) {
            this.d = RecyclerView.aH();
            recyclerView.post(this);
        }
        tw twVar = recyclerView.M;
        twVar.a = i;
        twVar.b = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015e  */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [boolean, int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws Throwable {
        tx txVar;
        RecyclerView recyclerView;
        ?? r9;
        WeakReference weakReference;
        tx txVar2;
        long j = 0;
        try {
            Trace.beginSection("RV Prefetch");
            ArrayList arrayList = this.c;
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                long jMax = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    try {
                        RecyclerView recyclerView2 = (RecyclerView) arrayList.get(i2);
                        if (recyclerView2.getWindowVisibility() == 0) {
                            jMax = Math.max(recyclerView2.getDrawingTime(), jMax);
                        }
                    } catch (Throwable th) {
                        th = th;
                        this.d = j;
                        throw th;
                    }
                }
                if (jMax != 0) {
                    long nanos = TimeUnit.MILLISECONDS.toNanos(jMax) + this.e;
                    int size2 = arrayList.size();
                    int i3 = 0;
                    for (int i4 = 0; i4 < size2; i4++) {
                        RecyclerView recyclerView3 = (RecyclerView) arrayList.get(i4);
                        if (recyclerView3.getWindowVisibility() == 0) {
                            recyclerView3.M.c(recyclerView3, false);
                            i3 += recyclerView3.M.d;
                        }
                    }
                    ArrayList arrayList2 = this.f;
                    arrayList2.ensureCapacity(i3);
                    int i5 = 0;
                    int i6 = 0;
                    while (i5 < size2) {
                        RecyclerView recyclerView4 = (RecyclerView) arrayList.get(i5);
                        if (recyclerView4.getWindowVisibility() == 0) {
                            tw twVar = recyclerView4.M;
                            int iAbs = Math.abs(twVar.a) + Math.abs(twVar.b);
                            int i7 = i;
                            while (true) {
                                int i8 = twVar.d;
                                if (i7 < i8 + i8) {
                                    if (i6 >= arrayList2.size()) {
                                        txVar2 = new tx();
                                        arrayList2.add(txVar2);
                                    } else {
                                        txVar2 = (tx) arrayList2.get(i6);
                                    }
                                    int[] iArr = twVar.c;
                                    int i9 = iArr[i7 + 1];
                                    txVar2.a = i9 <= iAbs;
                                    txVar2.b = iAbs;
                                    txVar2.c = i9;
                                    txVar2.d = recyclerView4;
                                    txVar2.e = iArr[i7];
                                    i6++;
                                    i7 += 2;
                                }
                            }
                        }
                        i5++;
                        i = 0;
                    }
                    Collections.sort(arrayList2, b);
                    for (int i10 = 0; i10 < arrayList2.size() && (recyclerView = (txVar = (tx) arrayList2.get(i10)).d) != null; i10++) {
                        wv wvVarB = b(recyclerView, txVar.e, true != txVar.a ? nanos : Long.MAX_VALUE);
                        if (wvVarB == null || (weakReference = wvVarB.b) == null || !wvVarB.s() || wvVarB.t()) {
                            r9 = 0;
                        } else {
                            RecyclerView recyclerView5 = (RecyclerView) weakReference.get();
                            if (recyclerView5 == null) {
                                r9 = 0;
                            } else {
                                if (recyclerView5.y && recyclerView5.h.b() != 0) {
                                    recyclerView5.ac();
                                }
                                tw twVar2 = recyclerView5.M;
                                twVar2.c(recyclerView5, true);
                                if (twVar2.d != 0) {
                                    try {
                                        Trace.beginSection(nanos == Long.MAX_VALUE ? "RV Nested Prefetch" : "RV Nested Prefetch forced - needed next frame");
                                        ws wsVar = recyclerView5.N;
                                        vo voVar = recyclerView5.n;
                                        wsVar.d = 1;
                                        wsVar.e = voVar.a();
                                        wsVar.g = false;
                                        wsVar.h = false;
                                        wsVar.i = false;
                                        int i11 = 0;
                                        while (true) {
                                            int i12 = twVar2.d;
                                            if (i11 >= i12 + i12) {
                                                break;
                                            }
                                            b(recyclerView5, twVar2.c[i11], nanos);
                                            i11 += 2;
                                        }
                                        Trace.endSection();
                                    } finally {
                                        Trace.endSection();
                                    }
                                }
                                r9 = 0;
                            }
                        }
                        txVar.a = r9;
                        txVar.b = r9;
                        txVar.c = r9;
                        txVar.d = null;
                        txVar.e = r9;
                    }
                    j = 0;
                }
            }
            this.d = j;
        } catch (Throwable th2) {
            th = th2;
            j = 0;
        }
    }
}
