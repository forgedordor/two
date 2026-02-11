package defpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffss implements Serializable {
    private static final long serialVersionUID = -3464451825208522308L;
    public final Map a = new TreeMap();
    public transient long b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffss(long j) {
        this.b = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.b = objectInputStream.available() != 0 ? objectInputStream.readLong() : 0L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeLong(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void a(int i, byte[] bArr, byte[] bArr2, fftd fftdVar) {
        Map map = this.a;
        Integer numValueOf = Integer.valueOf(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ffss(ffss ffssVar, long j) {
        for (Integer num : ffssVar.a.keySet()) {
            this.a.put(num, new ffsr((ffsr) ffssVar.a.get(num)));
        }
        this.b = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ffss(fftm fftmVar, long j, byte[] bArr, byte[] bArr2) {
        int i;
        long j2;
        fftu fftuVar;
        int i2;
        fftm fftmVar2 = fftmVar;
        long j3 = 1;
        this.b = (1 << fftmVar2.d) - 1;
        long j4 = 0;
        while (j4 < j) {
            fftu fftuVar2 = fftmVar2.c;
            int i3 = fftuVar2.c;
            int i4 = 1 << i3;
            long j5 = j4 >> i3;
            long j6 = j3;
            int iA = ffua.a(j4, i3);
            fftc fftcVar = new fftc();
            fftcVar.f = j5;
            fftcVar.a = iA;
            fftd fftdVar = new fftd(fftcVar);
            int i5 = i4 - 1;
            if (iA < i5) {
                if (((ffsr) this.a.get(0)) == null || iA == 0) {
                    this.a.put(0, new ffsr(fftuVar2, bArr, bArr2, fftdVar));
                }
                a(0, bArr, bArr2, fftdVar);
            }
            int i6 = 1;
            while (i6 < fftmVar2.e) {
                int i7 = i6 + 1;
                int iA2 = ffua.a(j5, i3);
                long j7 = j5 >> i3;
                fftc fftcVar2 = new fftc();
                fftcVar2.e = i6;
                fftcVar2.f = j7;
                fftcVar2.a = iA2;
                fftd fftdVar2 = new fftd(fftcVar2);
                Map map = this.a;
                long j8 = j4;
                Integer numValueOf = Integer.valueOf(i6);
                if (map.get(numValueOf) != null) {
                    if (j8 == 0) {
                        i = i3;
                        j2 = j7;
                    } else {
                        i = i3;
                        j2 = j7;
                        if (j8 % ((long) Math.pow(i4, i7)) == 0) {
                        }
                    }
                    if (iA2 < i5 || j8 == 0) {
                        fftuVar = fftuVar2;
                        i2 = i7;
                    } else {
                        fftuVar = fftuVar2;
                        i2 = i7;
                        if ((j8 + j6) % ((long) Math.pow(i4, i6)) == 0) {
                            a(i6, bArr, bArr2, fftdVar2);
                        }
                    }
                    fftmVar2 = fftmVar;
                    fftuVar2 = fftuVar;
                    i6 = i2;
                    j4 = j8;
                    j5 = j2;
                    i3 = i;
                } else {
                    i = i3;
                    j2 = j7;
                }
                this.a.put(numValueOf, new ffsr(fftuVar2, bArr, bArr2, fftdVar2));
                if (iA2 < i5) {
                    fftuVar = fftuVar2;
                    i2 = i7;
                }
                fftmVar2 = fftmVar;
                fftuVar2 = fftuVar;
                i6 = i2;
                j4 = j8;
                j5 = j2;
                i3 = i;
            }
            j4 += j6;
            fftmVar2 = fftmVar;
            j3 = j6;
        }
    }
}
