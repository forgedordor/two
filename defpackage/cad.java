package defpackage;

import android.graphics.Rect;
import android.media.MediaCodec;
import android.util.Range;
import android.util.Size;
import androidx.camera.video.internal.compat.quirk.HdrRepeatingRequestFailureQuirk;
import androidx.camera.video.internal.compat.quirk.SizeCannotEncodeVideoQuirk;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class cad extends bdr {
    public static final /* synthetic */ int h = 0;
    bjz a;
    bzj b;
    bmd c;
    ListenableFuture d;
    public bdp e;
    public boolean f;
    int g;
    private btv i;
    private bug t;
    private Rect u;
    private int v;
    private cac w;
    private bme x;
    private final bll y;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        cay cayVar = cab.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cad(cay cayVar) {
        super(cayVar);
        this.b = bzj.a;
        this.c = new bmd();
        this.d = null;
        this.g = 3;
        this.f = false;
        Map map = Collections.EMPTY_MAP;
        this.y = new bzv(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final bxh Y() {
        return (bxh) ab(a().a(), null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final bzl Z(azd azdVar, int i) {
        return a().f(azdVar, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static cgt aa(cgs cgsVar, cbg cbgVar, bxh bxhVar, azv azvVar) {
        cgt cgtVarA = cgsVar.a(((cdf) cdk.c(bxhVar, azvVar, cbgVar)).a);
        if (cgtVarA != null) {
            return che.j(cgtVarA, cbgVar != null ? cbgVar.f().k() : null);
        }
        bbs.f("VideoCapture", "Can't find videoEncoderInfo");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Object ab(blm blmVar, Object obj) {
        ListenableFuture listenableFutureB = blmVar.b();
        if (!listenableFutureB.isDone()) {
            return obj;
        }
        try {
            return listenableFutureB.get();
        } catch (InterruptedException | ExecutionException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void ac(Set set, int i, int i2, Size size, cgt cgtVar) {
        if (i > size.getWidth() || i2 > size.getHeight()) {
            return;
        }
        try {
            set.add(new Size(i, ((Integer) cgtVar.e(i).clamp(Integer.valueOf(i2))).intValue()));
        } catch (IllegalArgumentException e) {
            bbs.g("VideoCapture", a.g(i, "No supportedHeights for width: "), e);
        }
        try {
            set.add(new Size(((Integer) cgtVar.g(i2).clamp(Integer.valueOf(i))).intValue(), i2));
        } catch (IllegalArgumentException e2) {
            bbs.g("VideoCapture", a.g(i2, "No supportedWidths for height: "), e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean ad(biu biuVar, cay cayVar, Rect rect, Size size, azv azvVar) {
        if (this.p != null) {
            return true;
        }
        if (biuVar.H()) {
            Boolean bool = (Boolean) blz.c(cayVar, cay.c, false);
            bool.getClass();
            if (bool.booleanValue()) {
                return true;
            }
        }
        if (biuVar.H() && (bru.a(ccu.a) || bru.a(biuVar.f().h()))) {
            return true;
        }
        HdrRepeatingRequestFailureQuirk hdrRepeatingRequestFailureQuirk = (HdrRepeatingRequestFailureQuirk) ccu.a(HdrRepeatingRequestFailureQuirk.class);
        if (biuVar.H() && hdrRepeatingRequestFailureQuirk != null) {
            azv azvVar2 = azv.b;
            if (HdrRepeatingRequestFailureQuirk.a() && azvVar != azvVar2) {
                return true;
            }
        }
        return size.getWidth() != rect.width() || size.getHeight() != rect.height() || af(biuVar) || ae();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean ae() {
        return this.b.b() != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean af(biu biuVar) {
        return biuVar.H() && U(biuVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int s(boolean z, int i, int i2, Range range) {
        int i3 = i % i2;
        if (i3 != 0) {
            i = z ? i - i3 : i + (i2 - i3);
        }
        return ((Integer) range.clamp(Integer.valueOf(i))).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int t(int i, int i2, Range range) {
        return s(true, i, i2, range);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int u(int i, int i2, Range range) {
        return s(false, i, i2, range);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int v(biu biuVar) {
        boolean zU = U(biuVar);
        int iB = B(biuVar, zU);
        if (!ae()) {
            return iB;
        }
        bdn bdnVarB = this.b.b();
        bdnVarB.getClass();
        ayu ayuVar = (ayu) bdnVarB;
        boolean z = ayuVar.f;
        int i = ayuVar.b;
        if (zU != z) {
            i = -i;
        }
        return boy.b(iB - i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v8 */
    private final bmd w(final cay cayVar, bms bmsVar) {
        boolean z;
        boolean z2;
        Rect rectF;
        Size size;
        bug bugVar;
        final boolean z3;
        final cad cadVar = this;
        box.b();
        final biu biuVarF = cadVar.F();
        lcg.i(biuVarF);
        Size sizeD = bmsVar.d();
        Runnable runnable = new Runnable() { // from class: bzn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.L();
            }
        };
        Range rangeB = bmsVar.b();
        if (Objects.equals(rangeB, bms.h)) {
            rangeB = cab.b;
        }
        Range range = rangeB;
        bxh bxhVarY = cadVar.Y();
        bxhVarY.getClass();
        bzl bzlVarZ = cadVar.Z(biuVarF.c(), bmsVar.a());
        azv azvVarE = bmsVar.e();
        cgt cgtVarAa = aa(cayVar.H(), bzlVarZ.b(sizeD, azvVarE), bxhVarY, azvVarE);
        cadVar.v = cadVar.v(biuVarF);
        final Rect rect = cadVar.n;
        if (rect == null) {
            rect = new Rect(0, 0, sizeD.getWidth(), sizeD.getHeight());
        }
        if (cgtVarAa == null || cgtVarAa.i(rect.width(), rect.height())) {
            z = false;
            z2 = true;
        } else {
            z2 = true;
            bbs.a("VideoCapture", String.format("Adjust cropRect %s by width/height alignment %d/%d and supported widths %s / supported heights %s", boy.l(rect), Integer.valueOf(cgtVarAa.b()), Integer.valueOf(cgtVarAa.a()), cgtVarAa.f(), cgtVarAa.d()));
            cgt cgnVar = (!(cgtVarAa.f().contains((Range) Integer.valueOf(rect.width())) && cgtVarAa.d().contains((Range) Integer.valueOf(rect.height()))) && cgtVarAa.d().contains((Range) Integer.valueOf(rect.width())) && cgtVarAa.f().contains((Range) Integer.valueOf(rect.height()))) ? new cgn(cgtVarAa) : cgtVarAa;
            int iB = cgnVar.b();
            int iA = cgnVar.a();
            Range rangeF = cgnVar.f();
            Range rangeD = cgnVar.d();
            int iT = t(rect.width(), iB, rangeF);
            int iU = u(rect.width(), iB, rangeF);
            int iT2 = t(rect.height(), iA, rangeD);
            int iU2 = u(rect.height(), iA, rangeD);
            HashSet hashSet = new HashSet();
            ac(hashSet, iT, iT2, sizeD, cgnVar);
            ac(hashSet, iT, iU2, sizeD, cgnVar);
            ac(hashSet, iU, iT2, sizeD, cgnVar);
            ac(hashSet, iU, iU2, sizeD, cgnVar);
            if (hashSet.isEmpty()) {
                bbs.f("VideoCapture", "Can't find valid cropped size");
            } else {
                ArrayList arrayList = new ArrayList(hashSet);
                arrayList.toString();
                bbs.a("VideoCapture", "candidatesList = ".concat(arrayList.toString()));
                Collections.sort(arrayList, new Comparator() { // from class: bzs
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        Size size2 = (Size) obj;
                        Size size3 = (Size) obj2;
                        int i = cad.h;
                        int width = size2.getWidth();
                        Rect rect2 = rect;
                        return (Math.abs(width - rect2.width()) + Math.abs(size2.getHeight() - rect2.height())) - (Math.abs(size3.getWidth() - rect2.width()) + Math.abs(size3.getHeight() - rect2.height()));
                    }
                });
                arrayList.toString();
                bbs.a("VideoCapture", "sorted candidatesList = ".concat(arrayList.toString()));
                Size size2 = (Size) arrayList.get(0);
                int width = size2.getWidth();
                int height = size2.getHeight();
                if (width == rect.width() && height == rect.height()) {
                    bbs.a("VideoCapture", "No need to adjust cropRect because crop size is valid.");
                } else {
                    lcg.c(width % 2 == 0 && height % 2 == 0 && width <= sizeD.getWidth() && height <= sizeD.getHeight());
                    Rect rect2 = new Rect(rect);
                    if (width != rect.width()) {
                        rect2.left = Math.max(0, rect.centerX() - (width / 2));
                        rect2.right = rect2.left + width;
                        if (rect2.right > sizeD.getWidth()) {
                            rect2.right = sizeD.getWidth();
                            rect2.left = rect2.right - width;
                        }
                    }
                    if (height != rect.height()) {
                        rect2.top = Math.max(0, rect.centerY() - (height / 2));
                        rect2.bottom = rect2.top + height;
                        if (rect2.bottom > sizeD.getHeight()) {
                            rect2.bottom = sizeD.getHeight();
                            rect2.top = rect2.bottom - height;
                        }
                    }
                    z = false;
                    bbs.a("VideoCapture", String.format("Adjust cropRect from %s to %s", boy.l(rect), boy.l(rect2)));
                    rect = rect2;
                }
            }
            z = false;
        }
        int i = cadVar.v;
        if (cadVar.ae()) {
            bdn bdnVarB = cadVar.b.b();
            lcg.i(bdnVarB);
            rectF = boy.f(boy.h(((ayu) bdnVarB).a, i));
        } else {
            rectF = rect;
        }
        cadVar.u = rectF;
        if (!cadVar.ae() || rectF.equals(rect)) {
            size = sizeD;
        } else {
            float fHeight = rectF.height() / rect.height();
            size = new Size((int) Math.ceil(sizeD.getWidth() * fHeight), (int) Math.ceil(sizeD.getHeight() * fHeight));
        }
        boolean z4 = z2;
        if (cadVar.ae()) {
            cadVar.f = z4;
        }
        Rect rect3 = cadVar.u;
        int i2 = cadVar.v;
        boolean zAd = cadVar.ad(biuVarF, cayVar, rect3, sizeD, azvVarE);
        ?? r12 = i2;
        if (((SizeCannotEncodeVideoQuirk) ccu.a(SizeCannotEncodeVideoQuirk.class)) != null) {
            if (z4 != zAd) {
                r12 = z;
            }
            Size sizeK = boy.k(boy.i(rect3), r12);
            if ((SizeCannotEncodeVideoQuirk.a() ? new HashSet(Collections.singletonList(new Size(720, 1280))) : Collections.EMPTY_SET).contains(sizeK)) {
                int iA2 = cgtVarAa != null ? cgtVarAa.a() / 2 : 8;
                Rect rect4 = new Rect(rect3);
                if (rect3.width() == sizeK.getHeight()) {
                    rect4.left += iA2;
                    rect4.right -= iA2;
                } else {
                    rect4.top += iA2;
                    rect4.bottom -= iA2;
                }
                rect3 = rect4;
            }
        }
        cadVar.u = rect3;
        if (cadVar.ad(biuVarF, cayVar, rect3, sizeD, azvVarE)) {
            bbs.a("VideoCapture", "Surface processing is enabled.");
            biu biuVarF2 = cadVar.F();
            biuVarF2.getClass();
            ayy ayyVar = cadVar.p;
            bugVar = new bug(biuVarF2, ayyVar != null ? new buj(ayyVar) : bsy.a(azvVarE));
        } else {
            bugVar = null;
        }
        cadVar.t = bugVar;
        boolean z5 = (biuVarF.H() && cadVar.t == null) ? z : z4;
        final int iX = (cadVar.t == null && biuVarF.H()) ? z4 : biuVarF.f().x();
        bbs.a("VideoCapture", "camera timebase = " + ((Object) bmy.a(biuVarF.f().x())) + ", processing timebase = " + ((Object) bmy.a(iX)));
        bmr bmrVarG = bmsVar.g();
        bmrVarG.d(size);
        bmrVarG.b(range);
        bms bmsVarA = bmrVarG.a();
        lcg.c(cadVar.i == null ? z4 : z);
        btv btvVar = new btv(2, 34, bmsVarA, cadVar.o, biuVarF.H(), cadVar.u, cadVar.v, cadVar.x(), cadVar.af(biuVarF));
        cadVar.i = btvVar;
        btvVar.e(runnable);
        if (cadVar.t != null) {
            buy buyVarI = buy.i(cadVar.i);
            final btv btvVar2 = (btv) cadVar.t.a(new bsh(cadVar.i, Collections.singletonList(buyVarI))).get(buyVarI);
            btvVar2.getClass();
            z3 = z5;
            cadVar = this;
            btvVar2.e(new Runnable() { // from class: bzo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    biu biuVar = biuVarF;
                    cad cadVar2 = this.a;
                    if (biuVar == cadVar2.F()) {
                        boolean z6 = z3;
                        int i3 = iX;
                        cay cayVar2 = cayVar;
                        cadVar2.e = btvVar2.a(biuVar);
                        cayVar2.D().D(cadVar2.e, i3, z6);
                        cadVar2.m();
                    }
                }
            });
            cadVar.e = btvVar2.a(biuVarF);
            final bjz bjzVarC = cadVar.i.c();
            cadVar.a = bjzVarC;
            bjzVarC.c().b(new Runnable() { // from class: bzp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    bjz bjzVar = bjzVarC;
                    cad cadVar2 = this.a;
                    if (bjzVar == cadVar2.a) {
                        cadVar2.c();
                    }
                }
            }, bpn.a());
        } else {
            z3 = z5;
            bdp bdpVarA = cadVar.i.a(biuVarF);
            cadVar.e = bdpVarA;
            cadVar.a = bdpVarA.j;
        }
        cayVar.D().D(cadVar.e, iX, z3);
        cadVar.m();
        cadVar.a.n = MediaCodec.class;
        bmd bmdVarA = bmd.a(cayVar, bmsVar.d());
        bmdVarA.h = bmsVar.a();
        cadVar.J(bmdVarA, bmsVar);
        bmdVarA.u(bnf.b(cayVar));
        bme bmeVar = cadVar.x;
        if (bmeVar != null) {
            bmeVar.b();
        }
        bme bmeVar2 = new bme(new bmf() { // from class: bzq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.bmf
            public final void a(bml bmlVar) {
                this.a.h();
            }
        });
        cadVar.x = bmeVar2;
        bmdVarA.f = bmeVar2;
        if (bmsVar.f() != null) {
            bmdVarA.h(bmsVar.f());
        }
        return bmdVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bdr
    public final void N() {
        bbs.a("VideoCapture", "VideoCapture#onStateAttached: cameraID = ".concat(H()));
        bms bmsVar = this.m;
        if (bmsVar == null || this.e != null) {
            return;
        }
        this.b = (bzj) ab(a().b(), bzj.a);
        bmd bmdVarW = w((cay) this.l, bmsVar);
        this.c = bmdVarW;
        b(bmdVarW, this.b, bmsVar);
        R(bzm.a(this.c.b()));
        K();
        a().b().c(bpn.a(), this.y);
        cac cacVar = this.w;
        if (cacVar != null) {
            cacVar.c();
        }
        this.w = new cac(E());
        a().c().c(bpn.a(), this.w);
        r(2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cap a() {
        return ((cay) this.l).D();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bdr
    public final Set ag() {
        HashSet hashSet = new HashSet();
        hashSet.add(2);
        return hashSet;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void b(final bmd bmdVar, bzj bzjVar, bms bmsVar) {
        bjz bjzVar;
        int iA = bzjVar.a();
        boolean z = bzjVar.c() == 1;
        boolean z2 = iA == -1;
        if (z2 && z) {
            throw new IllegalStateException("Unexpected stream state, stream is error but active");
        }
        bmdVar.a.clear();
        bmdVar.b.i();
        azv azvVarE = bmsVar.e();
        if (!z2 && (bjzVar = this.a) != null) {
            if (z) {
                bmdVar.n(bjzVar, azvVarE, -1);
            } else {
                bmdVar.j(bjzVar, azvVarE);
            }
        }
        ListenableFuture listenableFuture = this.d;
        if (listenableFuture != null && listenableFuture.cancel(false)) {
            bbs.a("VideoCapture", "A newer surface update is requested. Previous surface update cancelled.");
        }
        ListenableFuture listenableFutureA = kol.a(new koi() { // from class: bzt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.koi
            public final Object a(kog kogVar) {
                Integer numValueOf = Integer.valueOf(kogVar.hashCode());
                final bmd bmdVar2 = bmdVar;
                bmdVar2.o("androidx.camera.video.VideoCapture.streamUpdate", numValueOf);
                final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                final bzx bzxVar = new bzx(atomicBoolean, kogVar, bmdVar2);
                kogVar.a(new Runnable() { // from class: bzr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i = cad.h;
                        lcg.d(box.d(), "Surface update cancellation should only occur on main thread.");
                        atomicBoolean.set(true);
                        bmdVar2.p(bzxVar);
                    }
                }, bpc.a());
                bmdVar2.k(bzxVar);
                return String.format("%s[0x%x]", "androidx.camera.video.VideoCapture.streamUpdate", Integer.valueOf(kogVar.hashCode()));
            }
        });
        this.d = listenableFutureA;
        bqk.i(listenableFutureA, new bzy(this, listenableFutureA, z), bpn.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        box.b();
        bme bmeVar = this.x;
        if (bmeVar != null) {
            bmeVar.b();
            this.x = null;
        }
        bjz bjzVar = this.a;
        if (bjzVar != null) {
            bjzVar.d();
            this.a = null;
        }
        bug bugVar = this.t;
        if (bugVar != null) {
            bugVar.c();
            this.t = null;
        }
        btv btvVar = this.i;
        if (btvVar != null) {
            btvVar.g();
            this.i = null;
        }
        this.u = null;
        this.e = null;
        this.b = bzj.a;
        this.v = 0;
        this.f = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bdr
    public final bms d(bjq bjqVar) {
        this.c.h(bjqVar);
        R(bzm.a(this.c.b()));
        bms bmsVar = this.m;
        bmsVar.getClass();
        bmr bmrVarG = bmsVar.g();
        ((bhn) bmrVarG).b = bjqVar;
        return bmrVarG.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bdr
    public final bnh e(bjq bjqVar) {
        return bzz.a(bjqVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bdr
    public final bni f(boolean z, bnm bnmVar) {
        cay cayVar = cab.a;
        bjq bjqVarA = bnmVar.a(bnf.g(cayVar), 1);
        if (z) {
            bjqVarA = bjn.a(bjqVarA, cayVar);
        }
        if (bjqVarA == null) {
            return null;
        }
        return bzz.a(bjqVarA).c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0152  */
    @Override // defpackage.bdr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final bni g(bir birVar, bnh bnhVar) {
        cay cayVar;
        bjo bjoVar;
        bxh bxhVar;
        azv azvVar;
        ArrayList<bxo> arrayList;
        azv azvVar2;
        LinkedHashMap linkedHashMap;
        cbg cbgVarB;
        bxh bxhVar2;
        cgt cgtVarAa;
        Iterator it;
        Map.Entry entry;
        azv azvVar3;
        bxh bxhVarY = Y();
        if (bxhVarY == null) {
            throw new IllegalArgumentException("MediaSpec can't be null");
        }
        bxs bxsVar = ((bwz) bxhVarY.c()).a;
        cay cayVar2 = (cay) bnhVar.c();
        bjo bjoVar2 = bku.O;
        if (blz.g(cayVar2, bjoVar2)) {
            lcg.b(bxsVar == cax.f, "Custom ordered resolutions and QualitySelector can't both be set");
        } else {
            azv azvVarG = this.l.u() ? this.l.g() : cab.c;
            Range range = bms.h;
            int i = !range.equals(bnf.d(cayVar2, range)) ? 1 : 0;
            Range rangeC = bnf.c(cayVar2, range);
            rangeC.getClass();
            Range rangeD = bnf.d(cayVar2, range);
            rangeD.getClass();
            if (!range.equals(rangeC) && !range.equals(rangeD)) {
                throw new IllegalArgumentException("Can't set both targetFrameRate and targetHighSpeedFrameRate");
            }
            Range range2 = rangeC;
            if (true != range.equals(rangeD)) {
                range2 = rangeD;
            }
            bzl bzlVarZ = Z(birVar, i);
            bbs.a("VideoCapture", "Update custom order resolutions: requestedDynamicRange = " + azvVarG + ", sessionType = " + i + ", targetFrameRate = " + range2);
            List listD = bzlVarZ.d(azvVarG);
            java.util.Objects.toString(listD);
            bbs.a("VideoCapture", "supportedQualities = ".concat(listD.toString()));
            if (listD.isEmpty() && i == 1) {
                throw new IllegalArgumentException("No supported quality on the device for high-speed capture.");
            }
            if (listD.isEmpty()) {
                bbs.f("VideoCapture", "Can't find any supported quality on the device.");
            } else {
                if (listD.isEmpty()) {
                    bbs.f("QualitySelector", "No supported quality on the device.");
                    arrayList = new ArrayList();
                    bxhVar = bxhVarY;
                    cayVar = cayVar2;
                    bjoVar = bjoVar2;
                    azvVar = azvVarG;
                } else {
                    java.util.Objects.toString(listD);
                    bbs.a("QualitySelector", "supportedQualities = ".concat(listD.toString()));
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    Iterator it2 = bxsVar.a.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            cayVar = cayVar2;
                            break;
                        }
                        bxo bxoVar = (bxo) it2.next();
                        cayVar = cayVar2;
                        if (bxoVar == bxo.g) {
                            linkedHashSet.addAll(listD);
                            break;
                        }
                        if (bxoVar == bxo.f) {
                            ArrayList arrayList2 = new ArrayList(listD);
                            Collections.reverse(arrayList2);
                            linkedHashSet.addAll(arrayList2);
                            break;
                        }
                        if (listD.contains(bxoVar)) {
                            linkedHashSet.add(bxoVar);
                        } else {
                            java.util.Objects.toString(bxoVar);
                            bbs.f("QualitySelector", "quality is not supported and will be ignored: ".concat(String.valueOf(bxoVar)));
                        }
                        cayVar2 = cayVar;
                    }
                    if (!listD.isEmpty() && !linkedHashSet.containsAll(listD)) {
                        bxc bxcVar = bxsVar.b;
                        java.util.Objects.toString(bxcVar);
                        bbs.a("QualitySelector", "Select quality by fallbackStrategy = ".concat(bxcVar.toString()));
                        if (bxcVar != bxc.c) {
                            lcg.d(true, "Currently only support type RuleStrategy");
                            bxo bxoVar2 = bxo.b;
                            ArrayList arrayList3 = new ArrayList(bxo.i);
                            bwn bwnVar = (bwn) bxcVar;
                            bxo bxoVar3 = bwnVar.a;
                            bjoVar = bjoVar2;
                            bxhVar = bxhVarY;
                            if (bxoVar3 == bxo.g) {
                                bxoVar3 = (bxo) arrayList3.get(0);
                            } else if (bxoVar3 == bxo.f) {
                                bxoVar3 = (bxo) arrayList3.get(arrayList3.size() - 1);
                            }
                            int iIndexOf = arrayList3.indexOf(bxoVar3);
                            lcg.c(iIndexOf != -1);
                            ArrayList arrayList4 = new ArrayList();
                            int i2 = iIndexOf - 1;
                            while (i2 >= 0) {
                                int i3 = i2;
                                bxo bxoVar4 = (bxo) arrayList3.get(i2);
                                if (listD.contains(bxoVar4)) {
                                    arrayList4.add(bxoVar4);
                                }
                                i2 = i3 - 1;
                            }
                            ArrayList arrayList5 = new ArrayList();
                            azvVar = azvVarG;
                            for (int i4 = iIndexOf + 1; i4 < arrayList3.size(); i4++) {
                                bxo bxoVar5 = (bxo) arrayList3.get(i4);
                                if (listD.contains(bxoVar5)) {
                                    arrayList5.add(bxoVar5);
                                }
                            }
                            bbs.a("QualitySelector", "sizeSortedQualities = " + arrayList3 + ", fallback quality = " + bxoVar3 + ", largerQualities = " + arrayList4 + ", smallerQualities = " + arrayList5);
                            int i5 = bwnVar.b;
                            if (i5 != 0) {
                                if (i5 == 1) {
                                    linkedHashSet.addAll(arrayList4);
                                    linkedHashSet.addAll(arrayList5);
                                } else if (i5 == 2) {
                                    linkedHashSet.addAll(arrayList4);
                                } else if (i5 != 3) {
                                    linkedHashSet.addAll(arrayList5);
                                } else {
                                    linkedHashSet.addAll(arrayList5);
                                    linkedHashSet.addAll(arrayList4);
                                }
                            }
                        } else {
                            bxhVar = bxhVarY;
                            bjoVar = bjoVar2;
                            azvVar = azvVarG;
                        }
                        arrayList = new ArrayList(linkedHashSet);
                    }
                }
                bbs.a("VideoCapture", a.i(bxsVar, arrayList, "Found selectedQualities ", " by "));
                if (i == 1) {
                    lcg.b(!range2.equals(range), "Frame rate is not specified for high-speed recording");
                    ArrayList arrayList6 = new ArrayList();
                    for (bxo bxoVar6 : arrayList) {
                        azv azvVar4 = azvVar;
                        Iterator it3 = bzlVarZ.e(bxoVar6, azvVar4).iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                bbs.a("VideoCapture", a.j(range2, bxoVar6, "Quality ", " with frame rate: ", " is not supported for high-speed session"));
                                break;
                            }
                            if (((Range) it3.next()).equals(range2)) {
                                arrayList6.add(bxoVar6);
                                break;
                            }
                        }
                        azvVar = azvVar4;
                    }
                    azvVar2 = azvVar;
                    bbs.a("VideoCapture", a.h(arrayList6, "selectedQualities ", " after filtering by supported high-speed frame rates"));
                    arrayList = arrayList6;
                } else {
                    azvVar2 = azvVar;
                }
                if (arrayList.isEmpty()) {
                    throw new IllegalArgumentException("Unable to find selected quality");
                }
                cgs cgsVarH = cayVar.H();
                int i6 = ((bwz) bxhVar.c()).d;
                HashMap map = new HashMap();
                for (bxo bxoVar7 : bzlVarZ.d(azvVar2)) {
                    cbg cbgVarC = bzlVarZ.c(bxoVar7, azvVar2);
                    cbgVarC.getClass();
                    map.put(bxoVar7, cbgVarC.f().k());
                }
                bxr bxrVar = new bxr(i == 1 ? birVar.n(range2) : birVar.o(y()), map);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (bxo bxoVar8 : arrayList) {
                    List listA = bxrVar.a(bxoVar8, i6);
                    linkedHashMap2.put(bxoVar8, listA != null ? new ArrayList(listA) : new ArrayList(0));
                }
                if (linkedHashMap2.isEmpty()) {
                    linkedHashMap = new LinkedHashMap();
                } else {
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    Iterator it4 = linkedHashMap2.entrySet().iterator();
                    while (it4.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it4.next();
                        ArrayList arrayList7 = new ArrayList((Collection) entry2.getValue());
                        Iterator it5 = arrayList7.iterator();
                        while (it5.hasNext()) {
                            Size size = (Size) it5.next();
                            if (!map.containsValue(size) && (cbgVarB = bzlVarZ.b(size, azvVar2)) != null) {
                                if (azvVar2.b()) {
                                    bxhVar2 = bxhVar;
                                    cgtVarAa = aa(cgsVarH, cbgVarB, bxhVar2, azvVar2);
                                } else {
                                    bxhVar2 = bxhVar;
                                    int i7 = Integer.MIN_VALUE;
                                    cgt cgtVar = null;
                                    for (bki bkiVar : cbgVarB.d()) {
                                        HashMap map2 = map;
                                        if (cgx.a(bkiVar, azvVar2)) {
                                            int iF = bkiVar.f();
                                            it = it4;
                                            Map map3 = cgx.d;
                                            entry = entry2;
                                            Integer numValueOf = Integer.valueOf(iF);
                                            lcg.a(map3.containsKey(numValueOf));
                                            Integer num = (Integer) map3.get(numValueOf);
                                            num.getClass();
                                            int iIntValue = num.intValue();
                                            int iA = bkiVar.a();
                                            Map map4 = cgx.c;
                                            azvVar3 = azvVar2;
                                            Integer numValueOf2 = Integer.valueOf(iA);
                                            lcg.a(map4.containsKey(numValueOf2));
                                            Integer num2 = (Integer) map4.get(numValueOf2);
                                            num2.getClass();
                                            cgt cgtVarAa2 = aa(cgsVarH, cbgVarB, bxhVar2, new azv(iIntValue, num2.intValue()));
                                            if (cgtVarAa2 != null) {
                                                int iIntValue2 = ((Integer) cgtVarAa2.f().getUpper()).intValue();
                                                int iIntValue3 = ((Integer) cgtVarAa2.d().getUpper()).intValue();
                                                Size size2 = bsd.a;
                                                int i8 = iIntValue2 * iIntValue3;
                                                if (i8 > i7) {
                                                    cgtVar = cgtVarAa2;
                                                    i7 = i8;
                                                }
                                            }
                                        } else {
                                            it = it4;
                                            entry = entry2;
                                            azvVar3 = azvVar2;
                                        }
                                        map = map2;
                                        it4 = it;
                                        entry2 = entry;
                                        azvVar2 = azvVar3;
                                    }
                                    cgtVarAa = cgtVar;
                                }
                                HashMap map5 = map;
                                Iterator it6 = it4;
                                Map.Entry entry3 = entry2;
                                azv azvVar5 = azvVar2;
                                if (cgtVarAa != null && !cgtVarAa.i(size.getWidth(), size.getHeight())) {
                                    it5.remove();
                                }
                                map = map5;
                                it4 = it6;
                                entry2 = entry3;
                                azvVar2 = azvVar5;
                                bxhVar = bxhVar2;
                            }
                        }
                        HashMap map6 = map;
                        Iterator it7 = it4;
                        azv azvVar6 = azvVar2;
                        bxh bxhVar3 = bxhVar;
                        Map.Entry entry4 = entry2;
                        if (!arrayList7.isEmpty()) {
                            linkedHashMap3.put((bxo) entry4.getKey(), arrayList7);
                        }
                        bxhVar = bxhVar3;
                        map = map6;
                        it4 = it7;
                        azvVar2 = azvVar6;
                    }
                    linkedHashMap = linkedHashMap3;
                }
                ArrayList arrayList8 = new ArrayList();
                Iterator it8 = linkedHashMap.values().iterator();
                while (it8.hasNext()) {
                    arrayList8.addAll((List) it8.next());
                }
                arrayList8.toString();
                bbs.a("VideoCapture", "Set custom ordered resolutions = ".concat(arrayList8.toString()));
                bnhVar.f().c(bjoVar, arrayList8);
            }
        }
        return bnhVar.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void h() {
        if (F() == null) {
            return;
        }
        c();
        cay cayVar = (cay) this.l;
        bms bmsVar = this.m;
        lcg.i(bmsVar);
        bmd bmdVarW = w(cayVar, bmsVar);
        this.c = bmdVarW;
        b(bmdVarW, this.b, this.m);
        R(bzm.a(this.c.b()));
        L();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bdr
    public final void l(Rect rect) {
        this.n = rect;
        m();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m() {
        biu biuVarF = F();
        btv btvVar = this.i;
        if (biuVarF == null || btvVar == null) {
            return;
        }
        int iV = v(biuVarF);
        this.v = iV;
        btvVar.k(iV, x());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bdr
    protected final void p(bms bmsVar, bms bmsVar2) {
        bbs.a("VideoCapture", a.i(null, bmsVar, "onSuggestedStreamSpecUpdated: primaryStreamSpec = ", ", secondaryStreamSpec "));
        List listG = bks.g((cay) this.l);
        if (listG == null || listG.contains(bmsVar.d())) {
            return;
        }
        bbs.f("VideoCapture", "suggested resolution " + bmsVar.d() + " is not in custom ordered resolutions " + listG);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bdr
    public final void q() {
        bbs.a("VideoCapture", "VideoCapture#onStateDetached");
        lcg.d(box.d(), "VideoCapture can only be detached on the main thread.");
        if (this.w != null) {
            a().c().d(this.w);
            this.w.c();
            this.w = null;
        }
        r(3);
        a().b().d(this.y);
        ListenableFuture listenableFuture = this.d;
        if (listenableFuture != null && listenableFuture.cancel(false)) {
            bbs.a("VideoCapture", "VideoCapture is detached from the camera. Surface update cancelled.");
        }
        c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void r(int i) {
        if (i != this.g) {
            this.g = i;
            a().C(i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "VideoCapture:".concat(I());
    }
}
