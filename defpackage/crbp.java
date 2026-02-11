package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SuggestionData;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crbp extends fcyz implements fdat {
    int a;
    final /* synthetic */ crcm b;
    final /* synthetic */ String c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public crbp(fcxy fcxyVar, crcm crcmVar, String str) {
        super(2, fcxyVar);
        this.b = crcmVar;
        this.c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((crbp) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0041, code lost:
    
        if (r1.h(r2, r3, r4, false, -1.0f, null, null, r10) == r0) goto L15;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fctx.a;
        }
        crcm crcmVar = this.b;
        String str = this.c;
        fcyh fcyhVarA = eicg.a(crcmVar.c);
        crbq crbqVar = new crbq(null, crcmVar, str);
        this.a = 1;
        obj = fdin.a(fcyhVarA, crbqVar, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        SuggestionData suggestionData = (SuggestionData) obj;
        if (suggestionData != null) {
            crcm crcmVar2 = this.b;
            elqn elqnVar = elqn.P2P_SUGGESTION_CALENDAR_EVENT_SAVED;
            eyzv eyzvVar = eyzv.CONVERSATION_VIEW;
            this.a = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        crbp crbpVar = new crbp(fcxyVar, this.b, this.c);
        crbpVar.d = obj;
        return crbpVar;
    }
}
