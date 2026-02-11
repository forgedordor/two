package defpackage;

import java.util.Comparator;

/* compiled from: PG */
/* loaded from: classes.dex */
final class nxn {
    public static final Comparator a = new Comparator() { // from class: nxm
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Integer.compare(((nxn) obj).b.b, ((nxn) obj2).b.b);
        }
    };
    public final nxo b;
    public final int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nxn(nxo nxoVar, int i) {
        this.b = nxoVar;
        this.c = i;
    }
}
