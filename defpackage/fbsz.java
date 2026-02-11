package defpackage;

import java.util.Comparator;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fbsz implements Comparator {
    final /* synthetic */ fbta a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbsz(fbta fbtaVar) {
        this.a = fbtaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        fbta fbtaVar = this.a;
        int iA = fbtaVar.a(obj) - fbtaVar.a(obj2);
        return iA != 0 ? iA : obj.getClass().getName().compareTo(obj2.getClass().getName());
    }
}
