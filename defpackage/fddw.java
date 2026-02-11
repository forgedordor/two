package defpackage;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* loaded from: classes6.dex */
public class fddw extends fddv {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final double a(double d, double d2) {
        return d < d2 ? d2 : d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final double b(double d, double d2, double d3) {
        if (d2 <= d3) {
            return d < d2 ? d2 : d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " is less than minimum " + d2 + ".");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final float c(float f, float f2) {
        return f < f2 ? f2 : f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final float d(float f, float f2) {
        return f > f2 ? f2 : f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final float e(float f, float f2, float f3) {
        if (f2 <= f3) {
            return f < f2 ? f2 : f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + ".");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int f(int i, int i2) {
        return i < i2 ? i2 : i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int g(int i, int i2) {
        return i > i2 ? i2 : i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int h(int i, fddn fddnVar) {
        fddnVar.getClass();
        if (fddnVar.a()) {
            throw new IllegalArgumentException(a.h(fddnVar, "Cannot coerce value to an empty range: ", "."));
        }
        fddq fddqVar = (fddq) fddnVar;
        return i < fddqVar.f().intValue() ? fddqVar.f().intValue() : i > fddqVar.e().intValue() ? fddqVar.e().intValue() : i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int i(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException(a.z(i2, i3, "Cannot coerce value to an empty range: maximum ", " is less than minimum ", "."));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final long j(long j, long j2) {
        return j < j2 ? j2 : j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final long k(long j, long j2) {
        return j > j2 ? j2 : j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final long l(long j, fddn fddnVar) {
        return j < ((Number) fddnVar.c()).longValue() ? ((Number) fddnVar.c()).longValue() : j <= ((Number) fddnVar.b()).longValue() ? j : ((Number) fddnVar.b()).longValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final long m(long j, long j2, long j3) {
        if (j2 <= j3) {
            return j < j2 ? j2 : j > j3 ? j3 : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j3 + " is less than minimum " + j2 + ".");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Comparable n(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2) < 0 ? comparable2 : comparable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Comparable o(Comparable comparable, Comparable comparable2) {
        comparable.getClass();
        return comparable.compareTo(comparable2) > 0 ? comparable2 : comparable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Comparable p(Comparable comparable, Comparable comparable2, Comparable comparable3) {
        if (comparable2 == null || comparable3 == null) {
            if (comparable2 == null || comparable.compareTo(comparable2) >= 0) {
                return (comparable3 == null || comparable.compareTo(comparable3) <= 0) ? comparable : comparable3;
            }
            return comparable2;
        }
        if (comparable2.compareTo(comparable3) > 0) {
            throw new IllegalArgumentException(a.j(comparable2, comparable3, "Cannot coerce value to an empty range: maximum ", " is less than minimum ", "."));
        }
        if (comparable.compareTo(comparable2) >= 0) {
            if (comparable.compareTo(comparable3) > 0) {
            }
        }
        return comparable2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fddo q(fddo fddoVar, int i) {
        fddoVar.getClass();
        if (fddoVar.c <= 0) {
            i = -i;
        }
        return new fddo(fddoVar.a, fddoVar.b, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fddq r(int i, int i2) {
        return i2 <= Integer.MIN_VALUE ? fddq.d : new fddq(i, i2 - 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean s(fddn fddnVar, long j) {
        Integer numValueOf = j < 2147483648L ? Integer.valueOf((int) j) : null;
        if (numValueOf != null) {
            return ((fddq) fddnVar).g(numValueOf.intValue());
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Comparable t(Comparable comparable, fddm fddmVar) {
        if (fddmVar.a()) {
            throw new IllegalArgumentException(a.h(fddmVar, "Cannot coerce value to an empty range: ", "."));
        }
        return (!fddm.e(comparable, fddmVar.c()) || fddm.e(fddmVar.c(), comparable)) ? (!fddm.e(fddmVar.b(), comparable) || fddm.e(comparable, fddmVar.b())) ? comparable : fddmVar.b() : fddmVar.c();
    }
}
