package j$.nio.file;

import java.nio.file.LinkOption;
import java.nio.file.OpenOption;

/* loaded from: classes9.dex */
public final /* synthetic */ class m implements OpenOption {
    public final /* synthetic */ n a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [j$.nio.file.m.a(j$.nio.file.n):java.nio.file.OpenOption] */
    public /* synthetic */ m(n nVar) {
        this.a = nVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ OpenOption a(n nVar) {
        if (nVar == null) {
            return null;
        }
        if (nVar instanceof l) {
            return ((l) nVar).a;
        }
        if (!(nVar instanceof k)) {
            return nVar instanceof A ? C.a((A) nVar) : new m(nVar);
        }
        return LinkOption.NOFOLLOW_LINKS;
    }

    public final /* synthetic */ boolean equals(Object obj) {
        n nVar = this.a;
        if (obj instanceof m) {
            obj = ((m) obj).a;
        }
        return nVar.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.a.hashCode();
    }
}
