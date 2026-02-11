package j$.util;

import java.util.Arrays;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.function.UnaryOperator;

/* loaded from: classes9.dex */
public interface List<E> extends Collection<E> {

    /* renamed from: j$.util.List$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static void $default$replaceAll(java.util.List list, UnaryOperator unaryOperator) {
            unaryOperator.getClass();
            ListIterator listIterator = list.listIterator();
            while (listIterator.hasNext()) {
                listIterator.set(unaryOperator.apply(listIterator.next()));
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static void $default$sort(java.util.List list, java.util.Comparator comparator) {
            Object[] array = list.toArray();
            Arrays.sort(array, comparator);
            ListIterator<E> listIterator = list.listIterator();
            for (Object obj : array) {
                listIterator.next();
                listIterator.set(obj);
            }
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:boolean:0x0000: INSTANCE_OF (r1v0 java.util.List) A[WRAPPED] (LINE:1) java.util.RandomAccess) != false) ? (wrap:j$.util.a:0x0006: CONSTRUCTOR (r1v0 java.util.List) A[MD:(java.util.List):void (m), WRAPPED] (LINE:7) call: j$.util.a.<init>(java.util.List):void type: CONSTRUCTOR) : (wrap:j$.util.Spliterator:0x000c: INVOKE (r1v0 java.util.List), (16 int) STATIC call: j$.util.Spliterators.spliterator(java.util.Collection, int):j$.util.Spliterator A[MD:<T>:(java.util.Collection<? extends T>, int):j$.util.Spliterator<T> (m), WRAPPED] (LINE:13)) */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static Spliterator $default$spliterator(java.util.List list) {
            return list instanceof RandomAccess ? new C0032a(list) : Spliterators.spliterator(list, 16);
        }
    }

    /* renamed from: j$.util.List$-EL, reason: invalid class name */
    public final /* synthetic */ class EL {
        public static /* synthetic */ void replaceAll(java.util.List list, UnaryOperator unaryOperator) {
            if (list instanceof List) {
                ((List) list).replaceAll(unaryOperator);
            } else {
                CC.$default$replaceAll(list, unaryOperator);
            }
        }

        public static /* synthetic */ void sort(java.util.List list, java.util.Comparator comparator) {
            if (list instanceof List) {
                ((List) list).sort(comparator);
            } else {
                CC.$default$sort(list, comparator);
            }
        }
    }

    void replaceAll(UnaryOperator<E> unaryOperator);

    void sort(java.util.Comparator<? super E> comparator);

    @Override // java.util.Collection, java.lang.Iterable, j$.util.List, j$.util.Collection, j$.lang.a
    Spliterator<E> spliterator();
}
