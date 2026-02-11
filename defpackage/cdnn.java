package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cdnn extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    final /* synthetic */ Map f;
    final /* synthetic */ cdoa g;
    final /* synthetic */ Map h;
    final /* synthetic */ Map i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cdnn(Map map, cdoa cdoaVar, Map map2, Map map3, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.f = map;
        this.g = cdoaVar;
        this.h = map2;
        this.i = map3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cdnn) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0056 -> B:11:0x0059). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        HashSet hashSet;
        HashMap map;
        Iterator it;
        fcyl fcylVar = fcyl.a;
        if (this.e != 0) {
            Object obj2 = this.d;
            Object obj3 = this.c;
            Object obj4 = this.b;
            Object obj5 = this.a;
            fctl.b(obj);
            Iterator it2 = obj3;
            HashMap map2 = obj4;
            HashSet hashSet2 = obj5;
            akbj akbjVar = (akbj) obj;
            if (fdbq.f(akbjVar, this.i.get(obj2))) {
                ekrw ekrwVarE = cdoa.a.e();
                ekrwVarE.X(eksq.a, "BugleTrustedContacts");
                ekrd ekrdVar = (ekrd) ekrwVarE;
                ekrdVar.X(cqnc.S, "ParentAllowlistUpdateHandler");
                ekrdVar.X(cqnc.s, obj2);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/kids/handler/ParentAllowlistUpdateHandler$findConversationsNeedUpdateV2$2", "invokeSuspend", 410, "ParentAllowlistUpdateHandler.kt")).q("No conversation parent state update on this conversation.");
                it = it2;
                map = map2;
                hashSet = hashSet2;
            } else {
                akbk akbkVar = akbjVar.a;
                if (akbkVar == akbk.b) {
                    ekrw ekrwVarH = cdoa.a.h();
                    ekrwVarH.X(eksq.a, "BugleTrustedContacts");
                    ekrd ekrdVar2 = (ekrd) ekrwVarH;
                    ekrdVar2.X(cqnc.S, "ParentAllowlistUpdateHandler");
                    ekrdVar2.X(cqnc.s, obj2);
                    ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/kids/handler/ParentAllowlistUpdateHandler$findConversationsNeedUpdateV2$2", "invokeSuspend", 419, "ParentAllowlistUpdateHandler.kt")).q("Conversation is trusted by parents.");
                    hashSet2.add(obj2);
                    it = it2;
                    map = map2;
                    hashSet = hashSet2;
                } else {
                    ekrw ekrwVarH2 = cdoa.a.h();
                    ekrwVarH2.X(eksq.a, "BugleTrustedContacts");
                    ekrd ekrdVar3 = (ekrd) ekrwVarH2;
                    ekrdVar3.X(cqnc.S, "ParentAllowlistUpdateHandler");
                    ekrdVar3.X(cqnc.s, obj2);
                    ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/kids/handler/ParentAllowlistUpdateHandler$findConversationsNeedUpdateV2$2", "invokeSuspend", 426, "ParentAllowlistUpdateHandler.kt")).t("Conversation is not trusted by parents with supervision state: %s", akbkVar.name());
                    map2.put(obj2, akbjVar);
                    it = it2;
                    map = map2;
                    hashSet = hashSet2;
                }
            }
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                obj2 = (ConversationIdType) entry.getKey();
                Set set = (Set) entry.getValue();
                cdoa cdoaVar = this.g;
                Map map3 = this.h;
                this.a = hashSet;
                this.b = map;
                this.c = it;
                this.d = obj2;
                this.e = 1;
                obj = cdoaVar.k(map3, set, this);
                it2 = it;
                map2 = map;
                hashSet2 = hashSet;
                if (obj == fcylVar) {
                    return fcylVar;
                }
                akbj akbjVar2 = (akbj) obj;
                if (fdbq.f(akbjVar2, this.i.get(obj2))) {
                }
                if (it.hasNext()) {
                    return new cdnl(hashSet, map);
                }
            }
        } else {
            fctl.b(obj);
            HashSet hashSet3 = new HashSet();
            hashSet = hashSet3;
            map = new HashMap();
            it = this.f.entrySet().iterator();
            if (it.hasNext()) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cdnn(this.f, this.g, this.h, this.i, fcxyVar);
    }
}
