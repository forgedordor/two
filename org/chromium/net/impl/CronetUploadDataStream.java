package org.chromium.net.impl;

import android.os.Trace;
import defpackage.a;
import defpackage.ffyc;
import defpackage.ffyu;
import defpackage.fgdh;
import defpackage.fgdi;
import defpackage.fgdj;
import defpackage.fggs;
import internal.J.N;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;
import org.chromium.net.impl.CronetUploadDataStream;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class CronetUploadDataStream extends UploadDataSink {
    public static final String a = "CronetUploadDataStream";
    public final fggs b;
    public final CronetUrlRequest c;
    public long d;
    public long e;
    public ByteBuffer g;
    public long i;
    private final Executor k;
    private long l;
    private boolean n;
    public final AtomicInteger f = new AtomicInteger();
    private final Runnable m = new fgdh(this);
    public final Object h = new Object();
    public int j = 3;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CronetUploadDataStream(UploadDataProvider uploadDataProvider, Executor executor, CronetUrlRequest cronetUrlRequest) {
        this.k = executor;
        this.b = new fggs(uploadDataProvider);
        this.c = cronetUrlRequest;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final void e(int i) {
        int i2 = this.j;
        if (i2 != i) {
            throw new IllegalStateException(a.s(i2, i, "Expected ", ", but was "));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void f() {
        synchronized (this.h) {
            if (this.j == 0) {
                this.n = true;
                return;
            }
            long j = this.i;
            if (j == 0) {
                return;
            }
            N.MMW1G0N1(j);
            this.i = 0L;
            c(new fgdj(this), "destroyAdapter");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g() {
        synchronized (this.h) {
            if (this.j == 0) {
                throw new IllegalStateException("Method should not be called when read has not completed.");
            }
            if (this.n) {
                f();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        this.c.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(Throwable th) {
        int i;
        synchronized (this.h) {
            i = this.j;
            if (i == 3) {
                throw new IllegalStateException("There is no read or rewind or length check in progress.", th);
            }
            this.j = 3;
            this.g = null;
            g();
        }
        if (i == 2) {
            try {
                this.b.close();
            } catch (Exception e) {
                ffyc.d(a, "Failure closing data provider", e);
            }
        }
        this.c.f(th);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void c(final Runnable runnable, final String str) {
        new ffyu("CronetUploadDataStream#postTaskToExecutor ".concat(str));
        try {
            this.k.execute(new Runnable() { // from class: fgdg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    String str2 = CronetUploadDataStream.a;
                    new ffyu("CronetUploadDataStream#postTaskToExecutor " + str + " running callback");
                    try {
                        runnable.run();
                        Trace.endSection();
                    } catch (Throwable th) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            });
        } catch (Throwable th) {
            try {
                this.c.f(th);
            } catch (Throwable th2) {
                try {
                    Trace.endSection();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        Trace.endSection();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.chromium.net.UploadDataSink
    public final void onReadError(Exception exc) {
        new ffyu("CronetUploadDataStream#onReadError");
        try {
            synchronized (this.h) {
                e(0);
                b(exc);
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004f A[Catch: all -> 0x009e, TryCatch #2 {, blocks: (B:6:0x000b, B:10:0x001f, B:13:0x0026, B:14:0x002d, B:15:0x002e, B:18:0x0038, B:19:0x0042, B:22:0x0045, B:24:0x004f, B:27:0x0056, B:28:0x0074, B:29:0x0075, B:31:0x008c, B:33:0x008e, B:34:0x0091, B:37:0x0096, B:38:0x009d), top: B:51:0x000b, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008c A[Catch: all -> 0x009e, DONT_GENERATE, TryCatch #2 {, blocks: (B:6:0x000b, B:10:0x001f, B:13:0x0026, B:14:0x002d, B:15:0x002e, B:18:0x0038, B:19:0x0042, B:22:0x0045, B:24:0x004f, B:27:0x0056, B:28:0x0074, B:29:0x0075, B:31:0x008c, B:33:0x008e, B:34:0x0091, B:37:0x0096, B:38:0x009d), top: B:51:0x000b, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008e A[Catch: all -> 0x009e, TryCatch #2 {, blocks: (B:6:0x000b, B:10:0x001f, B:13:0x0026, B:14:0x002d, B:15:0x002e, B:18:0x0038, B:19:0x0042, B:22:0x0045, B:24:0x004f, B:27:0x0056, B:28:0x0074, B:29:0x0075, B:31:0x008c, B:33:0x008e, B:34:0x0091, B:37:0x0096, B:38:0x009d), top: B:51:0x000b, outer: #0 }] */
    @Override // org.chromium.net.UploadDataSink
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReadSucceeded(boolean z) {
        long j;
        long j2;
        new ffyu("CronetUploadDataStream#onReadSucceeded");
        try {
            synchronized (this.h) {
                e(0);
                if (this.l != this.g.limit()) {
                    throw new IllegalStateException("ByteBuffer limit changed");
                }
                if (z && this.d >= 0) {
                    throw new IllegalArgumentException("Non-chunked upload can't have last chunk");
                }
                int iPosition = this.g.position();
                if (iPosition != 0) {
                    j = this.e - iPosition;
                    this.e = j;
                    if (j < 0) {
                        long j3 = this.d;
                        if (j3 >= 0) {
                            throw new IllegalArgumentException(String.format("Read upload data length %d exceeds expected length %d", Long.valueOf(j3 - j), Long.valueOf(this.d)));
                        }
                    }
                    this.g = null;
                    this.j = 3;
                    g();
                    j2 = this.i;
                    if (j2 == 0) {
                        N.MpWH3VIr(j2, this, iPosition, z);
                    }
                } else if (z) {
                    iPosition = 0;
                    j = this.e - iPosition;
                    this.e = j;
                    if (j < 0) {
                    }
                    this.g = null;
                    this.j = 3;
                    g();
                    j2 = this.i;
                    if (j2 == 0) {
                    }
                } else {
                    b(new IllegalStateException("Bytes read can't be zero except for last chunk!"));
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.chromium.net.UploadDataSink
    public final void onRewindError(Exception exc) {
        new ffyu("CronetUploadDataStream#onRewindError");
        try {
            synchronized (this.h) {
                e(1);
                b(exc);
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.chromium.net.UploadDataSink
    public final void onRewindSucceeded() {
        new ffyu("CronetUploadDataStream#onRewindSucceeded");
        try {
            synchronized (this.h) {
                e(1);
                this.j = 3;
                this.e = this.d;
                long j = this.i;
                if (j != 0) {
                    N.MFpRjSMv(j, this);
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void onUploadDataStreamDestroyed() {
        f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void readData(ByteBuffer byteBuffer) {
        this.g = byteBuffer;
        this.l = byteBuffer.limit();
        c(this.m, "readData");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void rewind() {
        c(new fgdi(this), "rewind");
    }
}
