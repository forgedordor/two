package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class anvj extends fcyz implements fdat {
    int a;
    final /* synthetic */ Set b;
    final /* synthetic */ anvq c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public anvj(fcxy fcxyVar, Set set, anvq anvqVar) {
        super(2, fcxyVar);
        this.b = set;
        this.c = anvqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((anvj) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0113 A[LOOP:1: B:40:0x010d->B:42:0x0113, LOOP_END] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        List<alqm> list;
        String strO;
        fcyl fcylVar = fcyl.a;
        if (this.a != 0) {
            list = (List) this.d;
            try {
                fctl.b(obj);
            } catch (Exception e) {
                e = e;
                ekrw ekrwVarJ = anvq.a.j();
                ekrwVarJ.X(eksq.a, "BugleTrustedContacts");
                ekrd ekrdVar = (ekrd) ((ekrd) ekrwVarJ).g(e);
                ekrdVar.X(cqnc.S, "RecipientTrustedContactsApiImpl");
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/api/messaging/recipient/kids/RecipientsTrustedContactsApiImpl$areDestinationsInAllowlist$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 176, "RecipientsTrustedContactsApiImpl.kt")).q("Exception thrown by the Family Link API when querying areAllowed");
                ArrayList arrayList = new ArrayList(fcva.p(list, 10));
                while (r0.hasNext()) {
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(arrayList, 10)), 16));
                while (r7.hasNext()) {
                }
                return linkedHashMap;
            }
        } else {
            fctl.b(obj);
            Set set = this.b;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : set) {
                alqm alqmVar = (alqm) obj2;
                if (!this.c.d.a()) {
                    alqmVar.o();
                } else if (alqmVar.l() != null) {
                }
                arrayList2.add(obj2);
            }
            try {
                ddhv ddhvVar = (ddhv) this.c.b.b();
                ArrayList arrayList3 = new ArrayList(fcva.p(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(cdmm.a((alqm) it.next()));
                }
                defn defnVarA = ddhvVar.a(fcva.Z(arrayList3));
                this.d = arrayList2;
                this.a = 1;
                obj = febo.a(defnVarA, this);
                if (obj == fcylVar) {
                    return fcylVar;
                }
                list = arrayList2;
            } catch (Exception e2) {
                e = e2;
                list = arrayList2;
                ekrw ekrwVarJ2 = anvq.a.j();
                ekrwVarJ2.X(eksq.a, "BugleTrustedContacts");
                ekrd ekrdVar2 = (ekrd) ((ekrd) ekrwVarJ2).g(e);
                ekrdVar2.X(cqnc.S, "RecipientTrustedContactsApiImpl");
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/api/messaging/recipient/kids/RecipientsTrustedContactsApiImpl$areDestinationsInAllowlist$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 176, "RecipientsTrustedContactsApiImpl.kt")).q("Exception thrown by the Family Link API when querying areAllowed");
                ArrayList arrayList4 = new ArrayList(fcva.p(list, 10));
                for (alqm alqmVar2 : list) {
                    if (this.c.d.a()) {
                        strO = alqmVar2.l();
                        strO.getClass();
                    } else {
                        strO = alqmVar2.o();
                    }
                    arrayList4.add(strO);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(arrayList4, 10)), 16));
                for (Object obj3 : arrayList4) {
                    linkedHashMap2.put(obj3, false);
                }
                return linkedHashMap2;
            }
        }
        return cdmm.c((Map) obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        anvj anvjVar = new anvj(fcxyVar, this.b, this.c);
        anvjVar.d = obj;
        return anvjVar;
    }
}
