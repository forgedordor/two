package defpackage;

import java.util.Arrays;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxjs extends dxjz {
    private final Integer a;
    private final Map b;
    private final byte[] c;
    private final byte[] d;
    private final Exception e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxjs(Integer num, Map map, byte[] bArr, byte[] bArr2, Exception exc) {
        this.a = num;
        this.b = map;
        this.c = bArr;
        this.d = bArr2;
        this.e = exc;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxjz
    public final Exception a() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxjz
    public final Integer b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxjz
    public final Map c() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxjz
    public final byte[] d() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxjz
    public final byte[] e() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        Exception exc;
        if (obj == this) {
            return true;
        }
        if (obj instanceof dxjz) {
            dxjz dxjzVar = (dxjz) obj;
            Integer num = this.a;
            if (num != null ? num.equals(dxjzVar.b()) : dxjzVar.b() == null) {
                dxjzVar.f();
                if (this.b.equals(dxjzVar.c())) {
                    boolean z = dxjzVar instanceof dxjs;
                    if (Arrays.equals(this.c, z ? ((dxjs) dxjzVar).c : dxjzVar.e())) {
                        if (Arrays.equals(this.d, z ? ((dxjs) dxjzVar).d : dxjzVar.d()) && ((exc = this.e) != null ? exc.equals(dxjzVar.a()) : dxjzVar.a() == null)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (((((((num == null ? 0 : num.hashCode()) ^ 1000003) * (-721379959)) ^ this.b.hashCode()) * 1000003) ^ Arrays.hashCode(this.c)) * 1000003) ^ Arrays.hashCode(this.d);
        Exception exc = this.e;
        return (iHashCode * 1000003) ^ (exc != null ? exc.hashCode() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        Exception exc = this.e;
        byte[] bArr = this.d;
        byte[] bArr2 = this.c;
        return "GnpHttpResponse{statusCode=" + this.a + ", statusMessage=null, headers=" + this.b.toString() + ", rawBody=" + Arrays.toString(bArr2) + ", body=" + Arrays.toString(bArr) + ", exception=" + String.valueOf(exc) + "}";
    }

    @Override // defpackage.dxjz
    public final void f() {
    }
}
