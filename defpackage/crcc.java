package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SuggestionData;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crcc extends fcyz implements fdat {
    int a;
    final /* synthetic */ SuggestionData b;
    final /* synthetic */ crcm c;
    final /* synthetic */ eyzv d;
    final /* synthetic */ elqn e;
    final /* synthetic */ boolean f;
    final /* synthetic */ float g;
    final /* synthetic */ Boolean h;
    final /* synthetic */ Boolean i;
    Object j;
    Object k;
    int l;
    private /* synthetic */ Object m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public crcc(fcxy fcxyVar, SuggestionData suggestionData, crcm crcmVar, eyzv eyzvVar, elqn elqnVar, boolean z, float f, Boolean bool, Boolean bool2) {
        super(2, fcxyVar);
        this.b = suggestionData;
        this.c = crcmVar;
        this.d = eyzvVar;
        this.e = elqnVar;
        this.f = z;
        this.g = f;
        this.h = bool;
        this.i = bool2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((crcc) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [crcp] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData] */
    /* JADX WARN: Type inference failed for: r8v2 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        MessageIdType messageIdType;
        Object obj2;
        MessageIdType messageIdType2;
        List list;
        Iterator it;
        int i;
        int i2;
        Object objC;
        int i3;
        ?? r8;
        ?? r0;
        fcyl fcylVar = fcyl.a;
        int i4 = this.a;
        if (i4 == 0) {
            fctl.b(obj);
            SuggestionData suggestionData = this.b;
            crcm crcmVar = this.c;
            MessageIdType messageIdTypeW = suggestionData.w();
            fcyh fcyhVarA = eicg.a(crcmVar.d.hE());
            crcd crcdVar = new crcd(null, crcmVar, messageIdTypeW);
            this.m = messageIdTypeW;
            this.a = 1;
            Object objA = fdin.a(fcyhVarA, crcdVar, this);
            if (objA != fcylVar) {
                messageIdType = messageIdTypeW;
                obj = objA;
            }
            return fcylVar;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                int i5 = this.l;
                Object obj3 = this.k;
                Object obj4 = this.j;
                list = (List) this.m;
                fctl.b(obj);
                i3 = i5;
                r0 = obj3;
                r8 = obj4;
                r0.d((emig) obj, this.d, list, i3, this.e, this.f, this.g, r8, this.h, this.i);
                return fctx.a;
            }
            obj2 = this.j;
            messageIdType2 = (MessageIdType) this.m;
            fctl.b(obj);
            list = (List) obj;
            list.size();
            it = list.iterator();
            i = 0;
            while (true) {
                if (it.hasNext()) {
                    i2 = -1;
                    break;
                }
                if (fdbq.f(((SuggestionData) it.next()).b(), this.b.b())) {
                    i2 = i;
                    break;
                }
                i++;
            }
            crcm crcmVar2 = this.c;
            crcp crcpVar = (crcp) crcmVar2.g.b();
            fdkf fdkfVarP = crcmVar2.p(messageIdType2);
            this.m = list;
            this.j = obj2;
            this.k = crcpVar;
            this.l = i2;
            this.a = 3;
            objC = fdkfVarP.c(this);
            if (objC != fcylVar) {
                i3 = i2;
                r8 = obj2;
                obj = objC;
                r0 = crcpVar;
                r0.d((emig) obj, this.d, list, i3, this.e, this.f, this.g, r8, this.h, this.i);
                return fctx.a;
            }
            return fcylVar;
        }
        messageIdType = (MessageIdType) this.m;
        fctl.b(obj);
        MessageCoreData messageCoreData = (MessageCoreData) obj;
        if (messageCoreData != null) {
            crcm crcmVar3 = this.c;
            fcyh fcyhVarA2 = eicg.a(crcmVar3.d.hE());
            crce crceVar = new crce(null, crcmVar3, messageIdType);
            this.m = messageIdType;
            this.j = messageCoreData;
            this.a = 2;
            Object objA2 = fdin.a(fcyhVarA2, crceVar, this);
            if (objA2 != fcylVar) {
                MessageIdType messageIdType3 = messageIdType;
                obj2 = messageCoreData;
                obj = objA2;
                messageIdType2 = messageIdType3;
                list = (List) obj;
                list.size();
                it = list.iterator();
                i = 0;
                while (true) {
                    if (it.hasNext()) {
                    }
                    i++;
                }
                crcm crcmVar22 = this.c;
                crcp crcpVar2 = (crcp) crcmVar22.g.b();
                fdkf fdkfVarP2 = crcmVar22.p(messageIdType2);
                this.m = list;
                this.j = obj2;
                this.k = crcpVar2;
                this.l = i2;
                this.a = 3;
                objC = fdkfVarP2.c(this);
                if (objC != fcylVar) {
                }
            }
            return fcylVar;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        crcc crccVar = new crcc(fcxyVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
        crccVar.m = obj;
        return crccVar;
    }
}
