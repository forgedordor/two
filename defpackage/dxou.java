package defpackage;

import android.os.Bundle;
import com.google.protobuf.contrib.android.ProtoParsers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dxou extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ dxpb d;
    final /* synthetic */ Bundle e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dxou(dxpb dxpbVar, Bundle bundle, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = dxpbVar;
        this.e = bundle;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dxou) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v15, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0140  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ArrayList parcelableArrayList;
        List arrayList;
        dxou dxouVar;
        LinkedHashMap linkedHashMap;
        final Map map;
        dxft dxftVar;
        Collection collectionValues;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            dxpb.a.o().q("Executing GnpRegistrationJob");
            Bundle bundle = this.e;
            dxww dxwwVar = dxww.a;
            evrr evrrVarA = evrr.a();
            Object parcelable = bundle.getParcelable("GNP_ACCOUNTS_TO_REGISTER");
            if (parcelable instanceof Bundle) {
                Bundle bundle2 = (Bundle) parcelable;
                bundle2.setClassLoader(ProtoParsers.InternalDontUse.class.getClassLoader());
                parcelableArrayList = bundle2.getParcelableArrayList("protoparsers");
            } else {
                parcelableArrayList = (ArrayList) parcelable;
            }
            ArrayList<dxww> arrayList2 = new ArrayList(parcelableArrayList.size());
            Iterator it = parcelableArrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(ProtoParsers.b((ProtoParsers.InternalDontUse) it.next(), dxwwVar, evrrVarA));
            }
            arrayList = new ArrayList(fcva.p(arrayList2, 10));
            for (dxww dxwwVar2 : arrayList2) {
                dxwwVar2.getClass();
                arrayList.add(dxwx.a(dxwwVar2));
            }
            dxpb dxpbVar = this.d;
            this.a = arrayList;
            this.c = 1;
            obj = dxpbVar.i(this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            Object obj2 = this.b;
            map = (Map) this.a;
            fctl.b(obj);
            dxouVar = this;
            linkedHashMap = obj2;
            dxftVar = (dxft) obj;
            if (fbdf.b()) {
                dxouVar.d.b.b(linkedHashMap, dxfv.c(dxftVar, new fdap() { // from class: dxot
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj3) {
                        return fctx.a;
                    }
                }));
            } else {
                dxouVar.d.b.a(dxfv.c(dxftVar, new fdap() { // from class: dxos
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj3) {
                        Map map2 = (Map) obj3;
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(fcwa.a(map2.size()));
                        for (Map.Entry entry : map2.entrySet()) {
                            Map map3 = map;
                            linkedHashMap2.put((dxhe) fcwa.e(map3, entry.getKey()), entry.getValue());
                        }
                        return linkedHashMap2;
                    }
                }), fcva.av(linkedHashMap.values()));
            }
            if (fbdf.b() || !dxftVar.i()) {
                return (fbdf.b() || !(dxftVar instanceof dxfo)) ? dxfv.c(dxftVar, new fdap() { // from class: dxor
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj3) {
                        eksp ekspVar = dxpb.a;
                        ((Map) obj3).getClass();
                        return fctx.a;
                    }
                }) : dxftVar;
            }
            Map map2 = (Map) dxftVar.c();
            ArrayList arrayList3 = null;
            if (map2 != null && (collectionValues = map2.values()) != null) {
                arrayList3 = new ArrayList();
                for (Object obj3 : collectionValues) {
                    if (((dxft) obj3).j()) {
                        arrayList3.add(obj3);
                    }
                }
            }
            if (arrayList3 == null || arrayList3.isEmpty()) {
                return new dxfx(fctx.a);
            }
            Object objN = fcva.N(arrayList3);
            objN.getClass();
            return (dxfo) objN;
        }
        arrayList = (List) this.a;
        fctl.b(obj);
        List list = arrayList;
        dxft dxftVar2 = (dxft) obj;
        if (!(dxftVar2 instanceof dxfx)) {
            if (dxftVar2 instanceof dxfo) {
                return (dxfo) dxftVar2;
            }
            throw new fctg();
        }
        Map map3 = (Map) ((dxfx) dxftVar2).a;
        Bundle bundle3 = this.e;
        evjz evjzVar = evjz.values()[bundle3.getInt("GNP_REGISTRATION_REASON")];
        dxha dxhaVar = dxha.values()[bundle3.getInt("GNP_FCM_TARGET_TYPE")];
        dxnj dxnjVar = dxnj.values()[bundle3.getInt("GNP_ACCOUNT_TYPE_GROUP")];
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : map3.entrySet()) {
            if (list.contains((dxvi) entry.getKey())) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        dxpb dxpbVar2 = this.d;
        this.a = map3;
        this.b = linkedHashMap2;
        this.c = 2;
        dxouVar = this;
        Object objK = dxpbVar2.k(list, map3, evjzVar, dxhaVar, dxnjVar, dxouVar);
        if (objK != fcylVar) {
            linkedHashMap = linkedHashMap2;
            obj = objK;
            map = map3;
            dxftVar = (dxft) obj;
            if (fbdf.b()) {
            }
            if (fbdf.b()) {
            }
            if (fbdf.b()) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dxou(this.d, this.e, fcxyVar);
    }
}
