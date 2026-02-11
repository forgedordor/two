package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.os.Build;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeoutException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mlb implements mda {
    public static final /* synthetic */ int n = 0;
    public final may b;
    public final boolean c;
    public final EGLDisplay d;
    public final mmp e;
    public final mou f;
    public final mcz g;
    public final mlx h;
    public final mem j;
    public final mno k;
    public volatile boolean l;
    public volatile boolean m;
    private final Context o;
    private final Executor p;
    private final boolean q;
    private mla r;
    private mla s;
    private boolean t;
    private final mag w;
    private final maj x;
    private volatile max y;
    private final List u = new ArrayList();
    private final Object v = new Object();
    public final List i = new ArrayList();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        mbp.b("media3.effect");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public mlb(Context context, may mayVar, boolean z, EGLDisplay eGLDisplay, mmp mmpVar, mou mouVar, mcz mczVar, Executor executor, mlx mlxVar, boolean z2, mag magVar, maj majVar, mno mnoVar) {
        this.o = context;
        this.b = mayVar;
        this.c = z;
        this.d = eGLDisplay;
        this.e = mmpVar;
        this.f = mouVar;
        this.g = mczVar;
        this.p = executor;
        this.q = z2;
        this.w = magVar;
        this.k = mnoVar;
        this.x = majVar;
        this.h = mlxVar;
        mem memVar = new mem();
        this.j = memVar;
        memVar.e();
        mkx mkxVar = new mkx(this, executor, mczVar, mnoVar);
        mlxVar.f.g();
        mlxVar.v = mkxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Pair k(may mayVar, EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext eGLContextA = mayVar.a(eGLDisplay, i, iArr);
        return Pair.create(eGLContextA, mayVar.c(eGLContextA, eGLDisplay));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mda
    public final int a() {
        mmp mmpVar = this.e;
        if (mmpVar.c()) {
            return mmpVar.a().d();
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mda
    public final Surface b() {
        SparseArray sparseArray = this.e.g;
        mee.c(mgb.U(sparseArray, 1));
        return ((mmo) sparseArray.get(1)).a.v();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mda
    public final void c() throws InterruptedException {
        mmp mmpVar = this.e;
        if (mmpVar.c()) {
            this.l = false;
            try {
                moj mojVarA = mmpVar.a();
                mojVarA.l();
                final mou mouVar = this.f;
                synchronized (mouVar.a) {
                    mouVar.c = true;
                    mouVar.b.clear();
                }
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                mouVar.h(new mot() { // from class: mor
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.mot
                    public final void a() {
                        mou mouVar2 = mouVar;
                        synchronized (mouVar2.a) {
                            mouVar2.c = false;
                        }
                        countDownLatch.countDown();
                    }
                }, false);
                countDownLatch.await();
                mojVarA.o();
                final CountDownLatch countDownLatch2 = new CountDownLatch(1);
                mojVarA.s(new mot() { // from class: mko
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.mot
                    public final void a() {
                        countDownLatch2.countDown();
                    }
                });
                mou mouVar2 = this.f;
                final mlx mlxVar = this.h;
                mouVar2.d(new mot() { // from class: mkp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.mot
                    public final void a() {
                        mlxVar.c();
                    }
                });
                countDownLatch2.await();
                mojVarA.s(null);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            m();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mda
    public final void d(int i, mau mauVar, List list, long j) {
        mau mauVar2;
        if (this.m) {
            return;
        }
        int i2 = mjr.a;
        float f = mauVar.B;
        if (f > 1.0f) {
            mat matVar = new mat(mauVar);
            matVar.t = (int) (mauVar.v * f);
            matVar.z = 1.0f;
            mauVar2 = new mau(matVar);
        } else if (f < 1.0f) {
            mat matVar2 = new mat(mauVar);
            matVar2.u = (int) (mauVar.w / f);
            matVar2.z = 1.0f;
            mauVar2 = new mau(matVar2);
        } else {
            mauVar2 = mauVar;
        }
        this.y = new max(mauVar2, j);
        try {
            this.j.a();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.p.execute(new Runnable() { // from class: mkl
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.g.b(mcw.a(e));
                }
            });
        }
        synchronized (this.v) {
            final mla mlaVar = new mla(i, mauVar, list, j);
            if (this.t) {
                this.s = mlaVar;
                this.j.f();
                this.e.b();
            } else {
                this.t = true;
                this.j.f();
                this.f.d(new mot() { // from class: mkn
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.mot
                    public final void a() throws mcw {
                        this.a.l(mlaVar, true);
                    }
                });
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mda
    public final void e() {
        this.m = true;
        try {
            this.f.c(new mot() { // from class: mkt
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.mot
                public final void a() {
                    mlb mlbVar = this.a;
                    try {
                        try {
                            mmp mmpVar = mlbVar.e;
                            int i = 0;
                            int i2 = 0;
                            while (true) {
                                SparseArray sparseArray = mmpVar.g;
                                if (i2 >= sparseArray.size()) {
                                    break;
                                }
                                mmo mmoVar = (mmo) sparseArray.get(sparseArray.keyAt(i2));
                                if (!mmoVar.e) {
                                    mmoVar.e = true;
                                    mmoVar.a.g();
                                    mlc mlcVar = mmoVar.b;
                                    if (mlcVar != null) {
                                        mlcVar.e();
                                    }
                                }
                                i2++;
                            }
                            while (true) {
                                List list = mlbVar.i;
                                if (i >= list.size()) {
                                    break;
                                }
                                ((mmk) list.get(i)).e();
                                i++;
                            }
                            mlbVar.h.e();
                        } catch (Exception e) {
                            mff.d("DefaultFrameProcessor", "Error releasing shader program", e);
                        }
                        if (mlbVar.c) {
                            try {
                                mlbVar.b.e(mlbVar.d);
                            } catch (meu e2) {
                                mff.d("DefaultFrameProcessor", "Error releasing GL objects", e2);
                            }
                        }
                    } catch (Throwable th) {
                        if (mlbVar.c) {
                            try {
                                mlbVar.b.e(mlbVar.d);
                            } catch (meu e3) {
                                mff.d("DefaultFrameProcessor", "Error releasing GL objects", e3);
                            }
                        }
                        throw th;
                    }
                }
            });
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mda
    public final void f(final long j) {
        mee.d(!this.q, "Calling this method is not allowed when renderFramesAutomatically is enabled");
        this.f.f(new mot() { // from class: mkr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.mot
            public final void a() {
                mlb mlbVar = this.a;
                mlx mlxVar = mlbVar.h;
                mlxVar.f.g();
                if (mlxVar.m != null) {
                    return;
                }
                mee.c(!mlxVar.n);
                Queue queue = mlxVar.i;
                if (queue.isEmpty()) {
                    return;
                }
                long j2 = j;
                may mayVar = mlbVar.b;
                mol molVar = (mol) queue.remove();
                mlxVar.a(mayVar, molVar.a, molVar.b, j2);
                if (queue.isEmpty() && mlxVar.o) {
                    mkx mkxVar = mlxVar.v;
                    mee.f(mkxVar);
                    mkxVar.b();
                    mlxVar.o = false;
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mda
    public final void g(final mch mchVar) throws ExecutionException, TimeoutException {
        final mlx mlxVar = this.h;
        try {
            mlxVar.f.b(new mot() { // from class: mlq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
                @Override // defpackage.mot
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void a() {
                    final mlx mlxVar2 = mlxVar;
                    if (mlxVar2.m != null) {
                        return;
                    }
                    mch mchVar2 = mchVar;
                    if (Objects.equals(mlxVar2.s, mchVar2)) {
                        return;
                    }
                    mch mchVar3 = mlxVar2.s;
                    boolean z = true;
                    if (mchVar3 != null) {
                        if (mchVar2 != null) {
                            if (!mchVar3.a.equals(mchVar2.a)) {
                                if (mlxVar2.u != null) {
                                    try {
                                        EGLDisplay eGLDisplay = mlxVar2.c;
                                        mev.t(eGLDisplay, mlxVar2.d, mlxVar2.e, 1, 1);
                                        mev.s(eGLDisplay, mlxVar2.u);
                                    } catch (meu e) {
                                        mlxVar2.g.execute(new Runnable() { // from class: mlu
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                mlxVar2.h.b(mcw.a(e));
                                            }
                                        });
                                    } finally {
                                        mlxVar2.u = null;
                                    }
                                }
                            }
                        }
                    }
                    mch mchVar4 = mlxVar2.s;
                    if (mchVar4 != null && mchVar2 != null) {
                        if (mchVar4.b == mchVar2.b && mchVar4.c == mchVar2.c && mchVar4.d == mchVar2.d) {
                            z = false;
                        }
                    }
                    mlxVar2.r = z;
                    mlxVar2.s = mchVar2;
                }
            });
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            mlxVar.g.execute(new Runnable() { // from class: mlr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    mlxVar.h.b(mcw.a(e));
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mda
    public final void h() {
        int i = mjr.a;
        mee.c(!this.l);
        this.l = true;
        if (this.m) {
            return;
        }
        this.e.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mda
    public final boolean i() {
        mee.c(!this.l);
        mee.h(this.y, "registerInputStream must be called before registering input frames");
        if (!this.j.d() || this.m) {
            return false;
        }
        this.e.a().n(this.y);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mda
    public final boolean j(Bitmap bitmap, men menVar) {
        mee.c(!this.l);
        boolean z = false;
        if (!this.j.d() || this.m) {
            return false;
        }
        if (mag.i(this.w)) {
            if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                z = true;
            }
            mee.b(z, "VideoFrameProcessor configured for HDR output, but either received SDR input, or is on an API level that doesn't support gainmaps. SDR to HDR tonemapping is not supported.");
        }
        max maxVar = this.y;
        mee.f(maxVar);
        this.e.a().j(bitmap, maxVar, menVar);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02de A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(final mla mlaVar, boolean z) throws mcw {
        int i;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        mka mkaVarO;
        String strGlGetString;
        mag magVar = mlaVar.b.E;
        mee.f(magVar);
        if (mag.i(magVar)) {
            mee.a(magVar.c == 6);
        }
        mag magVar2 = this.w;
        if (mag.i(magVar) || mag.i(magVar2)) {
            try {
                if (mev.f() != 3) {
                    throw new mcw("OpenGL ES 3.0 context support is required for HDR input or output.");
                }
            } catch (meu e) {
                throw mcw.a(e);
            }
        }
        mee.a(magVar.g());
        mee.a(magVar.e != 1);
        mee.a(magVar2.g());
        int i4 = magVar2.e;
        mee.a(i4 != 1);
        if (mag.i(magVar) != mag.i(magVar2)) {
            mee.a((magVar.c == 6 && magVar2.c != 6 && mag.i(magVar) && (i4 == 10 || i4 == 3)) || (magVar.equals(mag.b) && magVar2.c == 6 && mag.i(magVar2)));
        }
        if (z || !this.u.equals(mlaVar.c)) {
            List list = this.i;
            if (!list.isEmpty()) {
                for (int i5 = this.k == null ? 0 : 1; i5 < list.size(); i5++) {
                    ((mmk) list.get(i5)).e();
                }
                list.clear();
            }
            mno mnoVar = this.k;
            if (mnoVar != null) {
                list.add(mnoVar);
            }
            ekfw ekfwVar = new ekfw();
            List list2 = mlaVar.c;
            ekfwVar.j(list2);
            if (this.x != maj.a) {
                ekfwVar.h(new mjs(this.w));
            }
            Context context = this.o;
            ekgb ekgbVarG = ekfwVar.g();
            mag magVar3 = this.w;
            mlx mlxVar = this.h;
            ekfw ekfwVar2 = new ekfw();
            ekfw ekfwVar3 = new ekfw();
            ekfw ekfwVar4 = new ekfw();
            for (int i6 = 0; i6 < ((ekoe) ekgbVarG).c; i6++) {
                map mapVar = (map) ekgbVarG.get(i6);
                mee.b(mapVar instanceof mme, "DefaultVideoFrameProcessor only supports GlEffects");
                mme mmeVar = (mme) mapVar;
                if (mmeVar instanceof mmg) {
                    ekfwVar3.h((mmg) mmeVar);
                } else if (mmeVar instanceof mnp) {
                    ekfwVar4.h((mnp) mmeVar);
                } else {
                    boolean zI = mag.i(magVar3);
                    ekgb ekgbVarG2 = ekfwVar3.g();
                    ekgb ekgbVarG3 = ekfwVar4.g();
                    if (!ekgbVarG2.isEmpty() || !ekgbVarG3.isEmpty()) {
                        ekfwVar2.h(mka.m(context, ekgbVarG2, ekgbVarG3, zI));
                        ekfwVar3 = new ekfw();
                        ekfwVar4 = new ekfw();
                    }
                    ekfwVar2.h(mmeVar.b(context, zI));
                }
            }
            ekgb ekgbVarG4 = ekfwVar3.g();
            ekgb ekgbVarG5 = ekfwVar4.g();
            mlxVar.f.g();
            List list3 = mlxVar.a;
            list3.clear();
            list3.addAll(ekgbVarG4);
            List list4 = mlxVar.b;
            list4.clear();
            list4.addAll(ekgbVarG5);
            mlxVar.q = true;
            list.addAll(ekfwVar2.g());
            this.e.h = (mmk) ekis.i(list, mlxVar);
            may mayVar = this.b;
            mou mouVar = this.f;
            mcz mczVar = this.g;
            Executor executor = this.p;
            ArrayList arrayList = new ArrayList(list);
            arrayList.add(mlxVar);
            int i7 = 0;
            while (i7 < arrayList.size() - 1) {
                mmk mmkVar = (mmk) arrayList.get(i7);
                i7++;
                mmk mmkVar2 = (mmk) arrayList.get(i7);
                mjp mjpVar = new mjp(mayVar, mmkVar, mmkVar2, mouVar);
                mmkVar.i(mjpVar);
                mmkVar.g(executor, new mkq(mczVar));
                mmkVar2.h(mjpVar);
            }
            List list5 = this.u;
            list5.clear();
            list5.addAll(list2);
        }
        mmp mmpVar = this.e;
        int i8 = mlaVar.a;
        max maxVar = new max(mlaVar.b, mlaVar.d);
        mee.g(mmpVar.h);
        SparseArray sparseArray = mmpVar.g;
        mee.d(mgb.U(sparseArray, i8), a.g(i8, "Input type not registered: "));
        for (int i9 = 0; i9 < sparseArray.size(); i9++) {
            ((mmo) sparseArray.get(sparseArray.keyAt(i9))).a(false);
        }
        mmo mmoVar = (mmo) sparseArray.get(i8);
        mag magVar4 = maxVar.a.E;
        mee.f(magVar4);
        mag magVar5 = mmoVar.c;
        if (magVar5 == null || !magVar4.equals(magVar5)) {
            int i10 = 2;
            if (i8 == 2 || i8 == 3) {
                Context context2 = mmpVar.a;
                mag magVar6 = mmpVar.b;
                int i11 = magVar4.e;
                float[] fArr = mka.d;
                if (i11 != 2) {
                    i = i11;
                    i2 = i8;
                } else if (i8 == 2) {
                    i2 = 2;
                    i = 2;
                } else {
                    i2 = i8;
                    i = 2;
                    z2 = false;
                    mee.c(z2);
                    boolean zI2 = mag.i(magVar4);
                    if (i2 == 2) {
                        i3 = i2;
                    } else if (magVar6.c == 6) {
                        i3 = 2;
                        z3 = true;
                        met metVarL = mka.l(context2, (zI2 || z3) ? "shaders/vertex_shader_transformation_es3.glsl" : "shaders/vertex_shader_transformation_es2.glsl", !z3 ? "shaders/fragment_shader_transformation_ultra_hdr_es3.glsl" : zI2 ? "shaders/fragment_shader_transformation_hdr_internal_es3.glsl" : "shaders/fragment_shader_transformation_sdr_internal_es2.glsl");
                        if (!z3) {
                            mee.a(zI2 || i == 2 || i == 3);
                            metVarL.h("uInputColorTransfer", i);
                        }
                        if (zI2) {
                            metVarL.h("uApplyHdrToSdrToneMapping", magVar6.c != 6 ? 1 : 0);
                        }
                        int i12 = ekgb.d;
                        ekgb ekgbVarR = ekoe.a;
                        if (i3 != 2) {
                            ekgbVarR = ekgb.r(new mmt() { // from class: mjz
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.mme
                                public final /* bridge */ /* synthetic */ mmk b(Context context3, boolean z4) {
                                    return f(context3, z4);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.mme
                                public final /* synthetic */ boolean c(int i13, int i14) {
                                    return false;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.mmg
                                public final /* synthetic */ int d() {
                                    return 9729;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.mmg
                                public final /* synthetic */ mft e(int i13, int i14) {
                                    return new mft(i13, i14);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.mmg
                                public final /* synthetic */ mjg f(Context context3, boolean z4) {
                                    return mmf.a(this, context3, z4);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.mmt
                                public final Matrix g() {
                                    float[] fArr2 = mka.d;
                                    Matrix matrix = new Matrix();
                                    matrix.setScale(1.0f, -1.0f);
                                    return matrix;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.mmg
                                public final /* synthetic */ float[] h() {
                                    return mms.a(this);
                                }

                                @Override // defpackage.map
                                public final /* synthetic */ void a() {
                                }
                            });
                        } else {
                            i10 = i3;
                        }
                        int i13 = i10;
                        mkaVarO = mka.o(metVarL, magVar4, magVar6, ekgbVarR);
                        i8 = i13;
                    } else {
                        i3 = 2;
                    }
                    z3 = false;
                    if (zI2) {
                        met metVarL2 = mka.l(context2, (zI2 || z3) ? "shaders/vertex_shader_transformation_es3.glsl" : "shaders/vertex_shader_transformation_es2.glsl", !z3 ? "shaders/fragment_shader_transformation_ultra_hdr_es3.glsl" : zI2 ? "shaders/fragment_shader_transformation_hdr_internal_es3.glsl" : "shaders/fragment_shader_transformation_sdr_internal_es2.glsl");
                        if (!z3) {
                        }
                        if (zI2) {
                        }
                        int i122 = ekgb.d;
                        ekgb ekgbVarR2 = ekoe.a;
                        if (i3 != 2) {
                        }
                        int i132 = i10;
                        mkaVarO = mka.o(metVarL2, magVar4, magVar6, ekgbVarR2);
                        i8 = i132;
                    }
                }
                z2 = true;
                mee.c(z2);
                boolean zI22 = mag.i(magVar4);
                if (i2 == 2) {
                }
                z3 = false;
            } else {
                Context context3 = mmpVar.a;
                mag magVar7 = mmpVar.b;
                float[] fArr2 = mka.d;
                boolean zI3 = mag.i(magVar4);
                met metVarL3 = mka.l(context3, true != zI3 ? "shaders/vertex_shader_transformation_es2.glsl" : "shaders/vertex_shader_transformation_es3.glsl", true != zI3 ? "shaders/fragment_shader_transformation_sdr_external_es2.glsl" : "shaders/fragment_shader_transformation_external_yuv_es3.glsl");
                if (zI3) {
                    int[] iArr = mev.a;
                    if (Objects.equals(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT)) {
                        try {
                            EGLDisplay eGLDisplayH = mev.h();
                            EGLContext eGLContextG = mev.g(EGL14.EGL_NO_CONTEXT, eGLDisplayH, 2, mev.a);
                            mev.j(eGLContextG, eGLDisplayH);
                            strGlGetString = GLES20.glGetString(7939);
                            mev.r(eGLDisplayH, eGLContextG);
                        } catch (meu unused) {
                        }
                    } else {
                        strGlGetString = GLES20.glGetString(7939);
                    }
                    if (strGlGetString != null && strGlGetString.contains("GL_EXT_YUV_target")) {
                        metVarL3.g("uYuvToRgbColorTransform", magVar4.d == 1 ? mka.d : mka.e);
                        metVarL3.h("uInputColorTransfer", magVar4.e);
                        metVarL3.h("uApplyHdrToSdrToneMapping", magVar7.c != 6 ? 1 : 0);
                    }
                    throw new mcw("The EXT_YUV_target extension is required for HDR editing input.");
                }
                metVarL3.b = true;
                int i14 = ekgb.d;
                mkaVarO = mka.o(metVarL3, magVar4, magVar7, ekoe.a);
            }
            mkaVarO.g(mmpVar.f, mmpVar.e);
            mlc mlcVar = mmoVar.b;
            if (mlcVar != null) {
                mlcVar.e();
            }
            mmoVar.b = mkaVarO;
            moj mojVar = mmoVar.a;
            mojVar.h(mkaVarO);
            mkaVarO.h(mojVar);
            mmoVar.c = magVar4;
        }
        may mayVar2 = mmpVar.c;
        mlc mlcVar2 = mmoVar.b;
        mee.f(mlcVar2);
        mmn mmnVar = new mmn(mayVar2, mlcVar2, mmpVar.h, mmpVar.d);
        mmoVar.d = mmnVar;
        mmk mmkVar3 = mmoVar.b;
        mee.f(mmkVar3);
        ((mjg) mmkVar3).b = mmnVar;
        mmoVar.a(true);
        mmk mmkVar4 = mmpVar.h;
        mmn mmnVar2 = mmoVar.d;
        mee.f(mmnVar2);
        mmkVar4.h(mmnVar2);
        mmpVar.i = mmoVar.a;
        boolean z4 = i8 == 4;
        moj mojVar2 = mmpVar.i;
        mee.f(mojVar2);
        mojVar2.r(maxVar, z4);
        this.j.e();
        synchronized (this.v) {
        }
        Executor executor2 = this.p;
        executor2.execute(new Runnable() { // from class: mkv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.g.f();
            }
        });
        mla mlaVar2 = this.r;
        if (mlaVar2 != null) {
            if (mlaVar.b.z != mlaVar2.b.z) {
                executor2.execute(new Runnable() { // from class: mkm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.g.d(mlaVar.b.z);
                    }
                });
            }
        }
        this.r = mlaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m() {
        synchronized (this.v) {
            final mla mlaVar = this.s;
            if (mlaVar != null) {
                this.f.d(new mot() { // from class: mks
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.mot
                    public final void a() throws mcw {
                        this.a.l(mlaVar, false);
                    }
                });
                this.s = null;
            }
        }
    }
}
