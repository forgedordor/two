package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class jsr extends fdbr implements fdat {
    public static final jsr a = new jsr();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jsr() {
        super(2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        List list = (List) obj;
        List list2 = (List) obj2;
        if (list == null) {
            return list2;
        }
        List listAq = fcva.aq(list);
        listAq.addAll(list2);
        return listAq;
    }
}
