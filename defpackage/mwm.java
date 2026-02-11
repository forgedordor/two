package defpackage;

import android.media.metrics.PlaybackMetrics;
import android.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mwm implements mwv {
    private static final Random d = new Random();
    public mwu c;
    private String g;
    public final mck a = new mck();
    public final mcj b = new mcj();
    private final HashMap e = new HashMap();
    private mcl f = mcl.a;
    private long h = -1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String b() {
        byte[] bArr = new byte[12];
        d.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final mwl i(int i, nen nenVar) {
        long j;
        HashMap map = this.e;
        long j2 = Long.MAX_VALUE;
        mwl mwlVar = null;
        for (mwl mwlVar2 : map.values()) {
            if (mwlVar2.c == -1 && i == mwlVar2.b && nenVar != null) {
                long jA = mwlVar2.g.a();
                long j3 = nenVar.d;
                if (j3 >= jA) {
                    mwlVar2.c = j3;
                }
            }
            if (nenVar != null) {
                nen nenVar2 = mwlVar2.d;
                if (nenVar2 != null) {
                    j = -1;
                    if (nenVar.d != nenVar2.d || nenVar.b != nenVar2.b || nenVar.c != nenVar2.c) {
                    }
                } else if (!nenVar.b() && nenVar.d == mwlVar2.c) {
                    j = -1;
                }
            } else if (i == mwlVar2.b) {
                j = -1;
            }
            long j4 = mwlVar2.c;
            if (j4 == j || j4 < j2) {
                mwlVar = mwlVar2;
                j2 = j4;
            } else if (j4 == j2) {
                String str = mgb.a;
                if (mwlVar.d != null && mwlVar2.d != null) {
                    mwlVar = mwlVar2;
                }
            }
        }
        if (mwlVar != null) {
            return mwlVar;
        }
        String strB = b();
        mwl mwlVar3 = new mwl(this, strB, i, nenVar);
        map.put(strB, mwlVar3);
        return mwlVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void j(mwl mwlVar) {
        long j = mwlVar.c;
        if (j != -1) {
            this.h = j;
        }
        this.g = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void k(mtv mtvVar) {
        nen nenVar;
        if (mtvVar.b.q()) {
            String str = this.g;
            if (str != null) {
                mwl mwlVar = (mwl) this.e.get(str);
                mee.f(mwlVar);
                j(mwlVar);
                return;
            }
            return;
        }
        mwl mwlVar2 = (mwl) this.e.get(this.g);
        int i = mtvVar.c;
        nen nenVar2 = mtvVar.d;
        this.g = i(i, nenVar2).a;
        f(mtvVar);
        if (nenVar2 == null || !nenVar2.b()) {
            return;
        }
        if (mwlVar2 != null) {
            if (mwlVar2.c == nenVar2.d && (nenVar = mwlVar2.d) != null) {
                if (nenVar.b == nenVar2.b && nenVar.c == nenVar2.c) {
                    return;
                }
            }
        }
        i(i, new nen(nenVar2.a, nenVar2.d));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long a() {
        mwl mwlVar = (mwl) this.e.get(this.g);
        if (mwlVar != null) {
            long j = mwlVar.c;
            if (j != -1) {
                return j;
            }
        }
        return this.h + 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mwv
    public final synchronized String c() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mwv
    public final synchronized String d(mcl mclVar, nen nenVar) {
        return i(mclVar.o(nenVar.a, this.b).c, nenVar).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mwv
    public final synchronized void e(mtv mtvVar) {
        mwu mwuVar;
        String str = this.g;
        if (str != null) {
            mwl mwlVar = (mwl) this.e.get(str);
            mee.f(mwlVar);
            j(mwlVar);
        }
        Iterator it = this.e.values().iterator();
        while (it.hasNext()) {
            mwl mwlVar2 = (mwl) it.next();
            it.remove();
            if (mwlVar2.e && (mwuVar = this.c) != null) {
                mwuVar.l(mtvVar, mwlVar2.a);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mwv
    public final synchronized void f(mtv mtvVar) {
        mwl mwlVar;
        mee.f(this.c);
        mcl mclVar = mtvVar.b;
        if (!mclVar.q()) {
            nen nenVar = mtvVar.d;
            if (nenVar != null) {
                if (nenVar.d >= a() && ((mwlVar = (mwl) this.e.get(this.g)) == null || mwlVar.c != -1 || mwlVar.b == mtvVar.c)) {
                }
            }
            int i = mtvVar.c;
            mwl mwlVarI = i(i, nenVar);
            if (this.g == null) {
                this.g = mwlVarI.a;
            }
            if (nenVar != null && nenVar.b()) {
                Object obj = nenVar.a;
                long j = nenVar.d;
                int i2 = nenVar.b;
                mwl mwlVarI2 = i(i, new nen(obj, j, i2));
                if (!mwlVarI2.e) {
                    mwlVarI2.e = true;
                    mcj mcjVar = this.b;
                    mclVar.o(obj, mcjVar);
                    mcjVar.h(i2);
                    Math.max(0L, mgb.B(0L) + mcjVar.f());
                }
            }
            if (!mwlVarI.e) {
                mwlVarI.e = true;
            }
            String str = mwlVarI.a;
            if (str.equals(this.g) && !mwlVarI.f) {
                mwlVarI.f = true;
                mwu mwuVar = this.c;
                if (nenVar == null || !nenVar.b()) {
                    ((mwt) mwuVar).j();
                    ((mwt) mwuVar).b = str;
                    ((mwt) mwuVar).c = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.6.1");
                    ((mwt) mwuVar).k(mclVar, nenVar);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mwv
    public final synchronized void g(mtv mtvVar, int i) {
        mee.f(this.c);
        Iterator it = this.e.values().iterator();
        while (it.hasNext()) {
            mwl mwlVar = (mwl) it.next();
            if (mwlVar.a(mtvVar)) {
                it.remove();
                if (mwlVar.e) {
                    String str = mwlVar.a;
                    boolean zEquals = str.equals(this.g);
                    if (i == 0) {
                        if (zEquals) {
                            boolean z = mwlVar.f;
                            j(mwlVar);
                        }
                        this.c.l(mtvVar, str);
                    } else {
                        if (zEquals) {
                            j(mwlVar);
                        }
                        this.c.l(mtvVar, str);
                    }
                }
            }
        }
        k(mtvVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0016 A[SYNTHETIC] */
    @Override // defpackage.mwv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void h(mtv mtvVar) {
        nen nenVar;
        mee.f(this.c);
        mcl mclVar = this.f;
        this.f = mtvVar.b;
        Iterator it = this.e.values().iterator();
        while (it.hasNext()) {
            mwl mwlVar = (mwl) it.next();
            mcl mclVar2 = this.f;
            int i = mwlVar.b;
            if (i < mclVar.c()) {
                mwm mwmVar = mwlVar.g;
                mck mckVar = mwmVar.a;
                mclVar.p(i, mckVar);
                for (int i2 = mckVar.n; i2 <= mckVar.o; i2++) {
                    int iA = mclVar2.a(mclVar.f(i2));
                    if (iA != -1) {
                        i = mclVar2.n(iA, mwmVar.b).c;
                        break;
                    }
                }
                i = -1;
            } else if (i >= mclVar2.c()) {
                i = -1;
            }
            mwlVar.b = i;
            if (i == -1 || ((nenVar = mwlVar.d) != null && mclVar2.a(nenVar.a) == -1)) {
                it.remove();
                if (!mwlVar.e) {
                }
            } else if (mwlVar.a(mtvVar)) {
                it.remove();
                if (!mwlVar.e) {
                    String str = mwlVar.a;
                    if (str.equals(this.g)) {
                        j(mwlVar);
                    }
                    this.c.l(mtvVar, str);
                }
            }
        }
        k(mtvVar);
    }
}
