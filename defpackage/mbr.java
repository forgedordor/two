package defpackage;

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mbr {
    public static final mbr a = new mbr(new mbq());
    public final Integer A;
    public final ekgb B;
    public final CharSequence b;
    public final CharSequence c;
    public final CharSequence d;
    public final CharSequence e;
    public final CharSequence f;
    public final byte[] g;
    public final Integer h;
    public final Integer i;
    public final Integer j;

    @Deprecated
    public final Integer k;
    public final Boolean l;

    @Deprecated
    public final Integer m;
    public final Integer n;
    public final Integer o;
    public final Integer p;
    public final Integer q;
    public final Integer r;
    public final Integer s;
    public final CharSequence t;
    public final CharSequence u;
    public final CharSequence v;
    public final Integer w;
    public final Integer x;
    public final CharSequence y;
    public final CharSequence z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        mgb.O(0);
        mgb.O(1);
        mgb.O(2);
        mgb.O(3);
        mgb.O(4);
        mgb.O(5);
        mgb.O(6);
        mgb.O(8);
        mgb.O(9);
        mgb.O(10);
        mgb.O(11);
        mgb.O(12);
        mgb.O(13);
        mgb.O(14);
        mgb.O(15);
        mgb.O(16);
        mgb.O(17);
        mgb.O(18);
        mgb.O(19);
        mgb.O(20);
        mgb.O(21);
        mgb.O(22);
        mgb.O(23);
        mgb.O(24);
        mgb.O(25);
        mgb.O(26);
        mgb.O(27);
        mgb.O(28);
        mgb.O(29);
        mgb.O(30);
        mgb.O(31);
        mgb.O(32);
        mgb.O(33);
        mgb.O(34);
        mgb.O(1000);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mbr(mbq mbqVar) {
        Boolean boolValueOf = mbqVar.k;
        Integer numValueOf = mbqVar.j;
        Integer numValueOf2 = mbqVar.y;
        int i = 1;
        int i2 = 0;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                if (numValueOf2 != null) {
                    switch (numValueOf2.intValue()) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                            break;
                        case 20:
                        default:
                            i = 0;
                            break;
                        case 21:
                            i = 2;
                            break;
                        case 22:
                            i = 3;
                            break;
                        case 23:
                            i = 4;
                            break;
                        case 24:
                            i = 5;
                            break;
                        case 25:
                            i = 6;
                            break;
                    }
                    numValueOf = Integer.valueOf(i);
                }
            }
        } else if (numValueOf != null) {
            boolean z = numValueOf.intValue() != -1;
            boolValueOf = Boolean.valueOf(z);
            boolValueOf.getClass();
            if (z && numValueOf2 == null) {
                switch (numValueOf.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i2 = 21;
                        break;
                    case 3:
                        i2 = 22;
                        break;
                    case 4:
                        i2 = 23;
                        break;
                    case 5:
                        i2 = 24;
                        break;
                    case 6:
                        i2 = 25;
                        break;
                    default:
                        i2 = 20;
                        break;
                }
                numValueOf2 = Integer.valueOf(i2);
            }
        } else {
            numValueOf = null;
        }
        this.b = mbqVar.a;
        this.c = mbqVar.b;
        this.d = mbqVar.c;
        this.e = mbqVar.d;
        this.f = mbqVar.e;
        this.g = mbqVar.f;
        this.h = mbqVar.g;
        this.i = mbqVar.h;
        this.j = mbqVar.i;
        this.k = numValueOf;
        this.l = boolValueOf;
        Integer num = mbqVar.l;
        this.m = num;
        this.n = num;
        this.o = mbqVar.m;
        this.p = mbqVar.n;
        this.q = mbqVar.o;
        this.r = mbqVar.p;
        this.s = mbqVar.q;
        this.t = mbqVar.r;
        this.u = mbqVar.s;
        this.v = mbqVar.t;
        this.w = mbqVar.u;
        this.x = mbqVar.v;
        this.y = mbqVar.w;
        this.z = mbqVar.x;
        this.A = numValueOf2;
        this.B = mbqVar.z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            mbr mbrVar = (mbr) obj;
            if (Objects.equals(this.b, mbrVar.b) && Objects.equals(this.c, mbrVar.c) && Objects.equals(this.d, mbrVar.d) && Objects.equals(this.e, mbrVar.e) && Objects.equals(null, null) && Objects.equals(null, null) && Objects.equals(this.f, mbrVar.f) && Objects.equals(null, null) && Objects.equals(null, null) && Objects.equals(null, null) && Arrays.equals(this.g, mbrVar.g) && Objects.equals(this.h, mbrVar.h) && Objects.equals(null, null) && Objects.equals(this.i, mbrVar.i) && Objects.equals(this.j, mbrVar.j) && Objects.equals(this.k, mbrVar.k) && Objects.equals(this.l, mbrVar.l) && Objects.equals(null, null) && Objects.equals(this.n, mbrVar.n) && Objects.equals(this.o, mbrVar.o) && Objects.equals(this.p, mbrVar.p) && Objects.equals(this.q, mbrVar.q) && Objects.equals(this.r, mbrVar.r) && Objects.equals(this.s, mbrVar.s) && Objects.equals(this.t, mbrVar.t) && Objects.equals(this.u, mbrVar.u) && Objects.equals(this.v, mbrVar.v) && Objects.equals(this.w, mbrVar.w) && Objects.equals(this.x, mbrVar.x) && Objects.equals(this.y, mbrVar.y) && Objects.equals(null, null) && Objects.equals(this.z, mbrVar.z) && Objects.equals(this.A, mbrVar.A) && Objects.equals(this.B, mbrVar.B)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Objects.hash(this.b, this.c, this.d, this.e, null, null, this.f, null, null, null, Integer.valueOf(Arrays.hashCode(this.g)), this.h, null, this.i, this.j, this.k, this.l, null, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, null, this.z, this.A, true, this.B);
    }
}
