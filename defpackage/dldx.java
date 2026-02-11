package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dldx {
    public final List a;
    public final diih b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dldx(List list, diih diihVar) {
        list.getClass();
        this.a = list;
        this.b = diihVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dldx)) {
            return false;
        }
        dldx dldxVar = (dldx) obj;
        return fdbq.f(this.a, dldxVar.a) && fdbq.f(this.b, dldxVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        diih diihVar = this.b;
        return iHashCode + (diihVar == null ? 0 : diihVar.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SuggestionListUiData(suggestionList=" + this.a + ", initialCompositionElement=" + this.b + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (r2v0 java.util.List), (null diih) A[MD:(java.util.List, diih):void (m)] (LINE:2) call: dldx.<init>(java.util.List, diih):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ dldx(List list) {
        this(list, null);
    }
}
