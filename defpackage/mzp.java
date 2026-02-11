package defpackage;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes.dex */
final class mzp implements nad {
    public final List a;
    public final nav b;
    public final UUID c;
    public final mzn d;
    public int e;
    public byte[] f;
    public nau g;
    public final mzw h;
    public final naz i;
    private final boolean j = true;
    private final boolean k;
    private final HashMap l;
    private final mep m;
    private final mwx n;
    private final Looper o;
    private int p;
    private HandlerThread q;
    private mzl r;
    private mir s;
    private nac t;
    private byte[] u;
    private nat v;
    private final mzy w;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public mzp(UUID uuid, nav navVar, mzw mzwVar, mzy mzyVar, List list, boolean z, boolean z2, byte[] bArr, HashMap map, naz nazVar, Looper looper, mwx mwxVar) {
        this.c = uuid;
        this.h = mzwVar;
        this.w = mzyVar;
        this.b = navVar;
        this.k = z2;
        if (bArr != null) {
            this.u = bArr;
            this.a = null;
        } else {
            mee.f(list);
            this.a = DesugarCollections.unmodifiableList(list);
        }
        this.l = map;
        this.i = nazVar;
        this.m = new mep();
        this.n = mwxVar;
        this.e = 2;
        this.o = looper;
        this.d = new mzn(this, looper);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void p(meo meoVar) {
        Set set;
        mep mepVar = this.m;
        synchronized (mepVar.a) {
            set = mepVar.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            meoVar.a((nak) it.next());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void q(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || naq.a(th)) {
            this.h.b(this);
        } else {
            g(th, true != z ? 2 : 1);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void r(byte[] bArr, int i, boolean z) {
        try {
            this.v = this.b.c(bArr, this.a, i, this.l);
            mzl mzlVar = this.r;
            String str = mgb.a;
            nat natVar = this.v;
            mee.f(natVar);
            mzlVar.a(2, natVar, z);
        } catch (Exception | NoSuchMethodError e) {
            q(e, true);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean s() {
        try {
            this.b.i(this.f, this.u);
            return true;
        } catch (Exception | NoSuchMethodError e) {
            g(e, 1);
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nad
    public final int a() {
        k();
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nad
    public final mir b() {
        k();
        return this.s;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nad
    public final nac c() {
        k();
        if (this.e == 1) {
            return this.t;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nad
    public final UUID d() {
        k();
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nad
    public final void e(nak nakVar) {
        k();
        int i = this.p;
        if (i < 0) {
            mff.c("DefaultDrmSession", a.g(i, "Session reference count less than zero: "));
            this.p = 0;
        }
        if (nakVar != null) {
            mep mepVar = this.m;
            synchronized (mepVar.a) {
                ArrayList arrayList = new ArrayList(mepVar.d);
                arrayList.add(nakVar);
                mepVar.d = DesugarCollections.unmodifiableList(arrayList);
                Map map = mepVar.b;
                Integer num = (Integer) map.get(nakVar);
                if (num == null) {
                    HashSet hashSet = new HashSet(mepVar.c);
                    hashSet.add(nakVar);
                    mepVar.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                map.put(nakVar, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
            }
        }
        int i2 = this.p + 1;
        this.p = i2;
        if (i2 == 1) {
            mee.c(this.e == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.q = handlerThread;
            handlerThread.start();
            this.r = new mzl(this, this.q.getLooper());
            if (m()) {
                f(true);
            }
        } else if (nakVar != null && l() && this.m.a(nakVar) == 1) {
            nakVar.c(this.e);
        }
        mzz mzzVar = this.w.a;
        mzzVar.e.remove(this);
        Handler handler = mzzVar.j;
        mee.f(handler);
        handler.removeCallbacksAndMessages(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(boolean z) {
        long jMin;
        if (this.k) {
            return;
        }
        byte[] bArr = this.f;
        String str = mgb.a;
        if (this.u == null) {
            r(bArr, 1, z);
            return;
        }
        if (this.e == 4 || s()) {
            if (maf.d.equals(this.c)) {
                k();
                byte[] bArr2 = this.f;
                Map mapE = bArr2 == null ? null : this.b.e(bArr2);
                Pair pair = mapE != null ? new Pair(Long.valueOf(nbd.a(mapE, "LicenseDurationRemaining")), Long.valueOf(nbd.a(mapE, "PlaybackDurationRemaining"))) : null;
                mee.f(pair);
                jMin = Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
            } else {
                jMin = Long.MAX_VALUE;
            }
            if (jMin <= 60) {
                mff.b("DefaultDrmSession", a.u(jMin, "Offline license has expired or will expire soon. Remaining seconds: "));
                r(bArr, 2, z);
            } else {
                this.e = 4;
                p(new meo() { // from class: mzk
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.meo
                    public final void a(Object obj) {
                        ((nak) obj).b();
                    }
                });
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(final Throwable th, int i) {
        int iK;
        if (th instanceof MediaDrm.MediaDrmStateException) {
            iK = mgb.k(mgb.l(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else if (!(th instanceof MediaDrmResetException)) {
            if ((th instanceof NotProvisionedException) || naq.a(th)) {
                iK = 6002;
            } else if (th instanceof DeniedByServerException) {
                iK = 6007;
            } else if (th instanceof nbc) {
                iK = 6001;
            } else if (th instanceof mzs) {
                iK = 6003;
            } else if (th instanceof nba) {
                iK = 6008;
            } else if (i == 1) {
                iK = 6006;
            } else if (i == 2) {
                iK = 6004;
            }
        }
        this.t = new nac(th, iK);
        mff.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            p(new meo() { // from class: mzj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.meo
                public final void a(Object obj) {
                    ((nak) obj).d((Exception) th);
                }
            });
        } else {
            if (!(th instanceof Error)) {
                throw new IllegalStateException("Unexpected Throwable subclass", th);
            }
            if (!naq.b(th) && !naq.a(th)) {
                throw ((Error) th);
            }
        }
        if (this.e != 4) {
            this.e = 1;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(Object obj, Object obj2) {
        if (obj == this.v && l()) {
            this.v = null;
            if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                q((Throwable) obj2, false);
                return;
            }
            try {
                byte[] bArrM = this.b.m(this.f, (byte[]) obj2);
                if (this.u != null && bArrM != null && bArrM.length != 0) {
                    this.u = bArrM;
                }
                this.e = 4;
                p(new meo() { // from class: mzi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.meo
                    public final void a(Object obj3) {
                        ((nak) obj3).a();
                    }
                });
            } catch (Exception | NoSuchMethodError e) {
                q(e, true);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void i() {
        this.g = this.b.d();
        mzl mzlVar = this.r;
        String str = mgb.a;
        nau nauVar = this.g;
        mee.f(nauVar);
        mzlVar.a(1, nauVar, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nad
    public final void j(nak nakVar) {
        k();
        int i = this.p;
        if (i <= 0) {
            mff.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.p = i2;
        if (i2 == 0) {
            this.e = 0;
            mzn mznVar = this.d;
            String str = mgb.a;
            mznVar.removeCallbacksAndMessages(null);
            this.r.b();
            this.r = null;
            this.q.quit();
            this.q = null;
            this.s = null;
            this.t = null;
            this.v = null;
            this.g = null;
            byte[] bArr = this.f;
            if (bArr != null) {
                this.b.f(bArr);
                this.f = null;
            }
        }
        if (nakVar != null) {
            mep mepVar = this.m;
            synchronized (mepVar.a) {
                Map map = mepVar.b;
                Integer num = (Integer) map.get(nakVar);
                if (num != null) {
                    ArrayList arrayList = new ArrayList(mepVar.d);
                    arrayList.remove(nakVar);
                    mepVar.d = DesugarCollections.unmodifiableList(arrayList);
                    if (num.intValue() == 1) {
                        map.remove(nakVar);
                        HashSet hashSet = new HashSet(mepVar.c);
                        hashSet.remove(nakVar);
                        mepVar.c = DesugarCollections.unmodifiableSet(hashSet);
                    } else {
                        map.put(nakVar, Integer.valueOf(num.intValue() - 1));
                    }
                }
            }
            if (this.m.a(nakVar) == 0) {
                nakVar.e();
            }
        }
        mzy mzyVar = this.w;
        int i3 = this.p;
        if (i3 == 1) {
            mzz mzzVar = mzyVar.a;
            if (mzzVar.f > 0) {
                mzzVar.e.add(this);
                Handler handler = mzzVar.j;
                mee.f(handler);
                handler.postAtTime(new Runnable() { // from class: mzx
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.j(null);
                    }
                }, this, SystemClock.uptimeMillis() + mzzVar.b);
            }
        } else if (i3 == 0) {
            mzz mzzVar2 = mzyVar.a;
            mzzVar2.c.remove(this);
            if (mzzVar2.g == this) {
                mzzVar2.g = null;
            }
            if (mzzVar2.h == this) {
                mzzVar2.h = null;
            }
            mzw mzwVar = mzzVar2.a;
            Set set = mzwVar.a;
            set.remove(this);
            if (mzwVar.b == this) {
                mzwVar.b = null;
                if (!set.isEmpty()) {
                    mzwVar.b = (mzp) set.iterator().next();
                    mzwVar.b.i();
                }
            }
            Handler handler2 = mzzVar2.j;
            mee.f(handler2);
            handler2.removeCallbacksAndMessages(this);
            mzzVar2.e.remove(this);
        }
        mzyVar.a.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k() {
        Looper looper = this.o;
        if (Thread.currentThread() != looper.getThread()) {
            mff.g("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean l() {
        int i = this.e;
        return i == 3 || i == 4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m() {
        if (l()) {
            return true;
        }
        try {
            nav navVar = this.b;
            byte[] bArrL = navVar.l();
            this.f = bArrL;
            navVar.j(bArrL, this.n);
            this.s = navVar.b(this.f);
            this.e = 3;
            p(new meo() { // from class: mzh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.meo
                public final void a(Object obj) {
                    ((nak) obj).c(3);
                }
            });
            mee.f(this.f);
            return true;
        } catch (NotProvisionedException unused) {
            this.h.b(this);
            return false;
        } catch (Exception e) {
            e = e;
            if (naq.a(e)) {
                g(e, 1);
                return false;
            }
            this.h.b(this);
            return false;
        } catch (NoSuchMethodError e2) {
            e = e2;
            if (naq.a(e)) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nad
    public final boolean n() {
        k();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nad
    public final boolean o(String str) {
        k();
        byte[] bArr = this.f;
        mee.g(bArr);
        return this.b.k(bArr, str);
    }
}
