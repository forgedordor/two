package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fcqx implements Closeable {
    public final fffb a;
    public final fcqs b;
    private final fcqv c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcqx(fffb fffbVar) {
        this.a = fffbVar;
        fcqv fcqvVar = new fcqv(fffbVar);
        this.c = fcqvVar;
        this.b = new fcqs(fcqvVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
    
        throw new java.io.IOException("Header index too large " + r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List a(int i, short s, byte b, int i2) throws IOException {
        int iB;
        fcqv fcqvVar = this.c;
        fcqvVar.d = i;
        fcqvVar.a = i;
        fcqvVar.e = s;
        fcqvVar.b = b;
        fcqvVar.c = i2;
        while (true) {
            fcqs fcqsVar = this.b;
            fffb fffbVar = fcqsVar.b;
            if (fffbVar.E()) {
                List list = fcqsVar.a;
                ArrayList arrayList = new ArrayList(list);
                list.clear();
                return arrayList;
            }
            byte bD = fffbVar.d();
            int i3 = bD & 255;
            if (i3 == 128) {
                throw new IOException("index == 0");
            }
            if ((bD & 128) == 128) {
                int iB2 = fcqsVar.b(i3, 127);
                int i4 = iB2 - 1;
                if (!fcqs.g(i4)) {
                    int length = fcqu.b.length;
                    int iA = fcqsVar.a(iB2 - 62);
                    if (iA < 0) {
                        break;
                    }
                    fcqr[] fcqrVarArr = fcqsVar.e;
                    if (iA > fcqrVarArr.length - 1) {
                        break;
                    }
                    fcqsVar.a.add(fcqrVarArr[iA]);
                } else {
                    fcqsVar.a.add(fcqu.b[i4]);
                }
            } else if (i3 == 64) {
                fffd fffdVarD = fcqsVar.d();
                fcqu.a(fffdVarD);
                fcqsVar.f(new fcqr(fffdVarD, fcqsVar.d()));
            } else if ((bD & 64) == 64) {
                fcqsVar.f(new fcqr(fcqsVar.c(fcqsVar.b(i3, 63) - 1), fcqsVar.d()));
            } else if ((bD & 32) == 32) {
                iB = fcqsVar.b(i3, 31);
                fcqsVar.d = iB;
                if (iB < 0 || iB > fcqsVar.c) {
                    break;
                }
                fcqsVar.e();
            } else if (i3 == 16 || i3 == 0) {
                fffd fffdVarD2 = fcqsVar.d();
                fcqu.a(fffdVarD2);
                fcqsVar.a.add(new fcqr(fffdVarD2, fcqsVar.d()));
            } else {
                fcqsVar.a.add(new fcqr(fcqsVar.c(fcqsVar.b(i3, 15) - 1), fcqsVar.d()));
            }
        }
        throw new IOException(a.g(iB, "Invalid dynamic table size update "));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        fffb fffbVar = this.a;
        fffbVar.f();
        fffbVar.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }
}
