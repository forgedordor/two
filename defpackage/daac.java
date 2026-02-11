package defpackage;

import com.google.android.apps.messaging.shared.datamodel.search.common.SearchQuery;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class daac extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    final /* synthetic */ daae f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public daac(daae daaeVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.f = daaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((daac) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v12, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x006c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0085 -> B:11:0x0088). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Iterator it;
        fcww fcwwVar;
        fcww fcwwVar2;
        fcyl fcylVar = fcyl.a;
        if (this.e != 0) {
            Object obj3 = this.d;
            Object obj4 = this.c;
            Object obj5 = this.b;
            obj2 = this.a;
            fctl.b(obj);
            Iterator it2 = obj3;
            fcww fcwwVar3 = obj4;
            fcww fcwwVar4 = obj5;
            byar byarVar = (byar) obj;
            it = it2;
            fcwwVar = fcwwVar3;
            fcwwVar2 = fcwwVar4;
            if (byarVar.d) {
                byarVar.getClass();
                fcwwVar3.add(((daae) obj2).c.d(new SearchQuery.ConversationListSearchFilter(byarVar)));
                it = it2;
                fcwwVar = fcwwVar3;
                fcwwVar2 = fcwwVar4;
            }
            if (it.hasNext()) {
                eiju eijuVarA = ((daaw) it.next()).a();
                this.a = obj2;
                this.b = fcwwVar2;
                this.c = fcwwVar;
                this.d = it;
                this.e = 1;
                obj = fdxs.c(eijuVarA, this);
                it2 = it;
                fcwwVar3 = fcwwVar;
                fcwwVar4 = fcwwVar2;
                if (obj == fcylVar) {
                    return fcylVar;
                }
                byar byarVar2 = (byar) obj;
                it = it2;
                fcwwVar = fcwwVar3;
                fcwwVar2 = fcwwVar4;
                if (byarVar2.d) {
                }
                if (it.hasNext()) {
                    return fcva.al(fcva.a(fcwwVar2), new daab());
                }
            }
        } else {
            fctl.b(obj);
            daae daaeVar = this.f;
            fcww fcwwVar5 = new fcww((byte[]) null);
            dach dachVar = daaeVar.c;
            fcwwVar5.add(dachVar.f(false));
            fcwwVar5.add(dachVar.b(new SearchQuery.ContentSearchFilter(2)));
            fcwwVar5.add(dachVar.b(new SearchQuery.ContentSearchFilter(3)));
            fcwwVar5.add(dachVar.b(new SearchQuery.ContentSearchFilter(5)));
            fcwwVar5.add(dachVar.b(new SearchQuery.ContentSearchFilter(4)));
            obj2 = daaeVar;
            fcww fcwwVar6 = fcwwVar5;
            it = daaeVar.d.iterator();
            fcwwVar = fcwwVar6;
            fcwwVar2 = fcwwVar6;
            if (it.hasNext()) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new daac(this.f, fcxyVar);
    }
}
