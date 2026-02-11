package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ebdm extends ebcw implements ebrr {
    private final ebrz a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebdm(InputStream inputStream) {
        super(inputStream);
        this.a = ebrz.a(ebdh.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ Integer a() {
        return Integer.valueOf(super.read());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ Integer b(byte[] bArr) {
        return Integer.valueOf(super.read(bArr));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ Integer c(byte[] bArr, int i, int i2) {
        return Integer.valueOf(super.read(bArr, i, i2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebcw, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.d(ebdh.CLOSING, new ebrh(new ebri() { // from class: ebdi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ebri
            public final void a() throws IOException {
                this.a.d();
            }
        }), ebdh.CLOSED);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ void d() throws IOException {
        super.close();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebrr
    public final void e(ebru ebruVar) {
        this.a.f(ebruVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebcw, java.io.InputStream
    public final int read() {
        return ((Integer) this.a.c(ebdh.ACTIVE, new ebsa() { // from class: ebdk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ebsa
            public final /* synthetic */ Class a() {
                return IOException.class;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ebsa
            public final Object b() {
                return this.a.a();
            }
        })).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // defpackage.ebcw, java.io.InputStream
    public final int read(final byte[] bArr) {
        return ((Integer) this.a.c(ebdh.ACTIVE, new ebsa() { // from class: ebdj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ebsa
            public final /* synthetic */ Class a() {
                return IOException.class;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ebsa
            public final Object b() {
                return this.a.b(bArr);
            }
        })).intValue();
    }

    @Override // defpackage.ebcw, java.io.InputStream
    public final int read(final byte[] bArr, final int i, final int i2) {
        return ((Integer) this.a.c(ebdh.ACTIVE, new ebsa() { // from class: ebdl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ebsa
            public final /* synthetic */ Class a() {
                return IOException.class;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ebsa
            public final Object b() {
                return this.a.c(bArr, i, i2);
            }
        })).intValue();
    }
}
