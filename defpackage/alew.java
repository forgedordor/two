package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SuggestionData;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class alew extends fcyz implements fdat {
    int a;
    final /* synthetic */ String b;
    final /* synthetic */ aley c;
    final /* synthetic */ boolean d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public alew(String str, aley aleyVar, boolean z, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = str;
        this.c = aleyVar;
        this.d = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((alew) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005a, code lost:
    
        if (r1.h(r2, r3, r4, r5, 0.0f, false, false, r10) == r0) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023 A[PHI: r11
      0x0023: PHI (r11v5 java.lang.Object) = (r11v3 java.lang.Object), (r11v0 java.lang.Object) binds: [B:9:0x0021, B:4:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            String str = this.b;
            if (str != null) {
                aley aleyVar = this.c;
                alev alevVar = new alev(aleyVar, str, null);
                this.a = 1;
                obj = fdin.a(aleyVar.a, alevVar, this);
                if (obj != fcylVar) {
                }
                return fcylVar;
            }
            return fctx.a;
        }
        if (i == 1) {
            SuggestionData suggestionData = (SuggestionData) obj;
            if (suggestionData != null) {
                fcsu fcsuVar = this.c.c;
                if (((Optional) fcsuVar.b()).isPresent()) {
                    crbi crbiVar = (crbi) ((Optional) fcsuVar.b()).get();
                    boolean z = this.d;
                    elqn elqnVar = elqn.P2P_SUGGESTION_CLICK;
                    eyzv eyzvVar = eyzv.CONVERSATION_VIEW;
                    this.a = 2;
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new alew(this.b, this.c, this.d, fcxyVar);
    }
}
