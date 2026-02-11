package defpackage;

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzic {
    private static final int[] h = new int[0];
    private static final String[] i = new String[0];
    public final long a;
    public final String b;
    public final String c;
    public final int d;
    public final int[] e;
    public final String[] f;
    public final dzib g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzic(String str, String str2, int i2, long j, int[] iArr, String[] strArr, dzib dzibVar) {
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.a = j;
        this.e = iArr;
        this.f = strArr;
        this.g = dzibVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean a(Object obj) {
        return obj == null || (obj instanceof dzit);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dzic)) {
            return false;
        }
        dzic dzicVar = (dzic) obj;
        return Objects.equals(this.b, dzicVar.b) && Objects.equals(this.c, dzicVar.c) && this.d == dzicVar.d && this.a == dzicVar.a && Arrays.equals(this.e, dzicVar.e) && Arrays.equals(this.f, dzicVar.f) && Objects.equals(this.g, dzicVar.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Objects.hash(this.b, this.c, Integer.valueOf(this.d), Long.valueOf(this.a), Integer.valueOf(Arrays.hashCode(this.e)), Integer.valueOf(Arrays.hashCode(this.f)), this.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dzic(String str, String str2, int i2, long j, dzib dzibVar) {
        this(str, str2, i2, j, h, i, dzibVar);
    }
}
