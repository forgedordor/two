package j$.util;

import java.util.Collections;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

/* loaded from: classes9.dex */
public interface Comparator<T> {

    /* renamed from: j$.util.Comparator$-EL, reason: invalid class name */
    public final /* synthetic */ class EL {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static java.util.Comparator reversed(java.util.Comparator comparator) {
            return comparator instanceof Comparator ? ((Comparator) comparator).reversed() : Collections.reverseOrder(comparator);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static /* synthetic */ java.util.Comparator thenComparing(java.util.Comparator comparator, java.util.Comparator comparator2) {
            return comparator instanceof Comparator ? ((Comparator) comparator).thenComparing(comparator2) : CC.$default$thenComparing(comparator, comparator2);
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:boolean:0x0000: INSTANCE_OF (r1v0 java.util.Comparator) A[WRAPPED] j$.util.Comparator) != false) ? (wrap:java.util.Comparator<T>:0x0006: INVOKE 
          (wrap:j$.util.Comparator:0x0004: CHECK_CAST (j$.util.Comparator) (r1v0 java.util.Comparator))
          (r2v0 java.util.function.ToIntFunction)
         INTERFACE call: j$.util.Comparator.thenComparingInt(java.util.function.ToIntFunction):java.util.Comparator A[MD:(java.util.function.ToIntFunction<? super T>):java.util.Comparator<T> (m), WRAPPED]) : (wrap:java.util.Comparator:0x000b: INVOKE (r1v0 java.util.Comparator), (r2v0 java.util.function.ToIntFunction) STATIC call: j$.util.Comparator.-CC.$default$thenComparingInt(java.util.Comparator, java.util.function.ToIntFunction):java.util.Comparator A[MD:(java.util.Comparator, java.util.function.ToIntFunction):java.util.Comparator (m), WRAPPED]) */
        public static /* synthetic */ java.util.Comparator thenComparingInt(java.util.Comparator comparator, ToIntFunction toIntFunction) {
            return comparator instanceof Comparator ? ((Comparator) comparator).thenComparingInt(toIntFunction) : CC.$default$thenComparingInt(comparator, toIntFunction);
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:boolean:0x0000: INSTANCE_OF (r1v0 java.util.Comparator) A[WRAPPED] (LINE:2) j$.util.Comparator) != false) ? (wrap:java.util.Comparator<T>:0x0006: INVOKE 
          (wrap:j$.util.Comparator:0x0004: CHECK_CAST (j$.util.Comparator) (r1v0 java.util.Comparator))
          (r2v0 java.util.function.Function)
          (r3v0 java.util.Comparator)
         INTERFACE call: j$.util.Comparator.thenComparing(java.util.function.Function, java.util.Comparator):java.util.Comparator A[MD:<U>:(java.util.function.Function<? super T, ? extends U>, java.util.Comparator<? super U>):java.util.Comparator<T> (m), WRAPPED]) : (wrap:java.util.Comparator:0x000b: INVOKE (r1v0 java.util.Comparator), (r2v0 java.util.function.Function), (r3v0 java.util.Comparator) STATIC call: j$.util.Comparator.-CC.$default$thenComparing(java.util.Comparator, java.util.function.Function, java.util.Comparator):java.util.Comparator A[MD:(java.util.Comparator, java.util.function.Function, java.util.Comparator):java.util.Comparator (m), WRAPPED]) */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static /* synthetic */ java.util.Comparator thenComparing(java.util.Comparator comparator, Function function, java.util.Comparator comparator2) {
            return comparator instanceof Comparator ? ((Comparator) comparator).thenComparing(function, comparator2) : CC.$default$thenComparing(comparator, function, comparator2);
        }
    }

    java.util.Comparator<T> reversed();

    java.util.Comparator<T> thenComparing(java.util.Comparator<? super T> comparator);

    <U extends Comparable<? super U>> java.util.Comparator<T> thenComparing(Function<? super T, ? extends U> function);

    <U> java.util.Comparator<T> thenComparing(Function<? super T, ? extends U> function, java.util.Comparator<? super U> comparator);

    java.util.Comparator<T> thenComparingDouble(ToDoubleFunction<? super T> toDoubleFunction);

    java.util.Comparator<T> thenComparingInt(ToIntFunction<? super T> toIntFunction);

    java.util.Comparator<T> thenComparingLong(ToLongFunction<? super T> toLongFunction);

    /* renamed from: j$.util.Comparator$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static java.util.Comparator $default$thenComparing(java.util.Comparator comparator, java.util.Comparator comparator2) {
            comparator2.getClass();
            return new C0034c(comparator, comparator2, 0);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static java.util.Comparator $default$thenComparingDouble(java.util.Comparator comparator, ToDoubleFunction toDoubleFunction) {
            toDoubleFunction.getClass();
            return EL.thenComparing(comparator, new C0033b(1, toDoubleFunction));
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static java.util.Comparator $default$thenComparingInt(java.util.Comparator comparator, ToIntFunction toIntFunction) {
            return EL.thenComparing(comparator, comparingInt(toIntFunction));
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static <T, U extends Comparable<? super U>> java.util.Comparator<T> comparing(Function<? super T, ? extends U> function) {
            function.getClass();
            return new C0033b(2, function);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static <T> java.util.Comparator<T> comparingInt(ToIntFunction<? super T> toIntFunction) {
            toIntFunction.getClass();
            return new C0033b(0, toIntFunction);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static <T> java.util.Comparator<T> comparingLong(ToLongFunction<? super T> toLongFunction) {
            toLongFunction.getClass();
            return new C0033b(3, toLongFunction);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static <T extends Comparable<? super T>> java.util.Comparator<T> naturalOrder() {
            return EnumC0035d.INSTANCE;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static <T> java.util.Comparator<T> nullsLast(java.util.Comparator<? super T> comparator) {
            return new C0036e(false, comparator);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static <T extends Comparable<? super T>> java.util.Comparator<T> reverseOrder() {
            return Collections.reverseOrder();
        }

        public static java.util.Comparator $default$thenComparing(java.util.Comparator comparator, Function function, java.util.Comparator comparator2) {
            return EL.thenComparing(comparator, comparing(function, comparator2));
        }

        public static <T, U> java.util.Comparator<T> comparing(Function<? super T, ? extends U> function, java.util.Comparator<? super U> comparator) {
            function.getClass();
            comparator.getClass();
            return new C0034c(comparator, function, 1);
        }
    }
}
