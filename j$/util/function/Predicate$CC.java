package j$.util.function;

import j$.desugar.sun.nio.fs.n;
import java.util.function.Predicate;

/* renamed from: j$.util.function.Predicate$-CC, reason: invalid class name */
/* loaded from: classes9.dex */
public final /* synthetic */ class Predicate$CC {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Predicate $default$and(Predicate predicate, Predicate predicate2) {
        predicate2.getClass();
        return new k(predicate, predicate2, 0);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0003: CONSTRUCTOR (6 int), (r2v0 java.util.function.Predicate) A[MD:(int, java.lang.Object):void (m)] (LINE:4) call: j$.desugar.sun.nio.fs.h.<init>(int, java.lang.Object):void type: CONSTRUCTOR */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Predicate $default$negate(Predicate predicate) {
        return new j$.desugar.sun.nio.fs.h(6, predicate);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Predicate $default$or(Predicate predicate, Predicate predicate2) {
        predicate2.getClass();
        return new k(predicate, predicate2, 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static <T> Predicate<T> isEqual(Object obj) {
        return obj == null ? new n(15) : new j$.desugar.sun.nio.fs.h(7, obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static <T> Predicate<T> not(Predicate<? super T> predicate) {
        predicate.getClass();
        return predicate.mo538negate();
    }
}
