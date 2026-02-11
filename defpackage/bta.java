package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bta implements SurfaceTexture.OnFrameAvailableListener, btz {
    public static final /* synthetic */ int i = 0;
    public final btg a;
    final HandlerThread b;
    public final Executor c;
    final Handler d;
    final Map e;
    public int f;
    public boolean g;
    public final List h;
    private final AtomicBoolean j;
    private final float[] k;
    private final float[] l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bta(final azv azvVar) {
        final Map map = Collections.EMPTY_MAP;
        this.j = new AtomicBoolean(false);
        this.k = new float[16];
        this.l = new float[16];
        this.e = new LinkedHashMap();
        this.f = 0;
        this.g = false;
        this.h = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.d = handler;
        this.c = new bpi(handler);
        this.a = new btg();
        try {
            try {
                kol.a(new koi() { // from class: bss
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.koi
                    public final Object a(final kog kogVar) {
                        final bta btaVar = this.a;
                        final azv azvVar2 = azvVar;
                        final Map map2 = map;
                        btaVar.e(new Runnable() { // from class: bst
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.lang.Runnable
                            public final void run() {
                                azv azvVar3 = azvVar2;
                                bta btaVar2 = btaVar;
                                Map map3 = map2;
                                kog kogVar2 = kogVar;
                                try {
                                    btaVar2.a.j(azvVar3, map3);
                                    kogVar2.b(null);
                                } catch (RuntimeException e) {
                                    kogVar2.c(e);
                                }
                            }
                        });
                        return "Init GlRenderer";
                    }
                }).get();
            } catch (InterruptedException | ExecutionException e) {
                Throwable cause = e instanceof ExecutionException ? e.getCause() : e;
                if (!(cause instanceof RuntimeException)) {
                    throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", cause);
                }
                throw ((RuntimeException) cause);
            }
        } catch (RuntimeException e2) {
            g();
            throw e2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(Throwable th) {
        List list = this.h;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((bsz) it.next()).c().c(th);
        }
        list.clear();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bcv
    public final void a(final bdp bdpVar) {
        if (this.j.get()) {
            bdpVar.f();
        } else {
            f(new Runnable() { // from class: bsj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    final bta btaVar = this.a;
                    btaVar.f++;
                    btg btgVar = btaVar.a;
                    buw.h(btgVar.a, true);
                    buw.g(btgVar.c);
                    final SurfaceTexture surfaceTexture = new SurfaceTexture(btgVar.m);
                    final bdp bdpVar2 = bdpVar;
                    Size size = bdpVar2.c;
                    surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                    final Surface surface = new Surface(surfaceTexture);
                    bdo bdoVar = new bdo() { // from class: bsq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.bdo
                        public final void a(bdn bdnVar) {
                            azv azvVar = bdpVar2.d;
                            but butVar = but.DEFAULT;
                            if (azvVar.a() && ((ayu) bdnVar).d) {
                                butVar = but.YUV;
                            }
                            btg btgVar2 = btaVar.a;
                            buw.h(btgVar2.a, true);
                            buw.g(btgVar2.c);
                            if (btgVar2.l != butVar) {
                                btgVar2.l = butVar;
                                btgVar2.h(btgVar2.m);
                            }
                        }
                    };
                    Executor executor = btaVar.c;
                    bdpVar2.c(executor, bdoVar);
                    bdpVar2.b(surface, executor, new lbz() { // from class: bsr
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.lbz
                        public final void accept(Object obj) {
                            bdp bdpVar3 = bdpVar2;
                            synchronized (bdpVar3.b) {
                                bdpVar3.l = null;
                                bdpVar3.m = null;
                            }
                            Surface surface2 = surface;
                            SurfaceTexture surfaceTexture2 = surfaceTexture;
                            bta btaVar2 = btaVar;
                            surfaceTexture2.setOnFrameAvailableListener(null);
                            surfaceTexture2.release();
                            surface2.release();
                            btaVar2.f--;
                            btaVar2.d();
                        }
                    });
                    surfaceTexture.setOnFrameAvailableListener(btaVar, btaVar.d);
                }
            }, new Runnable() { // from class: bsk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    bdpVar.f();
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bcv
    public final void b(final bcu bcuVar) {
        if (this.j.get()) {
            bcuVar.close();
            return;
        }
        Runnable runnable = new Runnable() { // from class: bsu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                final bta btaVar = this.a;
                final bcu bcuVar2 = bcuVar;
                Surface surfaceC = bcuVar2.c(btaVar.c, new lbz() { // from class: bsp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.lbz
                    public final void accept(Object obj) {
                        bcu bcuVar3 = bcuVar2;
                        bcuVar3.close();
                        bta btaVar2 = btaVar;
                        Surface surface = (Surface) btaVar2.e.remove(bcuVar3);
                        if (surface != null) {
                            btaVar2.a.g(surface);
                        }
                    }
                });
                btaVar.a.d(surfaceC);
                btaVar.e.put(bcuVar2, surfaceC);
            }
        };
        bcuVar.getClass();
        f(runnable, new Runnable() { // from class: bsv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                bcuVar.close();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.btz
    public final ListenableFuture c(final int i2, final int i3) {
        return bqk.d(kol.a(new koi() { // from class: bsn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.koi
            public final Object a(final kog kogVar) {
                final bsf bsfVar = new bsf(i2, i3, kogVar);
                final bta btaVar = this.a;
                btaVar.f(new Runnable() { // from class: bsi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        btaVar.h.add(bsfVar);
                    }
                }, new Runnable() { // from class: bso
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i4 = bta.i;
                        kogVar.c(new Exception("Failed to snapshot: OpenGLRenderer not ready."));
                    }
                });
                return "DefaultSurfaceProcessor#snapshot";
            }
        }));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        if (this.g && this.f == 0) {
            Map map = this.e;
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                ((bcu) it.next()).close();
            }
            Iterator it2 = this.h.iterator();
            while (it2.hasNext()) {
                ((bsz) it2.next()).c().c(new Exception("Failed to snapshot: DefaultSurfaceProcessor is released."));
            }
            map.clear();
            this.a.e();
            this.b.quit();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(Runnable runnable) {
        f(runnable, new Runnable() { // from class: bsw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                int i2 = bta.i;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(final Runnable runnable, final Runnable runnable2) {
        try {
            this.c.execute(new Runnable() { // from class: bsl
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.g) {
                        runnable2.run();
                    } else {
                        runnable.run();
                    }
                }
            });
        } catch (RejectedExecutionException e) {
            bbs.g("DefaultSurfaceProcessor", "Unable to executor runnable", e);
            runnable2.run();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.btz
    public final void g() {
        if (this.j.getAndSet(true)) {
            return;
        }
        e(new Runnable() { // from class: bsm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                bta btaVar = this.a;
                btaVar.g = true;
                btaVar.d();
            }
        });
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007b A[Catch: RuntimeException -> 0x00ea, TRY_LEAVE, TryCatch #4 {RuntimeException -> 0x00ea, blocks: (B:10:0x004d, B:12:0x0066, B:14:0x006c, B:16:0x0076, B:18:0x007b), top: B:99:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a9 A[Catch: RuntimeException -> 0x00e8, TryCatch #1 {RuntimeException -> 0x00e8, blocks: (B:20:0x008f, B:22:0x00a0, B:24:0x00a9, B:25:0x00ae, B:27:0x00cc), top: B:94:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cc A[Catch: RuntimeException -> 0x00e8, TRY_LEAVE, TryCatch #1 {RuntimeException -> 0x00e8, blocks: (B:20:0x008f, B:22:0x00a0, B:24:0x00a9, B:25:0x00ae, B:27:0x00cc), top: B:94:0x008f }] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) throws IOException {
        int i2;
        Iterator it;
        String str;
        ?? r4;
        String str2;
        buz buzVar;
        buu buuVar;
        String str3 = "glBindTexture";
        String str4 = "glActiveTexture";
        if (this.j.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        float[] fArr = this.k;
        surfaceTexture.getTransformMatrix(fArr);
        Iterator it2 = this.e.entrySet().iterator();
        fcto fctoVar = null;
        while (true) {
            i2 = 1;
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            Surface surface = (Surface) entry.getValue();
            bcu bcuVar = (bcu) entry.getKey();
            float[] fArr2 = this.l;
            bcuVar.d(fArr2, fArr);
            if (bcuVar.a() == 34) {
                try {
                    btg btgVar = this.a;
                    long timestamp = surfaceTexture.getTimestamp();
                    buw.h(btgVar.a, true);
                    buw.g(btgVar.c);
                    buz buzVarB = btgVar.b(surface);
                    if (buzVarB != buw.l) {
                        buzVar = buzVarB;
                        if (surface == btgVar.i) {
                            btgVar.c(buzVar.c());
                            btgVar.i = surface;
                            str2 = str3;
                            try {
                                GLES20.glViewport(0, 0, buzVar.b(), buzVar.a());
                                GLES20.glScissor(0, 0, buzVar.b(), buzVar.a());
                            } catch (RuntimeException e) {
                                e = e;
                                bbs.d("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e);
                                str3 = str2;
                            }
                        } else {
                            str2 = str3;
                        }
                        buuVar = btgVar.k;
                        lcg.i(buuVar);
                        if (buuVar instanceof buv) {
                            ((buv) buuVar).e(fArr2);
                        }
                        GLES20.glDrawArrays(5, 0, 4);
                        buw.f("glDrawArrays");
                        EGLExt.eglPresentationTimeANDROID(btgVar.d, buzVar.c(), timestamp);
                        if (EGL14.eglSwapBuffers(btgVar.d, buzVar.c())) {
                            bbs.f("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x".concat(String.valueOf(Integer.toHexString(EGL14.eglGetError()))));
                            btgVar.f(surface, false);
                        }
                    } else {
                        buzVarB = btgVar.a(surface);
                        if (buzVarB != null) {
                            btgVar.b.put(surface, buzVarB);
                            buzVar = buzVarB;
                            if (surface == btgVar.i) {
                            }
                            buuVar = btgVar.k;
                            lcg.i(buuVar);
                            if (buuVar instanceof buv) {
                            }
                            GLES20.glDrawArrays(5, 0, 4);
                            buw.f("glDrawArrays");
                            EGLExt.eglPresentationTimeANDROID(btgVar.d, buzVar.c(), timestamp);
                            if (EGL14.eglSwapBuffers(btgVar.d, buzVar.c())) {
                            }
                        } else {
                            str2 = str3;
                        }
                    }
                } catch (RuntimeException e2) {
                    e = e2;
                    str2 = str3;
                }
            } else {
                str2 = str3;
                lcg.d(bcuVar.a() == 256, "Unsupported format: " + bcuVar.a());
                lcg.d(fctoVar == null, "Only one JPEG output is supported.");
                fctoVar = new fcto(surface, bcuVar.b(), (float[]) this.l.clone());
            }
            str3 = str2;
        }
        String str5 = str3;
        try {
            List list = this.h;
            if (list.isEmpty()) {
                return;
            }
            if (fctoVar == null) {
                h(new Exception("Failed to snapshot: no JPEG Surface."));
                return;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    Iterator it3 = list.iterator();
                    Bitmap bitmap = null;
                    int iB = -1;
                    byte[] byteArray = null;
                    int i3 = -1;
                    while (it3.hasNext()) {
                        bsz bszVar = (bsz) it3.next();
                        if (iB != bszVar.b() || bitmap == null) {
                            iB = bszVar.b();
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            Size size = (Size) fctoVar.b;
                            float[] fArr3 = (float[]) ((float[]) fctoVar.c).clone();
                            bos.a(fArr3, iB);
                            bos.b(fArr3);
                            Size sizeK = boy.k(size, iB);
                            btg btgVar2 = this.a;
                            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(sizeK.getWidth() * sizeK.getHeight() * 4);
                            lcg.b(byteBufferAllocateDirect.capacity() == (sizeK.getWidth() * sizeK.getHeight()) * 4 ? i2 : false, "ByteBuffer capacity is not equal to width * height * 4.");
                            lcg.b(byteBufferAllocateDirect.isDirect(), "ByteBuffer is not direct.");
                            int[] iArr = buw.a;
                            int[] iArr2 = new int[i2];
                            GLES20.glGenTextures(i2, iArr2, 0);
                            buw.f("glGenTextures");
                            int i4 = iArr2[0];
                            GLES20.glActiveTexture(33985);
                            buw.f(str4);
                            GLES20.glBindTexture(3553, i4);
                            buw.f(str5);
                            GLES20.glTexImage2D(3553, 0, 6407, sizeK.getWidth(), sizeK.getHeight(), 0, 6407, 5121, null);
                            buw.f("glTexImage2D");
                            GLES20.glTexParameteri(3553, 10240, 9729);
                            GLES20.glTexParameteri(3553, 10241, 9729);
                            int[] iArr3 = new int[1];
                            GLES20.glGenFramebuffers(1, iArr3, 0);
                            buw.f("glGenFramebuffers");
                            int i5 = iArr3[0];
                            GLES20.glBindFramebuffer(36160, i5);
                            buw.f("glBindFramebuffer");
                            it = it3;
                            str = str4;
                            GLES20.glFramebufferTexture2D(36160, 36064, 3553, i4, 0);
                            buw.f("glFramebufferTexture2D");
                            GLES20.glActiveTexture(33984);
                            buw.f(str);
                            GLES20.glBindTexture(36197, btgVar2.m);
                            buw.f(str5);
                            btgVar2.i = null;
                            GLES20.glViewport(0, 0, sizeK.getWidth(), sizeK.getHeight());
                            GLES20.glScissor(0, 0, sizeK.getWidth(), sizeK.getHeight());
                            buu buuVar2 = btgVar2.k;
                            lcg.i(buuVar2);
                            if (buuVar2 instanceof buv) {
                                ((buv) buuVar2).e(fArr3);
                            }
                            GLES20.glDrawArrays(5, 0, 4);
                            buw.f("glDrawArrays");
                            GLES20.glReadPixels(0, 0, sizeK.getWidth(), sizeK.getHeight(), 6408, 5121, byteBufferAllocateDirect);
                            buw.f("glReadPixels");
                            GLES20.glBindFramebuffer(36160, 0);
                            int[] iArr4 = {i4};
                            r4 = true;
                            GLES20.glDeleteTextures(1, iArr4, 0);
                            buw.f("glDeleteTextures");
                            GLES20.glDeleteFramebuffers(1, new int[]{i5}, 0);
                            buw.f("glDeleteFramebuffers");
                            btg.i(btgVar2.m);
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(sizeK.getWidth(), sizeK.getHeight(), Bitmap.Config.ARGB_8888);
                            byteBufferAllocateDirect.rewind();
                            ImageProcessingUtil.a(bitmapCreateBitmap, byteBufferAllocateDirect, sizeK.getWidth() * 4);
                            bitmap = bitmapCreateBitmap;
                            i3 = -1;
                        } else {
                            it = it3;
                            str = str4;
                            r4 = i2;
                        }
                        if (i3 != bszVar.a()) {
                            byteArrayOutputStream.reset();
                            int iA = bszVar.a();
                            bitmap.compress(Bitmap.CompressFormat.JPEG, iA, byteArrayOutputStream);
                            byteArray = byteArrayOutputStream.toByteArray();
                            i3 = iA;
                        }
                        Surface surface2 = (Surface) fctoVar.a;
                        byteArray.getClass();
                        int i6 = ImageProcessingUtil.a;
                        lcg.i(surface2);
                        if (ImageProcessingUtil.nativeWriteJpegToSurface(byteArray, surface2) != 0) {
                            bbs.c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
                        }
                        bszVar.c().b(null);
                        it.remove();
                        i2 = r4;
                        it3 = it;
                        str4 = str;
                    }
                    byteArrayOutputStream.close();
                } finally {
                }
            } catch (IOException e3) {
                h(e3);
            }
        } catch (RuntimeException e4) {
            h(e4);
        }
    }
}
