package defpackage;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bbw implements bkw, baa {
    public final Object a;
    public final bhr b;
    public int c;
    public boolean d;
    bkv e;
    public final LongSparseArray f;
    private final bkv g;
    private final bkw h;
    private Executor i;
    private final LongSparseArray j;
    private int k;
    private final List l;
    private final List m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bbw(int i, int i2, int i3, int i4) {
        aym aymVar = new aym(ImageReader.newInstance(i, i2, i3, i4));
        this.a = new Object();
        this.b = new bbv(this);
        this.c = 0;
        this.g = new bkv() { // from class: bbt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.bkv
            public final void a(bkw bkwVar) {
                bbw bbwVar = this.a;
                synchronized (bbwVar.a) {
                    bbwVar.c++;
                }
                bbwVar.l(bkwVar);
            }
        };
        this.d = false;
        this.f = new LongSparseArray();
        this.j = new LongSparseArray();
        this.m = new ArrayList();
        this.h = aymVar;
        this.k = 0;
        this.l = new ArrayList(c());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bkw
    public final int a() {
        int iA;
        synchronized (this.a) {
            iA = this.h.a();
        }
        return iA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bkw
    public final int b() {
        int iB;
        synchronized (this.a) {
            iB = this.h.b();
        }
        return iB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bkw
    public final int c() {
        int iC;
        synchronized (this.a) {
            iC = this.h.c();
        }
        return iC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bkw
    public final int d() {
        int iD;
        synchronized (this.a) {
            iD = this.h.d();
        }
        return iD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bkw
    public final Surface e() {
        Surface surfaceE;
        synchronized (this.a) {
            surfaceE = this.h.e();
        }
        return surfaceE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bkw
    public final bbm f() {
        synchronized (this.a) {
            List list = this.l;
            if (list.isEmpty()) {
                return null;
            }
            if (this.k >= list.size()) {
                throw new IllegalStateException("Maximum image number reached.");
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size() - 1; i++) {
                if (!this.m.contains(list.get(i))) {
                    arrayList.add((bbm) list.get(i));
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((bbm) it.next()).close();
            }
            int size = list.size();
            this.k = size;
            bbm bbmVar = (bbm) list.get(size - 1);
            this.m.add(bbmVar);
            return bbmVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bkw
    public final bbm g() {
        synchronized (this.a) {
            List list = this.l;
            if (list.isEmpty()) {
                return null;
            }
            if (this.k >= list.size()) {
                throw new IllegalStateException("Maximum image number reached.");
            }
            int i = this.k;
            this.k = i + 1;
            bbm bbmVar = (bbm) list.get(i);
            this.m.add(bbmVar);
            return bbmVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bkw
    public final void h() {
        synchronized (this.a) {
            this.h.h();
            this.e = null;
            this.i = null;
            this.c = 0;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bkw
    public final void i() {
        synchronized (this.a) {
            if (this.d) {
                return;
            }
            List list = this.l;
            Iterator it = new ArrayList(list).iterator();
            while (it.hasNext()) {
                ((bbm) it.next()).close();
            }
            list.clear();
            this.h.i();
            this.d = true;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bkw
    public final void j(bkv bkvVar, Executor executor) {
        synchronized (this.a) {
            this.e = bkvVar;
            lcg.i(executor);
            this.i = executor;
            this.h.j(this.g, executor);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.baa
    public final void k(bbm bbmVar) {
        Object obj = this.a;
        synchronized (obj) {
            synchronized (obj) {
                List list = this.l;
                int iIndexOf = list.indexOf(bbmVar);
                if (iIndexOf >= 0) {
                    list.remove(iIndexOf);
                    int i = this.k;
                    if (iIndexOf <= i) {
                        this.k = i - 1;
                    }
                }
                this.m.remove(bbmVar);
                if (this.c > 0) {
                    l(this.h);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void l(bkw bkwVar) {
        bbm bbmVarG;
        synchronized (this.a) {
            if (this.d) {
                return;
            }
            int size = this.j.size() + this.l.size();
            if (size >= bkwVar.c()) {
                bbs.a("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                return;
            }
            do {
                try {
                    bbmVarG = bkwVar.g();
                    if (bbmVarG != null) {
                        this.c--;
                        this.j.put(bbmVarG.e().a(), bbmVarG);
                        m();
                        size++;
                    }
                } catch (IllegalStateException e) {
                    bbs.b("MetadataImageReader", "Failed to acquire next image.", e);
                    bbmVarG = null;
                }
                if (bbmVarG == null || this.c <= 0) {
                    break;
                }
            } while (size < bkwVar.c());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        if (r5 == null) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        if (r3 == null) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0055, code lost:
    
        r3.execute(new defpackage.bbu(r10, r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
    
        r5.a(r10);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m() {
        Executor executor;
        Object obj = this.a;
        synchronized (obj) {
            LongSparseArray longSparseArray = this.f;
            int size = longSparseArray.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                bbh bbhVar = (bbh) longSparseArray.valueAt(size);
                long jA = bbhVar.a();
                LongSparseArray longSparseArray2 = this.j;
                bbm bbmVar = (bbm) longSparseArray2.get(jA);
                if (bbmVar != null) {
                    longSparseArray2.remove(jA);
                    longSparseArray.removeAt(size);
                    final bkv bkvVar = null;
                    bcq bcqVar = new bcq(bbmVar, null, bbhVar);
                    synchronized (obj) {
                        List list = this.l;
                        if (list.size() < c()) {
                            bcqVar.g(this);
                            list.add(bcqVar);
                            bkvVar = this.e;
                            executor = this.i;
                        } else {
                            bbs.a("TAG", "Maximum image number reached.");
                            bcqVar.close();
                            executor = null;
                        }
                    }
                }
            }
            synchronized (obj) {
                LongSparseArray longSparseArray3 = this.j;
                if (longSparseArray3.size() != 0 && longSparseArray.size() != 0) {
                    long jKeyAt = longSparseArray3.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = longSparseArray.keyAt(0);
                    Long lValueOf2 = Long.valueOf(jKeyAt2);
                    lcg.a(!lValueOf2.equals(lValueOf));
                    lValueOf2.getClass();
                    lValueOf.getClass();
                    if (jKeyAt2 <= jKeyAt) {
                        int size2 = longSparseArray.size();
                        while (true) {
                            size2--;
                            if (size2 < 0) {
                                break;
                            }
                            long jKeyAt3 = longSparseArray.keyAt(size2);
                            lValueOf.getClass();
                            if (jKeyAt3 < jKeyAt) {
                                longSparseArray.removeAt(size2);
                            }
                        }
                    } else {
                        int size3 = longSparseArray3.size();
                        while (true) {
                            size3--;
                            if (size3 < 0) {
                                break;
                            }
                            long jKeyAt4 = longSparseArray3.keyAt(size3);
                            lValueOf2.getClass();
                            if (jKeyAt4 < jKeyAt2) {
                                ((bbm) longSparseArray3.valueAt(size3)).close();
                                longSparseArray3.removeAt(size3);
                            }
                        }
                    }
                }
            }
        }
    }
}
