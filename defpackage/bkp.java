package defpackage;

import android.util.Range;
import android.util.Size;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bkp implements bni, bku, bre {
    public static final bjo a = new bhd("camerax.core.imageCapture.captureMode", Integer.TYPE, null);
    public static final bjo b = new bhd("camerax.core.imageCapture.flashMode", Integer.TYPE, null);
    public static final bjo c = new bhd("camerax.core.imageCapture.captureBundle", bji.class, null);
    public static final bjo d = new bhd("camerax.core.imageCapture.bufferFormat", Integer.class, null);
    public static final bjo e = new bhd("camerax.core.imageCapture.outputFormat", Integer.class, null);
    public static final bjo f;
    public static final bjo g;
    public static final bjo h;
    public static final bjo i;
    public static final bjo j;
    public static final bjo k;
    public static final bjo l;
    private final blo C;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        new bhd("camerax.core.imageCapture.maxCaptureStages", Integer.class, null);
        f = new bhd("camerax.core.imageCapture.imageReaderProxyProvider", bbn.class, null);
        g = new bhd("camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE, null);
        h = new bhd("camerax.core.imageCapture.flashType", Integer.TYPE, null);
        i = new bhd("camerax.core.imageCapture.jpegCompressionQuality", Integer.TYPE, null);
        j = new bhd("camerax.core.imageCapture.screenFlash", bbd.class, null);
        k = new bhd("camerax.core.useCase.postviewResolutionSelector", bvc.class, null);
        l = new bhd("camerax.core.useCase.isPostviewEnabled", Boolean.class, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bkp(blo bloVar) {
        this.C = bloVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bni
    public final /* synthetic */ boolean A() {
        return bnf.l(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bku
    public final /* synthetic */ int B() {
        return bks.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bku
    public final /* synthetic */ int C(int i2) {
        return bks.b(this, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int D() {
        return ((Integer) blz.b(this, a)).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bku
    public final /* synthetic */ bvc E() {
        return bks.c(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bku
    public final /* synthetic */ boolean F() {
        return bks.e(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bku
    public final /* synthetic */ int G() {
        return bks.f(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bku
    public final /* synthetic */ List I() {
        return bks.g(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bku
    public final /* synthetic */ Size J() {
        return bks.h(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bku
    public final /* synthetic */ Size K() {
        return bks.i(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bku
    public final /* synthetic */ int L() {
        return bks.j(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bku
    public final /* synthetic */ bvc M() {
        return bks.k(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bku
    public final /* synthetic */ List N() {
        return bks.l(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bku
    public final /* synthetic */ Size O() {
        return bks.m(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bkr
    public final int a() {
        return ((Integer) blz.b(this, D)).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bni
    public final /* synthetic */ int b() {
        return bnf.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bkr
    public final /* synthetic */ int c() {
        return bkq.b(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bni
    public final /* synthetic */ int d() {
        return bnf.b(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bni
    public final /* synthetic */ Range e(Range range) {
        return bnf.c(this, range);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bni
    public final /* synthetic */ Range f(Range range) {
        return bnf.d(this, range);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bkr
    public final /* synthetic */ azv g() {
        return bkq.c(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bni
    public final /* synthetic */ bgj h() {
        return bnf.e(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bjq
    public final /* synthetic */ bjp i(bjo bjoVar) {
        return blz.a(this, bjoVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bma
    public final bjq j() {
        return this.C;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bni
    public final /* synthetic */ bml k() {
        return bnf.f(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bni
    public final /* synthetic */ bnk l() {
        return bnf.g(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bma, defpackage.bjq
    public final /* synthetic */ Object m(bjo bjoVar) {
        return blz.b(this, bjoVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bma, defpackage.bjq
    public final /* synthetic */ Object n(bjo bjoVar, Object obj) {
        return blz.c(this, bjoVar, obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bjq
    public final /* synthetic */ Object o(bjo bjoVar, bjp bjpVar) {
        return blz.d(this, bjoVar, bjpVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.brm
    public final /* synthetic */ String p() {
        return brl.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.brm
    public final /* synthetic */ String q(String str) {
        return brl.b(this, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bjq
    public final /* synthetic */ Set r(bjo bjoVar) {
        return blz.e(this, bjoVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bma, defpackage.bjq
    public final /* synthetic */ Set s() {
        return blz.f(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bma, defpackage.bjq
    public final /* synthetic */ boolean t(bjo bjoVar) {
        return blz.g(this, bjoVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bkr
    public final /* synthetic */ boolean u() {
        return bkq.d(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bjq
    public final /* synthetic */ void v(ayf ayfVar) {
        blz.h(this, ayfVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bni
    public final /* synthetic */ bml w() {
        return bnf.h(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bni
    public final /* synthetic */ bmg x() {
        return bnf.i(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bni
    public final /* synthetic */ int y() {
        return bnf.j(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bni
    public final /* synthetic */ boolean z() {
        return bnf.k(this);
    }
}
