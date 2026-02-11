package defpackage;

import android.os.Parcelable;
import android.util.SparseArray;

/* compiled from: PG */
/* loaded from: classes.dex */
final class klo extends fdbr implements fdae {
    final /* synthetic */ klr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public klo(klr klrVar) {
        super(0);
        this.a = klrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdae
    public final Object invoke() {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.a.x.saveHierarchyState(sparseArray);
        return sparseArray;
    }
}
