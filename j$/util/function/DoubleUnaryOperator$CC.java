package j$.util.function;

import java.util.function.DoubleUnaryOperator;

/* renamed from: j$.util.function.DoubleUnaryOperator$-CC, reason: invalid class name */
/* loaded from: classes9.dex */
public final /* synthetic */ class DoubleUnaryOperator$CC {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static DoubleUnaryOperator $default$andThen(DoubleUnaryOperator doubleUnaryOperator, DoubleUnaryOperator doubleUnaryOperator2) {
        doubleUnaryOperator2.getClass();
        return new d(doubleUnaryOperator, doubleUnaryOperator2, 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static DoubleUnaryOperator $default$compose(DoubleUnaryOperator doubleUnaryOperator, DoubleUnaryOperator doubleUnaryOperator2) {
        doubleUnaryOperator2.getClass();
        return new d(doubleUnaryOperator, doubleUnaryOperator2, 0);
    }
}
