package j$.util;

import java.util.Spliterator;
import java.util.function.Consumer;

/* loaded from: classes9.dex */
public final /* synthetic */ class V implements X {
    public final /* synthetic */ Spliterator.OfPrimitive a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [j$.util.V.a(java.util.Spliterator$OfPrimitive):j$.util.X] */
    public /* synthetic */ V(Spliterator.OfPrimitive ofPrimitive) {
        this.a = ofPrimitive;
    }

    /* JADX DEBUG: Class process forced to load method for inline: j$.util.N.a(java.util.Spliterator$OfDouble):j$.util.Spliterator$OfDouble */
    /* JADX DEBUG: Class process forced to load method for inline: j$.util.P.a(java.util.Spliterator$OfInt):j$.util.Spliterator$OfInt */
    /* JADX DEBUG: Class process forced to load method for inline: j$.util.T.a(java.util.Spliterator$OfLong):j$.util.Spliterator$OfLong */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ X a(Spliterator.OfPrimitive ofPrimitive) {
        if (ofPrimitive == null) {
            return null;
        }
        return ofPrimitive instanceof W ? ((W) ofPrimitive).a : S.u(ofPrimitive) ? N.a(S.b(ofPrimitive)) : S.A(ofPrimitive) ? P.a(S.c(ofPrimitive)) : S.B(ofPrimitive) ? T.a(S.d(ofPrimitive)) : new V(ofPrimitive);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Spliterator.OfPrimitive ofPrimitive = this.a;
        if (obj instanceof V) {
            obj = ((V) obj).a;
        }
        return ofPrimitive.equals(obj);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.a.estimateSize();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.util.X
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.a.forEachRemaining((Spliterator.OfPrimitive) obj);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ java.util.Comparator getComparator() {
        return this.a.getComparator();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.a.getExactSizeIfKnown();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i) {
        return this.a.hasCharacteristics(i);
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.util.X
    public final /* synthetic */ boolean tryAdvance(Object obj) {
        return this.a.tryAdvance((Spliterator.OfPrimitive) obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.util.X, j$.util.Spliterator
    public final /* synthetic */ X trySplit() {
        return a(this.a.trySplit());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.a.forEachRemaining(consumer);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.a.tryAdvance(consumer);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // j$.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return Y.a(this.a.trySplit());
    }
}
