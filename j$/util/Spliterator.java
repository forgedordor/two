package j$.util;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;

/* loaded from: classes9.dex */
public interface Spliterator<T> {

    /* renamed from: j$.util.Spliterator$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0004: IF  (wrap:boolean:0x0000: INVOKE (r1v0 j$.util.Spliterator), (r2v0 java.util.function.Consumer) INTERFACE call: j$.util.Spliterator.tryAdvance(java.util.function.Consumer):boolean A[MD:(java.util.function.Consumer):boolean (m), WRAPPED] (LINE:1)) != false  -> B:6:? A[HIDDEN] (LINE:5) */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static void $default$forEachRemaining(Spliterator spliterator, Consumer consumer) {
            while (spliterator.tryAdvance(consumer)) {
            }
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: THROW 
          (wrap:java.lang.IllegalStateException:0x0002: CONSTRUCTOR  A[MD:():void (c), WRAPPED] (LINE:3) call: java.lang.IllegalStateException.<init>():void type: CONSTRUCTOR)
         (LINE:167) */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static java.util.Comparator $default$getComparator(Spliterator spliterator) {
            throw new IllegalStateException();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static long $default$getExactSizeIfKnown(Spliterator spliterator) {
            if ((spliterator.characteristics() & 64) == 0) {
                return -1L;
            }
            return spliterator.estimateSize();
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:int:0x0004: ARITH (wrap:int:0x0000: INVOKE (r0v0 j$.util.Spliterator) INTERFACE call: j$.util.Spliterator.characteristics():int A[MD:():int (m), WRAPPED] (LINE:1)) & (r1v0 int) A[WRAPPED] (LINE:5)) == (r1v0 int)) ? true : false */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static boolean $default$hasCharacteristics(Spliterator spliterator, int i) {
            return (spliterator.characteristics() & i) == i;
        }
    }

    public interface OfDouble extends X {
        void forEachRemaining(DoubleConsumer doubleConsumer);

        boolean tryAdvance(DoubleConsumer doubleConsumer);

        @Override // j$.util.X, j$.util.Spliterator
        OfDouble trySplit();
    }

    public interface OfInt extends X {
        void forEachRemaining(IntConsumer intConsumer);

        boolean tryAdvance(IntConsumer intConsumer);

        @Override // j$.util.X, j$.util.Spliterator
        OfInt trySplit();
    }

    public interface OfLong extends X {
        void forEachRemaining(LongConsumer longConsumer);

        boolean tryAdvance(LongConsumer longConsumer);

        @Override // j$.util.X, j$.util.Spliterator
        OfLong trySplit();
    }

    int characteristics();

    long estimateSize();

    void forEachRemaining(Consumer consumer);

    java.util.Comparator getComparator();

    long getExactSizeIfKnown();

    boolean hasCharacteristics(int i);

    boolean tryAdvance(Consumer consumer);

    Spliterator trySplit();
}
