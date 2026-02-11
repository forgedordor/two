package j$.util;

import j$.util.List;
import j$.util.stream.Stream;
import j$.util.stream.StreamSupport;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;

/* loaded from: classes9.dex */
public interface Collection<E> extends j$.lang.a {

    /* renamed from: j$.util.Collection$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Stream $default$parallelStream(java.util.Collection collection) {
            return StreamSupport.stream(EL.c(collection), true);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static boolean $default$removeIf(java.util.Collection collection, Predicate predicate) {
            predicate.getClass();
            Iterator<E> it = collection.iterator();
            boolean z = false;
            while (it.hasNext()) {
                if (predicate.test(it.next())) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Spliterator $default$spliterator(java.util.Collection collection) {
            return Spliterators.spliterator(collection, 0);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Stream $default$stream(java.util.Collection collection) {
            return StreamSupport.stream(EL.c(collection), false);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Object[] $default$toArray(java.util.Collection collection, IntFunction intFunction) {
            return collection.toArray((Object[]) intFunction.apply(0));
        }
    }

    /* renamed from: j$.util.Collection$-EL, reason: invalid class name */
    public final /* synthetic */ class EL {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static void a(java.util.Collection collection, Consumer consumer) {
            if (collection instanceof Collection) {
                ((Collection) collection).forEach(consumer);
                return;
            }
            consumer.getClass();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                consumer.accept(it.next());
            }
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:boolean:0x0000: INSTANCE_OF (r1v0 java.util.Collection) A[WRAPPED] (LINE:1) j$.util.Collection) != false) ? (wrap:j$.util.stream.Stream<E>:0x0006: INVOKE (wrap:j$.util.Collection:0x0004: CHECK_CAST (j$.util.Collection) (r1v0 java.util.Collection)) INTERFACE call: j$.util.Collection.parallelStream():j$.util.stream.Stream A[MD:():j$.util.stream.Stream<E> (m), WRAPPED]) : (wrap:j$.util.stream.Stream:0x000b: INVOKE (r1v0 java.util.Collection) STATIC call: j$.util.Collection.-CC.$default$parallelStream(java.util.Collection):j$.util.stream.Stream A[MD:(java.util.Collection):j$.util.stream.Stream (m), WRAPPED]) */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static /* synthetic */ Stream b(java.util.Collection collection) {
            return collection instanceof Collection ? ((Collection) collection).parallelStream() : CC.$default$parallelStream(collection);
        }

        /* JADX DEBUG: Class process forced to load method for inline: j$.util.List.-CC.$default$spliterator(java.util.List):j$.util.Spliterator */
        /* JADX DEBUG: Class process forced to load method for inline: j$.util.Set.-CC.$default$spliterator(java.util.Set):j$.util.Spliterator */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Spliterator c(java.util.Collection collection) {
            if (collection instanceof Collection) {
                return ((Collection) collection).spliterator();
            }
            if (collection instanceof LinkedHashSet) {
                return Spliterators.spliterator((LinkedHashSet) collection, 17);
            }
            if (!(collection instanceof java.util.SortedSet)) {
                return collection instanceof java.util.Set ? Spliterators.spliterator((java.util.Set) collection, 1) : collection instanceof java.util.List ? List.CC.$default$spliterator((java.util.List) collection) : CC.$default$spliterator(collection);
            }
            java.util.SortedSet sortedSet = (java.util.SortedSet) collection;
            return new M(sortedSet, sortedSet);
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:boolean:0x0000: INSTANCE_OF (r1v0 java.util.Collection) A[WRAPPED] j$.util.Collection) != false) ? (wrap:boolean:0x0006: INVOKE 
          (wrap:j$.util.Collection:0x0004: CHECK_CAST (j$.util.Collection) (r1v0 java.util.Collection))
          (r2v0 java.util.function.Predicate)
         INTERFACE call: j$.util.Collection.removeIf(java.util.function.Predicate):boolean A[MD:(java.util.function.Predicate<? super E>):boolean (m), WRAPPED]) : (wrap:boolean:0x000b: INVOKE (r1v0 java.util.Collection), (r2v0 java.util.function.Predicate) STATIC call: j$.util.Collection.-CC.$default$removeIf(java.util.Collection, java.util.function.Predicate):boolean A[MD:(java.util.Collection, java.util.function.Predicate):boolean (m), WRAPPED]) */
        public static /* synthetic */ boolean removeIf(java.util.Collection collection, Predicate predicate) {
            return collection instanceof Collection ? ((Collection) collection).removeIf(predicate) : CC.$default$removeIf(collection, predicate);
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:boolean:0x0000: INSTANCE_OF (r1v0 java.util.Collection) A[WRAPPED] j$.util.Collection) != false) ? (wrap:j$.util.stream.Stream<E>:0x0006: INVOKE (wrap:j$.util.Collection:0x0004: CHECK_CAST (j$.util.Collection) (r1v0 java.util.Collection)) INTERFACE call: j$.util.Collection.stream():j$.util.stream.Stream A[MD:():j$.util.stream.Stream<E> (m), WRAPPED]) : (wrap:j$.util.stream.Stream:0x000b: INVOKE (r1v0 java.util.Collection) STATIC call: j$.util.Collection.-CC.$default$stream(java.util.Collection):j$.util.stream.Stream A[MD:(java.util.Collection):j$.util.stream.Stream (m), WRAPPED]) */
        public static /* synthetic */ Stream stream(java.util.Collection collection) {
            return collection instanceof Collection ? ((Collection) collection).stream() : CC.$default$stream(collection);
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:boolean:0x0000: INSTANCE_OF (r1v0 java.util.Collection) A[WRAPPED] j$.util.Collection) != false) ? (wrap:java.lang.Object[]:0x0006: INVOKE 
          (wrap:j$.util.Collection:0x0004: CHECK_CAST (j$.util.Collection) (r1v0 java.util.Collection))
          (r2v0 java.util.function.IntFunction)
         INTERFACE call: j$.util.Collection.toArray(java.util.function.IntFunction):java.lang.Object[] A[MD:<T>:(java.util.function.IntFunction<T[]>):T[] (m), WRAPPED]) : (wrap:java.lang.Object[]:0x000b: INVOKE (r1v0 java.util.Collection), (r2v0 java.util.function.IntFunction) STATIC call: j$.util.Collection.-CC.$default$toArray(java.util.Collection, java.util.function.IntFunction):java.lang.Object[] A[MD:(java.util.Collection, java.util.function.IntFunction):java.lang.Object[] (m), WRAPPED]) */
        public static /* synthetic */ Object[] toArray(java.util.Collection collection, IntFunction intFunction) {
            return collection instanceof Collection ? ((Collection) collection).toArray(intFunction) : CC.$default$toArray(collection, intFunction);
        }
    }

    @Override // j$.util.Collection, j$.lang.a
    void forEach(Consumer<? super E> consumer);

    Stream<E> parallelStream();

    boolean removeIf(Predicate<? super E> predicate);

    @Override // java.lang.Iterable, j$.util.List, j$.util.Collection, j$.lang.a
    Spliterator<E> spliterator();

    Stream<E> stream();

    <T> T[] toArray(IntFunction<T[]> intFunction);
}
