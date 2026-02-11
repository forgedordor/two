package j$.util.function;

import java.util.function.IntUnaryOperator;

/* renamed from: j$.util.function.IntUnaryOperator$-CC, reason: invalid class name */
/* loaded from: classes9.dex */
public final /* synthetic */ class IntUnaryOperator$CC {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static IntUnaryOperator $default$andThen(IntUnaryOperator intUnaryOperator, IntUnaryOperator intUnaryOperator2) {
        intUnaryOperator2.getClass();
        return new h(intUnaryOperator, intUnaryOperator2, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static IntUnaryOperator $default$compose(IntUnaryOperator intUnaryOperator, IntUnaryOperator intUnaryOperator2) {
        intUnaryOperator2.getClass();
        return new h(intUnaryOperator, intUnaryOperator2, 1);
    }
}
