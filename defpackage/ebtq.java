package defpackage;

import android.util.Log;
import com.google.android.libraries.smartmessaging.expressivetext.impl.opengl.GLTextureView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebtq extends Thread {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean i;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private ebtp r;
    private final WeakReference s;
    public final ArrayList j = new ArrayList();
    private boolean q = true;
    private int o = 0;
    private int p = 0;
    public boolean h = true;
    public int g = 1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebtq(WeakReference weakReference) {
        this.s = weakReference;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e() {
        GLTextureView gLTextureView;
        if (!this.m || (gLTextureView = (GLTextureView) this.s.get()) == null) {
            return;
        }
        gLTextureView.d.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void f() {
        if (this.m) {
            ebtp ebtpVar = this.r;
            if (ebtpVar.f != null) {
                if (((GLTextureView) ebtpVar.a.get()) != null) {
                    EGL10 egl10 = ebtpVar.b;
                    EGLDisplay eGLDisplay = ebtpVar.c;
                    EGLContext eGLContext = ebtpVar.f;
                    if (!egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                        Log.e("DefaultContextFactory", a.H(eGLContext, eGLDisplay, "display:", " context: "));
                        ebtp.d("eglDestroyContex", egl10.eglGetError());
                    }
                }
                ebtpVar.f = null;
            }
            EGLDisplay eGLDisplay2 = ebtpVar.c;
            if (eGLDisplay2 != null) {
                ebtpVar.b.eglTerminate(eGLDisplay2);
                ebtpVar.c = null;
            }
            this.m = false;
            GLTextureView.a.a(this);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g() {
        if (this.n) {
            this.n = false;
            this.r.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean h() {
        if (this.c || !this.d || this.l || this.o <= 0 || this.p <= 0) {
            return false;
        }
        return this.h || this.g == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(int i, int i2) {
        ebtr ebtrVar = GLTextureView.a;
        synchronized (ebtrVar) {
            this.o = i;
            this.p = i2;
            this.q = true;
            this.h = true;
            this.i = false;
            ebtrVar.notifyAll();
            while (!this.a && !this.c && !this.i && this.m && this.n && h()) {
                try {
                    ebtrVar.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        ebtr ebtrVar = GLTextureView.a;
        synchronized (ebtrVar) {
            this.k = true;
            ebtrVar.notifyAll();
            while (!this.a) {
                try {
                    ebtrVar.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(int i) {
        ebtr ebtrVar = GLTextureView.a;
        synchronized (ebtrVar) {
            this.g = i;
            ebtrVar.notifyAll();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d() {
        boolean z;
        synchronized (GLTextureView.a) {
            z = this.a;
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:251:0x0030 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:252:0x0030 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v35, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r3v36, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r3v37, resolved type: boolean */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        r2 = com.google.android.libraries.smartmessaging.expressivetext.impl.opengl.GLTextureView.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0051, code lost:
    
        monitor-enter(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0052, code lost:
    
        e();
        g();
        f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        monitor-exit(r2);
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        WeakReference weakReference;
        boolean z;
        GL10 gl10;
        int i;
        boolean z2;
        GLTextureView gLTextureView;
        GLTextureView gLTextureView2;
        EGLSurface eGLSurfaceEglCreateWindowSurface;
        boolean z3;
        boolean z4;
        EGLSurface eGLSurface;
        setName("GLThread " + getId());
        try {
            WeakReference weakReference2 = this.s;
            this.r = new ebtp(weakReference2);
            int i2 = 0;
            this.m = false;
            this.n = false;
            boolean z5 = false;
            boolean z6 = false;
            boolean z7 = false;
            boolean z8 = false;
            boolean z9 = false;
            boolean z10 = false;
            boolean z11 = false;
            int i3 = 0;
            int i4 = 0;
            GL10 gl102 = null;
            loop0: while (true) {
                Runnable runnable = null;
                while (true) {
                    try {
                        ebtr ebtrVar = GLTextureView.a;
                        int i5 = i2;
                        synchronized (ebtrVar) {
                            while (true) {
                                ArrayList arrayList = this.j;
                                weakReference = weakReference2;
                                if (!arrayList.isEmpty()) {
                                    runnable = (Runnable) arrayList.remove(i5);
                                    z = z5;
                                    gl10 = gl102;
                                    i = i5;
                                    break;
                                }
                                if (this.k) {
                                    break loop0;
                                }
                                boolean z12 = this.c;
                                boolean z13 = this.b;
                                if (z12 != z13) {
                                    this.c = z13;
                                    ebtrVar.notifyAll();
                                } else {
                                    z13 = false;
                                }
                                if (z5) {
                                    e();
                                    g();
                                    f();
                                }
                                if (z13) {
                                    GLTextureView gLTextureView3 = (GLTextureView) weakReference.get();
                                    boolean z14 = gLTextureView3 == null || !gLTextureView3.g;
                                    if (z14) {
                                        e();
                                    }
                                    if (this.n) {
                                        g();
                                    }
                                    if (z14 && this.m) {
                                        f();
                                    }
                                }
                                if (!this.d && !this.e) {
                                    if (this.n) {
                                        g();
                                    }
                                    this.e = true;
                                    this.l = false;
                                    ebtrVar.notifyAll();
                                }
                                if (this.d && this.e) {
                                    this.e = false;
                                    ebtrVar.notifyAll();
                                }
                                if (z6) {
                                    this.i = true;
                                    ebtrVar.notifyAll();
                                    z11 = false;
                                }
                                if (h()) {
                                    if (this.m) {
                                        z3 = z7;
                                        gl10 = gl102;
                                    } else {
                                        ebtq ebtqVar = ebtrVar.a;
                                        if (ebtqVar == this || ebtqVar == null) {
                                            ebtrVar.a = this;
                                            ebtrVar.notifyAll();
                                        }
                                        try {
                                            ebtp ebtpVar = this.r;
                                            ebtpVar.b = (EGL10) EGLContext.getEGL();
                                            ebtpVar.c = ebtpVar.b.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
                                            if (ebtpVar.c == EGL10.EGL_NO_DISPLAY) {
                                                throw new RuntimeException("eglGetDisplay failed");
                                            }
                                            if (!ebtpVar.b.eglInitialize(ebtpVar.c, new int[2])) {
                                                throw new RuntimeException("eglInitialize failed");
                                            }
                                            GLTextureView gLTextureView4 = (GLTextureView) ebtpVar.a.get();
                                            if (gLTextureView4 == null) {
                                                ebtpVar.e = null;
                                                ebtpVar.f = null;
                                                z3 = z7;
                                                gl10 = gl102;
                                            } else {
                                                ebtpVar.e = gLTextureView4.e.a(ebtpVar.b, ebtpVar.c);
                                                ebtn ebtnVar = gLTextureView4.h;
                                                EGL10 egl10 = ebtpVar.b;
                                                EGLDisplay eGLDisplay = ebtpVar.c;
                                                EGLConfig eGLConfig = ebtpVar.e;
                                                GLTextureView gLTextureView5 = ebtnVar.a;
                                                z3 = z7;
                                                gl10 = gl102;
                                                int[] iArr = {12440, gLTextureView5.f, 12344};
                                                EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                                                if (gLTextureView5.f == 0) {
                                                    iArr = null;
                                                }
                                                ebtpVar.f = egl10.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr);
                                            }
                                            EGLContext eGLContext2 = ebtpVar.f;
                                            if (eGLContext2 == null || eGLContext2 == EGL10.EGL_NO_CONTEXT) {
                                                eGLSurface = null;
                                                ebtpVar.f = null;
                                                ebtp.d("createContext", ebtpVar.b.eglGetError());
                                            } else {
                                                eGLSurface = null;
                                            }
                                            ebtpVar.d = eGLSurface;
                                            this.m = true;
                                            ebtrVar.notifyAll();
                                            z8 = true;
                                        } catch (RuntimeException e) {
                                            GLTextureView.a.a(this);
                                            throw e;
                                        }
                                    }
                                    if (!this.m || this.n) {
                                        z7 = z3;
                                    } else {
                                        this.n = true;
                                        z7 = true;
                                        z9 = true;
                                        z10 = true;
                                    }
                                    if (this.n) {
                                        if (this.q) {
                                            int i6 = this.o;
                                            int i7 = this.p;
                                            z4 = 0;
                                            this.q = false;
                                            i3 = i6;
                                            i4 = i7;
                                            z7 = true;
                                            z10 = true;
                                            z11 = true;
                                        } else {
                                            z4 = 0;
                                        }
                                        this.h = z4;
                                        ebtrVar.notifyAll();
                                        z = z4 ? 1 : 0;
                                        z6 = z;
                                        i = z4;
                                    }
                                } else {
                                    gl10 = gl102;
                                }
                                ebtrVar.wait();
                                weakReference2 = weakReference;
                                gl102 = gl10;
                                z5 = false;
                                i5 = 0;
                                z6 = false;
                            }
                            if (runnable != null) {
                                break;
                            }
                            if (z7) {
                                ebtp ebtpVar2 = this.r;
                                if (ebtpVar2.b == null) {
                                    throw new RuntimeException("egl not initialized");
                                }
                                if (ebtpVar2.c == null) {
                                    throw new RuntimeException("eglDisplay not initialized");
                                }
                                if (ebtpVar2.e == null) {
                                    throw new RuntimeException("mEglConfig not initialized");
                                }
                                ebtpVar2.b();
                                GLTextureView gLTextureView6 = (GLTextureView) ebtpVar2.a.get();
                                if (gLTextureView6 != null) {
                                    z2 = z;
                                    try {
                                        eGLSurfaceEglCreateWindowSurface = ebtpVar2.b.eglCreateWindowSurface(ebtpVar2.c, ebtpVar2.e, gLTextureView6.getSurfaceTexture(), null);
                                    } catch (IllegalArgumentException e2) {
                                        Log.e("GLTextureView", "eglCreateWindowSurface", e2);
                                        eGLSurfaceEglCreateWindowSurface = null;
                                    }
                                    ebtpVar2.d = eGLSurfaceEglCreateWindowSurface;
                                } else {
                                    z2 = z;
                                    ebtpVar2.d = null;
                                }
                                EGLSurface eGLSurface2 = ebtpVar2.d;
                                if (eGLSurface2 != null && eGLSurface2 != EGL10.EGL_NO_SURFACE) {
                                    EGL10 egl102 = ebtpVar2.b;
                                    EGLDisplay eGLDisplay2 = ebtpVar2.c;
                                    EGLSurface eGLSurface3 = ebtpVar2.d;
                                    if (egl102.eglMakeCurrent(eGLDisplay2, eGLSurface3, eGLSurface3, ebtpVar2.f)) {
                                        ebtr ebtrVar2 = GLTextureView.a;
                                        synchronized (ebtrVar2) {
                                            this.f = true;
                                            ebtrVar2.notifyAll();
                                        }
                                    } else {
                                        ebtp.c("EGLHelper", "eglMakeCurrent", ebtpVar2.b.eglGetError());
                                    }
                                } else if (ebtpVar2.b.eglGetError() == 12299) {
                                    Log.e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                                }
                                ebtr ebtrVar3 = GLTextureView.a;
                                synchronized (ebtrVar3) {
                                    this.f = true;
                                    this.l = true;
                                    ebtrVar3.notifyAll();
                                }
                                weakReference2 = weakReference;
                                z5 = z2;
                                gl102 = gl10;
                                i2 = 0;
                            } else {
                                z2 = z;
                            }
                            if (z9) {
                                ebtp ebtpVar3 = this.r;
                                GL gl = ebtpVar3.f.getGL();
                                gl102 = (GL10) gl;
                            } else {
                                gl102 = gl10;
                            }
                            if (z8 && (gLTextureView2 = (GLTextureView) this.s.get()) != null) {
                                gLTextureView2.d.g(gl102, this.r.e);
                            }
                            if (z10 && (gLTextureView = (GLTextureView) this.s.get()) != null) {
                                gLTextureView.d.f(gl102, i3, i4);
                            }
                            WeakReference weakReference3 = this.s;
                            GLTextureView gLTextureView7 = (GLTextureView) weakReference3.get();
                            if (gLTextureView7 != null) {
                                gLTextureView7.d.d(gl102);
                            }
                            ebtp ebtpVar4 = this.r;
                            int iEglGetError = !ebtpVar4.b.eglSwapBuffers(ebtpVar4.c, ebtpVar4.d) ? ebtpVar4.b.eglGetError() : 12288;
                            if (iEglGetError != 12288) {
                                if (iEglGetError != 12302) {
                                    ebtp.c("GLThread", "eglSwapBuffers", iEglGetError);
                                    ebtr ebtrVar4 = GLTextureView.a;
                                    synchronized (ebtrVar4) {
                                        this.l = true;
                                        ebtrVar4.notifyAll();
                                    }
                                } else {
                                    z2 = true;
                                }
                            }
                            GLTextureView gLTextureView8 = (GLTextureView) weakReference3.get();
                            if (gLTextureView8 != null) {
                                gLTextureView8.d.e();
                            }
                            z6 |= z11;
                            weakReference2 = weakReference;
                            z5 = z2;
                            i2 = 0;
                            z7 = false;
                            z8 = false;
                            z9 = false;
                            z10 = false;
                        }
                    } catch (Throwable th) {
                        synchronized (GLTextureView.a) {
                            e();
                            g();
                            f();
                            throw th;
                        }
                    }
                }
                runnable.run();
                z5 = z;
                weakReference2 = weakReference;
                gl102 = gl10;
                i2 = i;
            }
        } catch (InterruptedException unused) {
            GLTextureView.a.b(this);
        } catch (Throwable th2) {
            GLTextureView.a.b(this);
            throw th2;
        }
    }
}
