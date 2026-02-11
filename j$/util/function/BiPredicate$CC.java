package j$.util.function;

import java.util.function.BiPredicate;

/* renamed from: j$.util.function.BiPredicate$-CC, reason: invalid class name */
/* loaded from: classes9.dex */
public final /* synthetic */ class BiPredicate$CC {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static BiPredicate $default$and(BiPredicate biPredicate, BiPredicate biPredicate2) {
        biPredicate2.getClass();
        return new a(biPredicate, biPredicate2, 1);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0003: CONSTRUCTOR (4 int), (r2v0 java.util.function.BiPredicate) A[MD:(int, java.lang.Object):void (m)] (LINE:4) call: j$.desugar.sun.nio.fs.h.<init>(int, java.lang.Object):void type: CONSTRUCTOR */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static BiPredicate $default$negate(BiPredicate biPredicate) {
        return new j$.desugar.sun.nio.fs.h(4, biPredicate);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static BiPredicate $default$or(BiPredicate biPredicate, BiPredicate biPredicate2) {
        biPredicate2.getClass();
        return new a(biPredicate, biPredicate2, 0);
    }
}
