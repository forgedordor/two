package defpackage;

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nqp implements mbs {
    private static final mau f;
    private static final mau g;
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final byte[] e;
    private int h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        mat matVar = new mat();
        matVar.c("application/id3");
        f = new mau(matVar);
        mat matVar2 = new mat();
        matVar2.c("application/x-scte35");
        g = new mau(matVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nqp(String str, String str2, long j, long j2, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    @Override // defpackage.mbs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final mau a() {
        char c;
        String str = this.a;
        int iHashCode = str.hashCode();
        if (iHashCode != -1468477611) {
            if (iHashCode != -795945609) {
                c = (iHashCode == 1303648457 && str.equals("https://developer.apple.com/streaming/emsg-id3")) ? (char) 1 : (char) 65535;
            } else if (str.equals("https://aomedia.org/emsg/ID3")) {
                c = 0;
            }
        } else if (str.equals("urn:scte:scte35:2014:bin")) {
            c = 2;
        }
        if (c == 0 || c == 1) {
            return f;
        }
        if (c != 2) {
            return null;
        }
        return g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mbs
    public final byte[] c() {
        if (a() != null) {
            return this.e;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            nqp nqpVar = (nqp) obj;
            if (this.c == nqpVar.c && this.d == nqpVar.d && Objects.equals(this.a, nqpVar.a) && Objects.equals(this.b, nqpVar.b) && Arrays.equals(this.e, nqpVar.e)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int i = this.h;
        if (i != 0) {
            return i;
        }
        int iHashCode = ((this.a.hashCode() + 527) * 31) + this.b.hashCode();
        long j = this.c;
        long j2 = this.d;
        int iHashCode2 = (((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Arrays.hashCode(this.e);
        this.h = iHashCode2;
        return iHashCode2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "EMSG: scheme=" + this.a + ", id=" + this.d + ", durationMs=" + this.c + ", value=" + this.b;
    }

    @Override // defpackage.mbs
    public final /* synthetic */ void b(mbq mbqVar) {
    }
}
