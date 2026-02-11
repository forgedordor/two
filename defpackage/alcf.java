package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SuggestionData;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class alcf extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ alcm d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public alcf(alcm alcmVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = alcmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((alcf) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v12, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
    
        if (r6 == r0) goto L21;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        alce alceVar;
        cmyk cmykVar;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            alcm alcmVar = this.d;
            alce alceVar2 = new alce(alcmVar);
            cmyk cmykVar2 = alcmVar.f;
            cmyk cmykVar3 = cmykVar2;
            if (cmykVar2 == null) {
                cmykVar3 = alcmVar.b;
            }
            crjd crjdVar = (crjd) alcmVar.d.b();
            BugleConversationId bugleConversationId = alcmVar.g;
            this.a = alceVar2;
            this.b = cmykVar3;
            this.c = 1;
            obj = crjdVar.a(bugleConversationId.a, null, null, this);
            cmykVar = cmykVar3;
            alceVar = alceVar2;
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            ((crif) this.d.e.b()).o((ekgb) obj, ezai.SHOWN);
            Iterable<SuggestionData> iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
            for (SuggestionData suggestionData : iterable) {
                suggestionData.getClass();
                arrayList.add(suggestionData);
            }
            return ekfv.a(arrayList);
        }
        Object obj2 = this.b;
        Object obj3 = this.a;
        fctl.b(obj);
        cmykVar = obj2;
        alceVar = obj3;
        this.a = null;
        this.b = null;
        this.c = 2;
        obj = cmykVar.a((List) obj, alceVar, 1, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new alcf(this.d, fcxyVar);
    }
}
