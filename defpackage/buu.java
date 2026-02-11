package defpackage;

import android.opengl.GLES20;
import java.nio.Buffer;

/* compiled from: PG */
/* loaded from: classes.dex */
public class buu {
    public int a;
    protected int b = -1;
    protected int c = -1;
    protected int d = -1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected buu(String str, String str2) throws Throwable {
        Throwable e;
        int iB;
        int iB2;
        int iGlCreateProgram;
        try {
            iB = buw.b(35633, str);
        } catch (IllegalArgumentException | IllegalStateException e2) {
            e = e2;
            iB = -1;
            iB2 = -1;
        }
        try {
            iB2 = buw.b(35632, str2);
            try {
                iGlCreateProgram = GLES20.glCreateProgram();
            } catch (IllegalArgumentException | IllegalStateException e3) {
                e = e3;
                iGlCreateProgram = -1;
            }
            try {
                buw.f("glCreateProgram");
                GLES20.glAttachShader(iGlCreateProgram, iB);
                buw.f("glAttachShader");
                GLES20.glAttachShader(iGlCreateProgram, iB2);
                buw.f("glAttachShader");
                GLES20.glLinkProgram(iGlCreateProgram);
                int[] iArr = new int[1];
                GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                if (iArr[0] == 1) {
                    this.a = iGlCreateProgram;
                    d();
                } else {
                    throw new IllegalStateException("Could not link program: " + GLES20.glGetProgramInfoLog(iGlCreateProgram));
                }
            } catch (IllegalArgumentException e4) {
                e = e4;
                if (iB != -1) {
                    GLES20.glDeleteShader(iB);
                }
                if (iB2 != -1) {
                    GLES20.glDeleteShader(iB2);
                }
                if (iGlCreateProgram != -1) {
                    GLES20.glDeleteProgram(iGlCreateProgram);
                }
                throw e;
            } catch (IllegalStateException e5) {
                e = e5;
                if (iB != -1) {
                }
                if (iB2 != -1) {
                }
                if (iGlCreateProgram != -1) {
                }
                throw e;
            }
        } catch (IllegalArgumentException | IllegalStateException e6) {
            e = e6;
            iB2 = -1;
            iGlCreateProgram = iB2;
            if (iB != -1) {
            }
            if (iB2 != -1) {
            }
            if (iGlCreateProgram != -1) {
            }
            throw e;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(float f) {
        GLES20.glUniform1f(this.c, 1.0f);
        buw.f("glUniform1f");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(float[] fArr) {
        GLES20.glUniformMatrix4fv(this.b, 1, false, fArr, 0);
        buw.f("glUniformMatrix4fv");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void c() {
        GLES20.glUseProgram(this.a);
        buw.f("glUseProgram");
        GLES20.glEnableVertexAttribArray(this.d);
        buw.f("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.d, 2, 5126, false, 0, (Buffer) buw.i);
        buw.f("glVertexAttribPointer");
        b(buw.j());
        a(1.0f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.a, "aPosition");
        this.d = iGlGetAttribLocation;
        buw.i(iGlGetAttribLocation, "aPosition");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.a, "uTransMatrix");
        this.b = iGlGetUniformLocation;
        buw.i(iGlGetUniformLocation, "uTransMatrix");
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.a, "uAlphaScale");
        this.c = iGlGetUniformLocation2;
        buw.i(iGlGetUniformLocation2, "uAlphaScale");
    }
}
