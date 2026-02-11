package defpackage;

import java.io.Closeable;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class aisq implements Closeable {
    public final int a;
    public final int b;
    public final long c;
    final /* synthetic */ aisw d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aisq(aisw aiswVar, int i, int i2, long j) {
        this.d = aiswVar;
        this.a = i;
        this.b = i2;
        this.c = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        this.d.f(this, exmt.CANCELLED);
    }

    /* JADX DEBUG: Class process forced to load method for inline: aisw.e(aisw, aisq):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        this.d.f(this, exmt.OK);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.d.f(this, exmt.OK);
    }
}
